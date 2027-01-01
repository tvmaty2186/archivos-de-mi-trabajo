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
public final class CC extends AbstractC2034j1 {
    public static byte[] A01;
    public final /* synthetic */ C2210lu A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{82, 69, 67, 89, 67, 76, 69, 82, 54, 73, 69, 87};
    }

    public CC(C2210lu c2210lu) {
        this.A00 = c2210lu;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2034j1
    public final void A0Q(C7O c7o, int i2, int i3) {
        AbstractC2017ik adapter;
        int iA0B;
        C1h.A09(c7o, A00(0, 12, 126));
        if (i2 == 0 || (adapter = c7o.getAdapter()) == null || (iA0B = adapter.A0B()) <= 1) {
            return;
        }
        int iComputeHorizontalScrollRange = c7o.computeHorizontalScrollRange();
        int itemCount = c7o.computeHorizontalScrollExtent();
        int currentScroll = iComputeHorizontalScrollRange - itemCount;
        if (currentScroll <= 0) {
            return;
        }
        int itemCount2 = c7o.computeHorizontalScrollOffset();
        float f = itemCount2 / currentScroll;
        int itemCount3 = iA0B - 1;
        int maxScroll = AbstractC06270j.A00(f * itemCount3);
        C2717uC c2717uC = this.A00.A0B;
        if (c2717uC != null) {
            c2717uC.setCurrentPosition(maxScroll);
        }
    }
}
