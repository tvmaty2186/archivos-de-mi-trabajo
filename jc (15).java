package com.bytedance.sdk.openadsdk.dj.ycx;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc {
    public static jc ycx = new jc();
    private volatile boolean dj;
    private final Map<String, ycx> sya = new HashMap();
    private ycx zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private final int ycx;
        private final int zb;

        public ycx(int i2, int i3) {
            this.ycx = (i2 < 0 || i2 > 5) ? 3 : i2;
            this.zb = i3 < 10 ? 30 : i3;
        }

        public int ycx() {
            return this.ycx;
        }

        public int zb() {
            return this.zb;
        }
    }

    private int sya() {
        ycx ycxVar = this.zb;
        if (ycxVar != null) {
            return ycxVar.zb();
        }
        return 30;
    }

    public int ycx(String str) {
        if (!ycx()) {
            return 4;
        }
        ycx ycxVar = this.sya.get(str);
        return ycxVar == null ? zb() : ycxVar.ycx();
    }

    public int zb(String str) {
        ycx ycxVar = this.sya.get(str);
        return ycxVar == null ? sya() : ycxVar.zb();
    }

    private int zb() {
        ycx ycxVar = this.zb;
        if (ycxVar != null) {
            return ycxVar.ycx();
        }
        return 3;
    }

    public void ycx(String str, ycx ycxVar) {
        if (TextUtils.isEmpty(str) || ycxVar == null) {
            return;
        }
        this.sya.put(str, ycxVar);
    }

    public void ycx(ycx ycxVar) {
        this.zb = ycxVar;
    }

    public boolean ycx() {
        return this.dj;
    }

    public void ycx(boolean z) {
        this.dj = z;
    }
}
