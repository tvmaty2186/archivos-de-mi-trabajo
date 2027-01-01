package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0O, reason: invalid class name */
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
public final class C0O<E> extends AbstractC06180a<E> implements RandomAccess {
    public static byte[] A03;
    public int A00;
    public final int A01;
    public final AbstractC06180a<E> A02;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{15, 10, 16, 23};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0O(AbstractC06180a<? extends E> abstractC06180a, int i2, int i3) {
        C1h.A09(abstractC06180a, A00(0, 4, 90));
        this.A02 = abstractC06180a;
        this.A01 = i2;
        AbstractC06180a.A02.A05(this.A01, i3, this.A02.size());
        this.A00 = i3 - this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC06420y
    public final int A0C() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC06180a, java.util.List
    public final E get(int i2) {
        AbstractC06180a.A02.A03(i2, this.A00);
        return this.A02.get(this.A01 + i2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC06180a, java.util.List
    public final List<E> subList(int i2, int i3) {
        AbstractC06180a.A02.A05(i2, i3, this.A00);
        return new C0O(this.A02, this.A01 + i2, this.A01 + i3);
    }
}
