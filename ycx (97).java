package com.bytedance.sdk.openadsdk.core.ry.zb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.wwx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.adsdk.ugeno.jc.lt.zb {
    public ycx(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb
    public void xkz(String str) {
        super.xkz(str);
        if (TextUtils.isEmpty(str) || TextUtils.equals("null", str)) {
            return;
        }
        try {
            String str2 = String.format(wwx.ycx(this.zb, "tt_comment_num"), Integer.valueOf(Integer.parseInt(str)));
            ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setText("(" + str2 + ")");
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqyI1a2FOJH7Q=", "eOEgmAayfemVR+BUiBalPA==", "SOs5oQakfQ==", 38);
        }
    }
}
