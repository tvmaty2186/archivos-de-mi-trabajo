package defpackage;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tk4 {
    public float a;
    public float b;
    public boolean c;

    public final boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getHistorySize() != 0) {
            float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
            float x = motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0);
            if (Math.abs(x) >= Math.abs(y)) {
                this.a = view.getTranslationX();
                this.b = x;
                this.c = x > 0.0f;
                return true;
            }
        }
        return false;
    }
}
