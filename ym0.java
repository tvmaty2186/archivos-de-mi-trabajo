package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ym0 implements mw8 {
    public static final eh7 b = eh7.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final eh7 c = new eh7("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, eh7.e);
    public final a36 a;

    public ym0(a36 a36Var) {
        this.a = a36Var;
    }

    @Override // defpackage.mw8
    public final EncodeStrategy g(ih7 ih7Var) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // defpackage.u83
    public final boolean o(Object obj, File file, ih7 ih7Var) throws Throwable {
        boolean z;
        Bitmap bitmap = (Bitmap) ((fw8) obj).get();
        eh7 eh7Var = c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) ih7Var.a(eh7Var);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i2 = sy5.a;
        SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) ih7Var.a(b)).intValue();
        OutputStream jt0Var = null;
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                a36 a36Var = this.a;
                if (a36Var != null) {
                    try {
                        jt0Var = new jt0(fileOutputStream, a36Var);
                    } catch (IOException unused) {
                        jt0Var = fileOutputStream;
                        if (jt0Var != null) {
                            try {
                                jt0Var.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        jt0Var = fileOutputStream;
                        if (jt0Var != null) {
                            try {
                                jt0Var.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } else {
                    jt0Var = fileOutputStream;
                }
                bitmap.compress(compressFormat, iIntValue, jt0Var);
                jt0Var.close();
                try {
                    jt0Var.close();
                } catch (IOException unused4) {
                }
                z = true;
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (IOException unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
        if (Log.isLoggable("BitmapEncoder", 2)) {
            Objects.toString(compressFormat);
            hya.A(bitmap);
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(ih7Var.a(eh7Var));
            bitmap.hasAlpha();
        }
        return z;
    }
}
