package defpackage;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class v62 extends cd0 implements za1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f4357i = 0;
    public u62 d;
    public volatile Bitmap e;
    public final qv4 f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4358h;

    public v62(u62 u62Var, qv4 qv4Var, int i2, int i3) {
        u62 u62VarM = u62Var.m();
        u62VarM.getClass();
        this.d = u62VarM;
        this.e = (Bitmap) u62VarM.r();
        this.f = qv4Var;
        this.g = i2;
        this.f4358h = i3;
    }

    @Override // defpackage.za1
    public final int A() {
        return BitmapUtil.getSizeInBytes(this.e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        u62 u62Var;
        synchronized (this) {
            u62Var = this.d;
            this.d = null;
            this.e = null;
        }
        if (u62Var != null) {
            u62Var.close();
        }
    }

    public final void finalize() throws Throwable {
        boolean z;
        synchronized (this) {
            z = this.d == null;
        }
        if (z) {
            return;
        }
        xi3.p("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", v62.class.getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // defpackage.za1, defpackage.os4
    public final int getHeight() {
        int i2;
        if (this.g % 180 != 0 || (i2 = this.f4358h) == 5 || i2 == 7) {
            Bitmap bitmap = this.e;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getWidth();
        }
        Bitmap bitmap2 = this.e;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getHeight();
    }

    @Override // defpackage.za1, defpackage.os4
    public final int getWidth() {
        int i2;
        if (this.g % 180 != 0 || (i2 = this.f4358h) == 5 || i2 == 7) {
            Bitmap bitmap = this.e;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getHeight();
        }
        Bitmap bitmap2 = this.e;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getWidth();
    }

    @Override // defpackage.cd0, defpackage.za1
    public final qv4 s0() {
        return this.f;
    }

    public v62(Bitmap bitmap, tw8 tw8Var, qv4 qv4Var) {
        this.e = bitmap;
        Bitmap bitmap2 = this.e;
        tw8Var.getClass();
        this.d = u62.Z(bitmap2, tw8Var, u62.f);
        this.f = qv4Var;
        this.g = 0;
        this.f4358h = 0;
    }
}
