package defpackage;

import android.graphics.ColorSpace;
import com.facebook.imageformat.b;
import com.facebook.imageformat.c;
import com.facebook.imageformat.e;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.HeifExifUtil;
import com.facebook.imageutils.ImageMetaData;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.WebpUtil;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class o83 implements Closeable {
    public final u62 a;
    public c b = c.c;
    public int c = -1;
    public int d = 0;
    public int e = -1;
    public int f = -1;
    public int g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3783h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dw0 f3784i;
    public ColorSpace j;
    public String k;

    public o83(u62 u62Var) {
        gf8.h(Boolean.valueOf(u62.U(u62Var)));
        this.a = u62Var.clone();
    }

    public static o83 a(o83 o83Var) {
        o83 o83Var2 = null;
        if (o83Var == null) {
            return null;
        }
        u62 u62VarN = u62.n(o83Var.a);
        if (u62VarN != null) {
            try {
                o83Var2 = new o83(u62VarN);
            } catch (Throwable th) {
                u62VarN.close();
                throw th;
            }
        }
        u62.p(u62VarN);
        if (o83Var2 != null) {
            o83Var2.c(o83Var);
        }
        return o83Var2;
    }

    public static void b(o83 o83Var) {
        if (o83Var != null) {
            o83Var.close();
        }
    }

    public static boolean m(o83 o83Var) {
        return o83Var.c >= 0 && o83Var.e >= 0 && o83Var.f >= 0;
    }

    public static boolean p(o83 o83Var) {
        return o83Var != null && o83Var.n();
    }

    public final void c(o83 o83Var) {
        o83Var.s();
        this.b = o83Var.b;
        o83Var.s();
        this.e = o83Var.e;
        o83Var.s();
        this.f = o83Var.f;
        o83Var.s();
        this.c = o83Var.c;
        o83Var.s();
        this.d = o83Var.d;
        this.g = o83Var.g;
        this.f3783h = o83Var.k();
        this.f3784i = o83Var.f3784i;
        o83Var.s();
        this.j = o83Var.j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        u62.p(this.a);
    }

    public final String d() {
        u62 u62VarN = u62.n(this.a);
        if (u62VarN == null) {
            return "";
        }
        int iMin = Math.min(k(), 10);
        byte[] bArr = new byte[iMin];
        try {
            ((zg6) u62VarN.r()).i(0, 0, iMin, bArr);
            u62VarN.close();
            StringBuilder sb = new StringBuilder(iMin * 2);
            for (int i2 = 0; i2 < iMin; i2++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            }
            return sb.toString();
        } catch (Throwable th) {
            u62VarN.close();
            throw th;
        }
    }

    public final InputStream h() {
        u62 u62VarN = u62.n(this.a);
        if (u62VarN == null) {
            return null;
        }
        try {
            return new c38((zg6) u62VarN.r());
        } finally {
            u62VarN.close();
        }
    }

    public final int k() {
        u62 u62Var = this.a;
        if (u62Var == null) {
            return this.f3783h;
        }
        u62Var.r();
        return ((zg6) u62Var.r()).k();
    }

    public final synchronized boolean n() {
        return u62.U(this.a);
    }

    public final void r() throws Throwable {
        InputStream inputStreamH = h();
        Lazy lazy = e.d;
        inputStreamH.getClass();
        Pair<Integer, Integer> size = null;
        InputStream inputStreamH2 = null;
        try {
            c cVarS = a.s(inputStreamH);
            this.b = cVarS;
            c cVar = b.a;
            cVarS.getClass();
            if (cVarS == b.f || cVarS == b.g || cVarS == b.f907h || cVarS == b.f908i || cVarS == b.j) {
                InputStream inputStreamH3 = h();
                if (inputStreamH3 != null && (size = WebpUtil.getSize(inputStreamH3)) != null) {
                    this.e = size.component1().intValue();
                    this.f = size.component2().intValue();
                }
            } else {
                try {
                    inputStreamH2 = h();
                    ImageMetaData imageMetaDataDecodeDimensionsAndColorSpace = BitmapUtil.decodeDimensionsAndColorSpace(inputStreamH2);
                    this.j = imageMetaDataDecodeDimensionsAndColorSpace.getColorSpace();
                    Pair<Integer, Integer> dimensions = imageMetaDataDecodeDimensionsAndColorSpace.getDimensions();
                    if (dimensions != null) {
                        this.e = dimensions.component1().intValue();
                        this.f = dimensions.component2().intValue();
                    }
                    if (inputStreamH2 != null) {
                        try {
                            inputStreamH2.close();
                        } catch (IOException unused) {
                        }
                    }
                    size = imageMetaDataDecodeDimensionsAndColorSpace.getDimensions();
                } catch (Throwable th) {
                    if (inputStreamH2 != null) {
                        try {
                            inputStreamH2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            }
            if (cVarS == b.a && this.c == -1) {
                if (size != null) {
                    int orientation = JfifUtil.getOrientation(h());
                    this.d = orientation;
                    this.c = JfifUtil.getAutoRotateAngleFromOrientation(orientation);
                    return;
                }
                return;
            }
            if (cVarS == b.k && this.c == -1) {
                int orientation2 = HeifExifUtil.getOrientation(h());
                this.d = orientation2;
                this.c = JfifUtil.getAutoRotateAngleFromOrientation(orientation2);
            } else if (this.c == -1) {
                this.c = 0;
            }
        } catch (IOException e) {
            c94.y(e);
            throw null;
        }
    }

    public final void s() {
        if (this.e < 0 || this.f < 0) {
            r();
        }
    }
}
