package com.bytedance.sdk.component.fby.zb;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb<V> extends FutureTask<V> implements Comparable<zb<V>> {
    private int ycx;
    private int zb;

    public zb(Callable<V> callable, int i2, int i3) {
        super(callable);
        this.ycx = i2 == -1 ? 5 : i2;
        this.zb = i3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public int compareTo(zb zbVar) {
        if (ycx() < zbVar.ycx()) {
            return 1;
        }
        return ycx() > zbVar.ycx() ? -1 : 0;
    }

    public int ycx() {
        return this.ycx;
    }
}
