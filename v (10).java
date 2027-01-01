package io.adjoe.core.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.isa;
import defpackage.l8c;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v extends BroadcastReceiver {
    public static final LogTag a = f7.a;
    public static final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();

    public static void a(Context context, g7 g7Var) {
        try {
            HashMap map = new HashMap();
            map.put("AppID", g7Var.a);
            map.put("ClickUUID", g7Var.f);
            map.put("ViewUUID", g7Var.g);
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(g7Var.a, 0);
                map.put("InstalledAt", io.adjoe.sdk.internal.o.a(packageInfo.firstInstallTime));
                map.put("AppUpdatedAt", io.adjoe.sdk.internal.o.a(packageInfo.lastUpdateTime));
            } catch (PackageManager.NameNotFoundException unused) {
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Cannot get the first install and last update time of " + g7Var.a + " because of Android 11 restrictions.");
                logDebug.withTag(a);
                logDebug.log();
            }
            ((z4) z3.G.getValue()).a(context, new c9("app_installed", d9.SYSTEM, map, new HashMap(), null));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{a}, e);
        }
    }

    public static void b(Context context) {
        Collection collectionValues;
        Map mapD;
        h0 h0Var;
        if (context == null) {
            a();
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        fe feVarA = fe.b.a(context);
        try {
            Cursor cursorQuery = ((sd) feVarA.a.getValue()).getReadableDatabase().query("PartnerApp", null, "click_uuid IS NOT NULL AND click_uuid != ?", new String[]{""}, null, null, null);
            try {
                collectionValues = fe.c(cursorQuery).values();
                l8c.b(cursorQuery, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{fe.c}, e);
            collectionValues = EmptyList.INSTANCE;
        }
        Collection<g7> collection = collectionValues;
        try {
            SQLiteDatabase readableDatabase = ((sd) feVarA.a.getValue()).getReadableDatabase();
            HashMap map = new HashMap();
            Cursor cursorQuery2 = readableDatabase.query("AppSignature", null, null, null, null, null, null);
            try {
                int columnIndexOrThrow = cursorQuery2.getColumnIndexOrThrow(CampaignEx.JSON_KEY_PACKAGE_NAME);
                int columnIndexOrThrow2 = cursorQuery2.getColumnIndexOrThrow(InAppPurchaseMetaData.KEY_SIGNATURE);
                while (cursorQuery2.moveToNext()) {
                    if (cursorQuery2.getString(0) != null) {
                        String string = cursorQuery2.getString(columnIndexOrThrow);
                        String string2 = cursorQuery2.getString(columnIndexOrThrow2);
                        string.getClass();
                        string2.getClass();
                        map.put(string, string2);
                    }
                }
                cursorQuery2.close();
                mapD = map;
                if (collection.isEmpty()) {
                    a();
                    return;
                }
                new j6();
                HashMap mapA = j6.a(context);
                boolean z = false;
                for (g7 g7Var : collection) {
                    if (Cif.c(g7Var.f) && mapA.containsKey(g7Var.a) && (h0Var = (h0) mapA.get(g7Var.a)) != null) {
                        long j = g7Var.o;
                        long j2 = h0Var.b;
                        boolean z2 = j != j2;
                        if (!g7Var.e || j2 != 0) {
                            if (z2) {
                                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Reinstalled app");
                                logInfo.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, g7Var.a);
                                logInfo.withTag(f7.a);
                                logInfo.log();
                                a(context, g7Var);
                            } else {
                                String strB = io.adjoe.sdk.internal.o.b(packageManager, g7Var.a);
                                if (!strB.equals("error_reading")) {
                                    String str = (String) mapD.get(g7Var.a);
                                    if (str == null) {
                                        feVarA.a(g7Var.a, strB);
                                    } else if (!str.equals(strB)) {
                                        Lazy lazy = e7.a;
                                        JoeLogger.Log logInfo2 = ((JoeLogger) lazy.getValue()).info("Installed app");
                                        logInfo2.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, g7Var.a);
                                        logInfo2.withTag(f7.a);
                                        logInfo2.log();
                                        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("Is partner app");
                                        logDebug.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, g7Var.a);
                                        logDebug.withTag(a);
                                        logDebug.log();
                                        a(context, g7Var);
                                    }
                                }
                            }
                            z = true;
                        }
                    }
                }
                if (!z) {
                    a();
                    return;
                }
                try {
                    z3.b().a(context, new u(), mapA.values());
                } catch (Exception unused) {
                    a();
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    l8c.b(cursorQuery2, th3);
                    throw th4;
                }
            }
        } catch (Exception e2) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Database operation failed");
            logWarn.withTag(fe.c);
            logWarn.withError(e2);
            logWarn.log();
            mapD = kotlin.collections.b.d();
        }
    }

    public static void c(Context context) {
        try {
            ConcurrentLinkedQueue concurrentLinkedQueue = b;
            concurrentLinkedQueue.add(context);
            if (concurrentLinkedQueue.size() > 1) {
                return;
            }
            b(context);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while handling installed apps from Intent Receiver"), new LogTag[]{a}, e);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data;
        try {
            String action = intent.getAction();
            if (action != null && action.equals("android.intent.action.PACKAGE_ADDED") && (data = intent.getData()) != null) {
                String schemeSpecificPart = data.getSchemeSpecificPart();
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Package installed. Checking if partner app...");
                logDebug.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, schemeSpecificPart);
                logDebug.withTag(a);
                logDebug.log();
                g9.a(new isa(context, schemeSpecificPart, 1));
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{a}, e);
        }
    }

    public static void a(Context context) {
        g9.a().execute(new defpackage.zd(context, 8));
    }

    public static void a() {
        ConcurrentLinkedQueue concurrentLinkedQueue = b;
        concurrentLinkedQueue.remove();
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        b((Context) concurrentLinkedQueue.peek());
    }

    public static Unit a(Context context, String str) {
        g7 g7VarC = fe.b.a(context).c(str);
        if (g7VarC == null || g7VarC.e) {
            return null;
        }
        a(context);
        return null;
    }
}
