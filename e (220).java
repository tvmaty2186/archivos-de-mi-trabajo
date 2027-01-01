package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.q0;
import defpackage.dv9;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class e implements com.mbridge.msdk.video.signal.f, com.mbridge.msdk.video.signal.h {
    @Override // com.mbridge.msdk.video.signal.f
    public boolean endCardShowing() {
        q0.a("DefaultJSContainerModule", "endCardShowing");
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void hideAlertWebview() {
        q0.a("DefaultJSContainerModule", "hideAlertWebview ,msg=");
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void ivRewardAdsWithoutVideo(String str) {
        q0.a("DefaultJSContainerModule", "ivRewardAdsWithoutVideo,params=");
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean miniCardShowing() {
        q0.a("DefaultJSContainerModule", "miniCardShowing");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void readyStatus(int i2) {
        q0.a("DefaultJSContainerModule", "readyStatus:isReady=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void resizeMiniCard(int i2, int i3, int i4) {
        StringBuilder sbM = jl5.m(i2, i3, "showMiniCard width = ", " height = ", " radius = ");
        sbM.append(i4);
        q0.a("DefaultJSContainerModule", sbM.toString());
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean showAlertWebView() {
        q0.a("DefaultJSContainerModule", "showAlertWebView ,msg=");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showEndcard(int i2) {
        q0.a("DefaultJSContainerModule", "showEndcard,type=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showMiniCard(int i2, int i3, int i4, int i5, int i6) {
        StringBuilder sbM = jl5.m(i2, i3, "showMiniCard top = ", " left = ", " width = ");
        dv9.r(i4, i5, " height = ", " radius = ", sbM);
        sbM.append(i6);
        q0.a("DefaultJSContainerModule", sbM.toString());
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showVideoClickView(int i2) {
        q0.a("DefaultJSContainerModule", "showVideoClickView:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showVideoEndCover() {
        q0.a("DefaultJSContainerModule", "showVideoEndCover");
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void configurationChanged(int i2, int i3, int i4) {
    }
}
