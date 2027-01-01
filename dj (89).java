package com.bytedance.sdk.component.lt.ycx.ycx.zb;

import com.bytedance.sdk.component.lt.ycx.dj.ycx;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class dj<T extends com.bytedance.sdk.component.lt.ycx.dj.ycx> {
    private String dj;
    private Queue<String> sya;
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycx;
    private Queue<T> zb = new ConcurrentLinkedQueue();

    public dj(com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar, Queue<String> queue, String str) {
        this.ycx = ycxVar;
        this.sya = queue;
        this.dj = str;
    }

    public synchronized List<com.bytedance.sdk.component.lt.ycx.dj.ycx> ycx(int i2, int i3) {
        if (!zb(i2, i3)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.ycx.ycx());
        do {
            T tPoll = this.zb.poll();
            if (tPoll == null) {
                break;
            }
            arrayList.add(tPoll);
        } while (arrayList.size() != this.ycx.zb());
        return arrayList;
    }

    public synchronized boolean zb(int i2, int i3) {
        int size = this.zb.size();
        int iYcx = this.ycx.ycx();
        if (i2 != 2 && i2 != 1) {
            return size >= iYcx;
        }
        if (com.bytedance.sdk.component.lt.ycx.sya.ycx.sya()) {
            return size > 0;
        }
        return size >= iYcx;
    }

    public void ycx(T t) {
        Queue<T> queue = this.zb;
        if (queue == null || t == null) {
            return;
        }
        queue.offer(t);
    }

    public synchronized void ycx(int i2, List<T> list) {
        try {
            if (i2 != -1 && i2 != 200 && i2 != 509) {
                this.zb.addAll(list);
            } else {
                this.zb.size();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
