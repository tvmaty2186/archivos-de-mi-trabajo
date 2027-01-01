package com.newleaf.app.android.victor.view.floatview;

import android.view.View;
import android.widget.ImageView;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1", f = "Test3WatchTaskFloatChildView.kt", i = {}, l = {436, 437}, m = "invokeSuspend", n = {}, nl = {437, 443}, s = {}, v = 2)
final class Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ImageView $imageView;
    final /* synthetic */ View $view;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1$1", f = "Test3WatchTaskFloatChildView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ ImageView $imageView;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageView imageView, View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imageView = imageView;
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageView, this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.$imageView.setVisibility(0);
            this.$view.setVisibility(4);
            this.$view.setAlpha(0.0f);
            this.$view.setTranslationY(0.0f);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1(ImageView imageView, View view, Continuation<? super Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1> continuation) {
        super(2, continuation);
        this.$imageView = imageView;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1(this.$imageView, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (defpackage.ki1.S(r7, r1, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r7)
            goto L41
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L19:
            kotlin.b.b(r7)
            goto L2b
        L1d:
            kotlin.b.b(r7)
            r6.label = r4
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = defpackage.l8c.e(r4, r6)
            if (r7 != r0) goto L2b
            goto L40
        L2b:
            pa2 r7 = defpackage.ow2.a
            yg4 r7 = defpackage.b46.a
            com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1$1 r1 = new com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1$1
            android.widget.ImageView r4 = r6.$imageView
            android.view.View r5 = r6.$view
            r1.<init>(r4, r5, r2)
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r7, r1, r6)
            if (r6 != r0) goto L41
        L40:
            return r0
        L41:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView$rewardCoinsTextAnimate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
