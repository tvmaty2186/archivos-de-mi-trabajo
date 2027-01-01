package defpackage;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle$State;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r59 implements bbb {
    public final Application a;
    public final abb b;
    public final Bundle c;
    public final qr5 d;
    public final n59 e;

    public r59(Application application, q59 q59Var, Bundle bundle) {
        abb abbVar;
        q59Var.getClass();
        this.e = q59Var.getSavedStateRegistry();
        this.d = q59Var.getLifecycle();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (abb.c == null) {
                abb.c = new abb(application);
            }
            abbVar = abb.c;
            abbVar.getClass();
        } else {
            abbVar = new abb(null);
        }
        this.b = abbVar;
    }

    @Override // defpackage.bbb
    public final xab a(Class cls, cr6 cr6Var) {
        LinkedHashMap linkedHashMap = cr6Var.a;
        String str = (String) linkedHashMap.get(dbb.a);
        if (str == null) {
            j2b.h("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(i59.a) == null || linkedHashMap.get(i59.b) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            j2b.h("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(abb.d);
        boolean zIsAssignableFrom = qm.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? s59.a(cls, s59.b) : s59.a(cls, s59.a);
        if (constructorA == null) {
            return this.b.a(cls, cr6Var);
        }
        return (!zIsAssignableFrom || application == null) ? s59.b(cls, constructorA, i59.a(cr6Var)) : s59.b(cls, constructorA, application, i59.a(cr6Var));
    }

    @Override // defpackage.bbb
    public final xab b(c81 c81Var, cr6 cr6Var) {
        return a(rv.H(c81Var), cr6Var);
    }

    @Override // defpackage.bbb
    public final xab c(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        zg0.p("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public final xab d(Class cls, String str) {
        e59 e59Var;
        qr5 qr5Var = this.d;
        if (qr5Var == null) {
            zg0.v("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = qm.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? s59.a(cls, s59.b) : s59.a(cls, s59.a);
        if (constructorA == null) {
            if (application != null) {
                return this.b.c(cls);
            }
            if (cbb.a == null) {
                cbb.a = new cbb();
            }
            cbb.a.getClass();
            return bxb.u(cls);
        }
        n59 n59Var = this.e;
        n59Var.getClass();
        Bundle bundleA = n59Var.a(str);
        if (bundleA == null) {
            bundleA = this.c;
        }
        if (bundleA == null) {
            e59Var = new e59();
        } else {
            ClassLoader classLoader = e59.class.getClassLoader();
            classLoader.getClass();
            bundleA.setClassLoader(classLoader);
            MapBuilder mapBuilder = new MapBuilder(bundleA.size());
            for (String str2 : bundleA.keySet()) {
                str2.getClass();
                mapBuilder.put(str2, bundleA.get(str2));
            }
            e59Var = new e59(mapBuilder.build());
        }
        f59 f59Var = new f59(str, e59Var);
        f59Var.a(n59Var, qr5Var);
        Lifecycle$State lifecycle$StateB = qr5Var.b();
        if (lifecycle$StateB == Lifecycle$State.INITIALIZED || lifecycle$StateB.isAtLeast(Lifecycle$State.STARTED)) {
            n59Var.d();
        } else {
            qr5Var.a(new qw3(3, qr5Var, n59Var));
        }
        xab xabVarB = (!zIsAssignableFrom || application == null) ? s59.b(cls, constructorA, e59Var) : s59.b(cls, constructorA, application, e59Var);
        xabVarB.a("androidx.lifecycle.savedstate.vm.tag", f59Var);
        return xabVarB;
    }

    public final void e(xab xabVar) {
        qr5 qr5Var = this.d;
        if (qr5Var != null) {
            n59 n59Var = this.e;
            n59Var.getClass();
            r34.k(xabVar, n59Var, qr5Var);
        }
    }
}
