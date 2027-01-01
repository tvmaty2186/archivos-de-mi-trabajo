package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n81 extends tz8 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public n81(ta1 ta1Var) {
        ta1Var.getClass();
        this.b = ta1Var;
    }

    @Override // defpackage.tz8
    public final void onOpen(s2a s2aVar) {
        int i2 = this.a;
        Object obj = this.b;
        s2aVar.getClass();
        switch (i2) {
            case 0:
                s2aVar.v();
                try {
                    StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                    ((b4a) ((ta1) obj)).getClass();
                    sb.append(System.currentTimeMillis() - 86400000);
                    sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                    s2aVar.S(sb.toString());
                    s2aVar.c0();
                    return;
                } finally {
                    s2aVar.f0();
                }
            default:
                ((rz7) obj).invoke(s2aVar);
                return;
        }
    }

    public n81(rz7 rz7Var) {
        this.b = rz7Var;
    }
}
