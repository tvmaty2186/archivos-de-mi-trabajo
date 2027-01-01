package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class z2a extends b3a {
    public final c3a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2a(s2a s2aVar, String str) {
        super(s2aVar, str);
        s2aVar.getClass();
        str.getClass();
        this.d = s2aVar.k0(str);
    }

    @Override // defpackage.n29
    public final boolean N() {
        d();
        this.d.execute();
        return false;
    }

    @Override // defpackage.n29
    public final void a0(int i2, String str) {
        str.getClass();
        d();
        this.d.t(i2, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d.close();
        this.c = true;
    }

    @Override // defpackage.n29
    public final void e(int i2, long j) {
        d();
        this.d.e(i2, j);
    }

    @Override // defpackage.n29
    public final void f(int i2, byte[] bArr) {
        bArr.getClass();
        d();
        this.d.f(i2, bArr);
    }

    @Override // defpackage.n29
    public final void g(int i2) {
        d();
        this.d.g(i2);
    }

    @Override // defpackage.n29
    public final byte[] getBlob(int i2) {
        d();
        l8c.x(21, "no row");
        throw null;
    }

    @Override // defpackage.n29
    public final int getColumnCount() {
        d();
        return 0;
    }

    @Override // defpackage.n29
    public final String getColumnName(int i2) {
        d();
        l8c.x(21, "no row");
        throw null;
    }

    @Override // defpackage.n29
    public final long getLong(int i2) {
        d();
        l8c.x(21, "no row");
        throw null;
    }

    @Override // defpackage.n29
    public final boolean isNull(int i2) {
        d();
        l8c.x(21, "no row");
        throw null;
    }

    @Override // defpackage.n29
    public final String t0(int i2) {
        d();
        l8c.x(21, "no row");
        throw null;
    }
}
