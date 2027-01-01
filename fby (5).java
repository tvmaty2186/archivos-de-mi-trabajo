package com.bytedance.sdk.openadsdk.oty.zb;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby extends zb {
    private int dj;

    public fby(Integer num, View view, tn tnVar, lud.ycx ycxVar) {
        super(num, view, tnVar, 2000, ycxVar);
        this.dj = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public void dj() {
        super.dj();
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public int lt() {
        return 200;
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public boolean ok() {
        int i2 = this.dj;
        boolean z = i2 == 2 || i2 == 0;
        if (z) {
            this.sya.set(false);
        }
        return !z || super.ok();
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public boolean sya() {
        return lt.ycx(this.ycx.get(), this.zb.tz()) && this.dj == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public void ycx() {
        if (this.dj != 1) {
            return;
        }
        super.ycx();
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public void zb(int i2) {
        if (jw()) {
            return;
        }
        if (i2 == 6 || i2 == 5) {
            this.dj = 0;
            fby();
        }
        if (i2 == 3 || i2 == 2) {
            this.dj = 2;
            fby();
        }
        if (this.dj == 1 || i2 != 0) {
            return;
        }
        this.dj = 1;
        ycx();
    }
}
