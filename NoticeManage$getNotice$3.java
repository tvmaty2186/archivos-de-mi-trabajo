package com.newleaf.app.android.victor.common;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.NoticeManage$getNotice$3", f = "NoticeManage.kt", i = {0, 1, 1, 1, 1, 1, 2, 2}, l = {82, 207, 218}, m = "invokeSuspend", n = {"recallParam", "recallParam", "resp", "$completion$iv", "$i$a$-let-NoticeManage$getNotice$3$2", "$i$f$runOnMain", "recallParam", "$i$f$runOnMain"}, nl = {85, 210, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "I$0"}, v = 2)
final class NoticeManage$getNotice$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $onlyRecall;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeManage$getNotice$3(Integer num, Continuation<? super NoticeManage$getNotice$3> continuation) {
        super(2, continuation);
        this.$onlyRecall = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeManage$getNotice$3(this.$onlyRecall, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeManage$getNotice$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0102  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e5  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0206, code lost:
    
        if (defpackage.ki1.S(r14, r2, r13) == r0) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.NoticeManage$getNotice$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
