package com.newleaf.app.android.victor.deeplink;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$webToAppLinkReport$1", f = "CustomDeepLinkHandler.kt", i = {1, 1}, l = {111, 155}, m = "invokeSuspend", n = {"paramS", "$i$f$runOnMain"}, nl = {112, 158}, s = {"L$0", "I$0"}, v = 2)
final class CustomDeepLinkHandler$webToAppLinkReport$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ long $duration;
    final /* synthetic */ String $errInfo;
    final /* synthetic */ String $linkInfo;
    final /* synthetic */ int $linkType;
    final /* synthetic */ int $unexecutedReason;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomDeepLinkHandler$webToAppLinkReport$1(String str, int i2, String str2, String str3, long j, int i3, Continuation<? super CustomDeepLinkHandler$webToAppLinkReport$1> continuation) {
        super(2, continuation);
        this.$action = str;
        this.$linkType = i2;
        this.$linkInfo = str2;
        this.$errInfo = str3;
        this.$duration = j;
        this.$unexecutedReason = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomDeepLinkHandler$webToAppLinkReport$1(this.$action, this.$linkType, this.$linkInfo, this.$errInfo, this.$duration, this.$unexecutedReason, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CustomDeepLinkHandler$webToAppLinkReport$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0090, code lost:
    
        if (defpackage.ki1.S(r1, r4, r11) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L18
            java.lang.Object r11 = r11.L$0
            java.util.LinkedHashMap r11 = (java.util.LinkedHashMap) r11
            kotlin.b.b(r12)
            goto L93
        L18:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r2
        L1e:
            kotlin.b.b(r12)
            goto L30
        L22:
            kotlin.b.b(r12)
            r11.label = r4
            r4 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r12 = defpackage.l8c.e(r4, r11)
            if (r12 != r0) goto L30
            goto L92
        L30:
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            java.lang.String r1 = r11.$action
            int r4 = r11.$linkType
            java.lang.String r5 = r11.$linkInfo
            java.lang.String r6 = r11.$errInfo
            long r7 = r11.$duration
            int r9 = r11.$unexecutedReason
            java.lang.String r10 = "_action"
            r12.put(r10, r1)
            java.lang.String r1 = "link_type"
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            r12.put(r1, r4)
            java.lang.String r1 = "link_info"
            r12.put(r1, r5)
            java.lang.String r1 = "_err_info"
            r12.put(r1, r6)
            java.lang.String r1 = "event_duration"
            java.lang.Long r4 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
            r12.put(r1, r4)
            java.lang.String r1 = "unexecuted_reason"
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)
            r12.put(r1, r4)
            com.newleaf.app.android.victor.deeplink.b r1 = com.newleaf.app.android.victor.deeplink.b.I
            boolean r1 = r1.z
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            java.lang.String r4 = "isFirstLaunch"
            r12.put(r4, r1)
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$webToAppLinkReport$1$invokeSuspend$$inlined$runOnMain$1 r4 = new com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$webToAppLinkReport$1$invokeSuspend$$inlined$runOnMain$1
            r4.<init>(r2, r12)
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r11.L$0 = r12
            r12 = 0
            r11.I$0 = r12
            r11.label = r3
            java.lang.Object r11 = defpackage.ki1.S(r1, r4, r11)
            if (r11 != r0) goto L93
        L92:
            return r0
        L93:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$webToAppLinkReport$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
