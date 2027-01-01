package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import defpackage.b88;
import defpackage.ds5;
import defpackage.e88;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qr5;
import defpackage.vr9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isLifecycleResumedFlow$1", f = "ViewVisibilityTracker.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
public final class U$b extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ qr5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U$b(qr5 qr5Var, Continuation<? super U$b> continuation) {
        super(2, continuation);
        this.c = qr5Var;
    }

    public static final void a(e88 e88Var, ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = u.a[lifecycle$Event.ordinal()];
        if (i2 == 1) {
            ((b88) e88Var).f.f(Boolean.FALSE);
        } else if (i2 != 2) {
            Unit unit = Unit.a;
        } else {
            ((b88) e88Var).f.f(Boolean.TRUE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        U$b u$b = new U$b(this.c, continuation);
        u$b.b = obj;
        return u$b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 == 0) {
            kotlin.b.b(obj);
            final e88 e88Var = (e88) this.b;
            LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.t
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
                    U$b.a(e88Var, ds5Var, lifecycle$Event);
                }
            };
            this.c.a(lifecycleEventObserver);
            vr9 vr9Var = new vr9(28, this.c, lifecycleEventObserver);
            this.a = 1;
            if (c.a(e88Var, vr9Var, this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
        return ((U$b) create(e88Var, continuation)).invokeSuspend(Unit.a);
    }

    public static final Unit a(qr5 qr5Var, LifecycleEventObserver lifecycleEventObserver) {
        qr5Var.c(lifecycleEventObserver);
        return Unit.a;
    }
}
