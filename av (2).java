package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import defpackage.l2c;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class av implements com.bytedance.sdk.component.lud.dy {
    private final WeakReference<ImageView> ycx;

    public av(ImageView imageView) {
        this.ycx = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.lud.dy
    public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
        ImageView imageView = this.ycx.get();
        if (imageView == null) {
            return;
        }
        try {
            Object objZb = eaVar.zb();
            if (objZb instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objZb);
                return;
            }
            if (!(objZb instanceof Drawable)) {
                imageView.setVisibility(8);
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && l2c.r(objZb)) {
                l2c.d(objZb).start();
            }
            imageView.setImageDrawable((Drawable) objZb);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aO8rkCqxaMCFZthciDKhJFfsLJYI", "VOAegAC/bNST", 45);
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.lud.dy
    public void ycx(int i2, String str, @Nullable Throwable th) {
        ImageView imageView = this.ycx.get();
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
