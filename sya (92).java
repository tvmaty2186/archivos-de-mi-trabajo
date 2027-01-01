package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dj.ul;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ea;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private int dj;
    private int lt;
    private int lud;
    Paint ycx;
    Path zb = new Path();
    Path sya = new Path();

    public sya() {
        Paint paint = new Paint();
        this.ycx = paint;
        paint.setAntiAlias(true);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0154  */
    public void ycx(Canvas canvas, IAnimation iAnimation, View view) {
        int iIntValue;
        int iIntValue2;
        float[] fArrZb;
        String str;
        if (iAnimation.getRippleValue() != 0.0f) {
            if (com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya() != null) {
                String str2 = "";
                try {
                    str = (String) view.getTag(2097610712);
                    try {
                        fArrZb = ul.zb(str);
                    } catch (Exception e) {
                        e = e;
                        str2 = str;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mWQ9JK", "euAkmAKoYMiOfcVcnAGlOg==", "VOAJhwKr", 42);
                        fArrZb = null;
                        str = str2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                if (str.startsWith(SubSlotAdStatusManager.SPLIT_S)) {
                    this.ycx.setColor(Color.parseColor(str));
                    this.ycx.setAlpha(90);
                } else if (fArrZb != null) {
                    this.ycx.setColor(com.bytedance.sdk.component.adexpress.dj.ul.ycx((1.0f - iAnimation.getRippleValue()) * fArrZb[3], fArrZb[0] / 256.0f, fArrZb[1] / 256.0f, fArrZb[2] / 256.0f));
                }
            }
            ((ViewGroup) view.getParent()).setClipChildren(true);
            int i2 = this.dj;
            int i3 = this.lud;
            canvas.drawCircle(i2, i3, iAnimation.getRippleValue() * Math.min(i2, i3) * 2, this.ycx);
        }
        if (iAnimation.getShineValue() != 0.0f) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).setClipChildren(true);
            }
            if (view.getParent().getParent() != null) {
                ((ViewGroup) view.getParent().getParent()).setClipChildren(true);
            }
            this.zb.reset();
            try {
                iIntValue2 = ((Integer) view.getTag(2097610711)).intValue();
            } catch (Exception e3) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mWQ9JK", "euAkmAKoYMiOfcVcnAGlOg==", "VOAJhwKr", 67);
                iIntValue2 = 0;
            }
            if (iIntValue2 >= 0) {
                int shineValue = ((int) (iAnimation.getShineValue() * ((this.lud * 2) + ((iIntValue2 * 2) + (this.dj * 4))))) - ((this.lud * 2) + iIntValue2);
                float f = shineValue;
                int i4 = this.lud;
                this.ycx.setShader(new LinearGradient(f, 0.0f, ((iIntValue2 + i4) / 2) + shineValue, i4 / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
                this.ycx.setStrokeWidth(this.dj * 2);
                Path path = this.sya;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                int i5 = shineValue + iIntValue2;
                int i6 = this.lud;
                canvas.drawLine(f, 0.0f, i5 + i6, i6, this.ycx);
            }
        }
        if (iAnimation.getMarqueeValue() != 0.0f) {
            try {
                iIntValue = ((Integer) view.getTag(2097610709)).intValue();
            } catch (Exception e4) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mWQ9JK", "euAkmAKoYMiOfcVcnAGlOg==", "VOAJhwKr", 89);
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                this.zb.reset();
                this.zb.moveTo(0.0f, 0.0f);
                this.zb.lineTo(this.dj * 2, 0.0f);
                this.zb.lineTo(this.dj * 2, this.lud * 2);
                this.zb.lineTo(0.0f, this.lud * 2);
                this.zb.lineTo(0.0f, 0.0f);
                this.ycx.setShader(new LinearGradient(0.0f, 0.0f, this.dj * 2, this.lud * 2, new int[]{(int) (iAnimation.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - iAnimation.getMarqueeValue()) * (-65536.0f))}, (float[]) null, Shader.TileMode.CLAMP));
                this.ycx.setColor(-65536);
                this.ycx.setStyle(Paint.Style.STROKE);
                this.ycx.setStrokeWidth(iIntValue);
                canvas.drawPath(this.zb, this.ycx);
            }
        }
    }

    public void ycx(View view, float f) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i2 = this.lt;
        int i3 = (int) (i2 * f);
        layoutParams.width = i3;
        view.setTranslationX((i2 - i3) / 2);
        if (view instanceof ea) {
            int i4 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i4 >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i4).setTranslationX((-(this.lt - layoutParams.width)) / 2);
                i4++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public void ycx(View view, int i2, int i3) {
        String str;
        this.dj = i2 / 2;
        this.lud = i3 / 2;
        String str2 = "";
        if (this.lt == 0 && view.getLayoutParams().width > 0) {
            this.lt = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.sya.addRoundRect(new RectF(0.0f, 0.0f, i2, i3), i3 / 2, i3 / 2, Path.Direction.CW);
            } catch (Exception e) {
                e = e;
                str2 = str;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mWQ9JK", "euAkmAKoYMiOfcVcnAGlOg==", "VOAenBm5Ss+BRNBYiA==", 136);
                str = str2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (TtmlNode.RIGHT.equals(str)) {
            view.setPivotX(this.dj * 2);
            view.setPivotY(this.lud);
        } else if (TtmlNode.LEFT.equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY(this.lud);
        } else {
            view.setPivotX(this.dj);
            view.setPivotY(this.lud);
        }
    }
}
