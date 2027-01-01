package com.crazymaple.apm.crash.internal.engine;

import android.app.ActivityManager;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.ar;
import defpackage.ez9;
import defpackage.js1;
import defpackage.l25;
import defpackage.ms;
import defpackage.os;
import defpackage.px8;
import defpackage.u44;
import defpackage.w44;
import defpackage.xt6;
import defpackage.y02;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010\u0014J\u001d\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0007¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0007¢\u0006\u0004\b%\u0010$J\u001d\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0007¢\u0006\u0004\b&\u0010$J\u001d\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0016H\u0007¢\u0006\u0004\b'\u0010$J\u000f\u0010(\u001a\u00020\u0011H\u0007¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110*H\u0007¢\u0006\u0004\b+\u0010,J-\u00100\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001dH\u0002¢\u0006\u0004\b2\u0010\u001fJ\u001f\u00105\u001a\u00020\r2\u0006\u0010/\u001a\u00020-2\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b5\u00106J5\u0010<\u001a\u00020\r2\u0006\u0010/\u001a\u00020-2\u0006\u00107\u001a\u00020-2\u0006\u00109\u001a\u0002082\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:0*H\u0007¢\u0006\u0004\b<\u0010=R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00040>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER$\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER$\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER6\u0010I\u001a\"\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110Cj\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011`H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0016\u0010J\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\"\u0010L\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010K\u001a\u0004\bM\u0010)\"\u0004\bN\u0010\u001aR\"\u0010O\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010PR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010XR\u0016\u0010Z\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR6\u0010\\\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\r\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aRH\u0010c\u001a(\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u000208\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0*\u0012\u0004\u0012\u00020\r\u0018\u00010b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hRB\u0010j\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006p"}, d2 = {"Lcom/crazymaple/apm/crash/internal/engine/NativeInterface;", "", "<init>", "()V", "Lms;", "currentScreen", "()Lms;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Lar;", "session", "", "initiallyForeground", "", "configure", "(Landroid/app/Application;Lar;Z)V", "value", "", "page", "setForeground", "(ZLjava/lang/String;)V", "screen", "", "eventMetadata", "(Lms;)Ljava/util/Map;", "setContext", "(Ljava/lang/String;)V", "id", "setUserId", "", "setOrientation", "(I)Ljava/lang/String;", "lowMemory", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "setLowMemory", "getApp", "()Ljava/util/Map;", "getDevice", "getMetadata", "getUser", "getContext", "()Ljava/lang/String;", "", "getCpuAbi", "()[Ljava/lang/String;", "", "email", "name", "setUser", "([B[B[B)V", "orientationName", "Lcom/crazymaple/apm/crash/internal/engine/BreadcrumbType;", "type", "leaveBreadcrumb", "([BLcom/crazymaple/apm/crash/internal/engine/BreadcrumbType;)V", "message", "Lcom/crazymaple/apm/crash/internal/engine/Severity;", "severity", "Lcom/crazymaple/apm/crash/internal/engine/NativeStackframe;", b.JSON_KEY_FRAME_ADS, "notify", "([B[BLcom/crazymaple/apm/crash/internal/engine/Severity;[Lcom/crazymaple/apm/crash/internal/engine/NativeStackframe;)V", "Lkotlin/Function0;", "screenSnapshot", "Lkotlin/jvm/functions/Function0;", "stateLock", "Ljava/lang/Object;", "Ljava/util/HashMap;", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "Ljava/util/HashMap;", "device", TtmlNode.TAG_METADATA, "Lkotlin/collections/HashMap;", "user", "context", "Ljava/lang/String;", "binaryArch", "getBinaryArch", "setBinaryArch", "launching", "Z", "getLaunching", "()Z", "setLaunching", "(Z)V", "foreground", "", "startedAt", "J", "foregroundAt", "foregroundDuration", "Lkotlin/Function2;", "onBreadcrumb", "Lkotlin/jvm/functions/Function2;", "getOnBreadcrumb", "()Lkotlin/jvm/functions/Function2;", "setOnBreadcrumb", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function4;", "onNativeNotice", "Lw44;", "getOnNativeNotice", "()Lw44;", "setOnNativeNotice", "(Lw44;)V", "Lkotlin/Function3;", "onUserChanged", "Lu44;", "getOnUserChanged", "()Lu44;", "setOnUserChanged", "(Lu44;)V", "observability-crash"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeInterface {
    private static volatile boolean foreground;
    private static long foregroundAt;
    private static long foregroundDuration;

    @Nullable
    private static Function2<? super String, ? super BreadcrumbType, Unit> onBreadcrumb;

    @Nullable
    private static w44 onNativeNotice;

    @Nullable
    private static u44 onUserChanged;
    private static long startedAt;

    @NotNull
    public static final NativeInterface INSTANCE = new NativeInterface();

    @NotNull
    private static Function0<ms> screenSnapshot = new xt6(4);

    @NotNull
    private static final Object stateLock = new Object();

    @NotNull
    private static HashMap<String, Object> app = new HashMap<>();

    @NotNull
    private static HashMap<String, Object> device = new HashMap<>();

    @NotNull
    private static HashMap<String, Object> metadata = new HashMap<>();

    @NotNull
    private static volatile HashMap<String, String> user = kotlin.collections.b.f(new Pair("id", ""), new Pair("email", ""), new Pair("name", ""));

    @NotNull
    private static volatile String context = "";

    @NotNull
    private static volatile String binaryArch = "";
    private static volatile boolean launching = true;

    private NativeInterface() {
    }

    @NotNull
    public static final Map<String, Object> getApp() {
        HashMap map;
        synchronized (stateLock) {
            try {
                map = new HashMap(app);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                map.put("binaryArch", binaryArch);
                map.put("inForeground", Boolean.valueOf(foreground));
                map.put("isLaunching", Boolean.valueOf(launching));
                long j = jElapsedRealtime - startedAt;
                if (j < 0) {
                    j = 0;
                }
                map.put("duration", Long.valueOf(j));
                map.put("durationInForeground", Long.valueOf(foregroundDuration + (foreground ? jElapsedRealtime - foregroundAt : 0L)));
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    @NotNull
    public static final String getContext() {
        return context;
    }

    @NotNull
    public static final String[] getCpuAbi() {
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    @NotNull
    public static final Map<String, Object> getDevice() {
        HashMap map;
        synchronized (stateLock) {
            map = new HashMap(device);
        }
        return map;
    }

    @NotNull
    public static final Map<String, Object> getMetadata() {
        NativeInterface nativeInterface = INSTANCE;
        return nativeInterface.eventMetadata(nativeInterface.currentScreen());
    }

    @NotNull
    public static final Map<String, String> getUser() {
        return new HashMap(user);
    }

    public static final void leaveBreadcrumb(@NotNull byte[] name, @NotNull BreadcrumbType type) {
        name.getClass();
        type.getClass();
        Function2<? super String, ? super BreadcrumbType, Unit> function2 = onBreadcrumb;
        if (function2 != null) {
            function2.invoke(ez9.K(256, new String(name, Charsets.UTF_8)), type);
        }
    }

    public static final void notify(@NotNull byte[] name, @NotNull byte[] message, @NotNull Severity severity, @NotNull NativeStackframe[] frames) {
        name.getClass();
        message.getClass();
        severity.getClass();
        frames.getClass();
        w44 w44Var = onNativeNotice;
        if (w44Var != null) {
            Charset charset = Charsets.UTF_8;
            w44Var.invoke(ez9.K(256, new String(name, charset)), ez9.K(VttCssStyle.STYLE_HAS_SHADOW_WIDTH, new String(message, charset)), severity, frames);
        }
    }

    private final String orientationName(int value) {
        if (value != 1) {
            return value != 2 ? "" : TJAdUnitConstants.String.LANDSCAPE;
        }
        return TJAdUnitConstants.String.PORTRAIT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ms screenSnapshot$lambda$0() {
        return new ms();
    }

    public static final void setUser(@Nullable byte[] id, @Nullable byte[] email, @Nullable byte[] name) {
        String strK = id != null ? ez9.K(256, new String(id, Charsets.UTF_8)) : null;
        if (strK == null) {
            strK = "";
        }
        String strK2 = email != null ? ez9.K(256, new String(email, Charsets.UTF_8)) : null;
        if (strK2 == null) {
            strK2 = "";
        }
        String strK3 = name != null ? ez9.K(256, new String(name, Charsets.UTF_8)) : null;
        String str = strK3 != null ? strK3 : "";
        user = kotlin.collections.b.f(new Pair("id", strK), new Pair("email", strK2), new Pair("name", str));
        u44 u44Var = onUserChanged;
        if (u44Var != null) {
            u44Var.invoke(strK, strK2, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x0137  */
    /* JADX WARN: Code duplicated, block: B:80:0x016a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0212  */
    public final void configure(@NotNull Application application, @NotNull ar session, boolean initiallyForeground) {
        Object objH;
        Object objH2;
        Object objH3;
        Object objH4;
        Long lValueOf;
        boolean z;
        boolean z2;
        String processName;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object next;
        application.getClass();
        session.getClass();
        screenSnapshot = new l25(os.r.x(application), 8);
        DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(application.getPackageManager().getPackageInfo(application.getPackageName(), 0));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        PackageInfo packageInfo = (PackageInfo) objH;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            Object systemService = application.getSystemService("activity");
            systemService.getClass();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            js1.u(th2);
        }
        Pair pair = new Pair("id", application.getPackageName());
        Pair pair2 = new Pair("version", session.c);
        try {
            objH2 = Result.m806constructorimpl(application.getApplicationInfo().loadLabel(application.getPackageManager()).toString());
        } catch (Throwable th3) {
            px8 px8Var4 = Result.Companion;
            objH2 = y02.h(th3);
        }
        if (Result.m812isFailureimpl(objH2)) {
            objH2 = "";
        }
        Pair pair3 = new Pair("name", objH2);
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
            } else {
                Object systemService2 = application.getSystemService("activity");
                ActivityManager activityManager = systemService2 instanceof ActivityManager ? (ActivityManager) systemService2 : null;
                if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                    processName = null;
                } else {
                    Iterator<T> it = runningAppProcesses.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((ActivityManager.RunningAppProcessInfo) next).pid != Process.myPid());
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                    if (runningAppProcessInfo != null) {
                        processName = runningAppProcessInfo.processName;
                    } else {
                        processName = null;
                    }
                }
            }
            objH3 = Result.m806constructorimpl(processName);
        } catch (Throwable th4) {
            px8 px8Var5 = Result.Companion;
            objH3 = y02.h(th4);
        }
        if (Result.m812isFailureimpl(objH3)) {
            objH3 = null;
        }
        String str = (String) objH3;
        if (str == null) {
            str = "";
        }
        Pair pair4 = new Pair("processName", str);
        Pair pair5 = new Pair("buildUUID", "");
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Object systemService3 = application.getSystemService("activity");
                ActivityManager activityManager2 = systemService3 instanceof ActivityManager ? (ActivityManager) systemService3 : null;
                if (activityManager2 == null || !activityManager2.isBackgroundRestricted()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            objH4 = Result.m806constructorimpl(Boolean.valueOf(z2));
        } catch (Throwable th5) {
            px8 px8Var6 = Result.Companion;
            objH4 = y02.h(th5);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objH4)) {
            objH4 = bool;
        }
        Pair pair6 = new Pair("backgroundWorkRestricted", objH4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            if (packageInfo != null) {
                lValueOf = Long.valueOf(packageInfo.getLongVersionCode());
            } else {
                lValueOf = null;
            }
        } else if (packageInfo != null) {
            lValueOf = Long.valueOf(packageInfo.versionCode);
        } else {
            lValueOf = null;
        }
        HashMap<String, Object> mapF = kotlin.collections.b.f(pair, pair2, pair3, pair4, pair5, pair6, new Pair("versionCode", Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L)), new Pair("type", "android"), new Pair("releaseStage", "production"), new Pair("memoryLimit", Long.valueOf(Runtime.getRuntime().maxMemory())));
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        Pair pair7 = new Pair("cpuAbi", Arrays.copyOf(strArr, strArr.length));
        Pair pair8 = new Pair("screenDensity", Float.valueOf(displayMetrics.density));
        Pair pair9 = new Pair("id", "");
        Pair pair10 = new Pair("jailbroken", bool);
        String str2 = Build.FINGERPRINT;
        str2.getClass();
        if (!d.y(str2, "generic", false)) {
            String str3 = Build.MODEL;
            str3.getClass();
            z = StringsKt.M(str3, "Emulator", false);
        }
        Pair pair11 = new Pair("emulator", Boolean.valueOf(z));
        Pair pair12 = new Pair("locationStatus", "");
        Pair pair13 = new Pair("networkAccess", "");
        Pair pair14 = new Pair(TJAdUnitConstants.String.ORIENTATION, orientationName(application.getResources().getConfiguration().orientation));
        Pair pair15 = new Pair("dpi", Integer.valueOf(displayMetrics.densityDpi));
        StringBuilder sb = new StringBuilder();
        sb.append(displayMetrics.widthPixels);
        sb.append('x');
        sb.append(displayMetrics.heightPixels);
        HashMap<String, Object> mapF2 = kotlin.collections.b.f(pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, new Pair("screenResolution", sb.toString()), new Pair("brand", Build.BRAND), new Pair("manufacturer", Build.MANUFACTURER), new Pair("model", Build.MODEL), new Pair("osName", "android"), new Pair("osVersion", Build.VERSION.RELEASE), new Pair("securityPatch", Build.VERSION.SECURITY_PATCH), new Pair("locale", Locale.getDefault().toString()), new Pair("totalMemory", Long.valueOf(memoryInfo.totalMem)), new Pair("runtimeVersions", kotlin.collections.b.f(new Pair("osBuild", Build.DISPLAY), new Pair("androidApiLevel", String.valueOf(i2)))));
        synchronized (stateLock) {
            startedAt = SystemClock.elapsedRealtime();
            foreground = initiallyForeground;
            foregroundAt = startedAt;
            foregroundDuration = 0L;
            app = mapF;
            device = mapF2;
            metadata = kotlin.collections.b.f(new Pair("cms_apm", kotlin.collections.b.f(new Pair(MBridgeConstans.APP_ID, session.a), new Pair("launch_id", session.b))));
            Unit unit = Unit.a;
        }
    }

    @NotNull
    public final ms currentScreen() {
        return (ms) screenSnapshot.invoke();
    }

    @NotNull
    public final Map<String, Object> eventMetadata(@NotNull ms screen) {
        HashMap map;
        screen.getClass();
        synchronized (stateLock) {
            map = new HashMap(metadata);
            map.put("screen", kotlin.collections.b.f(new Pair("current", kotlin.collections.b.f(new Pair("activity", screen.a), new Pair("fragment", screen.b)))));
        }
        return map;
    }

    @NotNull
    public final String getBinaryArch() {
        return binaryArch;
    }

    public final boolean getLaunching() {
        return launching;
    }

    @Nullable
    public final Function2<String, BreadcrumbType, Unit> getOnBreadcrumb() {
        return onBreadcrumb;
    }

    @Nullable
    public final w44 getOnNativeNotice() {
        return onNativeNotice;
    }

    @Nullable
    public final u44 getOnUserChanged() {
        return onUserChanged;
    }

    public final void setBinaryArch(@NotNull String str) {
        str.getClass();
        binaryArch = str;
    }

    public final void setContext(@NotNull String page) {
        page.getClass();
        context = ez9.K(256, page);
    }

    public final void setForeground(boolean value, @NotNull String page) {
        page.getClass();
        synchronized (stateLock) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (foreground && !value) {
                    foregroundDuration = (jElapsedRealtime - foregroundAt) + foregroundDuration;
                }
                if (!foreground && value) {
                    foregroundAt = jElapsedRealtime;
                }
                foreground = value;
                context = ez9.K(256, page);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setLaunching(boolean z) {
        launching = z;
    }

    public final void setLowMemory(boolean lowMemory, @NotNull String description) {
        description.getClass();
        synchronized (stateLock) {
            device.put("lowMemory", Boolean.valueOf(lowMemory));
            device.put("memoryTrimLevel", ez9.K(128, description));
            Unit unit = Unit.a;
        }
    }

    public final void setOnBreadcrumb(@Nullable Function2<? super String, ? super BreadcrumbType, Unit> function2) {
        onBreadcrumb = function2;
    }

    public final void setOnNativeNotice(@Nullable w44 w44Var) {
        onNativeNotice = w44Var;
    }

    public final void setOnUserChanged(@Nullable u44 u44Var) {
        onUserChanged = u44Var;
    }

    @NotNull
    public final String setOrientation(int value) {
        String strOrientationName = orientationName(value);
        synchronized (stateLock) {
            device.put(TJAdUnitConstants.String.ORIENTATION, strOrientationName);
            Unit unit = Unit.a;
        }
        return strOrientationName;
    }

    public final void setUserId(@NotNull String id) {
        byte[] bytes;
        id.getClass();
        HashMap<String, String> map = user;
        Charset charset = Charsets.UTF_8;
        byte[] bytes2 = id.getBytes(charset);
        bytes2.getClass();
        String str = map.get("email");
        byte[] bytes3 = null;
        if (str != null) {
            bytes = str.getBytes(charset);
            bytes.getClass();
        } else {
            bytes = null;
        }
        String str2 = map.get("name");
        if (str2 != null) {
            bytes3 = str2.getBytes(charset);
            bytes3.getClass();
        }
        setUser(bytes2, bytes, bytes3);
    }
}
