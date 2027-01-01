package com.bytedance.adsdk.zb.sya.ycx;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
abstract class xkz<V, O> implements ry<V, O> {
    final List<com.bytedance.adsdk.zb.ul.ycx<V>> ycx;

    public xkz(List<com.bytedance.adsdk.zb.ul.ycx<V>> list) {
        this.ycx = list;
    }

    @Override // com.bytedance.adsdk.zb.sya.ycx.ry
    public List<com.bytedance.adsdk.zb.ul.ycx<V>> sya() {
        return this.ycx;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.ycx.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.ycx.toArray()));
        }
        return sb.toString();
    }

    @Override // com.bytedance.adsdk.zb.sya.ycx.ry
    public boolean zb() {
        return this.ycx.isEmpty() || (this.ycx.size() == 1 && this.ycx.get(0).lud());
    }
}
