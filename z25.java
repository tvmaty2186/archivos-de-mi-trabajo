package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.player.view.l;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z25 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ q b;

    public /* synthetic */ z25(q qVar, int i2) {
        this.a = i2;
        this.b = qVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        int i2 = this.a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                motionEvent.getClass();
                ((b35) qVar).o.invoke();
                return true;
            case 1:
            default:
                return super.onDoubleTap(motionEvent);
            case 2:
                motionEvent.getClass();
                ((l) qVar).q.invoke();
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        int i2 = this.a;
        q qVar = this.b;
        switch (i2) {
            case 1:
                motionEvent.getClass();
                e5b e5bVar = (e5b) qVar;
                if (motionEvent.getX() < e5bVar.A / 3.0f || motionEvent.getX() > (e5bVar.A * 2.0f) / 3.0f) {
                    e5bVar.B = true;
                    iw3 iw3Var = e5bVar.w;
                    if (iw3Var != null) {
                        iw3Var.invoke();
                    }
                }
                break;
            case 2:
                motionEvent.getClass();
                l lVar = (l) qVar;
                if (motionEvent.getX() < lVar.B / 3.0f || motionEvent.getX() > (lVar.B * 2.0f) / 3.0f) {
                    lVar.C = true;
                    lVar.r.invoke();
                }
                break;
            default:
                super.onLongPress(motionEvent);
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        int i2 = this.a;
        q qVar = this.b;
        motionEvent.getClass();
        switch (i2) {
            case 0:
                ((b35) qVar).n.invoke();
                break;
            case 1:
                iw3 iw3Var = ((e5b) qVar).v;
                if (iw3Var != null) {
                    iw3Var.invoke();
                }
                break;
            default:
                ((l) qVar).p.invoke();
                break;
        }
        return true;
    }
}
