package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3i, reason: invalid class name and case insensitive filesystem */
/*  JADX ERROR: Error in decompile pass: KotlinMetadataDecompile
    java.lang.IllegalArgumentException: Provided Metadata instance does not have metadataVersion in it and therefore is malformed and cannot be read.
    	at kotlin.metadata.jvm.internal.JvmReadUtils.checkMetadataVersionForRead(JvmReadUtils.kt:79)
    	at kotlin.metadata.jvm.internal.JvmReadUtils.readMetadataImpl$kotlin_metadata_jvm(JvmReadUtils.kt:46)
    	at kotlin.metadata.jvm.KotlinClassMetadata$Companion.readLenient(KotlinClassMetadata.kt:418)
    	at jadx.plugins.kotlin.metadata.utils.KotlinMetadataExtKt.getKotlinClassMetadata(KotlinMetadataExt.kt:68)
    	at jadx.plugins.kotlin.metadata.utils.KmClassWrapper$Companion.getWrapper(KmClassWrapper.kt:31)
    	at jadx.plugins.kotlin.metadata.pass.KotlinMetadataDecompilePass.visit(KotlinMetadataDecompilePass.kt:33)
    */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C06813i extends AbstractC07325h {
    public static byte[] A02;
    public static final int A03;
    public static final C2143kn A04;
    public static final int A05;
    public final C2758ur A00;
    public final C0892Cc A01;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{-4, -6, 11, 8, 14, 12, -2, 5, -36, -6, 11, -3, -37, -2, 1, -6, 15, 2, 8, 11, -31, -2, 5, 9, -2, 11, 69, 78, 75, 71, 80, 86, 54, 81, 77, 71, 80, 8, 20, 19, 25, 10, 29, 25, -24, -19, -13, -28, -15, -32, -30, -13, -24, -11, -28, -52, -28, -29, -24, -32, -56, -19, -27, -18, -14, -29, -12, -29, -17, -11};
    }

    static {
        A03();
        A04 = new C2143kn(null);
        A05 = AbstractC2452pv.A06;
        A03 = AbstractC2452pv.A0C;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06813i(C2758ur c2758ur, String str, C0892Cc c0892Cc) {
        super(c2758ur, false, str, c0892Cc);
        C1h.A09(c2758ur, A02(64, 6, 14));
        C1h.A09(str, A02(26, 11, 110));
        C1h.A09(c0892Cc, A02(0, 26, 37));
        this.A00 = c2758ur;
        this.A01 = c0892Cc;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07325h
    public final void A1t(C1027Hi c1027Hi) {
        C1h.A09(c1027Hi, A02(37, 7, 49));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07325h
    public final void A1u(C1027Hi c1027Hi, InterfaceC2028iv interfaceC2028iv) {
        C1h.A09(c1027Hi, A02(37, 7, 49));
        C1h.A09(interfaceC2028iv, A02(44, 20, 11));
        List<C2031iy> listA7q = interfaceC2028iv.A7q();
        List<C2031iy> list = listA7q;
        if (list == null || list.isEmpty()) {
            return;
        }
        C2031iy c2031iy = listA7q.get(0);
        int screenWidth = (int) (Math.min(AbstractC2454px.A04.widthPixels, AbstractC2454px.A04.heightPixels) * 0.74f);
        RelativeLayout relativeLayout = new RelativeLayout(c1027Hi);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(screenWidth, (int) (screenWidth * 2.06f)));
        C2730uP c2730uP = new C2730uP(c1027Hi);
        c2730uP.setRadius(A05);
        c2730uP.setAdjustViewBounds(true);
        c2730uP.setScaleType(ImageView.ScaleType.CENTER_CROP);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        c2730uP.setLayoutParams(layoutParams);
        c2730uP.setOnClickListener(new ViewOnClickListenerC2121kQ(c2031iy, this));
        relativeLayout.addView(c2730uP);
        addView(relativeLayout);
        new AsyncTaskC0961Et(c2730uP, this.A00.A06()).A04().A06(new C6(this)).A07(c2031iy.A06());
    }
}
