package com.newleaf.app.android.victor.lottery;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import defpackage.b46;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.lottery.LotteryPopupManager$showPlayerPopup$showJob$1", f = "LotteryPopupManager.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {645}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {646}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
final class LotteryPopupManager$showPlayerPopup$showJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $chapterOrderId;
    final /* synthetic */ LotteryPopupConfig $config;
    final /* synthetic */ String $configId;
    final /* synthetic */ Function1<Boolean, Unit> $continueAction;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ Function0<Unit> $refreshPropsAction;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ String $tBookId;
    final /* synthetic */ int $triggerTiming;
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
    public LotteryPopupManager$showPlayerPopup$showJob$1(AppCompatActivity appCompatActivity, LotteryPopupConfig lotteryPopupConfig, int i2, String str, String str2, String str3, int i3, String str4, String str5, Function1<? super Boolean, Unit> function1, String str6, Function0<Unit> function0, Continuation<? super LotteryPopupManager$showPlayerPopup$showJob$1> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
        this.$config = lotteryPopupConfig;
        this.$triggerTiming = i2;
        this.$bookId = str;
        this.$tBookId = str2;
        this.$chapterId = str3;
        this.$chapterOrderId = i3;
        this.$playTraceId = str4;
        this.$reportInfo = str5;
        this.$continueAction = function1;
        this.$configId = str6;
        this.$refreshPropsAction = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LotteryPopupManager$showPlayerPopup$showJob$1(this.$activity, this.$config, this.$triggerTiming, this.$bookId, this.$tBookId, this.$chapterId, this.$chapterOrderId, this.$playTraceId, this.$reportInfo, this.$continueAction, this.$configId, this.$refreshPropsAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LotteryPopupManager$showPlayerPopup$showJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Function1<Boolean, Unit> function1;
        int i2;
        final String str;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj);
            qr5 lifecycle = this.$activity.getLifecycle();
            final LotteryPopupConfig lotteryPopupConfig = this.$config;
            final int i4 = this.$triggerTiming;
            final String str2 = this.$bookId;
            final String str3 = this.$tBookId;
            final String str4 = this.$chapterId;
            final int i5 = this.$chapterOrderId;
            final String str5 = this.$playTraceId;
            final String str6 = this.$reportInfo;
            final AppCompatActivity appCompatActivity = this.$activity;
            Function1<Boolean, Unit> function2 = this.$continueAction;
            String str7 = this.$configId;
            final Function0<Unit> function0 = this.$refreshPropsAction;
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a.e;
            boolean zS = yg4Var.s(getContext());
            if (zS) {
                function1 = function2;
                i2 = 0;
                str = str7;
            } else {
                i2 = 0;
                function1 = function2;
                if (lifecycle.b() == Lifecycle$State.DESTROYED) {
                    kd4.a();
                    return null;
                }
                str = str7;
                if (lifecycle.b().compareTo(lifecycle$State) >= 0) {
                    Integer numBoxInt = Boxing.boxInt(i5);
                    EpisodePlayerActivity episodePlayerActivity = appCompatActivity instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) appCompatActivity : null;
                    String str8 = episodePlayerActivity != null ? episodePlayerActivity.D : null;
                    if (str8 == null) {
                        str8 = "";
                    }
                    LotteryWebDialog lotteryWebDialogQ = v57.q(lotteryPopupConfig, i4, str2, str3, str4, numBoxInt, str5, str6, str8);
                    lotteryWebDialogQ.n = new k16(lotteryWebDialogQ, appCompatActivity, function0, function1, i4, str, 1);
                    a.k = lotteryWebDialogQ;
                    w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    if (!lotteryWebDialogQ.J(supportFragmentManager)) {
                        lotteryWebDialogQ.n = null;
                        if (a.k == lotteryWebDialogQ) {
                            a.k = null;
                        }
                        function1.invoke(Boxing.boxBoolean(false));
                    }
                    Unit unit = Unit.a;
                }
            }
            Function0<Unit> function3 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.lottery.LotteryPopupManager$showPlayerPopup$showJob$1$invokeSuspend$$inlined$withResumed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    LotteryPopupConfig lotteryPopupConfig2 = lotteryPopupConfig;
                    int i6 = i4;
                    String str9 = str2;
                    String str10 = str3;
                    String str11 = str4;
                    Integer numValueOf = Integer.valueOf(i5);
                    String str12 = str5;
                    String str13 = str6;
                    AppCompatActivity appCompatActivity2 = appCompatActivity;
                    EpisodePlayerActivity episodePlayerActivity2 = appCompatActivity2 instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) appCompatActivity2 : null;
                    String str14 = episodePlayerActivity2 != null ? episodePlayerActivity2.D : null;
                    if (str14 == null) {
                        str14 = "";
                    }
                    LotteryWebDialog lotteryWebDialogQ2 = v57.q(lotteryPopupConfig2, i6, str9, str10, str11, numValueOf, str12, str13, str14);
                    AppCompatActivity appCompatActivity3 = appCompatActivity;
                    lotteryWebDialogQ2.n = new k16(lotteryWebDialogQ2, appCompatActivity3, function0, function1, i4, str, 1);
                    a.k = lotteryWebDialogQ2;
                    w supportFragmentManager2 = appCompatActivity3.getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    if (!lotteryWebDialogQ2.J(supportFragmentManager2)) {
                        lotteryWebDialogQ2.n = null;
                        if (a.k == lotteryWebDialogQ2) {
                            a.k = null;
                        }
                        function1.invoke(Boolean.FALSE);
                    }
                    return Unit.a;
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycle);
            this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
            this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
            this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
            int i6 = i2;
            this.I$0 = i6;
            this.I$1 = i6;
            this.Z$0 = zS;
            this.label = 1;
            if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
