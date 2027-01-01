package kotlinx.coroutines.channels;

import defpackage.b88;
import defpackage.e88;
import defpackage.j2b;
import defpackage.m55;
import defpackage.x78;
import defpackage.xj6;
import defpackage.zz0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(e88 e88Var, Function0 function0, Continuation continuation) {
        ProduceKt$awaitClose$1 produceKt$awaitClose$1;
        if (continuation instanceof ProduceKt$awaitClose$1) {
            produceKt$awaitClose$1 = (ProduceKt$awaitClose$1) continuation;
            int i2 = produceKt$awaitClose$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                produceKt$awaitClose$1.label = i2 - Integer.MIN_VALUE;
            } else {
                produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(continuation);
            }
        } else {
            produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(continuation);
        }
        Object obj = produceKt$awaitClose$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = produceKt$awaitClose$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                if (produceKt$awaitClose$1.getContext().get(xj6.f4567h) != e88Var) {
                    j2b.h("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                produceKt$awaitClose$1.L$0 = e88Var;
                produceKt$awaitClose$1.L$1 = function0;
                produceKt$awaitClose$1.label = 1;
                zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(produceKt$awaitClose$1));
                zz0Var.v();
                ((b88) e88Var).e(new x78(zz0Var, 0));
                Object objS = zz0Var.s();
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(produceKt$awaitClose$1);
                }
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function0 = (Function0) produceKt$awaitClose$1.L$1;
                kotlin.b.b(obj);
            }
            function0.invoke();
            return Unit.a;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }
}
