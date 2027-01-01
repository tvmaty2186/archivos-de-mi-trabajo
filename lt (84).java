package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.lud.fby;
import com.bytedance.adsdk.ugeno.lud.jc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt {
    private static volatile lt ycx;
    private zb dj;
    private com.bytedance.adsdk.ugeno.core.ycx.ycx fby;
    private com.bytedance.adsdk.ugeno.dj.ycx lt;
    private ycx lud;
    private com.bytedance.adsdk.ugeno.core.sya sya;
    private com.bytedance.adsdk.ugeno.core.zb.dj ul;
    private List<com.bytedance.adsdk.ugeno.core.zb> zb;

    private lt() {
    }

    private void ul() {
        ArrayList arrayList = new ArrayList();
        this.zb = arrayList;
        com.bytedance.adsdk.ugeno.core.sya syaVar = this.sya;
        if (syaVar != null) {
            arrayList.addAll(syaVar.ycx());
        }
        com.bytedance.adsdk.ugeno.core.dj.ycx(this.zb);
    }

    public static lt ycx() {
        if (ycx == null) {
            synchronized (lt.class) {
                try {
                    if (ycx == null) {
                        ycx = new lt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public ycx dj() {
        return this.lud;
    }

    public com.bytedance.adsdk.ugeno.core.ycx.ycx lt() {
        return this.fby;
    }

    public com.bytedance.adsdk.ugeno.core.zb.dj lud() {
        return this.ul;
    }

    public com.bytedance.adsdk.ugeno.dj.ycx sya() {
        return this.lt;
    }

    public zb zb() {
        return this.dj;
    }

    public void ycx(Context context, com.bytedance.adsdk.ugeno.core.sya syaVar, zb zbVar) {
        this.sya = syaVar;
        this.dj = zbVar;
        ul();
    }

    public void ycx(com.bytedance.adsdk.ugeno.dj.ycx ycxVar) {
        this.lt = ycxVar;
    }

    public void ycx(fby fbyVar) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.lud.ycx().ycx());
        if (fbyVar != null) {
            arrayList.addAll(fbyVar.ycx());
        }
        jc.ycx(arrayList);
    }

    public void ycx(com.bytedance.adsdk.ugeno.lud.sya syaVar) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.lud.lud().ycx());
        if (syaVar != null) {
            arrayList.addAll(syaVar.ycx());
        }
        com.bytedance.adsdk.ugeno.lud.dj.ycx(arrayList);
    }

    public void ycx(ycx ycxVar) {
        this.lud = ycxVar;
    }
}
