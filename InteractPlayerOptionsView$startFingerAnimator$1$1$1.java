package com.newleaf.app.android.victor.interackPlayer.view;

import com.airbnb.lottie.LottieAnimationView;
import defpackage.goa;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView$startFingerAnimator$1$1$1", f = "InteractPlayerOptionsView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class InteractPlayerOptionsView$startFingerAnimator$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $height;
    final /* synthetic */ int $index;
    final /* synthetic */ List<InteractOptionLayout> $listView;
    final /* synthetic */ List<int[]> $locations;
    int label;
    final /* synthetic */ InteractPlayerOptionsView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlayerOptionsView$startFingerAnimator$1$1$1(InteractPlayerOptionsView interactPlayerOptionsView, List<int[]> list, int i2, float f, List<InteractOptionLayout> list2, Continuation<? super InteractPlayerOptionsView$startFingerAnimator$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = interactPlayerOptionsView;
        this.$locations = list;
        this.$index = i2;
        this.$height = f;
        this.$listView = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractPlayerOptionsView$startFingerAnimator$1$1$1(this.this$0, this.$locations, this.$index, this.$height, this.$listView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractPlayerOptionsView$startFingerAnimator$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        LottieAnimationView lottieAnimationView = this.this$0.v;
        lottieAnimationView.getClass();
        lottieAnimationView.setTranslationX(this.$locations.get(this.$index)[0] + goa.e(229.0f));
        LottieAnimationView lottieAnimationView2 = this.this$0.v;
        lottieAnimationView2.getClass();
        lottieAnimationView2.setTranslationY(this.$height);
        this.$listView.get(this.$index).q();
        return Unit.a;
    }
}
