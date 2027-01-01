package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class n98 extends tu8 {
    public final tu8 c;
    public final n21 d;
    public long e;

    public n98(tu8 tu8Var, n21 n21Var) {
        this.c = tu8Var;
        this.d = n21Var;
    }

    @Override // defpackage.tu8
    public final long contentLength() {
        if (this.e == 0) {
            this.e = this.c.contentLength();
        }
        return this.e;
    }

    @Override // defpackage.tu8
    public final cg6 contentType() {
        return this.c.contentType();
    }

    @Override // defpackage.tu8
    public final void writeTo(kt0 kt0Var) {
        kt0Var.getClass();
        hn8 hn8Var = new hn8(sa2.P(new m98(this, kt0Var.outputStream())));
        contentLength();
        this.c.writeTo(hn8Var);
        hn8Var.flush();
    }
}
