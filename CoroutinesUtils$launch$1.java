package com.newleaf.app.android.victor.util;

import com.newleaf.app.android.victor.net.exception.ErrException;
import com.vungle.ads.internal.protos.Sdk;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CoroutinesUtils$launch$1", f = "CoroutinesUtils.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {112, 113}, m = "invokeSuspend", n = {"$this$launch", "$this$tryCatch$iv", "it", "$i$f$tryCatch", "$i$a$-tryCatch-CoroutinesUtils$launch$1$1", "$this$launch", "$this$tryCatch$iv", "it", "e$iv", "$i$f$tryCatch", "$i$a$-tryCatch-CoroutinesUtils$launch$1$2"}, nl = {Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 127}, s = {"L$0", "L$1", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 2)
final class CoroutinesUtils$launch$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ws1, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ Function2<ErrException, Continuation<? super Unit>, Object> $err;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesUtils$launch$1(Function2<? super ws1, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super ErrException, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super CoroutinesUtils$launch$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$err = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutinesUtils$launch$1 coroutinesUtils$launch$1 = new CoroutinesUtils$launch$1(this.$block, this.$err, continuation);
        coroutinesUtils$launch$1.L$0 = obj;
        return coroutinesUtils$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CoroutinesUtils$launch$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009f, code lost:
    
        if (defpackage.ki1.S(r8, r9, r10) == r1) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            ws1 r0 = (defpackage.ws1) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L2b
            if (r2 != r4) goto L25
            java.lang.Object r0 = r10.L$3
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Object r0 = r10.L$2
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Object r10 = r10.L$1
            ws1 r10 = (defpackage.ws1) r10
            kotlin.b.b(r11)
            goto La2
        L25:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r3
        L2b:
            int r2 = r10.I$0
            java.lang.Object r5 = r10.L$3
            ws1 r5 = (defpackage.ws1) r5
            java.lang.Object r5 = r10.L$2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r7 = r10.L$1
            ws1 r7 = (defpackage.ws1) r7
            kotlin.b.b(r11)     // Catch: java.lang.Throwable -> L3d
            goto L6a
        L3d:
            r11 = move-exception
            goto L71
        L3f:
            kotlin.b.b(r11)
            kotlin.jvm.functions.Function2<ws1, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r11 = r10.$block
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.net.exception.ErrException, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r10.$err
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L6d
            r10.L$0 = r7     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L6d
            r10.L$1 = r7     // Catch: java.lang.Throwable -> L6d
            r10.L$2 = r2     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L6d
            r10.L$3 = r7     // Catch: java.lang.Throwable -> L6d
            r10.I$0 = r6     // Catch: java.lang.Throwable -> L6d
            r10.I$1 = r6     // Catch: java.lang.Throwable -> L6d
            r10.label = r5     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r11 = r11.invoke(r0, r10)     // Catch: java.lang.Throwable -> L6d
            if (r11 != r1) goto L67
            goto La1
        L67:
            r7 = r0
            r5 = r2
            r2 = r6
        L6a:
            kotlin.Unit r10 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L3d
            goto La4
        L6d:
            r11 = move-exception
            r7 = r0
            r5 = r2
            r2 = r6
        L71:
            r11.printStackTrace()
            pa2 r8 = defpackage.ow2.a
            yg4 r8 = defpackage.b46.a
            com.newleaf.app.android.victor.util.CoroutinesUtils$launch$1$2$1 r9 = new com.newleaf.app.android.victor.util.CoroutinesUtils$launch$1$2$1
            r9.<init>(r11, r5, r3)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r10.L$1 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$2 = r0
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$3 = r11
            r10.I$0 = r2
            r10.I$1 = r6
            r10.label = r4
            java.lang.Object r10 = defpackage.ki1.S(r8, r9, r10)
            if (r10 != r1) goto La2
        La1:
            return r1
        La2:
            kotlin.Unit r10 = kotlin.Unit.a
        La4:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.CoroutinesUtils$launch$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
