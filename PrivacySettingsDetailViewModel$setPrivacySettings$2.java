package com.newleaf.app.android.victor.profile.setting.privacy;

import defpackage.d78;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailViewModel$setPrivacySettings$2", f = "PrivacySettingsDetailViewModel.kt", i = {1, 1}, l = {63, 82}, m = "invokeSuspend", n = {"ret", "$i$f$runOnMain"}, nl = {64, 85}, s = {"L$0", "I$0"}, v = 2)
final class PrivacySettingsDetailViewModel$setPrivacySettings$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onSuccess;
    final /* synthetic */ int $type;
    final /* synthetic */ int $value;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ d78 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacySettingsDetailViewModel$setPrivacySettings$2(int i2, int i3, d78 d78Var, Function0<Unit> function0, Continuation<? super PrivacySettingsDetailViewModel$setPrivacySettings$2> continuation) {
        super(2, continuation);
        this.$type = i2;
        this.$value = i3;
        this.this$0 = d78Var;
        this.$onSuccess = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivacySettingsDetailViewModel$setPrivacySettings$2(this.$type, this.$value, this.this$0, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PrivacySettingsDetailViewModel$setPrivacySettings$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (defpackage.ki1.S(r1, r4, r10) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r10 = r10.L$0
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            kotlin.b.b(r11)
            goto L63
        L16:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L1d:
            kotlin.b.b(r11)
            goto L35
        L21:
            kotlin.b.b(r11)
            n3b r11 = defpackage.qp.c()
            int r1 = r10.$type
            int r4 = r10.$value
            r10.label = r3
            java.lang.Object r11 = r11.T(r1, r4, r10)
            if (r11 != r0) goto L35
            goto L62
        L35:
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            if (r11 == 0) goto L66
            boolean r1 = r11.isSuccess()
            if (r1 != r3) goto L66
            int r6 = r10.$type
            int r7 = r10.$value
            d78 r8 = r10.this$0
            kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r10.$onSuccess
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1 r4 = new com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1
            r5 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$0 = r11
            r11 = 0
            r10.I$0 = r11
            r10.label = r2
            java.lang.Object r10 = defpackage.ki1.S(r1, r4, r10)
            if (r10 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L66:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            if (r11 == 0) goto L6d
            int r10 = r11.code
            goto L6e
        L6d:
            r10 = -1
        L6e:
            java.lang.String r1 = java.lang.String.valueOf(r10)
            if (r11 == 0) goto L7b
            java.lang.String r10 = r11.msg
            if (r10 != 0) goto L79
            goto L7b
        L79:
            r2 = r10
            goto L7e
        L7b:
            java.lang.String r10 = "data is error"
            goto L79
        L7e:
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailViewModel$setPrivacySettings$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
