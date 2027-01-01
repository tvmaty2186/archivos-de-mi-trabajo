package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gub implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ qr5 b;
    public final /* synthetic */ jq7 c;

    public /* synthetic */ gub(qr5 qr5Var, jq7 jq7Var, int i2) {
        this.a = i2;
        this.b = qr5Var;
        this.c = jq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        jq7 jq7Var = this.c;
        qr5 qr5Var = this.b;
        switch (i2) {
            case 0:
                qr5Var.a(jq7Var);
                break;
            default:
                qr5Var.c(jq7Var);
                break;
        }
    }
}
