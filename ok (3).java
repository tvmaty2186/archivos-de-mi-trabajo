package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.av;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok extends com.bytedance.sdk.openadsdk.core.lt.sya {
    private long dj;
    private int fby;
    private Runnable lt;
    private Runnable lud;
    private int sya;
    private boolean ul;
    protected ea ycx;
    protected boolean zb;

    public ok(@NonNull Context context) {
        super(context);
        this.dj = 10L;
        this.zb = true;
        this.ul = false;
        this.fby = 1;
        sya();
    }

    private void sya() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    public ea getLoadingStyle() {
        return this.ycx;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        sya(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.lud;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.lud = null;
        }
    }

    public void setOnlyLoading(boolean z) {
        this.ul = z;
    }

    public void ycx(tn tnVar) {
        com.bytedance.sdk.openadsdk.core.model.thx thxVarOty;
        if (tnVar != null && (thxVarOty = tnVar.oty()) != null) {
            this.dj = thxVarOty.ycx();
        }
        ea eaVar = new ea(getContext());
        this.ycx = eaVar;
        View viewYcx = eaVar.ycx();
        if (viewYcx.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewYcx.getParent()).removeView(viewYcx);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        viewYcx.setLayoutParams(layoutParams);
        if (tnVar != null) {
            boolean zYw = tnVar.yw();
            com.bytedance.sdk.openadsdk.core.widget.pmi pmiVarZb = this.ycx.zb();
            if (pmiVarZb != null) {
                if (this.ul || zYw) {
                    pmiVarZb.setVisibility(8);
                } else {
                    com.bytedance.sdk.openadsdk.core.model.pmi pmiVarYyc = (tnVar.yyc() == null || TextUtils.isEmpty(tnVar.yyc().ycx())) ? null : tnVar.yyc();
                    if (pmiVarYyc == null || TextUtils.isEmpty(pmiVarYyc.ycx())) {
                        pmiVarZb.setVisibility(8);
                    } else {
                        try {
                            com.bytedance.sdk.openadsdk.jc.dj.ycx(pmiVarYyc).sya(1).ycx(new com.bytedance.sdk.openadsdk.jc.zb(tnVar, pmiVarYyc.ycx(), new av(pmiVarZb)));
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "d+8jkQqybveBTdJxgxCkIVXpAZQas3zT", "UuAkgSKyYMqBXthPuhilPw==", 83);
                            pmiVarZb.setVisibility(8);
                        }
                    }
                }
            }
            com.bytedance.sdk.openadsdk.core.lt.fby fbyVarSya = this.ycx.sya();
            if (fbyVarSya != null) {
                if (this.ul || zYw) {
                    fbyVarSya.setText("Loading");
                } else if (TextUtils.isEmpty(tnVar.spv())) {
                    fbyVarSya.setVisibility(8);
                } else {
                    fbyVarSya.setText(tnVar.spv());
                }
            }
        }
        addView(viewYcx);
        sya(getResources().getConfiguration().orientation);
    }

    public void zb() {
        this.sya = 0;
        ea eaVar = this.ycx;
        if (eaVar != null) {
            removeView(eaVar.ycx);
            this.ycx.dj();
        }
        setVisibility(8);
        this.ycx = null;
        Runnable runnable = this.lud;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.lt;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.lt = null;
        this.lud = null;
    }

    private void sya(int i2) {
        if (this.fby != i2) {
            this.fby = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(int i2) {
        ea eaVar = this.ycx;
        if (eaVar != null) {
            eaVar.ycx(i2);
        }
        if (i2 == 100 && this.zb) {
            zb();
        }
    }

    public void ycx() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.ok.1
            @Override // java.lang.Runnable
            public void run() {
                ok okVar = ok.this;
                if (okVar.ycx != null) {
                    okVar.setVisibility(0);
                }
            }
        });
        if (this.lud == null) {
            this.lud = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.ok.2
                @Override // java.lang.Runnable
                public void run() {
                    ok.this.zb();
                }
            };
        }
        postDelayed(this.lud, this.dj * 1000);
    }

    public void ycx(int i2) {
        if (i2 == 100 || Math.abs(i2 - this.sya) >= 7) {
            this.sya = i2;
            if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
                zb(this.sya);
                return;
            }
            if (this.lt == null) {
                this.lt = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.ok.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ok okVar = ok.this;
                        okVar.zb(okVar.sya);
                    }
                };
            }
            post(this.lt);
        }
    }
}
