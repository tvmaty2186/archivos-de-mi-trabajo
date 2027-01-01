package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m52 implements kv5 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ p5b b;

    public /* synthetic */ m52(bk bkVar, p5b p5bVar) {
        this.b = p5bVar;
    }

    @Override // defpackage.kv5
    public final void invoke(Object obj) {
        int i2 = this.a;
        p5b p5bVar = this.b;
        switch (i2) {
            case 0:
                ge6 ge6Var = (ge6) ((dk) obj);
                ee6 ee6Var = ge6Var.o;
                if (ee6Var != null) {
                    ox3 ox3Var = (ox3) ee6Var.b;
                    if (ox3Var.r == -1) {
                        nx3 nx3VarA = ox3Var.a();
                        nx3VarA.p = p5bVar.a;
                        nx3VarA.q = p5bVar.b;
                        ge6Var.o = new ee6(0, new ox3(nx3VarA), (String) ee6Var.c);
                    }
                }
                int i3 = p5bVar.a;
                break;
            default:
                ((pu7) obj).n(p5bVar);
                break;
        }
    }

    public /* synthetic */ m52(p5b p5bVar) {
        this.b = p5bVar;
    }
}
