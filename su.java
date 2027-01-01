package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.ListPopupWindow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class su extends ListPopupWindow implements tu {
    public CharSequence C;
    public pu D;
    public final Rect E;
    public int F;
    public final /* synthetic */ AppCompatSpinner G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.G = appCompatSpinner;
        this.E = new Rect();
        this.o = appCompatSpinner;
        this.y = true;
        this.z.setFocusable(true);
        this.p = new qu(this, 0);
    }

    @Override // defpackage.tu
    public final void c(int i2) {
        this.F = i2;
    }

    @Override // defpackage.tu
    public final void e(int i2, int i3) {
        ViewTreeObserver viewTreeObserver;
        PopupWindow popupWindow = this.z;
        boolean zIsShowing = popupWindow.isShowing();
        p();
        int i4 = 2;
        popupWindow.setInputMethodMode(2);
        show();
        i23 i23Var = this.c;
        i23Var.setChoiceMode(1);
        i23Var.setTextDirection(i2);
        i23Var.setTextAlignment(i3);
        AppCompatSpinner appCompatSpinner = this.G;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        i23 i23Var2 = this.c;
        if (popupWindow.isShowing() && i23Var2 != null) {
            i23Var2.setListSelectionHidden(false);
            i23Var2.setSelection(selectedItemPosition);
            if (i23Var2.getChoiceMode() != 0) {
                i23Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        z6 z6Var = new z6(this, i4);
        viewTreeObserver.addOnGlobalLayoutListener(z6Var);
        popupWindow.setOnDismissListener(new ru(this, z6Var));
    }

    @Override // defpackage.tu
    public final CharSequence j() {
        return this.C;
    }

    @Override // defpackage.tu
    public final void k(CharSequence charSequence) {
        this.C = charSequence;
    }

    @Override // androidx.appcompat.widget.ListPopupWindow, defpackage.tu
    public final void l(ListAdapter listAdapter) {
        super.l(listAdapter);
        this.D = (pu) listAdapter;
    }

    public final void p() {
        int i2;
        PopupWindow popupWindow = this.z;
        Drawable background = popupWindow.getBackground();
        AppCompatSpinner appCompatSpinner = this.G;
        Rect rect = appCompatSpinner.f94h;
        if (background != null) {
            background.getPadding(rect);
            boolean z = cfb.a;
            i2 = appCompatSpinner.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i2 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i3 = appCompatSpinner.g;
        if (i3 == -2) {
            int iA = appCompatSpinner.a(this.D, popupWindow.getBackground());
            int i4 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i4) {
                iA = i4;
            }
            o(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            o((width - paddingLeft) - paddingRight);
        } else {
            o(i3);
        }
        boolean z2 = cfb.a;
        this.f = appCompatSpinner.getLayoutDirection() == 1 ? (((width - paddingRight) - this.e) - this.F) + i2 : paddingLeft + this.F + i2;
    }
}
