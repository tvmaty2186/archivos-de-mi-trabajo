package com.newleaf.app.android.victor.ad.backup;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b46;
import defpackage.cb;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.n3b;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qp;
import defpackage.ws1;
import defpackage.yg4;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.backup.AdBackupManage$getNetConfig$2", f = "AdBackupManage.kt", i = {1, 1}, l = {48, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE}, m = "invokeSuspend", n = {"response", "$i$f$runOnMain"}, nl = {49, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, s = {"L$0", "I$0"}, v = 2)
final class AdBackupManage$getNetConfig$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    int label;

    public AdBackupManage$getNetConfig$2(Continuation<? super AdBackupManage$getNetConfig$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdBackupManage$getNetConfig$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdBackupManage$getNetConfig$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0076  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        Object objI0;
        BaseResp baseResp;
        List<AdBackupBean> lists;
        String strU;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            n3b n3bVarC = qp.c();
            this.label = 1;
            objI0 = n3bVarC.i0(this);
            if (objI0 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            kotlin.b.b(obj);
            objI0 = obj;
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            baseResp = (BaseResp) this.L$0;
            kotlin.b.b(obj);
        }
        c cVar = lt8.a;
        lists = ((AdBackupResponse) baseResp.data).getLists();
        if (lists != null) {
            strU = CollectionsKt.U(lists, ",", null, null, new cb(1), 30);
        } else {
            strU = "";
        }
        c.n1(cVar, "preload", null, null, null, null, null, null, null, null, null, null, null, "pocket", null, 0, null, null, null, null, strU, null, null, null, null, null, null, 66580478);
        return Unit.a;
        BaseResp baseResp2 = (BaseResp) objI0;
        if (!baseResp2.isSuccess()) {
            throw new ErrException("-3", baseResp2.msg, null, 4, null);
        }
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a;
        AdBackupManage$getNetConfig$2$invokeSuspend$$inlined$runOnMain$1 adBackupManage$getNetConfig$2$invokeSuspend$$inlined$runOnMain$1 = new AdBackupManage$getNetConfig$2$invokeSuspend$$inlined$runOnMain$1(null, baseResp2);
        this.L$0 = baseResp2;
        this.I$0 = 0;
        this.label = 2;
        if (ki1.S(yg4Var, adBackupManage$getNetConfig$2$invokeSuspend$$inlined$runOnMain$1, this) != coroutine_suspended) {
            baseResp = baseResp2;
            c cVar2 = lt8.a;
            lists = ((AdBackupResponse) baseResp.data).getLists();
            if (lists != null) {
                strU = CollectionsKt.U(lists, ",", null, null, new cb(1), 30);
            } else {
                strU = "";
            }
            c.n1(cVar2, "preload", null, null, null, null, null, null, null, null, null, null, null, "pocket", null, 0, null, null, null, null, strU, null, null, null, null, null, null, 66580478);
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
