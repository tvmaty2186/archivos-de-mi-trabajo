package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q93 {
    public static final String a = vy5.e("EnqueueRunnable");

    public static void a(nub nubVar) {
        boolean z;
        a aVar = nubVar.a;
        HashSet hashSet = new HashSet();
        hashSet.addAll(nubVar.e);
        HashSet hashSetB = nub.b(nubVar);
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                hashSet.removeAll(nubVar.e);
                z = false;
                break;
            } else if (hashSetB.contains((String) it.next())) {
                z = true;
                break;
            }
        }
        if (z) {
            o52.k("WorkContinuation has cycles (", nubVar, ")");
            return;
        }
        WorkDatabase workDatabase = aVar.c;
        tm1 tm1Var = aVar.b;
        workDatabase.beginTransaction();
        try {
            jr0.g(workDatabase, tm1Var, nubVar);
            boolean zB = b(nubVar);
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (zB) {
                m69.b(tm1Var, aVar.c, aVar.e);
            }
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0165  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167  */
    /* JADX WARN: Code duplicated, block: B:72:0x016d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0170  */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc  */
    public static boolean b(nub nubVar) throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        List<cvb> list;
        boolean z4;
        WorkDatabase workDatabase;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        WorkInfo$State workInfo$State;
        boolean z10;
        HashSet hashSetB = nub.b(nubVar);
        a aVar = nubVar.a;
        List list2 = nubVar.d;
        String[] strArr = (String[]) hashSetB.toArray(new String[0]);
        String str = nubVar.b;
        ExistingWorkPolicy existingWorkPolicy = nubVar.c;
        aVar.b.d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase2 = aVar.c;
        boolean z11 = strArr != null && strArr.length > 0;
        if (z11) {
            int length = strArr.length;
            int i2 = 0;
            z2 = false;
            z3 = false;
            z = true;
            while (true) {
                if (i2 < length) {
                    String str2 = strArr[i2];
                    evb evbVarH = ((jvb) workDatabase2.workSpecDao()).h(str2);
                    if (evbVarH == null) {
                        vy5.c().a(a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    } else {
                        WorkInfo$State workInfo$State2 = evbVarH.b;
                        z &= workInfo$State2 == WorkInfo$State.SUCCEEDED;
                        if (workInfo$State2 == WorkInfo$State.FAILED) {
                            z3 = true;
                        } else if (workInfo$State2 == WorkInfo$State.CANCELLED) {
                            z2 = true;
                        }
                        i2++;
                    }
                }
                z7 = false;
                nubVar.g = true;
                return z7;
            }
        }
        z = true;
        z2 = false;
        z3 = false;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z11) {
            list = list2;
            z4 = zIsEmpty;
            workDatabase = workDatabase2;
            z5 = false;
            z6 = z5;
        } else {
            ArrayList arrayListI = ((jvb) workDatabase2.workSpecDao()).i(str);
            if (arrayListI.isEmpty()) {
                list = list2;
                z4 = zIsEmpty;
                workDatabase = workDatabase2;
                z5 = false;
            } else if (existingWorkPolicy == ExistingWorkPolicy.APPEND || existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                list = list2;
                cf2 cf2VarDependencyDao = workDatabase2.dependencyDao();
                ArrayList arrayList = new ArrayList();
                int size = arrayListI.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayListI.get(i3);
                    i3++;
                    cf2 cf2Var = cf2VarDependencyDao;
                    dvb dvbVar = (dvb) obj;
                    boolean z12 = zIsEmpty;
                    String str3 = dvbVar.a;
                    WorkDatabase workDatabase3 = workDatabase2;
                    py5 py5Var = (py5) cf2Var;
                    py5Var.getClass();
                    ArrayList arrayList2 = arrayListI;
                    int i4 = size;
                    e09 e09VarA = e09.a(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                    e09VarA.t(1, str3);
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) py5Var.b;
                    workDatabase_Impl.assertNotSuspendingTransaction();
                    Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            z8 = false;
                            if (cursorQuery.getInt(0) != 0) {
                                z9 = true;
                            }
                            cursorQuery.close();
                            e09VarA.release();
                            if (z9) {
                                workInfo$State = dvbVar.b;
                                if (workInfo$State == WorkInfo$State.SUCCEEDED) {
                                    z10 = true;
                                } else {
                                    z10 = z8;
                                }
                                boolean z13 = z10 & z;
                                if (workInfo$State == WorkInfo$State.FAILED) {
                                    z3 = true;
                                } else if (workInfo$State == WorkInfo$State.CANCELLED) {
                                    z2 = true;
                                }
                                arrayList.add(dvbVar.a);
                                z = z13;
                            }
                            zIsEmpty = z12;
                            cf2VarDependencyDao = cf2Var;
                            workDatabase2 = workDatabase3;
                            arrayListI = arrayList2;
                            size = i4;
                        } else {
                            z8 = false;
                        }
                        z9 = z8;
                        cursorQuery.close();
                        e09VarA.release();
                        if (z9) {
                            workInfo$State = dvbVar.b;
                            if (workInfo$State == WorkInfo$State.SUCCEEDED) {
                                z10 = true;
                            } else {
                                z10 = z8;
                            }
                            boolean z14 = z10 & z;
                            if (workInfo$State == WorkInfo$State.FAILED) {
                                z3 = true;
                            } else if (workInfo$State == WorkInfo$State.CANCELLED) {
                                z2 = true;
                            }
                            arrayList.add(dvbVar.a);
                            z = z14;
                        }
                        zIsEmpty = z12;
                        cf2VarDependencyDao = cf2Var;
                        workDatabase2 = workDatabase3;
                        arrayListI = arrayList2;
                        size = i4;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        e09VarA.release();
                        throw th;
                    }
                }
                z4 = zIsEmpty;
                workDatabase = workDatabase2;
                z5 = false;
                List list3 = arrayList;
                list3 = arrayList;
                if (existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE && (z2 || z3)) {
                    jvb jvbVar = (jvb) workDatabase.workSpecDao();
                    ArrayList arrayListI2 = jvbVar.i(str);
                    int size2 = arrayListI2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayListI2.get(i5);
                        i5++;
                        jvbVar.a(((dvb) obj2).a);
                    }
                    z2 = false;
                    z3 = false;
                    list3 = Collections.EMPTY_LIST;
                }
                strArr = (String[]) list3.toArray(strArr);
                z11 = strArr.length > 0;
            } else {
                if (existingWorkPolicy == ExistingWorkPolicy.KEEP) {
                    int size3 = arrayListI.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size3) {
                            Object obj3 = arrayListI.get(i6);
                            i6++;
                            WorkInfo$State workInfo$State3 = ((dvb) obj3).b;
                            List list4 = list2;
                            if (workInfo$State3 == WorkInfo$State.ENQUEUED || workInfo$State3 == WorkInfo$State.RUNNING) {
                                z7 = false;
                                nubVar.g = true;
                                return z7;
                            }
                            list2 = list4;
                        }
                    }
                }
                list = list2;
                workDatabase2.getClass();
                workDatabase2.runInTransaction(new pz0(workDatabase2, str, aVar, 0));
                fvb fvbVarWorkSpecDao = workDatabase2.workSpecDao();
                int size4 = arrayListI.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj4 = arrayListI.get(i7);
                    i7++;
                    fvb fvbVar = fvbVarWorkSpecDao;
                    ((jvb) fvbVar).a(((dvb) obj4).a);
                    fvbVarWorkSpecDao = fvbVar;
                }
                z4 = zIsEmpty;
                workDatabase = workDatabase2;
                z6 = true;
            }
            z6 = z5;
        }
        boolean z15 = z6;
        for (cvb cvbVar : list) {
            evb evbVar = cvbVar.b;
            UUID uuid = cvbVar.a;
            if (!z11 || z) {
                evbVar.n = jCurrentTimeMillis;
            } else if (z3) {
                evbVar.b = WorkInfo$State.FAILED;
            } else if (z2) {
                evbVar.b = WorkInfo$State.CANCELLED;
            } else {
                evbVar.b = WorkInfo$State.BLOCKED;
            }
            if (evbVar.b == WorkInfo$State.ENQUEUED) {
                z15 = true;
            }
            fvb fvbVarWorkSpecDao2 = workDatabase.workSpecDao();
            evb evbVarF0 = jr0.f0(aVar.e, evbVar);
            jvb jvbVar2 = (jvb) fvbVarWorkSpecDao2;
            WorkDatabase_Impl workDatabase_Impl2 = jvbVar2.a;
            workDatabase_Impl2.assertNotSuspendingTransaction();
            workDatabase_Impl2.beginTransaction();
            try {
                jvbVar2.b.e(evbVarF0);
                workDatabase_Impl2.setTransactionSuccessful();
                workDatabase_Impl2.endTransaction();
                if (z11) {
                    int length2 = strArr.length;
                    int i8 = 0;
                    while (i8 < length2) {
                        String str4 = strArr[i8];
                        String[] strArr2 = strArr;
                        a aVar2 = aVar;
                        String string = uuid.toString();
                        string.getClass();
                        ze2 ze2Var = new ze2(string, str4);
                        py5 py5Var2 = (py5) workDatabase.dependencyDao();
                        WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) py5Var2.b;
                        workDatabase_Impl3.assertNotSuspendingTransaction();
                        workDatabase_Impl3.beginTransaction();
                        try {
                            ((df2) py5Var2.c).e(ze2Var);
                            workDatabase_Impl3.setTransactionSuccessful();
                            workDatabase_Impl3.endTransaction();
                            i8++;
                            strArr = strArr2;
                            aVar = aVar2;
                        } catch (Throwable th2) {
                            workDatabase_Impl3.endTransaction();
                            throw th2;
                        }
                    }
                }
                String[] strArr3 = strArr;
                a aVar3 = aVar;
                lvb lvbVarWorkTagDao = workDatabase.workTagDao();
                String string2 = uuid.toString();
                string2.getClass();
                lvbVarWorkTagDao.b(string2, cvbVar.c);
                if (!z4) {
                    xub xubVarWorkNameDao = workDatabase.workNameDao();
                    String string3 = uuid.toString();
                    string3.getClass();
                    wub wubVar = new wub(str, string3);
                    py5 py5Var3 = (py5) xubVarWorkNameDao;
                    WorkDatabase_Impl workDatabase_Impl4 = (WorkDatabase_Impl) py5Var3.b;
                    workDatabase_Impl4.assertNotSuspendingTransaction();
                    workDatabase_Impl4.beginTransaction();
                    try {
                        ((df2) py5Var3.c).e(wubVar);
                        workDatabase_Impl4.setTransactionSuccessful();
                        workDatabase_Impl4.endTransaction();
                    } catch (Throwable th3) {
                        workDatabase_Impl4.endTransaction();
                        throw th3;
                    }
                }
                strArr = strArr3;
                aVar = aVar3;
            } catch (Throwable th4) {
                workDatabase_Impl2.endTransaction();
                throw th4;
            }
        }
        z7 = z15;
        nubVar.g = true;
        return z7;
    }
}
