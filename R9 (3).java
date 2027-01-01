package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.androidx.media3.common.Timeline;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class R9 extends AbstractC1392Wi {
    public C1385Wa A00;

    public abstract Pair<C1223Ph[], RA[]> A0d(C1385Wa c1385Wa, int[][][] iArr, int[] iArr2, C1271Rk c1271Rk, Timeline timeline) throws AnonymousClass96;

    public static int A0Y(InterfaceC1222Pe[] interfaceC1222PeArr, U8 u8, int[] iArr, boolean z) throws AnonymousClass96 {
        int length = interfaceC1222PeArr.length;
        int formatSupportLevel = 0;
        int i2 = 1;
        for (int i3 = 0; i3 < bestRendererIndex; i3++) {
            InterfaceC1222Pe interfaceC1222Pe = interfaceC1222PeArr[i3];
            int iMax = 0;
            for (int bestFormatSupportLevel = 0; bestFormatSupportLevel < bestRendererIndex; bestFormatSupportLevel++) {
                int bestRendererIndex = interfaceC1222Pe.ALf(u8.A08(bestFormatSupportLevel));
                iMax = Math.max(iMax, PX.A03(bestRendererIndex));
            }
            int bestRendererIndex2 = iArr[i3];
            int bestRendererIndex3 = bestRendererIndex2 == 0 ? 1 : 0;
            if (iMax > formatSupportLevel || (iMax == formatSupportLevel && z && i2 == 0 && bestRendererIndex3 != 0)) {
                length = i3;
                formatSupportLevel = iMax;
                i2 = bestRendererIndex3;
            }
        }
        return length;
    }

    public static int[] A0Z(InterfaceC1222Pe interfaceC1222Pe, U8 u8) throws AnonymousClass96 {
        int[] iArr = new int[u8.A01];
        for (int i2 = 0; i2 < u8.A01; i2++) {
            iArr[i2] = interfaceC1222Pe.ALf(u8.A08(i2));
        }
        return iArr;
    }

    public static int[] A0a(InterfaceC1222Pe[] interfaceC1222PeArr) throws AnonymousClass96 {
        int[] iArr = new int[interfaceC1222PeArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr[i2] = interfaceC1222PeArr[i2].ALh();
        }
        return iArr;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1392Wi
    public final C1393Wj A0b(InterfaceC1222Pe[] interfaceC1222PeArr, RY ry, C1271Rk c1271Rk, Timeline timeline) throws AnonymousClass96 {
        int[] iArrA0Z;
        int[] iArr = new int[interfaceC1222PeArr.length + 1];
        U8[][] u8Arr = new U8[interfaceC1222PeArr.length + 1][];
        int[][][] iArr2 = new int[interfaceC1222PeArr.length + 1][][];
        for (int i2 = 0; i2 < u8Arr.length; i2++) {
            u8Arr[i2] = new U8[ry.A01];
            iArr2[i2] = new int[ry.A01][];
        }
        int[] iArrA0a = A0a(interfaceC1222PeArr);
        for (int i3 = 0; i3 < ry.A01; i3++) {
            U8 u8A05 = ry.A05(i3);
            int groupIndex = A0Y(interfaceC1222PeArr, u8A05, iArr, u8A05.A02 == 5);
            if (groupIndex == interfaceC1222PeArr.length) {
                iArrA0Z = new int[u8A05.A01];
            } else {
                iArrA0Z = A0Z(interfaceC1222PeArr[groupIndex], u8A05);
            }
            int i4 = iArr[groupIndex];
            u8Arr[groupIndex][i4] = u8A05;
            iArr2[groupIndex][i4] = iArrA0Z;
            iArr[groupIndex] = iArr[groupIndex] + 1;
        }
        RY[] ryArr = new RY[interfaceC1222PeArr.length];
        String[] strArr = new String[interfaceC1222PeArr.length];
        int[] iArr3 = new int[interfaceC1222PeArr.length];
        for (int i5 = 0; i5 < interfaceC1222PeArr.length; i5++) {
            int i6 = iArr[i5];
            ryArr[i5] = new RY((U8[]) N1.A1I(u8Arr[i5], i6));
            iArr2[i5] = (int[][]) N1.A1I(iArr2[i5], i6);
            strArr[i5] = interfaceC1222PeArr[i5].getName();
            iArr3[i5] = interfaceC1222PeArr[i5].AA0();
        }
        C1385Wa c1385Wa = new C1385Wa(strArr, iArr3, ryArr, iArrA0a, iArr2, new RY((U8[]) N1.A1I(u8Arr[interfaceC1222PeArr.length], iArr[interfaceC1222PeArr.length])));
        Pair<C1223Ph[], RA[]> pairA0d = A0d(c1385Wa, iArr2, iArrA0a, c1271Rk, timeline);
        return new C1393Wj((C1223Ph[]) pairA0d.first, (RA[]) pairA0d.second, AbstractC1389Wf.A00(c1385Wa, (InterfaceC1387Wc[]) pairA0d.second), c1385Wa);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1392Wi
    public final void A0c(Object obj) {
        this.A00 = (C1385Wa) obj;
    }
}
