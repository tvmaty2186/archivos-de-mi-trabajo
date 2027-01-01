package com.newleaf.app.android.victor.report.kissreport;

import com.newleaf.app.android.victor.database.DatabaseHelper;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import defpackage.abc;
import defpackage.ae3;
import defpackage.bza;
import defpackage.it8;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import defpackage.uq1;
import defpackage.vc8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static int d;
    public static boolean e;
    public static final ae3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final uq1 f2312h;
    public static final b a = new b();
    public static final Lazy b = kotlin.a.b(new vc8(13));
    public static final Lazy c = kotlin.a.b(new vc8(14));
    public static final ConcurrentLinkedQueue f = new ConcurrentLinkedQueue();

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new bza("reelshort-report-db-", 4));
        executorServiceNewSingleThreadExecutor.getClass();
        g = new ae3(executorServiceNewSingleThreadExecutor);
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor(new bza("reelshort-report-io-", 4));
        executorServiceNewSingleThreadExecutor2.getClass();
        f2312h = abc.b(new ae3(executorServiceNewSingleThreadExecutor2).plus(rv.b()));
        h(new it8(0), new ReportHelperImpl$historyHeightLevelConvertLowLevel$2(null));
    }

    public static final VictorRoomDao a() {
        VictorRoomDatabase database;
        DatabaseHelper databaseHelper = DatabaseHelper.getInstance();
        if (databaseHelper == null || (database = databaseHelper.getDatabase()) == null) {
            return null;
        }
        return database.victorDao();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x015b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0167  */
    /* JADX WARN: Code duplicated, block: B:47:0x016f  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r8v11, types: [gi1] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Object, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00f1 -> B:36:0x00f5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x012e -> B:39:0x0123). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(com.newleaf.app.android.victor.report.kissreport.b r17, java.util.List r18, boolean r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.report.kissreport.b.b(com.newleaf.app.android.victor.report.kissreport.b, java.util.List, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(b bVar, ArrayList arrayList, String str, ContinuationImpl continuationImpl) {
        ReportHelperImpl$reportFailNow$1 reportHelperImpl$reportFailNow$1;
        bVar.getClass();
        if (continuationImpl instanceof ReportHelperImpl$reportFailNow$1) {
            reportHelperImpl$reportFailNow$1 = (ReportHelperImpl$reportFailNow$1) continuationImpl;
            int i2 = reportHelperImpl$reportFailNow$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reportHelperImpl$reportFailNow$1.label = i2 - Integer.MIN_VALUE;
            } else {
                reportHelperImpl$reportFailNow$1 = new ReportHelperImpl$reportFailNow$1(bVar, continuationImpl);
            }
        } else {
            reportHelperImpl$reportFailNow$1 = new ReportHelperImpl$reportFailNow$1(bVar, continuationImpl);
        }
        Object objI = reportHelperImpl$reportFailNow$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = reportHelperImpl$reportFailNow$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(objI);
                if (arrayList.isEmpty()) {
                    return Unit.a;
                }
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((ReportParams) obj).level = 0;
                }
                ReportHelperImpl$reportFailNow$2 reportHelperImpl$reportFailNow$2 = new ReportHelperImpl$reportFailNow$2(arrayList, null);
                reportHelperImpl$reportFailNow$1.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                reportHelperImpl$reportFailNow$1.L$1 = str;
                reportHelperImpl$reportFailNow$1.label = 1;
                objI = i(reportHelperImpl$reportFailNow$2, reportHelperImpl$reportFailNow$1);
                if (objI == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) reportHelperImpl$reportFailNow$1.L$1;
                kotlin.b.b(objI);
            }
        } catch (Exception e2) {
            ji1.C("  reportFail Update  Exception=" + e2);
        }
        ji1.C("reportFailNow=" + str);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(b bVar, List list, ContinuationImpl continuationImpl) {
        ReportHelperImpl$reportSuccessDeal$1 reportHelperImpl$reportSuccessDeal$1;
        bVar.getClass();
        if (continuationImpl instanceof ReportHelperImpl$reportSuccessDeal$1) {
            reportHelperImpl$reportSuccessDeal$1 = (ReportHelperImpl$reportSuccessDeal$1) continuationImpl;
            int i2 = reportHelperImpl$reportSuccessDeal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reportHelperImpl$reportSuccessDeal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                reportHelperImpl$reportSuccessDeal$1 = new ReportHelperImpl$reportSuccessDeal$1(bVar, continuationImpl);
            }
        } else {
            reportHelperImpl$reportSuccessDeal$1 = new ReportHelperImpl$reportSuccessDeal$1(bVar, continuationImpl);
        }
        Object obj = reportHelperImpl$reportSuccessDeal$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = reportHelperImpl$reportSuccessDeal$1.label;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                return obj;
            }
            kotlin.b.b(obj);
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return Boxing.boxBoolean(false);
            }
            ReportHelperImpl$reportSuccessDeal$2 reportHelperImpl$reportSuccessDeal$2 = new ReportHelperImpl$reportSuccessDeal$2(list, null);
            reportHelperImpl$reportSuccessDeal$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            reportHelperImpl$reportSuccessDeal$1.label = 1;
            Object objI = i(reportHelperImpl$reportSuccessDeal$2, reportHelperImpl$reportSuccessDeal$1);
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        } catch (Exception e2) {
            ji1.C("  reportSuccessDeal  Exception=" + e2);
            return Boxing.boxBoolean(false);
        }
    }

    public static final void e() {
        h(new it8(2), new ReportHelperImpl$reportTaskNow$2(null));
    }

    public static void f(ReportParams... reportParamsArr) {
        h(new it8(1), new ReportHelperImpl$addEvent$2(reportParamsArr, null));
    }

    public static void g(int i2) {
        try {
            h(new it8(3), new ReportHelperImpl$reportTask$2(i2, null));
        } catch (Exception e2) {
            ji1.C("  batchReport  Exception=" + e2);
        }
    }

    public static void h(Function1 function1, Function2 function2) {
        try {
            ki1.C(f2312h, null, null, new ReportHelperImpl$reportLaunch$1(function2, function1, null), 3);
        } catch (Exception e2) {
            function1.invoke(e2);
        }
    }

    public static Object i(Function2 function2, ContinuationImpl continuationImpl) {
        return ki1.S(g, new ReportHelperImpl$runDbThread$2(function2, null), continuationImpl);
    }
}
