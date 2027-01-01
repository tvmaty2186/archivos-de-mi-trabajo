package com.newleaf.app.android.victor.hall;

import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.hall.discover.fragment.DiscoverHomeFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.manager.k;
import defpackage.b46;
import defpackage.bh7;
import defpackage.ds5;
import defpackage.g46;
import defpackage.h46;
import defpackage.j2b;
import defpackage.k8;
import defpackage.kd4;
import defpackage.ki1;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.sr5;
import defpackage.u82;
import defpackage.ws1;
import defpackage.yg4;
import java.lang.ref.WeakReference;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.MainFragment$initView$$inlined$withOnResumed$1", f = "MainFragment.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {480}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {481}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
public final class MainFragment$initView$$inlined$withOnResumed$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $initialForYouPosition$inlined;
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
    public MainFragment$initView$$inlined$withOnResumed$1(ds5 ds5Var, Continuation continuation, MainFragment mainFragment, int i2) {
        super(2, continuation);
        this.$this_withOnResumed = ds5Var;
        this.this$0 = mainFragment;
        this.$initialForYouPosition$inlined = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainFragment$initView$$inlined$withOnResumed$1(this.$this_withOnResumed, continuation, this.this$0, this.$initialForYouPosition$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainFragment$initView$$inlined$withOnResumed$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x0130 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        DiscoverFirstChannelFragment discoverFirstChannelFragmentV;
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
                final int i3 = this.$initialForYouPosition$inlined;
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.MainFragment$initView$$inlined$withOnResumed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        DiscoverFirstChannelFragment discoverFirstChannelFragmentV2;
                        MainFragment mainFragment2 = mainFragment;
                        if (mainFragment2.l) {
                            int size = mainFragment2.g.size();
                            MainFragment mainFragment3 = mainFragment;
                            if (size <= mainFragment3.f1991h) {
                                mainFragment3.f1991h = 0;
                            }
                            com.google.android.material.tabs.b bVarH = ((k8) mainFragment3.k()).x.h(mainFragment.f1991h);
                            if (bVarH != null) {
                                bVarH.b();
                            }
                            MainFragment mainFragment4 = mainFragment;
                            MainFragment.w(mainFragment4, ((h46) mainFragment4.g.get(mainFragment4.f1991h)).a);
                            DiscoverHomeFragment discoverHomeFragmentV = MainFragment.v(mainFragment);
                            if (discoverHomeFragmentV != null && (discoverFirstChannelFragmentV2 = discoverHomeFragmentV.v()) != null) {
                                discoverFirstChannelFragmentV2.I();
                            }
                        } else if (i3 >= 0) {
                            com.newleaf.app.android.victor.deeplink.b.I.w = false;
                            com.google.android.material.tabs.b bVarH2 = ((k8) mainFragment2.k()).x.h(i3);
                            if (bVarH2 != null) {
                                bVarH2.b();
                            }
                        }
                        String str = com.newleaf.app.android.victor.skin.b.b;
                        bh7.v().getClass();
                        if (k.k.r().getFestival_skin_switch()) {
                            bh7.v().a = new g46(new WeakReference(mainFragment));
                            sr5 sr5VarA = androidx.lifecycle.b.a(mainFragment);
                            pa2 pa2Var2 = ow2.a;
                            ki1.C(sr5VarA, u82.b, null, new MainFragment$initView$1$1(null), 2);
                        }
                        mainFragment.Z();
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
                    MainFragment mainFragment2 = this.this$0;
                    if (mainFragment2.l) {
                        int size = mainFragment2.g.size();
                        MainFragment mainFragment3 = this.this$0;
                        if (size <= mainFragment3.f1991h) {
                            mainFragment3.f1991h = 0;
                        }
                        com.google.android.material.tabs.b bVarH = ((k8) mainFragment3.k()).x.h(this.this$0.f1991h);
                        if (bVarH != null) {
                            bVarH.b();
                        }
                        MainFragment mainFragment4 = this.this$0;
                        MainFragment.w(mainFragment4, ((h46) mainFragment4.g.get(mainFragment4.f1991h)).a);
                        DiscoverHomeFragment discoverHomeFragmentV = MainFragment.v(this.this$0);
                        if (discoverHomeFragmentV != null && (discoverFirstChannelFragmentV = discoverHomeFragmentV.v()) != null) {
                            discoverFirstChannelFragmentV.I();
                        }
                    } else if (this.$initialForYouPosition$inlined >= 0) {
                        com.newleaf.app.android.victor.deeplink.b.I.w = false;
                        com.google.android.material.tabs.b bVarH2 = ((k8) mainFragment2.k()).x.h(this.$initialForYouPosition$inlined);
                        if (bVarH2 != null) {
                            bVarH2.b();
                        }
                    }
                    String str = com.newleaf.app.android.victor.skin.b.b;
                    bh7.v().getClass();
                    if (k.k.r().getFestival_skin_switch()) {
                        bh7.v().a = new g46(new WeakReference(this.this$0));
                        ki1.C(androidx.lifecycle.b.a(this.this$0), u82.b, null, new MainFragment$initView$1$1(null), 2);
                    }
                    this.this$0.Z();
                    Unit unit = Unit.a;
                } else {
                    final MainFragment mainFragment5 = this.this$0;
                    final int i4 = this.$initialForYouPosition$inlined;
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.MainFragment$initView$$inlined$withOnResumed$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            DiscoverFirstChannelFragment discoverFirstChannelFragmentV2;
                            MainFragment mainFragment6 = mainFragment5;
                            if (mainFragment6.l) {
                                int size2 = mainFragment6.g.size();
                                MainFragment mainFragment7 = mainFragment5;
                                if (size2 <= mainFragment7.f1991h) {
                                    mainFragment7.f1991h = 0;
                                }
                                com.google.android.material.tabs.b bVarH3 = ((k8) mainFragment7.k()).x.h(mainFragment5.f1991h);
                                if (bVarH3 != null) {
                                    bVarH3.b();
                                }
                                MainFragment mainFragment8 = mainFragment5;
                                MainFragment.w(mainFragment8, ((h46) mainFragment8.g.get(mainFragment8.f1991h)).a);
                                DiscoverHomeFragment discoverHomeFragmentV2 = MainFragment.v(mainFragment5);
                                if (discoverHomeFragmentV2 != null && (discoverFirstChannelFragmentV2 = discoverHomeFragmentV2.v()) != null) {
                                    discoverFirstChannelFragmentV2.I();
                                }
                            } else if (i4 >= 0) {
                                com.newleaf.app.android.victor.deeplink.b.I.w = false;
                                com.google.android.material.tabs.b bVarH4 = ((k8) mainFragment6.k()).x.h(i4);
                                if (bVarH4 != null) {
                                    bVarH4.b();
                                }
                            }
                            String str2 = com.newleaf.app.android.victor.skin.b.b;
                            bh7.v().getClass();
                            if (k.k.r().getFestival_skin_switch()) {
                                bh7.v().a = new g46(new WeakReference(mainFragment5));
                                sr5 sr5VarA = androidx.lifecycle.b.a(mainFragment5);
                                pa2 pa2Var2 = ow2.a;
                                ki1.C(sr5VarA, u82.b, null, new MainFragment$initView$1$1(null), 2);
                            }
                            mainFragment5.Z();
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
