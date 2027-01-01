package com.newleaf.app.android.victor.hall;

import androidx.lifecycle.Lifecycle$State;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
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
import defpackage.wk5;
import defpackage.ws1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.MainFragment$jumpDiscoverTable$lambda$0$$inlined$withOnResumed$1", f = "MainFragment.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {473}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {474}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
public final class MainFragment$jumpDiscoverTable$lambda$0$$inlined$withOnResumed$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $channelId$inlined;
    final /* synthetic */ String $channelId2$inlined;
    final /* synthetic */ boolean $refreshFromServer$inlined;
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
    public MainFragment$jumpDiscoverTable$lambda$0$$inlined$withOnResumed$1(ds5 ds5Var, Continuation continuation, Integer num, String str, boolean z, MainFragment mainFragment) {
        super(2, continuation);
        this.$this_withOnResumed = ds5Var;
        this.$channelId$inlined = num;
        this.$channelId2$inlined = str;
        this.$refreshFromServer$inlined = z;
        this.this$0 = mainFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainFragment$jumpDiscoverTable$lambda$0$$inlined$withOnResumed$1(this.$this_withOnResumed, continuation, this.$channelId$inlined, this.$channelId2$inlined, this.$refreshFromServer$inlined, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainFragment$jumpDiscoverTable$lambda$0$$inlined$withOnResumed$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        com.google.android.material.tabs.b bVarH;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            qr5 lifecycle = this.$this_withOnResumed.getLifecycle();
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a.e;
            boolean zS = yg4Var.s(getContext());
            int i3 = 0;
            if (zS) {
                final Integer num = this.$channelId$inlined;
                final String str = this.$channelId2$inlined;
                final boolean z = this.$refreshFromServer$inlined;
                final MainFragment mainFragment = this.this$0;
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.MainFragment$jumpDiscoverTable$lambda$0$$inlined$withOnResumed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        com.google.android.material.tabs.b bVarH2;
                        LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_JUMP_CHANNEL).post(new wk5(num, str, z));
                        ArrayList arrayList = mainFragment.g;
                        int size = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size) {
                                i4 = -1;
                                break;
                            }
                            Object obj2 = arrayList.get(i5);
                            i5++;
                            int i6 = i4 + 1;
                            if (i4 < 0) {
                                cd1.n();
                                throw null;
                            }
                            if (((h46) obj2).a == TabType.HOME) {
                                break;
                            }
                            i4 = i6;
                        }
                        if (i4 != -1 && ((k8) mainFragment.k()).x.getSelectedTabPosition() != i4 && (bVarH2 = ((k8) mainFragment.k()).x.h(i4)) != null) {
                            bVarH2.b();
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
                    LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_JUMP_CHANNEL).post(new wk5(this.$channelId$inlined, this.$channelId2$inlined, this.$refreshFromServer$inlined));
                    ArrayList arrayList = this.this$0.g;
                    int size = arrayList.size();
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
                        if (((h46) obj2).a == TabType.HOME) {
                            break;
                        }
                        i3 = i5;
                    }
                    if (i3 != -1 && ((k8) this.this$0.k()).x.getSelectedTabPosition() != i3 && (bVarH = ((k8) this.this$0.k()).x.h(i3)) != null) {
                        bVarH.b();
                    }
                    Unit unit = Unit.a;
                } else {
                    final Integer num2 = this.$channelId$inlined;
                    final String str2 = this.$channelId2$inlined;
                    final boolean z2 = this.$refreshFromServer$inlined;
                    final MainFragment mainFragment2 = this.this$0;
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.MainFragment$jumpDiscoverTable$lambda$0$$inlined$withOnResumed$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            com.google.android.material.tabs.b bVarH2;
                            LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_JUMP_CHANNEL).post(new wk5(num2, str2, z2));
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
                                if (((h46) obj3).a == TabType.HOME) {
                                    break;
                                }
                                i6 = i8;
                            }
                            if (i6 != -1 && ((k8) mainFragment2.k()).x.getSelectedTabPosition() != i6 && (bVarH2 = ((k8) mainFragment2.k()).x.h(i6)) != null) {
                                bVarH2.b();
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
