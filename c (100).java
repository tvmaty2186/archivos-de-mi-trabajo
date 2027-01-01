package androidx.sqlite.driver;

import defpackage.b3a;
import defpackage.l2c;
import defpackage.l8c;
import defpackage.s2a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b3a {
    public final SupportSQLiteStatement$Companion$TransactionOperation d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(s2a s2aVar, String str, SupportSQLiteStatement$Companion$TransactionOperation supportSQLiteStatement$Companion$TransactionOperation) {
        super(s2aVar, str);
        s2aVar.getClass();
        str.getClass();
        this.d = supportSQLiteStatement$Companion$TransactionOperation;
    }

    @Override // defpackage.n29
    public final boolean N() {
        int i2 = b.$EnumSwitchMapping$0[this.d.ordinal()];
        s2a s2aVar = this.a;
        if (i2 == 1) {
            s2aVar.c0();
            s2aVar.f0();
        } else if (i2 == 2) {
            s2aVar.f0();
        } else if (i2 == 3) {
            s2aVar.v();
        } else if (i2 == 4) {
            s2aVar.z();
        } else {
            if (i2 != 5) {
                l2c.g();
                return false;
            }
            s2aVar.E();
        }
        return false;
    }

    @Override // defpackage.n29
    public final void a0(int i2, String str) {
        str.getClass();
        d();
        l8c.x(25, "column index out of range");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.c = true;
    }

    @Override // defpackage.n29
    public final void e(int i2, long j) {
        d();
        l8c.x(25, "column index out of range");
        throw null;
    }

    @Override // defpackage.n29
    public final void f(int i2, byte[] bArr) {
        bArr.getClass();
        d();
        l8c.x(25, "column index out of range");
        throw null;
    }

    @Override // defpackage.n29
    public final void g(int i2) {
        d();
        l8c.x(25, "column index out of range");
        throw null;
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
