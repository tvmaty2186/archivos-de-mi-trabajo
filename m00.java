package defpackage;

import coil.compose.d;
import coil.compose.f;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.y;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m00 implements gr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gr3 b;

    public /* synthetic */ m00(gr3 gr3Var, int i2) {
        this.a = i2;
        this.b = gr3Var;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objCollect = this.b.collect(new d(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            case 1:
                Object objCollect2 = this.b.collect(new f(ir3Var), continuation);
                return objCollect2 == m55.getCOROUTINE_SUSPENDED() ? objCollect2 : Unit.a;
            case 2:
                Object objCollect3 = this.b.collect(new m(new Ref$IntRef(), ir3Var), continuation);
                return objCollect3 == m55.getCOROUTINE_SUSPENDED() ? objCollect3 : Unit.a;
            default:
                Object objCollect4 = this.b.collect(new y(ir3Var), continuation);
                return objCollect4 == m55.getCOROUTINE_SUSPENDED() ? objCollect4 : Unit.a;
        }
    }
}
