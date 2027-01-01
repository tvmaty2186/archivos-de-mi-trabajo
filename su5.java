package defpackage;

import androidx.appcompat.widget.ListPopupWindow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class su5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ListPopupWindow b;

    public /* synthetic */ su5(ListPopupWindow listPopupWindow, int i2) {
        this.a = i2;
        this.b = listPopupWindow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ListPopupWindow listPopupWindow = this.b;
        switch (i2) {
            case 0:
                i23 i23Var = listPopupWindow.c;
                if (i23Var != null) {
                    i23Var.setListSelectionHidden(true);
                    i23Var.requestLayout();
                }
                break;
            default:
                i23 i23Var2 = listPopupWindow.c;
                if (i23Var2 != null && i23Var2.isAttachedToWindow() && listPopupWindow.c.getCount() > listPopupWindow.c.getChildCount() && listPopupWindow.c.getChildCount() <= listPopupWindow.m) {
                    listPopupWindow.z.setInputMethodMode(2);
                    listPopupWindow.show();
                    break;
                }
                break;
        }
    }
}
