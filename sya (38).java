package com.bytedance.sdk.openadsdk.jc;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.lud.ea;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import defpackage.l2c;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya implements dy {
    private dy sya;
    private final WeakReference<ImageView> ycx;
    private final String zb = "ImageLoaderToViewWrapper";

    private sya(ImageView imageView, dy dyVar) {
        this.ycx = new WeakReference<>(imageView);
        this.sya = dyVar;
    }

    @Override // com.bytedance.sdk.component.lud.dy
    public void ycx(ea eaVar) {
        final ImageView imageView = this.ycx.get();
        if (imageView != null) {
            final Object objZb = eaVar.zb();
            if (!(objZb instanceof Bitmap)) {
                if (objZb instanceof Drawable) {
                    if (yzp.lt()) {
                        ycx(objZb, imageView);
                        return;
                    } else {
                        syc.sya().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jc.sya.2
                            @Override // java.lang.Runnable
                            public void run() {
                                sya.this.ycx(objZb, imageView);
                            }
                        });
                        return;
                    }
                }
                return;
            }
            if (yzp.lt()) {
                imageView.setImageBitmap((Bitmap) objZb);
            } else {
                syc.sya().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jc.sya.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap((Bitmap) objZb);
                    }
                });
            }
            dy dyVar = this.sya;
            if (dyVar != null) {
                dyVar.ycx(eaVar);
            }
        }
    }

    private sya(ImageView imageView) {
        this.ycx = new WeakReference<>(imageView);
    }

    public static dy ycx(tn tnVar, String str, ImageView imageView) {
        return new zb(tnVar, str, new sya(imageView));
    }

    public static dy ycx(tn tnVar, String str, ImageView imageView, dy dyVar) {
        return new zb(tnVar, str, new sya(imageView, dyVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(Object obj, ImageView imageView) {
        if (Build.VERSION.SDK_INT >= 28 && l2c.r(obj)) {
            l2c.d(obj).start();
        }
        imageView.setImageDrawable((Drawable) obj);
    }

    @Override // com.bytedance.sdk.component.lud.dy
    public void ycx(int i2, String str, @Nullable Throwable th) {
        dy dyVar = this.sya;
        if (dyVar != null) {
            dyVar.ycx(i2, str, th);
        }
    }
}
