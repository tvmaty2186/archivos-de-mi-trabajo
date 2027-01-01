package com.google.android.gms.ads.mediation;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface InitializationCompleteCallback {
    void onInitializationFailed(@NonNull AdError adError);

    @Deprecated
    void onInitializationFailed(@NonNull String str);

    void onInitializationSucceeded();
}
