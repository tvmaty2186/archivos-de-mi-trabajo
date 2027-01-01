package coil.compose;

import defpackage.d12;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.jm9;
import defpackage.m55;
import defpackage.m96;
import defpackage.mm9;
import defpackage.tn2;
import defpackage.un2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements ir3 {
    public final /* synthetic */ ir3 a;

    public d(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1;
        if (continuation instanceof AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) {
            asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 = (AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) continuation;
            int i2 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 = new AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1(this, continuation);
            }
        } else {
            asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 = new AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1(this, continuation);
        }
        Object obj2 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label;
        jm9 jm9Var = null;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            long j = ((mm9) obj).a;
            d12 tn2Var = un2.q;
            if (j == mm9.c) {
                jm9Var = jm9.c;
            } else if (mm9.d(j) >= 0.5d && mm9.b(j) >= 0.5d) {
                float fD = mm9.d(j);
                d12 tn2Var2 = (Float.isInfinite(fD) || Float.isNaN(fD)) ? tn2Var : new tn2(m96.c(mm9.d(j)));
                float fB = mm9.b(j);
                if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                    tn2Var = new tn2(m96.c(mm9.b(j)));
                }
                jm9Var = new jm9(tn2Var2, tn2Var);
            }
            if (jm9Var != null) {
                asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label = 1;
                if (this.a.emit(jm9Var, asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}
