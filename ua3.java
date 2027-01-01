package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ua3 extends TouchDelegate {
    public final int a;
    public final ArrayList b;
    public ta3 c;

    public ua3(View view, ArrayList arrayList) {
        super(new Rect(), view);
        this.a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sa3 sa3Var = (sa3) obj;
            Rect rect = new Rect(sa3Var.a);
            Rect rect2 = new Rect(rect);
            int i3 = -this.a;
            rect2.inset(i3, i3);
            arrayList2.add(new ta3(sa3Var.b, rect, rect2));
        }
        this.b = arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object obj;
        ta3 ta3Var;
        boolean zContains;
        View view;
        boolean zDispatchTouchEvent;
        motionEvent.getClass();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                ta3 ta3Var2 = this.c;
                if (ta3Var2 != null) {
                    zContains = ta3Var2.b.contains(x, y);
                    ta3Var = ta3Var2;
                } else {
                    ta3Var = null;
                }
            } else {
                ta3Var = this.c;
                if (actionMasked == 3) {
                    zContains = false;
                }
            }
            if (ta3Var == null) {
                return false;
            }
            view = ta3Var.c;
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (zContains) {
                motionEvent.setLocation(view.getWidth() / 2.0f, view.getHeight() / 2.0f);
            } else {
                float f = -(this.a * 2);
                motionEvent.setLocation(f, f);
            }
            zDispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
            motionEvent.setLocation(x2, y2);
            if (actionMasked == 1 && actionMasked != 3 && zDispatchTouchEvent) {
                return zDispatchTouchEvent;
            }
            this.c = null;
            return zDispatchTouchEvent;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (!((ta3) obj).a.contains(x, y));
        ta3Var = (ta3) obj;
        this.c = ta3Var;
        zContains = true;
        if (ta3Var == null) {
            return false;
        }
        view = ta3Var.c;
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        if (zContains) {
            motionEvent.setLocation(view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        } else {
            float f2 = -(this.a * 2);
            motionEvent.setLocation(f2, f2);
        }
        zDispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
        motionEvent.setLocation(x3, y3);
        if (actionMasked == 1) {
        }
        this.c = null;
        return zDispatchTouchEvent;
    }
}
