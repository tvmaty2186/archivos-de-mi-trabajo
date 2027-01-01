package com.newleaf.app.android.victor.common;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.NoticeResp;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.NoticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1", f = "NoticeManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NoticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NoticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1 noticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1 = new NoticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1(continuation, this.$resp$inlined);
        noticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1.L$0 = obj;
        return noticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeManage$getNotice$3$invokeSuspend$lambda$1$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        xxa.a.E0(((NoticeResp) this.$resp$inlined.data).getAccount(), true);
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_INFO_UPDATE).post("");
        return Unit.a;
    }
}
