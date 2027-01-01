package com.bytedance.sdk.openadsdk.core.xkz;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class jw extends ul {
    private boolean lt;

    @NonNull
    private final MediaEvents lud;

    public jw(@NonNull AdSession adSession, @NonNull AdEvents adEvents, @NonNull View view, @NonNull MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.lud = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.xkz.ul
    public void ycx(boolean z, float f) {
        if (z) {
            this.dj = VastProperties.createVastPropertiesForSkippableMedia(f, true, Position.STANDALONE);
        } else {
            this.dj = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        ycx(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.xkz.ul
    public void zb(int i2) {
        if (ycx()) {
            switch (i2) {
                case 0:
                    this.lud.pause();
                    break;
                case 1:
                    this.lud.resume();
                    break;
                case 2:
                case 14:
                    this.lud.skipped();
                    break;
                case 4:
                    this.lud.bufferStart();
                    break;
                case 5:
                    this.lud.bufferFinish();
                    break;
                case 6:
                    this.lud.firstQuartile();
                    break;
                case 7:
                    this.lud.midpoint();
                    break;
                case 8:
                    this.lud.thirdQuartile();
                    break;
                case 9:
                    this.lud.complete();
                    break;
                case 10:
                    this.lud.playerStateChange(PlayerState.FULLSCREEN);
                    break;
                case 11:
                    this.lud.playerStateChange(PlayerState.NORMAL);
                    break;
                case 12:
                    this.lud.volumeChange(this.lt ? 0.0f : 1.0f);
                    break;
                case 13:
                    this.lud.adUserInteraction(InteractionType.CLICK);
                    break;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.xkz.ul
    public void ycx(float f, boolean z) {
        if (ycx()) {
            this.lud.start(f, z ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.xkz.ul
    public void ycx(boolean z) {
        this.lt = z;
        zb(12);
    }
}
