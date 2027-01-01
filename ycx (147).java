package com.bytedance.sdk.component.adexpress.dynamic.animation.ycx;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends dj {
    public ycx(View view, com.bytedance.sdk.component.adexpress.dynamic.dj.ycx ycxVar) {
        super(view, ycxVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ycx.dj
    public List<ObjectAnimator> ycx() {
        float fPmi = this.zb.pmi() / 100.0f;
        float fUh = this.zb.uh() / 100.0f;
        if ("reverse".equals(this.zb.dy()) && this.zb.xkz() <= 0.0d) {
            fUh = fPmi;
            fPmi = fUh;
        }
        this.sya.setAlpha(fPmi);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.sya, "alpha", fPmi, fUh).setDuration((int) (this.zb.jc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ycx(duration));
        return arrayList;
    }
}
