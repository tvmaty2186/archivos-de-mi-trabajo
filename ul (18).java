package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.ycx.htf;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul {
    private htf dj;
    private boolean lud;
    private boolean sya;
    private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb ycx;

    @Nullable
    private RFEndCardBackUpLayout zb;

    public ul(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.ycx = zbVar;
    }

    public void dj() {
        htf htfVar = this.dj;
        if (htfVar != null) {
            htfVar.zb();
        }
    }

    public boolean lud() {
        return this.lud;
    }

    public void sya() {
        htf htfVar = this.dj;
        if (htfVar != null) {
            htfVar.ycx();
        }
    }

    public void ycx() {
        if (this.sya) {
            return;
        }
        this.sya = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.ycx.ifb.findViewById(wie.te);
        this.zb = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.ycx);
        }
        if (this.ycx.zb.wnd()) {
            this.dj = new htf(this.ycx);
        }
    }

    public void zb() {
        this.lud = true;
        dc.ycx((View) this.zb, 0);
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.lud ludVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.zb;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        dc.ycx(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ul.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        htf htfVar = this.dj;
        if (htfVar != null) {
            htfVar.ycx(ludVar);
        }
    }

    public boolean ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.wie wieVar) {
        this.lud = true;
        htf htfVar = this.dj;
        if (htfVar == null || !htfVar.ycx(wieVar)) {
            return false;
        }
        dc.ycx((View) this.zb, 0);
        return true;
    }

    public void ycx(int i2) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.zb;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i2);
    }
}
