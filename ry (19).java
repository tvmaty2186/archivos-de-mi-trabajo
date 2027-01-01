package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ry extends lt {
    public ry(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        super(context, dynamicRootView, fbyVar);
        TextView textView = new TextView(context);
        this.syc = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.syc, getWidgetLayoutParams());
    }

    private boolean ycx() {
        if (com.bytedance.sdk.component.adexpress.dj.zb()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.ok.zb) && this.ok.zb.contains("adx:")) || com.bytedance.sdk.component.adexpress.dynamic.lud.ea.zb();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0080  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lt, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rmy
    public boolean jw() {
        com.bytedance.sdk.component.adexpress.zb.ry renderRequest;
        super.jw();
        this.syc.setTextAlignment(this.ok.fby());
        ((TextView) this.syc).setTextColor(this.ok.ul());
        ((TextView) this.syc).setTextSize(this.ok.lud());
        if (!com.bytedance.sdk.component.adexpress.dj.zb()) {
            if (!ycx()) {
                ((TextView) this.syc).setText(com.bytedance.sdk.component.utils.wwx.zb(getContext(), "tt_logo_cn"));
                return true;
            }
            boolean zZb = com.bytedance.sdk.component.adexpress.dynamic.lud.ea.zb();
            View view = this.syc;
            if (zZb) {
                ((TextView) view).setText(com.bytedance.sdk.component.adexpress.dynamic.lud.ea.ycx());
                return true;
            }
            ((TextView) view).setText(com.bytedance.sdk.component.adexpress.dynamic.lud.ea.ycx(this.ok.zb));
            return true;
        }
        int i2 = 0;
        ((TextView) this.syc).setIncludeFontPadding(false);
        ((TextView) this.syc).setTextSize(Math.min(((com.bytedance.sdk.component.adexpress.dj.ul.zb(com.bytedance.sdk.component.adexpress.dj.ycx(), this.fby) - this.ok.zb()) - this.ok.ycx()) - 0.5f, this.ok.lud()));
        DynamicRootView dynamicRootView = this.xkz;
        if (dynamicRootView == null || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
            i2 = 8;
        } else {
            String strBhi = renderRequest.bhi();
            if (TextUtils.isEmpty(strBhi)) {
                i2 = 8;
            } else {
                ((TextView) this.syc).setText(strBhi);
            }
        }
        ((TextView) this.syc).setVisibility(i2);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lud
    public void lt() {
        com.bytedance.sdk.component.adexpress.zb.ry renderRequest = this.xkz.getRenderRequest();
        if (renderRequest == null || !TextUtils.isEmpty(renderRequest.tru())) {
            super.lt();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ul, this.fby);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }
}
