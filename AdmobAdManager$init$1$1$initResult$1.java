package com.newleaf.app.android.victor.ad;

import android.app.Activity;
import com.google.android.gms.ads.MobileAds;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rg;
import defpackage.ws1;
import defpackage.zz0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.AdmobAdManager$init$1$1$initResult$1", f = "AdmobAdManager.kt", i = {0}, l = {582}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, nl = {592}, s = {"I$0"}, v = 2)
public final class AdmobAdManager$init$1$1$initResult$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context;
    final /* synthetic */ AtomicBoolean $initCompleted;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdmobAdManager$init$1$1$initResult$1(Activity activity, AtomicBoolean atomicBoolean, g gVar, Continuation<? super AdmobAdManager$init$1$1$initResult$1> continuation) {
        super(2, continuation);
        this.$context = activity;
        this.$initCompleted = atomicBoolean;
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdmobAdManager$init$1$1$initResult$1(this.$context, this.$initCompleted, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdmobAdManager$init$1$1$initResult$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Activity activity = this.$context;
            AtomicBoolean atomicBoolean = this.$initCompleted;
            g gVar = this.this$0;
            this.L$0 = activity;
            this.L$1 = atomicBoolean;
            this.L$2 = gVar;
            this.I$0 = 0;
            this.label = 1;
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            zz0Var.v();
            MobileAds.initialize(activity.getApplicationContext(), new rg(atomicBoolean, gVar, activity, zz0Var));
            Object objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (objS == coroutine_suspended) {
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
