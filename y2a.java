package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y2a extends b3a {
    public final a3a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2a(s2a s2aVar, String str, a3a a3aVar) {
        super(s2aVar, str);
        s2aVar.getClass();
        str.getClass();
        this.d = a3aVar;
    }

    @Override // defpackage.n29
    public final boolean N() {
        a3a a3aVar = this.d;
        boolean zN = a3aVar.N();
        boolean zEqualsIgnoreCase = a3aVar.t0(0).equalsIgnoreCase("wal");
        s2a s2aVar = this.a;
        if (zEqualsIgnoreCase) {
            s2aVar.b0();
            return zN;
        }
        s2aVar.w();
        return zN;
    }

    @Override // defpackage.n29
    public final void a0(int i2, String str) {
        str.getClass();
        this.d.a0(i2, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }

    @Override // defpackage.n29
    public final void e(int i2, long j) {
        this.d.e(i2, j);
    }

    @Override // defpackage.n29
    public final void f(int i2, byte[] bArr) {
        bArr.getClass();
        this.d.f(i2, bArr);
    }

    @Override // defpackage.n29
    public final void g(int i2) {
        this.d.g(i2);
    }

    @Override // defpackage.n29
    public final byte[] getBlob(int i2) {
        return this.d.getBlob(i2);
    }

    @Override // defpackage.n29
    public final int getColumnCount() {
        return this.d.getColumnCount();
    }

    @Override // defpackage.n29
    public final String getColumnName(int i2) {
        return this.d.getColumnName(i2);
    }

    @Override // defpackage.n29
    public final long getLong(int i2) {
        return this.d.getLong(i2);
    }

    @Override // defpackage.n29
    public final boolean isNull(int i2) {
        return this.d.isNull(i2);
    }

    @Override // defpackage.n29
    public final boolean o0() {
        return this.d.o0();
    }

    @Override // defpackage.b3a, defpackage.n29
    public final void reset() {
        this.d.reset();
    }

    @Override // defpackage.n29
    public final String t0(int i2) {
        return this.d.t0(i2);
    }
}
