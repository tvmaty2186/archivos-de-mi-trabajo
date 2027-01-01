package com.newleaf.app.android.victor.interackPlayer.view;

import android.animation.Animator;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView$startFingerAnimator$1", f = "InteractPlayerOptionsView.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {437, 443, 454, 456, 458}, m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "item$iv", "ints", "$i$f$forEachIndexed", "index$iv", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "$i$a$-forEachIndexed-InteractPlayerOptionsView$startFingerAnimator$1$1", TJAdUnitConstants.String.HEIGHT, "$this$forEachIndexed$iv", "item$iv", "ints", "$i$f$forEachIndexed", "index$iv", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "$i$a$-forEachIndexed-InteractPlayerOptionsView$startFingerAnimator$1$1", TJAdUnitConstants.String.HEIGHT, "$this$forEachIndexed$iv", "item$iv", "ints", "$i$f$forEachIndexed", "index$iv", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "$i$a$-forEachIndexed-InteractPlayerOptionsView$startFingerAnimator$1$1", TJAdUnitConstants.String.HEIGHT, "$this$forEachIndexed$iv", "item$iv", "ints", "$i$f$forEachIndexed", "index$iv", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "$i$a$-forEachIndexed-InteractPlayerOptionsView$startFingerAnimator$1$1", TJAdUnitConstants.String.HEIGHT}, nl = {443, 454, 456, 457, 472}, s = {"L$0", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "F$0", "L$0", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "F$0", "L$0", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "F$0", "L$0", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "F$0"}, v = 2)
final class InteractPlayerOptionsView$startFingerAnimator$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<InteractOptionLayout> $listView;
    final /* synthetic */ List<int[]> $locations;
    float F$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ InteractPlayerOptionsView this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView$startFingerAnimator$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView$startFingerAnimator$1$2", f = "InteractPlayerOptionsView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ InteractPlayerOptionsView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InteractPlayerOptionsView interactPlayerOptionsView, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = interactPlayerOptionsView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            InteractPlayerOptionsView interactPlayerOptionsView = this.this$0;
            LottieAnimationView lottieAnimationView = interactPlayerOptionsView.v;
            if (lottieAnimationView != null) {
                if (lottieAnimationView.e.j()) {
                    lottieAnimationView.d();
                }
                Object tag = lottieAnimationView.getTag(R.id.tag_view_interact_finger_animator);
                Animator animator = tag instanceof Animator ? (Animator) tag : null;
                if (animator != null && animator.isRunning()) {
                    animator.cancel();
                }
                interactPlayerOptionsView.removeView(lottieAnimationView);
            }
            this.this$0.v = null;
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlayerOptionsView$startFingerAnimator$1(List<int[]> list, InteractPlayerOptionsView interactPlayerOptionsView, List<InteractOptionLayout> list2, Continuation<? super InteractPlayerOptionsView$startFingerAnimator$1> continuation) {
        super(2, continuation);
        this.$locations = list;
        this.this$0 = interactPlayerOptionsView;
        this.$listView = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractPlayerOptionsView$startFingerAnimator$1(this.$locations, this.this$0, this.$listView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractPlayerOptionsView$startFingerAnimator$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0107  */
    /* JADX WARN: Code duplicated, block: B:22:0x010f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0124  */
    /* JADX WARN: Code duplicated, block: B:27:0x0132  */
    /* JADX WARN: Code duplicated, block: B:29:0x0144  */
    /* JADX WARN: Code duplicated, block: B:32:0x015a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0198  */
    /* JADX WARN: Code duplicated, block: B:37:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x0233  */
    /* JADX WARN: Code duplicated, block: B:50:0x0274  */
    /* JADX WARN: Code duplicated, block: B:52:0x0278  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x026c, code lost:
    
        if (defpackage.l8c.e(2000, r26) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x029a, code lost:
    
        if (defpackage.ki1.S(r2, r3, r26) == r1) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x026c -> B:13:0x004b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView$startFingerAnimator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
