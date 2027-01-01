package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vs implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ws b;

    public /* synthetic */ vs(ws wsVar, int i2) {
        this.a = i2;
        this.b = wsVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ws wsVar = this.b;
        switch (i2) {
            case 0:
                if (!wsVar.e && !wsVar.d) {
                    wsVar.d = true;
                    long j = wsVar.a;
                    if (j > 0) {
                        wsVar.c.postDelayed(wsVar.f, j);
                    }
                }
                break;
            default:
                wsVar.e = true;
                wsVar.c.removeCallbacks(wsVar.f);
                break;
        }
        return Unit.a;
    }
}
