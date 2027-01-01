package defpackage;

import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ux1 {
    public final List a;
    public final CustomBackgroundLinearDrawable2$Angle b;

    public ux1(List list, CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle) {
        list.getClass();
        customBackgroundLinearDrawable2$Angle.getClass();
        this.a = list;
        this.b = customBackgroundLinearDrawable2$Angle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ux1)) {
            return false;
        }
        ux1 ux1Var = (ux1) obj;
        return Intrinsics.b(this.a, ux1Var.a) && this.b == ux1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomLayer(colors=" + this.a + ", angle=" + this.b + ")";
    }
}
