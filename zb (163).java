package com.bytedance.adsdk.zb.zb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.zb.dj;
import com.bytedance.adsdk.zb.jc;
import com.bytedance.adsdk.zb.lt.lt;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    private static final Object ycx = new Object();
    private dj dj;
    private final Map<String, jc> lud;
    private final String sya;
    private final Context zb;

    public zb(Drawable.Callback callback, String str, dj djVar, Map<String, jc> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.sya = str;
        } else {
            this.sya = str.concat("/");
        }
        this.lud = map;
        ycx(djVar);
        if (callback instanceof View) {
            this.zb = ((View) callback).getContext().getApplicationContext();
        } else {
            this.zb = null;
        }
    }

    private Bitmap zb(String str, Bitmap bitmap) {
        synchronized (ycx) {
            this.lud.get(str).ycx(bitmap);
        }
        return bitmap;
    }

    public Bitmap ycx(String str) {
        jc jcVar = this.lud.get(str);
        if (jcVar == null) {
            return null;
        }
        Bitmap bitmapEa = jcVar.ea();
        if (bitmapEa != null) {
            return bitmapEa;
        }
        dj djVar = this.dj;
        if (djVar != null) {
            return djVar.ycx(jcVar);
        }
        Context context = this.zb;
        if (context == null) {
            return null;
        }
        String strJw = jcVar.jw();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strJw.startsWith("data:") && strJw.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strJw.substring(strJw.indexOf(44) + 1), 0);
                return zb(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.sya)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.sya + strJw), null, options);
                if (bitmapDecodeStream == null) {
                    return null;
                }
                return zb(str, lt.ycx(bitmapDecodeStream, jcVar.ycx(), jcVar.zb()));
            } catch (IllegalArgumentException unused2) {
                return null;
            }
        } catch (IOException unused3) {
            return null;
        }
    }

    public Bitmap ycx(String str, Bitmap bitmap) {
        Map<String, jc> map = this.lud;
        if (bitmap == null) {
            jc jcVar = map.get(str);
            Bitmap bitmapEa = jcVar.ea();
            jcVar.ycx(null);
            return bitmapEa;
        }
        Bitmap bitmapEa2 = map.get(str).ea();
        zb(str, bitmap);
        return bitmapEa2;
    }

    public void ycx(dj djVar) {
        this.dj = djVar;
    }

    public boolean ycx(Context context) {
        return (context == null && this.zb == null) || this.zb.equals(context);
    }
}
