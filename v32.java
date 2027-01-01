package defpackage;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry$MissingComponentException;
import defpackage.ij6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v32 {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public h94 c;
    public Object d;
    public int e;
    public int f;
    public Class g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h93 f4342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ih7 f4343i;
    public Map j;
    public Class k;
    public boolean l;
    public boolean m;
    public ll5 n;
    public Priority o;
    public pv2 p;
    public boolean q;
    public boolean r;

    public final ArrayList a() {
        boolean z = this.m;
        ArrayList arrayList = this.b;
        if (!z) {
            this.m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i2 = 0; i2 < size; i2++) {
                pl6 pl6Var = (pl6) arrayListB.get(i2);
                ll5 ll5Var = pl6Var.a;
                List list = pl6Var.b;
                if (!arrayList.contains(ll5Var)) {
                    arrayList.add(pl6Var.a);
                }
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (!arrayList.contains(list.get(i3))) {
                        arrayList.add(list.get(i3));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z = this.l;
        ArrayList arrayList = this.a;
        if (!z) {
            this.l = true;
            arrayList.clear();
            List listF = this.c.a().f(this.d);
            int size = listF.size();
            for (int i2 = 0; i2 < size; i2++) {
                pl6 pl6VarA = ((ql6) listF.get(i2)).a(this.d, this.e, this.f, this.f4343i);
                if (pl6VarA != null) {
                    arrayList.add(pl6VarA);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final gw5 c(Class cls) {
        gw5 gw5Var;
        Class cls2;
        Class cls3;
        Class cls4;
        gw5 gw5Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ww8 ww8Var;
        Class cls5 = cls;
        kr8 kr8VarA = this.c.a();
        Class cls6 = this.g;
        Class cls7 = this.k;
        hw5 hw5Var = kr8VarA.f3521i;
        up6 up6Var = (up6) hw5Var.b.getAndSet(null);
        if (up6Var == null) {
            up6Var = new up6();
        }
        up6Var.a = cls5;
        up6Var.b = cls6;
        up6Var.c = cls7;
        synchronized (hw5Var.a) {
            gw5Var = (gw5) hw5Var.a.get(up6Var);
        }
        hw5Var.b.set(up6Var);
        kr8VarA.f3521i.getClass();
        if (hw5.c.equals(gw5Var)) {
            return null;
        }
        if (gw5Var != null) {
            return gw5Var;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayListS = kr8VarA.c.s(cls5, cls6);
        int size = arrayListS.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            Class<?> cls8 = (Class) arrayListS.get(i3);
            ArrayList arrayListH = kr8VarA.f.h(cls8, cls7);
            int size2 = arrayListH.size();
            int i5 = 0;
            while (i5 < size2) {
                int i6 = i5 + 1;
                Class cls9 = (Class) arrayListH.get(i5);
                ee6 ee6Var = kr8VarA.c;
                synchronized (ee6Var) {
                    arrayList = new ArrayList();
                    ArrayList arrayList4 = (ArrayList) ee6Var.b;
                    int size3 = arrayList4.size();
                    arrayList2 = arrayListH;
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj = arrayList4.get(i7);
                        int i8 = i7 + 1;
                        String str = (String) obj;
                        int i9 = size2;
                        List list = (List) ((HashMap) ee6Var.c).get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                jw8 jw8Var = (jw8) it.next();
                                Iterator it2 = it;
                                if (jw8Var.a.isAssignableFrom(cls5) && cls8.isAssignableFrom(jw8Var.b)) {
                                    arrayList.add(jw8Var.c);
                                }
                                it = it2;
                            }
                        }
                        size2 = i9;
                        i7 = i8;
                    }
                    i2 = size2;
                }
                x68 x68Var = kr8VarA.f;
                synchronized (x68Var) {
                    if (cls9.isAssignableFrom(cls8)) {
                        ww8Var = kl4.d;
                    } else {
                        ArrayList arrayList5 = x68Var.a;
                        int size4 = arrayList5.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size4) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            Object obj2 = arrayList5.get(i10);
                            i10++;
                            hia hiaVar = (hia) obj2;
                            ArrayList arrayList6 = arrayList5;
                            if (hiaVar.a.isAssignableFrom(cls8) && cls9.isAssignableFrom(hiaVar.b)) {
                                ww8Var = hiaVar.c;
                                break;
                            }
                            cls5 = cls;
                            arrayList5 = arrayList6;
                        }
                    }
                }
                arrayList3.add(new w32(cls5, cls8, cls9, arrayList, ww8Var, kr8VarA.j));
                cls5 = cls;
                i5 = i6;
                arrayListH = arrayList2;
                size2 = i2;
            }
            cls5 = cls;
            i3 = i4;
        }
        if (arrayList3.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            gw5Var2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            gw5Var2 = new gw5(cls2, cls3, cls4, arrayList3, kr8VarA.j);
        }
        hw5 hw5Var2 = kr8VarA.f3521i;
        synchronized (hw5Var2.a) {
            hw5Var2.a.put(new up6(cls2, cls3, cls4), gw5Var2 != null ? gw5Var2 : hw5.c);
        }
        return gw5Var2;
    }

    public final u83 d(Object obj) {
        u83 u83Var;
        yr yrVar = this.c.a().b;
        Class<?> cls = obj.getClass();
        synchronized (yrVar) {
            ArrayList arrayList = yrVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    u83Var = null;
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                x83 x83Var = (x83) obj2;
                if (x83Var.a.isAssignableFrom(cls)) {
                    u83Var = x83Var.b;
                    break;
                }
            }
        }
        if (u83Var != null) {
            return u83Var;
        }
        final Class<?> cls2 = obj.getClass();
        throw new Registry$MissingComponentException(cls2) { // from class: com.bumptech.glide.Registry$NoSourceEncoderAvailableException
            {
                super(ij6.m(cls2, "Failed to find source encoder for data class: "));
            }
        };
    }

    public final via e(Class cls) {
        via viaVar = (via) this.j.get(cls);
        if (viaVar == null) {
            for (Map.Entry entry : this.j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    viaVar = (via) entry.getValue();
                    break;
                }
            }
        }
        if (viaVar != null) {
            return viaVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return csa.b;
        }
        my5.i("Missing transformation for ", cls, ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        return null;
    }
}
