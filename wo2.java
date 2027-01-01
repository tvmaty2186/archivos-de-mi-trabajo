package defpackage;

import com.newleaf.app.android.victor.hall.bean.RequestScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wo2 {
    public final List a;
    public final int b;
    public final RequestScene c;

    public wo2(ArrayList arrayList, int i2, RequestScene requestScene) {
        arrayList.getClass();
        requestScene.getClass();
        this.a = arrayList;
        this.b = i2;
        this.c = requestScene;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo2)) {
            return false;
        }
        wo2 wo2Var = (wo2) obj;
        return Intrinsics.b(this.a, wo2Var.a) && this.b == wo2Var.b && this.c == wo2Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ij6.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FilterSelection(tags=" + this.a + ", sortType=" + this.b + ", requestScene=" + this.c + ")";
    }
}
