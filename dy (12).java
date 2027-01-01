package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dy implements com.bytedance.sdk.component.adexpress.sya {
    public final float dj;
    public String dy;
    public final boolean ea;
    public int fby;
    public SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> jc;
    public JSONObject jw;
    public final long lt;
    public final long lud;
    public int ok;
    public JSONObject ry;
    public final float sya;
    public int syc;
    public final String ul;
    public int wie;
    public boolean xkz;
    public final float ycx;
    public final float zb;

    private dy(@NonNull ycx ycxVar) {
        this.xkz = false;
        this.ycx = ycxVar.ul;
        this.zb = ycxVar.lt;
        this.sya = ycxVar.lud;
        this.dj = ycxVar.dj;
        this.lud = ycxVar.sya;
        this.lt = ycxVar.zb;
        this.ul = ycxVar.jw;
        this.jc = ycxVar.ycx;
        this.ea = ycxVar.wie;
        this.fby = ycxVar.jc;
        this.jw = ycxVar.ea;
        this.ok = ycxVar.ok;
        this.ry = ycxVar.ry;
        this.xkz = ycxVar.xkz;
        this.syc = ycxVar.fby;
        this.dy = ycxVar.syc;
        this.wie = ycxVar.dy;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private float dj;
        private int dy;
        private JSONObject ea;
        private int fby;
        private int jc;
        private String jw;
        private float lt;
        private float lud;
        private int ok;
        private JSONObject ry;
        private long sya;
        private String syc;
        private float ul;
        private boolean wie;
        private boolean xkz = false;
        protected SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> ycx = new SparseArray<>();
        private long zb;

        public dy ycx() {
            return new dy(this);
        }

        public ycx dj(float f) {
            this.ul = f;
            return this;
        }

        public ycx sya(int i2) {
            this.fby = i2;
            return this;
        }

        public ycx zb(int i2) {
            this.jc = i2;
            return this;
        }

        public ycx dj(int i2) {
            this.dy = i2;
            return this;
        }

        public ycx sya(float f) {
            this.lt = f;
            return this;
        }

        public ycx zb(long j) {
            this.sya = j;
            return this;
        }

        public ycx zb(float f) {
            this.lud = f;
            return this;
        }

        public ycx zb(JSONObject jSONObject) {
            this.ry = jSONObject;
            return this;
        }

        public ycx ycx(int i2) {
            this.ok = i2;
            return this;
        }

        public ycx zb(boolean z) {
            this.xkz = z;
            return this;
        }

        public ycx ycx(JSONObject jSONObject) {
            this.ea = jSONObject;
            return this;
        }

        public ycx zb(String str) {
            this.syc = str;
            return this;
        }

        public ycx ycx(boolean z) {
            this.wie = z;
            return this;
        }

        public ycx ycx(long j) {
            this.zb = j;
            return this;
        }

        public ycx ycx(float f) {
            this.dj = f;
            return this;
        }

        public ycx ycx(String str) {
            this.jw = str;
            return this;
        }

        public ycx ycx(SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray) {
            this.ycx = sparseArray;
            return this;
        }
    }
}
