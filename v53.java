package defpackage;

import android.content.Context;
import android.graphics.Color;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class v53 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public v53(Context context) {
        boolean zA0 = tv.a0(context, R.attr.elevationOverlayEnabled, false);
        int iZ = lb0.z(context, R.attr.elevationOverlayColor, 0);
        int iZ2 = lb0.z(context, R.attr.elevationOverlayAccentColor, 0);
        int iZ3 = lb0.z(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zA0;
        this.b = iZ;
        this.c = iZ2;
        this.d = iZ3;
        this.e = f2;
    }

    public final int a(float f2, int i2) {
        int i3;
        float f3 = this.e;
        float fMin = (f3 <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i2);
        int iK = lb0.K(fMin, ce1.e(i2, 255), this.b);
        if (fMin > 0.0f && (i3 = this.c) != 0) {
            iK = ce1.c(ce1.e(i3, f), iK);
        }
        return ce1.e(iK, iAlpha);
    }

    public final int b(float f2, int i2) {
        return (this.a && ce1.e(i2, 255) == this.d) ? a(f2, i2) : i2;
    }
}
