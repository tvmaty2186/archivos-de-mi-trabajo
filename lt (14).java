package com.bytedance.sdk.openadsdk.component.reward.zb;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    @NonNull
    public static zb ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        tn tnVar = zbVar.zb;
        if (ul.ycx(tnVar) && !sya.ycx(tnVar)) {
            return new ul(zbVar);
        }
        if (dj.ycx(tnVar)) {
            return new dj(zbVar);
        }
        return sya.ycx(tnVar) ? new sya(zbVar) : new lud(zbVar);
    }
}
