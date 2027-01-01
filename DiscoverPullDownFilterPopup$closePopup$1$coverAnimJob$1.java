package com.newleaf.app.android.victor.dialog;

import android.animation.ValueAnimator;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.qr2;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.DiscoverPullDownFilterPopup$closePopup$1$coverAnimJob$1", f = "DiscoverPullDownFilterPopup.kt", i = {}, l = {263}, m = "invokeSuspend", n = {}, nl = {264}, s = {}, v = 2)
public final class DiscoverPullDownFilterPopup$closePopup$1$coverAnimJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverPullDownFilterPopup$closePopup$1$coverAnimJob$1(c cVar, Continuation<? super DiscoverPullDownFilterPopup$closePopup$1$coverAnimJob$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverPullDownFilterPopup$closePopup$1$coverAnimJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverPullDownFilterPopup$closePopup$1$coverAnimJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            this.label = 1;
            if (l8c.e(133L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        ValueAnimator valueAnimator = this.this$0.j;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.this$0.j;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        c cVar = this.this$0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        c cVar2 = this.this$0;
        valueAnimatorOfFloat.setDuration(133L);
        valueAnimatorOfFloat.addUpdateListener(new qr2(cVar2, 0));
        cVar.j = valueAnimatorOfFloat;
        ValueAnimator valueAnimator3 = this.this$0.j;
        if (valueAnimator3 == null) {
            return null;
        }
        valueAnimator3.start();
        return Unit.a;
    }
}
