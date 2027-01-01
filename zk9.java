package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zk9 implements dsb {
    public static volatile zk9 c;
    public static final ReentrantLock d = new ReentrantLock();
    public final dh3 a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    public zk9(xk9 xk9Var) {
        this.a = xk9Var;
        if (xk9Var != null) {
            xk9Var.d(new du4(this));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.dsb
    public final void a(Context context, sx sxVar, osb osbVar) {
        Object next;
        WindowManager.LayoutParams attributes;
        context.getClass();
        Unit unit = null;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ReentrantLock reentrantLock = d;
            reentrantLock.lock();
            try {
                dh3 dh3Var = this.a;
                if (dh3Var == null) {
                    osbVar.accept(new qtb(EmptyList.INSTANCE));
                    reentrantLock.unlock();
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.b;
                boolean z = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (((yk9) it.next()).a.equals(activity)) {
                            z = true;
                            break;
                        }
                    }
                }
                yk9 yk9Var = new yk9(activity, sxVar, osbVar);
                copyOnWriteArrayList.add(yk9Var);
                if (z) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!activity.equals(((yk9) next).a));
                    yk9 yk9Var2 = (yk9) next;
                    qtb qtbVar = yk9Var2 != null ? yk9Var2.c : null;
                    if (qtbVar != null) {
                        yk9Var.c = qtbVar;
                        yk9Var.b.accept(qtbVar);
                    }
                } else {
                    xk9 xk9Var = (xk9) dh3Var;
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        xk9Var.c(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new jg0(xk9Var, activity));
                    }
                }
                Unit unit2 = Unit.a;
                reentrantLock.unlock();
                unit = Unit.a;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (unit == null) {
            osbVar.accept(new qtb(EmptyList.INSTANCE));
        }
    }

    @Override // defpackage.dsb
    public final void b(ap1 ap1Var) {
        ap1Var.getClass();
        synchronized (d) {
            try {
                if (this.a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (yk9 yk9Var : this.b) {
                    if (yk9Var.b == ap1Var) {
                        arrayList.add(yk9Var);
                    }
                }
                this.b.removeAll(arrayList);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    Activity activity = ((yk9) obj).a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((yk9) it.next()).a.equals(activity)) {
                                }
                            }
                        }
                    }
                    dh3 dh3Var = this.a;
                    if (dh3Var != null) {
                        ((xk9) dh3Var).b(activity);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
