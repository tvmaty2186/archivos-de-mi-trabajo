package com.bytedance.sdk.openadsdk.tn;

import defpackage.dv9;
import defpackage.j2b;
import defpackage.jl5;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
final class ry {
    private final fby dj;
    private final lud sya;
    private final String ycx;
    private final boolean zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tn.ry$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ycx;
        static final /* synthetic */ int[] zb;

        static {
            int[] iArr = new int[xkz.values().length];
            zb = iArr;
            try {
                iArr[xkz.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", 144);
            }
            try {
                zb[xkz.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", 144);
            }
            try {
                zb[xkz.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", 144);
            }
            try {
                zb[xkz.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", 144);
            }
            try {
                zb[xkz.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e5, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", 144);
            }
            int[] iArr2 = new int[sya.values().length];
            ycx = iArr2;
            try {
                iArr2[sya.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e6, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[sya.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e7, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[sya.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e8, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", -1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum sya {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        sya(String str) {
        }
    }

    public ry(String str, Charset charset, boolean z, fby fbyVar) {
        this.ycx = str;
        this.zb = z;
        this.sya = new lud(str, charset, -1);
        this.dj = fbyVar;
    }

    public static sya zb(uh uhVar) {
        if (uhVar.ycx() <= 9) {
            return sya.SMALL;
        }
        return uhVar.ycx() <= 26 ? sya.MEDIUM : sya.LARGE;
    }

    public zb sya(uh uhVar) throws htf {
        int length = this.ycx.length();
        ycx[][][] ycxVarArr = (ycx[][][]) Array.newInstance((Class<?>) ycx.class, length + 1, this.sya.ycx(), 4);
        ycx(uhVar, ycxVarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < this.sya.ycx(); i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    ycx ycxVar = ycxVarArr[i2][i3][i4];
                    if (ycxVar != null && i2 < length) {
                        ycx(uhVar, ycxVarArr, i2, ycxVar);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < this.sya.ycx(); i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                ycx ycxVar2 = ycxVarArr[length][i8][i9];
                if (ycxVar2 != null && ycxVar2.ul < i6) {
                    i6 = ycxVar2.ul;
                    i5 = i8;
                    i7 = i9;
                }
            }
        }
        if (i5 >= 0) {
            return new zb(uhVar, ycxVarArr[length][i5][i7]);
        }
        throw new htf(dv9.l(new StringBuilder("Internal error: failed to encode \""), this.ycx, "\""));
    }

    public void ycx(uh uhVar, ycx[][][] ycxVarArr, int i2, ycx ycxVar) {
        int i3;
        int iYcx = this.sya.ycx();
        int iZb = this.sya.zb();
        if (iZb < 0 || !this.sya.ycx(this.ycx.charAt(i2), iZb)) {
            iZb = 0;
        } else {
            iYcx = iZb + 1;
        }
        int i4 = iYcx;
        for (int i5 = iZb; i5 < i4; i5++) {
            if (this.sya.ycx(this.ycx.charAt(i2), i5)) {
                ycx(ycxVarArr, i2, new ycx(this, xkz.BYTE, i2, i5, 1, ycxVar, uhVar, null));
            }
        }
        xkz xkzVar = xkz.KANJI;
        if (ycx(xkzVar, this.ycx.charAt(i2))) {
            ycx(ycxVarArr, i2, new ycx(this, xkzVar, i2, 0, 1, ycxVar, uhVar, null));
        }
        int length = this.ycx.length();
        xkz xkzVar2 = xkz.ALPHANUMERIC;
        int i6 = 2;
        if (ycx(xkzVar2, this.ycx.charAt(i2))) {
            int i7 = i2 + 1;
            ycx(ycxVarArr, i2, new ycx(this, xkzVar2, i2, 0, (i7 >= length || !ycx(xkzVar2, this.ycx.charAt(i7))) ? 1 : 2, ycxVar, uhVar, null));
        }
        xkz xkzVar3 = xkz.NUMERIC;
        if (ycx(xkzVar3, this.ycx.charAt(i2))) {
            int i8 = i2 + 1;
            if (i8 >= length || !ycx(xkzVar3, this.ycx.charAt(i8))) {
                i3 = 1;
            } else {
                int i9 = i2 + 2;
                if (i9 < length && ycx(xkzVar3, this.ycx.charAt(i9))) {
                    i6 = 3;
                }
                i3 = i6;
            }
            ycx(ycxVarArr, i2, new ycx(this, xkzVar3, i2, 0, i3, ycxVar, uhVar, null));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class zb {
        private final uh sya;
        private final List<ycx> zb = new ArrayList();

        public zb(uh uhVar, ycx ycxVar) {
            int i2;
            int i3;
            int i4;
            ycx ycxVar2 = ycxVar;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                i2 = 1;
                if (ycxVar2 == null) {
                    break;
                }
                int i7 = i5 + ycxVar2.lud;
                ycx ycxVar3 = ycxVar2.lt;
                boolean z = (ycxVar2.zb == xkz.BYTE && ycxVar3 == null && ycxVar2.dj != 0) || !(ycxVar3 == null || ycxVar2.dj == ycxVar3.dj);
                i2 = z ? 1 : i6;
                if (ycxVar3 == null || ycxVar3.zb != ycxVar2.zb || z) {
                    this.zb.add(0, new ycx(ycxVar2.zb, ycxVar2.sya, ycxVar2.dj, i7));
                    i4 = 0;
                } else {
                    i4 = i7;
                }
                if (z) {
                    this.zb.add(0, new ycx(xkz.ECI, ycxVar2.sya, ycxVar2.dj, 0));
                }
                i6 = i2;
                ycxVar2 = ycxVar3;
                i5 = i4;
            }
            if (ry.this.zb) {
                ycx ycxVar4 = this.zb.get(0);
                if (ycxVar4 != null) {
                    xkz xkzVar = ycxVar4.zb;
                    int i8 = i6;
                    xkz xkzVar2 = xkz.ECI;
                    if (xkzVar != xkzVar2 && i8 != 0) {
                        this.zb.add(0, new ycx(xkzVar2, 0, 0, 0));
                    }
                }
                this.zb.add(this.zb.get(0).zb == xkz.ECI ? 1 : 0, new ycx(xkz.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iYcx = uhVar.ycx();
            int i9 = AnonymousClass1.ycx[ry.zb(uhVar).ordinal()];
            if (i9 == 1) {
                i3 = 9;
            } else if (i9 != 2) {
                i2 = 27;
                i3 = 40;
            } else {
                i2 = 10;
                i3 = 26;
            }
            int iYcx2 = ycx(uhVar);
            while (iYcx < i3 && !ul.ycx(iYcx2, uh.ycx(iYcx), ry.this.dj)) {
                iYcx++;
            }
            while (iYcx > i2 && ul.ycx(iYcx2, uh.ycx(iYcx - 1), ry.this.dj)) {
                iYcx--;
            }
            this.sya = uh.ycx(iYcx);
        }

        private int ycx(uh uhVar) {
            Iterator<ycx> it = this.zb.iterator();
            int iYcx = 0;
            while (it.hasNext()) {
                iYcx += it.next().ycx(uhVar);
            }
            return iYcx;
        }

        public uh zb() {
            return this.sya;
        }

        public int ycx() {
            return ycx(this.sya);
        }

        public void ycx(com.bytedance.sdk.openadsdk.tn.ycx ycxVar) throws htf {
            Iterator<ycx> it = this.zb.iterator();
            while (it.hasNext()) {
                it.next().ycx(ycxVar);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public final class ycx {
            private final int dj;
            private final int lud;
            private final int sya;
            private final xkz zb;

            public ycx(xkz xkzVar, int i2, int i3, int i4) {
                this.zb = xkzVar;
                this.sya = i2;
                this.dj = i3;
                this.lud = i4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ycx(com.bytedance.sdk.openadsdk.tn.ycx ycxVar) throws htf {
                ycxVar.ycx(this.zb.ycx(), 4);
                if (this.lud > 0) {
                    ycxVar.ycx(ycx(), this.zb.ycx(zb.this.sya));
                }
                if (this.zb == xkz.ECI) {
                    ycxVar.ycx(ry.this.sya.zb(this.dj), 8);
                } else if (this.lud > 0) {
                    String str = ry.this.ycx;
                    int i2 = this.sya;
                    ul.ycx(str.substring(i2, this.lud + i2), this.zb, ycxVar, ry.this.sya.ycx(this.dj));
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int ycx(uh uhVar) {
                int iYcx;
                int iYcx2 = this.zb.ycx(uhVar);
                int i2 = iYcx2 + 4;
                int i3 = AnonymousClass1.zb[this.zb.ordinal()];
                if (i3 != 1) {
                    int i4 = 0;
                    if (i3 == 2) {
                        int i5 = this.lud;
                        return jl5.a(i5, 2, 11, i2) + (i5 % 2 == 1 ? 6 : 0);
                    }
                    if (i3 == 3) {
                        int i6 = this.lud;
                        int iA = jl5.a(i6, 3, 10, i2);
                        int i7 = i6 % 3;
                        if (i7 == 1) {
                            i4 = 4;
                        } else if (i7 == 2) {
                            i4 = 7;
                        }
                        return iA + i4;
                    }
                    if (i3 != 4) {
                        return i3 != 5 ? i2 : iYcx2 + 12;
                    }
                    iYcx = ycx() * 8;
                } else {
                    iYcx = this.lud * 13;
                }
                return iYcx + i2;
            }

            private int ycx() {
                if (this.zb != xkz.BYTE) {
                    return this.lud;
                }
                lud ludVar = ry.this.sya;
                String str = ry.this.ycx;
                int i2 = this.sya;
                return ludVar.ycx(str.substring(i2, this.lud + i2), this.dj).length;
            }
        }
    }

    public static boolean zb(char c) {
        return ul.ycx(String.valueOf(c));
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class ycx {
        private final int dj;
        private final ycx lt;
        private final int lud;
        private final int sya;
        private final int ul;
        private final xkz zb;

        private ycx(xkz xkzVar, int i2, int i3, int i4, ycx ycxVar, uh uhVar) {
            this.zb = xkzVar;
            this.sya = i2;
            xkz xkzVar2 = xkz.BYTE;
            int i5 = (xkzVar == xkzVar2 || ycxVar == null) ? i3 : ycxVar.dj;
            this.dj = i5;
            this.lud = i4;
            this.lt = ycxVar;
            boolean z = false;
            int iYcx = ycxVar != null ? ycxVar.ul : 0;
            if ((xkzVar == xkzVar2 && ycxVar == null && i5 != 0) || (ycxVar != null && i5 != ycxVar.dj)) {
                z = true;
            }
            iYcx = (ycxVar == null || xkzVar != ycxVar.zb || z) ? iYcx + xkzVar.ycx(uhVar) + 4 : iYcx;
            int i6 = AnonymousClass1.zb[xkzVar.ordinal()];
            if (i6 == 1) {
                iYcx += 13;
            } else if (i6 == 2) {
                iYcx += i4 == 1 ? 6 : 11;
            } else if (i6 == 3) {
                iYcx += i4 != 1 ? i4 == 2 ? 7 : 10 : 4;
            } else if (i6 == 4) {
                iYcx += ry.this.sya.ycx(ry.this.ycx.substring(i2, i4 + i2), i3).length * 8;
                if (z) {
                    iYcx += 12;
                }
            }
            this.ul = iYcx;
        }

        public /* synthetic */ ycx(ry ryVar, xkz xkzVar, int i2, int i3, int i4, ycx ycxVar, uh uhVar, AnonymousClass1 anonymousClass1) {
            this(xkzVar, i2, i3, i4, ycxVar, uhVar);
        }
    }

    public static boolean sya(char c) {
        return ul.ycx(c) != -1;
    }

    public static zb ycx(String str, uh uhVar, Charset charset, boolean z, fby fbyVar) throws htf {
        return new ry(str, charset, z, fbyVar).ycx(uhVar);
    }

    public zb ycx(uh uhVar) throws htf {
        if (uhVar == null) {
            uh[] uhVarArr = {ycx(sya.SMALL), ycx(sya.MEDIUM), ycx(sya.LARGE)};
            zb[] zbVarArr = {sya(uhVarArr[0]), sya(uhVarArr[1]), sya(uhVarArr[2])};
            int i2 = Integer.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < 3; i4++) {
                int iYcx = zbVarArr[i4].ycx();
                if (ul.ycx(iYcx, uhVarArr[i4], this.dj) && iYcx < i2) {
                    i3 = i4;
                    i2 = iYcx;
                }
            }
            if (i3 >= 0) {
                return zbVarArr[i3];
            }
            throw new htf("Data too big for any version");
        }
        zb zbVarSya = sya(uhVar);
        if (ul.ycx(zbVarSya.ycx(), ycx(zb(zbVarSya.zb())), this.dj)) {
            return zbVarSya;
        }
        throw new htf("Data too big for version".concat(String.valueOf(uhVar)));
    }

    public static uh ycx(sya syaVar) {
        int i2 = AnonymousClass1.ycx[syaVar.ordinal()];
        if (i2 == 1) {
            return uh.ycx(9);
        }
        if (i2 != 2) {
            return uh.ycx(40);
        }
        return uh.ycx(26);
    }

    public boolean ycx(xkz xkzVar, char c) {
        int i2 = AnonymousClass1.zb[xkzVar.ordinal()];
        if (i2 == 1) {
            return zb(c);
        }
        if (i2 == 2) {
            return sya(c);
        }
        if (i2 != 3) {
            return i2 == 4;
        }
        return ycx(c);
    }

    public static int ycx(xkz xkzVar) {
        int i2;
        if (xkzVar == null || (i2 = AnonymousClass1.zb[xkzVar.ordinal()]) == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 2;
        }
        if (i2 == 4) {
            return 3;
        }
        j2b.h("Illegal mode ".concat(String.valueOf(xkzVar)));
        return 0;
    }

    public void ycx(ycx[][][] ycxVarArr, int i2, ycx ycxVar) {
        ycx[] ycxVarArr2 = ycxVarArr[i2 + ycxVar.lud][ycxVar.dj];
        int iYcx = ycx(ycxVar.zb);
        ycx ycxVar2 = ycxVarArr2[iYcx];
        if (ycxVar2 == null || ycxVar2.ul > ycxVar.ul) {
            ycxVarArr2[iYcx] = ycxVar;
        }
    }

    public static boolean ycx(char c) {
        return c >= '0' && c <= '9';
    }
}
