package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v18 {
    public final List a;
    public final hm9 b;
    public int c;

    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    public v18(List list, hm9 hm9Var) {
        list.getClass();
        this.a = list;
        this.b = hm9Var;
        MotionEvent motionEvent = hm9Var != null ? (MotionEvent) ((ee6) hm9Var.d).c : null;
        if (motionEvent != null) {
            motionEvent.getButtonState();
        }
        MotionEvent motionEvent2 = hm9Var != null ? (MotionEvent) ((ee6) hm9Var.d).c : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = hm9Var != null ? (MotionEvent) ((ee6) hm9Var.d).c : null;
        int i2 = 0;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i2 = 1;
            } else if (actionMasked == 1) {
                i2 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i2 = 1;
                        break;
                    case 6:
                        i2 = 2;
                        break;
                    case 7:
                        i2 = 3;
                        break;
                    case 8:
                        i2 = 6;
                        break;
                    case 9:
                        i2 = 4;
                        break;
                    case 10:
                        i2 = 5;
                        break;
                }
            } else {
                i2 = 3;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i2 < size) {
                    c28 c28Var = (c28) list.get(i2);
                    if (l55.u(c28Var)) {
                        i2 = 2;
                    } else if (l55.s(c28Var)) {
                        i2 = 1;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = 3;
                }
            }
        }
        this.c = i2;
    }
}
