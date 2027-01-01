package defpackage;

import com.newleaf.app.android.victor.hall.TabType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h46 {
    public final TabType a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public h46(TabType tabType, int i2, int i3, int i4, int i5, int i6) {
        tabType.getClass();
        this.a = tabType;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h46)) {
            return false;
        }
        h46 h46Var = (h46) obj;
        return this.a == h46Var.a && this.b == h46Var.b && this.c == h46Var.c && this.d == h46Var.d && this.e == h46Var.e && this.f == h46Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ij6.d(this.e, ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TableBean(type=");
        sb.append(this.a);
        sb.append(", nameId=");
        sb.append(this.b);
        sb.append(", iconId=");
        dv9.r(this.c, this.d, ", iconIdNight=", ", textColorId=", sb);
        return js1.h(this.e, this.f, ", textColorIdNight=", ")", sb);
    }
}
