package com.bytedance.sdk.openadsdk.activity.single;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long ycx;
    private long zb;

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        long j = this.ycx;
        if (j > 0) {
            com.bytedance.sdk.openadsdk.utils.lud.ycx(j);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.zb > 0) {
            this.ycx = (SystemClock.elapsedRealtime() - this.zb) + this.ycx;
            this.zb = 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.bytedance.sdk.openadsdk.utils.lud.sya()) {
            this.zb = SystemClock.elapsedRealtime();
        }
    }
}
