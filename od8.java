package defpackage;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle$State;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.ds5;
import defpackage.jd8;
import defpackage.ki1;
import defpackage.md8;
import defpackage.nd8;
import defpackage.od8;
import defpackage.pd8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class od8 {
    public static final ExecutorService a = Executors.newSingleThreadExecutor(new bza("reelshort-report-pv-", 4));
    public static final ArrayList b = new ArrayList();

    public static void a(final int i2, final ds5 ds5Var, final PvPage pvPage, final String str, final Function1 function1, final boolean z) {
        pvPage.getClass();
        a.execute(new Runnable() { // from class: com.newleaf.app.android.victor.hall.discover.g
            @Override // java.lang.Runnable
            public final void run() {
                PvPage pvPage2;
                int i3;
                String str2;
                Object obj;
                ArrayList arrayList = od8.b;
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    pvPage2 = pvPage;
                    i3 = i2;
                    str2 = str;
                    if (i4 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i4);
                    i4++;
                    md8 md8Var = (md8) obj;
                    if (md8Var.a == pvPage2 && md8Var.b == i3 && TextUtils.equals(str2, md8Var.c)) {
                        break;
                    }
                }
                md8 md8Var2 = (md8) obj;
                if (md8Var2 == null) {
                    if (str2 == null) {
                        str2 = "-1";
                    }
                    md8Var2 = new md8(pvPage2, i3, str2, new jd8());
                    arrayList.add(md8Var2);
                }
                jd8 jd8Var = md8Var2.d;
                HashMap map = jd8Var.a;
                EmptyList emptyList = EmptyList.INSTANCE;
                emptyList.getClass();
                pd8 pd8Var = new pd8();
                pd8Var.a = -1;
                pd8Var.b = "-1";
                pd8Var.c = 0;
                pd8Var.d = -1;
                pd8Var.e = -1;
                pd8Var.f = -1;
                pd8Var.g = -1;
                pd8Var.f3873h = "";
                pd8Var.f3874i = "-1";
                pd8Var.j = -1;
                pd8Var.k = -1;
                pd8Var.l = "";
                pd8Var.m = "";
                pd8Var.n = "";
                pd8Var.o = "";
                pd8Var.p = -1;
                pd8Var.q = emptyList;
                pd8Var.r = "";
                pd8Var.s = "";
                pd8Var.t = -1;
                pd8Var.u = null;
                pd8Var.v = false;
                pd8Var.w = false;
                function1.invoke(pd8Var);
                String str3 = pd8Var.b + SubSlotAdStatusManager.SPLIT_S + pd8Var.d + SubSlotAdStatusManager.SPLIT_S + pd8Var.f3874i + SubSlotAdStatusManager.SPLIT_S + pd8Var.j + SubSlotAdStatusManager.SPLIT_S + pd8Var.u;
                if (map.containsKey(str3)) {
                    return;
                }
                map.put(str3, pd8Var);
                ds5 ds5Var2 = ds5Var;
                if (ds5Var2 != null && ds5Var2.getLifecycle().b() != Lifecycle$State.DESTROYED) {
                    nd8 nd8Var = new nd8(ds5Var2, z);
                    ArrayList arrayList2 = md8Var2.e;
                    if (!arrayList2.contains(nd8Var)) {
                        arrayList2.add(nd8Var);
                        ki1.C(androidx.lifecycle.b.a(ds5Var2), null, null, new PvHelper$PvData$bindLifecycleOwner$1(nd8Var, md8Var2, null), 3);
                    }
                }
                if (ds5Var2 != null && ds5Var2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    pd8Var.w = true;
                } else if (jd8Var.b == null) {
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    jd8Var.b = com.newleaf.app.android.victor.util.c.c(null, null, null, new PvHelper$PvData$insertDbDelay$2(md8Var2, null));
                }
            }
        });
    }

    public static /* synthetic */ void b(PvPage pvPage, int i2, String str, ds5 ds5Var, Function1 function1, int i3) {
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            str = "-1";
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            ds5Var = null;
        }
        a(i4, ds5Var, pvPage, str2, function1, true);
    }

    public static void c(PvPage pvPage, int i2, String str) {
        pvPage.getClass();
        a.execute(new u11(pvPage, i2, str, 18));
    }

    public static /* synthetic */ void d(PvPage pvPage, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        c(pvPage, i2, "-1");
    }
}
