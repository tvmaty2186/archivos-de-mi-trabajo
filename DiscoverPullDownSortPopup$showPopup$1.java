package com.newleaf.app.android.victor.dialog;

import android.animation.ValueAnimator;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ra8;
import defpackage.ur2;
import defpackage.vr2;
import defpackage.ws1;
import defpackage.zl7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.DiscoverPullDownSortPopup$showPopup$1", f = "DiscoverPullDownSortPopup.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DiscoverPullDownSortPopup$showPopup$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverPullDownSortPopup$showPopup$1(e eVar, Continuation<? super DiscoverPullDownSortPopup$showPopup$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverPullDownSortPopup$showPopup$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverPullDownSortPopup$showPopup$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ValueAnimator valueAnimator = this.this$0.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.this$0.j;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        e eVar = this.this$0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-eVar.b().q.getHeight(), 0.0f);
        e eVar2 = this.this$0;
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(zl7.b(0.0f, 0.7f, 0.3f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new ur2(eVar2, 3));
        valueAnimatorOfFloat.addListener(new ra8(2, new vr2(eVar2, 1)));
        eVar.j = valueAnimatorOfFloat;
        ValueAnimator valueAnimator3 = this.this$0.j;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
        ValueAnimator valueAnimator4 = this.this$0.f1969i;
        if (valueAnimator4 != null) {
            valueAnimator4.removeAllListeners();
        }
        ValueAnimator valueAnimator5 = this.this$0.f1969i;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        e eVar3 = this.this$0;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        e eVar4 = this.this$0;
        valueAnimatorOfFloat2.setDuration(67L);
        valueAnimatorOfFloat2.addUpdateListener(new ur2(eVar4, 4));
        eVar3.f1969i = valueAnimatorOfFloat2;
        ValueAnimator valueAnimator6 = this.this$0.f1969i;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
        ValueAnimator valueAnimator7 = this.this$0.f1968h;
        if (valueAnimator7 != null) {
            valueAnimator7.removeAllListeners();
        }
        ValueAnimator valueAnimator8 = this.this$0.f1968h;
        if (valueAnimator8 != null) {
            valueAnimator8.cancel();
        }
        e eVar5 = this.this$0;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        e eVar6 = this.this$0;
        valueAnimatorOfFloat3.setDuration(133L);
        valueAnimatorOfFloat3.addUpdateListener(new ur2(eVar6, 5));
        eVar5.f1968h = valueAnimatorOfFloat3;
        ValueAnimator valueAnimator9 = this.this$0.f1968h;
        if (valueAnimator9 != null) {
            valueAnimator9.start();
        }
        return Unit.a;
    }
}
