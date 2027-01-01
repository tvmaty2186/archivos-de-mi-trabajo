package com.bytedance.sdk.component.adexpress.dynamic.animation.ycx;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ok extends dj {
    public ok(View view, com.bytedance.sdk.component.adexpress.dynamic.dj.ycx ycxVar) {
        super(view, ycxVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ycx.dj
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> ycx() {
        int i2;
        int i3;
        this.sya.setTag(2097610711, Integer.valueOf(this.zb.dj()));
        View view = this.sya;
        if (view == null || !com.bytedance.sdk.component.adexpress.dj.zb.ycx(view.getContext())) {
            i2 = 0;
            i3 = 1;
        } else {
            i3 = 0;
            i2 = 1;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.sya, "shineValue", i2, i3).setDuration((int) (this.zb.jc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ycx(duration));
        return arrayList;
    }
}
