package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Su, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1307Su {
    public static byte[] A06;
    public static String[] A07 = {"pSdLAabVJhqo7QB", "504ZY1AuKgNOiNBWtmEDc4VNIn9M1Am", "5Zl8ARr", "3vpm0W2HV", "koFPP", "dusBklPSZ06TUnBE7Ond9ns", "pdB1RHpxrB8GMHOKLZJpUDiRkcqMNya4", "7Flzf08JBPT5P838Pw8mNc"};
    public static final C1307Su A08;

    @Nullable
    public AbstractC1414Xg A01;

    @Nullable
    public Boolean A02;
    public volatile Map<String, Set<InterfaceC1300Sn>> A04 = new HashMap();
    public final C1306St A03 = new C1306St(this);
    public int A00 = 0;
    public volatile long A05 = -1;

    public static String A05(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        byte[] bArr = {50, 42, 57, 38, -13, 41, 38, 59, -10, 41, -13, 38, 59, -10, -13, 41, 42, 40, 52, 41, 42, 55};
        String[] strArr = A07;
        if (strArr[7].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A07[5] = "AysKoXJUbI28ptcFU7Ec0EF";
        A06 = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0082 A[Catch: all -> 0x009f, TRY_LEAVE, TryCatch #3 {all -> 0x009f, blocks: (B:41:0x0078, B:44:0x007e, B:46:0x0082), top: B:56:0x0078 }] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0C(boolean z, C1410Xc c1410Xc, EnumC1415Xh enumC1415Xh, String str, InterfaceC1300Sn interfaceC1300Sn) {
        if (A0I(z, c1410Xc) && A0G(str, c1410Xc)) {
            boolean z2 = true;
            synchronized (this) {
                if (this.A00 < c1410Xc.A07) {
                    Set<InterfaceC1300Sn> setA06 = this.A04.get(str);
                    if (setA06 == null) {
                        setA06 = A06();
                        this.A04.put(str, setA06);
                    }
                    if (setA06.contains(interfaceC1300Sn)) {
                        z2 = false;
                    } else if (((z && c1410Xc.A0T) || (!z && c1410Xc.A0R)) && setA06.size() < c1410Xc.A06) {
                        setA06.add(interfaceC1300Sn);
                        this.A00++;
                        z2 = false;
                    }
                }
                if (!z2) {
                    try {
                        try {
                            this.A05 = SystemClock.elapsedRealtime();
                            interfaceC1300Sn.reset();
                            A03().A09(enumC1415Xh, interfaceC1300Sn.hashCode());
                            this.A05 = -1L;
                            return;
                        } catch (IllegalStateException unused) {
                            A0B(str, interfaceC1300Sn);
                            this.A05 = -1L;
                            if (c1410Xc.A0Y) {
                                interfaceC1300Sn.stop();
                            } else {
                                interfaceC1300Sn.stop();
                            }
                        }
                    } catch (Throwable th) {
                        this.A05 = -1L;
                        throw th;
                    }
                }
            }
        }
        try {
            if (c1410Xc.A0Y || (!z && !c1410Xc.A0X)) {
                interfaceC1300Sn.stop();
            }
        } finally {
            A03().A08(enumC1415Xh, interfaceC1300Sn.hashCode());
            interfaceC1300Sn.AIp();
            A03().A07(enumC1415Xh, interfaceC1300Sn.hashCode());
        }
    }

    static {
        A08();
        A08 = new C1307Su();
    }

    private InterfaceC1300Sn A01(boolean z, C1410Xc c1410Xc, EnumC1415Xh enumC1415Xh, String str) throws Exception {
        if (A0I(z, c1410Xc) && A0G(str, c1410Xc)) {
            synchronized (this) {
                Set<InterfaceC1300Sn> set = this.A04.get(str);
                if (set != null && !set.isEmpty()) {
                    this.A00--;
                    Iterator<InterfaceC1300Sn> it = set.iterator();
                    InterfaceC1300Sn ret = it.next();
                    it.remove();
                    A03().A0A(z, str, enumC1415Xh, ret.hashCode());
                    return ret;
                }
            }
        }
        try {
            C1416Xi c1416XiA05 = A03().A05(z, str, enumC1415Xh);
            InterfaceC1300Sn interfaceC1300SnA03 = this.A03.A03(z, str);
            A03().A06(c1416XiA05, interfaceC1300SnA03.hashCode());
            return interfaceC1300SnA03;
        } catch (Exception e) {
            throw new C1417Xj(str, e);
        }
    }

    public static C1307Su A02() {
        return A08;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC1414Xg A03() {
        if (this.A01 != null) {
            return this.A01;
        }
        return A8.A02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<InterfaceC1300Sn> A06() {
        if (this.A02 != null && this.A02.booleanValue()) {
            return new CopyOnWriteArraySet();
        }
        return new HashSet();
    }

    private void A09(AbstractC1414Xg abstractC1414Xg) {
        if (this.A01 == null) {
            this.A01 = abstractC1414Xg;
        }
    }

    private void A0A(C1410Xc c1410Xc) {
        if (this.A02 == null) {
            synchronized (this) {
                if (this.A02 == null) {
                    this.A02 = Boolean.valueOf(c1410Xc.A0Z);
                    if (this.A02.booleanValue()) {
                        this.A04 = new ConcurrentHashMap();
                    }
                }
            }
        }
    }

    private void A0B(String str, InterfaceC1300Sn interfaceC1300Sn) {
        Set<InterfaceC1300Sn> set = this.A04.get(str);
        if (set != null && set.remove(interfaceC1300Sn)) {
            this.A00--;
        }
    }

    public static boolean A0E(String str) {
        return str.equals(A05(0, 22, 127));
    }

    public static boolean A0G(String str, C1410Xc c1410Xc) {
        if (!A0E(str)) {
            return true;
        }
        boolean z = c1410Xc.A0D;
        if (A07[5].length() != 23) {
            throw new RuntimeException();
        }
        A07[5] = "nwAzwGEiO0ZIWdxLaYMsKGp";
        if (z) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0I(boolean z, C1410Xc c1410Xc) {
        if (c1410Xc.A0F && this.A05 != -1) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.A05;
            String[] strArr = A07;
            if (strArr[3].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[3] = "0y00mGdSc";
            strArr2[1] = "YbKfGYgoQHCL7FNckkRcEOTrXyIiST7";
            if (jElapsedRealtime - j > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                return false;
            }
        }
        return A0J(z, c1410Xc);
    }

    public static boolean A0J(boolean z, C1410Xc c1410Xc) {
        return (z && c1410Xc.A0T) || (!z && c1410Xc.A0R);
    }

    public final InterfaceC1300Sn A0K(boolean z, C1410Xc c1410Xc, AbstractC1414Xg abstractC1414Xg, EnumC1415Xh enumC1415Xh, String str) throws C1417Xj {
        A09(abstractC1414Xg);
        A0A(c1410Xc);
        if (c1410Xc.A0O) {
            return this.A03.A02(z, c1410Xc, enumC1415Xh, str);
        }
        return A01(z, c1410Xc, enumC1415Xh, str);
    }

    public final void A0L(boolean z, C1410Xc c1410Xc, AbstractC1414Xg abstractC1414Xg, EnumC1415Xh enumC1415Xh, String str, InterfaceC1300Sn interfaceC1300Sn) throws Throwable {
        A09(abstractC1414Xg);
        if (c1410Xc.A0O) {
            this.A03.A0A(z, c1410Xc, enumC1415Xh, str, interfaceC1300Sn);
        } else {
            A0C(z, c1410Xc, enumC1415Xh, str, interfaceC1300Sn);
        }
    }
}
