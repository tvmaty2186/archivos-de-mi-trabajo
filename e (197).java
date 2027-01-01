package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class e extends f {
    private int e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.task.b f1179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p f1180i;
    JumpLoaderResult b = null;
    private int c = 0;
    private String d = null;
    private g f = null;
    private boolean g = true;
    private Handler j = new Handler(Looper.getMainLooper());

    public e(Context context) {
        this.f1179h = new com.mbridge.msdk.foundation.same.task.b(context);
        this.f1180i = new p(context);
    }

    public void a(String str, CampaignEx campaignEx, g gVar) {
        this.d = new String(campaignEx.getClickURL());
        this.f = gVar;
        this.b = null;
        this.f1180i.a(campaignEx.getClickURL(), gVar, "5".equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode()), campaignEx.getId(), str, campaignEx, true, false, com.mbridge.msdk.click.retry.a.p);
    }

    public void a(String str, CampaignEx campaignEx, g gVar, String str2, boolean z, boolean z2, int i2) {
        String id;
        this.d = str2;
        this.f = gVar;
        this.b = null;
        this.e = i2;
        boolean z3 = false;
        if (campaignEx != null) {
            z3 = "5".equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode());
            id = campaignEx.getId();
        } else {
            id = "";
        }
        this.f1180i.a(str2, gVar, z3, id, str, campaignEx, z, z2, i2);
    }

    public void a() {
        this.g = false;
    }
}
