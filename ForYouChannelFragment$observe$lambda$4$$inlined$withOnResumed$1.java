package com.newleaf.app.android.victor.hall.foryou.fragment;

import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.hall.bean.ContinueWatchCardInfo;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import defpackage.b04;
import defpackage.b46;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/common/ActivityExtKt$withOnResumed$1"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1", f = "ForYouChannelFragment.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {458}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {459}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
public final class ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContinueWatchCardInfo $it$inlined;
    final /* synthetic */ ds5 $this_withOnResumed;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ ForYouChannelFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1(ds5 ds5Var, Continuation continuation, ForYouChannelFragment forYouChannelFragment, ContinueWatchCardInfo continueWatchCardInfo) {
        super(2, continuation);
        this.$this_withOnResumed = ds5Var;
        this.this$0 = forYouChannelFragment;
        this.$it$inlined = continueWatchCardInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1(this.$this_withOnResumed, continuation, this.this$0, this.$it$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x00be A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            qr5 lifecycle = this.$this_withOnResumed.getLifecycle();
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a.e;
            boolean zS = yg4Var.s(getContext());
            if (zS) {
                final ForYouChannelFragment forYouChannelFragment = this.this$0;
                final ContinueWatchCardInfo continueWatchCardInfo = this.$it$inlined;
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        ContinueWatchCardView continueWatchCardView = ((b04) forYouChannelFragment.k()).v;
                        continueWatchCardView.getClass();
                        if (continueWatchCardView.getVisibility() != 0) {
                            ContinueWatchCardView continueWatchCardView2 = ((b04) forYouChannelFragment.k()).v;
                            ds5 viewLifecycleOwner = forYouChannelFragment.getViewLifecycleOwner();
                            String str = forYouChannelFragment.f2040h;
                            continueWatchCardInfo.getClass();
                            continueWatchCardView2.v(viewLifecycleOwner, str, continueWatchCardInfo);
                        }
                        return Unit.a;
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycle);
                this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
                this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
                this.I$0 = 0;
                this.I$1 = 0;
                this.Z$0 = zS;
                this.label = 1;
                if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (lifecycle.b() == Lifecycle$State.DESTROYED) {
                    kd4.a();
                    return null;
                }
                if (lifecycle.b().compareTo(lifecycle$State) >= 0) {
                    ContinueWatchCardView continueWatchCardView = ((b04) this.this$0.k()).v;
                    continueWatchCardView.getClass();
                    if (continueWatchCardView.getVisibility() != 0) {
                        ContinueWatchCardView continueWatchCardView2 = ((b04) this.this$0.k()).v;
                        ds5 viewLifecycleOwner = this.this$0.getViewLifecycleOwner();
                        String str = this.this$0.f2040h;
                        this.$it$inlined.getClass();
                        continueWatchCardView2.v(viewLifecycleOwner, str, this.$it$inlined);
                    }
                    Unit unit = Unit.a;
                } else {
                    final ForYouChannelFragment forYouChannelFragment2 = this.this$0;
                    final ContinueWatchCardInfo continueWatchCardInfo2 = this.$it$inlined;
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment$observe$lambda$4$$inlined$withOnResumed$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            ContinueWatchCardView continueWatchCardView3 = ((b04) forYouChannelFragment2.k()).v;
                            continueWatchCardView3.getClass();
                            if (continueWatchCardView3.getVisibility() != 0) {
                                ContinueWatchCardView continueWatchCardView4 = ((b04) forYouChannelFragment2.k()).v;
                                ds5 viewLifecycleOwner2 = forYouChannelFragment2.getViewLifecycleOwner();
                                String str2 = forYouChannelFragment2.f2040h;
                                continueWatchCardInfo2.getClass();
                                continueWatchCardView4.v(viewLifecycleOwner2, str2, continueWatchCardInfo2);
                            }
                            return Unit.a;
                        }
                    };
                    this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.Z$0 = zS;
                    this.label = 1;
                    if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
