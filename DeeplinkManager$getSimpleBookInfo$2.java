package com.newleaf.app.android.victor.deeplink;

import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.DeeplinkManager$getSimpleBookInfo$2", f = "DeeplinkManager.kt", i = {1, 1}, l = {1727, 1978}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {1728, 1981}, s = {"L$0", "I$0"}, v = 2)
final class DeeplinkManager$getSimpleBookInfo$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ Function1<Throwable, Unit> $errorCallback;
    final /* synthetic */ Function1<SimpleBookInfo, Unit> $successCallback;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DeeplinkManager$getSimpleBookInfo$2(String str, Function1<? super SimpleBookInfo, Unit> function1, Function1<? super Throwable, Unit> function2, Continuation<? super DeeplinkManager$getSimpleBookInfo$2> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$successCallback = function1;
        this.$errorCallback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeeplinkManager$getSimpleBookInfo$2(this.$bookId, this.$successCallback, this.$errorCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DeeplinkManager$getSimpleBookInfo$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L54
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L33
        L21:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            java.lang.String r1 = r7.$bookId
            r7.label = r4
            java.lang.Object r8 = r8.m0(r1, r7)
            if (r8 != r0) goto L33
            goto L53
        L33:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.jvm.functions.Function1<com.newleaf.app.android.victor.bean.SimpleBookInfo, kotlin.Unit> r1 = r7.$successCallback
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r4 = r7.$errorCallback
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.deeplink.DeeplinkManager$getSimpleBookInfo$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.deeplink.DeeplinkManager$getSimpleBookInfo$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r8, r1, r4)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L54
        L53:
            return r0
        L54:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.deeplink.DeeplinkManager$getSimpleBookInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
