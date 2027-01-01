package com.cms.ad.sdk.interceptor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/cms/ad/sdk/interceptor/SubSlotStateInterceptor;", "Lcom/cms/ad/sdk/interceptor/AdInterceptor;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "process", "", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubSlotStateInterceptor extends AdInterceptor {

    @NotNull
    private final String TAG = "SubSlotStateInterceptor";

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.SubSlotStateInterceptor$process$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.SubSlotStateInterceptor", f = "SubSlotStateInterceptor.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5}, l = {15, 16, 19, 20, 24, 26}, m = "process", n = {"context", "adLinkInfo", "context", "adLinkInfo", "context", "adLinkInfo", "context", "adLinkInfo", "context", "adLinkInfo", "context", "adLinkInfo"}, nl = {16, 17, 20, 21, 25, -1}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return SubSlotStateInterceptor.this.process(null, null, this);
        }
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:40:0x0116  */
    /* JADX WARN: Code duplicated, block: B:43:0x012a A[PHI: r7 r8
      0x012a: PHI (r7v14 com.cms.ad.sdk.request.AdLinkInfo) = (r7v9 com.cms.ad.sdk.request.AdLinkInfo), (r7v16 com.cms.ad.sdk.request.AdLinkInfo) binds: [B:41:0x0127, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x012a: PHI (r8v9 android.content.Context) = (r8v5 android.content.Context), (r8v11 android.content.Context) binds: [B:41:0x0127, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x0130  */
    /* JADX WARN: Code duplicated, block: B:51:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00be, code lost:
    
        if (r6.printCache(r9, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x010e, code lost:
    
        if (r6.printCache(r9, r0) == r1) goto L50;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0097, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00e7, please report this as an issue */
    @Override // com.cms.ad.sdk.interceptor.AdInterceptor
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object process(@org.jetbrains.annotations.NotNull android.content.Context r7, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdLinkInfo r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.SubSlotStateInterceptor.process(android.content.Context, com.cms.ad.sdk.request.AdLinkInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
