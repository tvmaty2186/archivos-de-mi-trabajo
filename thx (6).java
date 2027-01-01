package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class thx {
    private com.bytedance.sdk.openadsdk.core.syc.zb.ycx dj;
    private ViewGroup fby;
    private boolean lt = false;
    private zb lud;
    private Context sya;
    private com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb ul;
    private View ycx;
    private TextView zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ea();

        boolean jc();
    }

    private void dj() {
        View view = this.ycx;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya() {
        if (this.sya == null) {
            return;
        }
        dj();
    }

    private void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar, boolean z) {
        View view;
        String str;
        View view2;
        if (zbVar == null || (view = this.ycx) == null || this.sya == null || view.getVisibility() == 0) {
            return;
        }
        zb zbVar2 = this.lud;
        if (zbVar2 != null) {
            zbVar2.ea();
        }
        double dCeil = Math.ceil((zbVar.lud() * 1.0d) / 1048576.0d);
        Context context = this.sya;
        if (z) {
            str = String.format(wwx.ycx(context, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(dCeil).floatValue()));
        } else {
            str = wwx.ycx(context, "tt_video_without_wifi_tips") + wwx.ycx(this.sya, "tt_video_bytesize");
        }
        dc.ycx(this.ycx, 0);
        dc.ycx(this.zb, str);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (!dc.dj(this.ycx) || (view2 = this.ycx) == null) {
            return;
        }
        view2.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
    }

    private void zb() {
        this.ul = null;
    }

    public void ycx(Context context, ViewGroup viewGroup) {
        if (context == null || viewGroup == null) {
            return;
        }
        this.fby = viewGroup;
        this.sya = com.bytedance.sdk.openadsdk.core.pmi.ycx().getApplicationContext();
    }

    private void ycx(Context context, View view, boolean z) {
        ViewGroup.LayoutParams layoutParamsYcx;
        if (context == null || view == null || this.ycx != null || (layoutParamsYcx = ycx(this.fby)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.syc.lud ludVar = new com.bytedance.sdk.openadsdk.syc.lud(context);
        this.ycx = ludVar;
        ludVar.setLayoutParams(layoutParamsYcx);
        this.fby.addView(this.ycx);
        this.zb = (TextView) this.ycx.findViewById(com.bytedance.sdk.openadsdk.utils.wie.gjv);
        View viewFindViewById = this.ycx.findViewById(com.bytedance.sdk.openadsdk.utils.wie.kfb);
        if (z) {
            viewFindViewById.setClickable(true);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.thx.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    thx.this.sya();
                    if (thx.this.dj != null) {
                        thx.this.dj.ycx(ycx.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            viewFindViewById.setOnClickListener(null);
            viewFindViewById.setClickable(false);
        }
    }

    private ViewGroup.LayoutParams ycx(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.zb.ycx ycxVar, zb zbVar) {
        this.lud = zbVar;
        this.dj = ycxVar;
    }

    public boolean ycx(int i2, com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar, boolean z) {
        Context context = this.sya;
        if (context == null || zbVar == null) {
            return true;
        }
        ycx(context, this.fby, z);
        this.ul = zbVar;
        if (i2 == 1 || i2 == 2) {
            return ycx(i2);
        }
        return true;
    }

    private boolean ycx(int i2) {
        zb zbVar;
        if (ycx() || this.lt) {
            return true;
        }
        if (this.dj != null && (zbVar = this.lud) != null) {
            if (zbVar.jc()) {
                this.dj.lud(null, null);
            }
            this.dj.ycx(ycx.PAUSE_VIDEO, (String) null);
        }
        ycx(this.ul, true);
        return false;
    }

    public void ycx(boolean z) {
        if (z) {
            zb();
        }
        dj();
    }

    public boolean ycx() {
        View view = this.ycx;
        return view != null && view.getVisibility() == 0;
    }
}
