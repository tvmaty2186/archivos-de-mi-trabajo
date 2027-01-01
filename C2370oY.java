package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oY, reason: case insensitive filesystem */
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
public final class C2370oY {
    public static byte[] A00;
    public static final C2370oY A01;

    static {
        A02();
        A01 = new C2370oY();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{-30, -14, -17, -9, -13, -27, -14, -44, -7, -16, -27, -70, -58, -59, -53, -68, -49, -53};
    }

    @JvmStatic
    public static final EnumC2368oW A00(EnumC2372oa enumC2372oa, Context context) {
        C1h.A09(enumC2372oa, A01(0, 11, 92));
        C1h.A09(context, A01(11, 7, 51));
        switch (C2369oX.A00[enumC2372oa.ordinal()]) {
            case 1:
                return EnumC2368oW.A04;
            case 2:
                return A03(context) ? EnumC2368oW.A03 : EnumC2368oW.A05;
            case 3:
                return A03(context) ? EnumC2368oW.A03 : EnumC2368oW.A04;
            case 4:
                return EnumC2368oW.A05;
            default:
                throw new AnonymousClass28();
        }
    }

    @JvmStatic
    public static final boolean A03(Context context) {
        C1h.A09(context, A01(11, 7, 51));
        return IO.A00(context) == 0;
    }
}
