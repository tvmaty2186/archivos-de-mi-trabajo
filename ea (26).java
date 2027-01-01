package com.bytedance.sdk.component.zb.ycx;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ea implements Cloneable {
    public long dj;
    public final com.bytedance.sdk.component.ul.ycx.zb fby;
    public long lt;
    public TimeUnit lud;
    public TimeUnit sya;
    public TimeUnit ul;
    public List<fby> ycx;
    public long zb;

    public ea(ycx ycxVar) {
        this.zb = ycxVar.sya;
        this.dj = ycxVar.lud;
        this.lt = ycxVar.ul;
        List<fby> list = ycxVar.ycx;
        this.sya = ycxVar.dj;
        this.lud = ycxVar.lt;
        this.ul = ycxVar.fby;
        this.ycx = list;
        this.fby = ycxVar.zb;
    }

    public ycx sya() {
        return new ycx(this);
    }

    public com.bytedance.sdk.component.ul.ycx.zb ycx() {
        return this.fby;
    }

    public abstract zb ycx(ok okVar);

    public abstract dj zb();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        public TimeUnit dj;
        public TimeUnit fby;
        public TimeUnit lt;
        public long lud;
        public long sya;
        public long ul;
        public final List<fby> ycx;
        com.bytedance.sdk.component.ul.ycx.zb zb;

        public ycx(ea eaVar) {
            this.ycx = new ArrayList();
            this.sya = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.dj = timeUnit;
            this.lud = 10000L;
            this.lt = timeUnit;
            this.ul = 10000L;
            this.fby = timeUnit;
            this.sya = eaVar.zb;
            this.dj = eaVar.sya;
            this.lud = eaVar.dj;
            this.lt = eaVar.lud;
            this.ul = eaVar.lt;
            this.fby = eaVar.ul;
        }

        public ycx sya(long j, TimeUnit timeUnit) {
            this.ul = j;
            this.fby = timeUnit;
            return this;
        }

        public ycx ycx(fby fbyVar) {
            this.ycx.add(fbyVar);
            return this;
        }

        public ycx zb(long j, TimeUnit timeUnit) {
            this.lud = j;
            this.lt = timeUnit;
            return this;
        }

        public ycx ycx(long j, TimeUnit timeUnit) {
            this.sya = j;
            this.dj = timeUnit;
            return this;
        }

        public ycx ycx(com.bytedance.sdk.component.ul.ycx.zb zbVar) {
            this.zb = zbVar;
            return this;
        }

        public ea ycx() {
            return com.bytedance.sdk.component.zb.ycx.ycx.ycx.ycx(this);
        }

        public ycx(String str) {
            this.ycx = new ArrayList();
            this.sya = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.dj = timeUnit;
            this.lud = 10000L;
            this.lt = timeUnit;
            this.ul = 10000L;
            this.fby = timeUnit;
        }

        public ycx() {
            this.ycx = new ArrayList();
            this.sya = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.dj = timeUnit;
            this.lud = 10000L;
            this.lt = timeUnit;
            this.ul = 10000L;
            this.fby = timeUnit;
        }
    }
}
