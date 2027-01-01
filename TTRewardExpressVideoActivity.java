package com.bytedance.sdk.openadsdk.activity.single;

import android.os.Bundle;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public Map<String, Object> dwi() {
        return ((TTBaseVideoActivity) this).zb.jw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public boolean hf() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        bhi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public boolean tru() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public FrameLayout xz() {
        return ((TTBaseVideoActivity) this).zb.dv.zb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ycx(long j, long j2) {
        int iJxj = ((TTBaseVideoActivity) this).zb.zb.jxj();
        boolean z = ((TTBaseVideoActivity) this).zb.dv.jw() && iJxj >= 0;
        int i2 = (int) (j / 1000);
        sya(j, j2);
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = ((TTBaseVideoActivity) this).zb.dv;
        if (jwVar != null && jwVar.ycx() != null) {
            ((TTBaseVideoActivity) this).zb.dv.ycx().setTime(String.valueOf(this.lud), i2, 0, false);
            ((TTBaseVideoActivity) this).zb.dv.ycx().ycx(j, j2);
        }
        int i3 = this.lud;
        if (i3 > 0) {
            if (!z) {
                ((TTBaseVideoActivity) this).zb.xz.ycx(String.valueOf(i3), null);
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
            if (i2 < iJxj) {
                zbVar.xz.ycx(String.valueOf(i3), null);
                return;
            }
            if (zbVar.zb.iq() == 5 || ((TTBaseVideoActivity) this).zb.zb.iq() == 33) {
                ((TTBaseVideoActivity) this).zb.xz.ycx(String.valueOf(this.lud), null);
                return;
            }
            ((TTBaseVideoActivity) this).zb.ycx(true);
            ((TTBaseVideoActivity) this).zb.xz.ycx(String.valueOf(this.lud), TTAdDislikeToast.getSkipText());
            ((TTBaseVideoActivity) this).zb.xz.lud(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void xkz() {
    }
}
