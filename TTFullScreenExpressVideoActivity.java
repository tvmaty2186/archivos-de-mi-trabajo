package com.bytedance.sdk.openadsdk.activity.single;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public Map<String, Object> dwi() {
        return ((TTBaseVideoActivity) this).zb.jw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public boolean hf() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ifb() {
        if (tn.lud(((TTBaseVideoActivity) this).zb.zb)) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = ((TTBaseVideoActivity) this).zb.dv;
        if (jwVar == null || jwVar.ycx() == null) {
            return;
        }
        ((TTBaseVideoActivity) this).zb.dv.ycx().setTime(MBridgeConstans.ENDCARD_URL_TYPE_PL, 0, 0, false);
        if (((TTBaseVideoActivity) this).zb.dv.jw()) {
            ((TTBaseVideoActivity) this).zb.xz.ycx(MBridgeConstans.ENDCARD_URL_TYPE_PL, "X");
            ((TTBaseVideoActivity) this).zb.xz.lud(true);
            ((TTBaseVideoActivity) this).zb.xz.sya();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        bhi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public boolean tru() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public FrameLayout xz() {
        return ((TTBaseVideoActivity) this).zb.dv.zb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ycx(long j, long j2) {
        int i2 = (int) (j / 1000);
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = ((TTBaseVideoActivity) this).zb.dv;
        if (jwVar != null && jwVar.ycx() != null) {
            ((TTBaseVideoActivity) this).zb.dv.ycx().setTime(String.valueOf(this.lud), i2, 0, false);
            ((TTBaseVideoActivity) this).zb.dv.ycx().ycx(j, j2);
        }
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar2 = ((TTBaseVideoActivity) this).zb.dv;
        if ((jwVar2 == null || !jwVar2.jw()) && !((TTBaseVideoActivity) this).zb.zb.uhs()) {
            return;
        }
        ycx(i2);
        if (this.lud >= 0) {
            ((TTBaseVideoActivity) this).zb.xz.dj(true);
            ((TTBaseVideoActivity) this).zb.xz.ycx(String.valueOf(this.lud), null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void xkz() {
    }
}
