package ru.zdevs.zarchiver.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import b.d;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: f  reason: collision with root package name */
    public static boolean f1571f = false;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f1572g = false;

    /* renamed from: h  reason: collision with root package name */
    public static final g1.a<b> f1573h = new g1.a<>();

    /* renamed from: a  reason: collision with root package name */
    public int f1574a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1575b;

    /* renamed from: c  reason: collision with root package name */
    public int f1576c;

    /* renamed from: d  reason: collision with root package name */
    public long f1577d;

    /* renamed from: e  reason: collision with root package name */
    public final Notification.Builder f1578e;

    public b(Context context, int i2, int i3) {
        this.f1574a = i2;
        this.f1575b = i3;
        Notification.Builder builder = new Notification.Builder(context);
        this.f1578e = builder;
        builder.setSmallIcon(R.drawable.ic_stat_notify);
        builder.setWhen(System.currentTimeMillis());
    }

    public static synchronized void a(Context context) {
        synchronized (b.class) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 26 && !f1571f) {
                f1571f = true;
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager == null) {
                    return;
                }
                NotificationChannel notificationChannel = new NotificationChannel("za_d", "Notification", 4);
                notificationChannel.enableLights(true);
                if (i2 >= 33) {
                    notificationChannel.setBlockable(false);
                }
                notificationManager.createNotificationChannel(notificationChannel);
                notificationManager.createNotificationChannel(new NotificationChannel("za_p", "Progress", 2));
                NotificationChannel notificationChannel2 = new NotificationChannel("za_m", "Message", 4);
                notificationChannel2.enableLights(true);
                notificationManager.createNotificationChannel(notificationChannel2);
            }
        }
    }

    public static synchronized b c(Service service, int i2, String str, String str2, Intent intent) {
        b bVar;
        synchronized (b.class) {
            int i3 = i2 + 70;
            bVar = new b(service, i3, 70);
            int i4 = Build.VERSION.SDK_INT;
            bVar.f1578e.setCategory("status");
            if (i4 >= 26) {
                bVar.f1578e.setChannelId("za_d");
            }
            bVar.f1578e.setTicker(str2);
            bVar.f1578e.setContentTitle(str);
            bVar.f1578e.setContentText(str2);
            bVar.f1578e.setContentIntent(PendingIntent.getActivity(service, i3, intent, 201326592));
        }
        return bVar;
    }

    public static synchronized b d(Service service, int i2, String str, String str2, int i3, Intent intent) {
        b bVar;
        synchronized (b.class) {
            int i4 = i2 + 80;
            bVar = new b(service, i4, 80);
            if (Build.VERSION.SDK_INT >= 26) {
                bVar.f1578e.setChannelId("za_m");
            }
            bVar.f1578e.setTicker(str2);
            bVar.f1578e.setContentTitle(str);
            bVar.f1578e.setContentText(str2);
            if (i3 > 0) {
                Notification.Builder builder = bVar.f1578e;
                builder.setSubText((i3 / 60) + ":" + (i3 % 60));
            }
            bVar.f1578e.setAutoCancel(true);
            bVar.f1578e.setContentIntent(PendingIntent.getActivity(service, i4, intent, 201326592));
        }
        return bVar;
    }

    public static synchronized b e(Service service, int i2, String str, Intent intent) {
        int i3;
        b bVar;
        synchronized (b.class) {
            if (f1572g) {
                i3 = i2 + 60;
            } else {
                f1572g = true;
                i3 = 69;
            }
            a(service);
            bVar = new b(service, i3, 60);
            int i4 = Build.VERSION.SDK_INT;
            bVar.f1578e.setCategory("progress");
            if (i4 >= 26) {
                bVar.f1578e.setChannelId("za_p");
            }
            bVar.f1578e.setTicker(service.getString(R.string.app_name));
            if (i4 < 24) {
                bVar.f1578e.setContentTitle(service.getString(R.string.app_name));
                bVar.f1578e.setContentText(str);
                bVar.f1578e.setNumber(0);
            } else {
                bVar.f1578e.setContentTitle(str);
                bVar.f1578e.setContentText("0%");
            }
            bVar.f1578e.setProgress(100, 0, true);
            bVar.f1578e.setOngoing(true);
            if (i4 >= 24) {
                Intent intent2 = new Intent(service, ZArchiverService.class);
                intent2.setAction("ru.zdevs.zarchiver.service.cancel_task");
                intent2.putExtra("iTaskID", i2);
                PendingIntent service2 = PendingIntent.getService(service, 0, intent2, 1140850688);
                Notification.Action build = new Notification.Action.Builder((Icon) null, service.getText(R.string.MENU_OPEN), PendingIntent.getActivity(service, i2 + 60, intent, 201326592)).build();
                Notification.Action build2 = new Notification.Action.Builder((Icon) null, service.getText(R.string.BTN_CANCEL), service2).build();
                bVar.f1578e.addAction(build);
                bVar.f1578e.addAction(build2);
            } else {
                bVar.f1578e.setContentIntent(PendingIntent.getActivity(service, i2 + 60, intent, 201326592));
            }
            if (i3 == 69) {
                Notification b2 = bVar.b();
                if (i4 < 29) {
                    service.startForeground(i3, b2);
                } else {
                    service.startForeground(i3, b2, 1);
                }
                f1573h.put(i2, bVar);
            }
        }
        return bVar;
    }

    public static synchronized void f(NotificationManager notificationManager, Service service, int i2) {
        b bVar;
        synchronized (b.class) {
            g1.a<b> aVar = f1573h;
            b bVar2 = aVar.get(i2);
            aVar.delete(i2);
            if (bVar2 != null && notificationManager != null) {
                int i3 = bVar2.f1574a;
                if (i3 == 69) {
                    int C = d.C(i2);
                    if (C >= 0 && (bVar = aVar.get(C)) != null) {
                        notificationManager.cancel(bVar.f1574a);
                        bVar.f1574a = 69;
                        notificationManager.notify(69, bVar.b());
                        bVar2.f1574a = i2 + 60;
                    }
                    if (bVar2.f1574a == 69) {
                        f1572g = false;
                        if (Build.VERSION.SDK_INT >= 29) {
                            bVar2.f1578e.setContentText("100%");
                            bVar2.f1578e.setOngoing(false);
                            bVar2.f1578e.setProgress(100, 100, false);
                            notificationManager.notify(bVar2.f1574a, bVar2.b());
                            service.stopForeground(1);
                        } else {
                            service.stopForeground(true);
                        }
                    }
                } else {
                    notificationManager.cancel(i3);
                }
            }
        }
    }

    public static synchronized void g(NotificationManager notificationManager) {
        synchronized (b.class) {
            if (notificationManager == null) {
                return;
            }
            f1573h.clear();
            for (int i2 = 0; i2 < 5; i2++) {
                notificationManager.cancel(i2 + 60);
                notificationManager.cancel(i2 + 70);
            }
        }
    }

    public static synchronized void h(NotificationManager notificationManager, int i2, String str) {
        synchronized (b.class) {
            b bVar = f1573h.get(i2);
            if (bVar == null) {
                return;
            }
            if (Build.VERSION.SDK_INT < 24) {
                bVar.f1578e.setContentText(str);
            } else {
                bVar.f1578e.setContentTitle(str);
            }
            notificationManager.notify(bVar.f1574a, bVar.b());
        }
    }

    public final Notification b() {
        Notification build = this.f1578e.build();
        int i2 = this.f1575b;
        if (i2 != 60) {
            if (i2 == 70) {
                build.flags |= 32;
            }
        } else if (this.f1574a == 69) {
            build.flags |= 64;
        }
        return build;
    }

    public final synchronized void i(NotificationManager notificationManager) {
        int i2;
        if (notificationManager == null) {
            return;
        }
        notificationManager.notify(this.f1574a, b());
        if (this.f1575b == 60 && (i2 = this.f1574a) != 69) {
            f1573h.put(i2 - 60, this);
        }
    }
}
