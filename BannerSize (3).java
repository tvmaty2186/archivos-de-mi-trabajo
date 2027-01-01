package com.mbridge.msdk.out;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.m0;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class BannerSize {
    public static final int DEV_SET_TYPE = 5;
    public static final int LARGE_TYPE = 1;
    public static final int MEDIUM_TYPE = 2;
    public static final int SMART_TYPE = 3;
    public static final int STANDARD_TYPE = 4;
    private int height;
    private int width;

    public BannerSize(int i2, int i3, int i4) {
        if (i2 == 1) {
            this.height = 90;
            this.width = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
            return;
        }
        if (i2 == 2) {
            this.height = 250;
            this.width = 300;
            return;
        }
        if (i2 == 3) {
            setSmartMode();
            return;
        }
        if (i2 == 4) {
            this.height = 50;
            this.width = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        } else {
            if (i2 != 5) {
                return;
            }
            this.height = i4;
            this.width = i3;
        }
    }

    private void setSmartMode() {
        if (m0.m(c.n().d()) < 720) {
            this.height = 50;
            this.width = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        } else {
            this.height = 90;
            this.width = 728;
        }
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
