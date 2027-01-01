package com.newleaf.app.android.victor.profile.preference;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.preference.PreferencesViewModel$getPreferenceData$2", f = "PreferencesViewModel.kt", i = {1, 1, 1, 1}, l = {43, 194}, m = "invokeSuspend", n = {"response", "preferenceCard", "newItems", "$i$f$runOnMain"}, nl = {44, 197}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
final class PreferencesViewModel$getPreferenceData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferencesViewModel$getPreferenceData$2(c cVar, Continuation<? super PreferencesViewModel$getPreferenceData$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreferencesViewModel$getPreferenceData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PreferencesViewModel$getPreferenceData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (defpackage.ki1.S(r6, r7, r9) == r0) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L29
            if (r1 == r4) goto L25
            if (r1 != r3) goto L1f
            java.lang.Object r0 = r9.L$2
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r9.L$1
            com.newleaf.app.android.victor.profile.preference.PreferenceDetailInfo r0 = (com.newleaf.app.android.victor.profile.preference.PreferenceDetailInfo) r0
            java.lang.Object r9 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            kotlin.b.b(r10)
            goto L78
        L1f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            return r2
        L25:
            kotlin.b.b(r10)
            goto L39
        L29:
            kotlin.b.b(r10)
            n3b r10 = defpackage.qp.c()
            r9.label = r4
            java.lang.Object r10 = r10.J1(r9)
            if (r10 != r0) goto L39
            goto L77
        L39:
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            if (r10 == 0) goto L84
            boolean r1 = r10.isResponceOk()
            if (r1 != r4) goto L84
            T r1 = r10.data
            com.newleaf.app.android.victor.profile.preference.PreferenceDetailInfo r1 = (com.newleaf.app.android.victor.profile.preference.PreferenceDetailInfo) r1
            if (r1 == 0) goto L7b
            com.newleaf.app.android.victor.profile.preference.c r4 = r9.this$0
            java.util.ArrayList r4 = com.newleaf.app.android.victor.profile.preference.c.j(r4, r1)
            com.newleaf.app.android.victor.profile.preference.c r5 = r9.this$0
            pa2 r6 = defpackage.ow2.a
            yg4 r6 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.preference.PreferencesViewModel$getPreferenceData$2$invokeSuspend$$inlined$runOnMain$1 r7 = new com.newleaf.app.android.victor.profile.preference.PreferencesViewModel$getPreferenceData$2$invokeSuspend$$inlined$runOnMain$1
            r7.<init>(r2, r4, r5)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r9.L$2 = r10
            r10 = 0
            r9.I$0 = r10
            r9.label = r3
            java.lang.Object r9 = defpackage.ki1.S(r6, r7, r9)
            if (r9 != r0) goto L78
        L77:
            return r0
        L78:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L7b:
            java.lang.String r9 = "preference data is empty"
            r10 = 4
            java.lang.String r0 = "-3"
            defpackage.gx8.f(r10, r0, r9)
            return r2
        L84:
            com.newleaf.app.android.victor.net.exception.ErrException r3 = new com.newleaf.app.android.victor.net.exception.ErrException
            if (r10 == 0) goto L8a
            java.lang.String r2 = r10.msg
        L8a:
            r5 = r2
            r7 = 4
            r8 = 0
            java.lang.String r4 = "-5"
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.preference.PreferencesViewModel$getPreferenceData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
