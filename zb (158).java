package com.bytedance.sdk.component.fby.ycx;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.tru;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends tru implements sya {
    private final HandlerThread zb;

    public zb(HandlerThread handlerThread, tru.ycx ycxVar) {
        super(handlerThread.getLooper(), ycxVar);
        this.zb = handlerThread;
    }

    @Override // com.bytedance.sdk.component.fby.ycx.sya
    public void ycx() {
        removeCallbacksAndMessages(null);
        WeakReference<tru.ycx> weakReference = this.ycx;
        if (weakReference != null) {
            weakReference.clear();
            this.ycx = null;
        }
    }

    public void zb() {
        HandlerThread handlerThread = this.zb;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public void ycx(tru.ycx ycxVar) {
        this.ycx = new WeakReference<>(ycxVar);
    }
}
