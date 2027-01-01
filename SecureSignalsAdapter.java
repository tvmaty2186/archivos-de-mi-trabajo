package com.google.ads.interactivemedia.v3.api.signals;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.VersionInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface SecureSignalsAdapter {
    void collectSignals(@NonNull Context context, @NonNull SecureSignalsCollectSignalsCallback secureSignalsCollectSignalsCallback);

    @NonNull
    VersionInfo getSDKVersion();

    @NonNull
    VersionInfo getVersion();

    void initialize(@NonNull Context context, @NonNull SecureSignalsInitializeCallback secureSignalsInitializeCallback);
}
