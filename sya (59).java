package com.bytedance.sdk.openadsdk.core.ry;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private float dy;
    private float ea;
    private boolean htf;
    private TextUtils.TruncateAt jc;
    private int jw;
    private int lud;
    private float ok;
    private float pmi;
    private int ry;
    private float syc;
    private Context uh;
    private int ul;
    private float wie;
    private boolean xkz;
    protected String ycx;
    protected int zb = -16777216;
    private float sya = 12.0f;
    private float dj = -1.0f;
    private int lt = Integer.MAX_VALUE;
    private int fby = 8388611;

    public sya(Context context, boolean z) {
        this.uh = context;
        this.htf = z;
    }

    private int dj(String str) {
        str.getClass();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    private void sya(com.bytedance.adsdk.ugeno.jc.lt.ycx ycxVar) {
        float f = this.ea;
        if (f <= 3.0f) {
            ycxVar.setLineSpacing(0.0f, f);
        } else if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(fby.ycx(this.uh, (f - (this.sya * 1.2f)) / 2.0f));
            ycxVar.setPadding(ycxVar.getPaddingLeft(), ycxVar.getPaddingTop() + iRound, ycxVar.getPaddingRight(), ycxVar.getPaddingBottom() + iRound);
            ycxVar.setLineHeight(Math.round(fby.ycx(this.uh, this.ea)));
        }
    }

    private int zb(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1178781136) {
            return str.equals(TtmlNode.ITALIC) ? 2 : 0;
        }
        if (iHashCode != -1039745817) {
            return (iHashCode == 3029637 && str.equals(TtmlNode.BOLD)) ? 1 : 0;
        }
        str.equals("normal");
        return 0;
    }

    public void ycx(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "shadowColor":
                this.ry = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                this.xkz = true;
                break;
            case "shadowOffsetX":
                this.syc = fby.ycx(this.uh, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.dy = fby.ycx(this.uh, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "textAlign":
                this.fby = ycx(str2);
                break;
            case "textColor":
                this.zb = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "textStyle":
                this.lud = zb(str2);
                break;
            case "shadowBlur":
                this.wie = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "textSize":
                this.sya = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "textDecoration":
                this.jw = dj(str2);
                break;
            case "fontWeight":
                float fYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, -1.0f);
                this.ok = fYcx;
                if (fYcx < 1.0f || fYcx > 1000.0f) {
                    this.ok = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.ea = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1.0f);
                break;
            case "text":
                this.ycx = str2;
                break;
            case "lines":
                this.ul = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0);
                break;
            case "ellipsis":
                this.jc = sya(str2);
                break;
            case "minTextSize":
                this.dj = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, -1.0f);
                break;
            case "maxLines":
                int iYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, Integer.MAX_VALUE);
                this.lt = iYcx > 0 ? iYcx : Integer.MAX_VALUE;
                break;
            case "letterSpacing":
                this.pmi = fby.ycx(this.uh, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
        }
    }

    private void zb(com.bytedance.adsdk.ugeno.jc.lt.ycx ycxVar) {
        ycxVar.setLineSpacing(0.0f, this.ea);
    }

    private void dj(com.bytedance.adsdk.ugeno.jc.lt.ycx ycxVar) {
        if (this.htf) {
            if (this.xkz) {
                float f = this.wie;
                if (f <= 0.0f) {
                    f = 1.0E-5f;
                }
                ycxVar.setShadowLayer(f, this.syc, this.dy, this.ry);
                return;
            }
            return;
        }
        ycxVar.setShadowLayer(this.wie, this.syc, this.dy, this.ry);
    }

    private TextUtils.TruncateAt sya(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    public void ycx(com.bytedance.adsdk.ugeno.jc.lt.ycx ycxVar) {
        if (ycxVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.ycx)) {
            ycxVar.setText(TextUtils.equals("null", this.ycx) ? "" : this.ycx);
        }
        ycxVar.setTextSize(1, this.sya);
        ycxVar.setMinTextSize(fby.ycx(this.uh, this.dj));
        ycxVar.setTextColor(this.zb);
        ycxVar.setGravity(this.fby);
        ycxVar.setLines(this.ul);
        ycxVar.setMaxLines(this.lt);
        int i2 = this.jw;
        if (i2 != Integer.MAX_VALUE) {
            ycxVar.setPaintFlags(i2);
        }
        ycxVar.setEllipsize(this.jc);
        if (this.ea > 0.0f) {
            if (this.htf) {
                sya(ycxVar);
            } else {
                zb(ycxVar);
            }
        }
        ycxVar.setTypeface(ycx((int) this.ok));
        dj(ycxVar);
        float fYcx = fby.ycx(this.uh, this.sya);
        if (fYcx > 0.0f) {
            ycxVar.setLetterSpacing(this.pmi / fYcx);
        }
        ycxVar.setIncludeFontPadding(false);
    }

    private int ycx(String str) {
        str.getClass();
        switch (str) {
            case "center":
                return 17;
            case "center_vertical":
                return 16;
            case "left":
                return 3;
            case "right":
                return 5;
            case "center_horizontal":
                return 1;
            default:
                return 3;
        }
    }

    private Typeface ycx(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Typeface.create(Typeface.DEFAULT, i2, false);
        }
        return i2 >= 700 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
    }
}
