package com.cms.ad.sdk.interceptor.unit;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cms/ad/sdk/interceptor/unit/UnitLinkInfoInterceptor;", "Lcom/cms/ad/sdk/interceptor/unit/AdUnitInterceptor;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "process", "", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnitLinkInfoInterceptor extends AdUnitInterceptor {

    @NotNull
    private final String TAG = "UnitLinkInfoInterceptor";

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.unit.UnitLinkInfoInterceptor$process$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.unit.UnitLinkInfoInterceptor", f = "UnitLinkInfoInterceptor.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5}, l = {16, 17, 20, 21, 24, 27}, m = "process", n = {"context", "adLinkInfo", "adUnitState", "context", "adLinkInfo", "adUnitState", "context", "adLinkInfo", "adUnitState", "context", "adLinkInfo", "adUnitState", "context", "adLinkInfo", "adUnitState", "context", "adLinkInfo", "adUnitState", "newAdLinkInfo"}, nl = {17, 18, 21, 22, 25, -1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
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
            return UnitLinkInfoInterceptor.this.process(null, null, null, this);
        }
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:32:0x0113  */
    /* JADX WARN: Code duplicated, block: B:35:0x011e  */
    /* JADX WARN: Code duplicated, block: B:40:0x015d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0177 A[PHI: r9 r10 r11
      0x0177: PHI (r9v16 com.cms.ad.sdk.request.AdUnitState) = (r9v11 com.cms.ad.sdk.request.AdUnitState), (r9v18 com.cms.ad.sdk.request.AdUnitState) binds: [B:41:0x0174, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r10v8 com.cms.ad.sdk.request.AdLinkInfo) = (r10v4 com.cms.ad.sdk.request.AdLinkInfo), (r10v14 com.cms.ad.sdk.request.AdLinkInfo) binds: [B:41:0x0174, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r11v9 android.content.Context) = (r11v5 android.content.Context), (r11v11 android.content.Context) binds: [B:41:0x0174, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x01a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00f3, code lost:
    
        if (r8.printCache(r12, r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0155, code lost:
    
        if (r8.printCache(r12, r0) == r1) goto L45;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x00bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x011e, please report this as an issue */
    @Override // com.cms.ad.sdk.interceptor.unit.AdUnitInterceptor
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object process(@org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdLinkInfo r10, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdUnitState r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.unit.UnitLinkInfoInterceptor.process(android.content.Context, com.cms.ad.sdk.request.AdLinkInfo, com.cms.ad.sdk.request.AdUnitState, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
