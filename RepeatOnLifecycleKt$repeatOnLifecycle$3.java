package androidx.lifecycle;

import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.nr5;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yg4;
import defpackage.zz0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ws1, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ Lifecycle$State $state;
    final /* synthetic */ qr5 $this_repeatOnLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", i = {0, 0}, l = {161}, m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ ws1 $$this$coroutineScope;
        final /* synthetic */ Function2<ws1, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Lifecycle$State $state;
        final /* synthetic */ qr5 $this_repeatOnLifecycle;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(qr5 qr5Var, Lifecycle$State lifecycle$State, ws1 ws1Var, Function2<? super ws1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_repeatOnLifecycle = qr5Var;
            this.$state = lifecycle$State;
            this.$$this$coroutineScope = ws1Var;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v3, types: [T, androidx.lifecycle.LifecycleObserver, androidx.lifecycle.c] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Ref$ObjectRef ref$ObjectRef;
            Throwable th;
            Ref$ObjectRef ref$ObjectRef2;
            xh5 xh5Var;
            LifecycleEventObserver lifecycleEventObserver;
            xh5 xh5Var2;
            LifecycleEventObserver lifecycleEventObserver2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef = (Ref$ObjectRef) this.L$1;
                ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
                try {
                    kotlin.b.b(obj);
                    xh5Var2 = (xh5) ref$ObjectRef2.element;
                    if (xh5Var2 != null) {
                        xh5Var2.h(null);
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) ref$ObjectRef.element;
                    if (lifecycleEventObserver2 != null) {
                        this.$this_repeatOnLifecycle.c(lifecycleEventObserver2);
                    }
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    xh5Var = (xh5) ref$ObjectRef2.element;
                    if (xh5Var != null) {
                        xh5Var.h(null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef.element;
                    if (lifecycleEventObserver != null) {
                        throw th;
                    }
                    this.$this_repeatOnLifecycle.c(lifecycleEventObserver);
                    throw th;
                }
            }
            kotlin.b.b(obj);
            if (this.$this_repeatOnLifecycle.b() == Lifecycle$State.DESTROYED) {
                return Unit.a;
            }
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            ref$ObjectRef = new Ref$ObjectRef();
            try {
                Lifecycle$State lifecycle$State = this.$state;
                qr5 qr5Var = this.$this_repeatOnLifecycle;
                ws1 ws1Var = this.$$this$coroutineScope;
                Function2<ws1, Continuation<? super Unit>, Object> function2 = this.$block;
                this.L$0 = ref$ObjectRef3;
                this.L$1 = ref$ObjectRef;
                this.L$2 = lifecycle$State;
                this.L$3 = qr5Var;
                this.L$4 = ws1Var;
                this.L$5 = function2;
                this.label = 1;
                zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                zz0Var.v();
                Lifecycle$Event.Companion.getClass();
                ?? cVar = new c(nr5.c(lifecycle$State), ref$ObjectRef3, ws1Var, nr5.a(lifecycle$State), zz0Var, rv.a(), function2);
                ref$ObjectRef.element = cVar;
                qr5Var.a(cVar);
                Object objS = zz0Var.s();
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ref$ObjectRef2 = ref$ObjectRef3;
                xh5Var2 = (xh5) ref$ObjectRef2.element;
                if (xh5Var2 != null) {
                    xh5Var2.h(null);
                }
                lifecycleEventObserver2 = (LifecycleEventObserver) ref$ObjectRef.element;
                if (lifecycleEventObserver2 != null) {
                    this.$this_repeatOnLifecycle.c(lifecycleEventObserver2);
                }
                return Unit.a;
            } catch (Throwable th3) {
                th = th3;
                ref$ObjectRef2 = ref$ObjectRef3;
                xh5Var = (xh5) ref$ObjectRef2.element;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef.element;
                if (lifecycleEventObserver != null) {
                    throw th;
                }
                this.$this_repeatOnLifecycle.c(lifecycleEventObserver);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3(qr5 qr5Var, Lifecycle$State lifecycle$State, Function2<? super ws1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super RepeatOnLifecycleKt$repeatOnLifecycle$3> continuation) {
        super(2, continuation);
        this.$this_repeatOnLifecycle = qr5Var;
        this.$state = lifecycle$State;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.$this_repeatOnLifecycle, this.$state, this.$block, continuation);
        repeatOnLifecycleKt$repeatOnLifecycle$3.L$0 = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            ws1 ws1Var = (ws1) this.L$0;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a.e;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, ws1Var, this.$block, null);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
