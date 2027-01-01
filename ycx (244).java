package com.bytedance.adsdk.ugeno.jc.sya;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.jc.dj.sya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ycx extends sya {
    private int vbt;

    public ycx(Context context) {
        super(context);
        this.vbt = -16777216;
    }

    private String syc(String str) {
        String strRy = ry(str);
        return TextUtils.isEmpty(strRy) ? "" : "local://".concat(String.valueOf(strRy));
    }

    public abstract String ry(String str);

    @Override // com.bytedance.adsdk.ugeno.jc.dj.sya
    public String sya() {
        return "drawable";
    }

    @Override // com.bytedance.adsdk.ugeno.jc.dj.sya, com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        str.getClass();
        if (str.equals("textColor")) {
            this.vbt = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jc.dj.sya, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        ((sya) this).ycx = syc(((sya) this).ycx);
        super.zb();
        ((com.bytedance.adsdk.ugeno.jc.dj.ycx) this.lud).setColorFilter(this.vbt);
        ((com.bytedance.adsdk.ugeno.jc.dj.ycx) this.lud).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }
}
