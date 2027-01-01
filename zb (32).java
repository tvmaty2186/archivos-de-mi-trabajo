package com.bytedance.sdk.openadsdk.component.ycx;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.jc.jc;
import com.bytedance.sdk.openadsdk.core.jc.jw;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.sya.sya;
import com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public static void ycx(com.bytedance.sdk.openadsdk.core.sya.zb zbVar, tn tnVar) {
        HashMap map = new HashMap();
        map.put("click_area", Integer.valueOf(tnVar.uz()));
        map.put("openad_creative_type", tn.lud(tnVar) ? "video_normal_ad" : "image_normal_ad");
        map.put("click_scence", Integer.valueOf(av.sya(tnVar) ? 3 : 1));
        zbVar.ycx(map);
    }

    public static jw zb(tn tnVar, Activity activity, final com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar, com.bytedance.sdk.openadsdk.component.jw.zb zbVar) {
        jw jwVar = new jw(activity.getApplicationContext(), tnVar, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.ycx.zb.2
            @Override // com.bytedance.sdk.openadsdk.core.sya.ycx, com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(ycxVar.sya()));
                ycx(map);
                super.ycx(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        jwVar.zb(zbVar);
        ycx(activity.getApplicationContext(), tnVar, jwVar);
        ycx(jwVar, tnVar);
        return jwVar;
    }

    public static jc ycx(tn tnVar, Activity activity, final com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar, com.bytedance.sdk.openadsdk.component.jw.zb zbVar) {
        jc jcVar = new jc(activity, tnVar, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.ycx.zb.1
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(ycxVar.sya()));
                ycx(map);
                super.ycx(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        jcVar.zb(zbVar);
        ycx(activity.getApplicationContext(), tnVar, jcVar);
        ycx(jcVar, tnVar);
        return jcVar;
    }

    public static ycx ycx(tn tnVar, Activity activity, com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar) {
        ycx ycxVar2 = new ycx(activity.getApplicationContext(), tnVar, "open_ad", 4, ycxVar);
        ycxVar2.zb(activity.findViewById(R.id.content));
        ycx(activity.getApplicationContext(), tnVar, ycxVar2);
        ycx(ycxVar2, tnVar);
        return ycxVar2;
    }

    private static void ycx(Context context, tn tnVar, com.bytedance.sdk.openadsdk.core.sya.zb zbVar) {
        if (tnVar == null || tnVar.liq() != 4) {
            return;
        }
        zbVar.ycx(dj.ycx(context, "open_ad"));
    }
}
