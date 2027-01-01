package com.bytedance.sdk.component.adexpress.zb;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok implements jc.ycx {
    private AtomicBoolean dj = new AtomicBoolean(false);
    private jw sya;
    syc ycx;

    @NonNull
    private List<jc> zb;

    public ok(List<jc> list, jw jwVar) {
        this.zb = list;
        this.sya = jwVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc.ycx
    public boolean sya() {
        return this.dj.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc.ycx
    public void ycx(jc jcVar) {
        int iIndexOf = this.zb.indexOf(jcVar);
        if (iIndexOf < 0) {
            return;
        }
        do {
            iIndexOf++;
            if (iIndexOf >= this.zb.size()) {
                return;
            }
        } while (!this.zb.get(iIndexOf).ycx(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc.ycx
    public boolean zb(jc jcVar) {
        int iIndexOf = this.zb.indexOf(jcVar);
        return iIndexOf < this.zb.size() - 1 && iIndexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc.ycx
    public syc zb() {
        return this.ycx;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc.ycx
    public void ycx() {
        this.sya.dj();
        Iterator<jc> it = this.zb.iterator();
        while (it.hasNext() && !it.next().ycx(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc.ycx
    public void ycx(syc sycVar) {
        this.ycx = sycVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc.ycx
    public void ycx(boolean z) {
        this.dj.getAndSet(z);
    }
}
