package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ue5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ we5 b;

    public ue5(we5 we5Var) {
        this.b = we5Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        View viewI;
        c0 childViewHolder;
        we5 we5Var = this.b;
        bqa bqaVar = we5Var.m;
        if (!this.a || (viewI = we5Var.i(motionEvent)) == null || (childViewHolder = we5Var.q.getChildViewHolder(viewI)) == null) {
            return;
        }
        RecyclerView recyclerView = we5Var.q;
        int iF = bqaVar.f(recyclerView, childViewHolder);
        WeakHashMap weakHashMap = d7b.a;
        if ((te5.a(iF, recyclerView.getLayoutDirection()) & 16711680) != 0) {
            int pointerId = motionEvent.getPointerId(0);
            int i2 = we5Var.l;
            if (pointerId == i2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                we5Var.d = x;
                we5Var.e = y;
                we5Var.f4486i = 0.0f;
                we5Var.f4485h = 0.0f;
                bqaVar.getClass();
            }
        }
    }
}
