package defpackage;

import android.os.Build;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ox7 {
    public static final Object a = new Object();
    public static int b;
    public static volatile boolean c;
    public static final Set d;
    public static final Set e;
    public static volatile boolean f;
    public static volatile boolean g;

    static {
        Set setQ = oz.Q(new String[]{"SM-A022M", "SM-A022F", "SM-A022G", "moto g pure", "V2120", "ITEL P661W"});
        ArrayList arrayList = new ArrayList(dd1.o(setQ, 10));
        Iterator it = setQ.iterator();
        while (it.hasNext()) {
            arrayList.add(d((String) it.next()));
        }
        d = CollectionsKt.t0(arrayList);
        e = oz.Q(new String[]{a("US", "moto g pure"), a("AR", "SM-A022M"), a("MX", "SM-A022M"), a("BR", "SM-A022M"), a("RO", "SM-A137F"), a("ID", "SM-A022F"), a("ZA", "Hisense Y82 Pro"), a("ID", "V2120"), a("PH", "V2120"), a("ZA", "H5111L")});
    }

    public static String a(String str, String str2) {
        String strD = d(str);
        String strD2 = d(str2);
        return (strD.length() == 0 || strD2.length() == 0) ? "" : js1.i(strD, SubSlotAdStatusManager.SPLIT_S, strD2);
    }

    public static boolean b() {
        if (!c) {
            e();
        }
        return f || g;
    }

    public static boolean c() {
        g gVar = g.a;
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (!g58Var.a("player_dynamic_oom_degrade", false).booleanValue()) {
            return false;
        }
        g58 g58Var2 = g.b;
        if (g58Var2 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var2.d(0L, "player_dynamic_oom_degrade_expire_at").longValue() > System.currentTimeMillis()) {
            return true;
        }
        g58 g58Var3 = g.b;
        if (g58Var3 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var3.g("player_dynamic_oom_degrade", false);
        g58 g58Var4 = g.b;
        if (g58Var4 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var4.i(0L, "player_dynamic_oom_degrade_expire_at");
        g = false;
        rv.S("PlayerDeviceBlacklist", "clearDynamicOOMState reason=expired");
        return false;
    }

    public static String d(String str) {
        String upperCase;
        String string;
        if (str == null || (string = StringsKt.x0(str).toString()) == null) {
            upperCase = null;
        } else {
            Locale locale = Locale.US;
            locale.getClass();
            upperCase = string.toUpperCase(locale);
            upperCase.getClass();
        }
        return upperCase == null ? "" : upperCase;
    }

    public static void e() {
        synchronized (a) {
            try {
                String strD = d(Build.MODEL);
                String strD2 = d(k.k.r().getCountry_code());
                String strA = a(strD2, strD);
                f = d.contains(strD) || e.contains(strA);
                g = c();
                c = true;
                boolean z = f;
                boolean z2 = g;
                g gVar = g.a;
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                rv.S("PlayerDeviceBlacklist", "refreshCurrentDeviceState static=" + z + ", dynamic=" + z2 + ",countryCode=" + strD2 + ", currentModel=" + strD + ", currentCountryModelKey=" + strA + ", dynamicExpireAt=" + g58Var.d(0L, "player_dynamic_oom_degrade_expire_at").longValue());
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
