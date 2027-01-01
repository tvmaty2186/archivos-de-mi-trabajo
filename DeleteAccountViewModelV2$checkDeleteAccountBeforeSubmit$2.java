package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2", f = "DeleteAccountViewModelV2.kt", i = {1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {238, TTAdConstant.DOWNLOAD_URL_CODE, 254}, m = "invokeSuspend", n = {"resp", "data", "account", "$i$f$runOnMain", "resp", "data", "account", "reasonParams", "shouldDelete"}, nl = {239, TTAdConstant.IMAGE_CODE, 256}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
final class DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2(b bVar, Continuation<? super DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00df, code lost:
    
        if (com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.b.l(r12, r5, "main_page", r11) == r0) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
