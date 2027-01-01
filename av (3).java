package com.bytedance.sdk.openadsdk.core;

import android.content.Intent;
import android.text.TextUtils;
import defpackage.js1;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class av {
    private static av ycx;
    private com.bytedance.sdk.openadsdk.ycx.sya.zb lt;
    private com.bytedance.sdk.openadsdk.ycx.lud.ycx lud;
    private com.bytedance.sdk.openadsdk.ycx.dj.zb ul;
    private final AtomicInteger zb = new AtomicInteger(0);
    private Map<Integer, com.bytedance.sdk.openadsdk.core.model.ycx> sya = new ConcurrentHashMap();
    private final ConcurrentHashMap<String, ycx<?>> dj = new ConcurrentHashMap<>();
    private final Map<String, zb> fby = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx<T> {
        public final long sya = System.currentTimeMillis();
        public final T ycx;
        public final String zb;

        public ycx(T t, String str) {
            this.ycx = t;
            this.zb = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx();
    }

    private av() {
    }

    private static String dj(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar == null) {
            return null;
        }
        String strAc = tnVar.ac();
        return TextUtils.isEmpty(strAc) ? String.valueOf(tnVar.hashCode()) : strAc;
    }

    public void lud() {
        this.lud = null;
        this.lt = null;
        this.ul = null;
    }

    public void sya(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        String strDj = dj(tnVar);
        if (TextUtils.isEmpty(strDj)) {
            return;
        }
        this.fby.remove(strDj);
    }

    public void ycx(String str, boolean z, boolean z2) {
        boolean z3 = z || !z2;
        boolean zWie = jc.zb().wie();
        if (zWie) {
            com.bytedance.sdk.component.utils.htf.ycx("BVA", "cleanListener: isFinish = " + z + ",isConfigChange = " + z2);
        }
        if (z3) {
            ycx(str, zWie);
        } else if (z || !z2) {
            ycx(str, zWie);
        }
    }

    public void zb(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        zb zbVar;
        if (tnVar == null) {
            return;
        }
        String strDj = dj(tnVar);
        if (TextUtils.isEmpty(strDj) || (zbVar = this.fby.get(strDj)) == null) {
            return;
        }
        zbVar.ycx();
    }

    public void sya(int i2) {
        this.sya.remove(Integer.valueOf(i2));
    }

    public com.bytedance.sdk.openadsdk.ycx.sya.zb sya() {
        return this.lt;
    }

    public com.bytedance.sdk.openadsdk.ycx.dj.zb dj() {
        return this.ul;
    }

    public com.bytedance.sdk.openadsdk.core.model.ycx zb(int i2) {
        return this.sya.remove(Integer.valueOf(i2));
    }

    public com.bytedance.sdk.openadsdk.ycx.lud.ycx zb() {
        return this.lud;
    }

    public <T> T ycx(String str, Class<T> cls) {
        ycx<?> ycxVar;
        if (TextUtils.isEmpty(str) || cls == null || (ycxVar = this.dj.get(str)) == null || !cls.isInstance(ycxVar.ycx)) {
            return null;
        }
        return cls.cast(ycxVar.ycx);
    }

    public ycx<?> ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.dj.remove(str);
    }

    public static av ycx() {
        if (ycx == null) {
            ycx = new av();
        }
        return ycx;
    }

    public com.bytedance.sdk.openadsdk.core.model.tn ycx(int i2) {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarRemove = this.sya.remove(Integer.valueOf(i2));
        if (ycxVarRemove != null) {
            return ycxVarRemove.ry();
        }
        return null;
    }

    public int ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.model.ycx();
        ycxVar.zb(tnVar);
        return ycx(ycxVar);
    }

    public void ycx(com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar) {
        this.lt = zbVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar) {
        this.lud = ycxVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.ycx.dj.zb zbVar) {
        this.ul = zbVar;
    }

    public int ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        int iIncrementAndGet = this.zb.incrementAndGet();
        this.sya.put(Integer.valueOf(iIncrementAndGet), ycxVar);
        return iIncrementAndGet;
    }

    public static int ycx(Intent intent) {
        if (intent != null) {
            return intent.getIntExtra("meta_index", -1);
        }
        return -1;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, zb zbVar) {
        if (tnVar == null || zbVar == null) {
            return;
        }
        String strDj = dj(tnVar);
        if (TextUtils.isEmpty(strDj)) {
            return;
        }
        this.fby.put(strDj, zbVar);
    }

    public <T> void ycx(String str, T t) {
        if (TextUtils.isEmpty(str) || t == null) {
            return;
        }
        this.dj.put(str, new ycx<>(t, str));
    }

    private void ycx(String str, boolean z) {
        ycx<?> ycxVarYcx = ycx(str);
        if (z) {
            if (ycxVarYcx == null) {
                com.bytedance.sdk.component.utils.htf.ycx("BVA", "cleanListener: removeCallback failed,listenerKey=".concat(String.valueOf(str)));
                return;
            }
            StringBuilder sbO = js1.o("cleanListener: removeCallback success,listenerKey=", str, ",callback=");
            sbO.append(ycxVarYcx.ycx);
            com.bytedance.sdk.component.utils.htf.ycx("BVA", sbO.toString());
        }
    }
}
