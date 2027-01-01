package kotlinx.coroutines.flow;

import defpackage.abc;
import defpackage.as6;
import defpackage.b17;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.d67;
import defpackage.dk9;
import defpackage.dv9;
import defpackage.e94;
import defpackage.ek9;
import defpackage.en8;
import defpackage.g54;
import defpackage.gha;
import defpackage.gn8;
import defpackage.gr3;
import defpackage.gs3;
import defpackage.hca;
import defpackage.hs3;
import defpackage.hx2;
import defpackage.ir3;
import defpackage.is3;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.lr3;
import defpackage.m55;
import defpackage.mz;
import defpackage.nd3;
import defpackage.o41;
import defpackage.qh1;
import defpackage.r32;
import defpackage.u44;
import defpackage.ws1;
import defpackage.x39;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.y02;
import defpackage.yt9;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ir3 ir3Var, Object obj, Object obj2, ContinuationImpl continuationImpl) {
        FlowKt__LimitKt$emitAbort$1 flowKt__LimitKt$emitAbort$1;
        if (continuationImpl instanceof FlowKt__LimitKt$emitAbort$1) {
            flowKt__LimitKt$emitAbort$1 = (FlowKt__LimitKt$emitAbort$1) continuationImpl;
            int i2 = flowKt__LimitKt$emitAbort$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$emitAbort$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$emitAbort$1 = new FlowKt__LimitKt$emitAbort$1(continuationImpl);
            }
        } else {
            flowKt__LimitKt$emitAbort$1 = new FlowKt__LimitKt$emitAbort$1(continuationImpl);
        }
        Object obj3 = flowKt__LimitKt$emitAbort$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__LimitKt$emitAbort$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj3);
            flowKt__LimitKt$emitAbort$1.L$0 = obj2;
            flowKt__LimitKt$emitAbort$1.label = 1;
            if (ir3Var.emit(obj, flowKt__LimitKt$emitAbort$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = flowKt__LimitKt$emitAbort$1.L$0;
            kotlin.b.b(obj3);
        }
        throw new AbortFlowException(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(hca hcaVar, u44 u44Var, Throwable th, ContinuationImpl continuationImpl) {
        FlowKt__EmittersKt$invokeSafely$1 flowKt__EmittersKt$invokeSafely$1;
        if (continuationImpl instanceof FlowKt__EmittersKt$invokeSafely$1) {
            flowKt__EmittersKt$invokeSafely$1 = (FlowKt__EmittersKt$invokeSafely$1) continuationImpl;
            int i2 = flowKt__EmittersKt$invokeSafely$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$invokeSafely$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(continuationImpl);
            }
        } else {
            flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(continuationImpl);
        }
        Object obj = flowKt__EmittersKt$invokeSafely$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__EmittersKt$invokeSafely$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                flowKt__EmittersKt$invokeSafely$1.L$0 = th;
                flowKt__EmittersKt$invokeSafely$1.label = 1;
                if (u44Var.invoke(hcaVar, th, flowKt__EmittersKt$invokeSafely$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = (Throwable) flowKt__EmittersKt$invokeSafely$1.L$0;
                kotlin.b.b(obj);
            }
            return Unit.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                nd3.a(th2, th);
            }
            throw th2;
        }
    }

    public static gr3 c(gr3 gr3Var, int i2) {
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        if (i2 < 0 && i2 != -2 && i2 != -1) {
            gha.i(dv9.h("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i2));
            return null;
        }
        if (i2 == -1) {
            bufferOverflow = BufferOverflow.DROP_OLDEST;
            i2 = 0;
        }
        int i3 = i2;
        BufferOverflow bufferOverflow2 = bufferOverflow;
        return gr3Var instanceof g54 ? ki1.q((g54) gr3Var, null, i3, bufferOverflow2, 1) : new o41(gr3Var, null, i3, bufferOverflow2, 2);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object d(gr3 gr3Var, ir3 ir3Var, ContinuationImpl continuationImpl) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$1 flowKt__ErrorsKt$catchImpl$1;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        xh5 xh5Var;
        CancellationException cancellationExceptionZ;
        if (continuationImpl instanceof FlowKt__ErrorsKt$catchImpl$1) {
            flowKt__ErrorsKt$catchImpl$1 = (FlowKt__ErrorsKt$catchImpl$1) continuationImpl;
            int i2 = flowKt__ErrorsKt$catchImpl$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(continuationImpl);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(continuationImpl);
        }
        Object obj = flowKt__ErrorsKt$catchImpl$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__ErrorsKt$catchImpl$1.label;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ErrorsKt$catchImpl$1.L$0;
            try {
                kotlin.b.b(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
                th = (Throwable) ref$ObjectRef.element;
                if (th == null) {
                    if (th == null) {
                        return th;
                    }
                    if (th instanceof CancellationException) {
                        nd3.a(th, th);
                        throw th;
                    }
                    nd3.a(th, th);
                    throw th;
                }
                if (th == null) {
                    return th;
                }
                if (th instanceof CancellationException) {
                    nd3.a(th, th);
                    throw th;
                }
                nd3.a(th, th);
                throw th;
                throw th;
            }
        }
        Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
        try {
            ir3 kVar = new k(ir3Var, ref$ObjectRefO);
            flowKt__ErrorsKt$catchImpl$1.L$0 = ref$ObjectRefO;
            flowKt__ErrorsKt$catchImpl$1.label = 1;
            if (gr3Var.collect(kVar, flowKt__ErrorsKt$catchImpl$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            ref$ObjectRef = ref$ObjectRefO;
            th = (Throwable) ref$ObjectRef.element;
            if ((th == null && th.equals(th)) || ((xh5Var = (xh5) flowKt__ErrorsKt$catchImpl$1.getContext().get(xj6.f4567h)) != null && xh5Var.isCancelled() && (cancellationExceptionZ = xh5Var.Z()) != null && cancellationExceptionZ.equals(th))) {
                throw th;
            }
            if (th == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                nd3.a(th, th);
                throw th;
            }
            nd3.a(th, th);
            throw th;
        }
    }

    public static final Object e(gr3 gr3Var, Continuation continuation) {
        Object objCollect = gr3Var.collect(d67.a, continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }

    public static final Object f(gr3 gr3Var, Function2 function2, Continuation continuation) {
        Object objE = e(c(p(gr3Var, function2), 0), continuation);
        return objE == m55.getCOROUTINE_SUSPENDED() ? objE : Unit.a;
    }

    public static final gr3 g(gr3 gr3Var) {
        return ((gr3Var instanceof cv9) || (gr3Var instanceof hx2)) ? gr3Var : new hx2(gr3Var);
    }

    public static final Object h(gr3 gr3Var, ir3 ir3Var, ContinuationImpl continuationImpl) throws Throwable {
        if (ir3Var instanceof hca) {
            throw ((hca) ir3Var).a;
        }
        Object objCollect = gr3Var.collect(ir3Var, continuationImpl);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:13:0x0037, B:25:0x0062, B:29:0x0077, B:31:0x007f, B:20:0x0053, B:24:0x005e), top: B:47:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0091 -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object i(defpackage.ir3 r7, defpackage.m41 r8, boolean r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L57
            if (r2 == r5) goto L45
            if (r2 != r4) goto L3f
            boolean r9 = r0.Z$0
            java.lang.Object r7 = r0.L$2
            et0 r7 = (defpackage.et0) r7
            java.lang.Object r8 = r0.L$1
            m41 r8 = (defpackage.m41) r8
            java.lang.Object r2 = r0.L$0
            ir3 r2 = (defpackage.ir3) r2
            kotlin.b.b(r10)     // Catch: java.lang.Throwable -> L3d
        L3a:
            r10 = r7
            r7 = r2
            goto L62
        L3d:
            r7 = move-exception
            goto L9c
        L3f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r3
        L45:
            boolean r9 = r0.Z$0
            java.lang.Object r7 = r0.L$2
            et0 r7 = (defpackage.et0) r7
            java.lang.Object r8 = r0.L$1
            m41 r8 = (defpackage.m41) r8
            java.lang.Object r2 = r0.L$0
            ir3 r2 = (defpackage.ir3) r2
            kotlin.b.b(r10)     // Catch: java.lang.Throwable -> L3d
            goto L77
        L57:
            kotlin.b.b(r10)
            boolean r10 = r7 instanceof defpackage.hca
            if (r10 != 0) goto La4
            et0 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L3d
        L62:
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L3d
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L3d
            r0.L$2 = r10     // Catch: java.lang.Throwable -> L3d
            r0.Z$0 = r9     // Catch: java.lang.Throwable -> L3d
            r0.label = r5     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L3d
            if (r2 != r1) goto L73
            goto L93
        L73:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L77:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L3d
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L3d
            if (r10 == 0) goto L94
            java.lang.Object r10 = r7.d()     // Catch: java.lang.Throwable -> L3d
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L3d
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L3d
            r0.L$2 = r7     // Catch: java.lang.Throwable -> L3d
            r0.Z$0 = r9     // Catch: java.lang.Throwable -> L3d
            r0.label = r4     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L3d
            if (r10 != r1) goto L3a
        L93:
            return r1
        L94:
            if (r9 == 0) goto L99
            r8.h(r3)
        L99:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L9c:
            throw r7     // Catch: java.lang.Throwable -> L9d
        L9d:
            r10 = move-exception
            if (r9 == 0) goto La3
            defpackage.xz8.e(r8, r7)
        La3:
            throw r10
        La4:
            hca r7 = (defpackage.hca) r7
            java.lang.Throwable r7 = r7.a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.e.i(ir3, m41, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, ra2] */
    public static final Object j(gr3 gr3Var, Continuation continuation) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        ir3 ir3Var;
        ?? r0 = r32.f4007i;
        if (continuation instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) continuation;
            int i2 = flowKt__ReduceKt$first$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuation);
            }
        } else {
            flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuation);
        }
        Object obj = flowKt__ReduceKt$first$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__ReduceKt$first$1.label;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ref$ObjectRefO.element = r0;
            ir3 hs3Var = new hs3(ref$ObjectRefO);
            try {
                flowKt__ReduceKt$first$1.L$0 = ref$ObjectRefO;
                flowKt__ReduceKt$first$1.L$1 = hs3Var;
                flowKt__ReduceKt$first$1.label = 1;
                if (gr3Var.collect(hs3Var, flowKt__ReduceKt$first$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ref$ObjectRef = ref$ObjectRefO;
            } catch (AbortFlowException e2) {
                ref$ObjectRef = ref$ObjectRefO;
                e = e2;
                ir3Var = hs3Var;
                if (e.owner == ir3Var) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__ReduceKt$first$1.getContext());
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ir3Var = (hs3) flowKt__ReduceKt$first$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$1.L$0;
            try {
                kotlin.b.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.owner == ir3Var) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__ReduceKt$first$1.getContext());
            }
        }
        T t = ref$ObjectRef.element;
        if (t != r0) {
            return t;
        }
        qh1.d("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, ra2] */
    public static final Object k(gr3 gr3Var, Function2 function2, Continuation continuation) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        ir3 ir3Var;
        ?? r0 = r32.f4007i;
        if (continuation instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) continuation;
            int i2 = flowKt__ReduceKt$first$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuation);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuation);
        }
        Object obj = flowKt__ReduceKt$first$3.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__ReduceKt$first$3.label;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ref$ObjectRefO.element = r0;
            ir3 vVar = new v(function2, ref$ObjectRefO);
            try {
                flowKt__ReduceKt$first$3.L$0 = ref$ObjectRefO;
                flowKt__ReduceKt$first$3.L$1 = vVar;
                flowKt__ReduceKt$first$3.label = 1;
                if (gr3Var.collect(vVar, flowKt__ReduceKt$first$3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ref$ObjectRef = ref$ObjectRefO;
            } catch (AbortFlowException e2) {
                ref$ObjectRef = ref$ObjectRefO;
                e = e2;
                ir3Var = vVar;
                if (e.owner == ir3Var) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__ReduceKt$first$3.getContext());
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ir3Var = (v) flowKt__ReduceKt$first$3.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$3.L$0;
            try {
                kotlin.b.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.owner == ir3Var) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__ReduceKt$first$3.getContext());
            }
        }
        T t = ref$ObjectRef.element;
        if (t != r0) {
            return t;
        }
        qh1.d("Expected at least one element matching the predicate");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(gr3 gr3Var, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$firstOrNull$1 flowKt__ReduceKt$firstOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        ir3 ir3Var;
        if (continuationImpl instanceof FlowKt__ReduceKt$firstOrNull$1) {
            flowKt__ReduceKt$firstOrNull$1 = (FlowKt__ReduceKt$firstOrNull$1) continuationImpl;
            int i2 = flowKt__ReduceKt$firstOrNull$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$firstOrNull$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__ReduceKt$firstOrNull$1.label;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ir3 is3Var = new is3(ref$ObjectRefO);
            try {
                flowKt__ReduceKt$firstOrNull$1.L$0 = ref$ObjectRefO;
                flowKt__ReduceKt$firstOrNull$1.L$1 = is3Var;
                flowKt__ReduceKt$firstOrNull$1.label = 1;
                if (gr3Var.collect(is3Var, flowKt__ReduceKt$firstOrNull$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ref$ObjectRef = ref$ObjectRefO;
            } catch (AbortFlowException e2) {
                ref$ObjectRef = ref$ObjectRefO;
                e = e2;
                ir3Var = is3Var;
                if (e.owner == ir3Var) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__ReduceKt$firstOrNull$1.getContext());
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ir3Var = (is3) flowKt__ReduceKt$firstOrNull$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$firstOrNull$1.L$0;
            try {
                kotlin.b.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.owner == ir3Var) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__ReduceKt$firstOrNull$1.getContext());
            }
        }
        return ref$ObjectRef.element;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(gr3 gr3Var, Function2 function2, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$firstOrNull$3 flowKt__ReduceKt$firstOrNull$3;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        ir3 ir3Var;
        if (continuationImpl instanceof FlowKt__ReduceKt$firstOrNull$3) {
            flowKt__ReduceKt$firstOrNull$3 = (FlowKt__ReduceKt$firstOrNull$3) continuationImpl;
            int i2 = flowKt__ReduceKt$firstOrNull$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$3.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$3 = new FlowKt__ReduceKt$firstOrNull$3(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$3 = new FlowKt__ReduceKt$firstOrNull$3(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$firstOrNull$3.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__ReduceKt$firstOrNull$3.label;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ir3 wVar = new w(function2, ref$ObjectRefO);
            try {
                flowKt__ReduceKt$firstOrNull$3.L$0 = ref$ObjectRefO;
                flowKt__ReduceKt$firstOrNull$3.L$1 = wVar;
                flowKt__ReduceKt$firstOrNull$3.label = 1;
                if (gr3Var.collect(wVar, flowKt__ReduceKt$firstOrNull$3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ref$ObjectRef = ref$ObjectRefO;
            } catch (AbortFlowException e2) {
                ref$ObjectRef = ref$ObjectRefO;
                e = e2;
                ir3Var = wVar;
                if (e.owner == ir3Var) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__ReduceKt$firstOrNull$3.getContext());
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ir3Var = (w) flowKt__ReduceKt$firstOrNull$3.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$firstOrNull$3.L$0;
            try {
                kotlin.b.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.owner == ir3Var) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__ReduceKt$firstOrNull$3.getContext());
            }
        }
        return ref$ObjectRef.element;
    }

    public static final gr3 n(gr3 gr3Var, CoroutineContext coroutineContext) {
        if (coroutineContext.get(xj6.f4567h) != null) {
            kd4.g(coroutineContext, "Flow context cannot contain job in it. Had ");
            return null;
        }
        if (coroutineContext.equals(EmptyCoroutineContext.INSTANCE)) {
            return gr3Var;
        }
        return gr3Var instanceof g54 ? ki1.q((g54) gr3Var, coroutineContext, 0, null, 6) : new o41(gr3Var, coroutineContext, 0, null, 12);
    }

    public static final yt9 o(gr3 gr3Var, ws1 ws1Var) {
        return ki1.C(ws1Var, null, null, new FlowKt__CollectKt$launchIn$1(gr3Var, null), 3);
    }

    public static final kotlinx.coroutines.flow.internal.d p(gr3 gr3Var, Function2 function2) {
        int i2 = gs3.a;
        return new kotlinx.coroutines.flow.internal.d(new FlowKt__MergeKt$mapLatest$1(function2, null), gr3Var, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final kotlinx.coroutines.flow.internal.e q(gr3... gr3VarArr) {
        int i2 = gs3.a;
        return new kotlinx.coroutines.flow.internal.e(gr3VarArr.length == 0 ? EmptyList.INSTANCE : new mz(gr3VarArr, 0));
    }

    public static final bs3 r(as6 as6Var, Function2 function2) {
        return new bs3(as6Var, function2, 1);
    }

    public static final en8 s(int i2, ws1 ws1Var, gr3 gr3Var) {
        b17 b17VarD = l8c.d(gr3Var, i2);
        b0 b0VarC = e94.c(i2, b17VarD.b, (BufferOverflow) b17VarD.d);
        ki1.B(ws1Var, (CoroutineContext) b17VarD.e, CoroutineStart.DEFAULT, new FlowKt__ShareKt$launchSharing$1(dk9.a, (gr3) b17VarD.c, b0VarC, e94.g, null));
        return new en8(b0VarC);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, ra2] */
    public static final Object t(gr3 gr3Var, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$single$1 flowKt__ReduceKt$single$1;
        Ref$ObjectRef ref$ObjectRef;
        ?? r0 = r32.f4007i;
        if (continuationImpl instanceof FlowKt__ReduceKt$single$1) {
            flowKt__ReduceKt$single$1 = (FlowKt__ReduceKt$single$1) continuationImpl;
            int i2 = flowKt__ReduceKt$single$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$single$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$single$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__ReduceKt$single$1.label;
        int i4 = 1;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ref$ObjectRefO.element = r0;
            ir3 lr3Var = new lr3(i4, ref$ObjectRefO);
            flowKt__ReduceKt$single$1.L$0 = ref$ObjectRefO;
            flowKt__ReduceKt$single$1.label = 1;
            if (gr3Var.collect(lr3Var, flowKt__ReduceKt$single$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$single$1.L$0;
            kotlin.b.b(obj);
        }
        T t = ref$ObjectRef.element;
        if (t != r0) {
            return t;
        }
        qh1.d("Flow is empty");
        return null;
    }

    public static final gn8 u(gr3 gr3Var, ws1 ws1Var, ek9 ek9Var, Object obj) {
        b17 b17VarD = l8c.d(gr3Var, 1);
        f0 f0VarD = abc.d(obj);
        ki1.B(ws1Var, (CoroutineContext) b17VarD.e, ek9Var.equals(dk9.a) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(ek9Var, (gr3) b17VarD.c, f0VarD, obj, null));
        return new gn8(f0VarD);
    }

    public static final x39 v(gr3 gr3Var, u44 u44Var) {
        return new x39(new FlowKt__LimitKt$transformWhile$1(gr3Var, u44Var, null));
    }
}
