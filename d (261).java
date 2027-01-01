package com.mbridge.msdk.video.module.listener.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.dv9;
import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class d extends k {
    public d(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, com.mbridge.msdk.videocommon.entity.c cVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i2, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i2, z);
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.k, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i2, Object obj) {
        super.a(i2, obj);
        if (this.a) {
            try {
                CampaignEx campaignEx = this.b;
                if (campaignEx != null && campaignEx.getDynamicTempCode() == 5) {
                    a(obj.toString());
                }
            } catch (Exception unused) {
            }
            if (i2 != 105 && i2 != 106 && i2 != 113) {
                if (i2 == 122) {
                    g();
                    return;
                }
                switch (i2) {
                    case 109:
                        a(2);
                        b(2);
                        break;
                    case 110:
                        a(1);
                        b(1);
                        break;
                    case 111:
                        b(1);
                        break;
                }
            }
            com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.b);
            if (i2 != 105) {
                String noticeUrl = this.b.getNoticeUrl();
                if (!TextUtils.isEmpty(noticeUrl)) {
                    if (noticeUrl.contains(com.mbridge.msdk.foundation.same.a.m)) {
                        noticeUrl = noticeUrl.replace(ij6.q(new StringBuilder(), com.mbridge.msdk.foundation.same.a.m, "=", Uri.parse(noticeUrl).getQueryParameter(com.mbridge.msdk.foundation.same.a.m)), com.mbridge.msdk.foundation.same.a.m + "=2");
                    } else {
                        noticeUrl = dv9.l(ij6.s(noticeUrl, "&"), com.mbridge.msdk.foundation.same.a.m, "=2");
                    }
                }
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.b, this.g, noticeUrl, true, false, com.mbridge.msdk.click.retry.a.o);
            }
        }
    }
}
