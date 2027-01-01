package defpackage;

import com.newleaf.app.android.victor.base.BaseResp;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class lr3 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ lr3(int i2, Ref$ObjectRef ref$ObjectRef) {
        this.a = i2;
        this.b = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        switch (i2) {
            case 0:
                BaseResp baseResp = (BaseResp) obj;
                ref$ObjectRef.element = baseResp != null ? baseResp.data : 0;
                return Unit.a;
            default:
                if (ref$ObjectRef.element == r32.f4007i) {
                    ref$ObjectRef.element = obj;
                    return Unit.a;
                }
                zg0.p("Flow has more than one element");
                return null;
        }
    }
}
