package com.mbridge.msdk.video.signal.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.dv9;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class h implements com.mbridge.msdk.video.signal.j {
    @Override // com.mbridge.msdk.video.signal.j
    public void alertWebViewShowed() {
        q0.a("DefaultJSVideoModule", "alertWebViewShowed:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void closeVideoOperate(int i2, int i3) {
        q0.a("DefaultJSVideoModule", "closeOperte:close=" + i2 + "closeViewVisible=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void dismissAllAlert() {
        q0.a("DefaultJSVideoModule", "dismissAllAlert");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewHeight() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewLeft() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewRadius() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewTop() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewWidth() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public String getCurrentProgress() {
        q0.a("DefaultJSVideoModule", "getCurrentProgress");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void hideAlertView(int i2) {
        q0.a("DefaultJSVideoModule", "hideAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public boolean isH5Canvas() {
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void notifyCloseBtn(int i2) {
        q0.a("DefaultJSVideoModule", "notifyCloseBtn:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressBarOperate(int i2) {
        q0.a("DefaultJSVideoModule", "progressBarOperate:progressViewVisible=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressOperate(int i2, int i3) {
        q0.a("DefaultJSVideoModule", "progressOperate:progress=" + i2 + "progressViewVisible=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setCover(boolean z) {
        q0.a("DefaultJSVideoModule", "setCover:" + z);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setMiniEndCardState(boolean z) {
        q0.a("DefaultJSVideoModule", "setMiniEndCardState");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setScaleFitXY(int i2) {
        q0.a("DefaultJSVideoModule", "setScaleFitXY:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setVisible(int i2) {
        q0.a("DefaultJSVideoModule", "setVisible:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showAlertView() {
        q0.a("DefaultJSVideoModule", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showIVRewardAlertView(String str) {
        q0.a("DefaultJSVideoModule", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showVideoLocation(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        StringBuilder sbM = jl5.m(i2, i3, "showVideoLocation:marginTop=", ",marginLeft=", ",width=");
        dv9.r(i4, i5, ",height=", ",radius=", sbM);
        dv9.r(i6, i7, ",borderTop=", ",borderTop=", sbM);
        dv9.r(i7, i8, ",borderLeft=", ",borderWidth=", sbM);
        sbM.append(i9);
        sbM.append(",borderHeight=");
        sbM.append(i10);
        q0.a("DefaultJSVideoModule", sbM.toString());
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i2, int i3) {
        q0.a("DefaultJSVideoModule", "soundOperate:mute=" + i2 + ",soundViewVisible=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void videoOperate(int i2) {
        q0.a("DefaultJSVideoModule", "videoOperate:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i2, int i3, String str) {
        StringBuilder sbM = jl5.m(i2, i3, "soundOperate:mute=", ",soundViewVisible=", ",pt=");
        sbM.append(str);
        q0.a("DefaultJSVideoModule", sbM.toString());
    }
}
