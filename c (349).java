package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.signal.factory.IJSFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class c extends d {
    private IJSFactory n;

    public c(IJSFactory iJSFactory, CampaignEx campaignEx, com.mbridge.msdk.videocommon.entity.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i2, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i2, z);
        this.n = iJSFactory;
        if (iJSFactory == null) {
            this.a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.d, com.mbridge.msdk.video.module.listener.impl.k, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i2, Object obj) {
        if (this.a) {
            if (i2 == 8) {
                boolean zShowAlertWebView = this.n.getJSContainerModule().showAlertWebView();
                IJSFactory iJSFactory = this.n;
                if (zShowAlertWebView) {
                    iJSFactory.getJSVideoModule().alertWebViewShowed();
                } else {
                    iJSFactory.getJSVideoModule().showAlertView();
                }
            } else if (i2 == 105) {
                this.n.getJSNotifyProxy().a(3, obj.toString());
                i2 = -1;
            } else if (i2 == 107) {
                this.n.getJSContainerModule().showVideoClickView(-1);
                this.n.getJSVideoModule().setCover(false);
                this.n.getJSVideoModule().setMiniEndCardState(false);
                this.n.getJSVideoModule().videoOperate(1);
            } else if (i2 == 112) {
                this.n.getJSVideoModule().setCover(true);
                this.n.getJSVideoModule().setMiniEndCardState(true);
                this.n.getJSVideoModule().videoOperate(2);
            } else if (i2 == 115) {
                com.mbridge.msdk.video.signal.j jSVideoModule = this.n.getJSVideoModule();
                this.n.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
            }
        }
        super.a(i2, obj);
    }
}
