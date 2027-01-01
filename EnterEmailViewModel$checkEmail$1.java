package com.newleaf.app.android.victor.login.email.v2;

import defpackage.ir3;
import defpackage.u93;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EnterEmailViewModel$checkEmail$1", f = "EnterEmailViewModel.kt", i = {0, 1, 1, 2, 2, 3, 3, 3}, l = {45, 47, 49, 51}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "resp", "$this$flow", "resp", "$this$flow", "resp", "sendCodeResp"}, nl = {46, 48, 50, 53}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
final class EnterEmailViewModel$checkEmail$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    final /* synthetic */ int $type;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ u93 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEmailViewModel$checkEmail$1(String str, u93 u93Var, int i2, Continuation<? super EnterEmailViewModel$checkEmail$1> continuation) {
        super(2, continuation);
        this.$email = str;
        this.this$0 = u93Var;
        this.$type = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EnterEmailViewModel$checkEmail$1 enterEmailViewModel$checkEmail$1 = new EnterEmailViewModel$checkEmail$1(this.$email, this.this$0, this.$type, continuation);
        enterEmailViewModel$checkEmail$1.L$0 = obj;
        return enterEmailViewModel$checkEmail$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((EnterEmailViewModel$checkEmail$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (r0.emit(r9, r8) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b1, code lost:
    
        if (r0.emit(r4, r8) == r1) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.login.email.v2.EnterEmailViewModel$checkEmail$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
