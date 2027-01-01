package com.bytedance.sdk.openadsdk.dy.ycx;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    float dj;
    float dy;
    float ea;
    float fby;
    int jc;
    float jw;
    int lt;
    float lud;
    float ok;
    float ry;
    float sya;
    String syc;
    float ul;
    int wie;
    int xkz;
    String ycx;
    int zb;
    int pmi = -1;
    String uh = "";

    public int dj() {
        return this.zb;
    }

    public int dy() {
        return this.xkz;
    }

    public float ea() {
        return this.jw;
    }

    public int fby() {
        return this.lt;
    }

    public float jc() {
        return this.fby;
    }

    public float jw() {
        return this.ul;
    }

    public float lt() {
        return this.dj;
    }

    public float lud() {
        return this.sya;
    }

    public int ok() {
        return this.jc;
    }

    public float pmi() {
        return this.dy;
    }

    public float ry() {
        return this.ea;
    }

    public String sya() {
        return this.ycx;
    }

    public BigDecimal syc() {
        return new BigDecimal(this.ry).setScale(3, RoundingMode.HALF_UP);
    }

    public int uh() {
        return this.wie;
    }

    public float ul() {
        return this.lud;
    }

    public String wie() {
        return this.syc;
    }

    public float xkz() {
        return this.ok;
    }

    public int ycx() {
        return this.pmi;
    }

    public String zb() {
        return this.uh;
    }

    public void dj(float f) {
        this.ul = f;
    }

    public void fby(float f) {
        this.ok = f;
    }

    public void jc(float f) {
        this.dy = f;
    }

    public void jw(float f) {
        this.ry = f;
    }

    public void lt(float f) {
        this.jw = f;
    }

    public void lud(float f) {
        this.fby = f;
    }

    public void sya(float f) {
        this.lud = f;
    }

    public void ul(float f) {
        this.ea = f;
    }

    public void ycx(int i2) {
        this.pmi = i2;
    }

    public void zb(String str) {
        this.ycx = str;
    }

    public void dj(int i2) {
        this.jc = i2;
    }

    public void lt(int i2) {
        this.wie = i2;
    }

    public void lud(int i2) {
        this.xkz = i2;
    }

    public void sya(int i2) {
        this.lt = i2;
    }

    public void ycx(String str) {
        this.uh = str;
    }

    public void zb(int i2) {
        this.zb = i2;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.dy.ycx.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0135ycx {
        ycx ycx = new ycx();

        public C0135ycx dj(float f) {
            this.ycx.dj(f);
            return this;
        }

        public C0135ycx fby(float f) {
            this.ycx.fby(f);
            return this;
        }

        public C0135ycx jc(float f) {
            this.ycx.jc(f);
            return this;
        }

        public C0135ycx jw(float f) {
            this.ycx.jw(f);
            return this;
        }

        public C0135ycx lt(float f) {
            this.ycx.lt(f);
            return this;
        }

        public C0135ycx lud(float f) {
            this.ycx.lud(f);
            return this;
        }

        public C0135ycx sya(float f) {
            this.ycx.sya(f);
            return this;
        }

        public C0135ycx ul(float f) {
            this.ycx.ul(f);
            return this;
        }

        public C0135ycx ycx(String str) {
            this.ycx.zb(str);
            return this;
        }

        public C0135ycx zb(float f) {
            this.ycx.zb(f);
            return this;
        }

        public C0135ycx sya(int i2) {
            this.ycx.lt(i2);
            return this;
        }

        public C0135ycx ycx(int i2) {
            this.ycx.zb(i2);
            return this;
        }

        public C0135ycx zb(int i2) {
            this.ycx.lud(i2);
            return this;
        }

        public C0135ycx ycx(float f) {
            this.ycx.ycx(f);
            return this;
        }

        public C0135ycx zb(String str) {
            this.ycx.sya(str);
            return this;
        }

        public ycx ycx() {
            return this.ycx;
        }
    }

    public void sya(String str) {
        this.syc = str;
    }

    public void ycx(float f) {
        this.sya = f;
    }

    public void zb(float f) {
        this.dj = f;
    }
}
