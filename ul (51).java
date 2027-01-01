package com.bytedance.sdk.component.lt.ycx;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul {
    private static volatile com.bytedance.sdk.component.lt.ycx.lud.ycx jw;
    private static ul ok;
    private volatile com.bytedance.sdk.component.lt.ycx.dj.zb.ycx dj;
    private volatile Map<Integer, com.bytedance.sdk.component.lt.ycx.zb.sya> ea;
    private volatile lud fby;
    private volatile com.bytedance.sdk.component.lt.ycx.zb.sya jc;
    private volatile com.bytedance.sdk.component.lt.ycx.dj.zb.ycx lt;
    private volatile com.bytedance.sdk.component.lt.ycx.dj.zb.ycx lud;
    private final AtomicBoolean ry = new AtomicBoolean(false);
    private volatile com.bytedance.sdk.component.lt.ycx.dj.zb.ycx sya;
    private volatile com.bytedance.sdk.component.lt.ycx.ycx.lud ul;
    private long xkz;
    private volatile Context ycx;
    private volatile com.bytedance.sdk.component.lt.ycx.dj.zb.ycx zb;

    private ul() {
    }

    public static com.bytedance.sdk.component.lt.ycx.lud.ycx dj() {
        if (jw == null) {
            synchronized (ul.class) {
                try {
                    if (jw == null) {
                        jw = new com.bytedance.sdk.component.lt.ycx.lud.zb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return jw;
    }

    public static synchronized ul lt() {
        try {
            if (ok == null) {
                ok = new ul();
            }
        } catch (Throwable th) {
            throw th;
        }
        return ok;
    }

    public long dy() {
        return this.xkz * 86400000;
    }

    public com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ea() {
        return this.zb;
    }

    public void fby() {
        com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.zb();
    }

    public void jc() {
        com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.sya();
    }

    public com.bytedance.sdk.component.lt.ycx.dj.zb.ycx jw() {
        return this.lt;
    }

    public Context lud() {
        return this.ycx;
    }

    public com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ok() {
        return this.sya;
    }

    public com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ry() {
        return this.dj;
    }

    public com.bytedance.sdk.component.lt.ycx.ycx.lud sya() {
        return this.ul;
    }

    public lud syc() {
        return this.fby;
    }

    public com.bytedance.sdk.component.lt.ycx.zb.sya ul() {
        return this.jc;
    }

    public com.bytedance.sdk.component.lt.ycx.dj.zb.ycx xkz() {
        return this.lud;
    }

    public void ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar) {
        if (ycxVar == null) {
            return;
        }
        ycxVar.ycx(System.currentTimeMillis());
        com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.ycx(ycxVar, ycxVar.dj());
    }

    public Map<Integer, com.bytedance.sdk.component.lt.ycx.zb.sya> zb() {
        return this.ea;
    }

    public void lud(com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        this.lud = ycxVar;
    }

    public void sya(com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        this.sya = ycxVar;
    }

    public void zb(com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        this.zb = ycxVar;
    }

    public void ycx(boolean z) {
        this.ry.set(z);
    }

    public void ycx(com.bytedance.sdk.component.lt.ycx.ycx.lud ludVar) {
        this.ul = ludVar;
    }

    public void ycx(Context context) {
        this.ycx = context;
    }

    public void ycx(com.bytedance.sdk.component.lt.ycx.zb.sya syaVar) {
        this.jc = syaVar;
    }

    public void ycx(com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        this.lt = ycxVar;
    }

    public boolean ycx() {
        return this.ry.get();
    }

    public void ycx(String str, boolean z) {
        com.bytedance.sdk.component.lt.ycx.lt.ycx.ycx().ycx(str, z);
    }

    public void ycx(String str, List<String> list, boolean z, Map<String, String> map, int i2, String str2) {
        com.bytedance.sdk.component.lt.ycx.lt.ycx.ycx().ycx(str, list, z, map, i2, str2);
    }

    public void dj(com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        this.dj = ycxVar;
    }

    public void ycx(lud ludVar) {
        this.fby = ludVar;
    }

    public void ycx(long j) {
        this.xkz = j;
    }
}
