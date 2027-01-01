package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import com.facebook.imagepipeline.common.TooManyBitmapsException;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.soloader.f;
import defpackage.c94;
import defpackage.cs7;
import defpackage.iw6;
import defpackage.jl5;
import defpackage.mt4;
import defpackage.o83;
import defpackage.qx2;
import defpackage.u62;
import defpackage.v10;
import defpackage.vm0;
import defpackage.wm0;
import defpackage.yz0;
import defpackage.zg6;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public abstract class DalvikPurgeableDecoder implements cs7 {
    public static final byte[] b;
    public final vm0 a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @f
    public static class OreoUtils {
        private OreoUtils() {
        }

        public static void a(BitmapFactory.Options options, ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
    }

    static {
        List list = mt4.a;
        iw6.H("imagepipeline");
        b = new byte[]{-1, -39};
    }

    public DalvikPurgeableDecoder() {
        if (wm0.c == null) {
            synchronized (wm0.class) {
                try {
                    if (wm0.c == null) {
                        wm0.c = new vm0(wm0.b, wm0.a);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        vm0 vm0Var = wm0.c;
        vm0Var.getClass();
        this.a = vm0Var;
    }

    public static boolean e(u62 u62Var, int i2) {
        zg6 zg6Var = (zg6) u62Var.r();
        return i2 >= 2 && zg6Var.h(i2 + (-2)) == -1 && zg6Var.h(i2 - 1) == -39;
    }

    @qx2
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // defpackage.cs7
    public final u62 a(o83 o83Var, Bitmap.Config config) {
        int i2 = o83Var.g;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i2;
        options.inMutable = true;
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(options, null);
        }
        u62 u62VarN = u62.n(o83Var.a);
        u62VarN.getClass();
        try {
            return f(c(u62VarN, options));
        } finally {
            u62VarN.close();
        }
    }

    @Override // defpackage.cs7
    public final u62 b(o83 o83Var, Bitmap.Config config, int i2, ColorSpace colorSpace) {
        int i3 = o83Var.g;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i3;
        options.inMutable = true;
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(options, colorSpace);
        }
        u62 u62VarN = u62.n(o83Var.a);
        u62VarN.getClass();
        try {
            return f(d(u62VarN, i2, options));
        } finally {
            u62VarN.close();
        }
    }

    public abstract Bitmap c(u62 u62Var, BitmapFactory.Options options);

    public abstract Bitmap d(u62 u62Var, int i2, BitmapFactory.Options options);

    public final u62 f(Bitmap bitmap) throws Throwable {
        int i2;
        long j;
        int i3;
        bitmap.getClass();
        try {
            nativePinBitmap(bitmap);
            vm0 vm0Var = this.a;
            synchronized (vm0Var) {
                int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
                int i4 = vm0Var.a;
                if (i4 < vm0Var.c) {
                    long j2 = vm0Var.b + ((long) sizeInBytes);
                    if (j2 <= vm0Var.d) {
                        vm0Var.a = i4 + 1;
                        vm0Var.b = j2;
                        return u62.Z(bitmap, this.a.e, u62.f);
                    }
                }
                int sizeInBytes2 = BitmapUtil.getSizeInBytes(bitmap);
                bitmap.recycle();
                Locale locale = Locale.US;
                vm0 vm0Var2 = this.a;
                synchronized (vm0Var2) {
                    i2 = vm0Var2.a;
                }
                vm0 vm0Var3 = this.a;
                synchronized (vm0Var3) {
                    j = vm0Var3.b;
                }
                vm0 vm0Var4 = this.a;
                synchronized (vm0Var4) {
                    i3 = vm0Var4.c;
                }
                int iB = this.a.b();
                StringBuilder sbM = jl5.m(sizeInBytes2, i2, "Attempted to pin a bitmap of size ", " bytes. The current pool count is ", ", the current pool size is ");
                yz0.r(sbM, j, " bytes. The current pool max count is ", i3);
                throw new TooManyBitmapsException(v10.i(sbM, ", the current pool max size is ", iB, " bytes."));
            }
        } catch (Exception e) {
            bitmap.recycle();
            c94.y(e);
            throw null;
        }
    }
}
