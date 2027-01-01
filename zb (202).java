package com.bytedance.adsdk.ugeno.jc.lt;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.bytedance.adsdk.ugeno.zb.sya;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends sya<ycx> {
    private int ci;

    @Deprecated
    private float cu;
    private float ff;
    private float hfd;

    @Deprecated
    private float kh;

    @Deprecated
    private TextUtils.TruncateAt liq;
    private boolean mue;
    private float nc;
    private float nq;
    private int pg;
    private float pyn;
    protected int qt;
    private float skm;
    private int sp;
    protected int te;
    private int tpg;
    private float vbt;
    private TextUtils.TruncateAt vy;
    protected String ycx;
    private float yw;
    private int yyc;

    public zb(Context context) {
        super(context);
        this.qt = -16777216;
        this.nc = 12.0f;
        this.vbt = -1.0f;
        this.pg = Integer.MAX_VALUE;
        this.sp = 8388611;
        this.vy = TextUtils.TruncateAt.END;
        this.yw = -1.0f;
        this.ff = 400.0f;
    }

    private void dj() {
        ((ycx) this.lud).setLineSpacing(0.0f, this.yw);
    }

    private int dy(String str) {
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

    private void jw() {
        float f = this.yw;
        if (f <= 3.0f) {
            ((ycx) this.lud).setLineSpacing(0.0f, f);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(fby.ycx(this.zb, (f - (this.nc * 1.2f)) / 2.0f));
            int paddingTop = ((ycx) this.lud).getPaddingTop() + iRound;
            int paddingBottom = ((ycx) this.lud).getPaddingBottom() + iRound;
            T t = this.lud;
            ((ycx) t).setPadding(((ycx) t).getPaddingLeft(), paddingTop, ((ycx) this.lud).getPaddingRight(), paddingBottom);
            ((ycx) this.lud).setLineHeight(Math.round(fby.ycx(this.zb, this.yw)));
        }
    }

    private int pmi(String str) {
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

    private TextUtils.TruncateAt ry(String str) {
        str.getClass();
        switch (str) {
            case "center":
                this.liq = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.liq = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.liq = TextUtils.TruncateAt.START;
                break;
            default:
                this.liq = null;
                break;
        }
        return this.liq;
    }

    private TextUtils.TruncateAt syc(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private int wie(String str) {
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

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public ycx ycx() {
        ycx ycxVar = new ycx(this.zb);
        ycxVar.ycx(this);
        return ycxVar;
    }

    public void xkz(String str) {
        this.ycx = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.ycx = "";
        }
        ((ycx) this.lud).setText(this.ycx);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "shadowRadius":
            case "shadowBlur":
                this.hfd = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "shadowColor":
                this.yyc = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                this.mue = true;
                break;
            case "shadowOffsetX":
                this.pyn = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.skm = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "textAlign":
                this.sp = wie(str2);
                break;
            case "textColor":
                this.qt = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "textStyle":
                this.te = dy(str2);
                break;
            case "textSize":
                this.nc = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "textDecoration":
                this.tpg = pmi(str2);
                break;
            case "shadowDx":
                this.kh = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "shadowDy":
                this.cu = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "fontWeight":
                float fYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, -1.0f);
                this.ff = fYcx;
                if (fYcx < 1.0f || fYcx > 1000.0f) {
                    this.ff = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.yw = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1.0f);
                break;
            case "text":
                this.ycx = str2;
                break;
            case "lines":
                this.ci = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0);
                break;
            case "ellipsis":
                this.vy = syc(str2);
                break;
            case "minTextSize":
                this.vbt = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, -1.0f);
                break;
            case "maxLines":
                int iYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, Integer.MAX_VALUE);
                this.pg = iYcx > 0 ? iYcx : Integer.MAX_VALUE;
                break;
            case "ellipsize":
                this.liq = ry(str2);
                break;
            case "letterSpacing":
                this.nq = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        if (TextUtils.equals("null", this.ycx)) {
            this.ycx = "";
        }
        xkz(this.ycx);
        ((ycx) this.lud).setTextSize(1, this.nc);
        ((ycx) this.lud).setTextColor(this.qt);
        ((ycx) this.lud).setLines(this.ci);
        ((ycx) this.lud).setMaxLines(this.pg);
        ((ycx) this.lud).setGravity(this.sp);
        ((ycx) this.lud).setIncludeFontPadding(false);
        ((ycx) this.lud).setMinTextSize(fby.ycx(this.zb, this.vbt));
        ycx(this.tpg);
        if (aeu()) {
            ycx(this.vy);
        } else {
            ycx(this.liq);
        }
        if (this.yw > 0.0f) {
            if (aeu()) {
                jw();
            } else {
                dj();
            }
        }
        ((ycx) this.lud).setBreakStrategy(0);
        if (!aeu()) {
            ((ycx) this.lud).setShadowLayer(this.hfd, this.kh, this.cu, this.yyc);
        } else if (this.mue) {
            if (this.hfd <= 0.0f) {
                this.hfd = 1.0E-5f;
            }
            ((ycx) this.lud).setShadowLayer(this.hfd, this.pyn, this.skm, this.yyc);
        }
        int i2 = this.te;
        if (i2 == 1) {
            ((ycx) this.lud).setTypeface(Typeface.DEFAULT, i2);
        } else if (Build.VERSION.SDK_INT >= 28) {
            ((ycx) this.lud).setTypeface(Typeface.create(Typeface.DEFAULT, (int) this.ff, i2 == 2));
        } else if (this.ff >= 500.0f) {
            ((ycx) this.lud).setTypeface(Typeface.DEFAULT, 1);
        }
        if (fby.ycx(this.zb, this.nc) > 0.0f) {
            ((ycx) this.lud).setLetterSpacing(this.nq / fby.ycx(this.zb, this.nc));
        }
    }

    public void ycx(int i2) {
        this.tpg = i2;
        if (i2 == Integer.MAX_VALUE) {
            return;
        }
        ((ycx) this.lud).setPaintFlags(i2);
    }

    public void ycx(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((ycx) this.lud).setEllipsize(truncateAt);
    }
}
