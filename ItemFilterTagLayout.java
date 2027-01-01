package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.goa;
import defpackage.ji1;
import defpackage.oz;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/view/ItemFilterTagLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isSupportRtl", "", "setSupportRtl", "(Z)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItemFilterTagLayout extends LinearLayout {
    public boolean a;
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemFilterTagLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = true;
    }

    public static float a(TextView textView) {
        int compoundDrawablePadding = textView.getCompoundDrawablePadding();
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        compoundDrawablesRelative.getClass();
        Drawable drawable = (Drawable) oz.B(0, compoundDrawablesRelative);
        int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
        Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
        compoundDrawablesRelative2.getClass();
        Drawable drawable2 = (Drawable) oz.B(2, compoundDrawablesRelative2);
        return textView.getPaddingRight() + textView.getPaddingLeft() + textView.getPaint().measureText(textView.getText().toString()) + compoundDrawablePadding + intrinsicWidth + (drawable2 != null ? drawable2.getIntrinsicWidth() : 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a) {
            this.a = false;
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if ((childAt instanceof TextView) && goa.k(childAt)) {
                    TextView textView = (TextView) childAt;
                    float fA = a(textView);
                    if (textView.getLayoutParams().width >= 0 && textView.getLayoutParams().width != ((int) fA)) {
                        textView.requestLayout();
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = true;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        TextView textView;
        CharSequence text;
        int size = View.MeasureSpec.getSize(i2);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int childCount = getChildCount();
            float f = 0.0f;
            int i4 = 0;
            boolean z = false;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                childAt.getLayoutParams().width = -2;
                if (goa.k(childAt) && (childAt instanceof TextView) && (text = (textView = (TextView) childAt).getText()) != null && text.length() != 0) {
                    if (i4 == 0) {
                        z = childAt instanceof BookMarkView;
                    }
                    i4++;
                    int iE = i4 == 1 ? 0 : goa.e(4.0f);
                    if (this.b && ji1.x()) {
                        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.rightMargin = iE;
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.leftMargin = iE;
                        }
                    }
                    ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    int i6 = marginLayoutParams3 != null ? marginLayoutParams3.leftMargin : 0;
                    ViewGroup.LayoutParams layoutParams4 = childAt.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                    int i7 = i6 + (marginLayoutParams4 != null ? marginLayoutParams4.rightMargin : 0);
                    float f2 = size;
                    float f3 = f2 - f;
                    float fA = a(textView) + i7 + f;
                    if (i4 <= 1 || fA <= f2 || !z || f3 <= 0.0f) {
                        if (fA > f2) {
                            if (i4 == 1) {
                                textView.getLayoutParams().width = size;
                            } else {
                                textView.getLayoutParams().width = 0;
                            }
                        }
                        f = fA;
                    } else {
                        f += f3;
                        textView.getLayoutParams().width = ((int) f3) - i7;
                    }
                }
            }
        }
        super.onMeasure(i2, i3);
    }

    public final void setSupportRtl(boolean isSupportRtl) {
        this.b = isSupportRtl;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ItemFilterTagLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ItemFilterTagLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
