package com.bytedance.adsdk.zb.ycx.ycx;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class pmi implements ry, com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx {
    private final com.bytedance.adsdk.zb.jw dj;
    private boolean lt;
    private final com.bytedance.adsdk.zb.ycx.zb.ry lud;
    private final boolean sya;
    private final String zb;
    private final Path ycx = new Path();
    private final zb ul = new zb();

    public pmi(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar, com.bytedance.adsdk.zb.sya.zb.wie wieVar) {
        this.zb = wieVar.ycx();
        this.sya = wieVar.sya();
        this.dj = jwVar;
        com.bytedance.adsdk.zb.ycx.zb.ry ryVarYcx = wieVar.zb().ycx();
        this.lud = ryVarYcx;
        ycxVar.ycx(ryVarYcx);
        ryVarYcx.ycx(this);
    }

    private void zb() {
        this.lt = false;
        this.dj.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.zb.ycx.ycx.ry
    public Path dj() {
        boolean z = this.lt;
        Path path = this.ycx;
        if (z) {
            return path;
        }
        path.reset();
        if (this.sya) {
            this.lt = true;
            return this.ycx;
        }
        Path pathUl = this.lud.ul();
        Path path2 = this.ycx;
        if (pathUl == null) {
            return path2;
        }
        path2.set(pathUl);
        this.ycx.setFillType(Path.FillType.EVEN_ODD);
        this.ul.ycx(this.ycx);
        this.lt = true;
        return this.ycx;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // com.bytedance.adsdk.zb.ycx.ycx.sya
    public void ycx(List<sya> list, List<sya> list2) {
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < list.size(); i2++) {
            sya syaVar = list.get(i2);
            if (syaVar instanceof thx) {
                thx thxVar = (thx) syaVar;
                if (thxVar.zb() == com.bytedance.adsdk.zb.sya.zb.uh.ycx.SIMULTANEOUSLY) {
                    this.ul.ycx(thxVar);
                    thxVar.ycx(this);
                } else if (!(syaVar instanceof uh)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((uh) syaVar);
                }
            } else if (!(syaVar instanceof uh)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((uh) syaVar);
            }
        }
        this.lud.ycx((List<uh>) arrayList);
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx
    public void ycx() {
        zb();
    }
}
