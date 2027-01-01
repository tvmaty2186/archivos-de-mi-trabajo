package defpackage;

import com.facebook.drawee.generic.RoundingParams$RoundingMethod;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g19 {
    public RoundingParams$RoundingMethod a = RoundingParams$RoundingMethod.BITMAP_ONLY;
    public boolean b = false;
    public float[] c = null;
    public int d = 0;
    public float e = 0.0f;
    public int f = 0;
    public float g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2823h = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g19.class != obj.getClass()) {
            return false;
        }
        g19 g19Var = (g19) obj;
        if (this.b == g19Var.b && this.d == g19Var.d && Float.compare(g19Var.e, this.e) == 0 && this.f == g19Var.f && Float.compare(g19Var.g, this.g) == 0 && this.a == g19Var.a && this.f2823h == g19Var.f2823h) {
            return Arrays.equals(this.c, g19Var.c);
        }
        return false;
    }

    public final int hashCode() {
        RoundingParams$RoundingMethod roundingParams$RoundingMethod = this.a;
        int iHashCode = (((roundingParams$RoundingMethod != null ? roundingParams$RoundingMethod.hashCode() : 0) * 31) + (this.b ? 1 : 0)) * 31;
        float[] fArr = this.c;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.d) * 31;
        float f = this.e;
        int iFloatToIntBits = (((iHashCode2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f) * 31;
        float f2 = this.g;
        return ((iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 961) + (this.f2823h ? 1 : 0);
    }
}
