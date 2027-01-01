package com.bytedance.sdk.component.zb.ycx.ycx.ycx;

import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.xkz;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya implements com.bytedance.sdk.component.zb.ycx.fby.ycx {
    int sya = 0;
    List<com.bytedance.sdk.component.zb.ycx.fby> ycx;
    ok zb;

    public sya(List<com.bytedance.sdk.component.zb.ycx.fby> list, ok okVar) {
        this.ycx = list;
        this.zb = okVar;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.fby.ycx
    public xkz ycx(ok okVar) throws IOException {
        this.zb = okVar;
        int i2 = this.sya + 1;
        this.sya = i2;
        if (i2 >= this.ycx.size()) {
            return null;
        }
        return this.ycx.get(this.sya).ycx(this);
    }

    @Override // com.bytedance.sdk.component.zb.ycx.fby.ycx
    public ok ycx() {
        return this.zb;
    }
}
