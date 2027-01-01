package com.bytedance.sdk.openadsdk.core.xkz;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ul {
    protected VastProperties dj;
    private final AdEvents lt;
    private final AdSession lud;
    protected String sya;
    private boolean ul = false;
    protected boolean ycx = false;
    protected int zb = 0;

    public ul(AdSession adSession, AdEvents adEvents, View view) {
        this.lud = adSession;
        this.lt = adEvents;
        this.sya = adSession.getAdSessionId();
        ycx(view);
    }

    public void dj() {
        ycx(3);
    }

    public void sya() {
        ycx(4);
    }

    public void ycx(int i2) {
        int i3;
        if (this.lud == null || this.lt == null || !lud.sya()) {
            return;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4 || (i3 = this.zb) == 0 || i3 == 4) {
                        return;
                    }
                    this.lud.finish();
                    this.ycx = false;
                } else {
                    if (this.ul) {
                        return;
                    }
                    int i4 = this.zb;
                    if (i4 != 1 && i4 != 2) {
                        return;
                    }
                    this.lt.impressionOccurred();
                    this.ul = true;
                }
            } else {
                if (this.zb != 0) {
                    return;
                }
                this.lud.start();
                if (this.dj == null) {
                    this.dj = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                }
                this.lt.loaded(this.dj);
                this.ycx = true;
                this.dj = null;
            }
        } else {
            if (this.zb != 0) {
                return;
            }
            this.lud.start();
            this.lt.loaded();
            this.ycx = true;
        }
        this.zb = i2;
    }

    public void zb() {
        ycx(1);
    }

    public void zb(int i2) {
    }

    public void ycx(boolean z) {
    }

    public void ycx(boolean z, float f) {
    }

    public void ycx(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.lud) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void ycx(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.lud;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    public boolean ycx() {
        return this.ycx;
    }

    public void ycx(float f, boolean z) {
    }

    public void ycx(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            ycx((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
