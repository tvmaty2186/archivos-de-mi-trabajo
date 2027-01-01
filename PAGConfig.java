package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bykv.vk.openvk.ycx.ycx.ycx.ul.sya;
import com.bytedance.sdk.component.ul.sya.dj;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.syc;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.core.xz;
import com.bytedance.sdk.openadsdk.utils.oby;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class PAGConfig implements InitConfig {
    private static String ul;
    private String fby;
    private String lt;
    private String lud;
    private String ycx;
    private boolean zb;
    private int sya = -1;
    private int dj = 0;

    public static void debugLog(boolean z) {
        if (xz.ycx() != null) {
            if (z) {
                xz.ycx().zb(1);
                xz.ycx().zb();
                return;
            }
            xz.ycx().zb(0);
            dj.ycx(dj.ycx.OFF);
            syc.zb();
            sya.zb();
            htf.zb();
        }
    }

    public static int getPAConsent() {
        if (oby.ea("getPAConsent")) {
            return xz.ycx().lud();
        }
        return -1;
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i2) {
        if (oby.ea("setPAConsent")) {
            if (i2 == 1 || i2 == 0) {
                xz.ycx().dj(i2);
            } else {
                xz.ycx().dj(-2);
            }
        }
    }

    public static void setPackageName(String str) {
        ul = str;
    }

    public static void setUserData(String str) {
        if (xz.ycx() != null) {
            xz.ycx().zb(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAdxId() {
        return this.fby;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.ycx;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.lt;
    }

    public boolean getDebugLog() {
        return this.zb;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getPA() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        return TextUtils.isEmpty(this.lud) ? ul : this.lud;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj(String str) {
        this.fby = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(String str) {
        this.lud = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(String str) {
        this.ycx = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(String str) {
        this.lt = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(int i2) {
        this.dj = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(boolean z) {
        this.zb = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2) {
        this.sya = i2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {
        private String lt;
        private String[] lud;
        private String ul;
        private String ycx;
        private boolean zb;
        private int sya = -1;
        private int dj = 0;
        private String fby = "";

        public Builder appId(String str) {
            this.ycx = str;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.zb(this.ycx);
            pAGConfig.zb(this.dj);
            pAGConfig.ycx(this.sya);
            pAGConfig.ycx(this.zb);
            pAGConfig.sya(this.lt);
            pAGConfig.ycx(this.ul);
            pAGConfig.dj(this.fby);
            return pAGConfig;
        }

        public Builder debugLog(boolean z) {
            this.zb = z;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.lud = strArr;
            return this;
        }

        public Builder setAdxId(String str) {
            this.fby = str;
            return this;
        }

        public Builder setPAConsent(@PAGConstant.PAGPAConsentType int i2) {
            if (i2 == 0 || i2 == 1) {
                this.sya = i2;
                return this;
            }
            this.sya = -2;
            return this;
        }

        public Builder setPackageName(String str) {
            this.lt = str;
            return this;
        }

        public Builder setUserData(String str) {
            this.ul = str;
            return this;
        }

        public Builder titleBarTheme(int i2) {
            this.dj = i2;
            return this;
        }

        @Deprecated
        public Builder appIcon(int i2) {
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            return this;
        }

        public Builder useTextureView(boolean z) {
            return this;
        }
    }

    @Deprecated
    public static void setAppIconId(int i2) {
    }
}
