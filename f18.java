package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class f18 extends ny3 {
    public final /* synthetic */ int c = 0;
    public final Object d;

    public f18(lda ldaVar) {
        super(ldaVar);
        this.d = new ida();
    }

    @Override // defpackage.ny3, defpackage.lda
    public gda f(int i2, gda gdaVar, boolean z) {
        switch (this.c) {
            case 0:
                lda ldaVar = this.b;
                gda gdaVarF = ldaVar.f(i2, gdaVar, z);
                if (ldaVar.m(gdaVarF.c, (ida) this.d, 0L).a()) {
                    gdaVarF.h(gdaVar.a, gdaVar.b, gdaVar.c, gdaVar.d, gdaVar.e, rd.c, true);
                } else {
                    gdaVarF.f = true;
                }
                return gdaVarF;
            default:
                return super.f(i2, gdaVar, z);
        }
    }

    @Override // defpackage.ny3, defpackage.lda
    public ida m(int i2, ida idaVar, long j) {
        switch (this.c) {
            case 1:
                super.m(i2, idaVar, j);
                ud6 ud6Var = (ud6) this.d;
                idaVar.b = ud6Var;
                nd6 nd6Var = ud6Var.b;
                return idaVar;
            default:
                return super.m(i2, idaVar, j);
        }
    }

    public f18(lda ldaVar, ud6 ud6Var) {
        super(ldaVar);
        this.d = ud6Var;
    }
}
