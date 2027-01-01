package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class xd2 implements yd2 {
    public final int a;
    public final String b;
    public boolean c = false;

    public xd2(int i2, String str) {
        this.a = i2;
        this.b = str;
    }

    @Override // defpackage.yd2
    public final void a(boolean z) {
        this.c = z;
    }

    @Override // defpackage.yd2
    public final boolean b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xd2)) {
            return false;
        }
        xd2 xd2Var = (xd2) obj;
        return this.a == xd2Var.a && this.b.equals(xd2Var.b) && this.c == xd2Var.c;
    }

    @Override // defpackage.yd2
    public final String getContent() {
        return this.b;
    }

    @Override // defpackage.yd2
    public final int getId() {
        return this.a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + y02.d(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return js1.l(dv9.n(this.a, "DeleteAccountOtherReasonItemV2(id=", ", content=", this.b, ", isSelected="), this.c, ")");
    }
}
