package com.bytedance.sdk.component.ycx;

import android.text.TextUtils;
import defpackage.dv9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class xkz {
    public final String dj;
    public final String fby;
    public final String lt;
    public final String lud;
    public final String sya;
    public final String ul;
    public final int ycx;
    public final String zb;

    private xkz(ycx ycxVar) {
        this.zb = ycxVar.ycx;
        this.sya = ycxVar.zb;
        this.dj = ycxVar.sya;
        this.lud = ycxVar.dj;
        this.lt = ycxVar.lud;
        this.ul = ycxVar.lt;
        this.ycx = 1;
        this.fby = ycxVar.ul;
    }

    public static boolean ycx(xkz xkzVar) {
        return xkzVar == null || xkzVar.ycx != 1 || TextUtils.isEmpty(xkzVar.dj) || TextUtils.isEmpty(xkzVar.lud);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("methodName: ");
        sb.append(this.dj);
        sb.append(", params: ");
        sb.append(this.lud);
        sb.append(", callbackId: ");
        sb.append(this.lt);
        sb.append(", type: ");
        sb.append(this.sya);
        sb.append(", version: ");
        return dv9.l(sb, this.zb, ", ");
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        private String dj;
        private String lt;
        private String lud;
        private String sya;
        private String ul;
        private String ycx;
        private String zb;

        public xkz ycx() {
            return new xkz(this);
        }

        public ycx dj(String str) {
            this.dj = str;
            return this;
        }

        public ycx lt(String str) {
            this.lt = str;
            return this;
        }

        public ycx lud(String str) {
            this.lud = str;
            return this;
        }

        public ycx sya(String str) {
            this.sya = str;
            return this;
        }

        public ycx ul(String str) {
            this.ul = str;
            return this;
        }

        public ycx zb(String str) {
            this.zb = str;
            return this;
        }

        private ycx() {
        }

        public ycx ycx(String str) {
            this.ycx = str;
            return this;
        }
    }

    public static xkz ycx(String str, int i2) {
        return new xkz(str, i2);
    }

    public static ycx ycx() {
        return new ycx();
    }

    private xkz(String str, int i2) {
        this.zb = null;
        this.sya = null;
        this.dj = null;
        this.lud = null;
        this.lt = str;
        this.ul = null;
        this.ycx = i2;
        this.fby = null;
    }
}
