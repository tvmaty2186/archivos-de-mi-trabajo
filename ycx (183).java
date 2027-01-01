package com.bytedance.sdk.component.lt.ycx.dj.ycx;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx implements com.bytedance.sdk.component.lt.ycx.dj.ycx {
    private byte dj;
    private int ea;
    private String fby;
    private String jc;
    private byte jw;
    private long lt;
    private long lud;
    private byte sya;
    private long ul;
    protected JSONObject ycx;
    private zb zb;

    public ycx(String str, JSONObject jSONObject) {
        this.fby = str;
        this.ycx = jSONObject;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public byte dj() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public long fby() {
        return this.lt;
    }

    public String jc() {
        return this.jc;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public int jw() {
        return this.ea;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public synchronized JSONObject lt() {
        zb zbVar;
        try {
            if (this.ycx == null && (zbVar = this.zb) != null) {
                this.ycx = zbVar.ycx(jc());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.ycx;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public byte lud() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public String sya() {
        return this.fby;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public long ul() {
        return this.lud;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public zb ycx() {
        return this.zb;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public byte zb() {
        return this.jw;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public void sya(long j) {
        this.ul = j;
    }

    public void ycx(byte b) {
        this.jw = b;
    }

    public void zb(byte b) {
        this.sya = b;
    }

    public void sya(byte b) {
        this.dj = b;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public void ycx(long j) {
        this.lud = j;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx
    public void zb(long j) {
        this.lt = j;
    }

    public void ycx(int i2) {
        this.ea = i2;
    }

    public ycx(String str, zb zbVar) {
        this.fby = str;
        this.zb = zbVar;
    }

    private ycx() {
    }
}
