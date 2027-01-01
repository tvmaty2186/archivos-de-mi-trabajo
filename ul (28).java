package com.bytedance.sdk.openadsdk.core.sya;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ul extends sya {
    private sya sya;
    private final String ycx;
    private final com.bytedance.sdk.openadsdk.core.xkz.ycx zb;

    public ul(String str, com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar, sya syaVar) {
        this.ycx = str;
        this.zb = ycxVar;
        this.sya = syaVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.sya, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.sya
    public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
        com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar = this.zb;
        if (ycxVar != null) {
            ycxVar.lud(this.ycx);
        }
        if (view != null) {
            if (view.getId() == wie.lud) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == wie.jw) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.ycx);
            }
        }
        sya syaVar = this.sya;
        if (syaVar != null) {
            syaVar.dv = this.dv;
            syaVar.oty = this.oty;
            syaVar.hf = this.hf;
            int i2 = this.hf;
            syaVar.tru = i2;
            syaVar.bhi = i2;
            syaVar.ycx(view, f, f2, f3, f4, sparseArray, z);
        }
    }

    public ul(String str, com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar) {
        this(str, ycxVar, null);
    }

    public void ycx(sya syaVar) {
        this.sya = syaVar;
    }
}
