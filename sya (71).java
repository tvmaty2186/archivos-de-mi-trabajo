package com.bytedance.sdk.openadsdk.core.syc.sya;

import com.bytedance.sdk.component.utils.ul;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends com.bytedance.sdk.openadsdk.zb.sya {
    public sya(int i2, int i3, boolean z) {
        super(i2, i3);
        this.ycx = z;
    }

    @Override // com.bytedance.sdk.openadsdk.zb.sya, com.bytedance.sdk.openadsdk.zb.zb
    public void ycx(List<File> list) {
        int size = list.size();
        if (ycx(0L, size)) {
            return;
        }
        for (File file : list) {
            ul.sya(file);
            size--;
            if (ycx(file, 0L, size)) {
                return;
            }
        }
    }

    public sya(int i2, int i3) {
        super(i2, i3);
    }
}
