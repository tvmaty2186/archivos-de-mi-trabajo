package com.newleaf.app.android.victor.splash;

import androidx.lifecycle.Lifecycle$State;
import defpackage.b46;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.splash.SplashScreenManage$actionCompletion$1$1", f = "SplashScreenManage.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {966, 1268, 1272, 1272}, m = "invokeSuspend", n = {"$this$simpleLaunch", "hasDispatchedCompletion", "$this$simpleLaunch", "hasDispatchedCompletion", "$i$f$runOnMain", "$this$simpleLaunch", "hasDispatchedCompletion", "$this$invokeSuspend_u24lambda_u241", "$completion$iv", "$i$a$-runCatching-SplashScreenManage$actionCompletion$1$1$2", "$i$f$runOnMain", "$this$simpleLaunch", "hasDispatchedCompletion", "$this$invokeSuspend_u24lambda_u241", "$completion$iv", "$i$a$-runCatching-SplashScreenManage$actionCompletion$1$1$2", "$i$f$runOnMain"}, nl = {967, 1271, 1275, 1275}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
final class SplashScreenManage$actionCompletion$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $beginTime;
    final /* synthetic */ long $delay;
    final /* synthetic */ ds5 $lifecycle;
    final /* synthetic */ Function1<SplashScreenManage$SplashAdAction, Unit> $onCompletion;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SplashScreenManage$actionCompletion$1$1(long j, ds5 ds5Var, Function1<? super SplashScreenManage$SplashAdAction, Unit> function1, long j2, Continuation<? super SplashScreenManage$actionCompletion$1$1> continuation) {
        super(2, continuation);
        this.$delay = j;
        this.$lifecycle = ds5Var;
        this.$onCompletion = function1;
        this.$beginTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplashScreenManage$actionCompletion$1$1 splashScreenManage$actionCompletion$1$1 = new SplashScreenManage$actionCompletion$1$1(this.$delay, this.$lifecycle, this.$onCompletion, this.$beginTime, continuation);
        splashScreenManage$actionCompletion$1$1.L$0 = obj;
        return splashScreenManage$actionCompletion$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SplashScreenManage$actionCompletion$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0160 A[ADDED_TO_REGION, ORIG_RETURN, REMOVE] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        Ref$BooleanRef ref$BooleanRef;
        Ref$BooleanRef ref$BooleanRef2;
        yg4 yg4Var;
        SplashScreenManage$actionCompletion$1$1$invokeSuspend$$inlined$runOnMain$1 splashScreenManage$actionCompletion$1$1$invokeSuspend$$inlined$runOnMain$1;
        Throwable th2;
        yg4 yg4Var2;
        SplashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1 splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                b.b(obj);
                Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                try {
                    long j = this.$delay;
                    this.L$0 = ws1Var;
                    this.L$1 = ref$BooleanRef3;
                    this.label = 1;
                    if (l8c.e(j, this) != coroutine_suspended) {
                        ref$BooleanRef2 = ref$BooleanRef3;
                        ds5 ds5Var = this.$lifecycle;
                        Function1<SplashScreenManage$SplashAdAction, Unit> function1 = this.$onCompletion;
                        long j2 = this.$delay;
                        long j3 = this.$beginTime;
                        pa2 pa2Var = ow2.a;
                        yg4Var = b46.a;
                        splashScreenManage$actionCompletion$1$1$invokeSuspend$$inlined$runOnMain$1 = new SplashScreenManage$actionCompletion$1$1$invokeSuspend$$inlined$runOnMain$1(null, ds5Var, ref$BooleanRef2, function1, j2, j3);
                        this.L$0 = ws1Var;
                        this.L$1 = ref$BooleanRef2;
                        this.I$0 = 0;
                        this.label = 2;
                        if (ki1.S(yg4Var, splashScreenManage$actionCompletion$1$1$invokeSuspend$$inlined$runOnMain$1, this) != coroutine_suspended) {
                            ref$BooleanRef = ref$BooleanRef2;
                            if (!ref$BooleanRef.element) {
                                ds5 ds5Var2 = this.$lifecycle;
                                Function1<SplashScreenManage$SplashAdAction, Unit> function2 = this.$onCompletion;
                                px8 px8Var = Result.Companion;
                                pa2 pa2Var2 = ow2.a;
                                yg4Var2 = b46.a;
                                splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1 = new SplashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1(null, ds5Var2, function2);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(ws1Var);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(this);
                                this.I$0 = 0;
                                this.I$1 = 0;
                                this.label = 3;
                                if (ki1.S(yg4Var2, splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1, this) == coroutine_suspended) {
                                }
                                Result.m806constructorimpl(Unit.a);
                            }
                            return Unit.a;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ref$BooleanRef = ref$BooleanRef3;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                Ref$BooleanRef ref$BooleanRef4 = (Ref$BooleanRef) this.L$1;
                try {
                    b.b(obj);
                    ref$BooleanRef2 = ref$BooleanRef4;
                    try {
                        ds5 ds5Var3 = this.$lifecycle;
                        Function1<SplashScreenManage$SplashAdAction, Unit> function3 = this.$onCompletion;
                        long j4 = this.$delay;
                        long j5 = this.$beginTime;
                        pa2 pa2Var3 = ow2.a;
                        yg4Var = b46.a;
                        splashScreenManage$actionCompletion$1$1$invokeSuspend$$inlined$runOnMain$1 = new SplashScreenManage$actionCompletion$1$1$invokeSuspend$$inlined$runOnMain$1(null, ds5Var3, ref$BooleanRef2, function3, j4, j5);
                        this.L$0 = ws1Var;
                        this.L$1 = ref$BooleanRef2;
                        this.I$0 = 0;
                        this.label = 2;
                        if (ki1.S(yg4Var, splashScreenManage$actionCompletion$1$1$invokeSuspend$$inlined$runOnMain$1, this) != coroutine_suspended) {
                            ref$BooleanRef = ref$BooleanRef2;
                            if (!ref$BooleanRef.element) {
                                ds5 ds5Var4 = this.$lifecycle;
                                Function1<SplashScreenManage$SplashAdAction, Unit> function4 = this.$onCompletion;
                                px8 px8Var2 = Result.Companion;
                                pa2 pa2Var4 = ow2.a;
                                yg4Var2 = b46.a;
                                splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1 = new SplashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1(null, ds5Var4, function4);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(ws1Var);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(this);
                                this.I$0 = 0;
                                this.I$1 = 0;
                                this.label = 3;
                                if (ki1.S(yg4Var2, splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1, this) == coroutine_suspended) {
                                }
                                Result.m806constructorimpl(Unit.a);
                            }
                            return Unit.a;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        ref$BooleanRef = ref$BooleanRef2;
                        if (ref$BooleanRef.element) {
                            throw th;
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    ref$BooleanRef = ref$BooleanRef4;
                }
                return coroutine_suspended;
            }
            if (i2 == 2) {
                ref$BooleanRef = (Ref$BooleanRef) this.L$1;
                try {
                    b.b(obj);
                    if (!ref$BooleanRef.element && this.$lifecycle.getLifecycle().b() != Lifecycle$State.DESTROYED) {
                        ds5 ds5Var5 = this.$lifecycle;
                        Function1<SplashScreenManage$SplashAdAction, Unit> function5 = this.$onCompletion;
                        px8 px8Var3 = Result.Companion;
                        pa2 pa2Var5 = ow2.a;
                        yg4Var2 = b46.a;
                        splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1 = new SplashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1(null, ds5Var5, function5);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(this);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 3;
                        if (ki1.S(yg4Var2, splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.a;
                } catch (Throwable th6) {
                    th = th6;
                    if (ref$BooleanRef.element) {
                        throw th;
                    }
                    throw th;
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th2 = (Throwable) this.L$2;
                try {
                    b.b(obj);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th7) {
                    th = th7;
                    px8 px8Var4 = Result.Companion;
                    js1.u(th);
                }
                throw th2;
            }
            b.b(obj);
            Result.m806constructorimpl(Unit.a);
            return Unit.a;
            if (ref$BooleanRef.element || this.$lifecycle.getLifecycle().b() == Lifecycle$State.DESTROYED) {
                throw th;
            }
            ds5 ds5Var6 = this.$lifecycle;
            Function1<SplashScreenManage$SplashAdAction, Unit> function6 = this.$onCompletion;
            try {
                px8 px8Var5 = Result.Companion;
                pa2 pa2Var6 = ow2.a;
                yg4 yg4Var3 = b46.a;
                SplashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$2 splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$2 = new SplashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$2(null, ds5Var6, function6);
                this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
                this.L$2 = th;
                this.L$3 = SpillingKt.nullOutSpilledVariable(ws1Var);
                this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 4;
                if (ki1.S(yg4Var3, splashScreenManage$actionCompletion$1$1$invokeSuspend$lambda$1$$inlined$runOnMain$2, this) != coroutine_suspended) {
                    th2 = th;
                    Result.m806constructorimpl(Unit.a);
                    throw th2;
                }
                return coroutine_suspended;
            } catch (Throwable th8) {
                th = th8;
                th2 = th;
                px8 px8Var6 = Result.Companion;
                js1.u(th);
            }
        } catch (Throwable th9) {
            px8 px8Var7 = Result.Companion;
            js1.u(th9);
        }
    }
}
