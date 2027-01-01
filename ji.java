package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ji {
    public final int a;
    public final String b;
    public final String c;
    public final hi d;
    public final int e;
    public boolean f;

    public ji(int i2, String str, String str2, hi hiVar, int i3) {
        str.getClass();
        str2.getClass();
        hiVar.getClass();
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = hiVar;
        this.e = i3;
        this.f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji)) {
            return false;
        }
        ji jiVar = (ji) obj;
        return this.a == jiVar.a && Intrinsics.b(this.b, jiVar.b) && Intrinsics.b(this.c, jiVar.c) && Intrinsics.b(this.d, jiVar.d) && this.e == jiVar.e && this.f == jiVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ij6.d(this.e, (this.d.hashCode() + y02.d(y02.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31);
    }

    public final String toString() {
        boolean z = this.f;
        StringBuilder sbN = dv9.n(this.a, "ShowRequest(id=", ", uid=", this.b, ", bookId=");
        sbN.append(this.c);
        sbN.append(", cache=");
        sbN.append(this.d);
        sbN.append(", index=");
        sbN.append(this.e);
        sbN.append(", shown=");
        sbN.append(z);
        sbN.append(")");
        return sbN.toString();
    }
}
