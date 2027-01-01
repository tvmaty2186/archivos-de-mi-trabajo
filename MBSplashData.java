package com.mbridge.msdk.dycreator.bridge;

import com.mbridge.msdk.dycreator.viewdata.base.a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MBSplashData implements a {
    private DyOption a;
    private String b;
    private String c;
    private String d;
    private String e;
    private CampaignEx f;
    private int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1312i;
    private float j;
    private int k = 0;

    public MBSplashData(DyOption dyOption) {
        this.a = dyOption;
        this.f = dyOption.getCampaignEx();
    }

    public String getAdClickText() {
        return this.c;
    }

    public String getAppInfo() {
        return this.b;
    }

    @Override // com.mbridge.msdk.dycreator.viewdata.base.a
    public CampaignEx getBindData() {
        return this.f;
    }

    public int getClickType() {
        return this.k;
    }

    public String getCountDownText() {
        return this.d;
    }

    public DyOption getDyOption() {
        return this.a;
    }

    @Override // com.mbridge.msdk.dycreator.viewdata.base.a
    public DyOption getEffectData() {
        return this.a;
    }

    public int getLogoImage() {
        return this.f1311h;
    }

    public String getLogoText() {
        return this.e;
    }

    public int getNoticeImage() {
        return this.g;
    }

    public float getxInScreen() {
        return this.f1312i;
    }

    public float getyInScreen() {
        return this.j;
    }

    public void setAdClickText(String str) {
        this.c = str;
    }

    public void setAppInfo(String str) {
        this.b = str;
    }

    public void setClickType(int i2) {
        this.k = i2;
    }

    public void setCountDownText(String str) {
        this.d = str;
    }

    public void setLogoImage(int i2) {
        this.f1311h = i2;
    }

    public void setLogoText(String str) {
        this.e = str;
    }

    public void setNoticeImage(int i2) {
        this.g = i2;
    }

    public void setxInScreen(float f) {
        this.f1312i = f;
    }

    public void setyInScreen(float f) {
        this.j = f;
    }
}
