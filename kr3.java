package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kr3 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y78 b;

    public /* synthetic */ kr3(y78 y78Var, int i2) {
        this.a = i2;
        this.b = y78Var;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.a) {
            case 0:
                ((z78) this.b).setValue(obj);
                break;
            case 1:
                ((z78) this.b).setValue(obj);
                break;
            case 2:
                ((z78) this.b).setValue(obj);
                break;
            default:
                ((z78) this.b).setValue(obj);
                break;
        }
        return Unit.a;
    }
}
