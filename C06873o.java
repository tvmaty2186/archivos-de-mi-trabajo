package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3o, reason: invalid class name and case insensitive filesystem */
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
public final class C06873o extends C0V implements InterfaceC06290l<String, Integer, Integer, AnonymousClass22> {
    public static byte[] A02;
    public final /* synthetic */ ViewOnClickListenerC0953El A00;
    public final /* synthetic */ C2319ng A01;

    static {
        A01();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06873o(C2319ng c2319ng, ViewOnClickListenerC0953El viewOnClickListenerC0953El) {
        super(3);
        this.A01 = c2319ng;
        this.A00 = viewOnClickListenerC0953El;
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{0, 12, -3, -5, 1, 10, 0, -5, -1, -3, 14, 0, -5, 12, 14, 11, 0, 17, -1, 16};
    }

    private final void A02(String str, int i2, int i3) {
        this.A01.A0F(this.A00, str, i2, i3);
        ViewOnClickListenerC0953El viewOnClickListenerC0953El = this.A00;
        if (viewOnClickListenerC0953El != null) {
            viewOnClickListenerC0953El.A0E(A00(0, 20, 127));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC06290l
    public final /* bridge */ /* synthetic */ AnonymousClass22 AB2(String str, Integer num, Integer num2) {
        A02(str, num.intValue(), num2.intValue());
        return AnonymousClass22.A01;
    }
}
