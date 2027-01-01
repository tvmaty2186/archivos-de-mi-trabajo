package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class abb extends cbb {
    public static abb c;
    public static final a4a d = new a4a(5);
    public final Application b;

    public abb(Application application) {
        this.b = application;
    }

    @Override // defpackage.cbb, defpackage.bbb
    public final xab a(Class cls, cr6 cr6Var) {
        if (this.b != null) {
            return c(cls);
        }
        Application application = (Application) cr6Var.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!qm.class.isAssignableFrom(cls)) {
            return bxb.u(cls);
        }
        zg0.p("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // defpackage.cbb, defpackage.bbb
    public final xab c(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        zg0.v("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final xab d(Class cls, Application application) {
        if (!qm.class.isAssignableFrom(cls)) {
            return bxb.u(cls);
        }
        try {
            xab xabVar = (xab) cls.getConstructor(Application.class).newInstance(application);
            xabVar.getClass();
            return xabVar;
        } catch (IllegalAccessException e) {
            x7c.o(ij6.m(cls, "Cannot create an instance of "), e);
            return null;
        } catch (InstantiationException e2) {
            x7c.o(ij6.m(cls, "Cannot create an instance of "), e2);
            return null;
        } catch (NoSuchMethodException e3) {
            x7c.o(ij6.m(cls, "Cannot create an instance of "), e3);
            return null;
        } catch (InvocationTargetException e4) {
            x7c.o(ij6.m(cls, "Cannot create an instance of "), e4);
            return null;
        }
    }
}
