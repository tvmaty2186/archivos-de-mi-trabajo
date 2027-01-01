package com.newleaf.app.android.victor.profile.preference;

import com.newleaf.app.android.victor.base.BaseResp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.preference.PreferenceUtils$savePreferenceByNet$2", f = "PreferenceUtils.kt", i = {0, 2, 3, 3}, l = {Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 205, 207, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE}, m = "invokeSuspend", n = {"$i$f$runOnMain", "response", "response", "$i$f$runOnMain"}, nl = {225, 206, 208, 229}, s = {"I$0", "L$0", "L$0", "I$0"}, v = 2)
final class PreferenceUtils$savePreferenceByNet$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<BaseResp<PreferenceSaveResp>, Unit> $completeAction;
    final /* synthetic */ Boolean $isSendSuccessEvent;
    final /* synthetic */ String $params;
    final /* synthetic */ Function0<Unit> $startAction;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreferenceUtils$savePreferenceByNet$2(String str, Function0<Unit> function0, Boolean bool, Function1<? super BaseResp<PreferenceSaveResp>, Unit> function1, Continuation<? super PreferenceUtils$savePreferenceByNet$2> continuation) {
        super(2, continuation);
        this.$params = str;
        this.$startAction = function0;
        this.$isSendSuccessEvent = bool;
        this.$completeAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreferenceUtils$savePreferenceByNet$2(this.$params, this.$startAction, this.$isSendSuccessEvent, this.$completeAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PreferenceUtils$savePreferenceByNet$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        if (defpackage.ki1.S(r5, r7, r9) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r9 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L35
            if (r1 == r7) goto L31
            if (r1 == r5) goto L2d
            if (r1 == r4) goto L25
            if (r1 != r3) goto L1f
            java.lang.Object r9 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            kotlin.b.b(r10)
            goto L99
        L1f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            return r6
        L25:
            java.lang.Object r1 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r1 = (com.newleaf.app.android.victor.base.BaseResp) r1
            kotlin.b.b(r10)
            goto L7b
        L2d:
            kotlin.b.b(r10)
            goto L65
        L31:
            kotlin.b.b(r10)
            goto L4e
        L35:
            kotlin.b.b(r10)
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r9.$startAction
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.preference.PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$1 r8 = new com.newleaf.app.android.victor.profile.preference.PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$1
            r8.<init>(r6, r10)
            r9.I$0 = r2
            r9.label = r7
            java.lang.Object r10 = defpackage.ki1.S(r1, r8, r9)
            if (r10 != r0) goto L4e
            goto L98
        L4e:
            java.lang.String r10 = r9.$params
            boolean r10 = kotlin.text.StringsKt.V(r10)
            if (r10 != 0) goto Lac
            n3b r10 = defpackage.qp.c()
            java.lang.String r1 = r9.$params
            r9.label = r5
            java.lang.Object r10 = r10.N0(r1, r9)
            if (r10 != r0) goto L65
            goto L98
        L65:
            r1 = r10
            com.newleaf.app.android.victor.base.BaseResp r1 = (com.newleaf.app.android.victor.base.BaseResp) r1
            if (r1 == 0) goto L9c
            boolean r10 = r1.isSuccess()
            if (r10 != r7) goto L9c
            r9.L$0 = r1
            r9.label = r4
            java.lang.Object r10 = com.newleaf.app.android.victor.profile.preference.a.b(r9)
            if (r10 != r0) goto L7b
            goto L98
        L7b:
            java.lang.Boolean r10 = r9.$isSendSuccessEvent
            kotlin.jvm.functions.Function1<com.newleaf.app.android.victor.base.BaseResp<com.newleaf.app.android.victor.profile.preference.PreferenceSaveResp>, kotlin.Unit> r4 = r9.$completeAction
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.preference.PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2 r7 = new com.newleaf.app.android.victor.profile.preference.PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2
            r7.<init>(r6, r10, r1, r4)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$0 = r10
            r9.I$0 = r2
            r9.label = r3
            java.lang.Object r9 = defpackage.ki1.S(r5, r7, r9)
            if (r9 != r0) goto L99
        L98:
            return r0
        L99:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L9c:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            if (r1 == 0) goto La2
            java.lang.String r6 = r1.msg
        La2:
            r2 = r6
            r4 = 4
            r5 = 0
            java.lang.String r1 = "-5"
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        Lac:
            java.lang.String r9 = "preference params is empty"
            defpackage.zg0.p(r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.preference.PreferenceUtils$savePreferenceByNet$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
