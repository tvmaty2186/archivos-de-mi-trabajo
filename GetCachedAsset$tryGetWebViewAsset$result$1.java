package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "<anonymous>", "(Lws1;)Lcom/unity3d/ads/core/data/model/CacheResult;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.unity3d.ads.core.domain.GetCachedAsset$tryGetWebViewAsset$result$1", f = "GetCachedAsset.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
public final class GetCachedAsset$tryGetWebViewAsset$result$1 extends SuspendLambda implements Function2<ws1, Continuation<? super CacheResult>, Object> {
    final /* synthetic */ String $campaignAssetFileName;
    int label;
    final /* synthetic */ GetCachedAsset this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCachedAsset$tryGetWebViewAsset$result$1(GetCachedAsset getCachedAsset, String str, Continuation<? super GetCachedAsset$tryGetWebViewAsset$result$1> continuation) {
        super(2, continuation);
        this.this$0 = getCachedAsset;
        this.$campaignAssetFileName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetCachedAsset$tryGetWebViewAsset$result$1(this.this$0, this.$campaignAssetFileName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super CacheResult> continuation) {
        return ((GetCachedAsset$tryGetWebViewAsset$result$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        CacheRepository cacheRepository = this.this$0.cacheRepository;
        String str = this.$campaignAssetFileName;
        this.label = 1;
        Object objRetrieveFile = cacheRepository.retrieveFile(str, this);
        return objRetrieveFile == coroutine_suspended ? coroutine_suspended : objRetrieveFile;
    }
}
