package defpackage;

import io.bidmachine.rendering.internal.controller.a;
import io.bidmachine.rendering.internal.controller.c;
import io.bidmachine.rendering.internal.view.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class k3c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ f b;

    public /* synthetic */ k3c(f fVar, int i2) {
        this.a = i2;
        this.b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                int i3 = f.e;
                fVar.getClass();
                fVar.removeAllViews();
                break;
            default:
                int i4 = f.e;
                r3c r3cVar = fVar.d;
                if (r3cVar != null) {
                    c cVar = ((a) r3cVar).a;
                    if (cVar.e.c(true)) {
                        cVar.b.a(cVar);
                        break;
                    }
                }
                break;
        }
    }
}
