package com.cms.ad.sdk.strategy.metas2s;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/BatchBid;", "", "creative", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "<init>", "(Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;)V", "getCreative", "()Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BatchBid {

    @Nullable
    private final MetaS2sCreative creative;

    public BatchBid(@Nullable MetaS2sCreative metaS2sCreative) {
        this.creative = metaS2sCreative;
    }

    @Nullable
    public final MetaS2sCreative getCreative() {
        return this.creative;
    }
}
