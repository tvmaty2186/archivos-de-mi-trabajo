package com.mbridge.msdk.nativex.view;

import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.OnMBMediaViewListener;
import com.mbridge.msdk.out.OnMBMediaViewListenerPlus;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface c {
    void destroy();

    float getMediaContentAspectRatio();

    void onAttachedToWindow();

    void onDetachedFromWindow();

    void onVisibilityChanged(int i2);

    void onWindowFocusChanged(boolean z);

    void setAllowLoopPlay(boolean z);

    void setAllowScreenChange(boolean z);

    void setAllowVideoRefresh(boolean z);

    void setFollowActivityOrientation(boolean z);

    void setFullScreenViewBackgroundColor(int i2);

    void setIsAllowFullScreen(boolean z);

    void setNativeAd(Campaign campaign);

    void setOnMediaViewListener(OnMBMediaViewListener onMBMediaViewListener);

    void setOnMediaViewListener(OnMBMediaViewListenerPlus onMBMediaViewListenerPlus);

    void setProgressVisibility(boolean z);

    void setSoundIndicatorVisibility(boolean z);

    void setVideoSoundOnOff(boolean z);
}
