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
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CoroutinesUtils$launch$1$2$1", f = "CoroutinesUtils.kt", i = {}, l = {115, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 126}, s = {}, v = 2)
public final class CoroutinesUtils$launch$1$2$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ErrException, Continuation<? super Unit>, Object> $err;
    final /* synthetic */ Throwable $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesUtils$launch$1$2$1(Throwable th, Function2<? super ErrException, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super CoroutinesUtils$launch$1$2$1> continuation) {
        super(2, continuation);
        this.$it = th;
        this.$err = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutinesUtils$launch$1$2$1(this.$it, this.$err, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CoroutinesUtils$launch$1$2$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r1.invoke(r4, r11) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r1.invoke(r3, r11) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        if (r12.invoke(r5, r11) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0084, code lost:
    
        return r0;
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            goto L19
        L12:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            r11 = 0
            return r11
        L19:
            kotlin.b.b(r12)
            goto L85
        L1d:
            kotlin.b.b(r12)
            java.lang.Throwable r12 = r11.$it
            boolean r1 = r12 instanceof java.io.FileNotFoundException
            if (r1 != 0) goto L68
            boolean r1 = r12 instanceof com.google.gson.JsonSyntaxException
            if (r1 == 0) goto L2b
            goto L68
        L2b:
            boolean r12 = r12 instanceof com.newleaf.app.android.victor.net.TimeOutException
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.net.exception.ErrException, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r11.$err
            if (r12 == 0) goto L4d
            if (r1 == 0) goto L85
            com.newleaf.app.android.victor.net.exception.ErrException r4 = new com.newleaf.app.android.victor.net.exception.ErrException
            r12 = 2131952832(0x7f1304c0, float:1.9542118E38)
            java.lang.String r6 = defpackage.ji1.o(r12)
            r8 = 4
            r9 = 0
            java.lang.String r5 = "-2"
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            r11.label = r3
            java.lang.Object r11 = r1.invoke(r4, r11)
            if (r11 != r0) goto L85
            goto L84
        L4d:
            if (r1 == 0) goto L85
            com.newleaf.app.android.victor.net.exception.ErrException r3 = new com.newleaf.app.android.victor.net.exception.ErrException
            java.lang.Throwable r12 = r11.$it
            java.lang.String r5 = r12.getMessage()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "-6"
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r11.label = r2
            java.lang.Object r11 = r1.invoke(r3, r11)
            if (r11 != r0) goto L85
            goto L84
        L68:
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.net.exception.ErrException, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r12 = r11.$err
            if (r12 == 0) goto L85
            com.newleaf.app.android.victor.net.exception.ErrException r5 = new com.newleaf.app.android.victor.net.exception.ErrException
            java.lang.Throwable r1 = r11.$it
            java.lang.String r7 = r1.getMessage()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "-5"
            r8 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r11.label = r4
            java.lang.Object r11 = r12.invoke(r5, r11)
            if (r11 != r0) goto L85
        L84:
            return r0
        L85:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.CoroutinesUtils$launch$1$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
