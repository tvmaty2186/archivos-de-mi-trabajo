package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f89 {
    public final int a;
    public final int b;
    public final HallBookBean c;
    public final boolean d;
    public final boolean e;

    public /* synthetic */ f89(int i2, int i3, HallBookBean hallBookBean, int i4) {
        this(i2, i3, hallBookBean, true, (i4 & 16) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f89)) {
            return false;
        }
        f89 f89Var = (f89) obj;
        return this.a == f89Var.a && this.b == f89Var.b && Intrinsics.b(this.c, f89Var.c) && this.d == f89Var.d && this.e == f89Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + qub.a((this.c.hashCode() + ij6.d(this.b, Integer.hashCode(this.a) * 31, 31)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbM = jl5.m(this.a, this.b, "SearchBookItem(position=", ", shelfId=", ", bookItem=");
        sbM.append(this.c);
        sbM.append(", showReadCount=");
        sbM.append(this.d);
        sbM.append(", isRecommend=");
        return js1.l(sbM, this.e, ")");
    }

    public f89(int i2, int i3, HallBookBean hallBookBean, boolean z, boolean z2) {
        hallBookBean.getClass();
        this.a = i2;
        this.b = i3;
        this.c = hallBookBean;
        this.d = z;
        this.e = z2;
    }
}
