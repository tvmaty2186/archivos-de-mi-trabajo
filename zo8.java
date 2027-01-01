package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zo8 implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ zo8(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                q59 q59Var = (q59) obj;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
                    zg0.o("Next event must be ON_CREATE");
                    return;
                }
                ds5Var.getLifecycle().c(this);
                Bundle bundleA = q59Var.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList arrayListD = jna.D(bundleA);
                if (arrayListD == null) {
                    j2b.h("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = arrayListD.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayListD.get(i3);
                    i3++;
                    String str = (String) obj2;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, zo8.class.getClassLoader()).asSubclass(l59.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                ((rq5) ((l59) objNewInstance)).a(q59Var);
                            } catch (Exception e) {
                                x7c.o(jl5.h("Failed to instantiate ", str), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        x7c.o(yz0.h("Class ", str, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                ComponentActivity componentActivity = (ComponentActivity) obj;
                ComponentActivity.access$ensureViewModelStore(componentActivity);
                componentActivity.getLifecycle().c(this);
                return;
            default:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
                    l57.q(lifecycle$Event, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    ds5Var.getLifecycle().c(this);
                    ((j59) obj).b();
                    return;
                }
        }
    }
}
