package com.bytedance.adsdk.ugeno.fby;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw extends Handler {
    private final WeakReference<ycx> ycx;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(Message message);
    }

    public jw(Looper looper, ycx ycxVar) {
        super(looper);
        this.ycx = new WeakReference<>(ycxVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        ycx ycxVar = this.ycx.get();
        if (ycxVar == null || message == null) {
            return;
        }
        ycxVar.ycx(message);
    }
}
