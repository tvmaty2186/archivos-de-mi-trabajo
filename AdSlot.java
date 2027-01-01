package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.ycx.ycx.ycx.ul.zb;
import com.bytedance.sdk.component.utils.syc;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class AdSlot {
    public static final int ANCHORED_BANNER = 2;
    public static final int FIX_BANNER = 1;
    public static final int INLINE_BANNER = 3;
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    private Map<String, Object> bhi;
    private float dj;
    private int dv;
    private String dy;
    private String ea;
    private String fby;
    private int hf;
    private int htf;
    private String jc;
    private int jw;
    private int lt;
    private float lud;
    private int ok;
    private boolean oty;
    private String pmi;
    private boolean ry;
    private int sya;
    private String syc;
    private int thx;
    private int tn;
    private long tru;
    private String uh;
    private boolean ul;
    private String wie;
    private int wwx;
    private boolean xkz;
    private String ycx;
    private int zb;

    private AdSlot() {
        this.ry = true;
        this.xkz = false;
        this.htf = 0;
        this.thx = 0;
        this.wwx = 0;
        this.dv = 1;
    }

    public static int getPosition(int i2) {
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return (i2 == 3 || i2 == 4 || i2 == 7 || i2 == 8) ? 5 : 3;
        }
        return 4;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
            double dOptDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            builder.setCodeId(jSONObject.optString("mCodeId", null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(iOptInt, iOptInt2);
            builder.setExpressViewAcceptedSize(Double.valueOf(dOptDouble).floatValue(), Double.valueOf(dOptDouble2).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", null));
            builder.setUserID(jSONObject.optString("mUserID", null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
            builder.setBannerType(jSONObject.optInt("mBannerType"));
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07c", "euoemQyo", "XOs5pg+zfQ==", 377);
        }
        AdSlot adSlotBuild = builder.build();
        adSlotBuild.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return adSlotBuild;
    }

    public int getAdCount() {
        return this.lt;
    }

    public String getAdId() {
        return this.dy;
    }

    public int getBannerType() {
        return this.dv;
    }

    public String getBidAdm() {
        return this.syc;
    }

    public int getCacheScene() {
        return this.hf;
    }

    public long getCacheTime() {
        return this.tru;
    }

    public String getCodeId() {
        return this.ycx;
    }

    public String getCreativeId() {
        return this.wie;
    }

    public int getDurationSlotType() {
        return this.tn;
    }

    public float getExpressViewAcceptedHeight() {
        return this.lud;
    }

    public float getExpressViewAcceptedWidth() {
        return this.dj;
    }

    public String getExt() {
        return this.pmi;
    }

    public int getImgAcceptedHeight() {
        return this.sya;
    }

    public int getImgAcceptedWidth() {
        return this.zb;
    }

    public int getIsRotateBanner() {
        return this.htf;
    }

    public String getMediaExtra() {
        return this.jc;
    }

    @Nullable
    public Map<String, Object> getRequestExtraMap() {
        return this.bhi;
    }

    public int getRewardAmount() {
        return this.jw;
    }

    public String getRewardName() {
        return this.fby;
    }

    public int getRotateOrder() {
        return this.wwx;
    }

    public int getRotateTime() {
        return this.thx;
    }

    public String getUserData() {
        return this.uh;
    }

    public String getUserID() {
        return this.ea;
    }

    public boolean isAutoPlay() {
        return this.ry;
    }

    public boolean isExpressAd() {
        return this.xkz;
    }

    public boolean isPreload() {
        return this.oty;
    }

    public boolean isSupportDeepLink() {
        return this.ul;
    }

    public void setAdCount(int i2) {
        this.lt = i2;
    }

    public void setCacheScene(int i2) {
        this.hf = i2;
    }

    public void setCacheTime(long j) {
        this.tru = j;
    }

    public void setDurationSlotType(int i2) {
        this.tn = i2;
    }

    public void setExpressViewAccepted(float f, float f2) {
        this.dj = f;
        this.lud = f2;
    }

    public void setIsRotateBanner(int i2) {
        this.htf = i2;
    }

    public void setPreload(boolean z) {
        this.oty = z;
    }

    public void setRotateOrder(int i2) {
        this.wwx = i2;
    }

    public void setRotateTime(int i2) {
        this.thx = i2;
    }

    public void setUserData(String str) {
        this.uh = str;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.ycx);
            jSONObject.put("mAdCount", this.lt);
            jSONObject.put("mIsAutoPlay", this.ry);
            jSONObject.put("mImgAcceptedWidth", this.zb);
            jSONObject.put("mImgAcceptedHeight", this.sya);
            jSONObject.put("mExpressViewAcceptedWidth", this.dj);
            jSONObject.put("mExpressViewAcceptedHeight", this.lud);
            jSONObject.put("mSupportDeepLink", this.ul);
            jSONObject.put("mRewardName", this.fby);
            jSONObject.put("mRewardAmount", this.jw);
            jSONObject.put("mMediaExtra", this.jc);
            jSONObject.put("mUserID", this.ea);
            jSONObject.put("mNativeAdType", this.ok);
            jSONObject.put("mIsExpressAd", this.xkz);
            jSONObject.put("mAdId", this.dy);
            jSONObject.put("mCreativeId", this.wie);
            jSONObject.put("mExt", this.pmi);
            jSONObject.put("mBidAdm", this.syc);
            jSONObject.put("mUserData", this.uh);
            jSONObject.put("mDurationSlotType", this.tn);
            jSONObject.put("mBannerType", this.dv);
            return jSONObject;
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07c", "euoemQyo", "T+EHhgyyRsWK", 339);
            return jSONObject;
        }
    }

    public String toString() {
        return super.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder {
        private String dy;
        private float ea;
        private String fby;
        private int jc;
        private float ok;
        private String pmi;
        private boolean ry;
        private String syc;
        private int thx;
        private String wie;
        private String xkz;
        private String ycx;
        private int zb = 640;
        private int sya = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        private final boolean dj = true;
        private int lud = 1;
        private final String lt = "";
        private final int ul = 0;
        private String jw = "defaultUser";
        private boolean uh = true;
        private Map<String, Object> htf = null;
        private int wwx = 1;

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.ycx = this.ycx;
            adSlot.lt = this.lud;
            adSlot.ul = true;
            adSlot.zb = this.zb;
            adSlot.sya = this.sya;
            float f = this.ea;
            if (f <= 0.0f) {
                adSlot.dj = this.zb;
                adSlot.lud = this.sya;
            } else {
                adSlot.dj = f;
                adSlot.lud = this.ok;
            }
            adSlot.fby = "";
            adSlot.jw = 0;
            adSlot.jc = this.fby;
            adSlot.ea = this.jw;
            adSlot.ok = this.jc;
            adSlot.ry = this.uh;
            adSlot.xkz = this.ry;
            adSlot.syc = this.xkz;
            adSlot.dy = this.syc;
            adSlot.wie = this.dy;
            adSlot.pmi = this.wie;
            adSlot.uh = this.pmi;
            adSlot.bhi = this.htf;
            adSlot.tn = this.thx;
            adSlot.dv = this.wwx;
            return adSlot;
        }

        public Builder isExpressAd(boolean z) {
            this.ry = z;
            return this;
        }

        public Builder setAdCount(int i2) {
            if (i2 <= 0) {
                i2 = 1;
            }
            if (i2 > 20) {
                i2 = 20;
            }
            this.lud = i2;
            return this;
        }

        public Builder setAdId(String str) {
            this.syc = str;
            return this;
        }

        public Builder setBannerType(int i2) {
            this.wwx = i2;
            return this;
        }

        public Builder setCodeId(String str) {
            this.ycx = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.dy = str;
            return this;
        }

        public Builder setDurationSlotType(int i2) {
            this.thx = i2;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f, float f2) {
            this.ea = f;
            this.ok = f2;
            return this;
        }

        public Builder setExt(String str) {
            this.wie = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i2, int i3) {
            this.zb = i2;
            this.sya = i3;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.uh = z;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.fby = str;
            return this;
        }

        public Builder setNativeAdType(int i2) {
            this.jc = i2;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            this.htf = map;
            return this;
        }

        public Builder setUserData(String str) {
            this.pmi = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.jw = str;
            return this;
        }

        public Builder withBid(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (syc.sya()) {
                zb.ycx(str);
            }
            this.xkz = str;
            return this;
        }

        public Builder setRewardAmount(int i2) {
            return this;
        }

        public Builder setRewardName(String str) {
            return this;
        }

        public Builder setSupportDeepLink(boolean z) {
            return this;
        }
    }
}
