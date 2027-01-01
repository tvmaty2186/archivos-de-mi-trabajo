package com.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0007J\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u0003\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010\u0012J\r\u0010%\u001a\u00020\u0014¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b&\u0010\u0007J\u000f\u0010(\u001a\u00020\u0014H\u0001¢\u0006\u0004\b'\u0010#¨\u0006)"}, d2 = {"Lcom/tapjoy/TJSession;", "", "", "getSessionId", "()Ljava/lang/String;", "", "getSessionLastDuration", "()Ljava/lang/Long;", "getSessionLastTime", "", "getSessionTotalCount", "()I", "getSessionWeeklyFrequency", "getSessionMonthlyFrequency", "getSessionLastLength", "getSessionTotalLength", "", "isSemiAutoSessionTrackingStarted", "()Z", "started", "", "setSemiAutoSessionTrackingStarted", "(Z)V", "Landroid/content/Context;", "applicationContext", "Ljava/util/Hashtable;", "flags", "setAutomaticSessionTracking", "(Landroid/content/Context;Ljava/util/Hashtable;)V", "Landroid/app/Activity;", "activity", "onActivityStart", "(Landroid/app/Activity;)V", "onActivityStop", "initSession", "()V", "startSession", "endSession", "getDuration", "reset$TapjoySDK_release", "reset", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJSession {

    @NotNull
    public static final TJSession INSTANCE = new TJSession();
    public static String a = "";
    public static Integer b;
    public static Integer c;
    public static Integer d;
    public static Long e;
    public static Long f;
    public static long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Long f2462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f2463i;
    public static boolean j;
    public static final TJKeyValueStorage k;
    public static boolean l;

    static {
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
            k = tJKeyValueStorage;
            SharedPreferences sharedPreferences = context.getSharedPreferences("fiverocks", 0);
            sharedPreferences.getClass();
            new TJPreferencesMigration(tJKeyValueStorage, sharedPreferences, kotlin.collections.b.h(new Pair("fql", "pref_daily_frequency_last"), new Pair("fq", "pref_daily_frequency"), new Pair("ss", "pref_session_total_count"), new Pair("std", "pref_session_total_duration"), new Pair("slt", "pref_session_last_time"), new Pair("sld", "pref_session_last_duration")), EmptyList.INSTANCE).migrateAllKeysIfExists();
            int i2 = tJKeyValueStorage.getInt("pref_daily_frequency", 0);
            b = Integer.valueOf(Integer.bitCount(i2 & 127));
            c = Integer.valueOf(Integer.bitCount(i2 & 1073741823));
            int i3 = tJKeyValueStorage.getInt("pref_session_total_count", 0);
            if (i3 > 0) {
                d = Integer.valueOf(i3);
            }
            long j2 = tJKeyValueStorage.getLong("pref_session_total_duration", 0L);
            if (j2 > 0) {
                e = Long.valueOf(j2);
            }
            long j3 = tJKeyValueStorage.getLong("pref_session_last_time", 0L);
            if (j3 > 0) {
                f = Long.valueOf(j3);
            }
            long j4 = tJKeyValueStorage.getLong("pref_session_last_duration", 0L);
            if (j4 > 0) {
                f2462h = Long.valueOf(j4);
            }
        }
    }

    public static String a() {
        TapjoyLog.i("generating sessionID...");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            UUID uuidRandomUUID = UUID.randomUUID();
            StringBuilder sb = new StringBuilder();
            sb.append(jCurrentTimeMillis);
            sb.append(uuidRandomUUID);
            String strSHA256 = TapjoyUtil.SHA256(sb.toString());
            strSHA256.getClass();
            return strSHA256;
        } catch (Exception e2) {
            TapjoyLog.e("unable to generate session id: " + e2);
            return "";
        }
    }

    public final void endSession() {
        l = true;
        if (f2463i) {
            f2463i = false;
            TapjoyLog.i("The session ended");
            long jCurrentTimeMillis = System.currentTimeMillis() - g;
            TJKeyValueStorage tJKeyValueStorage = k;
            long j2 = (tJKeyValueStorage != null ? tJKeyValueStorage.getLong("pref_session_total_duration", 0L) : 0L) + jCurrentTimeMillis;
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_session_total_duration", Long.valueOf(j2));
            }
            e = Long.valueOf(j2);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_session_last_time", Long.valueOf(jCurrentTimeMillis2));
            }
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_session_last_duration", Long.valueOf(jCurrentTimeMillis));
            }
            f = Long.valueOf(jCurrentTimeMillis2);
            f2462h = Long.valueOf(jCurrentTimeMillis);
            com.tapjoy.internal.p.c.notifyObservers();
        }
    }

    @Nullable
    public final Long getDuration() {
        if (g > 0) {
            return Long.valueOf(System.currentTimeMillis() - g);
        }
        return null;
    }

    @NotNull
    public final String getSessionId() {
        if (a.length() == 0) {
            a = a();
        }
        return a;
    }

    @Nullable
    public final Long getSessionLastDuration() {
        return f2462h;
    }

    @Nullable
    public final Long getSessionLastLength() {
        return f2462h;
    }

    @Nullable
    public final Long getSessionLastTime() {
        return f;
    }

    public final int getSessionMonthlyFrequency() {
        Integer num = c;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int getSessionTotalCount() {
        Integer num = d;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Nullable
    public final Long getSessionTotalLength() {
        return e;
    }

    public final int getSessionWeeklyFrequency() {
        Integer num = b;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void initSession() {
        if (l) {
            a = a();
            l = false;
        }
        if (startSession()) {
            com.tapjoy.internal.e.a(null);
        }
    }

    public final boolean isSemiAutoSessionTrackingStarted() {
        return j;
    }

    public final void onActivityStart(@Nullable Activity activity) {
        if (activity == null) {
            TapjoyLog.e("onActivityStart: The given activity was null");
            return;
        }
        com.tapjoy.internal.h.a(activity.getApplication());
        com.tapjoy.internal.h.b++;
        com.tapjoy.internal.h.c.a = new WeakReference(activity);
        if (startSession()) {
            com.tapjoy.internal.e.a(activity);
        }
    }

    public final void onActivityStop(@Nullable Activity activity) {
        if (activity == null) {
            TapjoyLog.e("onActivityStop: The given activity was null");
            return;
        }
        int i2 = com.tapjoy.internal.h.b - 1;
        com.tapjoy.internal.h.b = i2;
        com.tapjoy.internal.h.c.a = null;
        if (i2 < 0) {
            com.tapjoy.internal.h.b = 0;
        }
        if (com.tapjoy.internal.h.b > 0) {
            return;
        }
        endSession();
    }

    public final void reset$TapjoySDK_release() {
        TJKeyValueStorage tJKeyValueStorage = k;
        if (tJKeyValueStorage != null) {
            tJKeyValueStorage.reset();
        }
    }

    public final void setAutomaticSessionTracking(@NotNull Context applicationContext, @Nullable Hashtable<String, ?> flags) {
        applicationContext.getClass();
        if (flags == null || !String.valueOf(flags.get(TapjoyConnectFlag.DISABLE_AUTOMATIC_SESSION_TRACKING)).equalsIgnoreCase("true")) {
            com.tapjoy.internal.c.a(applicationContext);
        } else {
            TapjoyLog.i("Automatic session tracking is disabled.");
        }
    }

    public final void setSemiAutoSessionTrackingStarted(boolean started) {
        j = started;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    public final boolean startSession() {
        Calendar calendar;
        long timeInMillis;
        int i2;
        int i3;
        int i4;
        if (f2463i) {
            return false;
        }
        f2463i = true;
        TapjoyLog.i("New session started");
        Calendar calendar2 = Calendar.getInstance();
        int i5 = calendar2.get(5) + (calendar2.get(2) * 100) + (calendar2.get(1) * 10000) + 100;
        TJKeyValueStorage tJKeyValueStorage = k;
        int i6 = tJKeyValueStorage != null ? tJKeyValueStorage.getInt("pref_daily_frequency_last", 0) : 0;
        if (i6 != i5) {
            if (i6 == 0) {
                b = 1;
                c = 1;
                i4 = 1;
            } else {
                int i7 = tJKeyValueStorage != null ? tJKeyValueStorage.getInt("pref_daily_frequency", 0) : 0;
                Calendar calendar3 = Calendar.getInstance();
                calendar3.set(i6 / 10000, ((i6 / 100) % 100) - 1, i6 % 100);
                int iSignum = Integer.signum(calendar2.get(1) - calendar3.get(1));
                if (iSignum != -1) {
                    if (iSignum != 1) {
                        i2 = calendar2.get(6) - calendar3.get(6);
                    } else {
                        calendar = (Calendar) calendar2.clone();
                        calendar.set(calendar3.get(1), calendar3.get(2), calendar3.get(5));
                        timeInMillis = calendar2.getTimeInMillis();
                    }
                    if (Math.abs(i2) >= 30) {
                        i3 = 0;
                    } else if (i2 >= 0) {
                        i3 = i7 << i2;
                    } else {
                        i3 = i7 >> (-i2);
                    }
                    i4 = i3 | 1;
                    int iBitCount = Integer.bitCount(i4 & 127);
                    int iBitCount2 = Integer.bitCount(1073741823 & i4);
                    b = Integer.valueOf(iBitCount);
                    c = Integer.valueOf(iBitCount2);
                } else {
                    calendar = (Calendar) calendar3.clone();
                    calendar.set(calendar2.get(1), calendar2.get(2), calendar2.get(5));
                    timeInMillis = calendar3.getTimeInMillis();
                }
                i2 = 0;
                while (calendar.getTimeInMillis() < timeInMillis) {
                    calendar.add(5, 1);
                    i2++;
                }
                if (iSignum <= 0) {
                    i2 = -i2;
                }
                if (Math.abs(i2) >= 30) {
                    i3 = 0;
                } else if (i2 >= 0) {
                    i3 = i7 << i2;
                } else {
                    i3 = i7 >> (-i2);
                }
                i4 = i3 | 1;
                int iBitCount3 = Integer.bitCount(i4 & 127);
                int iBitCount4 = Integer.bitCount(1073741823 & i4);
                b = Integer.valueOf(iBitCount3);
                c = Integer.valueOf(iBitCount4);
            }
            TJKeyValueStorage tJKeyValueStorage2 = k;
            if (tJKeyValueStorage2 != null) {
                tJKeyValueStorage2.setValue("pref_daily_frequency_last", Integer.valueOf(i5));
            }
            if (tJKeyValueStorage2 != null) {
                tJKeyValueStorage2.setValue("pref_daily_frequency", Integer.valueOf(i4));
            }
        }
        TJKeyValueStorage tJKeyValueStorage3 = k;
        int i8 = (tJKeyValueStorage3 != null ? tJKeyValueStorage3.getInt("pref_session_total_count", 0) : 0) + 1;
        if (tJKeyValueStorage3 != null) {
            tJKeyValueStorage3.setValue("pref_session_total_count", Integer.valueOf(i8));
        }
        d = Integer.valueOf(i8);
        g = System.currentTimeMillis();
        return true;
    }
}
