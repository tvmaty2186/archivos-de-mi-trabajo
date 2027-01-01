package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ly0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pz2 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Map d;

    public /* synthetic */ ly0(int i2, int i3, pz2 pz2Var, Map map) {
        this.a = i3;
        this.b = pz2Var;
        this.c = i2;
        this.d = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.o.l(this.b, this.c, this.d);
                break;
            default:
                this.b.o.a(this.b, this.c, this.d);
                break;
        }
    }
}
