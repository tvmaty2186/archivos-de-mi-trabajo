package com.newleaf.app.android.victor.lottery;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.xxa;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.lottery.LotteryPopupManager$requestPopupConfig$3", f = "LotteryPopupManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class LotteryPopupManager$requestPopupConfig$3 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $requestGeneration;
    final /* synthetic */ String $requestUserId;
    final /* synthetic */ boolean $shouldEnqueueColdStartPopup;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LotteryPopupManager$requestPopupConfig$3(long j, String str, boolean z, Continuation<? super LotteryPopupManager$requestPopupConfig$3> continuation) {
        super(2, continuation);
        this.$requestGeneration = j;
        this.$requestUserId = str;
        this.$shouldEnqueueColdStartPopup = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LotteryPopupManager$requestPopupConfig$3 lotteryPopupManager$requestPopupConfig$3 = new LotteryPopupManager$requestPopupConfig$3(this.$requestGeneration, this.$requestUserId, this.$shouldEnqueueColdStartPopup, continuation);
        lotteryPopupManager$requestPopupConfig$3.L$0 = obj;
        return lotteryPopupManager$requestPopupConfig$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((LotteryPopupManager$requestPopupConfig$3) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        if (this.$requestGeneration != a.f2138h || !Intrinsics.b(this.$requestUserId, xxa.a.A())) {
            return Unit.a;
        }
        a.b = false;
        if (this.$shouldEnqueueColdStartPopup) {
            a.f2139i = true;
        }
        a.d = true;
        rv.C("LotteryPopupManager", "request popup config failed");
        if (a.e) {
            a.e = false;
            a.a.d(false);
        }
        return Unit.a;
    }
}
