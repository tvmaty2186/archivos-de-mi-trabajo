package com.bytedance.sdk.openadsdk.core.jc;

import android.content.Context;
import com.bytedance.sdk.openadsdk.utils.yzp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx {
    private final Runnable dj;
    private final com.bytedance.sdk.component.fby.zb.sya sya;
    private final com.bytedance.sdk.component.adexpress.zb.ry ycx;
    private com.bytedance.sdk.component.adexpress.zb.ul zb;

    public ul(Context context, boolean z, com.bytedance.sdk.component.adexpress.dynamic.lud.fby fbyVar, com.bytedance.sdk.component.adexpress.zb.ry ryVar, com.bytedance.sdk.component.adexpress.dynamic.lt.ycx ycxVar) {
        super(context, z, fbyVar, ryVar, ycxVar);
        this.sya = new com.bytedance.sdk.component.fby.zb.sya("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.jc.ul.1
            @Override // java.lang.Runnable
            public void run() {
                ul.this.ycx.sya();
                com.bytedance.sdk.openadsdk.core.syc.sya().post(ul.this.dj);
            }
        };
        this.dj = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.ul.2
            @Override // java.lang.Runnable
            public void run() {
                if (ul.this.zb != null) {
                    ul ulVar = ul.this;
                    ul.super.ycx(ulVar.zb);
                }
            }
        };
        this.ycx = ryVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx, com.bytedance.sdk.component.adexpress.zb.dj
    public void ycx(com.bytedance.sdk.component.adexpress.zb.ul ulVar) {
        this.zb = ulVar;
        yzp.sya((Runnable) this.sya);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx
    public void zb() {
        super.zb();
        com.bytedance.sdk.openadsdk.core.syc.sya().removeCallbacks(this.dj);
    }
}
