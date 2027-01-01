package defpackage;

import com.newleaf.app.android.victor.hall.discover.HallItemChange;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kf4 {
    public static final kf4 b = new kf4(bg9.a(HallItemChange.FULL));
    public final Set a;

    public kf4(Set set) {
        set.getClass();
        this.a = set;
    }

    public final boolean a(HallItemChange hallItemChange) {
        hallItemChange.getClass();
        HallItemChange hallItemChange2 = HallItemChange.FULL;
        Set set = this.a;
        return set.contains(hallItemChange2) || set.contains(hallItemChange);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kf4) && Intrinsics.b(this.a, ((kf4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "HallItemPayload(changes=" + this.a + ")";
    }
}
