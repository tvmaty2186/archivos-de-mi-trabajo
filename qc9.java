package defpackage;

import android.os.Handler;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qc9 {
    public static final qc9 a = new qc9();
    public static final LinkedHashMap b = new LinkedHashMap();
    public static final LinkedHashMap c = new LinkedHashMap();
    public static String d = "";

    public static void c() {
        i98 i98Var = new i98(3);
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.post(i98Var);
        } else {
            i98Var.run();
        }
    }

    public final synchronized void a(String str) {
        Lazy lazy = qy9.a;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            return;
        }
        b.remove(str);
        hd1.v(c.entrySet(), new d0(str, 15));
        if (Intrinsics.b(d, str)) {
            d = "";
        }
    }

    public final synchronized void b() {
        b.clear();
        c.clear();
        d = "";
    }

    public final synchronized void d(String str) {
        try {
            Lazy lazy = qy9.a;
            if (str == null) {
                str = "";
            }
            if (d.length() > 0 && !Intrinsics.b(d, str)) {
                b();
            }
            d = str;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized pc9 e(String str, String str2) {
        try {
            Lazy lazy = qy9.a;
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                LinkedHashMap linkedHashMap = c;
                if (str2 == null) {
                    str2 = "";
                }
                str = (String) linkedHashMap.get(str2);
                if (str == null) {
                    str = "";
                }
            }
            if (str.length() == 0) {
                return null;
            }
            return (pc9) b.get(str);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(String str, String str2, String str3, List list, int i2, int i3, boolean z, VoteNextSeasonBean voteNextSeasonBean) {
        try {
            str.getClass();
            str2.getClass();
            if (str.length() == 0) {
                return;
            }
            d = str;
            if (str2.length() > 0) {
                c.put(str2, str);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strB0 = te6.B0((BookDetailSeriesItem) it.next());
                if (strB0 != null) {
                    c.put(strB0, str);
                }
            }
            if (voteNextSeasonBean != null) {
                VoteNextSeasonBean.initCountdownEndTime$default(voteNextSeasonBean, 0L, 1, null);
            }
            b.put(str, new pc9(str, str3, new ArrayList(list), i2, i3, z, voteNextSeasonBean));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g(String str, boolean z) {
        try {
            Lazy lazy = qy9.a;
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                return;
            }
            String str2 = (String) c.get(str);
            if (str2 == null) {
                str2 = "";
            }
            Iterator it = (str2.length() > 0 ? cd1.j(b.get(str2)) : CollectionsKt.q0(b.values())).iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((pc9) it.next()).c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj;
                    if (Intrinsics.b(te6.B0(bookDetailSeriesItem), str) && bookDetailSeriesItem.is_collect() != z) {
                        bookDetailSeriesItem.set_collect(z ? 1 : 0);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
