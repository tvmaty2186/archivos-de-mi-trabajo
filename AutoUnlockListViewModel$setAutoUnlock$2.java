package com.newleaf.app.android.victor.profile.autounlock;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.r60;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$setAutoUnlock$2", f = "AutoUnlockListViewModel.kt", i = {1, 1}, l = {73, 114}, m = "invokeSuspend", n = {"ret", "$i$f$runOnMain"}, nl = {78, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, s = {"L$0", "I$0"}, v = 2)
final class AutoUnlockListViewModel$setAutoUnlock$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isAuto;
    final /* synthetic */ int $type;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ r60 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoUnlockListViewModel$setAutoUnlock$2(int i2, boolean z, r60 r60Var, Continuation<? super AutoUnlockListViewModel$setAutoUnlock$2> continuation) {
        super(2, continuation);
        this.$type = i2;
        this.$isAuto = z;
        this.this$0 = r60Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoUnlockListViewModel$setAutoUnlock$2(this.$type, this.$isAuto, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AutoUnlockListViewModel$setAutoUnlock$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        if (defpackage.ki1.S(r3, r5, r8) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L18
            java.lang.Object r8 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.b.b(r9)
            goto L7f
        L18:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r4
        L1e:
            kotlin.b.b(r9)
            goto L58
        L22:
            kotlin.b.b(r9)
            gi1 r9 = defpackage.qp.b()
            int r1 = r8.$type
            if (r1 != r3) goto L34
            boolean r1 = r8.$isAuto
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            goto L35
        L34:
            r1 = r4
        L35:
            int r5 = r8.$type
            r6 = 4
            if (r5 != r6) goto L41
            boolean r5 = r8.$isAuto
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            goto L42
        L41:
            r5 = r4
        L42:
            int r6 = r8.$type
            r7 = 3
            if (r6 != r7) goto L4e
            boolean r6 = r8.$isAuto
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            goto L4f
        L4e:
            r6 = r4
        L4f:
            r8.label = r3
            java.lang.Object r9 = r9.l(r1, r5, r6, r8)
            if (r9 != r0) goto L58
            goto L7e
        L58:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            if (r9 == 0) goto L82
            boolean r1 = r9.isSuccess()
            if (r1 != r3) goto L82
            r60 r1 = r8.this$0
            pa2 r3 = defpackage.ow2.a
            yg4 r3 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$setAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$setAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r4, r1)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r9 = 0
            r8.I$0 = r9
            r8.label = r2
            java.lang.Object r8 = defpackage.ki1.S(r3, r5, r8)
            if (r8 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L82:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            if (r9 == 0) goto L88
            java.lang.String r4 = r9.msg
        L88:
            r2 = r4
            r4 = 4
            r5 = 0
            java.lang.String r1 = "-5"
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$setAutoUnlock$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
