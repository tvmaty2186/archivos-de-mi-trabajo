package com.bytedance.sdk.component.lt.ycx.sya;

import com.bytedance.sdk.component.lt.ycx.lud;
import com.bytedance.sdk.component.lt.ycx.ul;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    public static void ycx(AtomicLong atomicLong, int i2) {
        lud ludVarSyc = ul.lt().syc();
        if (ludVarSyc == null || !ludVarSyc.ul() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i2);
    }
}
