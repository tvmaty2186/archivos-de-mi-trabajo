package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1837fl {
    public static byte[] A05;
    public static String[] A06 = {"jJreqFAWfQsm2UlBXjWleQZy51A8w9r3", "B5vxrqY9e1pfFDILbPSJEQZe5Zep9JAF", "7hwRhDIA2xM98ucsNVPICP0872", "8yYdfjKxcW1uK5E8nS4F9bT", "cwoTvwLLOWGZrFwonmn2qn9xu", "wuc4L", "VoE60CbUCih", "1JGxuEjawtyxaKItdz1AQ1lnM"};
    public C2155kz A00;
    public EnumC2691tm A01 = EnumC2691tm.A06;
    public ArrayList<C1314Tb> A02 = new ArrayList<>();
    public final AbstractC1803fD A03;
    public final InterfaceC1836fk A04;

    public static String A04(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A05 = new byte[]{-97, -39, -27, -34, -35, -81, -44, -38, -53, -40, -44, -57, -46, -122, -85, -40, -40, -43, -40, -122, -104, -106, -106, -100, -122, -35, -49, -38, -50, -43, -37, -38, -122, -57, -122, -36, -57, -46, -49, -54, -122, -89, -54, -81, -44, -52, -43, -108, 31, 34, 29, 34, 31, 50, 31, 29, 32, 51, 44, 34, 42, 35, -45, -30, -37, -59, -54, -61, -53, -48, -63, -46, -61, -44, -61, -49, -43, -42, -37, -44, -36, -31, -40, -41, -76, -41, -73, -44, -25, -44, -75, -24, -31, -41, -33, -40, -38, -33, -27, -42, -29, -28, -27, -38, -27, -38, -46, -35, 15, 8, 3, 11, 15, -1, -29, -2};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0J(C1027Hi c1027Hi, EnumSet<CacheFlag> enumSet) {
        if (A0E() == EnumC2364oR.A05) {
            C1117Kz c1117Kz = (C1117Kz) this.A03;
            LA laA2y = c1117Kz.A2y();
            if (A0C(c1027Hi, laA2y) || laA2y == null) {
                return;
            }
            this.A04.AIm();
            A0A(c1027Hi, enumSet, c1117Kz, laA2y, 0, this.A04);
            return;
        }
        if (A0C(c1027Hi, (LA) this.A03)) {
            return;
        }
        this.A04.AIm();
        if (A0E() == EnumC2364oR.A0D) {
            A08(c1027Hi, (C07857i) this.A03);
        } else {
            A09(c1027Hi, enumSet, (C07857i) this.A03, -1, this.A04);
        }
    }

    static {
        A06();
    }

    public C1837fl(C1027Hi c1027Hi, C1851fz c1851fz, InterfaceC1836fk interfaceC1836fk, String str) {
        JSONObject dataObject = c1851fz.A03();
        this.A03 = A01(c1027Hi, c1851fz, str, dataObject);
        this.A04 = interfaceC1836fk;
    }

    private AdError A00(C1027Hi c1027Hi, LA la) {
        if (la == null || la.A39().isEmpty()) {
            c1027Hi.A08().ABz(A04(62, 3, 18), AbstractC2195lf.A0Z, new C2196lg(A04(5, 43, 6)));
            return AdError.internalError(2006);
        }
        return null;
    }

    public static AbstractC1803fD A01(C1027Hi c1027Hi, C1851fz c1851fz, String str, JSONObject jSONObject) {
        AbstractC1803fD abstractC1803fDA00 = null;
        if (jSONObject.has(A04(65, 12, 2))) {
            try {
                abstractC1803fDA00 = C1117Kz.A01(jSONObject, c1027Hi, true);
                abstractC1803fDA00.A27(true);
                abstractC1803fDA00.A23(A04(96, 12, 17));
            } catch (JSONException unused) {
            }
        }
        if (abstractC1803fDA00 == null) {
            abstractC1803fDA00 = C07857i.A00(jSONObject, c1027Hi);
        }
        abstractC1803fDA00.A22(str);
        C2215lz c2215lzA01 = c1851fz.A01();
        if (c2215lzA01 != null) {
            abstractC1803fDA00.A1y(c2215lzA01.A06());
        }
        return abstractC1803fDA00;
    }

    private C2155kz A03(C1027Hi c1027Hi) {
        return this.A00 != null ? this.A00 : new C2155kz(c1027Hi);
    }

    private void A08(C1027Hi c1027Hi, C07857i c07857i) {
        C1827fb playableData = c07857i.A32().A0I().A07();
        A0B(playableData != null ? playableData.A0I() : EnumC2691tm.A06);
        KY ky = new KY(this);
        C2155kz c2155kz = new C2155kz(c1027Hi);
        boolean z = C2272mv.A2H(c1027Hi) && C2120kP.A0A(c07857i.A1x());
        if (z) {
            C2120kP unifiedAssetsLoader = new C2120kP(c2155kz, c07857i.A1x(), c07857i.A1c(), c07857i.A1r(), z, new KX(this));
            c2155kz.A0e(new C2301nO(c07857i.A37(), c1027Hi.A0A()));
            unifiedAssetsLoader.A0B();
            return;
        }
        AbstractC1848fw.A02(c1027Hi, c07857i, true, ky);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0096  */
    private void A09(C1027Hi c1027Hi, EnumSet<CacheFlag> enumSet, LA la, int i2, InterfaceC1836fk interfaceC1836fk) {
        Iterator<C2347oA> it;
        boolean isDSL = la.A2Q();
        C2155kz c2155kzA03 = A03(c1027Hi);
        c2155kzA03.A0e(new C2301nO(la.A37(), c1027Hi.A0A()));
        boolean z = C2272mv.A2H(c1027Hi) && C2120kP.A0A(la.A1x());
        if (A06[3].length() == 32) {
            throw new RuntimeException();
        }
        A06[5] = "QkQhg";
        if (z) {
            new C2120kP(c2155kzA03, la.A1x(), la.A1c(), la.A1r(), z, new C1108Ko(this, c1027Hi, isDSL, la, interfaceC1836fk)).A0B();
            return;
        }
        String strA04 = A04(96, 12, 17);
        String[] strArr = A06;
        if (strArr[1].charAt(24) != strArr[0].charAt(24)) {
            String[] strArr2 = A06;
            strArr2[1] = "jVhVjw8PHVLop7GyU0UYPYiA56KfUjA6";
            strArr2[0] = "lzrrt2iICm45JkiVqVLOf6p257fg56KP";
            if (isDSL) {
                C2151kv c2151kv = new C2151kv(la.A1Y(), la.A1r(), strA04);
                c2151kv.A04 = true;
                c2151kv.A03 = A04(0, 5, 17);
                c2155kzA03.A0Y(c2151kv);
            }
        } else {
            String[] strArr3 = A06;
            strArr3[7] = "mMtIDEEqjJJ695eeXDndb9bWh";
            strArr3[4] = "Ebj8lqyUqzLrB8iZ5jF9tO70n";
            if (isDSL) {
                C2151kv c2151kv2 = new C2151kv(la.A1Y(), la.A1r(), strA04);
                c2151kv2.A04 = true;
                c2151kv2.A03 = A04(0, 5, 17);
                c2155kzA03.A0Y(c2151kv2);
            }
        }
        c2155kzA03.A0d(new C2153kx(la.A35().A01(), C2398p0.A04, C2398p0.A04, la.A1r(), A04(96, 12, 17)));
        boolean isUnifiedAssetsLoaderEnabled = enumSet.contains(CacheFlag.VIDEO);
        int i3 = 0;
        boolean zA33 = C2272mv.A33(c1027Hi, C1645cd.A03());
        for (C1804fE c1804fE : la.A39()) {
            String strA08 = c1804fE.A0I().A08();
            if (strA08 != null) {
                C2153kx c2153kx = new C2153kx(strA08, AbstractC1844fs.A00(c1804fE.A0I()), AbstractC1844fs.A01(c1804fE.A0I()), la.A1r(), A04(96, 12, 17));
                if (i3 == 0) {
                    c2155kzA03.A0c(c2153kx);
                } else {
                    c2155kzA03.A0d(c2153kx);
                }
            }
            Iterator<String> it2 = c1804fE.A0L().A03().iterator();
            while (it2.hasNext()) {
                c2155kzA03.A0d(new C2153kx(it2.next(), -1, -1, la.A1r(), A04(96, 12, 17)));
            }
            if (isUnifiedAssetsLoaderEnabled && !TextUtils.isEmpty(c1804fE.A0I().A09())) {
                C2151kv c2151kv3 = new C2151kv(c1804fE.A0I().A09(), la.A1r(), A04(96, 12, 17), c1804fE.A0I().A06());
                c2151kv3.A04 = false;
                if (i3 == 0) {
                    if (isDSL && !zA33) {
                        c2155kzA03.A0Y(c2151kv3);
                    } else {
                        c2155kzA03.A0b(c2151kv3);
                    }
                } else if (isDSL && !zA33) {
                    c2155kzA03.A0Z(c2151kv3);
                } else {
                    c2155kzA03.A0a(c2151kv3);
                }
            }
            i3++;
        }
        Iterator<C2021io> it3 = la.A1w().iterator();
        while (it3.hasNext()) {
            c2155kzA03.A0d(new C2153kx(it3.next().A02(), -1, -1, la.A1r(), A04(96, 12, 17)));
        }
        List<C2347oA> listA1v = la.A1v();
        if (A06[5].length() != 5) {
            it = listA1v.iterator();
        } else {
            String[] strArr4 = A06;
            strArr4[1] = "1nyfEMUepOevYMJugZMvnGL65TcEtQKO";
            strArr4[0] = "8oN0yixDNSHwX0PkZXBy1Qxe5JRM3g8f";
            it = listA1v.iterator();
        }
        while (it.hasNext()) {
            c2155kzA03.A0d(new C2153kx(it.next().A02(), -1, -1, la.A1r(), A04(96, 12, 17)));
        }
        if (la.A2D() && !TextUtils.isEmpty(la.A1d())) {
            c2155kzA03.A0d(new C2153kx(la.A1d(), C0991Fy.A0A, C0991Fy.A0A, la.A1r(), A04(96, 12, 17)));
        }
        AbstractC1843fr.A00(la, c2155kzA03, strA04);
        c2155kzA03.A0X(new C1101Kh(this, c1027Hi, isDSL, la, interfaceC1836fk), new C2148ks(la.A1r(), strA04, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A(C1027Hi c1027Hi, EnumSet<CacheFlag> enumSet, C1117Kz c1117Kz, LA la, int i2, InterfaceC1836fk interfaceC1836fk) {
        A09(c1027Hi, enumSet, la, i2, new C1112Ks(this, c1027Hi, la, c1117Kz, i2, interfaceC1836fk, enumSet));
    }

    private void A0B(EnumC2691tm enumC2691tm) {
        this.A01 = enumC2691tm;
    }

    private boolean A0C(C1027Hi c1027Hi, LA la) {
        AdError adErrorA00 = A00(c1027Hi, la);
        if (adErrorA00 != null) {
            InterfaceC1836fk interfaceC1836fk = this.A04;
            String[] strArr = A06;
            if (strArr[1].charAt(24) != strArr[0].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[1] = "Dm6wm58uJ8qXwjtNx8Vtzbsb5Jkw9mit";
            strArr2[0] = "fLwuuFNg4tiwPdo6hP9t6x3v5l5Hcavg";
            interfaceC1836fk.ADk(adErrorA00);
            return true;
        }
        return false;
    }

    public final AbstractC1803fD A0D() {
        return this.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a8, code lost:
    
        if (r3 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
    
        if (r3 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b9, code lost:
    
        return com.facebook.ads.redexgen.X.EnumC2364oR.A0D;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.facebook.ads.redexgen.X.EnumC2364oR A0E() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1837fl.A0E():com.facebook.ads.redexgen.X.oR");
    }

    public final EnumC2691tm A0F() {
        return this.A01;
    }

    public final String A0G() {
        if (this.A03.A2L()) {
            return ((C1117Kz) this.A03).A32();
        }
        return ((LA) this.A03).A37();
    }

    public final void A0H() {
        this.A04.ALr();
    }

    public final void A0I(Intent intent, RewardData rewardData, String str) {
        String stringExtra;
        String stringExtra2;
        this.A03.A20(rewardData);
        this.A03.A24(str);
        EnumC2364oR enumC2364oRA0E = A0E();
        EnumC2364oR enumC2364oR = EnumC2364oR.A0B;
        String strA04 = A04(108, 8, 58);
        if (enumC2364oRA0E == enumC2364oR && this.A03.A2k() && (stringExtra2 = intent.getStringExtra(strA04)) != null) {
            AbstractC2080jl.A02(stringExtra2, (LA) this.A03);
            return;
        }
        if (A0D().A2L()) {
            if (this.A03.A2l() && (stringExtra = intent.getStringExtra(strA04)) != null) {
                AbstractC2081jm.A02(stringExtra, (C1117Kz) this.A03);
                return;
            }
            intent.putExtra(A04(77, 19, 19), this.A03);
        }
        intent.putExtra(A04(48, 14, 94), this.A03);
    }

    public final boolean A0K() {
        return this.A03.A2B();
    }

    public final boolean A0L(LA la) {
        return !TextUtils.isEmpty(la.A32().A0I().A09());
    }
}
