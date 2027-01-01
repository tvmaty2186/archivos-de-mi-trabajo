package defpackage;

import android.view.View;
import androidx.lifecycle.Lifecycle$Event;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class je9 implements Runnable {
    public final /* synthetic */ int a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public je9(fs5 fs5Var, Lifecycle$Event lifecycle$Event) {
        fs5Var.getClass();
        lifecycle$Event.getClass();
        this.c = fs5Var;
        this.d = lifecycle$Event;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h9c h9cVar;
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                if (!this.b) {
                    ((fs5) obj2).f((Lifecycle$Event) obj);
                    this.b = true;
                }
                break;
            default:
                View view = (View) obj2;
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) obj;
                h8b h8bVar = swipeDismissBehavior.a;
                if (h8bVar != null && h8bVar.h()) {
                    WeakHashMap weakHashMap = d7b.a;
                    view.postOnAnimation(this);
                    break;
                } else if (this.b && (h9cVar = swipeDismissBehavior.b) != null) {
                    h9cVar.C(view);
                    break;
                }
                break;
        }
    }

    public je9(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.d = swipeDismissBehavior;
        this.c = view;
        this.b = z;
    }
}
