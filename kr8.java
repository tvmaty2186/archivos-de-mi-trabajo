package defpackage;

import com.bumptech.glide.Registry$MissingComponentException;
import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kr8 {
    public final ee6 a;
    public final yr b;
    public final ee6 c;
    public final ym d;
    public final v12 e;
    public final x68 f;
    public final wt9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ah6 f3520h = new ah6(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hw5 f3521i = new hw5();
    public final i93 j;

    public kr8() {
        i93 i93Var = new i93(new n38(20), 3, new s62(10), new k53(10));
        this.j = i93Var;
        this.a = new ee6(i93Var);
        this.b = new yr(2);
        this.c = new ee6(15);
        this.d = new ym();
        int i2 = 0;
        this.e = new v12(0);
        this.f = new x68(2);
        this.g = new wt9(28);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        ee6 ee6Var = this.c;
        synchronized (ee6Var) {
            try {
                ArrayList arrayList2 = new ArrayList((ArrayList) ee6Var.b);
                ((ArrayList) ee6Var.b).clear();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((ArrayList) ee6Var.b).add((String) obj);
                }
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    String str = (String) obj2;
                    if (!arrayList.contains(str)) {
                        ((ArrayList) ee6Var.b).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Class cls, u83 u83Var) {
        yr yrVar = this.b;
        synchronized (yrVar) {
            yrVar.a.add(new x83(cls, u83Var));
        }
    }

    public final void b(Class cls, mw8 mw8Var) {
        ym ymVar = this.d;
        synchronized (ymVar) {
            ymVar.a.add(new nw8(cls, mw8Var));
        }
    }

    public final void c(Class cls, Class cls2, rl6 rl6Var) {
        ee6 ee6Var = this.a;
        synchronized (ee6Var) {
            ((ve9) ee6Var.b).h(cls, cls2, rl6Var);
            ((v12) ee6Var.c).a.clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, iw8 iw8Var) {
        ee6 ee6Var = this.c;
        synchronized (ee6Var) {
            ee6Var.r(str).add(new jw8(cls, cls2, iw8Var));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        wt9 wt9Var = this.g;
        synchronized (wt9Var) {
            arrayList = (ArrayList) wt9Var.b;
        }
        if (arrayList.isEmpty()) {
            throw new Registry$MissingComponentException() { // from class: com.bumptech.glide.Registry$NoImageHeaderParserException
            };
        }
        return arrayList;
    }

    public final List f(Object obj) {
        List listUnmodifiableList;
        ee6 ee6Var = this.a;
        ee6Var.getClass();
        Class<?> cls = obj.getClass();
        synchronized (ee6Var) {
            sl6 sl6Var = (sl6) ((v12) ee6Var.c).a.get(cls);
            listUnmodifiableList = sl6Var == null ? null : sl6Var.a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(((ve9) ee6Var.b).t(cls));
                if (((sl6) ((v12) ee6Var.c).a.put(cls, new sl6(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new Registry$NoModelLoaderAvailableException(obj);
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            ql6 ql6Var = (ql6) listUnmodifiableList.get(i2);
            if (ql6Var.b(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i2);
                    z = false;
                }
                arrayList.add(ql6Var);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry$NoModelLoaderAvailableException(obj, (List<ql6>) listUnmodifiableList);
        }
        return arrayList;
    }

    public final u12 g(Object obj) {
        u12 u12VarB;
        v12 v12Var = this.e;
        synchronized (v12Var) {
            try {
                in7.p(obj);
                t12 t12Var = (t12) v12Var.a.get(obj.getClass());
                if (t12Var == null) {
                    for (t12 t12Var2 : v12Var.a.values()) {
                        if (t12Var2.a().isAssignableFrom(obj.getClass())) {
                            t12Var = t12Var2;
                            break;
                        }
                    }
                }
                if (t12Var == null) {
                    t12Var = v12.b;
                }
                u12VarB = t12Var.b(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return u12VarB;
    }

    public final void h(t12 t12Var) {
        v12 v12Var = this.e;
        synchronized (v12Var) {
            v12Var.a.put(t12Var.a(), t12Var);
        }
    }

    public final void i(Class cls, Class cls2, ww8 ww8Var) {
        x68 x68Var = this.f;
        synchronized (x68Var) {
            x68Var.a.add(new hia(cls, cls2, ww8Var));
        }
    }

    public final void j(pd7 pd7Var) {
        ArrayList arrayListV;
        ee6 ee6Var = this.a;
        synchronized (ee6Var) {
            ve9 ve9Var = (ve9) ee6Var.b;
            synchronized (ve9Var) {
                arrayListV = ve9Var.V();
                ve9Var.h(r94.class, InputStream.class, pd7Var);
            }
            int size = arrayListV.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListV.get(i2);
                i2++;
                ((rl6) obj).getClass();
            }
            ((v12) ee6Var.c).a.clear();
        }
    }
}
