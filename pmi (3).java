package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class pmi {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx();

        void ycx(com.bytedance.sdk.openadsdk.htf.ycx.zb zbVar);
    }

    public static Drawable ycx(byte[] bArr, int i2) {
        if (bArr == null || bArr.length <= 0) {
            return new ColorDrawable(0);
        }
        try {
            return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "cuMskgaecNOFWf9YgAGlOg==", "Wfc5kBCIZuOSS8Bcjh2l", 81);
            return new ColorDrawable(0);
        }
    }

    public static void ycx(com.bytedance.sdk.openadsdk.htf.ycx ycxVar, int i2, int i3, final ycx ycxVar2, String str, int i4) {
        Objects.toString(ycxVar);
        com.bytedance.sdk.openadsdk.htf.zb.zb().dj().ycx(ycxVar, new com.bytedance.sdk.openadsdk.htf.ycx.ycx.InterfaceC0136ycx() { // from class: com.bytedance.sdk.openadsdk.utils.pmi.1
            @Override // com.bytedance.sdk.openadsdk.htf.ycx.ycx.InterfaceC0136ycx
            public void ycx(String str2, com.bytedance.sdk.openadsdk.htf.ycx.zb zbVar) {
                ycx ycxVar3;
                if (zbVar.lud() && (ycxVar3 = ycxVar2) != null) {
                    ycxVar3.ycx(zbVar);
                    return;
                }
                ycx ycxVar4 = ycxVar2;
                if (ycxVar4 != null) {
                    ycxVar4.ycx();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.htf.ycx.ycx.InterfaceC0136ycx
            public void ycx(int i5, String str2, Throwable th) {
                ycx ycxVar3 = ycxVar2;
                if (ycxVar3 != null) {
                    ycxVar3.ycx();
                }
            }
        }, i2, i3, ImageView.ScaleType.CENTER_INSIDE, str, i4, null);
    }

    public static void ycx(com.bytedance.sdk.openadsdk.htf.ycx ycxVar, int i2, int i3, ycx ycxVar2, String str) {
        ycx(ycxVar, i2, i3, ycxVar2, str, 0);
    }
}
