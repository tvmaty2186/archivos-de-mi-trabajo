package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dt, reason: case insensitive filesystem */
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
public final class C1722dt {
    public static byte[] A00;

    static {
        A01();
    }

    public /* synthetic */ C1722dt(AbstractC06501i abstractC06501i) {
        this();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{105, 101, 100, 126, 111, 114, 126, 38, 42, 48, 43, 49, 33, 42, 50, 43, 7, 36, 55, 105, 118, 123, 122, 112, 93, 126, 109};
    }

    public C1722dt() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A02(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    @JvmStatic
    public final C1721ds A04(C1027Hi c1027Hi, C0850Am c0850Am, int i2) {
        C1h.A09(c1027Hi, A00(0, 7, 54));
        C1h.A09(c0850Am, A00(7, 12, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
        C0850Am fullBar = new C0850Am(c1027Hi, i2);
        fullBar.A0A(AbstractC0960Es.A0g, C1721ds.A02, true);
        AbstractC2495qc.A0L(fullBar);
        fullBar.A09(i2);
        C1721ds container = new C1721ds(c1027Hi, fullBar, c0850Am);
        AbstractC2495qc.A0L(container);
        return container;
    }

    @JvmStatic
    public final C1721ds A05(C1027Hi c1027Hi, C0850Am c0850Am, int i2, int i3, int i4) {
        C1h.A09(c1027Hi, A00(0, 7, 54));
        C1h.A09(c0850Am, A00(19, 8, 35));
        C0850Am emptyBar = new C0850Am(c1027Hi, c0850Am.getCustomDuration());
        emptyBar.A0A(i2, i3, true);
        emptyBar.setPadding(0, 0, 0, 0);
        AbstractC2495qc.A0L(emptyBar);
        C1721ds c1721ds = new C1721ds(c1027Hi, c0850Am, emptyBar);
        AbstractC2495qc.A0H(1109, c1721ds);
        c1721ds.setLayoutParams(new RelativeLayout.LayoutParams(-1, i4));
        return c1721ds;
    }
}
