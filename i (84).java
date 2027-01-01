package com.newleaf.app.android.victor.cmsrn.bundle;

import com.crazymaple.common.base.AppConfig;
import com.google.gson.Gson;
import defpackage.abc;
import defpackage.au0;
import defpackage.bh7;
import defpackage.dd1;
import defpackage.do3;
import defpackage.dv9;
import defpackage.f6c;
import defpackage.gd1;
import defpackage.iu0;
import defpackage.j2a;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.k5c;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.n39;
import defpackage.nc2;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.rv;
import defpackage.t76;
import defpackage.tm3;
import defpackage.u;
import defpackage.u82;
import defpackage.vm3;
import defpackage.xc0;
import defpackage.y02;
import defpackage.yz0;
import defpackage.zt0;
import defpackage.zy5;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public static final i a = new i();
    public static final Lazy b = kotlin.a.b(new xc0(12));
    public static volatile Map c = kotlin.collections.b.d();
    public static final Lazy d = kotlin.a.b(new xc0(13));
    public static final AtomicBoolean e = new AtomicBoolean(false);
    public static final HashMap f = new HashMap();
    public static volatile boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final nc2 f1919h;

    static {
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        f1919h = ki1.g(abc.b(kotlin.coroutines.f.plus(j2aVarB, u82.b)), null, CoroutineStart.LAZY, new BundleStorageManager$initDeferred$1(null), 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(i iVar, zt0 zt0Var, ContinuationImpl continuationImpl) {
        BundleStorageManager$dropCorrupted$1 bundleStorageManager$dropCorrupted$1;
        au0 au0VarG;
        Mutex mutexG;
        String str;
        Object next;
        iVar.getClass();
        if (continuationImpl instanceof BundleStorageManager$dropCorrupted$1) {
            bundleStorageManager$dropCorrupted$1 = (BundleStorageManager$dropCorrupted$1) continuationImpl;
            int i2 = bundleStorageManager$dropCorrupted$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bundleStorageManager$dropCorrupted$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bundleStorageManager$dropCorrupted$1 = new BundleStorageManager$dropCorrupted$1(iVar, continuationImpl);
            }
        } else {
            bundleStorageManager$dropCorrupted$1 = new BundleStorageManager$dropCorrupted$1(iVar, continuationImpl);
        }
        Object obj = bundleStorageManager$dropCorrupted$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bundleStorageManager$dropCorrupted$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            au0VarG = zt0Var.g();
            if (au0VarG == null) {
                return Unit.a;
            }
            String str2 = au0VarG.a;
            String str3 = au0VarG.b;
            Regex regex = au0.d;
            String strU = n39.u(str2, str3);
            mutexG = g();
            bundleStorageManager$dropCorrupted$1.L$0 = zt0Var;
            bundleStorageManager$dropCorrupted$1.L$1 = au0VarG;
            bundleStorageManager$dropCorrupted$1.L$2 = strU;
            bundleStorageManager$dropCorrupted$1.L$3 = mutexG;
            bundleStorageManager$dropCorrupted$1.I$0 = 0;
            bundleStorageManager$dropCorrupted$1.label = 1;
            if (mutexG.a(bundleStorageManager$dropCorrupted$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strU;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex = (Mutex) bundleStorageManager$dropCorrupted$1.L$3;
            str = (String) bundleStorageManager$dropCorrupted$1.L$2;
            au0VarG = (au0) bundleStorageManager$dropCorrupted$1.L$1;
            zt0 zt0Var2 = (zt0) bundleStorageManager$dropCorrupted$1.L$0;
            kotlin.b.b(obj);
            mutexG = mutex;
            zt0Var = zt0Var2;
        }
        try {
            Iterable iterable = (List) c.get(str);
            if (iterable == null) {
                iterable = EmptyList.INSTANCE;
            }
            Iterator it = iterable.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((zt0) next).getVersion(), zt0Var.getVersion()));
            zt0 zt0Var3 = (zt0) next;
            if (zt0Var3 != null) {
                if (r(zt0Var3, au0VarG)) {
                    zy5.a.f("CMSRN-StorageMgr", "drop corrupted skip: repaired concurrently " + str + "@" + zt0Var.getVersion());
                } else if (i(zt0Var3.getName(), zt0Var3.getVersion())) {
                    zy5.a.f("CMSRN-StorageMgr", "drop corrupted skip leased " + str + "@" + zt0Var.getVersion());
                } else if (f.d(au0VarG)) {
                    Map map = c;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : iterable) {
                        if (!Intrinsics.b(((zt0) obj2).getVersion(), zt0Var.getVersion())) {
                            arrayList.add(obj2);
                        }
                    }
                    c = kotlin.collections.b.l(map, new Pair(str, arrayList));
                    t();
                    zy5.a.h("CMSRN-StorageMgr", "drop corrupted " + str + "@" + zt0Var.getVersion());
                } else {
                    zy5.a.h("CMSRN-StorageMgr", "drop corrupted delete failed " + str + "@" + zt0Var.getVersion());
                }
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutexG.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
    /* JADX WARN: Code duplicated, block: B:60:0x016f A[LOOP:2: B:59:0x016d->B:60:0x016f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x010a, please report this as an issue */
    public static final void b(int i2, String str, String str2, String str3) {
        int iIntValue;
        ArrayList arrayListR0;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        au0 au0VarG;
        File fileG;
        Object objH;
        Throwable thM809exceptionOrNullimpl;
        Regex regex = au0.d;
        String strU = n39.u(str, str2);
        List list = (List) c.get(strU);
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        int i3 = 0;
        Integer num = null;
        if (str3 != null) {
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                } else if (Intrinsics.b(((zt0) it.next()).getVersion(), str3)) {
                    break;
                } else {
                    i4++;
                }
            }
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 >= 0) {
                num = numValueOf;
            }
        }
        if (num != null) {
            iIntValue = num.intValue() + i2;
            i2 = list.size();
            if (iIntValue > i2) {
            }
            List list2 = list;
            arrayListR0 = CollectionsKt.r0(CollectionsKt.l0(list2, iIntValue));
            List<zt0> listJ = CollectionsKt.J(list2, iIntValue);
            arrayList = new ArrayList(listJ.size());
            for (zt0 zt0Var : listJ) {
                au0VarG = zt0Var.g();
                if (au0VarG == null) {
                    arrayList.add(zt0Var);
                    zy5.a.h("CMSRN-StorageMgr", do3.j("trim filter illegal bundle name ", zt0Var.getName(), "@", zt0Var.getVersion()));
                } else if (i(zt0Var.getName(), zt0Var.getVersion())) {
                    arrayListR0.add(zt0Var);
                    zy5.a.f("CMSRN-StorageMgr", do3.j("trim skip leased ", strU, "@", zt0Var.getVersion()));
                } else if (f.d(au0VarG)) {
                    if (au0VarG.a()) {
                        fileG = f.g(au0VarG);
                        try {
                            px8 px8Var = Result.Companion;
                            if (fileG.exists() && !vm3.k(fileG)) {
                                zy5.a.h("CMSRN-Storage", "cleanTmp failed: " + fileG);
                            }
                            objH = Result.m806constructorimpl(Unit.a);
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            objH = y02.h(th);
                        }
                        thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                        if (thM809exceptionOrNullimpl != null) {
                            zy5.a.h("CMSRN-Storage", "cleanTmp exception: " + fileG + ", msg=" + thM809exceptionOrNullimpl.getMessage());
                        }
                    }
                    arrayList.add(zt0Var);
                } else {
                    arrayListR0.add(zt0Var);
                    zy5.a.h("CMSRN-StorageMgr", do3.j("trim delete failed ", strU, "@", zt0Var.getVersion()));
                }
            }
            gd1.r(arrayListR0, new u(4));
            c = kotlin.collections.b.l(c, new Pair(strU, arrayListR0));
            if (arrayList.isEmpty()) {
            }
            arrayList2 = new ArrayList(dd1.o(arrayList, 10));
            size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                arrayList2.add(((zt0) obj).getVersion());
            }
            zy5.a.f("CMSRN-StorageMgr", "trim " + strU + " dropped=" + arrayList2);
        }
        int size2 = list.size();
        if (i2 > size2) {
            i2 = size2;
        }
        iIntValue = i2;
        List list3 = list;
        arrayListR0 = CollectionsKt.r0(CollectionsKt.l0(list3, iIntValue));
        List<zt0> listJ2 = CollectionsKt.J(list3, iIntValue);
        arrayList = new ArrayList(listJ2.size());
        while (r9.hasNext()) {
            au0VarG = zt0Var.g();
            if (au0VarG == null) {
                arrayList.add(zt0Var);
                zy5.a.h("CMSRN-StorageMgr", do3.j("trim filter illegal bundle name ", zt0Var.getName(), "@", zt0Var.getVersion()));
            } else if (i(zt0Var.getName(), zt0Var.getVersion())) {
                arrayListR0.add(zt0Var);
                zy5.a.f("CMSRN-StorageMgr", do3.j("trim skip leased ", strU, "@", zt0Var.getVersion()));
            } else if (f.d(au0VarG)) {
                if (au0VarG.a()) {
                    fileG = f.g(au0VarG);
                    px8 px8Var3 = Result.Companion;
                    if (fileG.exists()) {
                        zy5.a.h("CMSRN-Storage", "cleanTmp failed: " + fileG);
                    }
                    objH = Result.m806constructorimpl(Unit.a);
                    thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                    if (thM809exceptionOrNullimpl != null) {
                        zy5.a.h("CMSRN-Storage", "cleanTmp exception: " + fileG + ", msg=" + thM809exceptionOrNullimpl.getMessage());
                    }
                }
                arrayList.add(zt0Var);
            } else {
                arrayListR0.add(zt0Var);
                zy5.a.h("CMSRN-StorageMgr", do3.j("trim delete failed ", strU, "@", zt0Var.getVersion()));
            }
        }
        gd1.r(arrayListR0, new u(4));
        c = kotlin.collections.b.l(c, new Pair(strU, arrayListR0));
        if (arrayList.isEmpty()) {
            arrayList2 = new ArrayList(dd1.o(arrayList, 10));
            size = arrayList.size();
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                arrayList2.add(((zt0) obj2).getVersion());
            }
            zy5.a.f("CMSRN-StorageMgr", "trim " + strU + " dropped=" + arrayList2);
        }
    }

    public static Object c(au0 au0Var, Continuation continuation) {
        pa2 pa2Var = ow2.a;
        return ki1.S(u82.b, new BundleStorageManager$acquireLeaseForLoad$2(au0Var, null), continuation);
    }

    public static Object d(ContinuationImpl continuationImpl) {
        Object objM = f1919h.m(continuationImpl);
        return objM == m55.getCOROUTINE_SUSPENDED() ? objM : Unit.a;
    }

    public static void f(au0 au0Var, String str) {
        if (f.d(au0Var)) {
            zy5.a.h("CMSRN-StorageMgr", "scan drop unadoptable " + au0Var + " (" + str + ")");
            return;
        }
        zy5.a.h("CMSRN-StorageMgr", "scan drop unadoptable failed " + au0Var + " (" + str + ")");
    }

    public static Mutex g() {
        return (Mutex) d.getValue();
    }

    public static String h(String str, String str2) {
        return js1.i(str, "@", str2);
    }

    public static boolean i(String str, String str2) {
        Integer num = (Integer) f.get(h(str, str2));
        return (num != null ? num.intValue() : 0) > 0;
    }

    public static List j(String str, String str2) {
        str.getClass();
        str2.getClass();
        s();
        Map map = c;
        Regex regex = au0.d;
        List list = (List) map.get(n39.u(str, str2));
        return list == null ? EmptyList.INSTANCE : list;
    }

    public static Object k(String str, String str2, Set set, SuspendLambda suspendLambda) throws Throwable {
        pa2 pa2Var = ow2.a;
        Object objS = ki1.S(u82.b, new BundleStorageManager$purgeToDelete$2(set, str, str2, null), suspendLambda);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public static iu0 l() {
        Object objH;
        iu0 iu0Var;
        File file = new File(new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "cmsrn"), "bundle_index.json");
        if (!file.exists()) {
            return new iu0(kotlin.collections.b.d(), true);
        }
        try {
            px8 px8Var = Result.Companion;
            g gVar = (g) ((Gson) b.getValue()).fromJson(tm3.e(file, Charsets.UTF_8), g.class);
            if (gVar == null) {
                iu0Var = new iu0(kotlin.collections.b.d(), true);
            } else if (gVar.getSchemaVersion() != 1) {
                zy5.a.h("CMSRN-StorageMgr", "discard index: schemaVersion=" + gVar.getSchemaVersion() + " != 1, regenerate");
                iu0Var = new iu0(kotlin.collections.b.d(), true);
            } else {
                List bundles = gVar.getBundles();
                ArrayList arrayList = new ArrayList();
                for (Object obj : bundles) {
                    zt0 zt0Var = (zt0) obj;
                    if (zt0Var.a() != null && !StringsKt.V(zt0Var.getJsMd5())) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    String name = ((zt0) obj2).getName();
                    Object arrayList2 = linkedHashMap.get(name);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(name, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                iu0Var = new iu0(linkedHashMap, arrayList.size() != gVar.getBundles().size());
            }
            objH = Result.m806constructorimpl(iu0Var);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            zy5.a.e("CMSRN-StorageMgr", jl5.h("readFromDisk failed: ", thM809exceptionOrNullimpl.getMessage()));
            objH = new iu0(kotlin.collections.b.d(), true);
        }
        return (iu0) objH;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:151:0x035e  */
    public static LinkedHashMap m(LinkedHashMap linkedHashMap) {
        String str;
        ArrayList arrayList;
        File file;
        int i2;
        ArrayList arrayList2;
        int i3;
        File file2;
        Object objH;
        String str2;
        h hVar;
        Map hashSum;
        String str3;
        String string;
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            long j = 0;
            str = "@";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str4 = (String) entry.getKey();
            List<zt0> list = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList(list.size());
            for (zt0 zt0Var : list) {
                au0 au0VarG = zt0Var.g();
                if (au0VarG == null) {
                    zy5.a.h("CMSRN-StorageMgr", do3.j("reconcile filter illegal bundle name ", zt0Var.getName(), "@", zt0Var.getVersion()));
                } else {
                    File fileA = f.a(au0VarG);
                    if (fileA.exists()) {
                        if (StringsKt.V(zt0Var.getJsMd5())) {
                            zy5.a.h("CMSRN-StorageMgr", do3.j("reconcile ignore missing jsMd5 ", str4, "@", zt0Var.getVersion()));
                        } else {
                            long length = fileA.length();
                            if (zt0Var.getCom.tapjoy.TJAdUnitConstants.String.SIZE java.lang.String() <= j || zt0Var.getCom.tapjoy.TJAdUnitConstants.String.SIZE java.lang.String() == length) {
                                arrayList3.add(zt0.b(zt0Var, length));
                            } else {
                                String version = zt0Var.getVersion();
                                long j2 = zt0Var.getCom.tapjoy.TJAdUnitConstants.String.SIZE java.lang.String();
                                StringBuilder sbO = dv9.o("reconcile distrust size mismatch ", str4, "@", version, " indexed=");
                                sbO.append(j2);
                                zy5.a.h("CMSRN-StorageMgr", k5c.i(length, " actual=", sbO));
                            }
                        }
                        j = j;
                    } else {
                        zy5.a.h("CMSRN-StorageMgr", do3.j("reconcile drop missing ", str4, "@", zt0Var.getVersion()));
                        f.d(au0VarG);
                    }
                }
                j = j;
            }
            if (!arrayList3.isEmpty()) {
                map.put(str4, arrayList3);
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    zt0 zt0Var2 = (zt0) obj;
                    hashSet.add(h(zt0Var2.getName(), zt0Var2.getVersion()));
                }
            }
        }
        File[] fileArrListFiles = new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "cmsrn").listFiles();
        if (fileArrListFiles != null) {
            arrayList = new ArrayList();
            for (File file3 : fileArrListFiles) {
                if (file3.isDirectory()) {
                    String name = file3.getName();
                    name.getClass();
                    if (!kotlin.text.d.y(name, ".", false)) {
                        Regex regex = au0.d;
                        String name2 = file3.getName();
                        name2.getClass();
                        if (au0.d.matches(name2)) {
                            arrayList.add(file3);
                        }
                    }
                }
            }
        } else {
            arrayList = null;
        }
        int i5 = 0;
        Iterable iterable = arrayList;
        if (arrayList == null) {
            iterable = EmptyList.INSTANCE;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            File file4 = (File) it2.next();
            File[] fileArrListFiles2 = file4.listFiles();
            if (fileArrListFiles2 != null) {
                ArrayList arrayList5 = new ArrayList();
                int length2 = fileArrListFiles2.length;
                for (int i6 = i5; i6 < length2; i6++) {
                    File file5 = fileArrListFiles2[i6];
                    if (file5.isDirectory()) {
                        Regex regex2 = au0.d;
                        String name3 = file5.getName();
                        name3.getClass();
                        if (au0.d.matches(name3)) {
                            arrayList5.add(file5);
                        }
                    }
                }
                int size2 = arrayList5.size();
                int i7 = 0;
                while (i7 < size2) {
                    int i8 = i7 + 1;
                    File file6 = (File) arrayList5.get(i7);
                    File[] fileArrListFiles3 = file6.listFiles();
                    if (fileArrListFiles3 != null) {
                        ArrayList arrayList6 = new ArrayList();
                        int length3 = fileArrListFiles3.length;
                        int i9 = 0;
                        while (i9 < length3) {
                            int i10 = i9;
                            File file7 = fileArrListFiles3[i10];
                            if (file7.isDirectory()) {
                                arrayList6.add(file7);
                            }
                            i9 = i10 + 1;
                        }
                        int size3 = arrayList6.size();
                        int i11 = 0;
                        while (i11 < size3) {
                            int i12 = i11 + 1;
                            File file8 = (File) arrayList6.get(i11);
                            int i13 = size2;
                            String name4 = file4.getName();
                            name4.getClass();
                            Iterator it3 = it2;
                            String name5 = file6.getName();
                            name5.getClass();
                            File file9 = file4;
                            String name6 = file8.getName();
                            name6.getClass();
                            au0 au0Var = new au0(name4, name5, name6);
                            ArrayList arrayList7 = arrayList5;
                            if (hashSet.contains(h(au0Var.b(), name6))) {
                                str = str;
                                file = file6;
                                i2 = i8;
                                arrayList2 = arrayList6;
                                i3 = size3;
                            } else {
                                File fileA2 = f.a(au0Var);
                                if (fileA2.exists()) {
                                    try {
                                        px8 px8Var = Result.Companion;
                                        file2 = fileA2;
                                        try {
                                            file = file6;
                                            try {
                                                i2 = i8;
                                                try {
                                                    arrayList2 = arrayList6;
                                                    try {
                                                        i3 = size3;
                                                        try {
                                                            str = str;
                                                            try {
                                                                File file10 = new File(new File(new File(new File(new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "cmsrn"), name4), name5), name6), "meta.json");
                                                                if (!file10.exists() || (hVar = (h) ((Gson) b.getValue()).fromJson(tm3.e(file10, Charsets.UTF_8), h.class)) == null || (hashSum = hVar.getHashSum()) == null || (str3 = (String) hashSum.get("index.bundle")) == null || (string = StringsKt.x0(str3).toString()) == null || string.length() <= 0) {
                                                                    string = null;
                                                                }
                                                                objH = Result.m806constructorimpl(string);
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                px8 px8Var2 = Result.Companion;
                                                                objH = y02.h(th);
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            str = str;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        str = str;
                                                        i3 = size3;
                                                        px8 px8Var3 = Result.Companion;
                                                        objH = y02.h(th);
                                                        if (Result.m812isFailureimpl(objH)) {
                                                            objH = null;
                                                        }
                                                        str2 = (String) objH;
                                                        if (str2 != null) {
                                                            f(au0Var, "missing meta jsMd5");
                                                        } else {
                                                            f(au0Var, "missing meta jsMd5");
                                                        }
                                                        i11 = i12;
                                                        size2 = i13;
                                                        it2 = it3;
                                                        file4 = file9;
                                                        arrayList5 = arrayList7;
                                                        file6 = file;
                                                        i8 = i2;
                                                        arrayList6 = arrayList2;
                                                        size3 = i3;
                                                        str = str;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    str = str;
                                                    arrayList2 = arrayList6;
                                                    i3 = size3;
                                                    px8 px8Var4 = Result.Companion;
                                                    objH = y02.h(th);
                                                    if (Result.m812isFailureimpl(objH)) {
                                                        objH = null;
                                                    }
                                                    str2 = (String) objH;
                                                    if (str2 != null) {
                                                        f(au0Var, "missing meta jsMd5");
                                                    } else {
                                                        f(au0Var, "missing meta jsMd5");
                                                    }
                                                    i11 = i12;
                                                    size2 = i13;
                                                    it2 = it3;
                                                    file4 = file9;
                                                    arrayList5 = arrayList7;
                                                    file6 = file;
                                                    i8 = i2;
                                                    arrayList6 = arrayList2;
                                                    size3 = i3;
                                                    str = str;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                str = str;
                                                i2 = i8;
                                                arrayList2 = arrayList6;
                                                i3 = size3;
                                                px8 px8Var5 = Result.Companion;
                                                objH = y02.h(th);
                                                if (Result.m812isFailureimpl(objH)) {
                                                    objH = null;
                                                }
                                                str2 = (String) objH;
                                                if (str2 != null) {
                                                    f(au0Var, "missing meta jsMd5");
                                                } else {
                                                    f(au0Var, "missing meta jsMd5");
                                                }
                                                i11 = i12;
                                                size2 = i13;
                                                it2 = it3;
                                                file4 = file9;
                                                arrayList5 = arrayList7;
                                                file6 = file;
                                                i8 = i2;
                                                arrayList6 = arrayList2;
                                                size3 = i3;
                                                str = str;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            file = file6;
                                            i2 = i8;
                                            arrayList2 = arrayList6;
                                            i3 = size3;
                                            px8 px8Var6 = Result.Companion;
                                            objH = y02.h(th);
                                            if (Result.m812isFailureimpl(objH)) {
                                                objH = null;
                                            }
                                            str2 = (String) objH;
                                            if (str2 != null) {
                                                f(au0Var, "missing meta jsMd5");
                                            } else {
                                                f(au0Var, "missing meta jsMd5");
                                            }
                                            i11 = i12;
                                            size2 = i13;
                                            it2 = it3;
                                            file4 = file9;
                                            arrayList5 = arrayList7;
                                            file6 = file;
                                            i8 = i2;
                                            arrayList6 = arrayList2;
                                            size3 = i3;
                                            str = str;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        file2 = fileA2;
                                    }
                                    if (Result.m812isFailureimpl(objH)) {
                                        objH = null;
                                    }
                                    str2 = (String) objH;
                                    if (str2 != null || StringsKt.V(str2)) {
                                        f(au0Var, "missing meta jsMd5");
                                    } else {
                                        String strZ = bh7.z(file2);
                                        if (strZ == null || StringsKt.V(strZ)) {
                                            zy5.a.h("CMSRN-StorageMgr", "scan skip md5 failed " + au0Var);
                                        } else if (strZ.equalsIgnoreCase(str2)) {
                                            long jLastModified = file8.lastModified();
                                            Long lValueOf = Long.valueOf(jLastModified);
                                            if (jLastModified <= 0) {
                                                lValueOf = null;
                                            }
                                            arrayList4.add(new zt0(lValueOf != null ? lValueOf.longValue() : System.currentTimeMillis(), file2.length(), au0Var.b(), au0Var.c, strZ));
                                        } else {
                                            f(au0Var, "md5 mismatch expected=" + str2 + " actual=" + strZ);
                                        }
                                    }
                                } else {
                                    f(au0Var, "missing index.bundle");
                                    str = str;
                                    file = file6;
                                    i2 = i8;
                                    arrayList2 = arrayList6;
                                    i3 = size3;
                                }
                            }
                            i11 = i12;
                            size2 = i13;
                            it2 = it3;
                            file4 = file9;
                            arrayList5 = arrayList7;
                            file6 = file;
                            i8 = i2;
                            arrayList6 = arrayList2;
                            size3 = i3;
                            str = str;
                        }
                    }
                    size2 = size2;
                    it2 = it2;
                    file4 = file4;
                    arrayList5 = arrayList5;
                    i7 = i8;
                    str = str;
                }
            }
            it2 = it2;
            str = str;
            i5 = 0;
        }
        String str5 = str;
        int size4 = arrayList4.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj2 = arrayList4.get(i14);
            i14++;
            zt0 zt0Var3 = (zt0) obj2;
            String strH = h(zt0Var3.getName(), zt0Var3.getVersion());
            String name7 = zt0Var3.getName();
            Object arrayList8 = map.get(name7);
            if (arrayList8 == null) {
                arrayList8 = new ArrayList();
                map.put(name7, arrayList8);
            }
            ((List) arrayList8).add(zt0Var3);
            hashSet.add(strH);
            zy5.a.f("CMSRN-StorageMgr", do3.j("reconcile add disk entry ", zt0Var3.getName(), str5, zt0Var3.getVersion()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(t76.b(map.size()));
        for (Map.Entry entry2 : map.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), CollectionsKt.i0((List) entry2.getValue(), new u(4)));
        }
        return linkedHashMap2;
    }

    public static void o(au0 au0Var) {
        au0Var.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new BundleStorageManager$releaseLease$1(au0Var, null));
    }

    public static Object q(String str, String str2, String str3, Continuation continuation) throws Throwable {
        pa2 pa2Var = ow2.a;
        Object objS = ki1.S(u82.b, new BundleStorageManager$trim$2(str, str2, str3, 3, null), continuation);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public static boolean r(zt0 zt0Var, au0 au0Var) {
        String strZ;
        if (au0Var == null) {
            return false;
        }
        File fileA = f.a(au0Var);
        return fileA.exists() && !StringsKt.V(zt0Var.getJsMd5()) && (strZ = bh7.z(fileA)) != null && strZ.equalsIgnoreCase(zt0Var.getJsMd5());
    }

    public static void s() {
        if (g) {
            return;
        }
        zy5.a.h("CMSRN-StorageMgr", "not initialized; returning current in-memory entries");
    }

    public static void t() {
        Object objH;
        ArrayList arrayListP = dd1.p(c.values());
        File file = new File(new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "cmsrn"), "bundle_index.json");
        File file2 = new File(file.getParentFile(), yz0.h(".", file.getName(), ".tmp"));
        try {
            px8 px8Var = Result.Companion;
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, Charsets.UTF_8);
                outputStreamWriter.write(((Gson) b.getValue()).toJson(new g(arrayListP, 1)));
                outputStreamWriter.flush();
                fileOutputStream.getFD().sync();
                Unit unit = Unit.a;
                fileOutputStream.close();
                if (!file2.renameTo(file)) {
                    throw new IllegalStateException(("atomic rename failed: " + file2 + " -> " + file).toString());
                }
                objH = Result.m806constructorimpl(Unit.a);
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    file2.delete();
                    zy5.a.e("CMSRN-StorageMgr", jl5.h("writeToDisk failed: ", thM809exceptionOrNullimpl.getMessage()));
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(ContinuationImpl continuationImpl) {
        BundleStorageManager$doInitialize$1 bundleStorageManager$doInitialize$1;
        Mutex mutex;
        if (continuationImpl instanceof BundleStorageManager$doInitialize$1) {
            bundleStorageManager$doInitialize$1 = (BundleStorageManager$doInitialize$1) continuationImpl;
            int i2 = bundleStorageManager$doInitialize$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bundleStorageManager$doInitialize$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bundleStorageManager$doInitialize$1 = new BundleStorageManager$doInitialize$1(this, continuationImpl);
            }
        } else {
            bundleStorageManager$doInitialize$1 = new BundleStorageManager$doInitialize$1(this, continuationImpl);
        }
        Object obj = bundleStorageManager$doInitialize$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bundleStorageManager$doInitialize$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            Mutex mutexG = g();
            bundleStorageManager$doInitialize$1.L$0 = mutexG;
            bundleStorageManager$doInitialize$1.I$0 = 0;
            bundleStorageManager$doInitialize$1.label = 1;
            if (mutexG.a(bundleStorageManager$doInitialize$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutexG;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) bundleStorageManager$doInitialize$1.L$0;
            kotlin.b.b(obj);
        }
        try {
            if (g) {
                Unit unit = Unit.a;
                mutex.b(null);
                return unit;
            }
            try {
                f.b();
                iu0 iu0VarL = l();
                Map map = iu0VarL.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap(t76.b(map.size()));
                for (Object obj2 : map.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj2).getKey(), CollectionsKt.i0((List) ((Map.Entry) obj2).getValue(), new u(4)));
                }
                LinkedHashMap linkedHashMapM = m(linkedHashMap);
                c = linkedHashMapM;
                zy5.a.f("CMSRN-StorageMgr", "init done, entries=" + c.size());
                if (iu0VarL.b || !linkedHashMap.equals(iu0VarL.a) || !linkedHashMapM.equals(linkedHashMap)) {
                    t();
                }
            } catch (CancellationException e2) {
                throw e2;
            } catch (Throwable th) {
                c = kotlin.collections.b.d();
                zy5.a.e("CMSRN-StorageMgr", "init failed, degrade to empty index: " + th.getMessage());
                String message = th.getMessage();
                if (message == null) {
                    message = th.getClass().getSimpleName();
                }
                f6c.M("BUNDLE_INDEX_INIT_FAILED", t76.c(new Pair("cause", message)));
            }
            g = true;
            Unit unit2 = Unit.a;
            mutex.b(null);
            return Unit.a;
        } catch (Throwable th2) {
            mutex.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e5 A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #0 {all -> 0x009b, blocks: (B:23:0x0069, B:25:0x006f, B:27:0x0079, B:30:0x0084, B:32:0x0098, B:35:0x009e, B:36:0x00a9, B:38:0x00af, B:40:0x00c4, B:41:0x00c8, B:42:0x00e5), top: B:54:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00e5, please report this as an issue */
    public final Object n(zt0 zt0Var, ContinuationImpl continuationImpl) {
        BundleStorageManager$registerInstalled$1 bundleStorageManager$registerInstalled$1;
        zt0 zt0Var2;
        Mutex mutex;
        au0 au0VarG;
        boolean z;
        if (continuationImpl instanceof BundleStorageManager$registerInstalled$1) {
            bundleStorageManager$registerInstalled$1 = (BundleStorageManager$registerInstalled$1) continuationImpl;
            int i2 = bundleStorageManager$registerInstalled$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bundleStorageManager$registerInstalled$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bundleStorageManager$registerInstalled$1 = new BundleStorageManager$registerInstalled$1(this, continuationImpl);
            }
        } else {
            bundleStorageManager$registerInstalled$1 = new BundleStorageManager$registerInstalled$1(this, continuationImpl);
        }
        Object obj = bundleStorageManager$registerInstalled$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bundleStorageManager$registerInstalled$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            bundleStorageManager$registerInstalled$1.L$0 = zt0Var;
            bundleStorageManager$registerInstalled$1.label = 1;
            if (d(bundleStorageManager$registerInstalled$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            zt0Var = (zt0) bundleStorageManager$registerInstalled$1.L$0;
            kotlin.b.b(obj);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) bundleStorageManager$registerInstalled$1.L$1;
            zt0Var2 = (zt0) bundleStorageManager$registerInstalled$1.L$0;
            kotlin.b.b(obj);
        }
        try {
            au0VarG = zt0Var2.g();
            if (au0VarG == null && !StringsKt.V(zt0Var2.getJsMd5()) && f.a(au0VarG).exists()) {
                String str = au0VarG.a;
                String str2 = au0VarG.b;
                Regex regex = au0.d;
                String strU = n39.u(str, str2);
                Iterable iterable = (List) c.get(strU);
                if (iterable == null) {
                    iterable = EmptyList.INSTANCE;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    if (!Intrinsics.b(((zt0) obj2).getVersion(), zt0Var2.getVersion())) {
                        arrayList.add(obj2);
                    }
                }
                c = kotlin.collections.b.l(c, new Pair(strU, CollectionsKt.i0(CollectionsKt.c0(arrayList, zt0Var2), new u(4))));
                z = true;
            } else {
                zy5.a.h("CMSRN-StorageMgr", "register ignored: missing file or jsMd5 " + zt0Var2.getName() + "@" + zt0Var2.getVersion());
                z = false;
            }
            mutex.b(null);
            if (z && e.compareAndSet(false, true)) {
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.a(new BundleStorageManager$scheduleFlush$1(null));
            }
            return Unit.a;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
        Mutex mutexG = g();
        bundleStorageManager$registerInstalled$1.L$0 = zt0Var;
        bundleStorageManager$registerInstalled$1.L$1 = mutexG;
        bundleStorageManager$registerInstalled$1.I$0 = 0;
        bundleStorageManager$registerInstalled$1.label = 2;
        if (mutexG.a(bundleStorageManager$registerInstalled$1) != coroutine_suspended) {
            zt0Var2 = zt0Var;
            mutex = mutexG;
            au0VarG = zt0Var2.g();
            if (au0VarG == null) {
                zy5.a.h("CMSRN-StorageMgr", "register ignored: missing file or jsMd5 " + zt0Var2.getName() + "@" + zt0Var2.getVersion());
                z = false;
            } else {
                zy5.a.h("CMSRN-StorageMgr", "register ignored: missing file or jsMd5 " + zt0Var2.getName() + "@" + zt0Var2.getVersion());
                z = false;
            }
            mutex.b(null);
            if (z) {
                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.a(new BundleStorageManager$scheduleFlush$1(null));
            }
            return Unit.a;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007b A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:23:0x0067, B:25:0x007b, B:27:0x0081, B:30:0x008c, B:31:0x008f), top: B:36:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:23:0x0067, B:25:0x007b, B:27:0x0081, B:30:0x008c, B:31:0x008f), top: B:36:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x008c A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:23:0x0067, B:25:0x007b, B:27:0x0081, B:30:0x008c, B:31:0x008f), top: B:36:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(au0 au0Var, ContinuationImpl continuationImpl) {
        BundleStorageManager$releaseLeaseInternal$1 bundleStorageManager$releaseLeaseInternal$1;
        au0 au0Var2;
        Mutex mutex;
        String strH;
        HashMap map;
        Integer num;
        int iIntValue;
        if (continuationImpl instanceof BundleStorageManager$releaseLeaseInternal$1) {
            bundleStorageManager$releaseLeaseInternal$1 = (BundleStorageManager$releaseLeaseInternal$1) continuationImpl;
            int i2 = bundleStorageManager$releaseLeaseInternal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bundleStorageManager$releaseLeaseInternal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bundleStorageManager$releaseLeaseInternal$1 = new BundleStorageManager$releaseLeaseInternal$1(this, continuationImpl);
            }
        } else {
            bundleStorageManager$releaseLeaseInternal$1 = new BundleStorageManager$releaseLeaseInternal$1(this, continuationImpl);
        }
        Object obj = bundleStorageManager$releaseLeaseInternal$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bundleStorageManager$releaseLeaseInternal$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            bundleStorageManager$releaseLeaseInternal$1.L$0 = au0Var;
            bundleStorageManager$releaseLeaseInternal$1.label = 1;
            if (d(bundleStorageManager$releaseLeaseInternal$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            au0Var = (au0) bundleStorageManager$releaseLeaseInternal$1.L$0;
            kotlin.b.b(obj);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) bundleStorageManager$releaseLeaseInternal$1.L$1;
            au0Var2 = (au0) bundleStorageManager$releaseLeaseInternal$1.L$0;
            kotlin.b.b(obj);
        }
        try {
            strH = h(au0Var2.b(), au0Var2.c);
            map = f;
            num = (Integer) map.get(strH);
            if (num != null) {
                iIntValue = num.intValue();
                if (iIntValue > 1) {
                    map.put(strH, Boxing.boxInt(iIntValue - 1));
                } else {
                    map.remove(strH);
                }
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
        Mutex mutexG = g();
        bundleStorageManager$releaseLeaseInternal$1.L$0 = au0Var;
        bundleStorageManager$releaseLeaseInternal$1.L$1 = mutexG;
        bundleStorageManager$releaseLeaseInternal$1.I$0 = 0;
        bundleStorageManager$releaseLeaseInternal$1.label = 2;
        if (mutexG.a(bundleStorageManager$releaseLeaseInternal$1) != coroutine_suspended) {
            au0Var2 = au0Var;
            mutex = mutexG;
            strH = h(au0Var2.b(), au0Var2.c);
            map = f;
            num = (Integer) map.get(strH);
            if (num != null) {
                iIntValue = num.intValue();
                if (iIntValue > 1) {
                    map.put(strH, Boxing.boxInt(iIntValue - 1));
                } else {
                    map.remove(strH);
                }
            }
            Unit unit2 = Unit.a;
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
