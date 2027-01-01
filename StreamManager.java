package com.google.ads.interactivemedia.v3.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface StreamManager extends BaseManager {
    long getContentTimeMsForStreamTimeMs(long j);

    @NonNull
    List<CuePoint> getCuePoints();

    @Nullable
    CuePoint getPreviousCuePointForStreamTimeMs(long j);

    @NonNull
    String getStreamId();

    long getStreamTimeMsForContentTimeMs(long j);

    void loadThirdPartyStream(@NonNull String str, @NonNull List<? extends Map<String, String>> list);

    void replaceAdTagParameters(@NonNull Map<String, String> map);
}
