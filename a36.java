package defpackage;

import android.util.Log;
import com.facebook.internal.n0;
import com.facebook.j0;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a36 {
    public final int a;
    public int b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public a36(int i2, int i3) {
        switch (i3) {
            case 1:
                Executor executorD = j0.d();
                this.a = i2;
                this.c = executorD;
                this.d = new ReentrantLock();
                break;
            default:
                this.c = new j72(19);
                this.d = new z26(0);
                this.e = new HashMap();
                this.f = new HashMap();
                this.a = i2;
                break;
        }
    }

    public void a(int i2, Class cls) {
        NavigableMap navigableMapG = g(cls);
        Integer num = (Integer) navigableMapG.get(Integer.valueOf(i2));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapG.remove(Integer.valueOf(i2));
                return;
            } else {
                navigableMapG.put(Integer.valueOf(i2), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i2 + ", this: " + this);
    }

    public void b(int i2) {
        String str;
        while (this.b > i2) {
            Object objX = ((j72) this.c).x();
            in7.p(objX);
            su0 su0VarE = e(objX.getClass());
            this.b -= su0VarE.b() * su0VarE.a(objX);
            a(su0VarE.a(objX), objX.getClass());
            switch (su0VarE.a) {
                case 0:
                    str = "ByteArrayPool";
                    break;
                default:
                    str = "IntegerArrayPool";
                    break;
            }
            if (Log.isLoggable(str, 2)) {
                su0VarE.a(objX);
            }
        }
    }

    public void c(n0 n0Var) {
        n0 n0Var2;
        ReentrantLock reentrantLock = (ReentrantLock) this.d;
        reentrantLock.lock();
        if (n0Var != null) {
            this.f = n0Var.b((n0) this.f);
            this.b--;
        }
        if (this.b < this.a) {
            n0Var2 = (n0) this.e;
            if (n0Var2 != null) {
                this.e = n0Var2.b(n0Var2);
                this.f = n0Var2.a((n0) this.f, false);
                this.b++;
                n0Var2.a = true;
            }
        } else {
            n0Var2 = null;
        }
        reentrantLock.unlock();
        if (n0Var2 != null) {
            ((Executor) this.c).execute(new a2c(7, n0Var2, this));
        }
    }

    public synchronized Object d(int i2, Class cls) {
        y26 y26Var;
        int i3;
        try {
            Integer num = (Integer) g(cls).ceilingKey(Integer.valueOf(i2));
            boolean z = num != null && ((i3 = this.b) == 0 || this.a / i3 >= 2 || num.intValue() <= i2 * 8);
            z26 z26Var = (z26) this.d;
            if (z) {
                int iIntValue = num.intValue();
                a38 a38VarJ = (a38) ((ArrayDeque) z26Var.b).poll();
                if (a38VarJ == null) {
                    a38VarJ = z26Var.J();
                }
                y26Var = (y26) a38VarJ;
                y26Var.b = iIntValue;
                y26Var.c = cls;
            } else {
                a38 a38VarJ2 = (a38) ((ArrayDeque) z26Var.b).poll();
                if (a38VarJ2 == null) {
                    a38VarJ2 = z26Var.J();
                }
                y26Var = (y26) a38VarJ2;
                y26Var.b = i2;
                y26Var.c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f(y26Var, cls);
    }

    public su0 e(Class cls) {
        su0 su0Var;
        HashMap map = (HashMap) this.f;
        su0 su0Var2 = (su0) map.get(cls);
        if (su0Var2 != null) {
            return su0Var2;
        }
        if (cls.equals(int[].class)) {
            su0Var = new su0(1);
        } else {
            if (!cls.equals(byte[].class)) {
                zg0.p("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            su0Var = new su0(0);
        }
        map.put(cls, su0Var);
        return su0Var;
    }

    public Object f(y26 y26Var, Class cls) {
        su0 su0VarE = e(cls);
        Object objN = ((j72) this.c).n(y26Var);
        if (objN != null) {
            this.b -= su0VarE.b() * su0VarE.a(objN);
            a(su0VarE.a(objN), cls);
        }
        if (objN != null) {
            return objN;
        }
        int i2 = y26Var.b;
        switch (su0VarE.a) {
            case 0:
                return new byte[i2];
            default:
                return new int[i2];
        }
    }

    public NavigableMap g(Class cls) {
        HashMap map = (HashMap) this.e;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public synchronized void h(Object obj) {
        Class<?> cls = obj.getClass();
        su0 su0VarE = e(cls);
        int iA = su0VarE.a(obj);
        int iB = su0VarE.b() * iA;
        if (iB <= this.a / 2) {
            z26 z26Var = (z26) this.d;
            a38 a38VarJ = (a38) ((ArrayDeque) z26Var.b).poll();
            if (a38VarJ == null) {
                a38VarJ = z26Var.J();
            }
            y26 y26Var = (y26) a38VarJ;
            y26Var.b = iA;
            y26Var.c = cls;
            ((j72) this.c).w(y26Var, obj);
            NavigableMap navigableMapG = g(cls);
            Integer num = (Integer) navigableMapG.get(Integer.valueOf(y26Var.b));
            Integer numValueOf = Integer.valueOf(y26Var.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapG.put(numValueOf, Integer.valueOf(iIntValue));
            this.b += iB;
            b(this.a);
        }
    }
}
