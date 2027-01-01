package com.bytedance.sdk.component.lud.zb.sya;

import android.content.Context;
import com.bytedance.sdk.component.lud.htf;
import com.bytedance.sdk.component.lud.ok;
import com.bytedance.sdk.component.lud.pmi;
import com.bytedance.sdk.component.lud.ry;
import com.bytedance.sdk.component.lud.thx;
import com.bytedance.sdk.component.lud.wie;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud implements ry {
    private wie dj;
    private htf fby;
    private boolean jc;
    private thx jw;
    private com.bytedance.sdk.component.lud.sya lt;
    private pmi lud;
    private com.bytedance.sdk.component.lud.dj sya;
    private com.bytedance.sdk.component.lud.zb ul;
    private ok ycx;
    private ExecutorService zb;

    private lud(ycx ycxVar) {
        this.ycx = ycxVar.ycx;
        this.zb = ycxVar.zb;
        this.sya = ycxVar.sya;
        this.dj = ycxVar.dj;
        this.lud = ycxVar.lud;
        this.lt = ycxVar.lt;
        this.ul = ycxVar.ul;
        this.fby = ycxVar.fby;
        this.jw = ycxVar.jw;
        this.jc = ycxVar.jc;
    }

    public static lud ycx(Context context) {
        return new ycx().ycx();
    }

    @Override // com.bytedance.sdk.component.lud.ry
    public com.bytedance.sdk.component.lud.sya dj() {
        return this.lt;
    }

    @Override // com.bytedance.sdk.component.lud.ry
    public thx lt() {
        return this.jw;
    }

    @Override // com.bytedance.sdk.component.lud.ry
    public com.bytedance.sdk.component.lud.zb lud() {
        return this.ul;
    }

    @Override // com.bytedance.sdk.component.lud.ry
    public com.bytedance.sdk.component.lud.dj sya() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.component.lud.ry
    public boolean ul() {
        return this.jc;
    }

    @Override // com.bytedance.sdk.component.lud.ry
    public htf zb() {
        return this.fby;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private wie dj;
        private htf fby;
        private boolean jc;
        private thx jw;
        private com.bytedance.sdk.component.lud.sya lt;
        private pmi lud;
        private com.bytedance.sdk.component.lud.dj sya;
        private com.bytedance.sdk.component.lud.zb ul;
        private ok ycx;
        private ExecutorService zb;

        public lud ycx() {
            return new lud(this);
        }

        public ycx ycx(com.bytedance.sdk.component.lud.zb zbVar) {
            this.ul = zbVar;
            return this;
        }

        public ycx ycx(boolean z) {
            this.jc = z;
            return this;
        }

        public ycx ycx(thx thxVar) {
            this.jw = thxVar;
            return this;
        }

        public ycx ycx(htf htfVar) {
            this.fby = htfVar;
            return this;
        }

        public ycx ycx(com.bytedance.sdk.component.lud.dj djVar) {
            this.sya = djVar;
            return this;
        }
    }

    @Override // com.bytedance.sdk.component.lud.ry
    public ExecutorService ycx() {
        return this.zb;
    }
}
