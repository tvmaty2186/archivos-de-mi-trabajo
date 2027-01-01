package com.bytedance.adsdk.ugeno.lt;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.android.flexbox.FlexItem;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt extends com.bytedance.adsdk.ugeno.zb.ycx<lud> {
    private int nc;
    private int pg;
    private int qt;
    private int te;
    private int vbt;

    public lt(Context context) {
        super(context);
    }

    private int dy(String str) {
        switch (str.hashCode()) {
            case -1881872635:
                str.equals("stretch");
                return 4;
            case -1720785339:
                return str.equals("baseline") ? 3 : 4;
            case -1364013995:
                return str.equals(TtmlNode.CENTER) ? 2 : 4;
            case 1384876188:
                return str.equals("flex_start") ? 0 : 4;
            case 1744442261:
                return str.equals("flex_end") ? 1 : 4;
            default:
                return 4;
        }
    }

    private int syc(String str) {
        str.getClass();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    private int wie(String str) {
        switch (str.hashCode()) {
            case -1881872635:
                str.equals("stretch");
                return 5;
            case -1364013995:
                return str.equals(TtmlNode.CENTER) ? 2 : 5;
            case -932331738:
                return str.equals("space_around") ? 4 : 5;
            case 1384876188:
                return str.equals("flex_start") ? 0 : 5;
            case 1682480591:
                return str.equals("space_between") ? 3 : 5;
            case 1744442261:
                return str.equals("flex_end") ? 1 : 5;
            default:
                return 5;
        }
    }

    private int xkz(String str) {
        str.getClass();
        return !str.equals("wrap") ? 0 : 1;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx jc() {
        return new ycx(this);
    }

    public int ry(String str) {
        str.getClass();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public lud ycx() {
        lud ludVar = new lud(this.zb);
        ludVar.ycx(this);
        return ludVar;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "alignItems":
                this.vbt = dy(str2);
                break;
            case "flexDirection":
                this.qt = ry(str2);
                break;
            case "alignContent":
                this.pg = wie(str2);
                break;
            case "flexWrap":
                this.te = xkz(str2);
                break;
            case "justifyContent":
                this.nc = syc(str2);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        ((lud) this.lud).setFlexDirection(this.qt);
        ((lud) this.lud).setFlexWrap(this.te);
        ((lud) this.lud).setJustifyContent(this.nc);
        ((lud) this.lud).setAlignItems(this.vbt);
        ((lud) this.lud).setAlignContent(this.pg);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx {
        public int aeu;
        public int av;
        public float bhi;
        public int hf;
        public int kgy;
        public float rmf;
        public int rmy;
        public float tru;
        public int xz;

        public ycx(com.bytedance.adsdk.ugeno.zb.ycx ycxVar) {
            super(ycxVar);
            this.hf = 1;
            this.tru = 0.0f;
            this.bhi = 0.0f;
            this.av = -1;
            this.rmf = -1.0f;
            this.aeu = -1;
            this.xz = -1;
            this.rmy = FlexItem.MAX_SIZE;
            this.kgy = FlexItem.MAX_SIZE;
        }

        private float dj(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        private int lud(String str) {
            str.getClass();
            switch (str) {
                case "stretch":
                    return 4;
                case "baseline":
                    return 3;
                case "center":
                    return 2;
                case "flex_start":
                    return 0;
                case "flex_end":
                    return 1;
                default:
                    return -1;
            }
        }

        private float sya(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx
        public String toString() {
            return "LayoutParams{mWidth=" + this.ycx + ", mHeight=" + this.zb + ", mMargin=" + this.lud + ", mMarginLeft=" + this.lt + ", mMarginRight=" + this.ul + ", mMarginTop=" + this.fby + ", mMarginBottom=" + this.jw + ", mParams=" + this.dv + ", mOrder=" + this.hf + ", mFlexGrow=" + this.tru + ", mFlexShrink=" + this.bhi + ", mAlignSelf=" + this.av + ", mFlexBasisPercent=" + this.rmf + ", mMinWidth=" + this.aeu + ", mMinHeight=" + this.xz + ", mMaxWidth=" + this.rmy + ", mMaxHeight=" + this.kgy + "} " + super.toString();
        }

        @Override // com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx
        public void ycx(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.ycx(context, str, str2);
            str.getClass();
            switch (str) {
                case "flexBasisPercent":
                    this.rmf = dj(str2);
                    break;
                case "order":
                    this.hf = ycx(str2);
                    break;
                case "flexShrink":
                    this.bhi = sya(str2);
                    break;
                case "flexGrow":
                    this.tru = zb(str2);
                    break;
                case "alignSelf":
                    this.av = lud(str2);
                    break;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx
        /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
        public lud.ycx ycx() {
            lud.ycx ycxVar = new lud.ycx((int) this.ycx, (int) this.zb);
            ((ViewGroup.MarginLayoutParams) ycxVar).leftMargin = (int) this.lt;
            ((ViewGroup.MarginLayoutParams) ycxVar).rightMargin = (int) this.ul;
            ((ViewGroup.MarginLayoutParams) ycxVar).topMargin = (int) this.fby;
            ((ViewGroup.MarginLayoutParams) ycxVar).bottomMargin = (int) this.jw;
            ycxVar.sya(this.hf);
            ycxVar.dj(this.av);
            ycxVar.ycx(this.tru);
            ycxVar.zb(this.bhi);
            ycxVar.sya(this.rmf);
            return ycxVar;
        }

        private float zb(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private int ycx(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
    }
}
