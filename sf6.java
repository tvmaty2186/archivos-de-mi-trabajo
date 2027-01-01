package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class sf6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ tf6 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ ew5 d;
    public final /* synthetic */ xd6 e;

    public /* synthetic */ sf6(tf6 tf6Var, Pair pair, ew5 ew5Var, xd6 xd6Var, int i2) {
        this.a = i2;
        this.b = tf6Var;
        this.c = pair;
        this.d = ew5Var;
        this.e = xd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        xd6 xd6Var = this.e;
        ew5 ew5Var = this.d;
        Pair pair = this.c;
        tf6 tf6Var = this.b;
        switch (i2) {
            case 0:
                ((q52) tf6Var.b.j).e(((Integer) pair.first).intValue(), (xe6) pair.second, ew5Var, xd6Var);
                break;
            default:
                ((q52) tf6Var.b.j).x(((Integer) pair.first).intValue(), (xe6) pair.second, ew5Var, xd6Var);
                break;
        }
    }
}
