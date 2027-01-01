package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.settings.a;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class em3 {
    public Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public em3(Context context) {
        String string;
        String str = ((f80) o78.a.b(context)).a;
        this.a = str;
        File filesDir = context.getFilesDir();
        this.b = filesDir;
        if (str.isEmpty()) {
            string = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            sb.append(str.length() > 40 ? ki1.M(str) : str.replaceAll("[^a-zA-Z0-9.]", "_"));
            string = sb.toString();
        }
        File file = new File(filesDir, string);
        i(file);
        this.c = file;
        File file2 = new File(file, "open-sessions");
        i(file2);
        this.d = file2;
        File file3 = new File(file, "reports");
        i(file3);
        this.e = file3;
        File file4 = new File(file, "priority-reports");
        i(file4);
        this.f = file4;
        File file5 = new File(file, "native-reports");
        i(file5);
        this.g = file5;
    }

    public static q70 a(q70 q70Var, py5 py5Var, em3 em3Var, Map map) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        Map mapUnmodifiableMap3;
        p70 p70VarH = q70Var.h();
        String strO = ((xl3) py5Var.c).o();
        if (strO != null) {
            h9c h9cVarA = vu1.a();
            h9cVarA.E(strO);
            p70VarH.d(h9cVarA.u());
        }
        boolean zIsEmpty = map.isEmpty();
        uo3 uo3Var = (uo3) em3Var.d;
        if (zIsEmpty) {
            pm5 pm5Var = (pm5) ((AtomicMarkableReference) uo3Var.b).getReference();
            synchronized (pm5Var) {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(pm5Var.a));
            }
        } else {
            pm5 pm5Var2 = (pm5) ((AtomicMarkableReference) uo3Var.b).getReference();
            synchronized (pm5Var2) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(pm5Var2.a));
            }
            HashMap map2 = new HashMap(mapUnmodifiableMap);
            for (Map.Entry entry : map.entrySet()) {
                String strA = pm5.a(1024, (String) entry.getKey());
                if (map2.size() < 64 || map2.containsKey(strA)) {
                    map2.put(strA, pm5.a(1024, (String) entry.getValue()));
                }
            }
            mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        }
        List listG = g(mapUnmodifiableMap2);
        pm5 pm5Var3 = (pm5) ((AtomicMarkableReference) ((uo3) em3Var.e).b).getReference();
        synchronized (pm5Var3) {
            mapUnmodifiableMap3 = Collections.unmodifiableMap(new HashMap(pm5Var3.a));
        }
        List listG2 = g(mapUnmodifiableMap3);
        if (!listG.isEmpty() || !listG2.isEmpty()) {
            r70 r70VarI = q70Var.b().i();
            r70VarI.e(listG);
            r70VarI.g(listG2);
            p70VarH.b(r70VarI.a());
        }
        return p70VarH.a();
    }

    public static zu1 b(q70 q70Var, em3 em3Var) {
        List listUnmodifiableList;
        oz8 oz8Var = (oz8) em3Var.f;
        synchronized (oz8Var) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList((ArrayList) oz8Var.b));
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < listUnmodifiableList.size(); i2++) {
            arrayList.add(((nz8) listUnmodifiableList.get(i2)).b());
        }
        if (arrayList.isEmpty()) {
            return q70Var;
        }
        p70 p70VarH = q70Var.h();
        m80 m80VarA = yu1.a();
        m80VarA.b(arrayList);
        p70VarH.e(m80VarA.a());
        return p70VarH.a();
    }

    public static em3 d(Context context, ur4 ur4Var, em3 em3Var, lv lvVar, py5 py5Var, em3 em3Var2, py5 py5Var2, a aVar, py5 py5Var3, ut1 ut1Var, com.google.firebase.crashlytics.internal.concurrency.a aVar2) {
        ev1 ev1Var = new ev1(context, ur4Var, lvVar, py5Var2, aVar);
        gv1 gv1Var = new gv1(em3Var, aVar, ut1Var);
        fv1 fv1Var = l22.b;
        eka.b(context);
        return new em3(ev1Var, gv1Var, new l22(new xt8(eka.a().c(new lw0(l22.c, l22.d)).a("FIREBASE_CRASHLYTICS_REPORT", new y83("json"), l22.e), aVar.b(), py5Var3)), py5Var, em3Var2, ur4Var, aVar2);
    }

    public static List g(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            f70 f70VarA = gu1.a();
            f70VarA.b((String) entry.getKey());
            f70VarA.c((String) entry.getValue());
            arrayList.add(f70VarA.a());
        }
        Collections.sort(arrayList, new v54(6));
        return Collections.unmodifiableList(arrayList);
    }

    public static synchronized void i(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                file.toString();
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean j(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                j(file2);
            }
        }
        return file.delete();
    }

    public static List k(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public void c(String str) {
        File file = new File((File) this.b, str);
        if (file.exists() && j(file)) {
            file.getPath();
        }
    }

    public File e(String str) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        File file2 = new File(file, "native");
        file2.mkdirs();
        return file2;
    }

    public File f(String str, String str2) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public void h(Throwable th, Thread thread, String str, xc3 xc3Var, boolean z) {
        boolean zEquals = str.equals("crash");
        ev1 ev1Var = (ev1) this.a;
        long jC = xc3Var.c();
        Context context = ev1Var.a;
        int i2 = context.getResources().getConfiguration().orientation;
        py5 py5Var = ev1Var.d;
        ve9 ve9VarO = ve9.O(th, py5Var);
        p70 p70VarA = zu1.a();
        p70VarA.g(str);
        p70VarA.f(jC);
        su1 su1VarB = o78.a.b(context);
        int i3 = ((f80) su1VarB).c;
        Boolean boolValueOf = i3 > 0 ? Boolean.valueOf(i3 != 100) : null;
        r70 r70VarA = tu1.a();
        r70VarA.c(boolValueOf);
        r70VarA.d(su1VarB);
        r70VarA.b(o78.a(context));
        r70VarA.h(i2);
        x72 x72VarA = ru1.a();
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) ve9VarO.d;
        a80 a80VarA = qu1.a();
        a80VarA.d(thread.getName());
        a80VarA.c(4);
        a80VarA.b(ev1.d(stackTraceElementArr, 4));
        arrayList.add(a80VarA.a());
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    StackTraceElement[] stackTraceElementArrP = py5Var.p(entry.getValue());
                    a80 a80VarA2 = qu1.a();
                    a80VarA2.d(key.getName());
                    a80VarA2.c(0);
                    a80VarA2.b(ev1.d(stackTraceElementArrP, 0));
                    arrayList.add(a80VarA2.a());
                }
            }
        }
        x72VarA.m(Collections.unmodifiableList(arrayList));
        x72VarA.k(ev1.c(ve9VarO, 0));
        y70 y70VarA = ou1.a();
        y70VarA.d(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        y70VarA.c(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        y70VarA.b(0L);
        x72VarA.l(y70VarA.a());
        x72VarA.j(ev1Var.a());
        r70VarA.f(x72VarA.c());
        p70VarA.b(r70VarA.a());
        p70VarA.c(ev1Var.b(i2));
        q70 q70VarA = p70VarA.a();
        Map mapA = xc3Var.a();
        py5 py5Var2 = (py5) this.d;
        em3 em3Var = (em3) this.e;
        zu1 zu1VarB = b(a(q70VarA, py5Var2, em3Var, mapA), em3Var);
        if (z) {
            ((gv1) this.b).d(zu1VarB, xc3Var.b(), zEquals);
        } else {
            ((com.google.firebase.crashlytics.internal.concurrency.a) this.g).b.a(new ad(this, zu1VarB, xc3Var, zEquals, 3));
        }
    }

    public Task l(String str, Executor executor) {
        TaskCompletionSource taskCompletionSource;
        ArrayList arrayListB = ((gv1) this.b).b();
        ArrayList arrayList = new ArrayList();
        int size = arrayListB.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListB.get(i2);
            i2++;
            File file = (File) obj;
            try {
                fv1 fv1Var = gv1.g;
                String strE = gv1.e(file);
                fv1Var.getClass();
                arrayList.add(b70.a(fv1.i(strE), file.getName(), file));
            } catch (IOException unused) {
                Objects.toString(file);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            b70 b70VarA = (b70) obj2;
            if (str == null || str.equals(b70VarA.d())) {
                l22 l22Var = (l22) this.c;
                if (((a70) b70VarA.b()).f == null || ((a70) b70VarA.b()).g == null) {
                    lo3 lo3VarB = ((ur4) this.f).b(true);
                    dv1 dv1VarB = b70VarA.b();
                    String str2 = lo3VarB.a;
                    z60 z60VarA = dv1VarB.a();
                    z60VarA.e = str2;
                    a70 a70VarA = z60VarA.a();
                    String str3 = lo3VarB.b;
                    z60 z60VarA2 = a70VarA.a();
                    z60VarA2.f = str3;
                    b70VarA = b70.a(z60VarA2.a(), b70VarA.d(), b70VarA.c());
                }
                b70 b70Var = b70VarA;
                boolean z = str != null;
                xt8 xt8Var = l22Var.a;
                synchronized (xt8Var.f) {
                    try {
                        taskCompletionSource = new TaskCompletionSource();
                        if (z) {
                            ((AtomicInteger) xt8Var.f4590i.b).getAndIncrement();
                            if (xt8Var.f.size() < xt8Var.e) {
                                xt8Var.f.size();
                                xt8Var.g.execute(new ky0(xt8Var, b70Var, taskCompletionSource, false, 9));
                                taskCompletionSource.trySetResult(b70Var);
                            } else {
                                xt8Var.a();
                                ((AtomicInteger) xt8Var.f4590i.c).getAndIncrement();
                                taskCompletionSource.trySetResult(b70Var);
                            }
                        } else {
                            xt8Var.b(b70Var, taskCompletionSource);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new gx8(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }

    public em3(String str, em3 em3Var, com.google.firebase.crashlytics.internal.concurrency.a aVar) {
        this.d = new uo3(this, false);
        this.e = new uo3(this, true);
        oz8 oz8Var = new oz8();
        oz8Var.b = new ArrayList();
        oz8Var.a = 128;
        this.f = oz8Var;
        this.g = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new rj6(em3Var);
        this.c = aVar;
    }

    public em3(ev1 ev1Var, gv1 gv1Var, l22 l22Var, py5 py5Var, em3 em3Var, ur4 ur4Var, com.google.firebase.crashlytics.internal.concurrency.a aVar) {
        this.a = ev1Var;
        this.b = gv1Var;
        this.c = l22Var;
        this.d = py5Var;
        this.e = em3Var;
        this.f = ur4Var;
        this.g = aVar;
    }
}
