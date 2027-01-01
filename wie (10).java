package com.bytedance.sdk.openadsdk.core.jc;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wie extends com.bytedance.sdk.openadsdk.core.syc.zb.lt implements View.OnClickListener {
    private boolean wie;

    public wie(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str, com.bytedance.sdk.openadsdk.dj.ul ulVar, boolean z) {
        super(context, tnVar, false, str, false, false, ulVar);
        this.wie = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
        setNeedSelfManagerVideo(!z);
    }

    private void htf() {
        fby();
        RelativeLayout relativeLayout = this.ul;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.ycx.ci().jc(), this.ycx.ci().sya(), this.ycx.ci().zb(), this.fby, this.ycx);
            }
        }
        uh();
    }

    private void uh() {
        dc.ycx((View) this.ul, 0);
        dc.ycx((View) this.fby, 0);
        dc.ycx((View) this.jc, 8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt
    public void dj() {
        if (this.wie) {
            super.dj();
        }
    }

    public void lt() {
        fby();
        dc.ycx((View) this.ul, 0);
    }

    public void lud() {
        ImageView imageView = this.jc;
        if (imageView != null) {
            dc.ycx((View) imageView, 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.jw;
        if (imageView != null && imageView.getVisibility() == 0) {
            dc.lud(this.ul);
        }
        dj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.jw;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            htf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt, android.view.View
    public void onWindowVisibilityChanged(int i2) {
        ImageView imageView = this.jw;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i2);
        } else {
            htf();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.wie = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        com.bytedance.sdk.openadsdk.core.syc.zb.sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.lud(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        com.bytedance.sdk.openadsdk.core.syc.zb.lud ludVarOk;
        com.bytedance.sdk.openadsdk.core.syc.zb.sya syaVar = this.zb;
        if (syaVar == null || (ludVarOk = syaVar.ok()) == null) {
            return;
        }
        ludVarOk.ycx(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt
    public void sya() {
        if (!this.lud || !tru.zb(this.ok)) {
            this.dj = false;
        }
        super.sya();
    }

    public void ycx(int i2, int i3) {
        com.bytedance.sdk.openadsdk.core.syc.zb.sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.zb(i2, i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt
    public void ycx(boolean z) {
    }
}
