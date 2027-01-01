package kotlinx.coroutines.flow.internal;

import defpackage.gr3;
import defpackage.ir3;
import defpackage.jr3;
import defpackage.m55;
import defpackage.u44;
import defpackage.xz8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class g {
    public static final Object a(gr3[] gr3VarArr, Function0 function0, u44 u44Var, ir3 ir3Var, Continuation continuation) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(gr3VarArr, function0, u44Var, ir3Var, null);
        jr3 jr3Var = new jr3(continuation, continuation.getContext());
        Object objN = xz8.N(jr3Var, true, jr3Var, combineKt$combineInternal$2);
        if (objN == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objN == m55.getCOROUTINE_SUSPENDED() ? objN : Unit.a;
    }
}
