package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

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
public final class CE implements InterfaceC2668tP {
    public static byte[] A01;
    public final /* synthetic */ C2210lu A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-46, -57, -46, -54, -61, -1, -4, -10};
    }

    public CE(C2210lu c2210lu) {
        this.A00 = c2210lu;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGC(String str) {
        C1h.A09(str, A00(5, 3, 59));
        this.A00.A0F = false;
        C2659tG c2659tG = this.A00.A08;
        if (c2659tG != null) {
            c2659tG.setProgress(100);
            AbstractC2495qc.A0P(c2659tG, 8);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGE(String str) {
        C1h.A09(str, A00(5, 3, 59));
        this.A00.A0F = true;
        C2659tG c2659tG = this.A00.A08;
        if (c2659tG != null) {
            AbstractC2495qc.A0P(c2659tG, 0);
        }
        F8 f8 = this.A00.A07;
        if (f8 != null) {
            f8.setUrl(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGf(int i2) {
        C2659tG c2659tG;
        if (!this.A00.A0F || (c2659tG = this.A00.A08) == null) {
            return;
        }
        c2659tG.setProgress(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGi(String str) {
        C1h.A09(str, A00(0, 5, 15));
        F8 f8 = this.A00.A07;
        if (f8 != null) {
            f8.setTitle(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGl() {
    }
}
