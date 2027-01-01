package com.bytedance.sdk.openadsdk.core.ry.zb.sya;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.bytedance.adsdk.ugeno.lt;
import com.bytedance.adsdk.ugeno.zb.sya;
import com.bytedance.adsdk.zb.dj;
import com.bytedance.adsdk.zb.jc;
import com.bytedance.sdk.openadsdk.core.ry.lud;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends sya<zb> {
    private boolean ci;
    private boolean liq;
    protected ImageView.ScaleType nc;
    private boolean pg;
    protected HashMap<String, Bitmap> qt;
    private int sp;
    protected ImageView.ScaleType te;
    private boolean tpg;
    private String vbt;
    private float vy;
    protected String ycx;
    private float yw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ry.zb.sya.ycx$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class AnonymousClass1 implements dj {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.zb.dj
        public Bitmap ycx(final jc jcVar) {
            final String strYcx;
            if (jcVar == null) {
                return null;
            }
            String strJc = jcVar.jc();
            String strJw = jcVar.jw();
            if (!TextUtils.isEmpty(strJc) && TextUtils.isEmpty(strJw)) {
                strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(strJc, ((sya) ycx.this).dj);
            } else if (!TextUtils.isEmpty(strJw) && TextUtils.isEmpty(strJc)) {
                strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(strJw, ((sya) ycx.this).dj);
            } else if (TextUtils.isEmpty(strJw) || TextUtils.isEmpty(strJc)) {
                strYcx = null;
            } else {
                strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(strJc, ((sya) ycx.this).dj) + com.bytedance.adsdk.ugeno.dj.zb.ycx(strJw, ((sya) ycx.this).dj);
            }
            if (TextUtils.isEmpty(strYcx)) {
                return null;
            }
            Bitmap bitmap = ycx.this.qt.get(strYcx);
            if (bitmap != null) {
                return bitmap;
            }
            lt.ycx().zb().ycx(((sya) ycx.this).jw, strYcx, new com.bytedance.adsdk.ugeno.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.sya.ycx.1.1
                @Override // com.bytedance.adsdk.ugeno.zb.ycx
                public void ycx(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, jcVar.ycx(), jcVar.zb(), false);
                        ycx.this.qt.put(strYcx, bitmapCreateScaledBitmap);
                        fby.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.sya.ycx.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((zb) ((sya) ycx.this).lud).ycx(jcVar.fby(), bitmapCreateScaledBitmap);
                            }
                        });
                    }
                }
            });
            return ycx.this.qt.get(strYcx);
        }
    }

    public ycx(Context context) {
        super(context);
        this.vbt = "images";
        this.liq = true;
        this.yw = 1.0f;
        this.te = ImageView.ScaleType.FIT_CENTER;
        this.nc = ImageView.ScaleType.FIT_XY;
        this.qt = new HashMap<>();
    }

    private String ry(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("local")) {
            return "";
        }
        if (str.contains("shake_phone")) {
            return "lottie_json/shake_phone.json";
        }
        return str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "";
    }

    private ImageView.ScaleType syc(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
            case "none":
                return ImageView.ScaleType.CENTER;
            case "fit":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private ImageView.ScaleType xkz(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    public void dj() {
        T t = this.lud;
        if (t != 0) {
            ((zb) t).ycx();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public zb ycx() {
        zb zbVar = new zb(this.zb);
        zbVar.ycx(this);
        return zbVar;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "scaleMode":
                this.nc = syc(str2);
                break;
            case "scaleType":
                this.te = xkz(str2);
                break;
            case "progress":
                this.vy = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "imagePath":
                this.vbt = str2;
                break;
            case "autoReverse":
                this.pg = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, false);
                break;
            case "src":
                this.ycx = lud.ycx(str2);
                break;
            case "loop":
                if (!aeu()) {
                    this.ci = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, false);
                    break;
                } else {
                    this.sp = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0);
                    break;
                }
                break;
            case "speed":
                this.yw = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1.0f);
                break;
            case "autoPlay":
                this.tpg = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, false);
                break;
            case "autoplay":
                this.liq = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, true);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        ((zb) this.lud).setProgress(this.vy);
        if (this.yw <= 0.0f) {
            this.yw = 1.0f;
        }
        ((zb) this.lud).setSpeed(this.yw);
        if (this.ycx.startsWith("local")) {
            ((zb) this.lud).setAnimation(ry(this.ycx));
            ((zb) this.lud).setImageAssetsFolder(this.vbt);
        } else {
            ((zb) this.lud).setAnimationFromUrl(this.ycx);
        }
        ((zb) this.lud).setImageAssetDelegate(new AnonymousClass1());
        boolean zAeu = aeu();
        T t = this.lud;
        if (zAeu) {
            ((zb) t).setScaleType(this.nc);
        } else {
            ((zb) t).setScaleType(this.te);
        }
        boolean zAeu2 = aeu();
        T t2 = this.lud;
        if (zAeu2) {
            ((zb) t2).setRepeatCount(this.sp);
        } else {
            ((zb) t2).ycx(this.ci);
        }
        boolean zAeu3 = aeu();
        T t3 = this.lud;
        if (!zAeu3) {
            if (t3 != 0) {
                ((zb) t3).ycx();
            }
        } else {
            if (t3 == 0 || !this.liq) {
                return;
            }
            ((zb) t3).ycx();
        }
    }

    public void ycx(AnimatorListenerAdapter animatorListenerAdapter) {
        ((zb) this.lud).ycx(animatorListenerAdapter);
    }
}
