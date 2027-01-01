package io.adjoe.core.net;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import defpackage.qub;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeExtensions;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.PlaytimeUserProfile;
import io.adjoe.sdk.internal.DeviceStatusService;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.SSLHandshakeException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h6 {
    public static final LogTag g = f7.p;
    public final Context a;
    public final cf b;
    public final InitType c;
    public final AsyncTimer d;
    public long e;
    public boolean f;

    public h6(Context context, cf cfVar, InitType initType, AsyncTimer asyncTimer) {
        context.getClass();
        cfVar.getClass();
        initType.getClass();
        asyncTimer.getClass();
        this.a = context;
        this.b = cfVar;
        this.c = initType;
        this.d = asyncTimer;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public static final void a(h6 h6Var, PlaytimeOptions playtimeOptions) {
        boolean z;
        boolean z2;
        boolean z3;
        PlaytimeParams params;
        String str;
        AtomicBoolean atomicBoolean = d6.c;
        if (atomicBoolean.get()) {
            String str2 = playtimeOptions != null ? playtimeOptions.userId : null;
            if (str2 != null) {
                cf cfVar = h6Var.b;
                cfVar.getClass();
                if (str2.equals(cfVar.a.get("g", ""))) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("External user ID has been updated. Resetting initialization to update user state.");
                logInfo.withTag(f7.p);
                logInfo.log();
            }
            if (!z) {
                if (playtimeOptions == null || (str = playtimeOptions.sdkHash) == null) {
                    z2 = false;
                } else {
                    boolean zB = Intrinsics.b(str, (String) h6Var.b.a("h", String.class, null));
                    z2 = !zB;
                    if (!zB) {
                        h6Var.f = true;
                        z3.b().b = playtimeOptions.sdkHash;
                    }
                    if (!zB) {
                        JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("SDK hash has been updated. Resetting initialization to update user state.");
                        logInfo2.withTag(f7.p);
                        logInfo2.log();
                    }
                }
                if (!z2) {
                    PlaytimeParams playtimeParamsA = w.a();
                    if (!playtimeParamsA.isEmpty() || playtimeOptions == null || (params = playtimeOptions.getParams()) == null || !params.isEmpty()) {
                        boolean zB2 = Intrinsics.b(playtimeOptions != null ? playtimeOptions.getParams() : null, playtimeParamsA);
                        z3 = !zB2;
                        if (!zB2) {
                            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Playtime params have been updated. Resetting initialization to update user state.");
                            logInfo3.withTag(f7.p);
                            logInfo3.log();
                        }
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        boolean zB3 = Intrinsics.b(PlaytimeExtensions.INSTANCE.fromJson((String) h6Var.b.a("PlaytimeSubIds", String.class, null)), playtimeOptions != null ? playtimeOptions.getExtensions() : null);
                        if (!zB3) {
                            JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("Playtime extensions have been updated. Resetting initialization to update user state.");
                            logInfo4.withTag(f7.p);
                            logInfo4.log();
                        }
                        if (zB3) {
                            PlaytimeUserProfile playtimeUserProfile = playtimeOptions != null ? playtimeOptions.userProfile : null;
                            cf cfVar2 = h6Var.b;
                            cfVar2.getClass();
                            if (cfVar2.a.get("config_UsePublisherProfileData", false)) {
                                cf cfVar3 = h6Var.b;
                                cfVar3.getClass();
                                String str3 = cfVar3.a.get("bb", "");
                                cf cfVar4 = h6Var.b;
                                cfVar4.getClass();
                                Date dateG = io.adjoe.sdk.internal.o.g(cfVar4.a.get("bc", ""));
                                if (playtimeUserProfile != null) {
                                    if (Intrinsics.b(str3, playtimeUserProfile.getBackendGender()) && Intrinsics.b(dateG, playtimeUserProfile.getBirthday())) {
                                        return;
                                    }
                                    atomicBoolean.set(false);
                                    JoeLogger.Log logInfo5 = ((JoeLogger) e7.a.getValue()).info("User profile has been updated. Resetting initialization to update user state.");
                                    logInfo5.withTag(f7.p);
                                    logInfo5.log();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            atomicBoolean.set(false);
        }
    }

    public final void a(Context context, PlaytimeParams playtimeParams, boolean z) {
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Initialized successfully.");
        logInfo.withTag(f7.p);
        logInfo.log();
        boolean z2 = d6.a;
        CopyOnWriteArrayList copyOnWriteArrayList = d6.e;
        ArrayList arrayList = new ArrayList(copyOnWriteArrayList);
        copyOnWriteArrayList.clear();
        d6.b.set(true);
        d6.c.set(true);
        d6.d.set(false);
        ((JoExecutorScope) g9.a.getValue()).ui(new c6(arrayList));
        if (z) {
            try {
                HashMap map = new HashMap();
                LogTag logTag = io.adjoe.sdk.internal.o.a;
                map.put("duration", Long.valueOf((System.nanoTime() - this.e) / 1000000));
                cf cfVar = this.b;
                cfVar.getClass();
                boolean z3 = cfVar.a.get("FirstInitFinished", false);
                String str = this.c == InitType.AUTO ? "auto_init_finished" : "init_finished";
                if (!z3) {
                    str = "first_init_finished";
                    this.b.a("FirstInitFinished", Boolean.TRUE);
                }
                c9 c9Var = new c9(str, d9.SYSTEM, map, new HashMap(), playtimeParams);
                Lazy lazy = z3.G;
                z4 z4Var = (z4) lazy.getValue();
                z4Var.getClass();
                context.getClass();
                z4Var.a(context, c9Var, null);
                z4 z4Var2 = (z4) lazy.getValue();
                z4Var2.getClass();
                ArrayList arrayList2 = z4.f;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    c9 c9Var2 = (c9) obj;
                    c9Var2.getClass();
                    z4Var2.a(context, c9Var2, null);
                }
                z4.f.clear();
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while sending user event"), new LogTag[]{g}, e);
            }
            AsyncTimer.DefaultImpls.finish$default(this.d, false, 1, null);
            return;
        }
        this.d.cancel();
    }

    public static final void a(h6 h6Var, String str) {
        if (str == null) {
            str = "Java";
        }
        AtomicReference atomicReference = ge.a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AtomicReference atomicReference2 = ge.a;
        if (str.equals((String) atomicReference2.get())) {
            return;
        }
        atomicReference2.set(str);
        ((cf) z3.Z.getValue()).a("ADJOE_SDK_WRAPPER_NAME", str);
    }

    public static final void a(h6 h6Var, Context context, PlaytimeException playtimeException, PlaytimeParams playtimeParams) {
        boolean z = d6.a;
        playtimeException.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = d6.e;
        ArrayList arrayList = new ArrayList(copyOnWriteArrayList);
        copyOnWriteArrayList.clear();
        d6.b.set(false);
        d6.c.set(false);
        d6.d.set(false);
        ((JoExecutorScope) g9.a.getValue()).ui(new b6(arrayList, playtimeException));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String message = playtimeException.getMessage();
        if (message != null) {
            linkedHashMap.put("ErrorMessage", message);
        }
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        linkedHashMap2.put("duration", Long.valueOf((System.nanoTime() - h6Var.e) / 1000000));
        cf cfVar = h6Var.b;
        cfVar.getClass();
        boolean z2 = cfVar.a.get("FirstInitFinished", false);
        String str = h6Var.c == InitType.AUTO ? "auto_init_finished_error" : "init_finished_error";
        if (!z2) {
            str = "first_init_finished_error";
        }
        try {
            c9 c9Var = new c9(str, d9.SYSTEM, linkedHashMap2, linkedHashMap, playtimeParams);
            z4 z4Var = (z4) z3.G.getValue();
            z4Var.getClass();
            context.getClass();
            z4Var.a(context, c9Var, null);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while sending user event"), new LogTag[]{g}, e);
        }
        if (!Intrinsics.b(playtimeException.getMessage(), "Not available for this user") && !p5.a(playtimeException, GooglePlayServicesNotAvailableException.class) && !p5.a(playtimeException, GooglePlayServicesRepairableException.class) && !p5.a(playtimeException, TimeoutException.class) && !p5.a(playtimeException, SocketTimeoutException.class) && !p5.a(playtimeException, SSLHandshakeException.class) && !p5.a(playtimeException, ConnectException.class)) {
            u4 u4Var = new u4("init");
            u4Var.e = "Error while initializing the SDK";
            u4Var.f = playtimeException;
            u4Var.a();
        }
        h6Var.d.finish(true);
    }

    public static final void a(h6 h6Var, Context context) {
        LogTag logTag = m1.a;
        l1.a(context);
        try {
            Intent intent = new Intent(context, (Class<?>) DeviceStatusService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                s4 s4Var = new s4();
                context.getApplicationContext().bindService(intent, s4Var, 1);
                LogTag logTag2 = k9.a;
                k9.c = s4Var;
            }
            context.startService(intent);
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Started DeviceStatusService");
            logTrace.withTag(g);
            logTrace.log();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Could not start DeviceStatusService"), new LogTag[]{g}, e);
        }
    }
}
