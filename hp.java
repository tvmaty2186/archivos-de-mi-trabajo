package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import androidx.compose.ui.graphics.colorspace.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hp {
    @NotNull
    public static final xd1 a(@NotNull Bitmap bitmap) {
        xd1 xd1VarB;
        bitmap.getClass();
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (xd1VarB = b(colorSpace)) == null) ? a.c : xd1VarB;
    }

    @NotNull
    public static final xd1 b(@NotNull ColorSpace colorSpace) {
        colorSpace.getClass();
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.SRGB))) {
            return a.c;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.ACES))) {
            return a.o;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.ACESCG))) {
            return a.p;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.ADOBE_RGB))) {
            return a.m;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.BT2020))) {
            return a.f131h;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.BT709))) {
            return a.g;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.CIE_LAB))) {
            return a.r;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.CIE_XYZ))) {
            return a.q;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.DCI_P3))) {
            return a.f132i;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
            return a.j;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB))) {
            return a.e;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB))) {
            return a.f;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.LINEAR_SRGB))) {
            return a.d;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.NTSC_1953))) {
            return a.k;
        }
        if (colorSpace.equals(ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB))) {
            return a.n;
        }
        return colorSpace.equals(ColorSpace.get(ColorSpace.Named.SMPTE_C)) ? a.l : a.c;
    }

    @NotNull
    public static final Bitmap c(int i2, int i3, int i4, boolean z, @NotNull xd1 xd1Var) {
        xd1Var.getClass();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i2, i3, x20.P(i4), z, d(xd1Var));
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    @NotNull
    public static final ColorSpace d(@NotNull xd1 xd1Var) {
        ColorSpace.Named named;
        xd1Var.getClass();
        if (xd1Var.equals(a.c)) {
            named = ColorSpace.Named.SRGB;
        } else if (xd1Var.equals(a.o)) {
            named = ColorSpace.Named.ACES;
        } else if (xd1Var.equals(a.p)) {
            named = ColorSpace.Named.ACESCG;
        } else if (xd1Var.equals(a.m)) {
            named = ColorSpace.Named.ADOBE_RGB;
        } else if (xd1Var.equals(a.f131h)) {
            named = ColorSpace.Named.BT2020;
        } else if (xd1Var.equals(a.g)) {
            named = ColorSpace.Named.BT709;
        } else if (xd1Var.equals(a.r)) {
            named = ColorSpace.Named.CIE_LAB;
        } else if (xd1Var.equals(a.q)) {
            named = ColorSpace.Named.CIE_XYZ;
        } else if (xd1Var.equals(a.f132i)) {
            named = ColorSpace.Named.DCI_P3;
        } else if (xd1Var.equals(a.j)) {
            named = ColorSpace.Named.DISPLAY_P3;
        } else if (xd1Var.equals(a.e)) {
            named = ColorSpace.Named.EXTENDED_SRGB;
        } else if (xd1Var.equals(a.f)) {
            named = ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        } else if (xd1Var.equals(a.d)) {
            named = ColorSpace.Named.LINEAR_SRGB;
        } else if (xd1Var.equals(a.k)) {
            named = ColorSpace.Named.NTSC_1953;
        } else if (xd1Var.equals(a.n)) {
            named = ColorSpace.Named.PRO_PHOTO_RGB;
        } else {
            named = xd1Var.equals(a.l) ? ColorSpace.Named.SMPTE_C : ColorSpace.Named.SRGB;
        }
        ColorSpace colorSpace = ColorSpace.get(named);
        colorSpace.getClass();
        return colorSpace;
    }
}
