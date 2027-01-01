package com.newleaf.app.android.victor.common.vote;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.view.View;
import com.facebook.imageutils.TiffUtil;
import defpackage.c33;
import defpackage.d33;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.pjb;
import defpackage.rv;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1", f = "VoteLikeItemViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onDismissEnd;
    final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1$1", f = "VoteLikeItemViewHolder.kt", i = {}, l = {TiffUtil.TIFF_TAG_ORIENTATION}, m = "invokeSuspend", n = {}, nl = {275}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$view, continuation);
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
                c33 c33Var = d33.b;
                long jP0 = rv.p0(100, DurationUnit.MILLISECONDS);
                this.label = 1;
                if (l8c.f(jP0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.$view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(230L);
            objectAnimatorOfFloat.start();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1$2", f = "VoteLikeItemViewHolder.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, nl = {281}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onDismissEnd;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$view = view;
            this.$onDismissEnd = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$view, this.$onDismissEnd, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                c33 c33Var = d33.b;
                long jP0 = rv.p0(230, DurationUnit.MILLISECONDS);
                this.label = 1;
                if (l8c.f(jP0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            View view = this.$view;
            Path path = new Path();
            path.moveTo(1.7f, 1.7f);
            path.lineTo(1.0f, 1.0f);
            Unit unit = Unit.a;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", "scaleY", path);
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.addListener(new pjb(1, this.$view, this.$onDismissEnd));
            objectAnimatorOfFloat.start();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1(View view, Function0<Unit> function0, Continuation<? super VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1> continuation) {
        super(2, continuation);
        this.$view = view;
        this.$onDismissEnd = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1 voteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1 = new VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1(this.$view, this.$onDismissEnd, continuation);
        voteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1.L$0 = obj;
        return voteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ki1.C(ws1Var, null, null, new AnonymousClass1(this.$view, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass2(this.$view, this.$onDismissEnd, null), 3);
        return Unit.a;
    }
}
