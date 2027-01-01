package com.newleaf.app.android.victor.rewards.widget;

import android.animation.ObjectAnimator;
import defpackage.b46;
import defpackage.gf8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.w43;
import defpackage.ws1;
import defpackage.yg4;
import defpackage.zl7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView$hideAnimator$1", f = "EarnRewardBubbleAnimatorView.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, nl = {195}, s = {}, v = 2)
final class EarnRewardBubbleAnimatorView$hideAnimator$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EarnRewardBubbleAnimatorView this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView$hideAnimator$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView$hideAnimator$1$1", f = "EarnRewardBubbleAnimatorView.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, nl = {181}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EarnRewardBubbleAnimatorView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = earnRewardBubbleAnimatorView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = this.this$0;
                earnRewardBubbleAnimatorView.setPivotX(earnRewardBubbleAnimatorView.getWidth() / 2.0f);
                EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView2 = this.this$0;
                earnRewardBubbleAnimatorView2.setPivotY(earnRewardBubbleAnimatorView2.getHeight() + 50.0f);
                ObjectAnimator objectAnimator = this.this$0.x;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView3 = this.this$0;
                earnRewardBubbleAnimatorView3.x = ObjectAnimator.ofFloat(earnRewardBubbleAnimatorView3, "scaleX", "scaleY", earnRewardBubbleAnimatorView3.getHidePath());
                ObjectAnimator objectAnimator2 = this.this$0.x;
                if (objectAnimator2 != null) {
                    objectAnimator2.setDuration(267L);
                }
                ObjectAnimator objectAnimator3 = this.this$0.x;
                if (objectAnimator3 != null) {
                    objectAnimator3.setInterpolator(zl7.b(0.52f, 0.0f, 0.74f, 0.0f));
                }
                ObjectAnimator objectAnimator4 = this.this$0.x;
                if (objectAnimator4 != null) {
                    gf8.f(objectAnimator4, null, 3);
                }
                this.label = 1;
                if (l8c.e(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            ObjectAnimator objectAnimator5 = this.this$0.y;
            if (objectAnimator5 != null) {
                objectAnimator5.cancel();
            }
            EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView4 = this.this$0;
            earnRewardBubbleAnimatorView4.y = ObjectAnimator.ofFloat(earnRewardBubbleAnimatorView4, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimator6 = this.this$0.y;
            if (objectAnimator6 != null) {
                objectAnimator6.setDuration(67L);
            }
            EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView5 = this.this$0;
            ObjectAnimator objectAnimator7 = earnRewardBubbleAnimatorView5.y;
            if (objectAnimator7 != null) {
                objectAnimator7.addListener(new w43(earnRewardBubbleAnimatorView5, 0));
            }
            ObjectAnimator objectAnimator8 = this.this$0.y;
            if (objectAnimator8 != null) {
                gf8.f(objectAnimator8, null, 3);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarnRewardBubbleAnimatorView$hideAnimator$1(EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView, Continuation<? super EarnRewardBubbleAnimatorView$hideAnimator$1> continuation) {
        super(2, continuation);
        this.this$0 = earnRewardBubbleAnimatorView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EarnRewardBubbleAnimatorView$hideAnimator$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EarnRewardBubbleAnimatorView$hideAnimator$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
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
