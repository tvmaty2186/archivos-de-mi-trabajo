package com.mbridge.msdk.video.signal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface f {
    void configurationChanged(int i2, int i3, int i4);

    boolean endCardShowing();

    void hideAlertWebview();

    void ivRewardAdsWithoutVideo(String str);

    boolean miniCardShowing();

    void readyStatus(int i2);

    void resizeMiniCard(int i2, int i3, int i4);

    boolean showAlertWebView();

    void showEndcard(int i2);

    void showMiniCard(int i2, int i3, int i4, int i5, int i6);

    void showVideoClickView(int i2);

    void showVideoEndCover();
}
