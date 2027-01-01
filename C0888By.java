package com.facebook.ads.redexgen.X;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseBooleanArray;
import android.widget.ImageView;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.By, reason: case insensitive filesystem */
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
public final class C0888By extends AbstractC2047jE {
    public static byte[] A0C;
    public static final C1985iC A0D;
    public AbstractC1609c3 A00;
    public C1608c2 A01;
    public final SparseBooleanArray A02;
    public final ImageView A03;
    public final C1819fT A04;
    public final C1027Hi A05;
    public final InterfaceC2293nG A06;
    public final C2486qT A07;
    public final C1608c2 A08;
    public final String A09;
    public final InterfaceC06300m<Map<String, String>, AnonymousClass22> A0A;
    public final boolean A0B;

    static {
        A09();
        A0D = new C1985iC(null);
    }

    public static String A07(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 46);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0C = new byte[]{9, 12, -19, 30, 13, 22, 28, -11, 9, 22, 9, 15, 13, 26, -86, -88, -71, -85, -112, -75, -83, -74, -105, -107, -90, -104, -89, 125, -95, -92, -90, -103, -89, -89, -99, -93, -94, -89, -18, -9, -12, -16, -7, -1, -33, -6, -10, -16, -7, -75, -63, -64, -58, -73, -54, -58, -78, -74, -86, -80, -82, -97, -78, -82, -64, -19, -20, -63, -22, -25, -31, -23, -30, -45, -28, -41, -32, -26, -56, -37, -41, -23, -45, -44, -37, -34, -37, -26, -21, -75, -38, -41, -43, -35, -41, -28, -24, -29, -23, -41, -36, -72, -43, -24, -43, -58, -39, -41, -29, -26, -40, -39, -26};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0888By(ImageView imageView, C1027Hi c1027Hi, SparseBooleanArray sparseBooleanArray, C1608c2 c1608c2, InterfaceC2293nG interfaceC2293nG, C2486qT c2486qT, String str, C1819fT c1819fT, InterfaceC06300m<? super Map<String, String>, AnonymousClass22> interfaceC06300m, boolean z) {
        super(imageView);
        C1h.A09(imageView, A07(56, 9, 27));
        C1h.A09(c1027Hi, A07(49, 7, 36));
        C1h.A09(sparseBooleanArray, A07(22, 16, 6));
        C1h.A09(c1608c2, A07(72, 24, 68));
        C1h.A09(interfaceC2293nG, A07(0, 14, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE));
        C1h.A09(c2486qT, A07(96, 17, 70));
        C1h.A09(str, A07(38, 11, 93));
        this.A03 = imageView;
        this.A05 = c1027Hi;
        this.A02 = sparseBooleanArray;
        this.A08 = c1608c2;
        this.A06 = interfaceC2293nG;
        this.A07 = c2486qT;
        this.A09 = str;
        this.A04 = c1819fT;
        this.A0A = interfaceC06300m;
        this.A0B = z;
    }

    private final void A0A(C2031iy c2031iy, AsyncTaskC0961Et asyncTaskC0961Et) {
        if (!this.A0B || this.A02.get(c2031iy.A02())) {
            return;
        }
        C1608c2 checker = this.A01;
        if (checker != null) {
            checker.A0V();
            this.A01 = null;
        }
        this.A00 = new C0(this, c2031iy, c2031iy.A08());
        C1608c2 c1608c2 = new C1608c2(this.A03, 10, new WeakReference(this.A00), this.A05);
        c1608c2.A0Y(false);
        c1608c2.A0W(100);
        c1608c2.A0X(100);
        this.A01 = c1608c2;
        asyncTaskC0961Et.A06(new C0889Bz(c2031iy, this));
    }

    public final void A0w() {
        C1608c2 c1608c2 = this.A01;
        if (c1608c2 != null) {
            c1608c2.A0V();
        }
        this.A01 = null;
        this.A00 = null;
    }

    public final void A0x(C2031iy c2031iy, boolean z, InterfaceC06310n<AnonymousClass22> interfaceC06310n) {
        C1h.A09(c2031iy, A07(14, 8, 25));
        C1h.A09(interfaceC06310n, A07(65, 7, 80));
        InterfaceC06300m<Map<String, String>, AnonymousClass22> interfaceC06300m = this.A0A;
        if (interfaceC06300m != null) {
            interfaceC06300m.AB1(c2031iy.A08());
        }
        AsyncTaskC0961Et asyncTaskC0961Et = new AsyncTaskC0961Et(this.A03, this.A05);
        A0A(c2031iy, asyncTaskC0961Et);
        asyncTaskC0961Et.A07(c2031iy.A06());
        if (z) {
            this.A03.setPadding(AbstractC2452pv.A0K, AbstractC2452pv.A0K, AbstractC2452pv.A0K, AbstractC2452pv.A0K);
            this.A03.setCropToPadding(true);
            AbstractC2495qc.A0W(this.A03, new ColorDrawable(-15173646));
        } else {
            this.A03.setPadding(0, 0, 0, 0);
            this.A03.setCropToPadding(false);
            AbstractC2495qc.A0W(this.A03, new ColorDrawable(0));
        }
        this.A03.setOnClickListener(new ViewOnClickListenerC1982i9(interfaceC06310n));
    }
}
