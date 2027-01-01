package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import defpackage.bh7;
import defpackage.do3;
import defpackage.gy1;
import defpackage.hn1;
import defpackage.jg8;
import defpackage.ng3;
import defpackage.og3;
import defpackage.pg3;
import defpackage.qe8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/view/ExpandTextView3;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "", "", "t", "Lkotlin/jvm/functions/Function1;", "getClickExpandAction", "()Lkotlin/jvm/functions/Function1;", "setClickExpandAction", "(Lkotlin/jvm/functions/Function1;)V", "clickExpandAction", "ng3", "pg3", "og3", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExpandTextView3 extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2361i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final String n;
    public final CharSequence o;
    public final Float p;
    public CharSequence q;
    public boolean r;
    public pg3 s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Function1 clickExpandAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandTextView3(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        CharSequence charSequence = "";
        this.q = "";
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, qe8.a, 0, 0);
        try {
            this.r = !typedArrayObtainStyledAttributes.getBoolean(3, true);
            int i3 = typedArrayObtainStyledAttributes.getInt(4, 3);
            this.f2360h = i3 < 1 ? 1 : i3;
            this.f2361i = typedArrayObtainStyledAttributes.getColor(7, getCurrentTextColor());
            this.j = typedArrayObtainStyledAttributes.getBoolean(5, false);
            this.k = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.l = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.m = typedArrayObtainStyledAttributes.getBoolean(8, true);
            String string = typedArrayObtainStyledAttributes.getString(0);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, qe8.b, 0, 0);
            try {
                String string2 = typedArrayObtainStyledAttributes2.getString(2);
                if (string2 != null) {
                    string = string2;
                } else if (string == null) {
                    string = context.getString(R.string.text_more);
                    string.getClass();
                }
                this.n = string;
                CharSequence text = typedArrayObtainStyledAttributes2.getText(1);
                if (text != null) {
                    charSequence = text;
                }
                this.o = charSequence;
                this.p = typedArrayObtainStyledAttributes2.hasValue(0) ? Float.valueOf(typedArrayObtainStyledAttributes2.getDimension(0, getPaint().getTextSize())) : null;
                typedArrayObtainStyledAttributes2.recycle();
                gy1 gy1Var = gy1.b;
                setMovementMethod(bh7.t());
                setHighlightColor(0);
                setMaxLines(Integer.MAX_VALUE);
                setEllipsize(null);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes2.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public static int m(int i2, String str) {
        if (i2 <= 0 || i2 >= str.length()) {
            return jg8.d(i2, 0, str.length());
        }
        int i3 = i2 - 1;
        return (Character.isHighSurrogate(str.charAt(i3)) && Character.isLowSurrogate(str.charAt(i2))) ? i3 : i2;
    }

    @Nullable
    public final Function1<Boolean, Unit> getClickExpandAction() {
        return this.clickExpandAction;
    }

    public final TextPaint h() {
        TextPaint textPaint = new TextPaint(getPaint());
        Float f = this.p;
        textPaint.setTextSize(f != null ? f.floatValue() : getPaint().getTextSize());
        textPaint.setColor(this.f2361i);
        textPaint.setUnderlineText(this.j);
        return textPaint;
    }

    public final SpannableStringBuilder i(String str, String str2, int i2, boolean z, boolean z2, TextPaint textPaint) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str2);
        spannableStringBuilder.setSpan(new ng3(str2, i2, textPaint, getLayoutDirection() == 1, TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(str2, 0, str2.length())), length, spannableStringBuilder.length(), 33);
        if (z2) {
            spannableStringBuilder.setSpan(new og3(this, new hn1(this, z, 1)), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final SpannableStringBuilder j(String str, String str2, int i2, boolean z, boolean z2, TextPaint textPaint, int i3) {
        StaticLayout staticLayoutK = k(i(str, str2, i3, z, false, textPaint), i2);
        int iFloor = (int) Math.floor(i2 - staticLayoutK.getLineWidth(staticLayoutK.getLineCount() - 1));
        if (iFloor < 0) {
            iFloor = 0;
        }
        return i(str, str2, i3 + iFloor, z, z2, textPaint);
    }

    public final StaticLayout k(CharSequence charSequence, int i2) {
        TextDirectionHeuristic textDirectionHeuristic;
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), getPaint(), i2).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(getIncludeFontPadding()).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency());
        switch (getTextDirection()) {
            case 2:
                textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                textDirectionHeuristic.getClass();
                break;
            case 3:
                textDirectionHeuristic = TextDirectionHeuristics.LTR;
                textDirectionHeuristic.getClass();
                break;
            case 4:
                textDirectionHeuristic = TextDirectionHeuristics.RTL;
                textDirectionHeuristic.getClass();
                break;
            case 5:
                textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                textDirectionHeuristic.getClass();
                break;
            case 6:
                textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                textDirectionHeuristic.getClass();
                break;
            case 7:
                textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                textDirectionHeuristic.getClass();
                break;
            default:
                textDirectionHeuristic = getLayoutDirection() == 1 ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
                textDirectionHeuristic.getClass();
                break;
        }
        StaticLayout staticLayoutBuild = hyphenationFrequency.setTextDirection(textDirectionHeuristic).build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }

    public final void l(int i2) {
        SpannableStringBuilder spannableStringBuilder;
        String string = StringsKt.z0(this.q.toString()).toString();
        String string2 = this.o.toString();
        boolean z = this.r;
        int layoutDirection = getLayoutDirection();
        int textDirection = getTextDirection();
        float textSize = getPaint().getTextSize();
        Float f = this.p;
        float fFloatValue = f != null ? f.floatValue() : getPaint().getTextSize();
        float letterSpacing = getLetterSpacing();
        Typeface typeface = getPaint().getTypeface();
        int iCeil = 0;
        pg3 pg3Var = new pg3(string, string2, z, i2, layoutDirection, textDirection, textSize, fFloatValue, letterSpacing, typeface != null ? typeface.hashCode() : 0);
        if (pg3Var.equals(this.s)) {
            return;
        }
        int i3 = Integer.MAX_VALUE;
        if (string.length() == 0) {
            setMaxLines(Integer.MAX_VALUE);
            setText("");
            this.s = pg3Var;
            return;
        }
        StaticLayout staticLayoutK = k(string, i2);
        int lineCount = staticLayoutK.getLineCount();
        int i4 = this.f2360h;
        boolean z2 = lineCount > i4;
        if (z2 && !this.r) {
            i3 = i4;
        }
        setMaxLines(i3);
        if (!z2) {
            spannableStringBuilder = new SpannableStringBuilder(string);
        } else if (!this.r) {
            String str = this.m ? this.n : "";
            String string3 = getContext().getString(R.string.ellipsis);
            string3.getClass();
            String string4 = StringsKt.z0(string3).toString();
            TextPaint textPaintH = h();
            int iCeil2 = str.length() == 0 ? 0 : (int) Math.ceil(textPaintH.measureText(str) + textPaintH.measureText(" "));
            int iD = jg8.d(staticLayoutK.getLineEnd(i4 - 1), 0, string.length());
            int i5 = 0;
            int i6 = 0;
            while (i5 <= iD) {
                int i7 = (i5 + iD) / 2;
                int iM = m(i7, string);
                String strI = do3.i(StringsKt.z0(string.substring(iCeil, iM)).toString(), string4);
                if (k(str.length() == 0 ? new SpannableStringBuilder(strI) : i(strI, str, iCeil2, true, false, textPaintH), i2).getLineCount() <= i4) {
                    i5 = i7 + 1;
                    i6 = iM;
                } else {
                    iD = i7 - 1;
                }
                iCeil = 0;
            }
            String strI2 = do3.i(StringsKt.z0(string.substring(0, m(i6, string))).toString(), string4);
            spannableStringBuilder = str.length() == 0 ? new SpannableStringBuilder(strI2) : j(strI2, str, i2, true, this.k, textPaintH, iCeil2);
        } else if (string2.length() == 0) {
            spannableStringBuilder = new SpannableStringBuilder(string);
        } else {
            TextPaint textPaintH2 = h();
            if (string2.length() != 0) {
                iCeil = (int) Math.ceil(textPaintH2.measureText(string2) + textPaintH2.measureText(" "));
            }
            spannableStringBuilder = j(string, string2, i2, false, this.l, textPaintH2, iCeil);
        }
        setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        this.s = pg3Var;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        int measuredWidth = ((View.MeasureSpec.getMode(i2) == 0 ? getMeasuredWidth() : View.MeasureSpec.getSize(i2)) - getTotalPaddingLeft()) - getTotalPaddingRight();
        if (measuredWidth < 0) {
            measuredWidth = 0;
        }
        if (measuredWidth > 0) {
            l(measuredWidth);
        }
        super.onMeasure(i2, i3);
        int measuredWidth2 = (getMeasuredWidth() - getTotalPaddingLeft()) - getTotalPaddingRight();
        if (measuredWidth2 <= 0 || measuredWidth2 == measuredWidth) {
            return;
        }
        l(measuredWidth2);
        super.onMeasure(i2, i3);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        if (isAttachedToWindow()) {
            requestLayout();
            invalidate();
        }
    }

    public final void setClickExpandAction(@Nullable Function1<? super Boolean, Unit> function1) {
        this.clickExpandAction = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandTextView3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandTextView3(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ExpandTextView3(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
