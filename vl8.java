package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.PreparedLayoutTextView;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vl8 extends ah8 {
    public static final /* synthetic */ int y = 0;
    public final ul8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl8(View view, int i2, boolean z) {
        super(view, i2, z);
        view.getClass();
        this.x = (ul8) this.q.getTag(R.id.accessibility_links);
    }

    public final Object C(int i2, int i3) {
        Spanned spannedE = E();
        if (spannedE == null) {
            return null;
        }
        Object[] spans = spannedE.getSpans(i2, i3, ClickableSpan.class);
        spans.getClass();
        if (spans.length == 0) {
            return null;
        }
        return spans[0];
    }

    public final Layout D() {
        View view = this.q;
        if (!(view instanceof PreparedLayoutTextView)) {
            if (!(view instanceof TextView)) {
                return null;
            }
            view.getClass();
            return ((TextView) view).getLayout();
        }
        view.getClass();
        PreparedLayout preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
        if (preparedLayout != null) {
            return preparedLayout.a;
        }
        return null;
    }

    public final Spanned E() {
        Layout layout;
        View view = this.q;
        if (view instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
            CharSequence text = (preparedLayout == null || (layout = preparedLayout.a) == null) ? null : layout.getText();
            if (text instanceof Spanned) {
                return (Spanned) text;
            }
            return null;
        }
        if (view instanceof TextView) {
            CharSequence text2 = ((TextView) view).getText();
            if (text2 instanceof Spanned) {
                return (Spanned) text2;
            }
        }
        return null;
    }

    @Override // defpackage.ah8, defpackage.wg3, defpackage.r3
    public final gz6 b(View view) {
        view.getClass();
        if (this.x != null) {
            return B(view);
        }
        return null;
    }

    @Override // defpackage.ah8, defpackage.wg3, defpackage.r3
    public final void e(View view, l4 l4Var) {
        view.getClass();
        super.e(view, l4Var);
        if (view instanceof PreparedLayoutTextView) {
            l4Var.D(((PreparedLayoutTextView) view).getText());
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.ah8, defpackage.wg3
    public final int p(float f, float f2) {
        Spanned spannedE;
        tl8 tl8Var;
        ul8 ul8Var = this.x;
        if (ul8Var == null) {
            return Integer.MIN_VALUE;
        }
        ArrayList arrayList = ul8Var.a;
        if (arrayList.size() == 0) {
            return Integer.MIN_VALUE;
        }
        View view = this.q;
        if (!(view instanceof TextView) && !(view instanceof PreparedLayoutTextView)) {
            return Integer.MIN_VALUE;
        }
        float paddingLeft = f - view.getPaddingLeft();
        float paddingTop = f2 - view.getPaddingTop();
        float scrollX = paddingLeft + view.getScrollX();
        float scrollY = paddingTop + view.getScrollY();
        Layout layoutD = D();
        if (layoutD == null) {
            return Integer.MIN_VALUE;
        }
        int offsetForHorizontal = layoutD.getOffsetForHorizontal(layoutD.getLineForVertical((int) scrollY), scrollX);
        ClickableSpan clickableSpan = (ClickableSpan) C(offsetForHorizontal, offsetForHorizontal);
        if (clickableSpan == null || (spannedE = E()) == null) {
            return Integer.MIN_VALUE;
        }
        int spanStart = spannedE.getSpanStart(clickableSpan);
        int spanEnd = spannedE.getSpanEnd(clickableSpan);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tl8Var = (tl8) obj;
            if (tl8Var.b == spanStart && tl8Var.c == spanEnd) {
                if (tl8Var != null) {
                    return tl8Var.d;
                }
                return Integer.MIN_VALUE;
            }
        }
        tl8Var = null;
        if (tl8Var != null) {
            return tl8Var.d;
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.ah8, defpackage.wg3
    public final void q(ArrayList arrayList) {
        ul8 ul8Var = this.x;
        if (ul8Var == null) {
            return;
        }
        int size = ul8Var.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(Integer.valueOf(i2));
        }
    }

    @Override // defpackage.ah8, defpackage.wg3
    public final boolean v(int i2, int i3, Bundle bundle) {
        tl8 tl8VarA;
        ClickableSpan clickableSpan;
        ul8 ul8Var = this.x;
        if (ul8Var == null || (tl8VarA = ul8Var.a(i2)) == null || (clickableSpan = (ClickableSpan) C(tl8VarA.b, tl8VarA.c)) == null || i3 != 16) {
            return false;
        }
        clickableSpan.onClick(this.q);
        return true;
    }

    @Override // defpackage.ah8, defpackage.wg3
    public final void x(int i2, l4 l4Var) {
        Layout layoutD;
        Rect rect;
        ul8 ul8Var = this.x;
        if (ul8Var == null) {
            l4Var.u("");
            l4Var.o(new Rect(0, 0, 1, 1));
            return;
        }
        tl8 tl8VarA = ul8Var.a(i2);
        if (tl8VarA == null) {
            l4Var.u("");
            l4Var.o(new Rect(0, 0, 1, 1));
            return;
        }
        View view = this.q;
        if (((view instanceof TextView) || (view instanceof PreparedLayoutTextView)) && (layoutD = D()) != null) {
            int i3 = tl8VarA.b;
            int i4 = tl8VarA.c;
            int lineForOffset = layoutD.getLineForOffset(i3);
            int lineEnd = layoutD.getLineEnd(lineForOffset);
            int lineForOffset2 = layoutD.getLineForOffset(i4);
            int lineEnd2 = layoutD.getLineEnd(lineForOffset2);
            if (i3 > lineEnd || i4 > lineEnd2) {
                rect = null;
            } else {
                Rect rect2 = new Rect();
                double primaryHorizontal = layoutD.getPrimaryHorizontal(i3);
                boolean z = lineForOffset != lineForOffset2;
                layoutD.getLineBounds(lineForOffset, rect2);
                int paddingTop = view.getPaddingTop() + view.getScrollY();
                rect2.top += paddingTop;
                rect2.bottom += paddingTop;
                rect2.left = (int) (((primaryHorizontal + ((double) view.getPaddingLeft())) - ((double) view.getScrollX())) + ((double) rect2.left));
                rect = z ? new Rect(rect2.left, rect2.top, rect2.right, rect2.bottom) : new Rect(rect2.left, rect2.top, (int) layoutD.getPrimaryHorizontal(i4), rect2.bottom);
            }
        } else {
            rect = new Rect(0, 0, view.getWidth(), view.getHeight());
        }
        if (rect == null) {
            l4Var.u("");
            l4Var.o(new Rect(0, 0, 1, 1));
            return;
        }
        l4Var.u(tl8VarA.a);
        l4Var.a(16);
        l4Var.o(rect);
        l4Var.y(view.getResources().getString(R.string.link_description));
        wg8 wg8Var = ReactAccessibilityDelegate$AccessibilityRole.Companion;
        ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRole = ReactAccessibilityDelegate$AccessibilityRole.BUTTON;
        wg8Var.getClass();
        l4Var.q(wg8.d(reactAccessibilityDelegate$AccessibilityRole));
    }

    @Override // defpackage.wg3
    public final void y(int i2, boolean z) {
        tl8 tl8VarA;
        ClickableSpan clickableSpan;
        ul8 ul8Var = this.x;
        if (ul8Var == null || (tl8VarA = ul8Var.a(i2)) == null || (clickableSpan = (ClickableSpan) C(tl8VarA.b, tl8VarA.c)) == null) {
            return;
        }
        boolean z2 = clickableSpan instanceof gh8;
        View view = this.q;
        if (z2 && (view instanceof TextView)) {
            gh8 gh8Var = (gh8) clickableSpan;
            gh8Var.b = z;
            gh8Var.c = ((TextView) view).getHighlightColor();
            view.invalidate();
            return;
        }
        if (view instanceof PreparedLayoutTextView) {
            if (z) {
                ((PreparedLayoutTextView) view).c(tl8VarA.b, tl8VarA.c);
            } else {
                ((PreparedLayoutTextView) view).a();
            }
        }
    }
}
