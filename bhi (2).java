package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class bhi {
    public static ConcurrentHashMap<Integer, bhi> ycx = new ConcurrentHashMap<>();
    private int dj;
    private String lt;
    private int lud;
    private String zb = "";
    private String sya = "";

    private void lt() {
        this.zb = "";
        this.sya = "";
        this.dj = 0;
        this.lud = 0;
    }

    public static void sya(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        bhi bhiVar;
        if (tnVar == null) {
            return;
        }
        int iKsy = tnVar.ksy();
        Integer numValueOf = Integer.valueOf(iKsy);
        if (iKsy == 0) {
            return;
        }
        if (ycx == null) {
            ycx = new ConcurrentHashMap<>();
        }
        if (!ycx.containsKey(numValueOf) || (bhiVar = ycx.get(numValueOf)) == null) {
            return;
        }
        bhiVar.ycx(1);
    }

    public static void zb(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar == null || TextUtils.isEmpty(tnVar.pks())) {
            return;
        }
        int iKsy = tnVar.ksy();
        Integer numValueOf = Integer.valueOf(iKsy);
        if (iKsy == 0) {
            return;
        }
        if (ycx == null) {
            ycx = new ConcurrentHashMap<>();
        }
        bhi bhiVar = ycx.containsKey(numValueOf) ? ycx.get(numValueOf) : null;
        if (bhiVar == null) {
            bhiVar = new bhi();
        }
        String strAc = tnVar.ac();
        if (TextUtils.isEmpty(strAc) || !strAc.equals(bhiVar.ycx())) {
            bhiVar.lt();
            bhiVar.ycx(tnVar);
            ycx.put(numValueOf, bhiVar);
        }
    }

    public int dj() {
        return this.dj;
    }

    public int lud() {
        return this.lud;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar != null) {
            String strAc = tnVar.ac();
            if (!TextUtils.isEmpty(strAc)) {
                this.lt = strAc;
            }
            String strKh = tnVar.kh();
            if (TextUtils.isEmpty(strKh) && tnVar.wnd()) {
                strKh = tnVar.rg().jw();
            }
            if (!TextUtils.isEmpty(strKh)) {
                String[] strArrSplit = strKh.split("/");
                if (strArrSplit.length >= 3) {
                    this.zb = strArrSplit[2];
                }
            }
            if (tnVar.znc() == null || TextUtils.isEmpty(tnVar.znc().sya())) {
                return;
            }
            this.sya = tnVar.znc().sya();
        }
    }

    public static void sya(int i2) {
        bhi bhiVar;
        if (i2 == 0) {
            return;
        }
        if (ycx == null) {
            ycx = new ConcurrentHashMap<>();
        }
        if (!ycx.containsKey(Integer.valueOf(i2)) || (bhiVar = ycx.get(Integer.valueOf(i2))) == null) {
            return;
        }
        bhiVar.zb(1);
    }

    public String sya() {
        return this.sya;
    }

    public void ycx(int i2) {
        this.dj = i2;
    }

    public String ycx() {
        return this.lt;
    }

    public void zb(int i2) {
        this.lud = i2;
    }

    public String zb() {
        return this.zb;
    }
}
