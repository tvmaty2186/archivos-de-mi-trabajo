package com.bytedance.sdk.component.zb.ycx.ycx.ycx;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends com.bytedance.sdk.component.zb.ycx.dj {
    public static volatile jc ycx;
    private ExecutorService dj;
    private List<com.bytedance.sdk.component.zb.ycx.zb> zb = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.zb.ycx.zb> sya = new CopyOnWriteArrayList();

    public ycx(ExecutorService executorService) {
        this.dj = executorService;
    }

    public static void ycx(jc jcVar) {
        ycx = jcVar;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public List<com.bytedance.sdk.component.zb.ycx.zb> dj() {
        return this.sya;
    }

    public boolean lud() {
        return (ycx == null || ycx.ycx() == null) ? false : true;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public List<com.bytedance.sdk.component.zb.ycx.zb> sya() {
        return this.zb;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public ExecutorService zb() {
        ExecutorService executorServiceYcx = ycx != null ? ycx.ycx() : null;
        return executorServiceYcx != null ? executorServiceYcx : this.dj;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public void ycx(int i2) {
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public int ycx() {
        return 0;
    }
}
