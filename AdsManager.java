package com.google.ads.interactivemedia.v3.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface AdsManager extends BaseManager {
    @KeepForSdk
    void clicked();

    void discardAdBreak();

    @NonNull
    List<Float> getAdCuePoints();

    void pause();

    void resume();

    void skip();

    void start();
}
