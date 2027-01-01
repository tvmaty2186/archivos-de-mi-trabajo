package com.bytedance.sdk.openadsdk.wwx.ycx;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.ry.ul;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends ycx {
    private final FrameLayout dj;
    private String lt;
    private FrameLayout lud;
    private ul sya;
    private volatile boolean zb;

    public zb(Context context, tn tnVar, int i2, boolean z, FrameLayout frameLayout, String str) {
        super(context, tnVar, i2, z, frameLayout);
        this.dj = frameLayout;
        this.lt = str;
        zb(false);
        int iDj = dc.dj(context);
        int iLt = dc.lt(context);
        if (i2 == 1) {
            if (iDj <= iLt) {
                this.ycx.layout(0, 0, iDj, iLt);
                return;
            }
        } else {
            if (i2 != 2) {
                return;
            }
            if (iDj > iLt) {
                this.ycx.layout(0, 0, iDj, iLt);
                return;
            }
        }
        this.ycx.layout(0, 0, iLt, iDj);
    }

    public void fby() {
        super.ycx(true, new ul() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.zb.1
            @Override // com.bytedance.sdk.openadsdk.ry.ul
            public void ycx() {
                ul ulVar = zb.this.sya;
                zb zbVar = zb.this;
                if (ulVar != null) {
                    zbVar.sya.ycx();
                } else {
                    zbVar.zb = true;
                }
            }
        });
    }

    public String jw() {
        return this.lt;
    }

    public void ycx(FrameLayout frameLayout, ul ulVar) {
        this.lud = frameLayout;
        frameLayout.addView(this.dj);
        this.sya = ulVar;
        if (this.zb) {
            this.sya.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.wwx.ycx.ycx
    public void ycx() {
        this.lud.setVisibility(0);
        super.ycx();
    }
}
