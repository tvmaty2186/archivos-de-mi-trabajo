package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C06833k extends AbstractC07325h {
    public static byte[] A03;
    public static String[] A04 = {"ikKBtYlS8EdGbd8Sq0odZDfnKoONzGS0", "DBn5Ocauyc7zo9ZGObGFJIKtaqVZxBSQ", "lm7EQ53jnO2V3HqlwmL25Q2MhvIqQm3f", "CWbrj9d1nRNP380gvlaxSmFYAfG3rwR8", "vQbY5", "jSDd3UBGb0rrzazSerBNNvLK", "fNekV3QJ4rl1LJIejAM1xLsHFOam23d9", "PNLhKgEBvYWcTJr0QfmKKMeNnWmRDpMq"};
    public GridLayout A00;
    public final C2758ur A01;
    public final C0892Cc A02;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-34, -36, -19, -22, -16, -18, -32, -25, -38, -15, -83, 14, 26, 11, 9, 13, 11, 28, 25, 31, 29, 15, 22, -48, -50, -41, -50, -37, -46, -52};
        if (A04[6].charAt(29) != '3') {
            throw new RuntimeException();
        }
        A04[1] = "2CnBTVnu05c3qC8r6cXLkJUhY8FNHlP8";
    }

    static {
        A03();
    }

    public C06833k(C2758ur c2758ur, String str, C0892Cc c0892Cc) {
        super(c2758ur, false, str, c0892Cc);
        this.A01 = c2758ur;
        this.A02 = c0892Cc;
    }

    public static GridLayout.LayoutParams A00(int i2, int i3, int i4, int i5, int i6) {
        GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams(new ViewGroup.MarginLayoutParams(i2, i3));
        layoutParams.rowSpec = GridLayout.spec(i4 / i5);
        layoutParams.columnSpec = GridLayout.spec(i4 % i5);
        A04(layoutParams, i4, i5, i6);
        return layoutParams;
    }

    private ImageView A01(int i2, int i3, int i4, int i5, int i6, final C2031iy c2031iy) {
        ImageView imageView = new ImageView(this.A01.A06());
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        AbstractC2495qc.A0O(imageView, Integer.MIN_VALUE);
        imageView.setLayoutParams(A00(i2, i3, i4, i5, i6));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.ls
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.A00.A1x(c2031iy, view);
            }
        });
        return imageView;
    }

    public static void A04(GridLayout.LayoutParams layoutParams, int i2, int i3, int i4) {
        int topMargin = i2 / i3;
        int i5 = i2 % i3;
        int leftMargin = i5 > 0 ? AbstractC2452pv.A01 : 0;
        int row = i3 - 1;
        int bottomMargin = i5 < row ? AbstractC2452pv.A01 : 0;
        int col = topMargin > 0 ? AbstractC2452pv.A01 : 0;
        int row2 = i4 - 1;
        int rightMargin = topMargin < row2 ? AbstractC2452pv.A01 : 0;
        layoutParams.setMargins(leftMargin, col, bottomMargin, rightMargin);
    }

    private void A05(GridLayout gridLayout, InterfaceC2028iv interfaceC2028iv, int index, int i2) {
        if (interfaceC2028iv.A7q() == null || interfaceC2028iv.A7q().isEmpty()) {
            return;
        }
        int[] iArrA1w = A1w(interfaceC2028iv.A97(), interfaceC2028iv.A8p(), i2 > 1 ? AbstractC2452pv.A0B : 0, i2);
        int i3 = iArrA1w[0];
        int i4 = iArrA1w[1];
        int i5 = 0;
        while (true) {
            int size = interfaceC2028iv.A7q().size();
            String[] strArr = A04;
            if (strArr[2].charAt(8) != strArr[3].charAt(8)) {
                throw new RuntimeException();
            }
            A04[0] = "2ARBnrZ1cEerP2LUfHum4n3Blmwa36s7";
            if (i5 < size) {
                C2031iy c2031iy = interfaceC2028iv.A7q().get(i5);
                ImageView imageViewA01 = A01(i3, i4, i5, i2, index, c2031iy);
                gridLayout.addView(imageViewA01);
                setImageUrl(imageViewA01, c2031iy.A06());
                i5++;
            } else {
                return;
            }
        }
    }

    private void A06(C2031iy c2031iy) {
        if (this.A01.A05().A2I() && c2031iy.A05() != null && A08(c2031iy)) {
            c2031iy.A05().AGa(c2031iy.A02());
        } else {
            A07(c2031iy);
        }
        this.A02.A0Y();
    }

    private void A07(C2031iy c2031iy) {
        if (this.A01.A05().A2K() && c2031iy.A03() != null) {
            A1q();
            setCTAInfo(c2031iy.A03().A0K(), c2031iy.A08());
            getCtaButton().A0E(A02(0, 11, 75));
            return;
        }
        String strA07 = c2031iy.A07();
        if (strA07 != null && !strA07.isEmpty()) {
            c2031iy.A04().A0F();
            c2031iy.A04().setClickUrl(strA07, c2031iy.A08());
        }
        ViewOnClickListenerC0953El viewOnClickListenerC0953ElA04 = c2031iy.A04();
        String productUrl = A02(11, 12, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        viewOnClickListenerC0953ElA04.A0E(productUrl);
    }

    private boolean A08(C2031iy c2031iy) {
        if (c2031iy.A03() == null || c2031iy.A03().A0K() == null) {
            return false;
        }
        C1804fE c1804fEA03 = c2031iy.A03();
        if (A04[1].length() != 32) {
            throw new RuntimeException();
        }
        A04[0] = "OoaFjyiLcTNH6IsRKncfqxguSLJA4cDe";
        String ctaUrl = c1804fEA03.A0K().A06();
        if (ctaUrl == null || ctaUrl.isEmpty()) {
            return false;
        }
        try {
            return C2210lu.A08(AbstractC2420pP.A00(ctaUrl)) != null;
        } catch (SecurityException e) {
            this.A01.A06().A08().ABz(A02(23, 7, 57), AbstractC2195lf.A2a, new C2196lg(e));
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07325h
    public final void A1t(C1027Hi c1027Hi) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07325h
    public final void A1u(C1027Hi c1027Hi, InterfaceC2028iv interfaceC2028iv) {
        int iCeil = (int) Math.ceil(Math.sqrt(interfaceC2028iv.A8p()));
        int columnCount = interfaceC2028iv.A8p();
        int iCeil2 = (int) Math.ceil(((double) columnCount) / ((double) iCeil));
        if (this.A00 != null) {
            removeView(this.A00);
        }
        ViewGroup.LayoutParams layoutParams = new GridLayout.LayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        GridLayout gridLayout = new GridLayout(c1027Hi);
        gridLayout.setRowCount(iCeil2);
        gridLayout.setColumnCount(iCeil);
        gridLayout.setUseDefaultMargins(false);
        gridLayout.setOrientation(1);
        gridLayout.setLayoutParams(layoutParams);
        addView(gridLayout);
        this.A00 = gridLayout;
        A05(gridLayout, interfaceC2028iv, iCeil2, iCeil);
    }

    public final /* synthetic */ void A1x(C2031iy c2031iy, View view) {
        A06(c2031iy);
    }

    private void setImageUrl(ImageView imageView, String str) {
        new AsyncTaskC0961Et(imageView, this.A01.A06()).A04().A06(new C7(this)).A07(str);
    }
}
