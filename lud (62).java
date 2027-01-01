package com.bytedance.sdk.component.zb.ycx.zb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final class lud {
    boolean dj;
    lud lt;
    boolean lud;
    int sya;
    lud ul;
    final byte[] ycx;
    int zb;

    public lud() {
        this.ycx = new byte[8192];
        this.lud = true;
        this.dj = false;
    }

    public final lud ycx() {
        this.dj = true;
        return new lud(this.ycx, this.zb, this.sya, true, false);
    }

    public final lud zb() {
        lud ludVar = this.lt;
        lud ludVar2 = ludVar != this ? ludVar : null;
        lud ludVar3 = this.ul;
        if (ludVar3 != null) {
            ludVar3.lt = ludVar;
        }
        lud ludVar4 = this.lt;
        if (ludVar4 != null) {
            ludVar4.ul = ludVar3;
        }
        this.lt = null;
        this.ul = null;
        return ludVar2;
    }

    public lud(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        this.ycx = bArr;
        this.zb = i2;
        this.sya = i3;
        this.dj = z;
        this.lud = z2;
    }

    public final lud ycx(lud ludVar) {
        ludVar.ul = this;
        ludVar.lt = this.lt;
        this.lt.ul = ludVar;
        this.lt = ludVar;
        return ludVar;
    }
}
