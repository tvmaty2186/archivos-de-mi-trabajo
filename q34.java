package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q34 extends p34 implements c3a {
    public final SQLiteStatement b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q34(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        sQLiteStatement.getClass();
        this.b = sQLiteStatement;
    }

    @Override // defpackage.c3a
    public final void execute() {
        this.b.execute();
    }

    @Override // defpackage.c3a
    public final long i0() {
        return this.b.executeInsert();
    }

    @Override // defpackage.c3a
    public final int x() {
        return this.b.executeUpdateDelete();
    }
}
