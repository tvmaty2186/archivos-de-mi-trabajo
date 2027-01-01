package com.bytedance.adsdk.ugeno.lud.ycx;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements sya {
    private List<dj> ycx = new CopyOnWriteArrayList();

    @Override // com.bytedance.adsdk.ugeno.lud.ycx.sya
    public void ycx(String str) {
        if (this.ycx.isEmpty()) {
            return;
        }
        Iterator<dj> it = this.ycx.iterator();
        while (it.hasNext()) {
            it.next().ycx(str);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lud.ycx.sya
    public void ycx(dj djVar) {
        this.ycx.add(djVar);
    }
}
