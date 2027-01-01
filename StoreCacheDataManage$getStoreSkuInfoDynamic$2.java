package com.newleaf.app.android.victor.manager;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.bx9;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.StoreCacheDataManage$getStoreSkuInfoDynamic$2", f = "StoreCacheDataManage.kt", i = {1}, l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 158}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 161}, s = {"I$0"}, v = 2)
final class StoreCacheDataManage$getStoreSkuInfoDynamic$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ bx9 $callback;
    final /* synthetic */ int $isDisable;
    int I$0;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreCacheDataManage$getStoreSkuInfoDynamic$2(j jVar, int i2, bx9 bx9Var, Continuation<? super StoreCacheDataManage$getStoreSkuInfoDynamic$2> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
        this.$isDisable = i2;
        this.$callback = bx9Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreCacheDataManage$getStoreSkuInfoDynamic$2(this.this$0, this.$isDisable, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((StoreCacheDataManage$getStoreSkuInfoDynamic$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        if (defpackage.ki1.S(r4, r5, r7) == r0) goto L33;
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
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L14
            kotlin.b.b(r8)
            goto L9c
        L14:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1a:
            kotlin.b.b(r8)
            goto L56
        L1e:
            kotlin.b.b(r8)
            com.newleaf.app.android.victor.manager.j r8 = r7.this$0
            r8.getClass()
            com.newleaf.app.android.victor.paylib.iap.b r8 = defpackage.na4.a
            boolean r1 = r8.r()
            if (r1 == 0) goto L49
            java.lang.String r1 = "cms_pay"
            java.lang.String r5 = " StoreCacheDataManager checkAndQuerySkuDetail querySkuDetailsAsync"
            defpackage.rv.S(r1, r5)
            com.newleaf.app.android.victor.manager.k r1 = com.newleaf.app.android.victor.manager.k.k
            java.util.ArrayList r5 = r1.e()
            java.lang.String r6 = "inapp"
            com.newleaf.app.android.victor.paylib.iap.b.t(r8, r5, r6)
            java.util.ArrayList r1 = r1.h()
            java.lang.String r5 = "subs"
            com.newleaf.app.android.victor.paylib.iap.b.t(r8, r1, r5)
        L49:
            com.newleaf.app.android.victor.manager.j r8 = r7.this$0
            int r1 = r7.$isDisable
            r7.label = r4
            java.lang.Object r8 = com.newleaf.app.android.victor.manager.j.a(r8, r1, r7)
            if (r8 != r0) goto L56
            goto L9b
        L56:
            com.newleaf.app.android.victor.bean.StoreSkuInfo r8 = (com.newleaf.app.android.victor.bean.StoreSkuInfo) r8
            if (r8 == 0) goto L5e
            com.newleaf.app.android.victor.manager.j r1 = r7.this$0
            r1.a = r8
        L5e:
            com.newleaf.app.android.victor.manager.j r8 = r7.this$0
            com.newleaf.app.android.victor.bean.StoreSkuInfo r1 = r8.a
            if (r1 != 0) goto L83
            java.lang.String r1 = defpackage.ex0.d     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = defpackage.ex0.h(r1)     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L7b
            com.google.gson.Gson r4 = defpackage.qc4.a     // Catch: java.lang.Exception -> L79
            java.lang.Class<com.newleaf.app.android.victor.bean.StoreSkuInfo> r5 = com.newleaf.app.android.victor.bean.StoreSkuInfo.class
            java.lang.Object r1 = r4.fromJson(r1, r5)     // Catch: java.lang.Exception -> L79
            com.newleaf.app.android.victor.bean.StoreSkuInfo r1 = (com.newleaf.app.android.victor.bean.StoreSkuInfo) r1     // Catch: java.lang.Exception -> L79
            if (r1 != 0) goto L81
            goto L7b
        L79:
            r1 = move-exception
            goto L7d
        L7b:
            r1 = r2
            goto L81
        L7d:
            r1.printStackTrace()
            goto L7b
        L81:
            r8.a = r1
        L83:
            bx9 r8 = r7.$callback
            com.newleaf.app.android.victor.manager.j r1 = r7.this$0
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.manager.StoreCacheDataManage$getStoreSkuInfoDynamic$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.manager.StoreCacheDataManage$getStoreSkuInfoDynamic$2$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r2, r8, r1)
            r8 = 0
            r7.I$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r4, r5, r7)
            if (r7 != r0) goto L9c
        L9b:
            return r0
        L9c:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.StoreCacheDataManage$getStoreSkuInfoDynamic$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
