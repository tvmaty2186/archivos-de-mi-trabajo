package com.google.ads.interactivemedia.v3.api;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface AdDisplayContainer extends BaseDisplayContainer {
    @NonNull
    VideoAdPlayer getPlayer();

    @Deprecated
    void setPlayer(@NonNull VideoAdPlayer videoAdPlayer);
}
