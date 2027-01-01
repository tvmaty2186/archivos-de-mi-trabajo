package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$Priority;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$RunMode;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$StartPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class x36 {
    public final n36 a;
    public final jx5 b;
    public int e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4545i;
    public boolean j;
    public int k;
    public int l;
    public final ArrayList c = new ArrayList();
    public final Handler d = new Handler(Looper.getMainLooper());
    public final wc2 m = new wc2(this, 1);

    public x36(n36 n36Var, jx5 jx5Var) {
        this.a = n36Var;
        this.b = jx5Var;
    }

    public final void a(MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode) {
        w36 w36VarB;
        if (((Boolean) this.a.invoke()).booleanValue() && (w36VarB = b(mainActivityStartupTaskOrchestrator$RunMode)) != null) {
            this.c.remove(w36VarB);
            try {
                w36VarB.g.invoke();
            } catch (Throwable unused) {
            }
        }
    }

    public final w36 b(MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode) {
        Object next;
        MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.c;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            w36 w36Var = (w36) obj;
            if (this.f || w36Var.e == MainActivityStartupTaskOrchestrator$StartPolicy.IMMEDIATE) {
                if (((Boolean) w36Var.f.invoke()).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int weight = ((w36) next).b.getWeight();
                do {
                    Object next2 = it.next();
                    int weight2 = ((w36) next2).b.getWeight();
                    if (weight > weight2) {
                        next = next2;
                        weight = weight2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        w36 w36Var2 = (w36) next;
        if (w36Var2 == null || (mainActivityStartupTaskOrchestrator$Priority = w36Var2.b) == null) {
            return null;
        }
        qn3 qn3Var = new qn3(new qn3(CollectionsKt.F(arrayList), true, new nd4(mainActivityStartupTaskOrchestrator$Priority, 18)), true, new nd4(mainActivityStartupTaskOrchestrator$RunMode, 19));
        se7 se7Var = new se7(23);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = qn3Var.iterator();
        while (it2.hasNext()) {
            arrayList3.add(it2.next());
        }
        gd1.r(arrayList3, se7Var);
        Iterator it3 = arrayList3.iterator();
        return (w36) (it3.hasNext() ? it3.next() : null);
    }

    public final boolean c() {
        if (this.f) {
            return true;
        }
        ArrayList arrayList = this.c;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (((w36) obj).e == MainActivityStartupTaskOrchestrator$StartPolicy.IMMEDIATE) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d(Function0 function0) {
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
            return;
        }
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler == null) {
            mainHandler = this.d;
        }
        mainHandler.post(new oc(22, function0));
    }

    public final void e() {
        if (c()) {
            boolean z = this.f4544h;
            n36 n36Var = this.a;
            int i2 = 1;
            if (!z && ((Boolean) n36Var.invoke()).booleanValue() && b(MainActivityStartupTaskOrchestrator$RunMode.MAIN_POST) != null) {
                this.f4544h = true;
                int i3 = this.k;
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler == null) {
                    mainHandler = this.d;
                }
                mainHandler.post(new s20(this, i3, 12));
            }
            if (!this.f4545i && !this.j && ((Boolean) n36Var.invoke()).booleanValue() && b(MainActivityStartupTaskOrchestrator$RunMode.IDLE) != null) {
                this.f4545i = true;
                this.l = this.k;
                d(new v36(this, i2));
            }
            if (this.f && !this.g && this.c.isEmpty()) {
                this.g = true;
                try {
                    this.b.invoke();
                } catch (Throwable unused) {
                }
            }
        }
    }
}
