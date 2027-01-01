package com.cms.ad.sdk.interceptor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cms/ad/sdk/interceptor/AdRequestInterceptor;", "Lcom/cms/ad/sdk/interceptor/AdRequestBaseInterceptor;", "<init>", "()V", "process", "", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdRequestInterceptor extends AdRequestBaseInterceptor {

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestInterceptor$process$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestInterceptor", f = "AdRequestInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4}, l = {20, 34, 35, 44, 58}, m = "process", n = {"context", "adLinkInfo", "subDisplayPoint", "$this$forEach$iv", "element$iv", "adUnitState", "$i$a$-let-AdRequestInterceptor$process$2", "$i$f$forEach", "$i$a$-forEach-AdRequestInterceptor$process$2$1", "context", "adLinkInfo", "subDisplayPoint", "list", "$i$a$-let-AdRequestInterceptor$process$2", "context", "adLinkInfo", "subDisplayPoint", "list", "$i$a$-let-AdRequestInterceptor$process$2", "context", "adLinkInfo", "subDisplayPoint", "list", "$i$a$-let-AdRequestInterceptor$process$2", "endTime", "context", "adLinkInfo", "subDisplayPoint", "list", "error", "$i$a$-let-AdRequestInterceptor$process$2"}, nl = {22, 35, 37, 45, 59}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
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
            return AdRequestInterceptor.this.process(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:31:0x0126  */
    /* JADX WARN: Code duplicated, block: B:34:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d1 A[PHI: r0 r2 r4 r5 r7 r8
      0x01d1: PHI (r0v14 int) = (r0v13 int), (r0v13 int), (r0v20 int) binds: [B:52:0x01b2, B:54:0x01cd, B:20:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x01d1: PHI (r2v8 com.cms.ad.sdk.interceptor.AdRequestInterceptor$process$1) = 
      (r2v7 com.cms.ad.sdk.interceptor.AdRequestInterceptor$process$1)
      (r2v7 com.cms.ad.sdk.interceptor.AdRequestInterceptor$process$1)
      (r2v2 com.cms.ad.sdk.interceptor.AdRequestInterceptor$process$1)
     binds: [B:52:0x01b2, B:54:0x01cd, B:20:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x01d1: PHI (r4v12 java.util.List<com.cms.ad.sdk.request.AdUnitState>) = 
      (r4v11 java.util.List<com.cms.ad.sdk.request.AdUnitState>)
      (r4v11 java.util.List<com.cms.ad.sdk.request.AdUnitState>)
      (r4v19 java.util.List<com.cms.ad.sdk.request.AdUnitState>)
     binds: [B:52:0x01b2, B:54:0x01cd, B:20:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x01d1: PHI (r5v9 com.cms.ad.sdk.request.SubSlotState) = 
      (r5v8 com.cms.ad.sdk.request.SubSlotState)
      (r5v8 com.cms.ad.sdk.request.SubSlotState)
      (r5v17 com.cms.ad.sdk.request.SubSlotState)
     binds: [B:52:0x01b2, B:54:0x01cd, B:20:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x01d1: PHI (r7v17 com.cms.ad.sdk.request.AdLinkInfo) = 
      (r7v16 com.cms.ad.sdk.request.AdLinkInfo)
      (r7v16 com.cms.ad.sdk.request.AdLinkInfo)
      (r7v23 com.cms.ad.sdk.request.AdLinkInfo)
     binds: [B:52:0x01b2, B:54:0x01cd, B:20:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x01d1: PHI (r8v10 android.content.Context) = (r8v9 android.content.Context), (r8v9 android.content.Context), (r8v16 android.content.Context) binds: [B:52:0x01b2, B:54:0x01cd, B:20:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0225  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0126 -> B:32:0x012b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.cms.ad.sdk.interceptor.AdInterceptor
    @org.jetbrains.annotations.Nullable
    public java.lang.Object process(@org.jetbrains.annotations.NotNull android.content.Context r31, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdLinkInfo r32, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r33) {
        /*
            Method dump skipped, instruction units count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.AdRequestInterceptor.process(android.content.Context, com.cms.ad.sdk.request.AdLinkInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
