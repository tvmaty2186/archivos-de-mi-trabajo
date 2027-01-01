package defpackage;

import android.content.Context;
import com.google.firebase.components.MissingDependencyException;
import com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wk1 implements ok1, tj3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final uk1 f4500h = new uk1(0);
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    @Override // defpackage.ok1
    public synchronized tb8 b(xd8 xd8Var) {
        eq5 eq5Var = (eq5) ((HashMap) this.c).get(xd8Var);
        if (eq5Var != null) {
            return eq5Var;
        }
        return f4500h;
    }

    @Override // defpackage.ok1
    public hh7 e(xd8 xd8Var) {
        tb8 tb8VarF = f(xd8Var);
        if (tb8VarF == null) {
            return new hh7(hh7.c, hh7.d);
        }
        return tb8VarF instanceof hh7 ? (hh7) tb8VarF : new hh7(null, tb8VarF);
    }

    @Override // defpackage.ok1
    public synchronized tb8 f(xd8 xd8Var) {
        l8c.a(xd8Var, "Null interface requested.");
        return (tb8) ((HashMap) this.b).get(xd8Var);
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new lwa((Context) ((Provider) this.a).get(), (wj6) ((Provider) this.b).get(), (m29) ((Provider) this.c).get(), (jw) ((jw) this.d).get(), (Executor) ((Provider) this.e).get(), (m29) ((Provider) this.f).get(), new a4a(6), new b4a(), (m29) ((Provider) this.g).get());
    }

    public m90 h() {
        String strConcat = ((PersistedInstallation$RegistrationStatus) this.b) == null ? " registrationStatus" : "";
        if (((Long) this.e) == null) {
            strConcat = strConcat.concat(" expiresInSecs");
        }
        if (((Long) this.f) == null) {
            strConcat = strConcat.concat(" tokenCreationEpochInSecs");
        }
        if (strConcat.isEmpty()) {
            return new m90((String) this.a, (PersistedInstallation$RegistrationStatus) this.b, (String) this.c, (String) this.d, ((Long) this.e).longValue(), ((Long) this.f).longValue(), (String) this.g);
        }
        j2b.h("Missing required properties:".concat(strConcat));
        return null;
    }

    public void i(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            bk1 bk1Var = (bk1) entry.getKey();
            tb8 tb8Var = (tb8) entry.getValue();
            int i2 = bk1Var.d;
            if (i2 == 1 || (i2 == 2 && z)) {
                tb8Var.get();
            }
        }
        yb3 yb3Var = (yb3) this.e;
        synchronized (yb3Var) {
            try {
                arrayDeque = yb3Var.b;
                if (arrayDeque != null) {
                    yb3Var.b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                yz0.o(it.next());
                throw null;
            }
        }
    }

    public void j() {
        HashMap map = (HashMap) this.b;
        HashMap map2 = (HashMap) this.c;
        for (bk1 bk1Var : ((HashMap) this.a).keySet()) {
            for (af2 af2Var : bk1Var.c) {
                boolean z = af2Var.b == 2;
                xd8 xd8Var = af2Var.a;
                if (z && !map2.containsKey(xd8Var)) {
                    Set set = Collections.EMPTY_SET;
                    eq5 eq5Var = new eq5();
                    eq5Var.b = null;
                    eq5Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    eq5Var.a.addAll(set);
                    map2.put(xd8Var, eq5Var);
                } else if (map.containsKey(xd8Var)) {
                    continue;
                } else {
                    int i2 = af2Var.b;
                    if (i2 == 1) {
                        throw new MissingDependencyException("Unsatisfied dependency for component " + bk1Var + ": " + xd8Var);
                    }
                    if (i2 != 2) {
                        map.put(xd8Var, new hh7(hh7.c, hh7.d));
                    }
                }
            }
        }
    }

    public ArrayList k(ArrayList arrayList) {
        HashMap map = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bk1 bk1Var = (bk1) obj;
            if (bk1Var.e == 0) {
                tb8 tb8Var = (tb8) ((HashMap) this.a).get(bk1Var);
                for (xd8 xd8Var : bk1Var.b) {
                    if (map.containsKey(xd8Var)) {
                        arrayList2.add(new im0(15, (hh7) ((tb8) map.get(xd8Var)), tb8Var));
                    } else {
                        map.put(xd8Var, tb8Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public ArrayList l() {
        HashMap map = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            bk1 bk1Var = (bk1) entry.getKey();
            if (bk1Var.e != 0) {
                tb8 tb8Var = (tb8) entry.getValue();
                for (xd8 xd8Var : bk1Var.b) {
                    if (!map2.containsKey(xd8Var)) {
                        map2.put(xd8Var, new HashSet());
                    }
                    ((Set) map2.get(xd8Var)).add(tb8Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                eq5 eq5Var = (eq5) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new im0(16, eq5Var, (tb8) it.next()));
                }
            } else {
                xd8 xd8Var2 = (xd8) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                eq5 eq5Var2 = new eq5();
                eq5Var2.b = null;
                eq5Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                eq5Var2.a.addAll(set);
                map.put(xd8Var2, eq5Var2);
            }
        }
        return arrayList;
    }

    public void m(PersistedInstallation$RegistrationStatus persistedInstallation$RegistrationStatus) {
        if (persistedInstallation$RegistrationStatus != null) {
            this.b = persistedInstallation$RegistrationStatus;
        } else {
            j2b.o("Null registrationStatus");
        }
    }
}
