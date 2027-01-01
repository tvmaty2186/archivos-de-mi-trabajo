package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sub implements ex3 {
    public final vub a;
    public final w78 b;
    public final fvb c;

    static {
        vy5.e("WMFgUpdater");
    }

    public sub(WorkDatabase workDatabase, w78 w78Var, vub vubVar) {
        this.b = w78Var;
        this.a = vubVar;
        this.c = workDatabase.workSpecDao();
    }
}
