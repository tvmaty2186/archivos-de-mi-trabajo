package com.mbridge.msdk.splash.middle;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class b {
    private MBSplashLoadListener a;
    private c b;
    private String c;
    private String d;
    private MBridgeIds e;

    public b(c cVar, MBridgeIds mBridgeIds) {
        this.b = cVar;
        this.e = mBridgeIds;
        if (mBridgeIds != null) {
            this.c = mBridgeIds.getUnitId();
        }
    }

    public void a(CampaignEx campaignEx, int i2) {
        c cVar;
        c cVar2 = this.b;
        if (cVar2 == null || !cVar2.g() || campaignEx == null) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadSuccessed(this.e, i2);
            this.a.isSupportZoomOut(this.e, campaignEx.getFlb() == 1);
        }
        this.b.b(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        j.a(com.mbridge.msdk.foundation.controller.c.n().d(), arrayList, this.c, campaignEx.isBidCampaign());
        if (i2 != 2 || (cVar = this.b) == null) {
            return;
        }
        cVar.b(campaignEx, 0, true);
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(MBSplashLoadListener mBSplashLoadListener) {
        this.a = mBSplashLoadListener;
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar, int i2) {
        c cVar = this.b;
        if (cVar == null || !cVar.g()) {
            return;
        }
        String str = "";
        if (bVar != null) {
            String strL = bVar.l();
            if (!TextUtils.isEmpty(strL)) {
                str = strL;
            }
        }
        MBSplashLoadListener mBSplashLoadListener = this.a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadFailed(this.e, str, i2);
        }
        this.b.b(false);
        j.a(com.mbridge.msdk.foundation.controller.c.n().d(), str, this.c, !TextUtils.isEmpty(this.d), bVar != null ? bVar.d() : null);
    }
}
