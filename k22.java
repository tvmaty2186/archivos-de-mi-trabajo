package defpackage;

import androidx.datastore.core.f;
import com.google.firebase.sessions.d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k22 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k22(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj2;
                if (fVar.f212h.f() instanceof rn3) {
                    return Unit.a;
                }
                Object objE = f.e(fVar, true, continuation);
                return objE == m55.getCOROUTINE_SUSPENDED() ? objE : Unit.a;
            default:
                ((d) obj2).c.set((xo3) obj);
                return Unit.a;
        }
    }
}
