package com.bytedance.sdk.component.zb.ycx.zb;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.js1;
import defpackage.yz0;
import defpackage.zg0;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj implements Serializable, Comparable<dj> {
    final byte[] dj;
    transient String lt;
    transient int lud;
    static final char[] ycx = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset zb = Charset.forName(C.UTF8_NAME);
    public static final dj sya = ycx(new byte[0]);

    public dj(byte[] bArr) {
        this.dj = bArr;
    }

    public byte[] dj() {
        return (byte[]) this.dj.clone();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dj) {
            dj djVar = (dj) obj;
            int iSya = djVar.sya();
            byte[] bArr = this.dj;
            if (iSya == bArr.length && djVar.ycx(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i2 = this.lud;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(this.dj);
        this.lud = iHashCode;
        return iHashCode;
    }

    public int sya() {
        return this.dj.length;
    }

    public String toString() {
        if (this.dj.length == 0) {
            return "[size=0]";
        }
        String strYcx = ycx();
        int iYcx = ycx(strYcx, 64);
        if (iYcx != -1) {
            String strReplace = strYcx.substring(0, iYcx).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (iYcx >= strYcx.length()) {
                return yz0.h("[text=", strReplace, "]");
            }
            return "[size=" + this.dj.length + " text=" + strReplace + "…]";
        }
        if (this.dj.length <= 64) {
            return "[hex=" + zb() + "]";
        }
        return "[size=" + this.dj.length + " hex=" + ycx(0, 64).zb() + "…]";
    }

    public dj ycx(int i2, int i3) {
        if (i2 < 0) {
            zg0.p("beginIndex < 0");
            return null;
        }
        byte[] bArr = this.dj;
        if (i3 > bArr.length) {
            zg0.p(js1.k(new StringBuilder("endIndex > length("), ")", this.dj.length));
            return null;
        }
        int i4 = i3 - i2;
        if (i4 < 0) {
            zg0.p("endIndex < beginIndex");
            return null;
        }
        if (i2 == 0 && i3 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i2, bArr2, 0, i4);
        return new dj(bArr2);
    }

    public String zb() {
        byte[] bArr = this.dj;
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = ycx;
            cArr[i2] = cArr2[(b >> 4) & 15];
            i2 += 2;
            cArr[i3] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public String ycx() {
        String str = this.lt;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.dj, zb);
        this.lt = str2;
        return str2;
    }

    public static dj ycx(byte... bArr) {
        if (bArr != null) {
            return new dj((byte[]) bArr.clone());
        }
        zg0.p("data == null");
        return null;
    }

    public byte ycx(int i2) {
        return this.dj[i2];
    }

    public boolean ycx(int i2, dj djVar, int i3, int i4) {
        return djVar.ycx(i3, this.dj, i2, i4);
    }

    public boolean ycx(int i2, byte[] bArr, int i3, int i4) {
        if (i2 < 0) {
            return false;
        }
        byte[] bArr2 = this.dj;
        return i2 <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && jw.ycx(bArr2, i2, bArr, i3, i4);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public int compareTo(dj djVar) {
        int iSya = sya();
        int iSya2 = djVar.sya();
        int iMin = Math.min(iSya, iSya2);
        for (int i2 = 0; i2 < iMin; i2++) {
            int iYcx = ycx(i2) & 255;
            int iYcx2 = djVar.ycx(i2) & 255;
            if (iYcx != iYcx2) {
                return iYcx < iYcx2 ? -1 : 1;
            }
        }
        if (iSya == iSya2) {
            return 0;
        }
        return iSya < iSya2 ? -1 : 1;
    }

    public static int ycx(String str, int i2) {
        int length = str.length();
        int iCharCount = 0;
        int i3 = 0;
        while (iCharCount < length) {
            if (i3 == i2) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i3++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
