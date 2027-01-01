package com.bytedance.sdk.openadsdk.component.jw;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pmi;
import com.bytedance.sdk.openadsdk.core.widget.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class sya extends com.bytedance.sdk.openadsdk.core.lt.ul {
    PAGLogoView dj;
    com.bytedance.sdk.openadsdk.core.lt.fby ea;
    final ul fby;
    com.bytedance.sdk.openadsdk.core.lt.fby jc;
    pmi jw;
    pmi lt;
    com.bytedance.sdk.openadsdk.core.lt.fby lud;
    com.bytedance.sdk.openadsdk.core.widget.sya ok;
    com.bytedance.sdk.openadsdk.core.lt.dj sya;
    com.bytedance.sdk.openadsdk.core.lt.fby ul;
    com.bytedance.sdk.openadsdk.core.lt.dj ycx;
    com.bytedance.sdk.openadsdk.core.lt.sya zb;

    public sya(Context context) {
        super(context);
        this.fby = new ul(context);
    }

    public abstract com.bytedance.sdk.openadsdk.core.lt.dj getAdIconView();

    public PAGLogoView getAdLogo() {
        return this.dj;
    }

    public abstract com.bytedance.sdk.openadsdk.core.lt.fby getAdTitleTextView();

    public com.bytedance.sdk.openadsdk.core.lt.dj getBackImage() {
        return this.ycx;
    }

    public com.bytedance.sdk.openadsdk.core.lt.fby getClickButton() {
        return this.lud;
    }

    public com.bytedance.sdk.openadsdk.core.lt.fby getContent() {
        return this.ea;
    }

    public com.bytedance.sdk.openadsdk.core.widget.sya getDspAdChoice() {
        return this.ok;
    }

    public pmi getHostAppIcon() {
        return this.lt;
    }

    public com.bytedance.sdk.openadsdk.core.lt.fby getHostAppName() {
        return this.ul;
    }

    public pmi getIconOnlyView() {
        return this.jw;
    }

    public com.bytedance.sdk.openadsdk.core.lt.dj getImageView() {
        return this.sya;
    }

    public com.bytedance.sdk.openadsdk.core.lt.lud getOverlayLayout() {
        return null;
    }

    public abstract wie getScoreBar();

    public com.bytedance.sdk.openadsdk.core.lt.fby getTitle() {
        return this.jc;
    }

    public com.bytedance.sdk.openadsdk.core.lt.fby getTopCountDown() {
        ul ulVar = this.fby;
        if (ulVar != null) {
            return ulVar.getTopCountDown();
        }
        return null;
    }

    public View getTopDisLike() {
        ul ulVar = this.fby;
        if (ulVar != null) {
            return ulVar.getTopDislike();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.lt.dj getTopSkip() {
        ul ulVar = this.fby;
        if (ulVar != null) {
            return ulVar.getTopSkip();
        }
        return null;
    }

    public abstract View getUserInfo();

    public com.bytedance.sdk.openadsdk.core.lt.sya getVideoContainer() {
        return this.zb;
    }
}
