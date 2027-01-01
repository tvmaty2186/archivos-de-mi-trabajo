package com.bytedance.adsdk.ugeno.jc.ycx;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.fby.dj;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.bytedance.adsdk.ugeno.jc.lt.zb;
import com.bytedance.adsdk.ugeno.lt;
import com.bytedance.adsdk.ugeno.zb.sya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends zb {
    private String ci;
    private int liq;
    private String nc;
    private String pg;
    private int sp;
    private com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx tpg;
    private String vbt;
    private boolean vy;
    private boolean yw;

    public ycx(Context context) {
        super(context);
        this.vbt = "row";
    }

    private void dj() {
        if (TextUtils.isEmpty(this.nc)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setCompoundDrawables(null, null, null, null);
        if (!this.nc.startsWith("local://")) {
            lt.ycx().zb().ycx(this.jw, this.nc, new com.bytedance.adsdk.ugeno.zb.ycx() { // from class: com.bytedance.adsdk.ugeno.jc.ycx.ycx.1
                @Override // com.bytedance.adsdk.ugeno.zb.ycx
                public void ycx(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    fby.ycx(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jc.ycx.ycx.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ycx.this.zb(new BitmapDrawable(((sya) ycx.this).zb.getResources(), bitmap));
                        }
                    });
                }
            });
        } else {
            try {
                ry(this.nc.replace("local://", ""));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void dc() {
        super.dc();
        if (this.vy) {
            ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setTextColor(this.liq);
        }
        if (this.yw) {
            if (this.row) {
                ycx(this.tpg);
            } else {
                dj(this.sp);
            }
        }
    }

    public void ry(String str) {
        Context context = this.zb;
        zb(fby.ycx(context, dj.zb(context, str)));
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void sz() {
        super.sz();
        if (this.vy) {
            ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setTextColor(((zb) this).qt);
        }
        if (this.yw) {
            if (this.row) {
                ycx(this.f732jp);
            } else {
                dj(this.yzp);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb, com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "direction":
                this.vbt = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.liq = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                this.vy = true;
                break;
            case "image":
                this.nc = str2;
                break;
            case "highlightImage":
                this.pg = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.fby.ycx.sya(str2)) {
                    this.row = true;
                    this.tpg = com.bytedance.adsdk.ugeno.fby.ycx.zb(str2);
                } else {
                    this.sp = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                    this.row = false;
                }
                this.yw = true;
                break;
            case "highlightBackgroundImage":
                this.ci = str2;
                break;
        }
    }

    public void zb(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        String str = this.vbt;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
                    return;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
                    return;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
                    return;
                }
                break;
            case 113114:
                str.equals("row");
                break;
        }
        ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        dj();
        ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setGravity(17);
    }
}
