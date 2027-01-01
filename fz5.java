package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.helpers.NOPLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class fz5 {
    public static volatile int a;
    public static final du6 b = new du6(1);
    public static final du6 c = new du6(0);
    public static volatile du6 d;
    public static final String[] e;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            property.equalsIgnoreCase("true");
        }
        e = new String[]{MBridgeConstans.NATIVE_VIDEO_VERSION};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = fz5.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        du6 du6Var = null;
        if (property != null && !property.isEmpty()) {
            try {
                bh7.K();
                du6Var = (du6) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e2) {
                bh7.L(e2);
            } catch (ClassNotFoundException e3) {
                e = e3;
                bh7.L(e);
            } catch (IllegalAccessException e4) {
                e = e4;
                bh7.L(e);
            } catch (InstantiationException e5) {
                e = e5;
                bh7.L(e);
            } catch (NoSuchMethodException e6) {
                e = e6;
                bh7.L(e);
            } catch (InvocationTargetException e7) {
                e = e7;
                bh7.L(e);
            }
        }
        if (du6Var != null) {
            arrayList.add(du6Var);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(du6.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: ez5
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(du6.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((du6) it.next());
            } catch (ServiceConfigurationError e8) {
                e8.getMessage();
                bh7.K();
            }
        }
        return arrayList;
    }

    public static cz5 b(String str) {
        du6 du6Var;
        ao4 ao4Var;
        if (a == 0) {
            synchronized (fz5.class) {
                try {
                    if (a == 0) {
                        a = 1;
                        c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i2 = a;
        if (i2 == 1) {
            du6Var = b;
        } else {
            if (i2 == 2) {
                j2b.h("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
                return null;
            }
            if (i2 == 3) {
                du6Var = d;
            } else {
                if (i2 != 4) {
                    j2b.h("Unreachable code");
                    return null;
                }
                du6Var = c;
            }
        }
        switch (du6Var.a) {
            case 0:
                ao4Var = (q57) du6Var.b;
                break;
            default:
                ao4Var = (i1a) du6Var.b;
                break;
        }
        return ao4Var.d(str);
    }

    public static final void c() {
        try {
            ArrayList arrayListA = a();
            if (arrayListA.size() > 1) {
                bh7.K();
                int size = arrayListA.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListA.get(i2);
                    i2++;
                    Objects.toString((du6) obj);
                    bh7.K();
                }
                bh7.K();
            }
            if (arrayListA.isEmpty()) {
                a = 4;
                bh7.K();
                bh7.K();
                bh7.K();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = fz5.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e2) {
                    bh7.L(e2);
                }
                if (!linkedHashSet.isEmpty()) {
                    bh7.K();
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        Objects.toString((URL) it.next());
                        bh7.K();
                    }
                    bh7.K();
                }
            } else {
                d = (du6) arrayListA.get(0);
                d.getClass();
                a = 3;
                if (!arrayListA.isEmpty() && arrayListA.size() > 1) {
                    Objects.toString(arrayListA.get(0));
                    bh7.K();
                }
            }
            d();
            if (a == 3) {
                try {
                    switch (d.a) {
                        case 0:
                            boolean z = false;
                            for (String str : e) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            Arrays.asList(e).toString();
                            bh7.K();
                            bh7.K();
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (NoSuchFieldError unused) {
                } catch (Throwable th) {
                    bh7.L(th);
                }
            }
        } catch (Exception e3) {
            a = 2;
            bh7.L(e3);
            l2c.q("Unexpected initialization failure", e3);
        }
    }

    public static void d() {
        du6 du6Var = b;
        synchronized (du6Var) {
            try {
                ((i1a) du6Var.b).a = true;
                i1a i1aVar = (i1a) du6Var.b;
                i1aVar.getClass();
                ArrayList arrayList = new ArrayList(i1aVar.b.values());
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    h1a h1aVar = (h1a) obj;
                    h1aVar.b = b(h1aVar.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = ((i1a) b.b).c;
        linkedBlockingQueue.size();
        ArrayList arrayList2 = new ArrayList(128);
        int i3 = 0;
        while (linkedBlockingQueue.drainTo(arrayList2, 128) != 0) {
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                j1a j1aVar = (j1a) obj2;
                if (j1aVar != null) {
                    h1a h1aVar2 = j1aVar.c;
                    String str = h1aVar2.a;
                    if (h1aVar2.b == null) {
                        j2b.h("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(h1aVar2.b instanceof NOPLogger)) {
                        if (!h1aVar2.b()) {
                            bh7.K();
                        } else if (h1aVar2.isEnabledForLevel(j1aVar.a) && h1aVar2.b()) {
                            try {
                                h1aVar2.d.invoke(h1aVar2.b, j1aVar);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i5 = i3 + 1;
                if (i3 == 0) {
                    if (j1aVar.c.b()) {
                        bh7.K();
                        bh7.K();
                        bh7.K();
                    } else if (!(j1aVar.c.b instanceof NOPLogger)) {
                        bh7.K();
                        bh7.K();
                        bh7.K();
                        bh7.K();
                        bh7.K();
                    }
                }
                i3 = i5;
            }
            arrayList2.clear();
        }
        i1a i1aVar2 = (i1a) b.b;
        i1aVar2.b.clear();
        i1aVar2.c.clear();
    }
}
