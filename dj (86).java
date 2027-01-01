package com.bytedance.sdk.component.lt.ycx.lt;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj {
    private boolean ea;
    private String fby;
    private final String lt;
    private final int lud;
    private boolean ok;
    private final boolean sya;
    private String ul;
    private final String ycx;
    private final String zb;
    private int dj = -1;
    private int jw = 0;
    private String jc = null;

    public dj(String str, String str2, boolean z, int i2, String str3) {
        this.ycx = str;
        this.zb = str2;
        this.sya = z;
        this.lud = i2;
        this.lt = str3;
    }

    public int dj() {
        return this.dj;
    }

    public boolean ea() {
        return this.dj == -1;
    }

    public int fby() {
        return this.jw;
    }

    public boolean jc() {
        return this.ea;
    }

    public String jw() {
        return this.fby;
    }

    public String lt() {
        return this.lt;
    }

    public int lud() {
        return this.lud;
    }

    public boolean ok() {
        return this.ok;
    }

    public void sya(String str) {
        this.jc = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.fby)) {
            this.fby = String.valueOf(this.jc);
            return;
        }
        this.fby += "," + this.jc;
    }

    public String ul() {
        return this.ul;
    }

    public Runnable ycx(String str, Map<String, String> map) {
        return ycx.ycx().ycx(this, str, map);
    }

    public void zb(int i2) {
        this.jw = i2;
        if (i2 == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.ul)) {
            this.ul = String.valueOf(this.jw);
            return;
        }
        this.ul += "," + this.jw;
    }

    public void ycx(int i2) {
        this.dj = i2;
    }

    public void ycx(String str) {
        this.ul = str;
    }

    public void ycx(boolean z) {
        this.ea = z;
    }

    public String ycx() {
        return this.ycx;
    }

    public String zb() {
        return this.zb;
    }

    public void zb(String str) {
        this.fby = str;
    }

    public void zb(boolean z) {
        this.ok = z;
    }

    public boolean sya() {
        return this.sya;
    }
}
