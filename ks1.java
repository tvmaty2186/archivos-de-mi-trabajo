package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ks1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    public static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z) {
        Boolean bool = Boolean.FALSE;
        int i2 = 16;
        boolean zBooleanValue = ((Boolean) coroutineContext.fold(bool, new xo(i2))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) coroutineContext2.fold(bool, new xo(i2))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return coroutineContext.plus(coroutineContext2);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new xo(ref$ObjectRef, z));
        if (zBooleanValue2) {
            ref$ObjectRef.element = ((CoroutineContext) ref$ObjectRef.element).fold(emptyCoroutineContext, new xo(18));
        }
        return coroutineContext3.plus((CoroutineContext) ref$ObjectRef.element);
    }

    public static final CoroutineContext b(ws1 ws1Var, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextA = a(ws1Var.getE(), coroutineContext, true);
        pa2 pa2Var = ow2.a;
        return (coroutineContextA == pa2Var || coroutineContextA.get(d.o9) != null) ? coroutineContextA : coroutineContextA.plus(pa2Var);
    }

    public static final kra c(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        kra kraVar = null;
        if (!(continuation instanceof CoroutineStackFrame)) {
            return null;
        }
        if (coroutineContext.get(lra.a) != null) {
            CoroutineStackFrame callerFrame = (CoroutineStackFrame) continuation;
            while (!(callerFrame instanceof a) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof kra) {
                    kraVar = (kra) callerFrame;
                    break;
                }
            }
            if (kraVar != null) {
                kraVar.C0(coroutineContext, obj);
            }
        }
        return kraVar;
    }
}
