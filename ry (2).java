package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry {
    private com.bytedance.sdk.component.jw.fby dj;
    private boolean fby;
    private final String lt;
    private ImageView lud;
    private final Context sya;
    private wwx ul;
    private final tn ycx;
    private RelativeLayout zb;

    public ry(Context context, tn tnVar, String str, boolean z) {
        this.sya = context;
        this.ycx = tnVar;
        this.lt = str;
        this.fby = z;
        lud();
    }

    private void lud() {
        RelativeLayout relativeLayoutYcx = ycx(this.sya, this.fby);
        this.zb = relativeLayoutYcx;
        this.dj = (com.bytedance.sdk.component.jw.fby) relativeLayoutYcx.findViewById(com.bytedance.sdk.openadsdk.utils.wie.rl);
        wwx wwxVar = new wwx(this.sya, (RelativeLayout) this.zb.findViewById(com.bytedance.sdk.openadsdk.utils.wie.nzi), this.ycx, this.dj, this.lt, this.fby);
        this.ul = wwxVar;
        this.lud = wwxVar.lud();
    }

    private static RelativeLayout ycx(Context context, boolean z) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new jw(context));
        com.bytedance.sdk.component.jw.fby.sya syaVar = com.bytedance.sdk.component.jw.fby.sya.LANDING_PAGE;
        new com.bytedance.sdk.component.jw.fby(context, syaVar);
        com.bytedance.sdk.component.jw.fby fbyVar = z ? new com.bytedance.sdk.component.jw.fby(context, com.bytedance.sdk.component.jw.fby.sya.PRIVACY) : new com.bytedance.sdk.component.jw.fby(context, syaVar);
        fbyVar.setId(com.bytedance.sdk.openadsdk.utils.wie.rl);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.wie.nzi);
        if (z) {
            relativeLayout.addView(fbyVar, layoutParams);
        }
        return relativeLayout;
    }

    public View dj() {
        return this.zb;
    }

    public com.bytedance.sdk.component.jw.fby sya() {
        return this.dj;
    }

    public void zb() {
        wwx wwxVar = this.ul;
        if (wwxVar != null) {
            wwxVar.sya();
        }
    }

    public void zb(String str) {
        this.ul.zb(str);
    }

    public void ycx() {
        wwx wwxVar = this.ul;
        if (wwxVar != null) {
            wwxVar.zb();
        }
    }

    public void ycx(WebView webView, com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx ycxVar) {
        wwx wwxVar = this.ul;
        if (wwxVar != null) {
            wwxVar.ycx(webView, ycxVar);
        }
    }

    public void ycx(String str) {
        this.ul.ycx(str);
    }

    public void ycx(boolean z) {
        this.ul.ycx(z);
    }
}
