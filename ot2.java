package defpackage;

import com.newleaf.app.android.victor.hall.bean.TagBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ot2 {
    public final TagBean a;
    public final int b;
    public final String c;
    public final int d;
    public final int e;

    public ot2(TagBean tagBean, int i2, String str, int i3, int i4) {
        tagBean.getClass();
        str.getClass();
        this.a = tagBean;
        this.b = i2;
        this.c = str;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ot2)) {
            return false;
        }
        ot2 ot2Var = (ot2) obj;
        return Intrinsics.b(this.a, ot2Var.a) && this.b == ot2Var.b && Intrinsics.b(this.c, ot2Var.c) && this.d == ot2Var.d && this.e == ot2Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ij6.d(this.d, y02.d(ij6.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ItemData(tagBean=");
        sb.append(this.a);
        sb.append(", shelfId=");
        sb.append(this.b);
        sb.append(", shelfName=");
        yz0.l(this.d, this.c, ", shelfPosition=", ", index=", sb);
        return js1.k(sb, ")", this.e);
    }
}
