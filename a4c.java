package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a4c implements u6c {
    public final /* synthetic */ ws1 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;

    public a4c(Object obj, ws1 ws1Var, long j) {
        this.b = obj;
        this.c = j;
        this.a = ws1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h49
    public final void p() {
        h54 h54Var = new h54((i54) ((jw0) this.b));
        long j = this.c;
        h54Var.a = j;
        h54Var.b = System.currentTimeMillis() + j;
        long j2 = h54Var.a;
        if (j2 <= 0) {
            gra.a(h54Var);
            return;
        }
        gra.a.getClass();
        try {
            if (h54Var instanceof qz0) {
                ((qz0) h54Var).a(false);
            }
        } catch (Throwable unused) {
        }
        foa.a.postDelayed(h54Var, j2);
    }
}
