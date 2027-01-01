package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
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
public final class FJ extends RelativeLayout implements InterfaceC2529rA {
    public static byte[] A02;
    public final C2067jY A00;
    public final C1027Hi A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 110);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{1, 11, 1, 6, 23, 31, 13, 16, 0, 29, 5, 1, 23, 0, 120, 122, 109, 112, 111, 112, 109, 96, 80, 116, 105, 117, 64, 69, 98, 78, 79, 85, 68, 89, 85, 118, 83, 64, 81, 81, 68, 83, 86, 89, 83, 69, 88, 94, 83, 25, 94, 89, 67, 82, 89, 67, 25, 86, 84, 67, 94, 88, 89, 25, 97, 126, 114, 96, 56, 40, 53, 45, 41, Utf8.REPLACEMENT_BYTE, 40, 15, 8, 22, 15, 10, 31, 10, 127, 120, 98, 115, 120, 98, 103, 98, 120, 127, 110, 101, 110, 121, 66, 83, 64, 65, 87, 119, 92, 81, 93, 86, 87, 86, 96, 116, 113, 0, 1, 11, 4, 26, 28, 28, 28, 27, 30, 12, 27, 8, 9, 36, 3, 30, 25, 12, 3, 14, 8, 62, 25, 12, 25, 8};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public final /* synthetic */ void onStart() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public final /* synthetic */ void onStop() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FJ(C2067jY c2067jY, C1027Hi c1027Hi) {
        super(c1027Hi);
        C1h.A09(c2067jY, A00(14, 12, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        C1h.A09(c1027Hi, A00(26, 16, 79));
        this.A00 = c2067jY;
        this.A01 = c1027Hi;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public final void ABc(Intent intent, Bundle bundle, C2067jY c2067jY) {
        C1h.A09(intent, A00(82, 6, 120));
        C1h.A09(c2067jY, A00(14, 12, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        String url = intent.getStringExtra(A00(68, 10, 52));
        if (url != null) {
            Uri uriA00 = AbstractC2420pP.A00(url);
            C1h.A08(uriA00, A00(96, 24, 92));
            this.A01.A0F().ALj();
            this.A01.A0F().A5F(A00(0, 14, 60));
            AbstractC2572rr.A00(this.A01.A0F().getId());
            Intent intent2 = new Intent(A00(42, 26, 89), uriA00);
            intent2.addFlags(268435456);
            getContext().startActivity(intent2);
        }
        c2067jY.finish(17);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public final void AGF(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public final void AGp(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public final void AKD(Bundle bundle) {
        C1h.A09(bundle, A00(120, 18, 3));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public String getCurrentClientToken() {
        return A00(0, 0, 107);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        C1h.A09(intent, A00(78, 4, 5));
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2529rA
    public final void onDestroy() {
    }

    public void setListener(InterfaceC2528r9 interfaceC2528r9) {
        C1h.A09(interfaceC2528r9, A00(88, 8, 101));
    }
}
