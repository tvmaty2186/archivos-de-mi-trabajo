package com.newleaf.app.android.victor.lottery;

import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.hall.TabType;
import defpackage.h36;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nk2;
import defpackage.v57;
import defpackage.wq8;
import defpackage.ws1;
import defpackage.xxa;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.lottery.LotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1", f = "LotteryPopupManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class LotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ LotteryPopupConfig $config$inlined;
    final /* synthetic */ long $requestGeneration$inlined;
    final /* synthetic */ String $requestUserId$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, long j, String str, LotteryPopupConfig lotteryPopupConfig) {
        super(2, continuation);
        this.$requestGeneration$inlined = j;
        this.$requestUserId$inlined = str;
        this.$config$inlined = lotteryPopupConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1 lotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1 = new LotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1(continuation, this.$requestGeneration$inlined, this.$requestUserId$inlined, this.$config$inlined);
        lotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return lotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String activity_url;
        List<Integer> trigger_timings;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        if (this.$requestGeneration$inlined == a.f2138h && Intrinsics.b(this.$requestUserId$inlined, xxa.a.A())) {
            LotteryPopupConfig lotteryPopupConfig = this.$config$inlined;
            String config_id = lotteryPopupConfig.getConfig_id();
            if (config_id == null) {
                config_id = "";
            }
            if (config_id.length() != 0 && (activity_url = lotteryPopupConfig.getActivity_url()) != null && activity_url.length() != 0 && (trigger_timings = lotteryPopupConfig.getTrigger_timings()) != null && trigger_timings.contains(1) && h36.g.g(config_id, lotteryPopupConfig.getFrequency())) {
                HashMap map = nk2.a;
                TabType tabType = TabType.HOME;
                if (!nk2.a(tabType).i(wq8.a(LotteryWebDialog.class))) {
                    nk2.a(tabType).b(v57.q(lotteryPopupConfig, 1, null, null, null, null, null, null, null));
                }
            }
        }
        return Unit.a;
    }
}
