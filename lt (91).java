package com.bytedance.adsdk.ugeno.ycx;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt {
    private com.bytedance.adsdk.ugeno.zb.sya dj;
    private Context sya;
    private List<sya> ycx;
    private List<ycx> zb;

    public lt(Context context, com.bytedance.adsdk.ugeno.zb.sya syaVar, List<sya> list) {
        this.dj = syaVar;
        this.sya = context;
        this.ycx = list;
        dj();
    }

    private void dj() {
        this.zb = new ArrayList();
        List<sya> list = this.ycx;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < this.ycx.size(); i2++) {
            sya syaVar = this.ycx.get(i2);
            if (syaVar != null) {
                this.zb.add(new ycx(this.sya, this.dj, syaVar));
            }
        }
    }

    public void sya() {
        List<ycx> list = this.zb;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ycx ycxVar : this.zb) {
            if (ycxVar != null) {
                ycxVar.sya();
            }
        }
    }

    public ycx ycx(String str) {
        List<ycx> list = this.zb;
        if (list != null && !list.isEmpty()) {
            for (ycx ycxVar : this.zb) {
                if (ycxVar != null && TextUtils.equals(ycxVar.lud(), str)) {
                    return ycxVar;
                }
            }
        }
        return null;
    }

    public void zb() {
        List<ycx> list = this.zb;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ycx ycxVar : this.zb) {
            if (ycxVar != null) {
                ycxVar.ycx();
            }
        }
    }

    public void zb(Canvas canvas) {
        List<ycx> list = this.zb;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ycx ycxVar : this.zb) {
            if (ycxVar != null) {
                ycxVar.zb(canvas);
            }
        }
    }

    public void ycx(Canvas canvas) {
        List<ycx> list = this.zb;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ycx ycxVar : this.zb) {
            if (ycxVar != null) {
                ycxVar.ycx(canvas);
            }
        }
    }

    public void ycx(int i2, int i3) {
        List<ycx> list = this.zb;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ycx ycxVar : this.zb) {
            if (ycxVar != null) {
                ycxVar.ycx(i2, i3);
            }
        }
    }

    public void ycx() {
        List<ycx> list = this.zb;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ycx ycxVar : this.zb) {
            if (ycxVar != null) {
                ycxVar.dj();
            }
        }
    }
}
