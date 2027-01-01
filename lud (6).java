package com.bytedance.sdk.openadsdk.tn;

import defpackage.l2c;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class lud {
    static final /* synthetic */ boolean ycx = true;
    private static final List<CharsetEncoder> zb = new ArrayList();
    private final int dj;
    private final CharsetEncoder[] sya;

    public lud(String str, Charset charset, int i2) {
        int i3;
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        boolean z2 = charset != null && charset.name().startsWith("UTF");
        for (int i4 = 0; i4 < str.length(); i4++) {
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i5);
                i5++;
                CharsetEncoder charsetEncoder = (CharsetEncoder) obj;
                char cCharAt = str.charAt(i4);
                if (cCharAt == i2 || charsetEncoder.canEncode(cCharAt)) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                for (CharsetEncoder charsetEncoder2 : zb) {
                    if (charsetEncoder2.canEncode(str.charAt(i4))) {
                        arrayList.add(charsetEncoder2);
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                z2 = true;
            }
        }
        if (arrayList.size() != 1 || z2) {
            this.sya = new CharsetEncoder[arrayList.size() + 2];
            int size2 = arrayList.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList.get(i7);
                i7++;
                this.sya[i6] = (CharsetEncoder) obj2;
                i6++;
            }
            this.sya[i6] = StandardCharsets.UTF_8.newEncoder();
            this.sya[i6 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        } else {
            this.sya = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        }
        if (charset == null) {
            i3 = -1;
            break;
        }
        i3 = 0;
        while (true) {
            CharsetEncoder[] charsetEncoderArr = this.sya;
            if (i3 >= charsetEncoderArr.length) {
                i3 = -1;
                break;
            } else if (charsetEncoderArr[i3] != null && charset.name().equals(this.sya[i3].charset().name())) {
                break;
            } else {
                i3++;
            }
        }
        this.dj = i3;
        if (ycx || this.sya[0].charset().equals(StandardCharsets.ISO_8859_1)) {
            return;
        }
        l2c.o();
        throw null;
    }

    public boolean ycx(char c, int i2) {
        if (ycx || i2 < ycx()) {
            return this.sya[i2].canEncode(String.valueOf(c));
        }
        l2c.o();
        return false;
    }

    public int zb(int i2) {
        return dj.ycx(this.sya[i2].charset()).ycx();
    }

    public int zb() {
        return this.dj;
    }

    public Charset ycx(int i2) {
        if (ycx || i2 < ycx()) {
            return this.sya[i2].charset();
        }
        l2c.o();
        return null;
    }

    public int ycx() {
        return this.sya.length;
    }

    public byte[] ycx(String str, int i2) {
        if (ycx || i2 < ycx()) {
            return str.getBytes(this.sya[i2].charset());
        }
        l2c.o();
        return null;
    }
}
