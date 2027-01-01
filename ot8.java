package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ot8 implements yt8 {
    public final int a;
    public final String b;
    public boolean c = false;

    public ot8(int i2, String str) {
        this.a = i2;
        this.b = str;
    }

    @Override // defpackage.yt8
    public final void a(boolean z) {
        this.c = z;
    }

    @Override // defpackage.yt8
    public final boolean b() {
        return this.c;
    }

    @Override // defpackage.yt8
    public final int c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ot8)) {
            return false;
        }
        ot8 ot8Var = (ot8) obj;
        return this.a == ot8Var.a && this.b.equals(ot8Var.b) && this.c == ot8Var.c;
    }

    @Override // defpackage.yt8
    public final String getContent() {
        return this.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + y02.d(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return js1.l(dv9.n(this.a, "ReportOtherReasonItem(reportId=", ", content=", this.b, ", isSelected="), this.c, ")");
    }
}
