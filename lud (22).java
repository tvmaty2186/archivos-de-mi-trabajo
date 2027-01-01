package com.bytedance.sdk.openadsdk.jc;

import com.bytedance.sdk.component.lud.jw;
import com.bytedance.sdk.component.lud.uh;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud implements uh {
    private static int ycx;
    private boolean dj;
    private final String lud;
    private long sya;
    private long zb = 0;

    public lud() {
        ycx++;
        this.lud = "image_request_" + ycx;
    }

    @Override // com.bytedance.sdk.component.lud.uh
    public void ycx(String str, jw jwVar) {
        if (!this.dj) {
            jwVar.ycx();
            jwVar.zb();
            jwVar.sya();
            this.dj = true;
        }
        this.zb = System.currentTimeMillis();
        sya(str, jwVar);
    }

    @Override // com.bytedance.sdk.component.lud.uh
    public void zb(String str, jw jwVar) {
        this.sya += System.currentTimeMillis() - this.zb;
        sya(str, jwVar);
    }

    private String sya(String str, jw jwVar) {
        return str;
    }
}
