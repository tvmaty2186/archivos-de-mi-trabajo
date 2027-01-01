package defpackage;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class du8 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fu8 b;

    public /* synthetic */ du8(fu8 fu8Var, int i2) {
        this.a = i2;
        this.b = fu8Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        fu8 fu8Var = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                errException.getClass();
                fu8Var.f2800h.setValue(UIStatus.STATE_REQUEST_ERROR);
                break;
            default:
                errException.getClass();
                fu8Var.n = false;
                fu8Var.m();
                fu8Var.k.setValue(UIStatus.STATE_REQUEST_ERROR);
                break;
        }
        return Unit.a;
    }
}
