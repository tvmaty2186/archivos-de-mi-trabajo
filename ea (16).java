package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea extends fby {
    private long ycx;
    private long zb;

    public ea(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    public boolean dj() {
        return this.ycx > 0 && this.zb > 0;
    }

    public long getDisplayDuration() {
        if (this.ycx == 0) {
            return 0L;
        }
        if (this.zb == 0) {
            this.zb = SystemClock.elapsedRealtime();
        }
        return this.zb - this.ycx;
    }

    public void sya() {
        setVisibility(8);
        if (this.ycx != 0) {
            this.zb = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.fby
    public boolean ycx() {
        return false;
    }

    public void zb(tn tnVar, int i2) {
        if (isShown()) {
            return;
        }
        zb();
        setVisibility(0);
        this.ycx = SystemClock.elapsedRealtime();
        ycx(tnVar, i2);
    }
}
