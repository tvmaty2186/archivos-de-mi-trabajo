package com.newleaf.app.android.victor.lottery;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import defpackage.b46;
import defpackage.cy7;
import defpackage.j2b;
import defpackage.k16;
import defpackage.kd4;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.v57;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.lottery.LotteryPopupManager$showBundlePopup$showJob$1", f = "LotteryPopupManager.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {641}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {642}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
final class LotteryPopupManager$showBundlePopup$showJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ LotteryPopupConfig $config;
    final /* synthetic */ String $configId;
    final /* synthetic */ Function1<Boolean, Unit> $onDismiss;
    final /* synthetic */ Function0<Unit> $onShowFailed;
    final /* synthetic */ Function0<Unit> $onShown;
    final /* synthetic */ cy7 $player;
    final /* synthetic */ int $scene;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LotteryPopupManager$showBundlePopup$showJob$1(AppCompatActivity appCompatActivity, LotteryPopupConfig lotteryPopupConfig, int i2, cy7 cy7Var, Function0<Unit> function0, Function0<Unit> function1, Function1<? super Boolean, Unit> function2, String str, Continuation<? super LotteryPopupManager$showBundlePopup$showJob$1> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
        this.$config = lotteryPopupConfig;
        this.$scene = i2;
        this.$player = cy7Var;
        this.$onShown = function0;
        this.$onShowFailed = function1;
        this.$onDismiss = function2;
        this.$configId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LotteryPopupManager$showBundlePopup$showJob$1(this.$activity, this.$config, this.$scene, this.$player, this.$onShown, this.$onShowFailed, this.$onDismiss, this.$configId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LotteryPopupManager$showBundlePopup$showJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x012e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        Function0<Unit> function1;
        String str;
        String str2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            qr5 lifecycle = this.$activity.getLifecycle();
            final LotteryPopupConfig lotteryPopupConfig = this.$config;
            final int i3 = this.$scene;
            final cy7 cy7Var = this.$player;
            final AppCompatActivity appCompatActivity = this.$activity;
            final Function0<Unit> function2 = this.$onShown;
            final Function0<Unit> function3 = this.$onShowFailed;
            final Function1<Boolean, Unit> function4 = this.$onDismiss;
            final String str3 = this.$configId;
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a.e;
            boolean zS = yg4Var.s(getContext());
            if (zS) {
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.lottery.LotteryPopupManager$showBundlePopup$showJob$1$invokeSuspend$$inlined$withResumed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        String str4;
                        String str5;
                        String str6;
                        LotteryPopupConfig lotteryPopupConfig2 = lotteryPopupConfig;
                        int i4 = i3;
                        cy7 cy7Var2 = cy7Var;
                        String str7 = cy7Var2 != null ? cy7Var2.a : null;
                        String str8 = cy7Var2 != null ? cy7Var2.b : null;
                        String str9 = cy7Var2 != null ? cy7Var2.c : null;
                        Integer numValueOf = cy7Var2 != null ? Integer.valueOf(cy7Var2.d) : null;
                        cy7 cy7Var3 = cy7Var;
                        String str10 = cy7Var3 != null ? cy7Var3.e : null;
                        String str11 = cy7Var3 != null ? cy7Var3.f : null;
                        AppCompatActivity appCompatActivity2 = appCompatActivity;
                        EpisodePlayerActivity episodePlayerActivity = appCompatActivity2 instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) appCompatActivity2 : null;
                        if (episodePlayerActivity != null) {
                            str6 = episodePlayerActivity.D;
                            str4 = str9;
                            str5 = str10;
                        } else {
                            str4 = str9;
                            str5 = str10;
                            str6 = null;
                        }
                        LotteryWebDialog lotteryWebDialogQ = v57.q(lotteryPopupConfig2, i4, str7, str8, str4, numValueOf, str5, str11, str6);
                        AppCompatActivity appCompatActivity3 = appCompatActivity;
                        lotteryWebDialogQ.n = new k16(lotteryWebDialogQ, appCompatActivity3, cy7Var, function4, i3, str3, 0);
                        a.k = lotteryWebDialogQ;
                        w supportFragmentManager = appCompatActivity3.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        if (lotteryWebDialogQ.J(supportFragmentManager)) {
                            function2.invoke();
                        } else {
                            lotteryWebDialogQ.n = null;
                            if (a.k == lotteryWebDialogQ) {
                                a.k = null;
                            }
                            function3.invoke();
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
                    String str4 = cy7Var != null ? cy7Var.a : null;
                    String str5 = cy7Var != null ? cy7Var.b : null;
                    String str6 = cy7Var != null ? cy7Var.c : null;
                    Integer numBoxInt = cy7Var != null ? Boxing.boxInt(cy7Var.d) : null;
                    String str7 = cy7Var != null ? cy7Var.e : null;
                    String str8 = cy7Var != null ? cy7Var.f : null;
                    EpisodePlayerActivity episodePlayerActivity = appCompatActivity instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) appCompatActivity : null;
                    if (episodePlayerActivity != null) {
                        function1 = function2;
                        str = str3;
                        str2 = episodePlayerActivity.D;
                    } else {
                        function1 = function2;
                        str = str3;
                        str2 = null;
                    }
                    LotteryWebDialog lotteryWebDialogQ = v57.q(lotteryPopupConfig, i3, str4, str5, str6, numBoxInt, str7, str8, str2);
                    lotteryWebDialogQ.n = new k16(lotteryWebDialogQ, appCompatActivity, cy7Var, function4, i3, str, 0);
                    a.k = lotteryWebDialogQ;
                    w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    if (lotteryWebDialogQ.J(supportFragmentManager)) {
                        function1.invoke();
                    } else {
                        lotteryWebDialogQ.n = null;
                        if (a.k == lotteryWebDialogQ) {
                            a.k = null;
                        }
                        function3.invoke();
                    }
                    Unit unit = Unit.a;
                } else {
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.lottery.LotteryPopupManager$showBundlePopup$showJob$1$invokeSuspend$$inlined$withResumed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            String str9;
                            String str10;
                            String str11;
                            LotteryPopupConfig lotteryPopupConfig2 = lotteryPopupConfig;
                            int i4 = i3;
                            cy7 cy7Var2 = cy7Var;
                            String str12 = cy7Var2 != null ? cy7Var2.a : null;
                            String str13 = cy7Var2 != null ? cy7Var2.b : null;
                            String str14 = cy7Var2 != null ? cy7Var2.c : null;
                            Integer numValueOf = cy7Var2 != null ? Integer.valueOf(cy7Var2.d) : null;
                            cy7 cy7Var3 = cy7Var;
                            String str15 = cy7Var3 != null ? cy7Var3.e : null;
                            String str16 = cy7Var3 != null ? cy7Var3.f : null;
                            AppCompatActivity appCompatActivity2 = appCompatActivity;
                            EpisodePlayerActivity episodePlayerActivity2 = appCompatActivity2 instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) appCompatActivity2 : null;
                            if (episodePlayerActivity2 != null) {
                                str11 = episodePlayerActivity2.D;
                                str9 = str14;
                                str10 = str15;
                            } else {
                                str9 = str14;
                                str10 = str15;
                                str11 = null;
                            }
                            LotteryWebDialog lotteryWebDialogQ2 = v57.q(lotteryPopupConfig2, i4, str12, str13, str9, numValueOf, str10, str16, str11);
                            AppCompatActivity appCompatActivity3 = appCompatActivity;
                            lotteryWebDialogQ2.n = new k16(lotteryWebDialogQ2, appCompatActivity3, cy7Var, function4, i3, str3, 0);
                            a.k = lotteryWebDialogQ2;
                            w supportFragmentManager2 = appCompatActivity3.getSupportFragmentManager();
                            supportFragmentManager2.getClass();
                            if (lotteryWebDialogQ2.J(supportFragmentManager2)) {
                                function2.invoke();
                            } else {
                                lotteryWebDialogQ2.n = null;
                                if (a.k == lotteryWebDialogQ2) {
                                    a.k = null;
                                }
                                function3.invoke();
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
