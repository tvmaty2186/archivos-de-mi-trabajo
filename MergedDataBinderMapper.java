package androidx.databinding;

import android.util.Log;
import android.view.View;
import defpackage.o02;
import defpackage.w7b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MergedDataBinderMapper extends o02 {
    public final HashSet a = new HashSet();
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();

    @Override // defpackage.o02
    public final w7b b(int i2, View view) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            w7b w7bVarB = ((o02) it.next()).b(i2, view);
            if (w7bVarB != null) {
                return w7bVarB;
            }
        }
        if (f()) {
            return b(i2, view);
        }
        return null;
    }

    @Override // defpackage.o02
    public final w7b c(View[] viewArr, int i2) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            w7b w7bVarC = ((o02) it.next()).c(viewArr, i2);
            if (w7bVarC != null) {
                return w7bVarC;
            }
        }
        if (f()) {
            return c(viewArr, i2);
        }
        return null;
    }

    @Override // defpackage.o02
    public final int d(String str) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            int iD = ((o02) it.next()).d(str);
            if (iD != 0) {
                return iD;
            }
        }
        if (f()) {
            return d(str);
        }
        return 0;
    }

    public final void e(o02 o02Var) {
        if (this.a.add(o02Var.getClass())) {
            this.b.add(o02Var);
            Iterator it = o02Var.a().iterator();
            while (it.hasNext()) {
                e((o02) it.next());
            }
        }
    }

    public final boolean f() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.c;
        boolean z = false;
        for (String str : copyOnWriteArrayList) {
            try {
                Class<?> cls = Class.forName(str);
                if (o02.class.isAssignableFrom(cls)) {
                    e((o02) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e);
            } catch (InstantiationException e2) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e2);
            }
        }
        return z;
    }
}
