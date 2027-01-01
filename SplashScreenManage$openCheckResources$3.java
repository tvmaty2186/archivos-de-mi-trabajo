package com.newleaf.app.android.victor.splash;

import android.app.Activity;
import com.explorestack.protobuf.openrtb.LossReason;
import com.newleaf.app.android.victor.bean.SplashConfigBean;
import com.newleaf.app.android.victor.manager.k;
import defpackage.cs9;
import defpackage.ex0;
import defpackage.g67;
import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.rv;
import defpackage.t07;
import defpackage.ws1;
import defpackage.y02;
import defpackage.zz0;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.splash.SplashScreenManage$openCheckResources$3", f = "SplashScreenManage.kt", i = {0}, l = {LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE}, m = "invokeSuspend", n = {"$this$launch"}, nl = {229}, s = {"L$0"}, v = 2)
final class SplashScreenManage$openCheckResources$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1<Function2<? super Boolean, ? super Boolean, Unit>, Unit> $checkSplashFlow;
    final /* synthetic */ boolean $isFirstLaunch;
    final /* synthetic */ CountDownLatch $latch;
    final /* synthetic */ Ref$BooleanRef $shouldPlaySplashExitAnimator;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.splash.SplashScreenManage$openCheckResources$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lkotlin/Pair;", "", "<anonymous>", "(Lws1;)Lkotlin/Pair;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.splash.SplashScreenManage$openCheckResources$3$1", f = "SplashScreenManage.kt", i = {0, 0}, l = {1268}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "$i$f$suspendCancellableCoroutine"}, nl = {1278}, s = {"L$0", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Pair<? extends Boolean, ? extends Boolean>>, Object> {
        final /* synthetic */ Function1<Function2<? super Boolean, ? super Boolean, Unit>, Unit> $checkSplashFlow;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Function2<? super Boolean, ? super Boolean, Unit>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$checkSplashFlow = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$checkSplashFlow, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Pair<Boolean, Boolean>> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws DispatchException {
            Object objH;
            ws1 ws1Var = (ws1) this.L$0;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                return obj;
            }
            b.b(obj);
            Function1<Function2<? super Boolean, ? super Boolean, Unit>, Unit> function1 = this.$checkSplashFlow;
            this.L$0 = ws1Var;
            this.L$1 = function1;
            this.I$0 = 0;
            this.label = 1;
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            zz0Var.v();
            try {
                px8 px8Var = Result.Companion;
                function1.invoke(new cs9(zz0Var));
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                rv.C("SplashScreenManage", "checkSplashFlow error: " + thM809exceptionOrNullimpl.getMessage());
                if (zz0Var.t() instanceof g67) {
                    zz0Var.F(new Pair(Boxing.boxBoolean(false), Boxing.boxBoolean(false)), null);
                }
            }
            Object objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return objS == coroutine_suspended ? coroutine_suspended : objS;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SplashScreenManage$openCheckResources$3(boolean z, Ref$BooleanRef ref$BooleanRef, Activity activity, a aVar, CountDownLatch countDownLatch, Function1<? super Function2<? super Boolean, ? super Boolean, Unit>, Unit> function1, Continuation<? super SplashScreenManage$openCheckResources$3> continuation) {
        super(2, continuation);
        this.$isFirstLaunch = z;
        this.$shouldPlaySplashExitAnimator = ref$BooleanRef;
        this.$activity = activity;
        this.this$0 = aVar;
        this.$latch = countDownLatch;
        this.$checkSplashFlow = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplashScreenManage$openCheckResources$3 splashScreenManage$openCheckResources$3 = new SplashScreenManage$openCheckResources$3(this.$isFirstLaunch, this.$shouldPlaySplashExitAnimator, this.$activity, this.this$0, this.$latch, this.$checkSplashFlow, continuation);
        splashScreenManage$openCheckResources$3.L$0 = obj;
        return splashScreenManage$openCheckResources$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SplashScreenManage$openCheckResources$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007f A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0010, B:17:0x0038, B:19:0x003c, B:20:0x0052, B:22:0x006c, B:24:0x0074, B:26:0x007f, B:28:0x0087, B:30:0x008d, B:32:0x0093, B:35:0x009f, B:37:0x00ae, B:12:0x0020, B:14:0x0024), top: B:42:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0087 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0010, B:17:0x0038, B:19:0x003c, B:20:0x0052, B:22:0x006c, B:24:0x0074, B:26:0x007f, B:28:0x0087, B:30:0x008d, B:32:0x0093, B:35:0x009f, B:37:0x00ae, B:12:0x0020, B:14:0x0024), top: B:42:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0010, B:17:0x0038, B:19:0x003c, B:20:0x0052, B:22:0x006c, B:24:0x0074, B:26:0x007f, B:28:0x0087, B:30:0x008d, B:32:0x0093, B:35:0x009f, B:37:0x00ae, B:12:0x0020, B:14:0x0024), top: B:42:0x000c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SplashConfigBean splashConfigBean;
        String strValueOf;
        File file;
        SplashConfigBean.ResourcesType resourcesType;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                b.b(obj);
                if (!this.$isFirstLaunch) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$checkSplashFlow, null);
                    this.L$0 = ws1Var;
                    this.label = 1;
                    obj = c.k(3000L, anonymousClass1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$latch.countDown();
                return Unit.a;
            }
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            Pair pair = (Pair) obj;
            if (pair == null) {
                rv.C("SplashScreenManage", "checkSplashFlow timeout");
                pair = new Pair(Boxing.boxBoolean(false), Boxing.boxBoolean(false));
            }
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            this.$shouldPlaySplashExitAnimator.element = ((Boolean) pair.component2()).booleanValue();
            if (zBooleanValue) {
                if (t07.h(this.$activity)) {
                    k.k.getClass();
                    if (!k.y()) {
                        if (a.a(this.this$0)) {
                            splashConfigBean = this.this$0.b;
                            if (splashConfigBean != null || (resourcesType = splashConfigBean.getResourcesType()) == null || (strValueOf = String.valueOf(resourcesType.getValue())) == null) {
                                strValueOf = "";
                            }
                            file = new File(ex0.g(strValueOf));
                            if (file.exists()) {
                                a aVar = this.this$0;
                                aVar.f = file;
                                aVar.e = true;
                            }
                        }
                    }
                } else if (a.a(this.this$0)) {
                    splashConfigBean = this.this$0.b;
                    if (splashConfigBean != null) {
                        strValueOf = "";
                    } else {
                        strValueOf = "";
                    }
                    file = new File(ex0.g(strValueOf));
                    if (file.exists()) {
                        a aVar2 = this.this$0;
                        aVar2.f = file;
                        aVar2.e = true;
                    }
                }
            }
            this.$latch.countDown();
            return Unit.a;
        } catch (Throwable th) {
            this.$latch.countDown();
            throw th;
        }
    }
}
