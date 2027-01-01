package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xy extends bx4 {
    public final /* synthetic */ yy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy(yy yyVar) {
        super(yyVar.c);
        this.d = yyVar;
    }

    @Override // defpackage.bx4
    public final Object a(int i2) {
        return this.d.b[i2];
    }

    @Override // defpackage.bx4
    public final void b(int i2) {
        this.d.b(i2);
    }
}
