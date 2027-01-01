package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.w10;
import io.bidmachine.AdRequest;
import io.bidmachine.IAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface IAd<SelfType extends IAd, AdRequestType extends AdRequest> {
    boolean canShow();

    void destroy();

    @Nullable
    w10 getAuctionResult();

    boolean isDestroyed();

    boolean isExpired();

    boolean isLoaded();

    boolean isLoading();

    @NonNull
    SelfType load(AdRequestType adrequesttype);

    @NonNull
    SelfType setRendererConfiguration(@Nullable RendererConfiguration rendererConfiguration);
}
