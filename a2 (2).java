package io.adjoe.core.net;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import defpackage.ij6;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a2 extends k1 {
    public static final LogTag b = f7.a;

    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    public static TreeSet a(UsageEvents usageEvents) {
        int i2;
        String strK;
        UsageEvents.Event event = new UsageEvents.Event();
        TreeSet treeSet = new TreeSet();
        while (usageEvents.hasNextEvent()) {
            if (!usageEvents.getNextEvent(event)) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("UsageEvents#hasNextEvent returned null");
                logWarn.withTag(b);
                logWarn.log();
                return treeSet;
            }
            String packageName = event.getPackageName();
            if (packageName == null || packageName.isEmpty()) {
                JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Package name unset.");
                logWarn2.withTag(b);
                logWarn2.withError(new Exception("Package name unset."));
                logWarn2.log();
            } else {
                String className = event.getClassName();
                long timeStamp = event.getTimeStamp();
                int eventType = event.getEventType();
                if (eventType != 16 && eventType != 17) {
                    if (eventType != 23 && eventType != 24) {
                        i2 = 4;
                        if (eventType != 1) {
                            if (eventType != 2 && eventType != 3) {
                                if (eventType != 4) {
                                    switch (eventType) {
                                        case 26:
                                        case 27:
                                        case 29:
                                            i2 = 2;
                                            break;
                                        case 28:
                                            break;
                                        default:
                                            i2 = 1;
                                            break;
                                    }
                                }
                            } else {
                                i2 = 3;
                            }
                        }
                    } else {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                int eventType2 = event.getEventType();
                switch (eventType2) {
                    case 0:
                        strK = "NONE";
                        break;
                    case 1:
                        strK = "MOVE_TO_FOREGROUND";
                        break;
                    case 2:
                        strK = "ACTIVITY_PAUSED";
                        break;
                    case 3:
                        strK = "END_OF_DAY";
                        break;
                    case 4:
                        strK = "CONTINUE_PREVIOUS_DAY";
                        break;
                    case 5:
                        strK = "CONFIGURATION_CHANGE";
                        break;
                    case 6:
                        strK = "SYSTEM_INTERACTION";
                        break;
                    case 7:
                        strK = "USER_INTERACTION";
                        break;
                    case 8:
                        strK = "SHORTCUT_INVOCATION";
                        break;
                    case 9:
                        strK = "CHOOSER_ACTION";
                        break;
                    case 10:
                        strK = "NOTIFICATION_SEEN";
                        break;
                    case 11:
                        strK = "STANDBY_BUCKET_CHANGED";
                        break;
                    case 12:
                        strK = "NOTIFICATION_INTERRUPTION";
                        break;
                    case 13:
                        strK = "SLICE_PINNED_PRIV";
                        break;
                    case 14:
                        strK = "SLICE_PINNED";
                        break;
                    case 15:
                        strK = "SCREEN_INTERACTIVE";
                        break;
                    case 16:
                        strK = "SCREEN_NON_INTERACTIVE";
                        break;
                    case 17:
                        strK = "KEYGUARD_SHOWN";
                        break;
                    case 18:
                        strK = "KEYGUARD_HIDDEN";
                        break;
                    case 19:
                        strK = "FOREGROUND_SERVICE_START";
                        break;
                    case 20:
                        strK = "FOREGROUND_SERVICE_STOP";
                        break;
                    case 21:
                        strK = "CONTINUING_FOREGROUND_SERVICE";
                        break;
                    case 22:
                        strK = "ROLLOVER_FOREGROUND_SERVICE";
                        break;
                    case 23:
                        strK = "ACTIVITY_STOPPED";
                        break;
                    case 24:
                        strK = "ACTIVITY_DESTROYED";
                        break;
                    case 25:
                        strK = "FLUSH_TO_DISK";
                        break;
                    case 26:
                        strK = "DEVICE_SHUTDOWN";
                        break;
                    case 27:
                        strK = "DEVICE_STARTUP";
                        break;
                    case 28:
                        strK = "USER_UNLOCKED";
                        break;
                    case 29:
                        strK = "USER_STOPPED";
                        break;
                    case 30:
                        strK = "LOCUS_ID_SET";
                        break;
                    default:
                        strK = ij6.k(eventType2, "unknown (", ")");
                        break;
                }
                String str = strK;
                if (i2 != 1) {
                    treeSet.add(new y1(packageName, timeStamp, i2, str, className));
                }
            }
        }
        return treeSet;
    }

    public static UsageEvents d(Context context) {
        try {
            UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
            if (usageStatsManager == null) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Context#getSystemService(Context.USAGE_STATS_SERVICE) returned null");
                logWarn.withTag(b);
                logWarn.log();
                return null;
            }
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            cf cfVar = (cf) z3.Z.getValue();
            cfVar.getClass();
            long j = cfVar.a.get("bg", 0L);
            if (j == 0) {
                JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Tracking Start Time is 0, returning null");
                logError.withTag(b);
                logError.log();
                return null;
            }
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("retrieveSystemUsageEvents: Usage Tracking Start time: " + io.adjoe.sdk.internal.o.a(j));
            logDebug.withTag(b);
            logDebug.log();
            return usageStatsManager.queryEvents(j, jCurrentTimeMillis);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Caught Exception When Retrieving Usage Events"), new LogTag[]{b}, e);
            return null;
        }
    }

    public final void c(Context context) {
        if (!io.adjoe.sdk.internal.o.t(context)) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Not collecting usage, Permission not accepted");
            logWarn.withTag(b);
            logWarn.log();
            return;
        }
        Context applicationContext = context.getApplicationContext();
        Lazy lazy = z3.Z;
        he heVarA = ie.a((cf) lazy.getValue());
        try {
            try {
                if (!k1.a(heVarA)) {
                    if (heVarA != null) {
                        heVarA.a((cf) lazy.getValue());
                        return;
                    }
                    return;
                }
                Lazy lazy2 = e7.a;
                JoeLogger.Log logDebug = ((JoeLogger) lazy2.getValue()).debug("Checking Installed Apps before Usage Collection");
                LogTag logTag = b;
                logDebug.withTag(logTag);
                logDebug.log();
                ConcurrentLinkedQueue concurrentLinkedQueue = v.b;
                concurrentLinkedQueue.add(applicationContext);
                boolean zA = true;
                if (concurrentLinkedQueue.size() <= 1) {
                    v.b(applicationContext);
                }
                UsageEvents usageEventsD = d(applicationContext);
                if (usageEventsD != null && usageEventsD.hasNextEvent()) {
                    TreeSet treeSetA = a(usageEventsD);
                    if (!treeSetA.isEmpty()) {
                        y1 y1Var = (y1) treeSetA.last();
                        String strA = b0.a(applicationContext);
                        if (strA == null || !k1.a(applicationContext, strA)) {
                            int i2 = y1Var.c;
                            zA = (i2 == 4 || i2 == 5) ? k1.a(applicationContext, y1Var.b) : false;
                        }
                        if (zA) {
                            if (heVarA != null) {
                                heVarA.a((cf) lazy.getValue());
                                return;
                            }
                            return;
                        }
                    }
                    k1.b(applicationContext, a(treeSetA));
                    if (heVarA != null) {
                        heVarA.a((cf) lazy.getValue());
                        return;
                    }
                    return;
                }
                JoeLogger joeLogger = (JoeLogger) lazy2.getValue();
                StringBuilder sb = new StringBuilder("USM#queryEvents is null or usage manager returned no events. events == null: ");
                if (usageEventsD != null) {
                    zA = false;
                }
                sb.append(zA);
                JoeLogger.Log logWarn2 = joeLogger.warn(sb.toString());
                logWarn2.withTag(logTag);
                logWarn2.log();
                if (heVarA != null) {
                    heVarA.a((cf) lazy.getValue());
                }
            } catch (Exception e) {
                JoeLogger.Log logWarn3 = ((JoeLogger) e7.a.getValue()).warn("Caught Unhandled Exception During Usage Collection");
                logWarn3.withTag(b);
                logWarn3.withError(e);
                logWarn3.log();
                u4 u4Var = new u4("usage-collection");
                u4Var.e = "Exception in Cumulative App Tracker";
                u4Var.f = e;
                u4Var.a();
                if (heVarA != null) {
                    heVarA.a((cf) z3.Z.getValue());
                }
            }
        } catch (Throwable th) {
            if (heVarA != null) {
                heVarA.a((cf) z3.Z.getValue());
            }
            throw th;
        }
    }

    public static TreeSet a(TreeSet treeSet) {
        String str;
        TreeSet treeSet2 = new TreeSet();
        if (!treeSet.isEmpty()) {
            Iterator it = treeSet.iterator();
            loop0: while (true) {
                c0 c0Var = null;
                while (it.hasNext()) {
                    y1 y1Var = (y1) it.next();
                    int i2 = y1Var.c;
                    if (i2 != 4 && i2 != 5 && i2 != 2 && i2 != 3) {
                        JoeLogger joeLogger = (JoeLogger) e7.a.getValue();
                        StringBuilder sb = new StringBuilder("Found Expected Event Type '");
                        int i3 = y1Var.c;
                        if (i3 == 1) {
                            str = "IGNORE";
                        } else if (i3 == 2) {
                            str = "APP_TO_BACKGROUND_ANY";
                        } else if (i3 == 3) {
                            str = "APP_TO_BACKGROUND_MATCH_PACKAGE";
                        } else if (i3 == 4) {
                            str = "APP_TO_FOREGROUND";
                        } else {
                            if (i3 != 5) {
                                throw null;
                            }
                            str = "APP_TO_FOREGROUND_NO_CLOSE";
                        }
                        sb.append(str);
                        sb.append("' while Aggregating Usage Intervals");
                        JoeLogger.Log logWarn = joeLogger.warn(sb.toString());
                        logWarn.withTag(b);
                        logWarn.log();
                    } else if (c0Var == null && (i2 == 4 || i2 == 5)) {
                        c0Var = new c0(y1Var.b, y1Var.e, y1Var.a);
                    } else if (c0Var != null && i2 == 5) {
                        if (c0Var.a()) {
                            treeSet2.add(c0Var);
                        } else if (c0Var.b > c0Var.c) {
                            k1.a((Exception) null, "Skipped Usage Entry with Stop < Start");
                        }
                        c0Var = new c0(y1Var.b, y1Var.e, y1Var.a);
                    } else if (c0Var != null && i2 == 4) {
                        c0Var.c = y1Var.a;
                        if (!y1Var.b.equals(c0Var.a)) {
                            if (c0Var.a()) {
                                treeSet2.add(c0Var);
                            } else if (c0Var.b > c0Var.c) {
                                k1.a((Exception) null, "Skipped Usage Entry with Stop < Start");
                            }
                            c0Var = new c0(y1Var.b, y1Var.e, y1Var.a);
                        }
                    } else if (c0Var != null && (i2 == 2 || (io.adjoe.sdk.internal.o.a(y1Var.b, c0Var.a) && io.adjoe.sdk.internal.o.a(y1Var.e, c0Var.f3044h)))) {
                        c0Var.c = y1Var.a;
                        if (c0Var.a()) {
                            treeSet2.add(c0Var);
                        } else if (c0Var.b > c0Var.c) {
                            k1.a((Exception) null, "Skipped Usage Entry with Stop < Start");
                        }
                    }
                }
                break loop0;
            }
        }
        return treeSet2;
    }
}
