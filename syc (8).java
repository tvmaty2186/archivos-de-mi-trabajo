package com.bytedance.sdk.openadsdk.dj.lud.zb;

import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class syc {
    private com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya dj;
    private tn lud;
    private int sya;
    private long ycx;
    private String zb;

    public syc(long j, String str, int i2, com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, tn tnVar) {
        this.ycx = j;
        this.zb = str;
        this.sya = i2;
        this.dj = syaVar;
        this.lud = tnVar;
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya dj() {
        return this.dj;
    }

    public tn lud() {
        return this.lud;
    }

    public int sya() {
        return this.sya;
    }

    public long ycx() {
        return this.ycx;
    }

    public String zb() {
        return this.zb;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private boolean dj;
        private int ea;
        private int fby;
        private int jc;
        private int jw;
        private boolean lud;
        private int ok;
        private com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx xkz;
        private long ycx = 0;
        private long zb = 0;
        private long sya = 0;
        private long lt = 0;
        private boolean ul = false;
        private boolean ry = false;

        private void dy() {
            long j = this.sya;
            if (j > 0) {
                long j2 = this.ycx;
                if (j2 > j) {
                    long j3 = j2 % j;
                    this.ycx = j3;
                    if (j3 == 0) {
                        this.ycx = j;
                    }
                }
            }
        }

        public void dj(long j) {
            this.sya = j;
            dy();
        }

        public boolean ea() {
            return this.ry;
        }

        public int fby() {
            return this.jc;
        }

        public int jc() {
            return this.ok;
        }

        public int jw() {
            return this.ea;
        }

        public int lt() {
            return this.jw;
        }

        public int lud() {
            return this.fby;
        }

        public boolean ok() {
            return this.ul;
        }

        public com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ry() {
            return this.xkz;
        }

        public long sya() {
            return this.zb;
        }

        public boolean syc() {
            return this.lud;
        }

        public int ul() {
            long j = this.sya;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.ycx * 100) / j), 100);
        }

        public boolean xkz() {
            return this.dj;
        }

        public long ycx() {
            return this.lt;
        }

        public void zb(long j) {
            this.ycx = j;
            dy();
        }

        public void sya(long j) {
            this.zb = j;
        }

        public void ycx(long j) {
            this.lt = j;
        }

        public void sya(int i2) {
            this.jc = i2;
        }

        public void ycx(int i2) {
            this.fby = i2;
        }

        public void sya(boolean z) {
            this.lud = z;
        }

        public void ycx(boolean z) {
            this.ul = z;
        }

        public long dj() {
            return this.sya;
        }

        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ycxVar) {
            this.xkz = ycxVar;
        }

        public long zb() {
            return this.ycx;
        }

        public void dj(int i2) {
            this.ok = i2;
        }

        public void zb(int i2) {
            this.jw = i2;
        }

        public void zb(boolean z) {
            this.dj = z;
        }
    }
}
