package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wie extends com.bytedance.sdk.openadsdk.core.lt.sya implements com.bytedance.sdk.openadsdk.sya.jc.zb {
    private Context dj;
    private boolean lt;
    private String lud;
    private ycx sya;
    private final com.bytedance.sdk.openadsdk.sya.jc ul;
    private View ycx;
    private tn zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(View view);

        void ycx(FilterWord filterWord);

        void zb(View view);
    }

    public wie(@NonNull Context context, @NonNull tn tnVar) {
        this(context.getApplicationContext());
        this.zb = tnVar;
        this.dj = context;
        dj();
        lud();
    }

    private void dj() {
        this.ul.ycx(this.zb.pks());
        this.ul.ycx(this);
    }

    private com.bytedance.sdk.openadsdk.sya.ok.ycx lt() {
        return new com.bytedance.sdk.openadsdk.sya.ok.ycx() { // from class: com.bytedance.sdk.openadsdk.common.wie.2
            @Override // com.bytedance.sdk.openadsdk.sya.ok.ycx
            public void sya() {
                wie.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.sya.ok.ycx
            public void ycx(int i2, FilterWord filterWord, String str) {
                wie.this.ul.sya(str);
                wie.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.sya.ok.ycx
            public void zb() {
                wie.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.sya.ok.ycx
            public void ycx() {
                wie.this.setVisibility(8);
            }
        };
    }

    private void lud() {
        com.bytedance.sdk.openadsdk.sya.jc jcVar;
        tn tnVar = this.zb;
        if (tnVar == null || (jcVar = this.ul) == null) {
            return;
        }
        jcVar.ycx(tnVar.hti());
    }

    private void ycx(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.wie.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.sya.jc jcVar = wie.this.ul;
                wie wieVar = wie.this;
                if (jcVar != null) {
                    wieVar.ul.lud();
                } else {
                    wieVar.zb();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.ycx = new com.bytedance.sdk.openadsdk.sya.jw(context, this.ul);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = dc.zb(getContext(), 20.0f);
        layoutParams.rightMargin = dc.zb(getContext(), 20.0f);
        this.ycx.setLayoutParams(layoutParams);
        this.ycx.setClickable(true);
        lud();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.openadsdk.sya.jc jcVar = this.ul;
        if (jcVar != null) {
            jcVar.ycx();
        }
    }

    public void setCallback(ycx ycxVar) {
        this.sya = ycxVar;
    }

    public void setDislikeSource(String str) {
        this.lud = str;
        this.ul.zb(str);
    }

    public void sya() {
        Context context = this.dj;
        if (context instanceof Activity) {
            boolean zIsFinishing = ((Activity) context).isFinishing();
            com.bytedance.sdk.openadsdk.sya.ok okVar = new com.bytedance.sdk.openadsdk.sya.ok(this.dj, this.ul);
            okVar.ycx(lt());
            okVar.ycx(this.zb);
            if (zIsFinishing || okVar.isShowing()) {
                return;
            }
            okVar.show();
        }
    }

    public void zb() {
        setVisibility(8);
        this.lt = false;
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.zb(this);
        }
    }

    public wie(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public wie(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public wie(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.lt = false;
        this.ul = new com.bytedance.sdk.openadsdk.sya.jc();
        ycx(context, attributeSet);
    }

    public void ycx() {
        if (this.ycx.getParent() == null) {
            addView(this.ycx);
        }
        setVisibility(0);
        this.lt = true;
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.ycx(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.sya.jc.zb
    public void ycx(int i2) {
        if (com.bytedance.sdk.openadsdk.sya.jc.zb == i2) {
            FilterWord filterWordZb = this.ul.zb();
            if (filterWordZb == null || com.bytedance.sdk.openadsdk.sya.jc.ycx.equals(filterWordZb)) {
                return;
            }
            ycx ycxVar = this.sya;
            if (ycxVar != null) {
                try {
                    ycxVar.ycx(filterWordZb);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oMkSe1esuJQdJ5hRCsJ1w=", "VOAEmxe5e8aDXt5LiQ==", 145);
                }
            }
            zb();
            return;
        }
        if (com.bytedance.sdk.openadsdk.sya.jc.sya == i2) {
            zb();
        } else if (com.bytedance.sdk.openadsdk.sya.jc.lud == i2) {
            sya();
        }
    }
}
