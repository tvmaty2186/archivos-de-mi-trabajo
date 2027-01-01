package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0950Ei implements InterfaceC2686th {
    public static String[] A01 = {"rUOW", "aWRz9w57BbjdFqiLlVKULgjEpPmZvoH8", "O5R7kQjl9dlEbTmOxFM", "RTTXt1XGjQ7lc0JJN4k", "YWk5sDvdVq4OrfH6uqkpvIufIX02K612", "riiCfbbpSiQJxVLfaMk0fOBGnO7a3bhl", "ebL4stdzD1kZZbdyPmGvoJkp8ONqczPZ", "XaKiFBuErPwArMTrVIzzCBiiyB1SWdBx"};
    public final WeakReference<C07596i> A00;

    public C0950Ei(C07596i c07596i) {
        this.A00 = new WeakReference<>(c07596i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2686th
    public final void AFA(C2685tg c2685tg) {
        C07596i c07596i = this.A00.get();
        if (c07596i != null) {
            Bitmap bitmapA00 = c2685tg.A00();
            String[] strArr = A01;
            if (strArr[4].charAt(12) != strArr[7].charAt(12)) {
                throw new RuntimeException();
            }
            A01[0] = "M8qO";
            c07596i.A04 = bitmapA00 != null;
            c07596i.A02();
        }
    }
}
