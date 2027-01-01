package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class og implements hs1 {
    public final hs1 a;
    public final float b;

    public og(float f, hs1 hs1Var) {
        while (hs1Var instanceof og) {
            hs1Var = ((og) hs1Var).a;
            f += ((og) hs1Var).b;
        }
        this.a = hs1Var;
        this.b = f;
    }

    @Override // defpackage.hs1
    public final float b(RectF rectF) {
        return Math.max(0.0f, this.a.b(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof og)) {
            return false;
        }
        og ogVar = (og) obj;
        return this.a.equals(ogVar.a) && this.b == ogVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
