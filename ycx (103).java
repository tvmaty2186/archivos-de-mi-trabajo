package com.bytedance.sdk.openadsdk.core.ry.zb.ycx;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.bytedance.adsdk.ugeno.fby.sya;
import com.bytedance.adsdk.ugeno.jc.lt.zb;
import defpackage.k5c;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends zb {
    private String ci;
    private int cu;
    private int ff;
    private int hfd;
    private int kh;
    private int liq;
    private int mue;
    private String nc;
    private String pg;
    private int pyn;
    private int skm;
    private int sp;
    private int tpg;
    private String vbt;
    private int vy;
    private int yw;
    private int yyc;

    public ycx(Context context) {
        super(context);
        this.pg = "symbol";
        this.ci = "standard";
        this.sp = 2;
        this.tpg = Integer.MIN_VALUE;
        this.liq = Integer.MIN_VALUE;
        this.vy = Integer.MIN_VALUE;
        this.yw = Integer.MIN_VALUE;
        this.ff = Integer.MIN_VALUE;
        this.yyc = Integer.MIN_VALUE;
        this.mue = Integer.MIN_VALUE;
        this.kh = Integer.MIN_VALUE;
        this.cu = Integer.MIN_VALUE;
        this.pyn = Integer.MIN_VALUE;
        this.skm = Integer.MIN_VALUE;
        this.hfd = Integer.MIN_VALUE;
    }

    private int ry(String str) {
        str.getClass();
        switch (str) {
            case "narrowSymbol":
                return 3;
            case "symbol":
                return 2;
            case "code":
                return 1;
            case "name":
                return 4;
            default:
                return 2;
        }
    }

    private void sya(int i2, SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
        if (i2 != Integer.MIN_VALUE) {
            if (Build.VERSION.SDK_INT >= 28) {
                spannableStringBuilder.setSpan(new TypefaceSpan(Typeface.create(Typeface.DEFAULT, i2, ((zb) this).te == 2)), i3, i4, 33);
            } else if (i2 >= 500) {
                k5c.o(1, spannableStringBuilder, i3, i4, 33);
            }
        }
    }

    private int syc(String str) {
        str.getClass();
        if (str.equals("compact")) {
            return 2;
        }
        str.equals("standard");
        return 1;
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb
    public void xkz(String str) {
        super.xkz(str);
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb, com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "currencyDisplay":
                this.pg = str2;
                break;
            case "currencyTextColor":
                this.tpg = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "currencyFontWeight":
                int iYcx = sya.ycx(str2, -1);
                this.vy = iYcx;
                if (iYcx <= 0 || iYcx > 1000) {
                    this.vy = 400;
                    break;
                }
                break;
            case "precision":
                this.sp = sya.ycx(str2, 2);
                break;
            case "intFontWeight":
                int iYcx2 = sya.ycx(str2, -1);
                this.yyc = iYcx2;
                if (iYcx2 <= 0 || iYcx2 > 1000) {
                    this.yyc = 400;
                    break;
                }
                break;
            case "intTextSize":
                this.ff = sya.ycx(str2, Integer.MIN_VALUE);
                break;
            case "price":
                this.nc = str2;
                break;
            case "cptTextColor":
                this.pyn = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "intTextColor":
                this.yw = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "frcTextColor":
                this.mue = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "currency":
                this.vbt = str2;
                break;
            case "frcTextSize":
                this.kh = sya.ycx(str2, Integer.MIN_VALUE);
                break;
            case "frcFontWeight":
                int iYcx3 = sya.ycx(str2, -1);
                this.cu = iYcx3;
                if (iYcx3 <= 0 || iYcx3 > 1000) {
                    this.cu = 400;
                    break;
                }
                break;
            case "cptFontWeight":
                int iYcx4 = sya.ycx(str2, -1);
                this.hfd = iYcx4;
                if (iYcx4 <= 0 || iYcx4 > 1000) {
                    this.hfd = 400;
                    break;
                }
                break;
            case "notation":
                this.ci = str2;
                break;
            case "cptTextSize":
                this.skm = sya.ycx(str2, Integer.MIN_VALUE);
                break;
            case "currencyTextSize":
                this.liq = sya.ycx(str2, Integer.MIN_VALUE);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        try {
            if (!TextUtils.isEmpty(this.nc) && !TextUtils.isEmpty(this.vbt)) {
                List<com.bytedance.adsdk.ugeno.sya.sya> listZb = com.bytedance.adsdk.ugeno.sya.zb.zb(new BigDecimal(this.nc), this.vbt, Locale.getDefault(), ry(this.pg), syc(this.ci), this.sp);
                if (listZb == null || listZb.isEmpty()) {
                    return;
                }
                ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setText(ycx(listZb));
                return;
            }
            ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setText("");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqyI1a2FOJH7RmWPs/hwayat4=", "bskOgBGubMmDU+NYlAWXIV/pKIE=", "SesjkQau", 110);
            ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setText("");
        }
    }

    private void zb(int i2, SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
        if (i2 != Integer.MIN_VALUE) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i2, true), i3, i4, 33);
        }
    }

    private void ycx(int i2, SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
        if (i2 != Integer.MIN_VALUE) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), i3, i4, 33);
        }
    }

    private CharSequence ycx(List<com.bytedance.adsdk.ugeno.sya.sya> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (com.bytedance.adsdk.ugeno.sya.sya syaVar : list) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) syaVar.zb());
            int length2 = spannableStringBuilder.length();
            String strYcx = syaVar.ycx();
            strYcx.getClass();
            switch (strYcx) {
                case "fraction":
                    ycx(this.mue, spannableStringBuilder, length, length2);
                    zb(this.kh, spannableStringBuilder, length, length2);
                    sya(this.cu, spannableStringBuilder, length, length2);
                    break;
                case "currency":
                    ycx(this.tpg, spannableStringBuilder, length, length2);
                    zb(this.liq, spannableStringBuilder, length, length2);
                    sya(this.vy, spannableStringBuilder, length, length2);
                    break;
                case "compact":
                    ycx(this.pyn, spannableStringBuilder, length, length2);
                    zb(this.skm, spannableStringBuilder, length, length2);
                    sya(this.hfd, spannableStringBuilder, length, length2);
                    break;
                case "integer":
                    ycx(this.yw, spannableStringBuilder, length, length2);
                    zb(this.ff, spannableStringBuilder, length, length2);
                    sya(this.yyc, spannableStringBuilder, length, length2);
                    break;
            }
        }
        return spannableStringBuilder;
    }
}
