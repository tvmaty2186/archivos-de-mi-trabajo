package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.k7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2102k7 {
    public static byte[] A05;
    public final Handler A00;
    public final InterfaceC2103k8 A01;
    public final C1027Hi A02;
    public final ExecutorService A03;
    public final boolean A04;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{59, 57, 50, 57, 46, 53, Utf8.REPLACEMENT_BYTE};
    }

    public C2102k7(C1027Hi c1027Hi, InterfaceC2103k8 interfaceC2103k8, boolean z) {
        this.A03 = Executors.newSingleThreadExecutor();
        this.A00 = new Handler(Looper.getMainLooper());
        this.A02 = c1027Hi;
        this.A01 = interfaceC2103k8;
        this.A04 = z;
    }

    public /* synthetic */ C2102k7(C1027Hi c1027Hi, InterfaceC2103k8 interfaceC2103k8, boolean z, I4 i4) {
        this(c1027Hi, interfaceC2103k8, z);
    }

    private Drawable A00(C2104k9... c2104k9Arr) {
        if (c2104k9Arr == null || c2104k9Arr.length < 1) {
            return null;
        }
        String url = c2104k9Arr[0].A01;
        String str = c2104k9Arr[0].A00;
        Bitmap bitmapA0O = null;
        try {
            bitmapA0O = new C2155kz(this.A02).A0O(url, -1, -1);
        } catch (Throwable th) {
            this.A02.A08().ABz(A01(0, 7, 42), AbstractC2195lf.A1V, new C2196lg(th));
        }
        if (bitmapA0O == null) {
            return null;
        }
        return GT.A05(this.A02, bitmapA0O, this.A04, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public void A04(Drawable drawable) {
        this.A01.AFB(drawable);
    }

    public final void A05(final C2104k9... c2104k9Arr) {
        this.A03.execute(new Runnable() { // from class: com.facebook.ads.redexgen.X.k6
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A06(c2104k9Arr);
            }
        });
    }

    public final /* synthetic */ void A06(C2104k9[] c2104k9Arr) {
        final Drawable drawableA00 = A00(c2104k9Arr);
        this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.k5
            @Override // java.lang.Runnable
            public final void run() {
                this.A01.A04(drawableA00);
            }
        });
    }
}
