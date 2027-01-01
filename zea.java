package defpackage;

import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zea implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Toolbar b;

    public /* synthetic */ zea(Toolbar toolbar, int i2) {
        this.a = i2;
        this.b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Toolbar toolbar = this.b;
        switch (i2) {
            case 0:
                j jVar = toolbar.M;
                qh6 qh6Var = jVar == null ? null : jVar.b;
                if (qh6Var != null) {
                    qh6Var.collapseActionView();
                }
                break;
            default:
                toolbar.n();
                break;
        }
    }
}
