package defpackage;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleObserver;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xr5 implements pr5, LifecycleObserver {
    public final HashSet a = new HashSet();
    public final qr5 b;

    public xr5(qr5 qr5Var) {
        this.b = qr5Var;
        qr5Var.a(this);
    }

    @Override // defpackage.pr5
    public final void i(yr5 yr5Var) {
        this.a.add(yr5Var);
        qr5 qr5Var = this.b;
        if (qr5Var.b() == Lifecycle$State.DESTROYED) {
            yr5Var.onDestroy();
        } else if (qr5Var.b().isAtLeast(Lifecycle$State.STARTED)) {
            yr5Var.onStart();
        } else {
            yr5Var.onStop();
        }
    }

    @Override // defpackage.pr5
    public final void m(yr5 yr5Var) {
        this.a.remove(yr5Var);
    }

    @me7(Lifecycle$Event.ON_DESTROY)
    public void onDestroy(@NonNull ds5 ds5Var) {
        ArrayList arrayListG = hya.G(this.a);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((yr5) obj).onDestroy();
        }
        ds5Var.getLifecycle().c(this);
    }

    @me7(Lifecycle$Event.ON_START)
    public void onStart(@NonNull ds5 ds5Var) {
        ArrayList arrayListG = hya.G(this.a);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((yr5) obj).onStart();
        }
    }

    @me7(Lifecycle$Event.ON_STOP)
    public void onStop(@NonNull ds5 ds5Var) {
        ArrayList arrayListG = hya.G(this.a);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((yr5) obj).onStop();
        }
    }
}
