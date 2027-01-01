package defpackage;

import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rx1 {
    public final List a;
    public final CustomBackgroundLinearDrawable$Angle b;

    public rx1(List list, CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle) {
        list.getClass();
        customBackgroundLinearDrawable$Angle.getClass();
        this.a = list;
        this.b = customBackgroundLinearDrawable$Angle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rx1)) {
            return false;
        }
        rx1 rx1Var = (rx1) obj;
        return Intrinsics.b(this.a, rx1Var.a) && this.b == rx1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomLayer(colors=" + this.a + ", angle=" + this.b + ")";
    }
}
