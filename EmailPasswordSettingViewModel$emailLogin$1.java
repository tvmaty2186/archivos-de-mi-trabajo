package com.newleaf.app.android.victor.login.email.v2;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ir3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/bean/UserInfo;", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$emailLogin$1", f = "EmailPasswordSettingViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {68, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE}, m = "invokeSuspend", n = {"$this$flow", "loginParams", "$this$flow", "loginParams", "resp", "rewardCoins"}, nl = {69, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"}, v = 2)
final class EmailPasswordSettingViewModel$emailLogin$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $password;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailPasswordSettingViewModel$emailLogin$1(f fVar, String str, Continuation<? super EmailPasswordSettingViewModel$emailLogin$1> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$password = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmailPasswordSettingViewModel$emailLogin$1 emailPasswordSettingViewModel$emailLogin$1 = new EmailPasswordSettingViewModel$emailLogin$1(this.this$0, this.$password, continuation);
        emailPasswordSettingViewModel$emailLogin$1.L$0 = obj;
        return emailPasswordSettingViewModel$emailLogin$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((EmailPasswordSettingViewModel$emailLogin$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x01ac, code lost:
    
        if (r2.emit(r9, r29) == r3) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$emailLogin$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
