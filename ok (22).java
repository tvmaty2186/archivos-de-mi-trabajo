package com.bytedance.sdk.component.zb.ycx;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ok {
    private List<String> sya;
    public ea ycx;
    private long dj = 30000;
    public com.bytedance.sdk.component.sya.ycx.ycx zb = new com.bytedance.sdk.component.sya.ycx.ycx();

    public abstract ul dj();

    public ycx ea() {
        return new ycx(this);
    }

    public abstract String fby();

    public ry jc() {
        return null;
    }

    public abstract int jw();

    public abstract Map<String, List<String>> lt();

    public abstract String lud();

    public abstract Object sya();

    public abstract com.bytedance.sdk.component.zb.ycx.ycx ul();

    public List<String> ycx() {
        return this.sya;
    }

    public long zb() {
        return this.dj;
    }

    public void ycx(ea eaVar) {
        this.ycx = eaVar;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        String dj;
        String fby;
        private long jc;
        private List<String> jw;
        ry lt;
        Object lud;
        ul sya;
        int ul;
        com.bytedance.sdk.component.zb.ycx.ycx ycx;
        Map<String, List<String>> zb;

        public ycx(ok okVar) {
            this.jc = 30000L;
            this.sya = okVar.dj();
            this.dj = okVar.lud();
            this.zb = okVar.lt();
            this.lud = okVar.sya();
            this.lt = okVar.jc();
            this.ycx = okVar.ul();
            this.ul = okVar.jw();
            this.fby = okVar.fby();
            this.jw = okVar.ycx();
            this.jc = okVar.zb();
        }

        public ycx ycx() {
            return ycx("GET", (ry) null);
        }

        public ycx zb(String str, String str2) {
            if (!this.zb.containsKey(str)) {
                this.zb.put(str, new ArrayList());
            }
            this.zb.get(str).add(str2);
            return this;
        }

        public ycx ycx(com.bytedance.sdk.component.zb.ycx.ycx ycxVar) {
            this.ycx = ycxVar;
            return this;
        }

        public ycx ycx(String str) {
            this.fby = str;
            return this;
        }

        public ycx ycx(int i2) {
            this.ul = i2;
            return this;
        }

        public ycx ycx(Object obj) {
            this.lud = obj;
            return this;
        }

        public ycx ycx(ul ulVar) {
            this.sya = ulVar;
            return this;
        }

        public ycx ycx(String str, String str2) {
            return zb(str, str2);
        }

        private ycx ycx(String str, ry ryVar) {
            this.dj = str;
            this.lt = ryVar;
            return this;
        }

        public ycx ycx(ry ryVar) {
            return ycx("POST", ryVar);
        }

        public ycx ycx(List<String> list) {
            this.jw = list;
            return this;
        }

        public ycx ycx(long j) {
            this.jc = j;
            return this;
        }

        public ycx zb(String str) {
            return ycx(ul.sya(str));
        }

        public ok zb() {
            return new ok() { // from class: com.bytedance.sdk.component.zb.ycx.ok.ycx.1
                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public ul dj() {
                    return ycx.this.sya;
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public String fby() {
                    return ycx.this.fby;
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public ry jc() {
                    return ycx.this.lt;
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public int jw() {
                    return ycx.this.ul;
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public Map lt() {
                    return ycx.this.zb;
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public String lud() {
                    return ycx.this.dj;
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public Object sya() {
                    return ycx.this.lud;
                }

                public String toString() {
                    return "";
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public com.bytedance.sdk.component.zb.ycx.ycx ul() {
                    return ycx.this.ycx;
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public List<String> ycx() {
                    return ycx.this.jw;
                }

                @Override // com.bytedance.sdk.component.zb.ycx.ok
                public long zb() {
                    return ycx.this.jc;
                }
            };
        }

        public ycx() {
            this.jc = 30000L;
            this.zb = new HashMap();
        }
    }
}
