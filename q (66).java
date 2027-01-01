package com.mbridge.msdk.thrid.okio;

import defpackage.zg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class q extends f {
    final transient byte[][] f;
    final transient int[] g;

    public q(c cVar, int i2) {
        super(null);
        u.a(cVar.b, 0L, i2);
        o oVar = cVar.a;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = oVar.c;
            int i7 = oVar.b;
            if (i6 == i7) {
                zg0.o("s.limit == s.pos");
                throw null;
            }
            i4 += i6 - i7;
            i5++;
            oVar = oVar.f;
        }
        this.f = new byte[i5][];
        this.g = new int[i5 * 2];
        o oVar2 = cVar.a;
        int i8 = 0;
        while (i3 < i2) {
            byte[][] bArr = this.f;
            bArr[i8] = oVar2.a;
            int i9 = oVar2.c;
            int i10 = oVar2.b;
            int i11 = (i9 - i10) + i3;
            i3 = i11 > i2 ? i2 : i11;
            int[] iArr = this.g;
            iArr[i8] = i3;
            iArr[bArr.length + i8] = i10;
            oVar2.d = true;
            i8++;
            oVar2 = oVar2.f;
        }
    }

    private int b(int i2) {
        int iBinarySearch = Arrays.binarySearch(this.g, 0, this.f.length, i2 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private f n() {
        return new f(l());
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean a(int i2, byte[] bArr, int i3, int i4) {
        if (i2 < 0 || i2 > j() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int iB = b(i2);
        while (i4 > 0) {
            int i5 = iB == 0 ? 0 : this.g[iB - 1];
            int iMin = Math.min(i4, ((this.g[iB] - i5) + i5) - i2);
            int[] iArr = this.g;
            byte[][] bArr2 = this.f;
            if (!u.a(bArr2[iB], (i2 - i5) + iArr[bArr2.length + iB], bArr, i3, iMin)) {
                return false;
            }
            i2 += iMin;
            i3 += iMin;
            i4 -= iMin;
            iB++;
        }
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String d() {
        return n().d();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.j() == j() && a(0, fVar, 0, j())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String g() {
        return n().g();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f h() {
        return n().h();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public int hashCode() {
        int i2 = this.b;
        if (i2 != 0) {
            return i2;
        }
        int length = this.f.length;
        int i3 = 0;
        int i4 = 1;
        int i5 = 0;
        while (i3 < length) {
            byte[] bArr = this.f[i3];
            int[] iArr = this.g;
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
        this.b = i4;
        return i4;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f i() {
        return n().i();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public int j() {
        return this.g[this.f.length - 1];
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f k() {
        return n().k();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public byte[] l() {
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr2 = this.g;
            int i4 = iArr2[length + i2];
            int i5 = iArr2[i2];
            System.arraycopy(this.f[i2], i4, bArr2, i3, i5 - i3);
            i2++;
            i3 = i5;
        }
        return bArr2;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String m() {
        return n().m();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String toString() {
        return n().toString();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public byte a(int i2) {
        u.a(this.g[this.f.length - 1], i2, 1L);
        int iB = b(i2);
        int i3 = iB == 0 ? 0 : this.g[iB - 1];
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        return bArr[iB][(i2 - i3) + iArr[bArr.length + iB]];
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public void a(c cVar) {
        int length = this.f.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr = this.g;
            int i4 = iArr[length + i2];
            int i5 = iArr[i2];
            o oVar = new o(this.f[i2], i4, (i4 + i5) - i3, true, false);
            o oVar2 = cVar.a;
            if (oVar2 == null) {
                oVar.g = oVar;
                oVar.f = oVar;
                cVar.a = oVar;
            } else {
                oVar2.g.a(oVar);
            }
            i2++;
            i3 = i5;
        }
        cVar.b += (long) i3;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean a(int i2, f fVar, int i3, int i4) {
        if (i2 < 0 || i2 > j() - i4) {
            return false;
        }
        int iB = b(i2);
        while (i4 > 0) {
            int i5 = iB == 0 ? 0 : this.g[iB - 1];
            int iMin = Math.min(i4, ((this.g[iB] - i5) + i5) - i2);
            int[] iArr = this.g;
            byte[][] bArr = this.f;
            if (!fVar.a(i3, bArr[iB], (i2 - i5) + iArr[bArr.length + iB], iMin)) {
                return false;
            }
            i2 += iMin;
            i3 += iMin;
            i4 -= iMin;
            iB++;
        }
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f a(int i2, int i3) {
        return n().a(i2, i3);
    }
}
