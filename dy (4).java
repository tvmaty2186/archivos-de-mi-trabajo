package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dy implements com.bytedance.sdk.openadsdk.oem.ycx {
    private static String dj;
    private static com.bytedance.sdk.openadsdk.core.syc.dj.zb lt;
    private static boolean lud;
    private static Context sya;
    private static com.bytedance.sdk.openadsdk.component.reward.sya.zb ul;
    private static final dy ycx = new dy();
    private static com.bytedance.sdk.openadsdk.core.model.tn zb;

    public static void zb() {
        lud = true;
    }

    @Override // com.bytedance.sdk.openadsdk.oem.ycx
    public void ycx(String str, final int i2) {
        com.bytedance.sdk.openadsdk.core.model.lt ltVarZnc;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = zb;
        if (tnVar == null || sya == null || (ltVarZnc = tnVar.znc()) == null) {
            return;
        }
        String strSya = ltVarZnc.sya();
        if (TextUtils.isEmpty(strSya) || !strSya.equals(str)) {
            return;
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.dy.1
            @Override // java.lang.Runnable
            public void run() {
                int i3;
                if (dy.zb == null || dy.sya == null || (i3 = i2) <= 0 || i3 > 5) {
                    return;
                }
                boolean z = true;
                boolean z2 = i3 == 1;
                if (dy.lud) {
                    if (dy.lt != null) {
                        dy.lt.ui();
                    }
                    if (dy.ul != null) {
                        dy.ul.ycx();
                    }
                    HashMap map = new HashMap();
                    map.put("click_scence", 4);
                    com.bytedance.sdk.openadsdk.dj.sya.ycx("click", dy.zb, new com.bytedance.sdk.openadsdk.core.model.ok.ycx().ycx(), dy.dj, true, (Map<String, Object>) map, 1);
                } else {
                    z = z2;
                }
                if (z) {
                    dy.ycx();
                }
            }
        });
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, Context context, String str, com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar) {
        ycx(tnVar, context, str, null, zbVar);
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, Context context, String str, com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar, com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar2) {
        com.bytedance.sdk.openadsdk.core.model.bhi bhiVarOi = tnVar.oi();
        if (bhiVarOi != null) {
            if (bhiVarOi.ul() || bhiVarOi.fby()) {
                zb = tnVar;
                sya = context;
                dj = str;
                lt = zbVar;
                ul = zbVar2;
                IPBroadcastReceiver iPBroadcastReceiverYcx = IPBroadcastReceiver.ycx(context, tnVar);
                if (iPBroadcastReceiverYcx != null) {
                    iPBroadcastReceiverYcx.ycx(ycx);
                }
            }
        }
    }

    public static void ycx() {
        if (zb == null) {
            return;
        }
        IPBroadcastReceiver iPBroadcastReceiverYcx = IPBroadcastReceiver.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), zb);
        if (iPBroadcastReceiverYcx != null) {
            iPBroadcastReceiverYcx.ycx();
        }
        lud = false;
        zb = null;
        sya = null;
        dj = null;
        lt = null;
        ul = null;
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, Context context, String str, com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        ycx(tnVar, context, str, zbVar, null);
    }
}
