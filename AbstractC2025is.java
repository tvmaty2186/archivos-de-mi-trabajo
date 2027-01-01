package com.facebook.ads.redexgen.X;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.is, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2025is {
    public static byte[] A06;
    public static String[] A07 = {"wCFFy4v0UHolBGzubHhtaTK0KlaK5TU8", "WXL", "veTi", "n3", "rW28yUWMMTgiQlEcIz6smwE3e87Fn5Ax", "QU5acghFPGL2KQJts4swUt9W5A9MK8iM", "qIZlYUWuFA6tmX766BSANKSPkXlWbMWT", "RhPzJuizv3JTUr3AZhw4zLdz5ZpO"};
    public InterfaceC2023iq A04 = null;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05 = new ArrayList<>();
    public long A00 = 120;
    public long A03 = 120;
    public long A02 = 250;
    public long A01 = 250;

    public static String A08(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A06 = new byte[]{85, 84, 123, 84, 83, 87, 91, 78, 83, 85, 84, 73, 124, 83, 84, 83, 73, 82, 95, 94};
    }

    public abstract void A0H();

    public abstract void A0I();

    public abstract void A0L(AbstractC2047jE abstractC2047jE);

    public abstract boolean A0M();

    public abstract boolean A0N(AbstractC2047jE abstractC2047jE);

    public abstract boolean A0O(AbstractC2047jE abstractC2047jE, C2024ir c2024ir, C2024ir c2024ir2);

    public abstract boolean A0P(AbstractC2047jE abstractC2047jE, C2024ir c2024ir, C2024ir c2024ir2);

    public abstract boolean A0Q(AbstractC2047jE abstractC2047jE, C2024ir c2024ir, C2024ir c2024ir2);

    public abstract boolean A0R(AbstractC2047jE abstractC2047jE, AbstractC2047jE abstractC2047jE2, C2024ir c2024ir, C2024ir c2024ir2);

    static {
        A09();
    }

    public static int A06(AbstractC2047jE abstractC2047jE) {
        int i2 = abstractC2047jE.A0C & 14;
        if (abstractC2047jE.A0m()) {
            return 4;
        }
        int flags = i2 & 4;
        if (flags == 0) {
            int iA0U = abstractC2047jE.A0U();
            int iA0R = abstractC2047jE.A0R();
            String[] strArr = A07;
            String str = strArr[3];
            String str2 = strArr[1];
            int oldPos = str.length();
            int flags2 = str2.length();
            if (oldPos == flags2) {
                throw new RuntimeException();
            }
            A07[0] = "z6mPnscAmNwlAliMzxZ9cFQDVALsWjfG";
            if (iA0U != -1 && iA0R != -1 && iA0U != iA0R) {
                return i2 | VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            }
            return i2;
        }
        return i2;
    }

    private final C2024ir A07() {
        return new C2024ir();
    }

    public final long A0A() {
        return this.A00;
    }

    public final long A0B() {
        return this.A01;
    }

    public final long A0C() {
        return this.A02;
    }

    public final long A0D() {
        return this.A03;
    }

    public final C2024ir A0E(C2044jB c2044jB, AbstractC2047jE abstractC2047jE) {
        return A07().A01(abstractC2047jE);
    }

    public final C2024ir A0F(C2044jB c2044jB, AbstractC2047jE abstractC2047jE, int i2, List<Object> payloads) {
        return A07().A01(abstractC2047jE);
    }

    public final void A0G() {
        int count = this.A05.size();
        if (0 < count) {
            this.A05.get(0);
            throw new NullPointerException(A08(0, 20, 16));
        }
        this.A05.clear();
    }

    public final void A0J(InterfaceC2023iq interfaceC2023iq) {
        this.A04 = interfaceC2023iq;
    }

    public final void A0K(AbstractC2047jE abstractC2047jE) {
        if (this.A04 != null) {
            this.A04.ADr(abstractC2047jE);
        }
    }

    public boolean A0S(AbstractC2047jE abstractC2047jE, List<Object> payloads) {
        return A0N(abstractC2047jE);
    }
}
