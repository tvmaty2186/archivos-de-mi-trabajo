package com.bytedance.adsdk.zb.ycx.ycx;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    private final List<thx> ycx = new ArrayList();

    public void ycx(Path path) {
        for (int size = this.ycx.size() - 1; size >= 0; size--) {
            com.bytedance.adsdk.zb.lt.lt.ycx(path, this.ycx.get(size));
        }
    }

    public void ycx(thx thxVar) {
        this.ycx.add(thxVar);
    }
}
