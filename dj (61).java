package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {

    @NonNull
    private com.bytedance.sdk.openadsdk.core.xkz.dj ycx = new com.bytedance.sdk.openadsdk.core.xkz.dj();
    private Set<com.bytedance.sdk.openadsdk.core.xkz.jc> zb = new HashSet();

    public void ycx(com.bytedance.sdk.openadsdk.core.xkz.dj djVar) {
        if (djVar == null) {
            djVar = new com.bytedance.sdk.openadsdk.core.xkz.dj();
        }
        this.ycx = djVar;
    }

    public void zb(Set<com.bytedance.sdk.openadsdk.core.xkz.jc> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        this.zb.addAll(set);
    }

    @NonNull
    public com.bytedance.sdk.openadsdk.core.xkz.dj ycx() {
        return this.ycx;
    }

    public void ycx(Set<com.bytedance.sdk.openadsdk.core.xkz.jc> set) {
        this.zb = set;
    }

    public void ycx(tn tnVar) {
        com.bytedance.sdk.openadsdk.core.xkz.dj djVar = this.ycx;
        if (djVar != null) {
            djVar.ycx(tnVar);
        }
    }

    public Set<com.bytedance.sdk.openadsdk.core.xkz.jc> zb() {
        return this.zb;
    }
}
