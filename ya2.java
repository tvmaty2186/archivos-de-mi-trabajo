package defpackage;

import androidx.fragment.app.d0;
import androidx.fragment.app.g;
import androidx.fragment.app.w;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ya2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ d0 b;
    public final /* synthetic */ g c;

    public /* synthetic */ ya2(d0 d0Var, g gVar, int i2) {
        this.a = i2;
        this.b = d0Var;
        this.c = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        g gVar = this.c;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                if (w.J(2)) {
                    Objects.toString(d0Var);
                }
                d0Var.c(gVar);
                break;
            default:
                if (w.J(2)) {
                    Objects.toString(d0Var);
                }
                d0Var.c(gVar);
                break;
        }
    }
}
