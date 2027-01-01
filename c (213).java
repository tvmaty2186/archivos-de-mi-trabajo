package com.newleaf.app.android.victor.player.realPlayer;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.TypefaceSpan;
import android.widget.RelativeLayout;
import com.cicada.player.utils.ass.BorderedSpan;
import com.cicada.player.utils.webVtt.VttContentAttribute;
import com.cicada.player.utils.webVtt.VttCueSetting;
import com.cicada.player.utils.webVtt.VttLocationAttribute;
import com.cicada.player.utils.webVtt.VttRegion;
import com.cicada.player.utils.webVtt.VttTextView;
import com.cicada.player.utils.webVtt.WebVttHeader;
import com.cicada.player.utils.webVtt.WebVttResolver;
import defpackage.cy1;
import defpackage.dv9;
import defpackage.jg8;
import defpackage.k5c;
import defpackage.lhc;
import defpackage.m1a;
import defpackage.uu6;
import defpackage.vu6;
import defpackage.z69;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends WebVttResolver {
    public int a;
    public int b;
    public Typeface c;
    public int d;
    public boolean e;
    public Boolean f;
    public Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vu6 f2232i;
    public final m1a j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, Controller controller) {
        super(context);
        context.getClass();
        controller.getClass();
        this.d = 1;
        this.f2231h = "";
        this.f2232i = new vu6();
        this.j = new m1a();
    }

    public final void a(String str) {
        str.getClass();
        this.f2231h = str;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new CustomFontWebVttResolver$notifyHeaderUpdate$1(this, null));
        dv9.v("notifyHeaderUpdate currentSubtitleLang=", this.f2231h, "CustomFontWebVttResolver");
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final void applyLineSpacing(VttTextView vttTextView, boolean z) {
        if (this.c == null || !Intrinsics.b(this.f, Boolean.TRUE)) {
            super.applyLineSpacing(vttTextView, z);
        } else if (vttTextView != null) {
            vttTextView.setLineSpacing(0.0f, 1.0f);
        }
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final void applyTextAlignment(VttTextView vttTextView) {
        vttTextView.getClass();
        super.applyTextAlignment(vttTextView);
        Boolean bool = this.f;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.b(bool, bool2) && Intrinsics.b(this.g, bool2)) {
            String str = this.f2231h;
            vu6 vu6Var = this.f2232i;
            vu6Var.getClass();
            vttTextView.getClass();
            str.getClass();
            vttTextView.setLayoutDirection(Intrinsics.b(str, "ar") ? 1 : 3);
            int i2 = vu6Var.e;
            if (i2 == VttLocationAttribute.ALIGN_END) {
                vttTextView.setGravity(8388613);
                vttTextView.setTextAlignment(3);
            } else if (i2 == VttLocationAttribute.ALIGN_CENTER || i2 == VttLocationAttribute.ALIGN_TO_CENTER) {
                vttTextView.setGravity(1);
                vttTextView.setTextAlignment(4);
            } else {
                vttTextView.setGravity(8388611);
                vttTextView.setTextAlignment(2);
            }
        }
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final void applyTextSpans(SpannableStringBuilder spannableStringBuilder, VttContentAttribute vttContentAttribute, int i2, int i3) {
        int i4;
        spannableStringBuilder.getClass();
        vttContentAttribute.getClass();
        boolean z = vttContentAttribute.mBold;
        if (z && vttContentAttribute.mItalic) {
            i4 = 3;
        } else if (z) {
            i4 = 1;
        } else {
            i4 = vttContentAttribute.mItalic ? 2 : 0;
        }
        if (this.c != null) {
            Typeface typeface = this.c;
            typeface.getClass();
            spannableStringBuilder.setSpan(new CustomTypefaceSpan(typeface, i4), i2, i3, 33);
        } else {
            spannableStringBuilder.setSpan(new TypefaceSpan(vttContentAttribute.fontName), i2, i3, 33);
        }
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) b(vttContentAttribute.fontSizePx)), i2, i3, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(vttContentAttribute.mPrimaryColour), i2, i3, 33);
        if (this.c == null) {
            boolean z2 = vttContentAttribute.mBold;
            if (z2 && vttContentAttribute.mItalic) {
                k5c.o(3, spannableStringBuilder, i2, i3, 33);
            } else if (z2) {
                k5c.o(1, spannableStringBuilder, i2, i3, 33);
            } else if (vttContentAttribute.mItalic) {
                k5c.o(2, spannableStringBuilder, i2, i3, 33);
            }
        }
        if (vttContentAttribute.mUnderline) {
            lhc.b(spannableStringBuilder, i2, i3, 33);
        }
        if (vttContentAttribute.mStrikeOut) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
        }
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final void applyTextWrapping(VttTextView vttTextView) {
        vttTextView.getClass();
        super.applyTextWrapping(vttTextView);
        Boolean bool = this.g;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.b(bool, bool2)) {
            if (Intrinsics.b(this.f, bool2)) {
                m1a m1aVar = this.j;
                m1aVar.getClass();
                vttTextView.getClass();
                if (m1aVar.c != 0) {
                    vttTextView.setShadowLayer(5.0f, 0.0f, 3.0f, -1728053248);
                }
                if (m1aVar.b != 0) {
                    vttTextView.setPadding(0, z69.a(3.0f), 0, z69.a(3.0f));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(m1aVar.b);
                    gradientDrawable.setCornerRadius(z69.b(3.0f));
                    vttTextView.setBackground(gradientDrawable);
                    return;
                }
                return;
            }
            return;
        }
        String str = this.f2231h;
        vu6 vu6Var = this.f2232i;
        vu6Var.getClass();
        vttTextView.getClass();
        str.getClass();
        int i2 = vu6Var.f;
        if (i2 <= 0) {
            return;
        }
        vttTextView.setMinWidth(i2);
        vttTextView.setMaxWidth(vu6Var.f);
        if (vu6Var.g != 0) {
            vttTextView.setPadding(0, vu6Var.b, 0, 0);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(vu6Var.g);
            vttTextView.setBackground(gradientDrawable2);
        }
    }

    public final float b(double d) {
        return (this.d == 0 && !this.e && Intrinsics.b(this.f, Boolean.TRUE)) ? (float) (d * 1.399999976158142d) : (float) d;
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final int calculateMaxTextWidth() {
        int i2;
        Boolean bool = this.f;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.b(bool, bool2)) {
            int i3 = (int) (this.j.d * 0.9f);
            if (i3 >= 1) {
                return i3;
            }
        } else {
            if (!Intrinsics.b(this.g, bool2)) {
                return super.calculateMaxTextWidth();
            }
            vu6 vu6Var = this.f2232i;
            if (vu6Var.g != 0 && ((i2 = vu6Var.e) == VttLocationAttribute.ALIGN_END || i2 == VttLocationAttribute.ALIGN_START || i2 == VttLocationAttribute.ALIGN_CENTER || i2 == VttLocationAttribute.ALIGN_TO_CENTER)) {
                vu6.a(vu6Var.f4421i);
            }
            int i4 = vu6Var.f;
            if (i4 >= 1) {
                return i4;
            }
        }
        return 1;
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final BorderedSpan createBorderSpan(BorderedSpan.BorderStyle borderStyle) {
        float f;
        Boolean bool = this.f;
        Boolean bool2 = Boolean.TRUE;
        boolean zB = Intrinsics.b(bool, bool2);
        vu6 vu6Var = this.f2232i;
        if (zB) {
            this.j.getClass();
            f = 1.0f;
        } else if (Intrinsics.b(this.g, bool2)) {
            vu6Var.getClass();
            f = 0.12f;
        } else {
            f = 0.0f;
        }
        return new cy1(borderStyle, this.c, f, Intrinsics.b(this.g, bool2) && vu6Var.j);
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final BorderedSpan.BorderStyle createBorderStyle(VttContentAttribute vttContentAttribute, boolean z) {
        BorderedSpan.BorderStyle borderStyleCreateBorderStyle = super.createBorderStyle(vttContentAttribute, z);
        borderStyleCreateBorderStyle.getClass();
        borderStyleCreateBorderStyle.mBackColor = 0;
        Boolean bool = this.f;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.b(bool, bool2)) {
            borderStyleCreateBorderStyle.paddingHorizontal = this.j.a;
            borderStyleCreateBorderStyle.paddingVertical = 0;
        } else if (Intrinsics.b(this.g, bool2)) {
            borderStyleCreateBorderStyle.paddingHorizontal = this.f2232i.a;
        }
        borderStyleCreateBorderStyle.fontSize = b(borderStyleCreateBorderStyle.fontSize);
        if (this.c != null) {
            borderStyleCreateBorderStyle.isUpperGlyph = false;
        }
        return borderStyleCreateBorderStyle;
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final RelativeLayout.LayoutParams createLayoutParams(VttLocationAttribute vttLocationAttribute, float f, float f2) {
        double d;
        vttLocationAttribute.getClass();
        Boolean bool = this.f;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.b(bool, bool2)) {
            return super.createLayoutParams(vttLocationAttribute, f, f2);
        }
        if (!Intrinsics.b(this.g, bool2)) {
            return super.createLayoutParams(vttLocationAttribute, f, f2);
        }
        String str = this.f2231h;
        vu6 vu6Var = this.f2232i;
        vu6Var.getClass();
        vttLocationAttribute.getClass();
        str.getClass();
        int i2 = vu6Var.f;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : (int) f;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iIntValue, -2);
        boolean zB = Intrinsics.b(str, "ar");
        double d2 = vttLocationAttribute.posX;
        if (d2 >= 0.0d) {
            int i3 = vttLocationAttribute.mAlignment;
            if (i3 == VttLocationAttribute.ALIGN_CENTER || i3 == VttLocationAttribute.ALIGN_TO_CENTER) {
                d = iIntValue / 2.0f;
            } else {
                if (i3 != VttLocationAttribute.ALIGN_START ? !(i3 != VttLocationAttribute.ALIGN_END || zB) : zB) {
                    d = iIntValue;
                }
                layoutParams.leftMargin = (int) d2;
                layoutParams.addRule(9);
            }
            d2 -= d;
            layoutParams.leftMargin = (int) d2;
            layoutParams.addRule(9);
        } else {
            layoutParams.addRule(14);
        }
        double d3 = vttLocationAttribute.posY;
        if (d3 >= 0.0d) {
            layoutParams.topMargin = (int) d3;
        } else {
            layoutParams.bottomMargin = (int) (vu6Var.c * 0.0533f);
            layoutParams.addRule(12);
        }
        int i4 = vu6Var.f;
        return layoutParams;
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final Paint createTextPaint(VttContentAttribute vttContentAttribute) {
        Paint paintCreateTextPaint = super.createTextPaint(vttContentAttribute);
        if (paintCreateTextPaint == null) {
            return null;
        }
        Typeface typeface = this.c;
        if (typeface != null) {
            int i2 = 1;
            if (vttContentAttribute != null && vttContentAttribute.mBold && vttContentAttribute.mItalic) {
                i2 = 3;
            } else if (vttContentAttribute == null || !vttContentAttribute.mBold) {
                i2 = (vttContentAttribute == null || !vttContentAttribute.mItalic) ? 0 : 2;
            }
            paintCreateTextPaint.setTypeface(Typeface.create(typeface, i2));
        }
        if (vttContentAttribute != null) {
            paintCreateTextPaint.setTextSize(b(vttContentAttribute.fontSizePx));
        }
        return paintCreateTextPaint;
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final void customizeTextViewLayoutSlot(VttTextView vttTextView, RelativeLayout.LayoutParams layoutParams, VttLocationAttribute vttLocationAttribute, LinkedList linkedList) {
        vttTextView.getClass();
        layoutParams.getClass();
        vttLocationAttribute.getClass();
        linkedList.getClass();
        super.customizeTextViewLayoutSlot(vttTextView, layoutParams, vttLocationAttribute, linkedList);
        if (Intrinsics.b(this.f, Boolean.TRUE)) {
            int i2 = this.a;
            int i3 = this.d;
            m1a m1aVar = this.j;
            m1aVar.getClass();
            layoutParams.getClass();
            if (vttTextView != null) {
                int i4 = layoutParams.leftMargin;
                float f = i3 == 0 ? 0.05f : 0.24f;
                float f2 = m1aVar.e;
                if (f2 != 0.2f && f2 != 0.205f) {
                    f = f2;
                }
                int iA = z69.a(-4.0f) + i4;
                layoutParams.removeRule(12);
                layoutParams.removeRule(14);
                layoutParams.removeRule(9);
                layoutParams.addRule(14);
                layoutParams.addRule(12);
                layoutParams.bottomMargin = (int) (i2 * f);
                layoutParams.topMargin = 0;
                layoutParams.leftMargin = iA;
                vttTextView.setLayoutParams(layoutParams);
            }
            float f3 = m1aVar.e;
        }
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final void renderSubtitleContent(VttTextView vttTextView, LinkedList linkedList, VttLocationAttribute vttLocationAttribute) {
        VttRegion region;
        int iD;
        float value;
        VttCueSetting.WebVttAutoValue webVttAutoValue;
        String str;
        this.c = null;
        if (vttTextView != null) {
            vttTextView.setMinWidth(0);
            vttTextView.setMaxWidth(Integer.MAX_VALUE);
            vttTextView.setPadding(0, 0, 0, 0);
            vttTextView.setBackground(null);
            vttTextView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
        VttContentAttribute vttContentAttribute = linkedList != null ? (VttContentAttribute) CollectionsKt.firstOrNull(linkedList) : null;
        if (vttContentAttribute != null && (str = vttContentAttribute.fontName) != null) {
            this.c = (Typeface) f.e.get(str);
        }
        boolean z = true;
        Boolean boolValueOf = Boolean.valueOf(vttLocationAttribute != null && (webVttAutoValue = vttLocationAttribute.size) != null && webVttAutoValue.getType() == VttCueSetting.WebVttValueType.PERCENTAGE && webVttAutoValue.getValue() > 0.0f);
        this.g = boolValueOf;
        this.f = Boolean.valueOf(boolValueOf.equals(Boolean.FALSE));
        Boolean bool = this.g;
        Boolean bool2 = Boolean.TRUE;
        boolean zB = Intrinsics.b(bool, bool2);
        vu6 vu6Var = this.f2232i;
        if (zB) {
            int i2 = this.b;
            int i3 = this.a;
            String str2 = this.f2231h;
            vu6Var.getClass();
            str2.getClass();
            vu6Var.d = i2;
            vu6Var.c = i3;
            vu6Var.e = vttLocationAttribute != null ? vttLocationAttribute.mAlignment : VttLocationAttribute.ALIGN_START;
            if (vttLocationAttribute != null) {
                VttCueSetting.WebVttAutoValue webVttAutoValue2 = vttLocationAttribute.size;
                VttCueSetting.WebVttValueType type = webVttAutoValue2.getType();
                int i4 = type == null ? -1 : uu6.$EnumSwitchMapping$0[type.ordinal()];
                if (i4 != 1) {
                    value = i4 != 2 ? 0.0f : webVttAutoValue2.getValue();
                } else {
                    value = (webVttAutoValue2.getValue() * vu6Var.d) / 100.0f;
                }
                iD = jg8.d((int) value, 0, vu6Var.d);
            } else {
                iD = 0;
            }
            vu6Var.f = iD;
            vu6Var.f4420h = vttContentAttribute != null && vttContentAttribute.mItalic;
            float f = vttContentAttribute != null ? (float) vttContentAttribute.fontSizePx : 0.0f;
            vu6Var.f4421i = f;
            int i5 = vttContentAttribute != null ? vttContentAttribute.mBackColour : 0;
            vu6Var.g = i5;
            vu6Var.a = i5 != 0 ? vu6.a(f) : 0;
            vu6Var.b = str2.equals("hi") ? z69.a(1.0f) : 0;
            if (!vu6Var.f4420h || (!str2.equals("zh") && !str2.equals("zh-TW") && !str2.equals("ja") && !str2.equals("ko"))) {
                z = false;
            }
            vu6Var.j = z;
        }
        int i6 = vu6Var.g;
        if (Intrinsics.b(this.f, bool2)) {
            int i7 = this.b;
            WebVttHeader vttHeader = getVttHeader();
            m1a m1aVar = this.j;
            m1aVar.d = i7;
            m1aVar.c = vttContentAttribute != null ? vttContentAttribute.mShadowWidthPx : 0;
            int i8 = vttContentAttribute != null ? vttContentAttribute.mBackColour : 0;
            m1aVar.b = i8;
            m1aVar.a = i8 != 0 ? z69.a(3.0f) : 0;
            if (vttHeader != null && (region = vttHeader.getRegion("bottom")) != null) {
                m1aVar.e = (100.0f - region.viewportAnchorY) / 100.0f;
            }
        }
        super.renderSubtitleContent(vttTextView, linkedList, vttLocationAttribute);
    }

    @Override // com.cicada.player.utils.webVtt.WebVttResolver
    public final void setVideoDisplaySize(int i2, int i3) {
        super.setVideoDisplaySize(i2, i3);
        this.b = i2;
        this.a = i3;
    }
}
