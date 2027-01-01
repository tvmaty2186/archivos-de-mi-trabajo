package com.bytedance.sdk.openadsdk.oty.zb;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    private static final Map<Integer, zb> ycx = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public int ycx;
        public int zb = -1;

        public ycx(int i2) {
            this.ycx = i2;
        }
    }

    private static boolean sya(tn tnVar) {
        if (tnVar == null) {
            return false;
        }
        String strYcx = oby.ycx(tnVar);
        return ((!"open_ad".equals(strYcx) && !"fullscreen_interstitial_ad".equals(strYcx) && !"rewarded_video".equals(strYcx)) || av.zb(tnVar) || tnVar.iq() == 5 || tnVar.iq() == 33 || !tn.lud(tnVar) || tnVar.ci() == null) ? false : true;
    }

    private static zb ycx(View view, tn tnVar, boolean z, ycx ycxVar) {
        if (view == null || tnVar == null || tnVar.m336if() == null) {
            return null;
        }
        Integer numZb = zb(tnVar);
        Map<Integer, zb> map = ycx;
        if (!map.containsKey(numZb)) {
            zb zbVarYcx = zb.ycx(z, numZb, view, tnVar, ycxVar);
            map.put(numZb, zbVarYcx);
            return zbVarYcx;
        }
        zb zbVar = map.get(numZb);
        if (zbVar != null) {
            zbVar.ycx(view);
        }
        return zbVar;
    }

    public static Integer zb(tn tnVar) {
        return Integer.valueOf((tnVar.ac() + tnVar.m336if()).hashCode());
    }

    public static void zb(Integer num) {
        ycx.remove(num);
    }

    public static void ycx(View view, tn tnVar, ycx ycxVar) {
        if (view == null || tnVar == null || tnVar.aor()) {
            return;
        }
        boolean zSya = sya(tnVar);
        if (av.zb(tnVar) && ycxVar != null) {
            ycxVar.ycx = -1;
        }
        ycx(ycx(view, tnVar, zSya, ycxVar));
    }

    private static void ycx(zb zbVar) {
        if (zbVar == null) {
            return;
        }
        zbVar.ycx();
    }

    public static void ycx(tn tnVar, int i2) {
        if (tnVar == null || tnVar.m336if() == null) {
            return;
        }
        ycx(ycx.get(zb(tnVar)), i2);
    }

    public static void ycx(zb zbVar, int i2) {
        if (zbVar == null) {
            return;
        }
        zbVar.ycx(i2);
    }

    public static void ycx(tn tnVar) {
        if (tnVar == null || tnVar.m336if() == null) {
            return;
        }
        Integer numZb = zb(tnVar);
        Map<Integer, zb> map = ycx;
        zb zbVar = map.get(numZb);
        if (zbVar != null) {
            zbVar.jc();
        }
        zb(numZb);
        if (map.size() <= 0) {
            ul.ycx();
        }
    }

    public static zb ycx(Integer num) {
        return ycx.get(num);
    }
}
