package androidx.compose.animation.core;

import androidx.compose.animation.EnterExitState;
import defpackage.ah6;
import defpackage.al1;
import defpackage.ax2;
import defpackage.bo3;
import defpackage.bx2;
import defpackage.co;
import defpackage.dv9;
import defpackage.ee6;
import defpackage.fja;
import defpackage.fo;
import defpackage.gc1;
import defpackage.hl;
import defpackage.hn6;
import defpackage.hya;
import defpackage.ib9;
import defpackage.il;
import defpackage.j2b;
import defpackage.kja;
import defpackage.lja;
import defpackage.lo;
import defpackage.m55;
import defpackage.rn;
import defpackage.s7a;
import defpackage.sa2;
import defpackage.ve9;
import defpackage.zk1;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:74:0x019d  */
    /* JADX WARN: Code duplicated, block: B:77:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [T, co] */
    public static final Object a(final fo foVar, rn rnVar, long j, final Function1 function1, ContinuationImpl continuationImpl) {
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$4;
        final Ref$ObjectRef ref$ObjectRef;
        final fo foVar2;
        fo foVar3;
        Ref$ObjectRef ref$ObjectRef2;
        Object objI;
        Function1 function2;
        s7a s7aVar;
        co coVar;
        co coVar2;
        rn rnVar2;
        Object objI2;
        gc1 gc1Var = gc1.c;
        if (continuationImpl instanceof SuspendAnimationKt$animate$4) {
            suspendAnimationKt$animate$4 = (SuspendAnimationKt$animate$4) continuationImpl;
            int i2 = suspendAnimationKt$animate$4.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                suspendAnimationKt$animate$4.label = i2 - Integer.MIN_VALUE;
            } else {
                suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuationImpl);
            }
        } else {
            suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuationImpl);
        }
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$5 = suspendAnimationKt$animate$4;
        Object obj = suspendAnimationKt$animate$5.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = suspendAnimationKt$animate$5.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            final s7a s7aVar2 = (s7a) rnVar;
            final Object objB = s7aVar2.b(0L);
            final lo loVarC = s7aVar2.c(0L);
            ref$ObjectRef = new Ref$ObjectRef();
            if (j == Long.MIN_VALUE) {
                try {
                    final float f = f(suspendAnimationKt$animate$5.getContext());
                    foVar2 = foVar;
                    try {
                        final Function1<Long, Unit> function3 = new Function1<Long, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            /* JADX WARN: Type inference failed for: r1v0, types: [T, co] */
                            public final void invoke(long j2) {
                                Ref$ObjectRef<co> ref$ObjectRef3 = ref$ObjectRef;
                                Object obj2 = objB;
                                s7a s7aVar3 = (s7a) s7aVar2;
                                ah6 ah6Var = s7aVar3.b;
                                lo loVar = loVarC;
                                Object obj3 = s7aVar3.d;
                                final fo foVar4 = foVar2;
                                ?? coVar3 = new co(obj2, ah6Var, loVar, j2, obj3, j2, new Function0<Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6.1
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m18invoke() {
                                        foVar4.f = false;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m18invoke();
                                        return Unit.a;
                                    }
                                });
                                d.e(coVar3, j2, f, s7aVar2, foVar2, function1);
                                ref$ObjectRef3.element = coVar3;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke(((Number) obj2).longValue());
                                return Unit.a;
                            }
                        };
                        ref$ObjectRef2 = ref$ObjectRef;
                        try {
                            suspendAnimationKt$animate$5.L$0 = foVar2;
                            suspendAnimationKt$animate$5.L$1 = s7aVar2;
                            suspendAnimationKt$animate$5.L$2 = function1;
                            suspendAnimationKt$animate$5.L$3 = ref$ObjectRef2;
                            suspendAnimationKt$animate$5.label = 1;
                            if (!s7aVar2.a.G()) {
                                objI = hya.D(suspendAnimationKt$animate$5.getContext()).i(new Function1<Long, Object>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        return invoke(((Number) obj2).longValue());
                                    }

                                    public final Object invoke(long j2) {
                                        return function3.invoke(Long.valueOf(j2));
                                    }
                                }, suspendAnimationKt$animate$5);
                            } else {
                                if (suspendAnimationKt$animate$5.getContext().get(gc1Var) != null) {
                                    throw new ClassCastException();
                                }
                                objI = hya.D(suspendAnimationKt$animate$5.getContext()).i(function3, suspendAnimationKt$animate$5);
                            }
                            if (objI != coroutine_suspended) {
                                foVar3 = foVar2;
                                function2 = function1;
                                s7aVar = s7aVar2;
                                ref$ObjectRef = ref$ObjectRef2;
                                rnVar2 = s7aVar;
                            }
                            return coroutine_suspended;
                        } catch (CancellationException e) {
                            e = e;
                            foVar3 = foVar2;
                            ref$ObjectRef = ref$ObjectRef2;
                            coVar = (co) ref$ObjectRef.element;
                            if (coVar != null) {
                                coVar.f464h.setValue(Boolean.FALSE);
                            }
                            coVar2 = (co) ref$ObjectRef.element;
                            if (coVar2 != null) {
                                foVar3.f = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e2) {
                        e = e2;
                        foVar3 = foVar2;
                        coVar = (co) ref$ObjectRef.element;
                        if (coVar != null) {
                            coVar.f464h.setValue(Boolean.FALSE);
                        }
                        coVar2 = (co) ref$ObjectRef.element;
                        if (coVar2 != null) {
                            foVar3.f = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    foVar2 = foVar;
                }
            } else {
                ref$ObjectRef2 = ref$ObjectRef;
                try {
                    ?? coVar3 = new co(objB, s7aVar2.b, loVarC, j, s7aVar2.d, j, new Function0<Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$7
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m19invoke() {
                            foVar.f = false;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m19invoke();
                            return Unit.a;
                        }
                    });
                    e(coVar3, j, f(suspendAnimationKt$animate$5.getContext()), s7aVar2, foVar, function1);
                    s7aVar = s7aVar2;
                    ref$ObjectRef2.element = coVar3;
                    foVar3 = foVar;
                    function2 = function1;
                    ref$ObjectRef = ref$ObjectRef2;
                    rnVar2 = s7aVar;
                } catch (CancellationException e4) {
                    e = e4;
                    foVar3 = foVar;
                    ref$ObjectRef = ref$ObjectRef2;
                    coVar = (co) ref$ObjectRef.element;
                    if (coVar != null) {
                        coVar.f464h.setValue(Boolean.FALSE);
                    }
                    coVar2 = (co) ref$ObjectRef.element;
                    if (coVar2 != null && coVar2.f == foVar3.d) {
                        foVar3.f = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) suspendAnimationKt$animate$5.L$3;
            function2 = (Function1) suspendAnimationKt$animate$5.L$2;
            rn rnVar3 = (rn) suspendAnimationKt$animate$5.L$1;
            foVar3 = (fo) suspendAnimationKt$animate$5.L$0;
            try {
                kotlin.b.b(obj);
                rnVar2 = rnVar3;
            } catch (CancellationException e5) {
                e = e5;
                coVar = (co) ref$ObjectRef.element;
                if (coVar != null) {
                    coVar.f464h.setValue(Boolean.FALSE);
                }
                coVar2 = (co) ref$ObjectRef.element;
                if (coVar2 != null) {
                    foVar3.f = false;
                }
                throw e;
            }
        }
        do {
            T t = ref$ObjectRef.element;
            t.getClass();
            if (!((Boolean) ((co) t).f464h.getValue()).booleanValue()) {
                return Unit.a;
            }
            final float f2 = f(suspendAnimationKt$animate$5.getContext());
            final Ref$ObjectRef ref$ObjectRef3 = ref$ObjectRef;
            final Function1 function4 = function2;
            final rn rnVar4 = rnVar2;
            final fo foVar4 = foVar3;
            try {
                final Function1<Long, Unit> function5 = new Function1<Long, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public final void invoke(long j2) {
                        co coVar4 = ref$ObjectRef3.element;
                        coVar4.getClass();
                        d.e(coVar4, j2, f2, rnVar4, foVar4, function4);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke(((Number) obj2).longValue());
                        return Unit.a;
                    }
                };
                ref$ObjectRef = ref$ObjectRef3;
                rnVar2 = rnVar4;
                foVar3 = foVar4;
                function2 = function4;
                suspendAnimationKt$animate$5.L$0 = foVar3;
                suspendAnimationKt$animate$5.L$1 = rnVar2;
                suspendAnimationKt$animate$5.L$2 = function2;
                suspendAnimationKt$animate$5.L$3 = ref$ObjectRef;
                suspendAnimationKt$animate$5.label = 2;
                if (!((s7a) rnVar2).a.G()) {
                    objI2 = hya.D(suspendAnimationKt$animate$5.getContext()).i(new Function1<Long, Object>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            return invoke(((Number) obj2).longValue());
                        }

                        public final Object invoke(long j2) {
                            return function5.invoke(Long.valueOf(j2));
                        }
                    }, suspendAnimationKt$animate$5);
                } else {
                    if (suspendAnimationKt$animate$5.getContext().get(gc1Var) != null) {
                        throw new ClassCastException();
                    }
                    objI2 = hya.D(suspendAnimationKt$animate$5.getContext()).i(function5, suspendAnimationKt$animate$5);
                }
            } catch (CancellationException e6) {
                e = e6;
                ref$ObjectRef = ref$ObjectRef3;
                foVar3 = foVar4;
                coVar = (co) ref$ObjectRef.element;
                if (coVar != null) {
                    coVar.f464h.setValue(Boolean.FALSE);
                }
                coVar2 = (co) ref$ObjectRef.element;
                if (coVar2 != null) {
                    foVar3.f = false;
                }
                throw e;
            }
        } while (objI2 != coroutine_suspended);
        return coroutine_suspended;
    }

    public static final e b(final e eVar, EnterExitState enterExitState, EnterExitState enterExitState2, al1 al1Var, int i2) {
        eVar.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-198307638);
        dVar.O(1157296644);
        boolean zE = dVar.e(eVar);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            objF = new e(new ee6(enterExitState), dv9.l(new StringBuilder(), eVar.b, " > EnterExitTransition"));
            dVar.V(objF);
        }
        dVar.p(false);
        final e eVar2 = (e) objF;
        hya.b(eVar2, new Function1<bx2, ax2>() { // from class: androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                e eVar3 = eVar;
                e eVar4 = eVar2;
                eVar3.getClass();
                eVar4.getClass();
                eVar3.f110i.add(eVar4);
                return new il(2, eVar, eVar2);
            }
        }, dVar);
        if (eVar.d()) {
            eVar2.f(enterExitState, enterExitState2);
        } else {
            eVar2.g(enterExitState2, dVar, ((i2 >> 3) & 8) | ((i2 >> 6) & 14));
            eVar2.j.setValue(Boolean.FALSE);
        }
        dVar.p(false);
        return eVar2;
    }

    public static final fja c(final e eVar, ah6 ah6Var, String str, androidx.compose.runtime.d dVar) {
        ve9 ve9Var;
        eVar.getClass();
        ah6Var.getClass();
        dVar.O(-1714122528);
        dVar.O(1157296644);
        boolean zE = dVar.e(eVar);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            objF = new fja(eVar, ah6Var, str);
            dVar.V(objF);
        }
        dVar.p(false);
        final fja fjaVar = (fja) objF;
        hya.b(fjaVar, new Function1<bx2, ax2>() { // from class: androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                return new il(3, eVar, fjaVar);
            }
        }, dVar);
        if (eVar.d() && (ve9Var = fjaVar.c) != null) {
            e eVar2 = fjaVar.d;
            ((lja) ve9Var.b).d(((Function1) ve9Var.d).invoke(((kja) eVar2.c()).a), ((Function1) ve9Var.d).invoke(((kja) eVar2.c()).b), (bo3) ((Function1) ve9Var.c).invoke(eVar2.c()));
        }
        dVar.p(false);
        return fjaVar;
    }

    public static final lja d(e eVar, Object obj, Object obj2, bo3 bo3Var, ah6 ah6Var, String str, al1 al1Var) {
        final e eVar2;
        Object obj3;
        eVar.getClass();
        bo3Var.getClass();
        ah6Var.getClass();
        str.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-304821198);
        dVar.O(1157296644);
        boolean zE = dVar.e(eVar);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            eVar2 = eVar;
            obj3 = obj;
            lja ljaVar = new lja(eVar2, obj3, sa2.K((lo) ((Function1) ah6Var.b).invoke(obj2)), ah6Var, str);
            dVar.V(ljaVar);
            objF = ljaVar;
        } else {
            eVar2 = eVar;
            obj3 = obj;
        }
        dVar.p(false);
        final lja ljaVar2 = (lja) objF;
        if (eVar2.d()) {
            ljaVar2.d(obj3, obj2, bo3Var);
        } else {
            ljaVar2.e(obj2, bo3Var);
        }
        hya.b(ljaVar2, new Function1<bx2, ax2>() { // from class: androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                e eVar3 = eVar2;
                lja ljaVar3 = ljaVar2;
                eVar3.getClass();
                ljaVar3.getClass();
                eVar3.f109h.add(ljaVar3);
                return new il(4, eVar2, ljaVar2);
            }
        }, dVar);
        dVar.p(false);
        return ljaVar2;
    }

    public static final void e(co coVar, long j, float f, rn rnVar, fo foVar, Function1 function1) {
        long j2 = f == 0.0f ? ((s7a) rnVar).f4098h : (long) ((j - coVar.b) / f);
        coVar.f = j;
        s7a s7aVar = (s7a) rnVar;
        coVar.d.setValue(s7aVar.b(j2));
        lo loVarC = s7aVar.c(j2);
        loVarC.getClass();
        coVar.e = loVarC;
        if (s7aVar.a(j2)) {
            coVar.g = coVar.f;
            coVar.f464h.setValue(Boolean.FALSE);
        }
        g(coVar, foVar);
        function1.invoke(coVar);
    }

    public static final float f(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        hn6 hn6Var = (hn6) coroutineContext.get(ib9.d);
        float fFloatValue = hn6Var != null ? ((Number) hn6Var.a.getValue()).floatValue() : 1.0f;
        if (fFloatValue >= 0.0f) {
            return fFloatValue;
        }
        j2b.h("Check failed.");
        return 0.0f;
    }

    public static final void g(co coVar, fo foVar) {
        coVar.getClass();
        foVar.getClass();
        foVar.b.setValue(coVar.d.getValue());
        lo loVar = foVar.c;
        lo loVar2 = coVar.e;
        loVar.getClass();
        loVar2.getClass();
        int iB = loVar.b();
        for (int i2 = 0; i2 < iB; i2++) {
            loVar.e(loVar2.a(i2), i2);
        }
        foVar.e = coVar.g;
        foVar.d = coVar.f;
        foVar.f = ((Boolean) coVar.f464h.getValue()).booleanValue();
    }

    public static final e h(Object obj, String str, al1 al1Var, int i2, int i3) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(2029166765);
        if ((i3 & 2) != 0) {
            str = null;
        }
        dVar.O(-492369756);
        Object objF = dVar.F();
        if (objF == zk1.a) {
            objF = new e(new ee6(obj), str);
            dVar.V(objF);
        }
        dVar.p(false);
        final e eVar = (e) objF;
        eVar.a(obj, dVar, (i2 & 14) | (i2 & 8) | 48);
        hya.b(eVar, new Function1<bx2, ax2>() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                return new hl(eVar, 3);
            }
        }, dVar);
        dVar.p(false);
        return eVar;
    }
}
