package com.bytedance.sdk.openadsdk.core.jc;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class tn implements com.bytedance.sdk.openadsdk.core.ry.ul.sya {
    private String lt;
    private long ycx = 0;
    private long zb = 0;
    private int sya = 0;
    private String dj = null;
    private String lud = null;
    private final AtomicBoolean ul = new AtomicBoolean(false);

    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str) {
        boolean z = this.ul.get();
        long j = this.zb;
        if (z) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, false, str, "success", j - this.ycx, this.lud, this.lt, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, false, str, "fail", j - this.ycx, this.lud, this.lt, this.sya, this.dj);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
    public void zb(String str) {
        this.lud = str;
        this.zb = SystemClock.elapsedRealtime();
        this.ul.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
    public void ycx(int i2, String str, String str2) {
        this.sya = i2;
        this.dj = str;
        this.lud = str2;
        this.zb = SystemClock.elapsedRealtime();
        this.ul.set(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
    public void ycx(String str) {
        this.lt = str;
        this.ycx = SystemClock.elapsedRealtime();
    }
}
