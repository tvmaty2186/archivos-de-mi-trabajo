package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m21 {
    public int a;
    public String b;
    public List c;
    public m21 d;

    public m21(int i2, String str, List list) {
        list.getClass();
        this.a = i2;
        this.b = str;
        this.c = list;
    }

    public static m21 a(m21 m21Var) {
        int i2 = m21Var.a;
        String str = m21Var.b;
        List list = m21Var.c;
        str.getClass();
        list.getClass();
        return new m21(i2, str, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m21)) {
            return false;
        }
        m21 m21Var = (m21) obj;
        return this.a == m21Var.a && Intrinsics.b(this.b, m21Var.b) && Intrinsics.b(this.c, m21Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + y02.d(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        int i2 = this.a;
        String str = this.b;
        return dv9.m(dv9.n(i2, "PageData(curPage=", ", curLastBookId=", str, ", itemList="), this.c, ")");
    }
}
