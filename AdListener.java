package io.bidmachine;

import androidx.annotation.NonNull;
import defpackage.eb0;
import io.bidmachine.IAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface AdListener<AdType extends IAd> {
    void onAdClicked(@NonNull AdType adtype);

    void onAdExpired(@NonNull AdType adtype);

    void onAdImpression(@NonNull AdType adtype);

    void onAdLoadFailed(@NonNull AdType adtype, @NonNull eb0 eb0Var);

    void onAdLoaded(@NonNull AdType adtype);

    void onAdShowFailed(@NonNull AdType adtype, @NonNull eb0 eb0Var);
}
