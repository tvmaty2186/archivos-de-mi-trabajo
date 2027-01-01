package com.bytedance.sdk.openadsdk.core.ry.lt;

import com.bytedance.adsdk.ugeno.core.pmi;
import com.bytedance.sdk.component.adexpress.zb.ry;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends ry {
    private float dj;
    private boolean lud;
    private float sya;
    private JSONObject ycx;
    private pmi zb;

    public ycx(C0109ycx c0109ycx) {
        super(c0109ycx);
        this.ycx = c0109ycx.ycx;
        this.zb = c0109ycx.zb;
        this.sya = c0109ycx.sya;
        this.dj = c0109ycx.dj;
        this.lud = c0109ycx.lud;
    }

    public float aeu() {
        return this.dj;
    }

    public boolean kgy() {
        return this.lud;
    }

    public float rmf() {
        return this.sya;
    }

    public pmi rmy() {
        return this.zb;
    }

    public JSONObject xz() {
        return this.ycx;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ry.lt.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0109ycx extends ry.ycx {
        private float dj;
        private boolean lud;
        private float sya;
        private JSONObject ycx;
        private pmi zb;

        public C0109ycx ul(boolean z) {
            this.lud = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.zb.ry.ycx
        /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
        public ycx ycx() {
            return new ycx(this);
        }

        public C0109ycx ycx(JSONObject jSONObject) {
            this.ycx = jSONObject;
            return this;
        }

        public C0109ycx zb(float f) {
            this.dj = f;
            return this;
        }

        public C0109ycx ycx(pmi pmiVar) {
            this.zb = pmiVar;
            return this;
        }

        public C0109ycx ycx(float f) {
            this.sya = f;
            return this;
        }
    }
}
