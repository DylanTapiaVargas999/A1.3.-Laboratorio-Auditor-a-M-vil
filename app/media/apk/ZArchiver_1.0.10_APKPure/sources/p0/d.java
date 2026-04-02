package p0;

import android.media.ExifInterface;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.InputStream;
/* loaded from: classes.dex */
public final class d extends ExifInterface {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f1181b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final InputStream f1182a;

    public d(String str) {
        super(str);
        this.f1182a = null;
    }

    @Override // android.media.ExifInterface
    public final byte[] getThumbnail() {
        long[] thumbnailRange;
        InputStream inputStream = this.f1182a;
        if (inputStream != null && Build.VERSION.SDK_INT >= 24) {
            if (!hasThumbnail()) {
                return null;
            }
            try {
                thumbnailRange = getThumbnailRange();
            } catch (Exception unused) {
            }
            if (thumbnailRange == null) {
                return null;
            }
            if (inputStream instanceof FileInputStream) {
                if (Os.lseek(((FileInputStream) inputStream).getFD(), thumbnailRange[0], OsConstants.SEEK_SET) != thumbnailRange[0]) {
                    return null;
                }
            } else {
                if (inputStream.markSupported()) {
                    inputStream.reset();
                    if (inputStream.skip(thumbnailRange[0]) != thumbnailRange[0]) {
                        return null;
                    }
                }
                return null;
            }
            int i2 = (int) thumbnailRange[1];
            byte[] bArr = new byte[i2];
            if (inputStream.read(bArr) != i2) {
                return null;
            }
            return bArr;
        }
        return super.getThumbnail();
    }

    public d(FileDescriptor fileDescriptor) {
        super(fileDescriptor);
        this.f1182a = null;
    }

    public d(InputStream inputStream) {
        super(inputStream);
        this.f1182a = inputStream;
    }
}
