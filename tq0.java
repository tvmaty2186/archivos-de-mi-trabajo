package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.datepicker.DateSelector;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class tq0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ tq0(int i2, View view) {
        this.a = i2;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        View view = this.b;
        switch (i2) {
            case 0:
                int i3 = BottomAppBar.u0;
                view.requestLayout();
                break;
            case 1:
                DateSelector.lambda$showKeyboardWithAutoHideBehavior$1(view);
                break;
            case 2:
                int i4 = PlayerContainerView2.m0;
                view.setVisibility(8);
                view.setAlpha(1.0f);
                break;
            case 3:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 4:
                goa.i(view);
                view.setAlpha(1.0f);
                break;
            default:
                ((InputMethodManager) pq1.getSystemService(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                break;
        }
    }
}
