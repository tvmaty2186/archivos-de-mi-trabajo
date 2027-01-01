package com.cms.ad.sdk.interceptor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/cms/ad/sdk/interceptor/ServiceConfigInterceptor;", "Lcom/cms/ad/sdk/interceptor/AdInterceptor;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "process", "", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServiceConfigInterceptor extends AdInterceptor {

    @NotNull
    private final String TAG = "ServiceConfigInterceptor";

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.ServiceConfigInterceptor$process$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.ServiceConfigInterceptor", f = "ServiceConfigInterceptor.kt", i = {0, 0, 1, 1, 1}, l = {22, 33}, m = "process", n = {"context", "adLinkInfo", "context", "adLinkInfo", "error"}, nl = {24, 34}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ServiceConfigInterceptor.this.process(null, null, this);
        }
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d6, code lost:
    
        if (r0.removeSubSlotIdStatus(r6, r2) == r3) goto L35;
     */
    @Override // com.cms.ad.sdk.interceptor.AdInterceptor
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object process(@org.jetbrains.annotations.NotNull android.content.Context r19, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdLinkInfo r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r21) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.ServiceConfigInterceptor.process(android.content.Context, com.cms.ad.sdk.request.AdLinkInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
