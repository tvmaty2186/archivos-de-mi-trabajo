package com.newleaf.app.android.victor.view;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.m96;
import defpackage.oz;
import defpackage.r34;
import defpackage.re8;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/view/AutoSizeWrapContentTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AutoSizeWrapContentTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextPaint f2338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TypedValue f2339i;
    public final TypedValue j;
    public final TypedValue k;
    public int[] l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoSizeWrapContentTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f2338h = new TextPaint();
        this.l = new int[0];
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.c, i2, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            this.f2339i = h(typedArrayObtainStyledAttributes, 1);
            this.j = h(typedArrayObtainStyledAttributes, 0);
            this.k = h(typedArrayObtainStyledAttributes, 2);
            typedArrayObtainStyledAttributes.recycle();
            i();
            r34.I(this, 0);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static TypedValue h(TypedArray typedArray, int i2) {
        if (!typedArray.hasValue(i2)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        if (typedArray.getValue(i2, typedValue) && typedValue.type == 5) {
            return typedValue;
        }
        return null;
    }

    public final void i() {
        int[] iArrP0;
        TypedValue typedValue = this.f2339i;
        float fComplexToDimension = typedValue != null ? TypedValue.complexToDimension(typedValue.data, getResources().getDisplayMetrics()) : -1.0f;
        TypedValue typedValue2 = this.j;
        float fComplexToDimension2 = typedValue2 != null ? TypedValue.complexToDimension(typedValue2.data, getResources().getDisplayMetrics()) : -1.0f;
        TypedValue typedValue3 = this.k;
        float fComplexToDimension3 = typedValue3 != null ? TypedValue.complexToDimension(typedValue3.data, getResources().getDisplayMetrics()) : -1.0f;
        if (fComplexToDimension <= 0.0f || fComplexToDimension2 <= fComplexToDimension || fComplexToDimension3 <= 0.0f) {
            iArrP0 = new int[0];
        } else {
            int iFloor = ((int) Math.floor((fComplexToDimension2 - fComplexToDimension) / fComplexToDimension3)) + 1;
            if (1 > iFloor || iFloor >= 1001) {
                iArrP0 = new int[0];
            } else {
                int[] iArr = new int[iFloor];
                for (int i2 = 0; i2 < iFloor; i2++) {
                    iArr[i2] = m96.c((i2 * fComplexToDimension3) + fComplexToDimension);
                }
                iArrP0 = CollectionsKt.p0(CollectionsKt.q0(oz.P(iArr)));
            }
        }
        this.l = iArrP0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        i();
        requestLayout();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        int iG;
        int size;
        int[] iArr;
        Layout.Alignment alignment;
        TextDirectionHeuristic textDirectionHeuristic;
        CharSequence transformation;
        super.onMeasure(i2, i3);
        if (this.l.length == 0) {
            return;
        }
        int measuredWidth = (getMeasuredWidth() - getTotalPaddingLeft()) - getTotalPaddingRight();
        if (measuredWidth < 0) {
            measuredWidth = 0;
        }
        CharSequence text = getText();
        if (text == null) {
            text = "";
        }
        TransformationMethod transformationMethod = getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this)) != null) {
            text = transformation;
        }
        if (measuredWidth <= 0 || text.length() <= 0) {
            iG = oz.G(this.l);
        } else {
            if (View.MeasureSpec.getMode(i3) == 0) {
                size = Integer.MAX_VALUE;
            } else {
                size = (View.MeasureSpec.getSize(i3) - getCompoundPaddingTop()) - getCompoundPaddingBottom();
                if (size < 0) {
                    size = 0;
                }
            }
            int[] iArr2 = this.l;
            iArr2.getClass();
            int length = iArr2.length - 1;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                iArr = this.l;
                if (i4 > length) {
                    break;
                }
                int i6 = (i4 + length) >>> 1;
                int i7 = iArr[i6];
                TextPaint paint = getPaint();
                TextPaint textPaint = this.f2338h;
                textPaint.set(paint);
                textPaint.setTextSize(i7);
                int maxLines = getMaxLines();
                Integer numValueOf = Integer.valueOf(maxLines);
                if (maxLines <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE;
                int i8 = iIntValue == Integer.MAX_VALUE ? Integer.MAX_VALUE : iIntValue + 1;
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, measuredWidth);
                int absoluteGravity = Gravity.getAbsoluteGravity(getGravity(), getLayoutDirection()) & 7;
                if (absoluteGravity != 1) {
                    alignment = absoluteGravity != 5 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                } else {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                }
                StaticLayout.Builder maxLines2 = builderObtain.setAlignment(alignment).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency()).setMaxLines(i8);
                if (!(getTransformationMethod() instanceof PasswordTransformationMethod)) {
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
                } else {
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    textDirectionHeuristic.getClass();
                }
                StaticLayout staticLayoutBuild = maxLines2.setTextDirection(textDirectionHeuristic).build();
                staticLayoutBuild.getClass();
                if (staticLayoutBuild.getLineCount() > 0 && ((iIntValue != Integer.MAX_VALUE && (staticLayoutBuild.getLineCount() > iIntValue || staticLayoutBuild.getLineEnd(staticLayoutBuild.getLineCount() - 1) != text.length())) || (size != Integer.MAX_VALUE && staticLayoutBuild.getHeight() > size))) {
                    length = i6 - 1;
                } else {
                    i4 = i6 + 1;
                    i5 = i6;
                }
            }
            iG = iArr[i5];
        }
        float f = iG;
        if (getPaint().getTextSize() == f) {
            return;
        }
        setTextSize(0, f);
        super.onMeasure(i2, i3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoSizeWrapContentTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoSizeWrapContentTextView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AutoSizeWrapContentTextView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.textViewStyle : i2);
    }
}
