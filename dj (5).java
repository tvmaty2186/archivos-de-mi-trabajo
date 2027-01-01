package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends ok {
    public dj(@NonNull Context context) {
        super(context);
        this.zb = false;
    }

    public void ycx(tn tnVar, String str, int i2, String str2, long j, boolean z, int i3, long j2) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, i2, str2, SystemClock.elapsedRealtime() - j, z, i3, j2);
            super.zb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.common.ok
    public void ycx() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.dj.1
            @Override // java.lang.Runnable
            public void run() {
                dj djVar = dj.this;
                if (djVar.ycx != null) {
                    djVar.setVisibility(0);
                }
            }
        });
    }
}
