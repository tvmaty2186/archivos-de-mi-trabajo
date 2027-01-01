package com.bytedance.sdk.component.zb.ycx.zb;

import defpackage.zg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final class ul extends dj {
    final transient int[] fby;
    final transient byte[][] ul;

    public ul(ycx ycxVar, int i2) {
        super(null);
        jw.ycx(ycxVar.zb, 0L, i2);
        lud ludVar = ycxVar.ycx;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = ludVar.sya;
            int i7 = ludVar.zb;
            if (i6 == i7) {
                zg0.o("s.limit == s.pos");
                throw null;
            }
            i4 += i6 - i7;
            i5++;
            ludVar = ludVar.lt;
        }
        this.ul = new byte[i5][];
        this.fby = new int[i5 * 2];
        lud ludVar2 = ycxVar.ycx;
        int i8 = 0;
        while (i3 < i2) {
            byte[][] bArr = this.ul;
            bArr[i8] = ludVar2.ycx;
            int i9 = ludVar2.sya;
            int i10 = ludVar2.zb;
            int i11 = (i9 - i10) + i3;
            i3 = i11 > i2 ? i2 : i11;
            int[] iArr = this.fby;
            iArr[i8] = i3;
            iArr[bArr.length + i8] = i10;
            ludVar2.dj = true;
            i8++;
            ludVar2 = ludVar2.lt;
        }
    }

    private dj lud() {
        return new dj(dj());
    }

    private int zb(int i2) {
        int iBinarySearch = Arrays.binarySearch(this.fby, 0, this.ul.length, i2 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public byte[] dj() {
        int[] iArr = this.fby;
        byte[][] bArr = this.ul;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr2 = this.fby;
            int i4 = iArr2[length + i2];
            int i5 = iArr2[i2];
            System.arraycopy(this.ul[i2], i4, bArr2, i3, i5 - i3);
            i2++;
            i3 = i5;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dj) {
            dj djVar = (dj) obj;
            if (djVar.sya() == sya() && ycx(0, djVar, 0, sya())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public int hashCode() {
        int i2 = this.lud;
        if (i2 != 0) {
            return i2;
        }
        int length = this.ul.length;
        int i3 = 0;
        int i4 = 1;
        int i5 = 0;
        while (i3 < length) {
            byte[] bArr = this.ul[i3];
            int[] iArr = this.fby;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            int i8 = (i7 - i5) + i6;
            while (i6 < i8) {
                i4 = (i4 * 31) + bArr[i6];
                i6++;
            }
            i3++;
            i5 = i7;
        }
        this.lud = i4;
        return i4;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public int sya() {
        return this.fby[this.ul.length - 1];
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public String toString() {
        return lud().toString();
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public boolean ycx(int i2, byte[] bArr, int i3, int i4) {
        if (i2 < 0 || i2 > sya() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int iZb = zb(i2);
        while (i4 > 0) {
            int i5 = iZb == 0 ? 0 : this.fby[iZb - 1];
            int iMin = Math.min(i4, ((this.fby[iZb] - i5) + i5) - i2);
            int[] iArr = this.fby;
            byte[][] bArr2 = this.ul;
            if (!jw.ycx(bArr2[iZb], (i2 - i5) + iArr[bArr2.length + iZb], bArr, i3, iMin)) {
                return false;
            }
            i2 += iMin;
            i3 += iMin;
            i4 -= iMin;
            iZb++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public String zb() {
        return lud().zb();
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public dj ycx(int i2, int i3) {
        return lud().ycx(i2, i3);
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public byte ycx(int i2) {
        jw.ycx(this.fby[this.ul.length - 1], i2, 1L);
        int iZb = zb(i2);
        int i3 = iZb == 0 ? 0 : this.fby[iZb - 1];
        int[] iArr = this.fby;
        byte[][] bArr = this.ul;
        return bArr[iZb][(i2 - i3) + iArr[bArr.length + iZb]];
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public boolean ycx(int i2, dj djVar, int i3, int i4) {
        if (i2 < 0 || i2 > sya() - i4) {
            return false;
        }
        int iZb = zb(i2);
        while (i4 > 0) {
            int i5 = iZb == 0 ? 0 : this.fby[iZb - 1];
            int iMin = Math.min(i4, ((this.fby[iZb] - i5) + i5) - i2);
            int[] iArr = this.fby;
            byte[][] bArr = this.ul;
            if (!djVar.ycx(i3, bArr[iZb], (i2 - i5) + iArr[bArr.length + iZb], iMin)) {
                return false;
            }
            i2 += iMin;
            i3 += iMin;
            i4 -= iMin;
            iZb++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb.dj
    public String ycx() {
        return lud().ycx();
    }
}
