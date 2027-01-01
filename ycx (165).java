package com.bytedance.sdk.component.sya.ycx;

import android.os.SystemClock;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    long dj;
    long fby;
    long lt;
    long lud;
    long sya;
    long ul;
    long ycx = SystemClock.elapsedRealtime();
    long zb;

    public long dj() {
        return this.ycx;
    }

    public void ea() {
        this.ul = SystemClock.elapsedRealtime();
    }

    public long fby() {
        return this.dj;
    }

    public long jc() {
        return this.ul;
    }

    public long jw() {
        return this.lud;
    }

    public long lt() {
        return this.lt;
    }

    public void lud() {
        this.lt = SystemClock.elapsedRealtime();
    }

    public long ok() {
        return this.fby;
    }

    public void ry() {
        this.fby = SystemClock.elapsedRealtime();
    }

    public void sya() {
        this.lud = SystemClock.elapsedRealtime();
    }

    public void syc() {
        this.zb = SystemClock.elapsedRealtime();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RequestHttpTime{requestBuildTs=");
        sb.append(this.ycx);
        sb.append(", asyncCallExecTs=");
        sb.append(this.zb);
        sb.append(", requestStartExecTs=");
        sb.append(this.sya);
        sb.append(", requestConnectStartTs=");
        sb.append(this.dj);
        sb.append(", requestConnectFinishTs=");
        sb.append(this.lud);
        sb.append(", reqCallServerStartTs=");
        sb.append(this.ul);
        sb.append(", reqCallServerFinishTs=");
        return js1.j(sb, this.fby, '}');
    }

    public long ul() {
        return this.sya;
    }

    public long xkz() {
        return this.zb;
    }

    public void ycx() {
        this.sya = SystemClock.elapsedRealtime();
    }

    public void zb() {
        this.dj = SystemClock.elapsedRealtime();
    }
}
