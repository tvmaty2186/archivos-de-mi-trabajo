package defpackage;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ListPopupWindow;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.h;
import io.bidmachine.iab.vast.activity.VastView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class uu5 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uu5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        h controller;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ListPopupWindow listPopupWindow = (ListPopupWindow) obj;
                su5 su5Var = listPopupWindow.r;
                Handler handler = listPopupWindow.v;
                PopupWindow popupWindow = listPopupWindow.z;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && popupWindow != null && popupWindow.isShowing() && x >= 0 && x < popupWindow.getWidth() && y >= 0 && y < popupWindow.getHeight()) {
                    handler.postDelayed(su5Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(su5Var);
                }
                return false;
            case 1:
                view.getClass();
                motionEvent.getClass();
                MraidWebView mraidWebView = (MraidWebView) obj;
                mraidWebView.a.onTouchEvent(motionEvent);
                int action2 = motionEvent.getAction();
                if ((action2 == 0 || action2 == 1) && !view.hasFocus()) {
                    view.requestFocus();
                }
                if (motionEvent.getAction() == 0 && (controller = mraidWebView.getController()) != null) {
                    controller.a.f();
                }
                return false;
            case 2:
                if (((Checkable) view).isChecked()) {
                    return ((GestureDetector) obj).onTouchEvent(motionEvent);
                }
                return false;
            default:
                int action3 = motionEvent.getAction();
                if (action3 == 0 || action3 == 1) {
                    ((VastView) obj).N.add(view);
                    if (!view.hasFocus()) {
                        view.requestFocus();
                    }
                }
                return false;
        }
    }
}
