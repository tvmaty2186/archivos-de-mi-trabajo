package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleDestroyedException;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ky0;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.yg4;
import java.util.concurrent.CopyOnWriteArrayList;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerContainerView2$initObserve$16$1", f = "PlayerContainerView2.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {6867}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {6868}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
final class PlayerContainerView2$initObserve$16$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $activity;
    final /* synthetic */ Integer $it;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ PlayerContainerView2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2$initObserve$16$1(Context context, PlayerContainerView2 playerContainerView2, Integer num, Continuation<? super PlayerContainerView2$initObserve$16$1> continuation) {
        super(2, continuation);
        this.$activity = context;
        this.this$0 = playerContainerView2;
        this.$it = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerView2$initObserve$16$1(this.$activity, this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerView2$initObserve$16$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00cc A[Catch: Exception -> 0x00fa, TRY_LEAVE, TryCatch #0 {Exception -> 0x00fa, blocks: (B:6:0x001b, B:11:0x002a, B:13:0x0048, B:15:0x0050, B:17:0x005a, B:19:0x0095, B:21:0x00a7, B:23:0x00c3, B:22:0x00b9, B:24:0x00c6, B:25:0x00cb, B:26:0x00cc), top: B:32:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00f9 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = ((EpisodePlayerActivity) this.$activity).getLifecycle();
                final PlayerContainerView2 playerContainerView2 = this.this$0;
                final Integer num = this.$it;
                Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a.e;
                boolean zS = yg4Var.s(getContext());
                if (zS) {
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.player.view.PlayerContainerView2$initObserve$16$1$invokeSuspend$$inlined$withResumed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            playerContainerView2.R.hide();
                            CopyOnWriteArrayList copyOnWriteArrayList = playerContainerView2.getMViewModel().t;
                            num.getClass();
                            CatalogBean catalogBean = (CatalogBean) copyOnWriteArrayList.get(num.intValue());
                            Integer num2 = num;
                            int size = playerContainerView2.getMViewModel().P().size() - playerContainerView2.getMViewModel().W().h().size();
                            if (num2 != null && num2.intValue() == size) {
                                h mViewModel = playerContainerView2.getMViewModel();
                                catalogBean.getClass();
                                num.getClass();
                                mViewModel.p0(catalogBean, num.intValue());
                                PlayerContainerView2 playerContainerView3 = playerContainerView2;
                                l lVar = playerContainerView3.d;
                                if (lVar != null) {
                                    lVar.b(playerContainerView3.getMViewModel().P(), new ky0(playerContainerView2, 7, catalogBean, num));
                                }
                            } else {
                                PlayerContainerView2 playerContainerView4 = playerContainerView2;
                                catalogBean.getClass();
                                num.getClass();
                                PlayerContainerView2.w(playerContainerView4, catalogBean, num.intValue());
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
                        throw new LifecycleDestroyedException();
                    }
                    if (lifecycle.b().compareTo(lifecycle$State) >= 0) {
                        playerContainerView2.R.hide();
                        CopyOnWriteArrayList copyOnWriteArrayList = playerContainerView2.getMViewModel().t;
                        num.getClass();
                        CatalogBean catalogBean = (CatalogBean) copyOnWriteArrayList.get(num.intValue());
                        if (num.intValue() == playerContainerView2.getMViewModel().P().size() - playerContainerView2.getMViewModel().W().h().size()) {
                            h mViewModel = playerContainerView2.getMViewModel();
                            catalogBean.getClass();
                            mViewModel.p0(catalogBean, num.intValue());
                            l lVar = playerContainerView2.d;
                            if (lVar != null) {
                                lVar.b(playerContainerView2.getMViewModel().P(), new ky0(playerContainerView2, 7, catalogBean, num));
                            }
                        } else {
                            catalogBean.getClass();
                            PlayerContainerView2.w(playerContainerView2, catalogBean, num.intValue());
                        }
                        Unit unit = Unit.a;
                    } else {
                        function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.player.view.PlayerContainerView2$initObserve$16$1$invokeSuspend$$inlined$withResumed$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Unit invoke() {
                                playerContainerView2.R.hide();
                                CopyOnWriteArrayList copyOnWriteArrayList2 = playerContainerView2.getMViewModel().t;
                                num.getClass();
                                CatalogBean catalogBean2 = (CatalogBean) copyOnWriteArrayList2.get(num.intValue());
                                Integer num2 = num;
                                int size = playerContainerView2.getMViewModel().P().size() - playerContainerView2.getMViewModel().W().h().size();
                                if (num2 != null && num2.intValue() == size) {
                                    h mViewModel2 = playerContainerView2.getMViewModel();
                                    catalogBean2.getClass();
                                    num.getClass();
                                    mViewModel2.p0(catalogBean2, num.intValue());
                                    PlayerContainerView2 playerContainerView3 = playerContainerView2;
                                    l lVar2 = playerContainerView3.d;
                                    if (lVar2 != null) {
                                        lVar2.b(playerContainerView3.getMViewModel().P(), new ky0(playerContainerView2, 7, catalogBean2, num));
                                    }
                                } else {
                                    PlayerContainerView2 playerContainerView4 = playerContainerView2;
                                    catalogBean2.getClass();
                                    num.getClass();
                                    PlayerContainerView2.w(playerContainerView4, catalogBean2, num.intValue());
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
        } catch (Exception unused) {
        }
        return Unit.a;
    }
}
