package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements View.OnLayoutChangeListener {
        private int sya;
        private final Drawable ycx;
        private int zb;

        public ycx(Drawable drawable) {
            this.ycx = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            int i10 = i4 - i2;
            int i11 = i5 - i3;
            if (i10 == this.zb && i11 == this.sya) {
                return;
            }
            this.zb = i10;
            this.sya = i11;
            this.ycx.setBounds(0, 0, i10, i11);
        }
    }

    public static void ycx(Activity activity, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (activity == null || tnVar == null || TextUtils.isEmpty(tnVar.rmf())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i2 = wie.doy;
            if (decorView.getTag(i2) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i2, Integer.valueOf(i2));
            Drawable drawableYcx = ycx(activity.getResources(), tnVar);
            if (drawableYcx == null) {
                return;
            }
            activity.getWindow().getDecorView().setForeground(drawableYcx);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euogmgGTf8KSRtZEpBSsOF78", "T/w0tAe4RtGFWNtclQ==", Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE);
            com.bytedance.sdk.component.utils.htf.sya("add overlay fail", th.getMessage());
        }
    }

    public static void ycx(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (viewGroup == null || tnVar == null || TextUtils.isEmpty(tnVar.rmf())) {
            return;
        }
        try {
            int i2 = wie.doy;
            if (viewGroup.getTag(i2) != null) {
                return;
            }
            viewGroup.setTag(i2, Integer.valueOf(i2));
            Drawable drawableYcx = ycx(viewGroup.getResources(), tnVar);
            if (drawableYcx == null) {
                return;
            }
            viewGroup.setForeground(drawableYcx);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euogmgGTf8KSRtZEpBSsOF78", "T/w0tAe4RtGFWNtclQ==", 71);
            com.bytedance.sdk.component.utils.htf.sya("add overlay fail", th.getMessage());
        }
    }

    @Nullable
    private static Drawable ycx(Resources resources, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        try {
            String strRmf = tnVar.rmf();
            if (TextUtils.isEmpty(strRmf)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strRmf, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euogmgGTf8KSRtZEpBSsOF78", "XOs5uhW5e8uBU/NPjQahKlfr", 138);
            return null;
        }
    }
}
