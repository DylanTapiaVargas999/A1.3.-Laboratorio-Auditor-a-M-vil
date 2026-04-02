package com.sonyericsson.music.http;

import android.content.Context;
import com.sonyericsson.music.common.Debug;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Collections;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.HttpException;
import org.apache.http.conn.util.InetAddressUtils;
import org.apache.http.impl.DefaultConnectionReuseStrategy;
import org.apache.http.impl.DefaultHttpResponseFactory;
import org.apache.http.impl.DefaultHttpServerConnection;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.BasicHttpProcessor;
import org.apache.http.protocol.HttpRequestHandlerRegistry;
import org.apache.http.protocol.HttpService;
import org.apache.http.protocol.ResponseConnControl;
import org.apache.http.protocol.ResponseContent;
import org.apache.http.protocol.ResponseDate;
import org.apache.http.protocol.ResponseServer;
/* loaded from: classes.dex */
public class HttpServer {
    private static final Object INSTANCE_LOCK = new Object();
    public static final String URL_TYPE_ALBUM_ART = "album_art";
    public static final String URL_TYPE_TRACK = "track";
    private static HttpServer sInstance;
    private AcceptThread mAcceptThread;
    private final ExecutorService mExecutor = new ThreadPoolExecutor(10, 10, 1000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()) { // from class: com.sonyericsson.music.http.HttpServer.1
        {
            allowCoreThreadTimeOut(true);
            setThreadFactory(new ThreadFactory() { // from class: com.sonyericsson.music.http.HttpServer.1.1
                private final AtomicInteger mCount = new AtomicInteger(1);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, "HttpServer #" + this.mCount.getAndIncrement());
                }
            });
        }
    };
    private final BasicHttpContext mHttpContext;
    private final HttpService mHttpService;
    private ServerSocket mServerSocket;

    /* loaded from: classes.dex */
    private static class AcceptThread extends Thread {
        private final ExecutorService mExecutor;
        private final BasicHttpContext mHttpContext;
        private final HttpService mHttpService;
        private final ServerSocket mServerSocket;

        public AcceptThread(ServerSocket serverSocket, ExecutorService executorService, BasicHttpContext basicHttpContext, HttpService httpService) {
            setName(getClass().getSimpleName());
            this.mServerSocket = serverSocket;
            this.mExecutor = executorService;
            this.mHttpContext = basicHttpContext;
            this.mHttpService = httpService;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.mServerSocket.isClosed()) {
                try {
                    final Socket accept = this.mServerSocket.accept();
                    if (accept != null) {
                        this.mExecutor.execute(new Runnable() { // from class: com.sonyericsson.music.http.HttpServer.AcceptThread.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DefaultHttpServerConnection defaultHttpServerConnection = new DefaultHttpServerConnection();
                                try {
                                    defaultHttpServerConnection.bind(accept, new BasicHttpParams());
                                    AcceptThread.this.mHttpService.handleRequest(defaultHttpServerConnection, AcceptThread.this.mHttpContext);
                                } catch (IOException | HttpException unused) {
                                } catch (Throwable th) {
                                    try {
                                        try {
                                            defaultHttpServerConnection.close();
                                        } catch (IOException unused2) {
                                        }
                                    } catch (IOException unused3) {
                                        defaultHttpServerConnection.shutdown();
                                    }
                                    throw th;
                                }
                                try {
                                    try {
                                        defaultHttpServerConnection.close();
                                    } catch (IOException unused4) {
                                        defaultHttpServerConnection.shutdown();
                                    }
                                } catch (IOException unused5) {
                                }
                            }
                        });
                    }
                } catch (IOException e) {
                    Debug.DEBUG.logE(getClass(), e);
                }
            }
        }
    }

    HttpServer(Context context) {
        BasicHttpProcessor basicHttpProcessor = new BasicHttpProcessor();
        this.mHttpContext = new BasicHttpContext();
        basicHttpProcessor.addInterceptor(new ResponseDate());
        basicHttpProcessor.addInterceptor(new ResponseServer());
        basicHttpProcessor.addInterceptor(new ResponseContent());
        basicHttpProcessor.addInterceptor(new ResponseConnControl());
        HttpService httpService = new HttpService(basicHttpProcessor, new DefaultConnectionReuseStrategy(), new DefaultHttpResponseFactory());
        this.mHttpService = httpService;
        HttpRequestHandlerRegistry httpRequestHandlerRegistry = new HttpRequestHandlerRegistry();
        httpRequestHandlerRegistry.register("*", new HttpTask(context));
        httpService.setHandlerResolver(httpRequestHandlerRegistry);
    }

    public static HttpServer getHttpServer(Context context) {
        HttpServer httpServer = sInstance;
        if (httpServer == null) {
            HttpServer httpServer2 = new HttpServer(context);
            sInstance = httpServer2;
            return httpServer2;
        }
        return httpServer;
    }

    private InetAddress getWifiIpAddress() {
        try {
            NetworkInterface byName = NetworkInterface.getByName("wlan0");
            if (byName != null) {
                for (InetAddress inetAddress : Collections.list(byName.getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && InetAddressUtils.isIPv4Address(inetAddress.getHostAddress().toUpperCase(Locale.US))) {
                        return inetAddress;
                    }
                }
            }
        } catch (SocketException unused) {
        }
        throw new IllegalStateException("Unable to find ip");
    }

    public InetAddress getInetAddress() {
        synchronized (INSTANCE_LOCK) {
            try {
                ServerSocket serverSocket = this.mServerSocket;
                if (serverSocket != null) {
                    return serverSocket.getInetAddress();
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getPort() {
        synchronized (INSTANCE_LOCK) {
            try {
                ServerSocket serverSocket = this.mServerSocket;
                if (serverSocket != null) {
                    return serverSocket.getLocalPort();
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void startServer() {
        synchronized (INSTANCE_LOCK) {
            try {
                this.mServerSocket = new ServerSocket(0, 0, getWifiIpAddress());
                AcceptThread acceptThread = new AcceptThread(this.mServerSocket, this.mExecutor, this.mHttpContext, this.mHttpService);
                this.mAcceptThread = acceptThread;
                acceptThread.start();
            } catch (IOException unused) {
            }
        }
    }

    public void stopServer() {
        synchronized (INSTANCE_LOCK) {
            try {
                try {
                    ServerSocket serverSocket = this.mServerSocket;
                    if (serverSocket != null) {
                        serverSocket.close();
                        this.mServerSocket = null;
                    }
                    AcceptThread acceptThread = this.mAcceptThread;
                    if (acceptThread != null) {
                        acceptThread.interrupt();
                        this.mAcceptThread = null;
                    }
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
