package com.newleaf.app.android.victor.util;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$userLogout$2", f = "CommonNetWorkUtils.kt", i = {0, 0, 1, 1, 1, 1, 1, 1}, l = {TTAdConstant.IMAGE_URL_CODE, 578}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_SERVICE, TJAdUnitConstants.String.BEACON_PARAMS, NotificationCompat.CATEGORY_SERVICE, TJAdUnitConstants.String.BEACON_PARAMS, "resp", "$completion$iv", "$i$a$-let-CommonNetWorkUtils$userLogout$2$1", "$i$f$runOnMain"}, nl = {TTAdConstant.VIDEO_INFO_CODE, 581}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 2)
final class CommonNetWorkUtils$userLogout$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $action;
    final /* synthetic */ Ref$BooleanRef $result;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonNetWorkUtils$userLogout$2(Ref$BooleanRef ref$BooleanRef, Function1<? super Boolean, Unit> function1, Continuation<? super CommonNetWorkUtils$userLogout$2> continuation) {
        super(2, continuation);
        this.$result = ref$BooleanRef;
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonNetWorkUtils$userLogout$2(this.$result, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$userLogout$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00b0, code lost:
    
        if (defpackage.ki1.S(r7, r8, r9) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L36
            if (r1 == r4) goto L2a
            if (r1 != r3) goto L24
            java.lang.Object r0 = r9.L$3
            com.newleaf.app.android.victor.util.CommonNetWorkUtils$userLogout$2 r0 = (com.newleaf.app.android.victor.util.CommonNetWorkUtils$userLogout$2) r0
            java.lang.Object r0 = r9.L$2
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            java.lang.Object r0 = r9.L$1
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r9 = r9.L$0
            gi1 r9 = (defpackage.gi1) r9
            kotlin.b.b(r10)
            goto Lb3
        L24:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            return r2
        L2a:
            java.lang.Object r1 = r9.L$1
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r4 = r9.L$0
            gi1 r4 = (defpackage.gi1) r4
            kotlin.b.b(r10)
            goto L7e
        L36:
            kotlin.b.b(r10)
            java.lang.Class<gi1> r10 = defpackage.gi1.class
            java.lang.Object r10 = defpackage.ji1.n(r10)
            gi1 r10 = (defpackage.gi1) r10
            com.newleaf.app.android.victor.manager.l r1 = defpackage.xxa.a
            r1.getClass()
            java.util.HashMap r5 = com.newleaf.app.android.victor.manager.l.M()
            java.lang.String r6 = "login_mode"
            java.lang.String r7 = "2"
            r5.put(r6, r7)
            java.lang.String r6 = "time_zone"
            java.lang.String r7 = defpackage.ji1.q()
            r5.put(r6, r7)
            java.lang.String r6 = "reinstall"
            java.lang.String r1 = r1.C()
            r5.put(r6, r1)
            defpackage.r32.b(r5)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r9.L$1 = r1
            r9.label = r4
            java.lang.Object r1 = r10.a(r5, r9)
            if (r1 != r0) goto L7b
            goto Lb2
        L7b:
            r4 = r10
            r10 = r1
            r1 = r5
        L7e:
            kotlin.jvm.internal.Ref$BooleanRef r5 = r9.$result
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r6 = r9.$action
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            pa2 r7 = defpackage.ow2.a
            yg4 r7 = defpackage.b46.a
            com.newleaf.app.android.victor.util.CommonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 r8 = new com.newleaf.app.android.victor.util.CommonNetWorkUtils$userLogout$2$invokeSuspend$lambda$0$$inlined$runOnMain$1
            r8.<init>(r2, r10, r5, r6)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r9.L$0 = r2
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r1
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$2 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r9.L$3 = r10
            r10 = 0
            r9.I$0 = r10
            r9.I$1 = r10
            r9.label = r3
            java.lang.Object r9 = defpackage.ki1.S(r7, r8, r9)
            if (r9 != r0) goto Lb3
        Lb2:
            return r0
        Lb3:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.CommonNetWorkUtils$userLogout$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
