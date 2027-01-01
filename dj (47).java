package com.bytedance.sdk.openadsdk.core.ry.zb;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj extends com.bytedance.adsdk.ugeno.jc.sya.ycx {
    public dj(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.jc.sya.ycx
    public String ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "unmuted":
                return "tt_reward_full_unmute";
            case "feedback":
                return "tt_reward_full_feedback";
            case "right_arrow":
                return "tt_skip_btn";
            case "back":
                return "tt_back";
            case "logo":
                return "tt_ad_logo";
            case "close":
                return "tt_close_btn";
            case "muted":
                return "tt_reward_full_mute";
            case "loading":
                return "tt_loading";
            default:
                return null;
        }
    }
}
