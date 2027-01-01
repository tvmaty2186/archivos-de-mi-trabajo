package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.dwi;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class aeu {
    private int ea;
    private long fby;
    private long jc;
    private long jw;
    private long lt;
    private long lud;
    private long ok;
    private int ry;
    private long ul;
    public boolean ycx;
    public long zb;
    private dwi sya = dwi.sya();
    private dwi dj = dwi.sya();

    public long dj() {
        return this.ul;
    }

    public int fby() {
        return this.ea;
    }

    public synchronized int jc() {
        return this.ry;
    }

    public long jw() {
        return this.ok;
    }

    public long lt() {
        return this.jw;
    }

    public long lud() {
        return this.fby;
    }

    public long sya() {
        return this.lt;
    }

    public long ul() {
        return this.jc;
    }

    public void ycx(dwi dwiVar, dwi dwiVar2, int i2, dwi dwiVar3) {
        this.lud = dwiVar.ycx(this.sya);
        this.lt = dwiVar2.ycx(dwiVar);
        this.ul = i2;
        this.fby = dwiVar3.ycx(dwiVar2);
    }

    public void zb(dwi dwiVar) {
        this.dj = dwiVar;
        this.jw = dwiVar.ycx(this.sya);
    }

    public long zb() {
        return this.lud;
    }

    public void zb(long j) {
        this.ok = j;
    }

    public synchronized void zb(int i2) {
        this.ry = i2;
    }

    public void ycx(dwi dwiVar) {
        this.sya = dwiVar;
    }

    public dwi ycx() {
        return this.sya;
    }

    public void ycx(long j) {
        this.jc = j;
    }

    public void ycx(int i2) {
        this.ea = i2;
    }
}
