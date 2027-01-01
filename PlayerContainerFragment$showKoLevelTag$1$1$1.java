package com.newleaf.app.android.victor.interackPlayer.fragment;

import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import io.bidmachine.protobuf.sdk.ErrorReasonAnalytics;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment$showKoLevelTag$1$1$1", f = "PlayerContainerFragment.kt", i = {}, l = {ErrorReasonAnalytics.ERROR_REASON_ANALYTICS_READER_NO_ACCESS_VALUE}, m = "invokeSuspend", n = {}, nl = {2204}, s = {}, v = 2)
final class PlayerContainerFragment$showKoLevelTag$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ KoreanRating $data;
    final /* synthetic */ PlayerContainerFragment $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerFragment$showKoLevelTag$1$1$1(KoreanRating koreanRating, PlayerContainerFragment playerContainerFragment, Continuation<? super PlayerContainerFragment$showKoLevelTag$1$1$1> continuation) {
        super(2, continuation);
        this.$data = koreanRating;
        this.$this_runCatching = playerContainerFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerFragment$showKoLevelTag$1$1$1(this.$data, this.$this_runCatching, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerFragment$showKoLevelTag$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            long gradeShowSecond = ((long) this.$data.getGradeShowSecond()) * 1000;
            this.label = 1;
            if (l8c.e(gradeShowSecond, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        this.$this_runCatching.J().K = true;
        this.$this_runCatching.g0(false);
        return Unit.a;
    }
}
