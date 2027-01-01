package defpackage;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class uk4 implements View.OnTouchListener {
    public final ee6 b;
    public final ah6 c;
    public gi7 f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4297h;
    public final hi7 a = new hi7();
    public mp4 g = new nl4(12);
    public final fi7 e = new fi7(this);
    public final ii7 d = new ii7(this);

    public uk4(ee6 ee6Var) {
        this.b = ee6Var;
        ah6 ah6Var = new ah6(this);
        this.c = ah6Var;
        this.f = ah6Var;
        RecyclerView recyclerView = (RecyclerView) ee6Var.b;
        recyclerView.setOnTouchListener(this);
        recyclerView.setOverScrollMode(2);
    }

    public final tk4 a() {
        return new tk4();
    }

    public final void b() {
        this.g = new nl4(12);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                return this.f.l(motionEvent);
            }
            if (action != 3) {
                return false;
            }
        }
        return this.f.g();
    }
}
