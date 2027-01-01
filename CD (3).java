package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import com.applovin.shadow.okio.Utf8;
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
public final class CD extends AbstractC2026it {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 127);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{33, 59, 58, 28, 43, 45, 58, 74, 91, 72, 95, 84, 78, 56, Utf8.REPLACEMENT_BYTE, 42, Utf8.REPLACEMENT_BYTE, 46, 58, 37, 41, 59};
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2026it
    public final void A02(Rect rect, View view, C7O c7o, C2044jB c2044jB) {
        C1h.A09(rect, A00(0, 7, 49));
        C1h.A09(view, A00(18, 4, 51));
        C1h.A09(c7o, A00(7, 6, 69));
        C1h.A09(c2044jB, A00(13, 5, 52));
        int iA1C = c7o.A1C(view);
        AbstractC2017ik adapter = c7o.getAdapter();
        int itemCount = adapter != null ? adapter.A0B() : 0;
        int position = AbstractC2452pv.A0K;
        if (iA1C != 0) {
            position /= 2;
        }
        rect.left = position;
        rect.right = iA1C == itemCount + (-1) ? AbstractC2452pv.A0K : AbstractC2452pv.A0K / 2;
    }
}
