package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1174Nf implements InterfaceC1452Yv {
    public static byte[] A0J;
    public static String[] A0K = {"956B0rVWYzAVb", "SbIZ0rKR7y0901w7FjKilC0lpDAn5Ge", "t8G", "vNF9lYBo1SJ7esJl3lcXtDT", "xg2v94Ydxs5", "Z3YFuJb7MJSE20", "zCvxtWnXSA9ynLiwgKA2Pux", "NjtG4AhR1Zqeb6h2S6Fu"};
    public static final InterfaceC1456Yz A0L;
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC1453Yw A03;
    public C1186Nr A04;
    public InterfaceC1671d3 A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final int A09;
    public final int A0A;
    public final SparseArray<InterfaceC1671d3> A0B;
    public final SparseBooleanArray A0C;
    public final SparseBooleanArray A0D;
    public final SparseIntArray A0E;
    public final C1153Mk A0F;
    public final C1664cw A0G;
    public final InterfaceC1668d0 A0H;
    public final List<C1161Ms> A0I;

    public static String A0D(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0J, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 26);
            if (A0K[1].length() != 31) {
                throw new RuntimeException();
            }
            A0K[0] = "6bR1fYVTQtlAc";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0G() {
        if (A0K[1].length() != 31) {
            throw new RuntimeException();
        }
        A0K[5] = "wl8EDwynIrkNhP";
        A0J = new byte[]{114, 80, 95, 95, 94, 69, 17, 87, 88, 95, 85, 17, 66, 72, 95, 82, 17, 83, 72, 69, 84, 31, 17, 124, 94, 66, 69, 17, 93, 88, 90, 84, 93, 72, 17, 95, 94, 69, 17, 80, 17, 101, 67, 80, 95, 66, 65, 94, 67, 69, 17, 98, 69, 67, 84, 80, 92, 31};
    }

    static {
        A0G();
        A0L = new InterfaceC1456Yz() { // from class: com.facebook.ads.redexgen.X.Nl
            @Override // com.facebook.ads.redexgen.X.InterfaceC1456Yz
            public final InterfaceC1452Yv[] A5w() {
                return C1174Nf.A0M();
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1456Yz
            public final /* synthetic */ InterfaceC1452Yv[] A5x(Uri uri, Map map) {
                return AbstractC1455Yy.A01(this, uri, map);
            }
        };
    }

    public C1174Nf() {
        this(0);
    }

    public C1174Nf(int i2) {
        this(1, i2, 112800);
    }

    public C1174Nf(int i2, int i3, int i4) {
        this(i2, new C1161Ms(0L), new OF(i3), i4);
    }

    public C1174Nf(int i2, C1161Ms c1161Ms, InterfaceC1668d0 interfaceC1668d0, int i3) {
        this.A0H = (InterfaceC1668d0) AbstractC1131Ln.A01(interfaceC1668d0);
        this.A0A = i3;
        this.A09 = i2;
        if (i2 == 1 || i2 == 2) {
            this.A0I = Collections.singletonList(c1161Ms);
        } else {
            this.A0I = new ArrayList();
            this.A0I.add(c1161Ms);
        }
        this.A0F = new C1153Mk(new byte[9400], 0);
        this.A0C = new SparseBooleanArray();
        this.A0D = new SparseBooleanArray();
        this.A0B = new SparseArray<>();
        this.A0E = new SparseIntArray();
        this.A0G = new C1664cw(i3);
        this.A03 = InterfaceC1453Yw.A00;
        this.A01 = -1;
        A0F();
    }

    private int A00() throws L9 {
        int iA09 = this.A0F.A09();
        int endOfPacket = this.A0F.A0A();
        int limit = AbstractC1672d4.A00(this.A0F.A0l(), iA09, endOfPacket);
        this.A0F.A0f(limit);
        int syncBytePosition = limit + 188;
        if (syncBytePosition > endOfPacket) {
            int searchStart = this.A00;
            this.A00 = searchStart + (limit - iA09);
            if (this.A09 == 2 && this.A00 > 376) {
                throw L9.A01(A0D(0, 58, 43), null);
            }
        } else {
            this.A00 = 0;
        }
        return syncBytePosition;
    }

    public static /* synthetic */ int A02(C1174Nf c1174Nf) {
        int i2 = c1174Nf.A02;
        c1174Nf.A02 = i2 + 1;
        return i2;
    }

    private void A0F() {
        this.A0C.clear();
        this.A0B.clear();
        SparseArray<InterfaceC1671d3> sparseArrayA5z = this.A0H.A5z();
        int size = sparseArrayA5z.size();
        for (int i2 = 0; i2 < size; i2++) {
            SparseArray<InterfaceC1671d3> sparseArray = this.A0B;
            int initialPayloadReadersSize = sparseArrayA5z.keyAt(i2);
            sparseArray.put(initialPayloadReadersSize, sparseArrayA5z.valueAt(i2));
        }
        this.A0B.put(0, new C1191Nw(new C1176Nh(this)));
        this.A05 = null;
    }

    private void A0H(long j) {
        if (!this.A06) {
            this.A06 = true;
            if (this.A0G.A08() != C.TIME_UNSET) {
                this.A04 = new C1186Nr(this.A0G.A09(), this.A0G.A08(), j, this.A01, this.A0A);
                this.A03.AKP(this.A04.A09());
            } else {
                this.A03.AKP(new Q4(this.A0G.A08()));
            }
        }
    }

    private boolean A0I(int i2) {
        return this.A09 == 2 || this.A08 || !this.A0D.get(i2, false);
    }

    private boolean A0J(Q9 q9) throws IOException {
        byte[] bArrA0l = this.A0F.A0l();
        if (9400 - this.A0F.A09() < 188) {
            int bytesLeft = this.A0F.A07();
            if (bytesLeft > 0) {
                System.arraycopy(bArrA0l, this.A0F.A09(), bArrA0l, 0, bytesLeft);
            }
            this.A0F.A0j(bArrA0l, bytesLeft);
        }
        while (this.A0F.A07() < 188) {
            int iA0A = this.A0F.A0A();
            int limit = q9.read(bArrA0l, iA0A, 9400 - iA0A);
            if (limit == -1) {
                return false;
            }
            this.A0F.A0e(iA0A + limit);
        }
        return true;
    }

    public static /* synthetic */ InterfaceC1452Yv[] A0M() {
        return new InterfaceC1452Yv[]{new C1174Nf()};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AAq(InterfaceC1453Yw interfaceC1453Yw) {
        this.A03 = interfaceC1453Yw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final int AIY(Q9 q9, ZH zh) throws IOException {
        InterfaceC1671d3 payloadReader;
        int i2;
        long inputLength = q9.A90();
        if (this.A08) {
            if (((inputLength == -1 || this.A09 == 2) ? false : true) && !this.A0G.A0A()) {
                return this.A0G.A07(q9, zh, this.A01);
            }
            A0H(inputLength);
            if (this.A07) {
                this.A07 = false;
                AKO(0L, 0L);
                if (q9.A9Q() != 0) {
                    zh.A00 = 0L;
                    return 1;
                }
            }
            if (this.A04 != null && this.A04.A0B()) {
                return this.A04.A08(q9, zh);
            }
        }
        if (!A0J(q9)) {
            return -1;
        }
        int endOfPacket = A00();
        int iA0A = this.A0F.A0A();
        if (endOfPacket > iA0A) {
            return 0;
        }
        int pid = this.A0F.A0C();
        if ((8388608 & pid) != 0) {
            this.A0F.A0f(endOfPacket);
            return 0;
        }
        int i3 = 4194304 & pid;
        if (A0K[2].length() == 32) {
            throw new RuntimeException();
        }
        A0K[2] = "UNKMKEU";
        int i4 = 0 | (i3 != 0 ? 1 : 0);
        int i5 = (2096896 & pid) >> 8;
        int tsPacketHeader = (pid & 32) != 0 ? 1 : 0;
        if ((pid & 16) != 0) {
            payloadReader = this.A0B.get(i5);
        } else {
            payloadReader = null;
        }
        if (payloadReader == null) {
            this.A0F.A0f(endOfPacket);
            return 0;
        }
        if (this.A09 != 2) {
            int i6 = pid & 15;
            int i7 = this.A0E.get(i5, i6 - 1);
            this.A0E.put(i5, i6);
            if (i7 == i6) {
                this.A0F.A0f(endOfPacket);
                return 0;
            }
            if (i6 != ((i7 + 1) & 15)) {
                payloadReader.AKN();
            }
        }
        if (tsPacketHeader != 0) {
            int iA0I = this.A0F.A0I();
            if ((this.A0F.A0I() & 64) != 0) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            i4 |= i2;
            this.A0F.A0g(iA0I - 1);
        }
        boolean z = this.A08;
        if (A0I(i5)) {
            this.A0F.A0e(endOfPacket);
            payloadReader.A5k(this.A0F, i4);
            this.A0F.A0e(iA0A);
        }
        if (this.A09 != 2 && !z && this.A08 && inputLength != -1) {
            this.A07 = true;
        }
        this.A0F.A0f(endOfPacket);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AIp() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AKO(long j, long j2) {
        AbstractC1131Ln.A08(this.A09 != 2);
        int size = this.A0I.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1161Ms timestampAdjuster = this.A0I.get(i2);
            boolean z = timestampAdjuster.A04() == C.TIME_UNSET;
            if (!z) {
                long jA02 = timestampAdjuster.A02();
                z = (jA02 == C.TIME_UNSET || jA02 == 0 || jA02 == j2) ? false : true;
            }
            if (z) {
                timestampAdjuster.A07(j2);
            }
        }
        if (j2 != 0 && this.A04 != null) {
            this.A04.A0A(j2);
        }
        this.A0F.A0d(0);
        this.A0E.clear();
        if (A0K[7].length() == 16) {
            throw new RuntimeException();
        }
        A0K[2] = "0BTDs03sCrjzNzUWiGLqTSnwhpE";
        for (int i3 = 0; i3 < this.A0B.size(); i3++) {
            this.A0B.valueAt(i3).AKN();
        }
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final boolean ALN(Q9 q9) throws IOException {
        byte[] bArrA0l = this.A0F.A0l();
        q9.AI6(bArrA0l, 0, 940);
        for (int i2 = 0; i2 < 188; i2++) {
            boolean isSyncBytePatternCorrect = true;
            for (int i3 = 0; i3 < 5; i3++) {
                int startPosCandidate = bArrA0l[(i3 * 188) + i2];
                if (startPosCandidate != 71) {
                    isSyncBytePatternCorrect = false;
                    break;
                }
            }
            if (isSyncBytePatternCorrect) {
                q9.ALL(i2);
                int startPosCandidate2 = A0K[1].length();
                if (startPosCandidate2 != 31) {
                    throw new RuntimeException();
                }
                String[] strArr = A0K;
                strArr[6] = "svTVFQuQE62xyiOn9gZyCok";
                strArr[3] = "B1uo6M0MU71UFPAJDEbaWx6";
                return true;
            }
        }
        return false;
    }
}
