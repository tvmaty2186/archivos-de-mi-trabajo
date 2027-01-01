package com.bytedance.sdk.component.fby.ycx;

import com.bytedance.sdk.component.fby.ycx.sya;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj<T extends sya> {
    private int ycx;
    private BlockingQueue<T> zb = new LinkedBlockingQueue();

    private dj(int i2) {
        this.ycx = i2;
    }

    public boolean ycx(T t) {
        if (t == null) {
            return false;
        }
        t.ycx();
        if (this.zb.size() >= this.ycx) {
            return false;
        }
        return this.zb.offer(t);
    }

    public T ycx() {
        return this.zb.poll();
    }

    public static dj ycx(int i2) {
        return new dj(i2);
    }
}
