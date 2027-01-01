package defpackage;

import io.adjoe.foundation.x1;
import io.adjoe.foundation.y1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l7c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ y1 b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ l7c(y1 y1Var, Function0 function0, int i2) {
        this.a = i2;
        this.b = y1Var;
        this.c = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                x1.a(this.b, this.c);
                break;
            default:
                x1.b(this.b, this.c);
                break;
        }
    }
}
