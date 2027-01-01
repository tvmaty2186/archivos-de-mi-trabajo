package defpackage;

import androidx.fragment.app.d0;
import androidx.fragment.app.h;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ta2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;
    public final /* synthetic */ d0 c;

    public /* synthetic */ ta2(h hVar, d0 d0Var, int i2) {
        this.a = i2;
        this.b = hVar;
        this.c = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        d0 d0Var = this.c;
        h hVar = this.b;
        switch (i2) {
            case 0:
                hVar.a(d0Var);
                break;
            default:
                hVar.b.remove(d0Var);
                hVar.c.remove(d0Var);
                break;
        }
    }
}
