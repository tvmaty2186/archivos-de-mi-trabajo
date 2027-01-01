package com.bytedance.ycx;

import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ycx<D> {
    private int dj;
    private int lt;
    private D lud;
    private InterfaceC0155ycx<D> sya;
    private final long ycx = System.currentTimeMillis();
    private final String zb;

    /* JADX INFO: renamed from: com.bytedance.ycx.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0155ycx<T> {
        T ycx();
    }

    public ycx(String str, InterfaceC0155ycx<D> interfaceC0155ycx) {
        this.zb = str;
        this.sya = interfaceC0155ycx;
    }

    public abstract byte[] dj();

    public String lt() {
        return this.zb;
    }

    public int lud() {
        return this.lt;
    }

    public D sya() {
        InterfaceC0155ycx<D> interfaceC0155ycx;
        if (this.lud == null && (interfaceC0155ycx = this.sya) != null) {
            this.lud = interfaceC0155ycx.ycx();
        }
        return this.lud;
    }

    public String toString() {
        if (!com.bytedance.ycx.ycx.dj.ycx) {
            return super.toString();
        }
        StringBuilder sb = new StringBuilder("AppEvent{, createTime=");
        sb.append(this.ycx);
        sb.append(", id=");
        sb.append(this.zb);
        sb.append(", uploadRetryCount=");
        return v10.g(sb, this.lt, '}');
    }

    public abstract int ul();

    public long ycx() {
        return this.ycx;
    }

    public int zb() {
        return this.dj;
    }

    public void ycx(int i2) {
        this.dj = i2;
    }

    public void zb(int i2) {
        this.lt = i2;
    }

    public ycx(String str, D d) {
        this.zb = str;
        this.lud = d;
    }
}
