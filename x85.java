package defpackage;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import java.util.HashMap;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x85 {
    public int a;
    public float b;
    public final HashMap c = new HashMap();

    public final TextView a(LinearLayout linearLayout, String str, int i2) {
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        linearLayout.getClass();
        str.getClass();
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.c;
        if (map.get(numValueOf) == null) {
            map.put(Integer.valueOf(i2), new Stack());
        }
        Stack stack = (Stack) map.get(Integer.valueOf(i2));
        if (stack != null) {
            if (stack.empty()) {
                View viewInflate = LayoutInflater.from(linearLayout.getContext()).inflate(i2, (ViewGroup) linearLayout, false);
                textView = viewInflate instanceof TextView ? (TextView) viewInflate : null;
                if (textView != null) {
                    textView.setTag(R.id.key_tag_one, Integer.valueOf(i2));
                } else {
                    textView = null;
                }
            } else {
                textView = (TextView) stack.pop();
            }
            if (textView != null) {
                ViewParent parent = textView.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(textView);
                }
                boolean z = this.b == 0.0f;
                int iE = z ? 0 : goa.e(4.0f);
                float f = this.b;
                int compoundDrawablePadding = textView.getCompoundDrawablePadding();
                Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
                compoundDrawablesRelative.getClass();
                Drawable drawable = (Drawable) oz.B(0, compoundDrawablesRelative);
                int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
                Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
                compoundDrawablesRelative2.getClass();
                Drawable drawable2 = (Drawable) oz.B(2, compoundDrawablesRelative2);
                this.b = textView.getPaddingRight() + textView.getPaddingLeft() + textView.getPaint().measureText(str) + compoundDrawablePadding + intrinsicWidth + (drawable2 != null ? drawable2.getIntrinsicWidth() : 0) + iE + f;
                int i3 = this.a;
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i4 = marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0;
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                int i5 = i3 - (i4 + (marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0));
                float f2 = this.b;
                float f3 = i5;
                if (f2 <= f3 || z) {
                    if (!z || f2 <= f3) {
                        i5 = -2;
                    }
                    ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                    if (layoutParams3 == null) {
                        layoutParams3 = new LinearLayout.LayoutParams(i5, -2);
                    }
                    layoutParams3.width = i5;
                    layoutParams3.height = -2;
                    if (ji1.x()) {
                        marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.rightMargin = iE;
                        }
                    } else {
                        marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.leftMargin = iE;
                        }
                    }
                    linearLayout.addView(textView, layoutParams3);
                    return textView;
                }
            }
        }
        return null;
    }

    public final void b(LinearLayout linearLayout) {
        linearLayout.getClass();
        this.b = 0.0f;
        if (linearLayout.getChildCount() == 0) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
            Object tag = textView != null ? textView.getTag(R.id.key_tag_one) : null;
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                Stack stack = (Stack) this.c.get(Integer.valueOf(num.intValue()));
                if (stack != null) {
                }
            }
        }
        linearLayout.removeAllViews();
    }
}
