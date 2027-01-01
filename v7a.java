package defpackage;

import com.facebook.react.runtime.internal.bolts.ExecutorException;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v7a implements ar1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ph6 b;
    public final /* synthetic */ ar1 c;
    public final /* synthetic */ Executor d;

    public /* synthetic */ v7a(ph6 ph6Var, ar1 ar1Var, Executor executor, int i2) {
        this.a = i2;
        this.b = ph6Var;
        this.c = ar1Var;
        this.d = executor;
    }

    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        int i2 = this.a;
        Executor executor = this.d;
        ar1 ar1Var = this.c;
        ph6 ph6Var = this.b;
        switch (i2) {
            case 0:
                b8a b8aVar2 = b8a.g;
                ds8.a(ph6Var, ar1Var, b8aVar, executor);
                break;
            default:
                b8a b8aVar3 = b8a.g;
                try {
                    executor.execute(new a8a(ar1Var, b8aVar, ph6Var, 1));
                } catch (Exception e) {
                    ph6Var.l(new ExecutorException(e));
                }
                break;
        }
        return Unit.a;
    }
}
