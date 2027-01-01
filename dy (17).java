package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dy extends lt implements com.bytedance.sdk.component.adexpress.dynamic.zb {
    public dy(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        super(context, dynamicRootView, fbyVar);
        ImageView imageView = new ImageView(context);
        this.syc = imageView;
        imageView.setTag(5);
        addView(this.syc, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().hf()) {
            return;
        }
        this.syc.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lt, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rmy
    public boolean jw() {
        super.jw();
        boolean zZb = com.bytedance.sdk.component.adexpress.dj.zb();
        View view = this.syc;
        if (zZb) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.xkz.mIsMute);
        if (!com.bytedance.sdk.component.adexpress.dj.zb()) {
            ((ImageView) this.syc).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.dj.fby.ycx(0, Integer.valueOf(this.ok.bhi()), new int[]{this.fby / 2}, null, null, null));
            return true;
        }
        Drawable drawableYcx = com.bytedance.sdk.component.adexpress.dj.sya.ycx(getContext(), this.ok);
        if (drawableYcx == null) {
            return true;
        }
        ((ImageView) this.syc).setBackground(drawableYcx);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lud
    public boolean lud() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zb
    public void setSoundMute(boolean z) {
        ((ImageView) this.syc).setImageResource(z ? com.bytedance.sdk.component.utils.wwx.dj(getContext(), "tt_reward_full_mute") : com.bytedance.sdk.component.utils.wwx.dj(getContext(), "tt_reward_full_unmute"));
        if (((ImageView) this.syc).getDrawable() != null) {
            ((ImageView) this.syc).getDrawable().setAutoMirrored(true);
        }
    }
}
