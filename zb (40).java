package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends com.bytedance.sdk.openadsdk.core.lt.sya {
    private float dj;
    private com.bytedance.sdk.openadsdk.activity.single.fby lt;
    private float lud;
    private com.bytedance.sdk.openadsdk.core.lt.sya sya;
    private boolean ul;
    private final boolean ycx;
    private final boolean zb;

    public zb(@NonNull Context context, boolean z, boolean z2, final int i2) {
        super(context);
        this.ycx = z;
        this.zb = z2;
        if (z) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.zb.2
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i2);
                }
            });
            setClipToOutline(true);
            return;
        }
        this.sya = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.sya, layoutParams);
        this.sya.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.zb.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i2);
            }
        });
        this.sya.setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarDv;
        super.onAttachedToWindow();
        if (this.ul || (fbyVar = this.lt) == null || (zbVarDv = fbyVar.dv()) == null) {
            return;
        }
        zbVarDv.hf.zb(true);
        this.ul = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarDv;
        super.onDetachedFromWindow();
        if (!this.ul || (fbyVar = this.lt) == null || (zbVarDv = fbyVar.dv()) == null) {
            return;
        }
        zbVarDv.hf.zb(false);
        this.ul = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lt.sya, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        if (this.zb) {
            float f = this.dj;
            if (f > 0.0f) {
                int iMax = Math.max(0, (size - ((int) (size2 * f))) / 2);
                setPadding(iMax, 0, iMax, 0);
            } else {
                float f2 = this.lud;
                if (f2 > 0.0f) {
                    int iMax2 = Math.max(0, (size - ((int) (size * f2))) / 2);
                    setPadding(iMax2, 0, iMax2, 0);
                }
            }
        } else {
            boolean z = this.ycx;
            float f3 = this.dj;
            if (z) {
                if (f3 > 0.0f) {
                    i3 = View.MeasureSpec.makeMeasureSpec((int) (size / f3), 1073741824);
                } else {
                    float f4 = this.lud;
                    if (f4 > 0.0f) {
                        i3 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f4), 1073741824);
                    }
                }
            } else if (f3 > 0.0f) {
                int iMax3 = Math.max(0, (size - ((int) (size2 * f3))) / 2);
                setPadding(iMax3, 0, iMax3, 0);
            } else {
                float f5 = this.lud;
                if (f5 > 0.0f) {
                    int iMax4 = Math.max(0, (size - ((int) (size * f5))) / 2);
                    setPadding(iMax4, 0, iMax4, 0);
                }
            }
        }
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarDv;
        super.onWindowFocusChanged(z);
        if (this.ul == z || (fbyVar = this.lt) == null || (zbVarDv = fbyVar.dv()) == null) {
            return;
        }
        zbVarDv.hf.zb(z);
    }

    public void setScene(com.bytedance.sdk.openadsdk.activity.single.fby fbyVar) {
        this.lt = fbyVar;
    }

    public void setWidthAndHeightRatio(float f) {
        this.dj = f;
    }

    public void setWidthOrHeightInParentRatio(float f) {
        this.lud = f;
    }

    public void ycx(fby fbyVar, FrameLayout.LayoutParams layoutParams) {
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = this.sya;
        if (syaVar != null) {
            syaVar.addView(fbyVar, layoutParams);
        } else {
            addView(fbyVar, layoutParams);
        }
    }

    public void ycx() {
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = this.sya;
        if (syaVar != null) {
            syaVar.removeAllViews();
        } else {
            removeAllViews();
        }
    }
}
