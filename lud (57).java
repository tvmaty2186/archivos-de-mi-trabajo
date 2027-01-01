package com.bytedance.sdk.component.adexpress.dynamic.dj;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import defpackage.dv9;
import defpackage.k5c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud {
    public static final Map<String, Integer> ycx;
    private lt dj;
    private String lt;
    private lt lud;
    private String sya;
    private String zb;

    static {
        HashMap map = new HashMap();
        ycx = map;
        map.put("root", 8);
        map.put("footer", 6);
        map.put("empty", 6);
        map.put("title", 0);
        map.put("subtitle", 0);
        map.put("source", 0);
        map.put("score-count", 0);
        map.put("text_star", 0);
        map.put("text", 0);
        map.put("tag-group", 17);
        map.put("app-version", 0);
        map.put("development-name", 0);
        map.put("privacy-detail", 23);
        map.put("image", 1);
        map.put("image-wide", 1);
        map.put("image-square", 1);
        map.put("image-long", 1);
        map.put("image-splash", 1);
        map.put("image-cover", 1);
        map.put("app-icon", 1);
        map.put("icon-download", 1);
        map.put("logoad", 4);
        k5c.p(5, map, "logounion", 9, "logo-union");
        map.put("dislike", 3);
        map.put("close", 3);
        map.put("close-fill", 3);
        k5c.p(22, map, "webview-close", 12, "feedback-dislike");
        map.put("button", 2);
        map.put("downloadWithIcon", 2);
        map.put("downloadButton", 2);
        map.put("fillButton", 2);
        map.put("laceButton", 2);
        map.put("cardButton", 2);
        map.put("colourMixtureButton", 2);
        map.put("arrowButton", 1);
        map.put("download-progress-button", 2);
        map.put("vessel", 6);
        map.put("image-group", 6);
        map.put("custom-component-vessel", 6);
        map.put("carousel", 24);
        k5c.p(26, map, "carousel-vessel", 25, "leisure-interact");
        map.put("video-hd", 7);
        map.put("video", 7);
        map.put("video-vd", 7);
        map.put("video-sq", 7);
        map.put("muted", 10);
        k5c.p(11, map, "star", 19, "skip-countdowns");
        map.put("skip-with-countdowns-skip-btn", 21);
        map.put("skip-with-countdowns-video-countdown", 13);
        k5c.p(20, map, "skip-with-countdowns-skip-countdown", 14, "skip-with-time");
        map.put("skip-with-time-countdown", 13);
        map.put("skip-with-time-skip-btn", 15);
        map.put("skip", 27);
        map.put("timedown", 13);
        map.put(RewardPlus.ICON, 16);
        map.put("scoreCountWithIcon", 6);
        map.put("split-line", 18);
        map.put("creative-playable-bait", 0);
        map.put("score-count-type-2", 0);
        map.put("lottie", 28);
    }

    public String dj() {
        return this.lt;
    }

    public int lt() {
        return this.dj.ufy();
    }

    public lt lud() {
        return this.dj;
    }

    public String sya() {
        return this.sya;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DynamicLayoutBrick{type='");
        sb.append(this.zb);
        sb.append("', data='");
        sb.append(this.sya);
        sb.append("', value=");
        sb.append(this.dj);
        sb.append(", themeValue=");
        sb.append(this.lud);
        sb.append(", dataExtraInfo='");
        return dv9.l(sb, this.lt, "'}");
    }

    public lt ul() {
        return this.lud;
    }

    public int ycx() {
        if (TextUtils.isEmpty(this.zb)) {
            return 0;
        }
        if (this.zb.equals("logo")) {
            String str = this.zb + this.sya;
            this.zb = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.zb.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = ycx;
        if (map.get(this.zb) != null) {
            return map.get(this.zb).intValue();
        }
        return -1;
    }

    public String zb() {
        return this.zb;
    }

    public void sya(String str) {
        this.lt = str;
    }

    public void zb(String str) {
        this.sya = str;
    }

    public void zb(lt ltVar) {
        this.lud = ltVar;
    }

    public void ycx(String str) {
        this.zb = str;
    }

    public void ycx(lt ltVar) {
        this.dj = ltVar;
    }
}
