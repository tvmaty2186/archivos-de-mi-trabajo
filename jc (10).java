package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc extends ea {
    public jc(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        super(zbVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.ea
    public void ycx(int i2, int i3) {
        super.ycx(i2, i3);
        if (tn.lud(this.dj) && this.dj.wk() == 3 && this.dj.zk() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.sya.ifb.findViewById(wie.ok);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.dj.pvm() == 1) {
                    int iZb = dc.zb(pmi.ycx(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = iZb;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "aes6lBG4T9KMRvlcmBi2LW3nKZAMkGjej1/D", "WuongBCoRcaZRcJJ", 46);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.ea
    public boolean ycx() {
        return false;
    }
}
