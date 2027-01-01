package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class syc extends lt {
    String ycx;
    com.bytedance.sdk.component.adexpress.dynamic.dj.fby zb;

    public syc(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, String str) {
        super(context, dynamicRootView, fbyVar);
        this.ycx = str;
        this.zb = fbyVar;
        com.bytedance.sdk.component.adexpress.lt.jc lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private com.bytedance.sdk.component.adexpress.lt.jc getLottieView() {
        com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar = this.ry;
        if (fbyVar == null || fbyVar.jc() == null || this.ea == null || TextUtils.isEmpty(this.ycx)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = this.ry.jc().lud();
        String strGiw = ltVarLud != null ? ltVarLud.giw() : "";
        if (TextUtils.isEmpty(strGiw)) {
            return null;
        }
        String strJ = v10.j(new StringBuilder(), this.ycx, "static/lotties/", strGiw, ".json");
        com.bytedance.sdk.component.adexpress.lt.jc jcVar = new com.bytedance.sdk.component.adexpress.lt.jc(this.ea);
        jcVar.setImageLottieTosPath(strJ);
        jcVar.fby();
        return jcVar;
    }
}
