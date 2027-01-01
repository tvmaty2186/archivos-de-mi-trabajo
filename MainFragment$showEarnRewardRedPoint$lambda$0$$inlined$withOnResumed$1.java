package com.newleaf.app.android.victor.hall;

import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView;
import com.newleaf.app.android.victor.util.g;
import defpackage.b46;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.h46;
import defpackage.j2b;
import defpackage.k8;
import defpackage.kd4;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.yg4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/common/ActivityExtKt$withOnResumed$1"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.MainFragment$showEarnRewardRedPoint$lambda$0$$inlined$withOnResumed$1", f = "MainFragment.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {488}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {489}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
public final class MainFragment$showEarnRewardRedPoint$lambda$0$$inlined$withOnResumed$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isShow$inlined;
    final /* synthetic */ ds5 $this_withOnResumed;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ MainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainFragment$showEarnRewardRedPoint$lambda$0$$inlined$withOnResumed$1(ds5 ds5Var, Continuation continuation, MainFragment mainFragment, boolean z) {
        super(2, continuation);
        this.$this_withOnResumed = ds5Var;
        this.this$0 = mainFragment;
        this.$isShow$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainFragment$showEarnRewardRedPoint$lambda$0$$inlined$withOnResumed$1(this.$this_withOnResumed, continuation, this.this$0, this.$isShow$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainFragment$showEarnRewardRedPoint$lambda$0$$inlined$withOnResumed$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x0131 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        com.google.android.material.tabs.b bVarH;
        View view;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            qr5 lifecycle = this.$this_withOnResumed.getLifecycle();
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a.e;
            boolean zS = yg4Var.s(getContext());
            if (zS) {
                final MainFragment mainFragment = this.this$0;
                final boolean z = this.$isShow$inlined;
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.MainFragment$showEarnRewardRedPoint$lambda$0$$inlined$withOnResumed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
                    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        com.google.android.material.tabs.b bVarH2;
                        View view2;
                        l lVar = xxa.a;
                        if (lVar.I() != 1 || lVar.b0()) {
                            ArrayList arrayList = mainFragment.g;
                            int size = arrayList.size();
                            int i3 = 0;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    i3 = -1;
                                    break;
                                }
                                Object obj2 = arrayList.get(i4);
                                i4++;
                                int i5 = i3 + 1;
                                if (i3 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if (((h46) obj2).a == TabType.REWARDS) {
                                    break;
                                }
                                i3 = i5;
                            }
                            if (i3 != -1 && (bVarH2 = ((k8) mainFragment.k()).x.h(i3)) != null && (view2 = bVarH2.f) != null) {
                                if (z) {
                                    EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = ((k8) mainFragment.k()).z;
                                    earnRewardBubbleAnimatorView.getClass();
                                    if (earnRewardBubbleAnimatorView.getVisibility() == 0) {
                                        EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView2 = ((k8) mainFragment.k()).z;
                                        earnRewardBubbleAnimatorView2.getClass();
                                        earnRewardBubbleAnimatorView2.setVisibility(8);
                                    }
                                }
                                l lVar2 = xxa.a;
                                if (!lVar2.P()) {
                                    ImageView imageView = (ImageView) view2.findViewById(R.id.iv_red_point);
                                    imageView.getClass();
                                    imageView.setVisibility(z ? 0 : 8);
                                } else if (lVar2.P()) {
                                    g gVar = g.a;
                                    if (g.i() != 0) {
                                        ImageView imageView2 = (ImageView) view2.findViewById(R.id.iv_red_point);
                                        imageView2.getClass();
                                        imageView2.setVisibility(z ? 0 : 8);
                                    }
                                }
                            }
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
                    l lVar = xxa.a;
                    if (lVar.I() != 1 || lVar.b0()) {
                        ArrayList arrayList = this.this$0.g;
                        int size = arrayList.size();
                        int i3 = 0;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size) {
                                i3 = -1;
                                break;
                            }
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            int i5 = i3 + 1;
                            if (i3 < 0) {
                                cd1.n();
                                throw null;
                            }
                            if (((h46) obj2).a == TabType.REWARDS) {
                                break;
                            }
                            i3 = i5;
                        }
                        if (i3 != -1 && (bVarH = ((k8) this.this$0.k()).x.h(i3)) != null && (view = bVarH.f) != null) {
                            if (this.$isShow$inlined) {
                                EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = ((k8) this.this$0.k()).z;
                                earnRewardBubbleAnimatorView.getClass();
                                if (earnRewardBubbleAnimatorView.getVisibility() == 0) {
                                    EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView2 = ((k8) this.this$0.k()).z;
                                    earnRewardBubbleAnimatorView2.getClass();
                                    earnRewardBubbleAnimatorView2.setVisibility(8);
                                }
                            }
                            l lVar2 = xxa.a;
                            if (!lVar2.P()) {
                                ImageView imageView = (ImageView) view.findViewById(R.id.iv_red_point);
                                imageView.getClass();
                                imageView.setVisibility(this.$isShow$inlined ? 0 : 8);
                            } else if (lVar2.P()) {
                                g gVar = g.a;
                                if (g.i() != 0) {
                                    ImageView imageView2 = (ImageView) view.findViewById(R.id.iv_red_point);
                                    imageView2.getClass();
                                    imageView2.setVisibility(this.$isShow$inlined ? 0 : 8);
                                }
                            }
                        }
                    }
                    Unit unit = Unit.a;
                } else {
                    final MainFragment mainFragment2 = this.this$0;
                    final boolean z2 = this.$isShow$inlined;
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.MainFragment$showEarnRewardRedPoint$lambda$0$$inlined$withOnResumed$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Code duplicated, block: B:35:0x0093  */
                        /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            com.google.android.material.tabs.b bVarH2;
                            View view2;
                            l lVar3 = xxa.a;
                            if (lVar3.I() != 1 || lVar3.b0()) {
                                ArrayList arrayList2 = mainFragment2.g;
                                int size2 = arrayList2.size();
                                int i6 = 0;
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= size2) {
                                        i6 = -1;
                                        break;
                                    }
                                    Object obj3 = arrayList2.get(i7);
                                    i7++;
                                    int i8 = i6 + 1;
                                    if (i6 < 0) {
                                        cd1.n();
                                        throw null;
                                    }
                                    if (((h46) obj3).a == TabType.REWARDS) {
                                        break;
                                    }
                                    i6 = i8;
                                }
                                if (i6 != -1 && (bVarH2 = ((k8) mainFragment2.k()).x.h(i6)) != null && (view2 = bVarH2.f) != null) {
                                    if (z2) {
                                        EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView3 = ((k8) mainFragment2.k()).z;
                                        earnRewardBubbleAnimatorView3.getClass();
                                        if (earnRewardBubbleAnimatorView3.getVisibility() == 0) {
                                            EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView4 = ((k8) mainFragment2.k()).z;
                                            earnRewardBubbleAnimatorView4.getClass();
                                            earnRewardBubbleAnimatorView4.setVisibility(8);
                                        }
                                    }
                                    l lVar4 = xxa.a;
                                    if (!lVar4.P()) {
                                        ImageView imageView3 = (ImageView) view2.findViewById(R.id.iv_red_point);
                                        imageView3.getClass();
                                        imageView3.setVisibility(z2 ? 0 : 8);
                                    } else if (lVar4.P()) {
                                        g gVar2 = g.a;
                                        if (g.i() != 0) {
                                            ImageView imageView4 = (ImageView) view2.findViewById(R.id.iv_red_point);
                                            imageView4.getClass();
                                            imageView4.setVisibility(z2 ? 0 : 8);
                                        }
                                    }
                                }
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
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
