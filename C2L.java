package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2L, reason: invalid class name */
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
public final class C2L {
    public static byte[] A03;
    public static final C2M A04;
    public static final C2L A05 = null;
    public final AnonymousClass13 A00;
    public final C06582e A01;
    public final C06572b A02;

    static {
        A01();
        A04 = new C2M(null);
    }

    public /* synthetic */ C2L(AnonymousClass13 anonymousClass13, C2j c2j, C06572b c06572b, C06582e c06582e, AbstractC06501i abstractC06501i) {
        this(anonymousClass13, c2j, c06572b, c06582e);
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{2, 3, -8, -7, -87, -103, -105, -92, -126, -97, -87, -86, -101, -92, -101, -88, 21, 8, 4, 22, 15, 14, 8, 13, 19, -29, 0, 19, 0};
    }

    public C2L(AnonymousClass13 anonymousClass13, C2j c2j, C06572b c06572b, C06582e c06582e) {
        this.A00 = anonymousClass13;
        this.A02 = c06572b;
        this.A01 = c06582e;
        final C06572b c06572b2 = this.A02;
        c2j.A05(new InterfaceC06592k(c06572b2) { // from class: com.facebook.ads.redexgen.X.10
            public static byte[] A01;
            public final C06572b A00;

            static {
                A01();
            }

            public static String A00(int i2, int i3, int i4) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
                for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
                    bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 34);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{-33, -56, -37, -41, -23, -30, -31, -37, -32, -26, -59, -43, -45, -32, -32, -41, -28};
            }

            {
                C1h.A09(c06572b2, A00(0, 17, 80));
                this.A00 = c06572b2;
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC06592k
            public final void onStart() {
                this.A00.A0G();
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC06592k
            public final void onStop() {
                this.A00.A0F();
            }
        });
    }

    public static /* synthetic */ void A02(C2L c2l, C2K c2k, C06732y c06732y, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c06732y = null;
        }
        c2l.A05(c2k, c06732y);
    }

    public final void A03(C2i c2i) {
        this.A02.A0H(c2i);
    }

    public final void A04(C2f c2f) {
        C1h.A09(c2f, A00(4, 12, 19));
        this.A02.A0I(c2f);
    }

    public final void A05(C2K c2k, C06732y c06732y) {
        C1h.A09(c2k, A00(0, 4, 113));
        if (this.A00.A01 && c06732y != null) {
            this.A01.A08(c2k, c06732y);
        } else {
            this.A01.A07(c2k);
        }
    }

    public final void A06(C2K c2k, C06732y c06732y, C06602l<?, ?> c06602l) {
        C1h.A09(c2k, A00(0, 4, 113));
        C1h.A09(c06602l, A00(16, 13, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        if (this.A00.A01 && c06732y != null) {
            this.A01.A09(c2k, c06732y, c06602l);
        } else {
            this.A01.A0A(c2k, c06602l);
        }
    }

    public final void A07(C2K c2k, C06602l<?, ?> c06602l) {
        C1h.A09(c2k, A00(0, 4, 113));
        C1h.A09(c06602l, A00(16, 13, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        A06(c2k, null, c06602l);
    }
}
