package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b36 implements mn0 {
    public static final Bitmap.Config f = Bitmap.Config.ARGB_8888;
    public final qm9 a;
    public final Set b;
    public final gc1 c;
    public final long d;
    public long e;

    public b36(long j) {
        qm9 qm9Var = new qm9();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.d = j;
        this.a = qm9Var;
        this.b = setUnmodifiableSet;
        this.c = new gc1(13);
    }

    public final synchronized Bitmap a(int i2, int i3, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.a.b(i2, i3, config != null ? config : f);
            if (bitmapB != null) {
                long j = this.e;
                this.a.getClass();
                this.e = j - ((long) hya.A(bitmapB));
                this.c.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            } else if (Log.isLoggable("LruBitmapPool", 3)) {
                this.a.getClass();
                qm9.c(hya.B(config) * i2 * i3, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.a.getClass();
                qm9.c(hya.B(config) * i2 * i3, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapB;
    }

    @Override // defpackage.mn0
    public final void b(int i2) {
        if (i2 >= 40 || i2 >= 20) {
            e();
        } else if (i2 >= 20 || i2 == 15) {
            f(this.d / 2);
        }
    }

    @Override // defpackage.mn0
    public final synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.a.getClass();
                if (hya.A(bitmap) <= this.d && this.b.contains(bitmap.getConfig())) {
                    this.a.getClass();
                    int iA = hya.A(bitmap);
                    this.a.e(bitmap);
                    this.c.getClass();
                    this.e += (long) iA;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.a.getClass();
                        qm9.c(hya.A(bitmap), bitmap.getConfig());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Objects.toString(this.a);
                    }
                    f(this.d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.a.getClass();
                qm9.c(hya.A(bitmap), bitmap.getConfig());
                bitmap.isMutable();
                this.b.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mn0
    public final Bitmap d(int i2, int i3, Bitmap.Config config) {
        Bitmap bitmapA = a(i2, i3, config);
        if (bitmapA != null) {
            return bitmapA;
        }
        if (config == null) {
            config = f;
        }
        return Bitmap.createBitmap(i2, i3, config);
    }

    @Override // defpackage.mn0
    public final void e() {
        f(0L);
    }

    public final synchronized void f(long j) {
        while (true) {
            if (this.e <= j) {
                return;
            }
            qm9 qm9Var = this.a;
            Bitmap bitmap = (Bitmap) qm9Var.b.x();
            if (bitmap != null) {
                qm9Var.a(Integer.valueOf(hya.A(bitmap)), bitmap);
            }
            if (bitmap == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Objects.toString(this.a);
                }
                this.e = 0L;
                return;
            }
            this.c.getClass();
            long j2 = this.e;
            this.a.getClass();
            this.e = j2 - ((long) hya.A(bitmap));
            if (Log.isLoggable("LruBitmapPool", 3)) {
                this.a.getClass();
                qm9.c(hya.A(bitmap), bitmap.getConfig());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.a);
            }
            bitmap.recycle();
        }
    }

    @Override // defpackage.mn0
    public final Bitmap g(int i2, int i3, Bitmap.Config config) {
        Bitmap bitmapA = a(i2, i3, config);
        if (bitmapA != null) {
            bitmapA.eraseColor(0);
            return bitmapA;
        }
        if (config == null) {
            config = f;
        }
        return Bitmap.createBitmap(i2, i3, config);
    }
}
