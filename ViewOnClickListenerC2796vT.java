package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.vT, reason: case insensitive filesystem */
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
public final class ViewOnClickListenerC2796vT implements View.OnClickListener {
    public static byte[] A01;
    public static String[] A02 = {"lSBGV0KRRhhAHXO14Oeq", "virn7YiJ4qXUk6h2", "ZOOvTCYye1apYHGJTFPWFikvbRhfJSsY", "6hfctE0Zag31mxK5QRFpKawC3Tekf9Ca", "4tfRzWxWKIoAR6uYoUH9MSnQowcBDMob", "dKeDKE49emqnQ4LZs9melb0IV1QUNAj1", "cgplaZIOQiw4kluWRwCiVfcRbm0R4Od9", "7wipdldvlkBPaBSKhQUCW8O"};
    public final /* synthetic */ ViewOnClickListenerC0953El A00;

    public ViewOnClickListenerC2796vT(ViewOnClickListenerC0953El viewOnClickListenerC0953El) {
        this.A00 = viewOnClickListenerC0953El;
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{46, 55, 45, 44, 42, 59, 45, 60};
        if (A02[0].length() != 20) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[2] = "hHwoQQ94wJmAW3wuKGHjx3iA97JNTkpe";
        strArr[6] = "xzfwidmi03lBfkCNziR0tI48XZANGoKS";
    }

    static {
        A01();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            ViewOnClickListenerC0953El viewOnClickListenerC0953El = this.A00;
            if (viewOnClickListenerC0953El != null) {
                viewOnClickListenerC0953El.A0E(A00(0, 8, 126));
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
