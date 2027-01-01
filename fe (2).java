package io.adjoe.core.net;

import android.content.Context;
import android.database.Cursor;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.l8c;
import defpackage.qub;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fe {
    public static final td b = new td();
    public static final LogTag c = f7.d;
    public static volatile fe d;
    public final Lazy a;

    public fe(Context context) {
        this.a = kotlin.a.b(new ee(context));
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler instanceof y) {
                return;
            }
            y yVar = new y(defaultUncaughtExceptionHandler);
            Thread.setDefaultUncaughtExceptionHandler(yVar);
            y.b = yVar;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error in setupReporting"), new LogTag[]{f7.u}, e);
        }
    }

    public static TreeSet a(Cursor cursor) {
        TreeSet treeSet = new TreeSet();
        if (cursor != null) {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow(CampaignEx.JSON_KEY_PACKAGE_NAME);
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("start");
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("stop");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("is_partner_app");
            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("is_sending");
            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER);
            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow("updated_at");
            while (cursor.moveToNext()) {
                c0 c0Var = new c0();
                c0Var.a = cursor.getString(columnIndexOrThrow);
                c0Var.b = cursor.getLong(columnIndexOrThrow2);
                c0Var.c = cursor.getLong(columnIndexOrThrow3);
                boolean z = false;
                c0Var.d = cursor.getInt(columnIndexOrThrow4) == 1;
                if (cursor.getInt(columnIndexOrThrow5) == 1) {
                    z = true;
                }
                c0Var.e = z;
                c0Var.f = cursor.getString(columnIndexOrThrow6);
                c0Var.g = cursor.getLong(columnIndexOrThrow7);
                treeSet.add(c0Var);
            }
        }
        return treeSet;
    }

    public static Map c(Cursor cursor) {
        Cursor cursor2 = cursor;
        if (cursor2 == null) {
            return kotlin.collections.b.d();
        }
        HashMap map = new HashMap(cursor2.getCount());
        int columnIndexOrThrow = cursor2.getColumnIndexOrThrow(CampaignEx.JSON_KEY_PACKAGE_NAME);
        int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("install_clicked");
        int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("installed");
        int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("click_uuid");
        int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("view_uuid");
        int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("creative_set_uuid");
        int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("targeting_group_uuid");
        int columnIndexOrThrow8 = cursor2.getColumnIndexOrThrow(CampaignEx.JSON_KEY_CLICK_URL);
        int columnIndexOrThrow9 = cursor2.getColumnIndexOrThrow("view_url");
        int columnIndexOrThrow10 = cursor2.getColumnIndexOrThrow("campaign_uuid");
        int columnIndexOrThrow11 = cursor2.getColumnIndexOrThrow("usage");
        int columnIndexOrThrow12 = cursor2.getColumnIndexOrThrow("last_reward_time");
        int columnIndexOrThrow13 = cursor2.getColumnIndexOrThrow("app_name");
        int columnIndexOrThrow14 = cursor2.getColumnIndexOrThrow("installed_at");
        int columnIndexOrThrow15 = cursor2.getColumnIndexOrThrow("post_install_reward_coins");
        int columnIndexOrThrow16 = cursor2.getColumnIndexOrThrow("hide_engagement_notif");
        int columnIndexOrThrow17 = cursor2.getColumnIndexOrThrow("campaign_type");
        while (cursor2.moveToNext()) {
            int i2 = columnIndexOrThrow17;
            g7 g7Var = new g7();
            int i3 = columnIndexOrThrow14;
            g7Var.a = cursor2.getString(columnIndexOrThrow);
            int i4 = columnIndexOrThrow13;
            g7Var.d = cursor2.getLong(columnIndexOrThrow2);
            g7Var.e = cursor2.getInt(columnIndexOrThrow3) == 1;
            g7Var.f = cursor2.getString(columnIndexOrThrow4);
            g7Var.g = cursor2.getString(columnIndexOrThrow5);
            g7Var.f3051h = cursor2.getString(columnIndexOrThrow6);
            g7Var.f3052i = cursor2.getString(columnIndexOrThrow7);
            g7Var.j = cursor2.getString(columnIndexOrThrow8);
            g7Var.k = cursor2.getString(columnIndexOrThrow9);
            g7Var.l = cursor2.getString(columnIndexOrThrow10);
            int i5 = columnIndexOrThrow;
            int i6 = columnIndexOrThrow2;
            g7Var.m = cursor2.getLong(columnIndexOrThrow11);
            g7Var.n = cursor2.getLong(columnIndexOrThrow12);
            String string = cursor2.getString(i4);
            g7Var.b = string;
            if (string == null) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Partner App name is null. This is used in user notification.");
                logWarn.withTag(c);
                logWarn.withError(new Exception("Partner App name is null"));
                logWarn.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, g7Var.a);
                logWarn.log();
            }
            int i7 = columnIndexOrThrow3;
            g7Var.o = cursor2.getLong(i3);
            g7Var.p = cursor2.getInt(columnIndexOrThrow15);
            int i8 = columnIndexOrThrow16;
            g7Var.q = cursor2.getInt(i8) == 1;
            String string2 = cursor2.getString(i2);
            if (Cif.a(string2)) {
                string2 = "offerwall";
                if (Cif.a("offerwall")) {
                    string2 = null;
                }
            }
            g7Var.c = string2;
            String str = g7Var.a;
            str.getClass();
            map.put(str, g7Var);
            columnIndexOrThrow17 = i2;
            columnIndexOrThrow16 = i8;
            columnIndexOrThrow = i5;
            columnIndexOrThrow3 = i7;
            columnIndexOrThrow14 = i3;
            columnIndexOrThrow2 = i6;
            columnIndexOrThrow13 = i4;
            cursor2 = cursor;
        }
        return map;
    }

    public static List d(Cursor cursor) {
        if (cursor == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(AppLovinEventTypes.USER_COMPLETED_LEVEL);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(CampaignEx.JSON_KEY_PACKAGE_NAME);
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("seconds");
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("value");
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("currency");
        while (cursor.moveToNext()) {
            gd gdVar = new gd();
            gdVar.a = cursor.getInt(columnIndexOrThrow);
            gdVar.b = cursor.getString(columnIndexOrThrow2);
            gdVar.c = cursor.getLong(columnIndexOrThrow3);
            gdVar.d = cursor.getLong(columnIndexOrThrow4);
            gdVar.e = cursor.getString(columnIndexOrThrow5);
            arrayList.add(gdVar);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    public final long b(String str, int i2) {
        long j;
        if (str == null) {
            return -1L;
        }
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("RewardLevel", new String[]{"SUM(seconds)"}, "package_name = ? AND level <= " + i2, new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        j = cursorQuery.getLong(0);
                    } else {
                        j = -1;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                j = -1;
            }
            l8c.b(cursorQuery, null);
            return j;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
            return -1L;
        }
    }

    public final Map d() {
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("PartnerApp", null, null, null, null, null, null);
            try {
                Map mapC = c(cursorQuery);
                l8c.b(cursorQuery, null);
                return mapC;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Database operation failed");
            logWarn.withTag(c);
            logWarn.withError(e);
            logWarn.log();
            return kotlin.collections.b.d();
        }
    }

    public final gd b(String str) {
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("RewardLevel rlo", new String[]{"rlo.*"}, "rlo.package_name = ? AND rlo.level = (SELECT MAX(level) FROM RewardLevel WHERE package_name = ?)", new String[]{str, str}, null, null, "rlo.level DESC LIMIT 1");
            try {
                gd gdVar = (gd) CollectionsKt.firstOrNull(d(cursorQuery));
                l8c.b(cursorQuery, null);
                return gdVar;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
            return null;
        }
    }

    public final TreeSet a(String str) {
        if (str == null) {
            return new TreeSet();
        }
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("AppActivityLog", null, "package_name = ? AND is_sending = 0", new String[]{str}, null, null, null);
            try {
                TreeSet treeSetA = a(cursorQuery);
                l8c.b(cursorQuery, null);
                return treeSetA;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Database operation failed");
            logWarn.withTag(c);
            logWarn.withError(e);
            logWarn.log();
            return new TreeSet();
        }
    }

    public final void b(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        try {
            ((JoExecutorScope) g9.a.getValue()).io(new ce(this, collection));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
        }
    }

    public final Map b() {
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("PartnerApp", null, "installed = 1 AND (campaign_type = 'advance' OR campaign_type = 'advance_plus')", null, null, null, null);
            try {
                Map mapC = c(cursorQuery);
                l8c.b(cursorQuery, null);
                return mapC;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Database operation failed");
            logWarn.withTag(c);
            logWarn.withError(e);
            logWarn.log();
            return kotlin.collections.b.d();
        }
    }

    public final void a(Set set) {
        set.getClass();
        Collection<g7> collectionValues = d().values();
        ArrayList arrayList = new ArrayList();
        for (g7 g7Var : collectionValues) {
            if (set.contains(g7Var.a) && !g7Var.q) {
                g7Var.q = true;
                arrayList.add(g7Var);
            }
        }
        b(arrayList);
    }

    public static Map b(Cursor cursor) {
        if (cursor == null) {
            return kotlin.collections.b.d();
        }
        HashMap map = new HashMap();
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(CampaignEx.JSON_KEY_PACKAGE_NAME);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("installed_at");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("flags");
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("seconds_sum");
        while (cursor.moveToNext()) {
            h0 h0Var = new h0();
            h0Var.a = cursor.getString(columnIndexOrThrow);
            h0Var.b = cursor.getLong(columnIndexOrThrow2);
            h0Var.c = cursor.getInt(columnIndexOrThrow3);
            h0Var.d = cursor.getLong(columnIndexOrThrow4);
            String string = cursor.getString(columnIndexOrThrow);
            string.getClass();
            map.put(string, h0Var);
        }
        return map;
    }

    public final void a(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            ((JoExecutorScope) g9.a.getValue()).io(new zd(this, list));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
        }
    }

    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            ((JoExecutorScope) g9.a.getValue()).io(new de(this, arrayList));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
        }
    }

    public final void a() {
        try {
            ((JoExecutorScope) g9.a.getValue()).io(new ud(this));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    public final long a(String str, int i2, int i3) {
        long j;
        if (str == null) {
            return 0L;
        }
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("RewardLevel", new String[]{"SUM(value)"}, "package_name = ? AND level > " + i2 + " AND level <= " + i3, new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        j = cursorQuery.getLong(0);
                    } else {
                        j = 0;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                j = 0;
            }
            l8c.b(cursorQuery, null);
            return j;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
            return 0L;
        }
    }

    public final void a(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        try {
            ((JoExecutorScope) g9.a.getValue()).io(new yd(this, collection));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
        }
    }

    public final void a(String str, int i2) {
        if (str == null) {
            return;
        }
        try {
            ((JoExecutorScope) g9.a.getValue()).io(new xd(this, i2, str));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
        }
    }

    public final void a(HashMap map) {
        if (map.isEmpty()) {
            return;
        }
        try {
            ((JoExecutorScope) g9.a.getValue()).io(new be(this, map));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
        }
    }

    public final gd a(String str, long j) {
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("RewardLevel rlo", new String[]{"rlo.*", "(SELECT SUM(rl.seconds) FROM RewardLevel rl WHERE rl.level <= rlo.level AND rl.package_name = rlo.package_name) AS cum_seconds"}, "rlo.package_name = ? AND cum_seconds <= " + j, new String[]{str}, null, null, "rlo.level DESC LIMIT 1");
            try {
                gd gdVar = (gd) CollectionsKt.firstOrNull(d(cursorQuery));
                l8c.b(cursorQuery, null);
                return gdVar;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
            return null;
        }
    }

    public final void a(String str, String str2) {
        str.getClass();
        try {
            ((JoExecutorScope) g9.a.getValue()).io(new ae(this, str, str2));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
        }
    }

    public final g7 c(String str) {
        g7 g7Var;
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("PartnerApp", null, "package_name = ?", new String[]{str}, null, null, null);
            try {
                Iterator it = c(cursorQuery).entrySet().iterator();
                while (it.hasNext()) {
                    g7Var = (g7) ((Map.Entry) it.next()).getValue();
                    if (g7Var != null) {
                        l8c.b(cursorQuery, null);
                        return g7Var;
                    }
                }
                g7Var = null;
                l8c.b(cursorQuery, null);
                return g7Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{c}, e);
            return null;
        }
    }

    public final Map c() {
        try {
            Cursor cursorQuery = ((sd) this.a.getValue()).getReadableDatabase().query("PartnerApp", null, "installed = 1", null, null, null, null);
            try {
                Map mapC = c(cursorQuery);
                l8c.b(cursorQuery, null);
                return mapC;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Database operation failed");
            logWarn.withTag(c);
            logWarn.withError(e);
            logWarn.log();
            return kotlin.collections.b.d();
        }
    }
}
