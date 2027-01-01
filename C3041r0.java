package io.adjoe.foundation;

import com.crazymaple.im.config.CmImConfig;
import defpackage.jy8;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.qub;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.joshi.Joshi;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogConfig;
import io.adjoe.logger.LogTag;
import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.logging.dto.DiskStorageItem;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.adjoe.foundation.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3041r0 {
    public static final Time m = TimeKt.minutes(5);
    public final LogConfig a;
    public final C0 b;
    public final JoExecutorScope c;
    public final A0 d;
    public final C3055y0 e;
    public final C3022h0 f;
    public final SDKLoggingRemoteConfigProvider g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I0 f3074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3032m0 f3075i;
    public Time j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;

    public C3041r0(LogConfig logConfig, C0 c0, JoExecutorScope joExecutorScope, A0 a0, C3055y0 c3055y0, C3022h0 c3022h0, SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider, I0 i0, C3032m0 c3032m0) {
        c0.getClass();
        joExecutorScope.getClass();
        a0.getClass();
        c3055y0.getClass();
        c3022h0.getClass();
        sDKLoggingRemoteConfigProvider.getClass();
        i0.getClass();
        c3032m0.getClass();
        this.a = logConfig;
        this.b = c0;
        this.c = joExecutorScope;
        this.d = a0;
        this.e = c3055y0;
        this.f = c3022h0;
        this.g = sDKLoggingRemoteConfigProvider;
        this.f3074h = i0;
        this.f3075i = c3032m0;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:90:0x019b  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b1  */
    public final void a(boolean z) {
        List<String> listH0;
        Iterable<String> iterable;
        Unit unit;
        int i2;
        if (this.g.getEnableSDKLogs()) {
            A0 a0 = this.d;
            if (z) {
                List listC = a0.c();
                String strA = A0.a(A0.a());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (A0.a((String) obj).equals(strA)) {
                        arrayList.add(obj);
                    }
                }
                jy8 jy8Var = jy8.a;
                jy8Var.getClass();
                listH0 = CollectionsKt.i0(arrayList, jy8Var);
            } else {
                listH0 = CollectionsKt.h0(a0.c());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i3 = 0;
            for (String str : listH0) {
                C3055y0 c3055y0 = this.e;
                c3055y0.getClass();
                str.getClass();
                C0 c0 = c3055y0.b;
                synchronized (c0) {
                    C3051w0 c3051w0 = (C3051w0) c0.b.invoke();
                    if (c3051w0 == null) {
                        iterable = EmptyList.INSTANCE;
                    } else {
                        try {
                            File file = new File(c0.a.getFilesDir(), str);
                            if (file.exists()) {
                                ArrayList arrayList2 = new ArrayList();
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                                try {
                                    for (String str2 : ki1.D(bufferedReader)) {
                                        if (!StringsKt.V(str2)) {
                                            try {
                                                arrayList2.add(c3051w0.a(str2));
                                            } catch (Exception e) {
                                                LogConfig logConfig = c0.d;
                                                if (logConfig == null || logConfig.getLogger() == null) {
                                                    unit = null;
                                                } else {
                                                    JoeLogger.Log logError = c0.d.getLogger().error("Failed to decrypt line");
                                                    logError.withTag(c0.d.getLogTag());
                                                    logError.withError(e);
                                                    logError.log();
                                                    unit = Unit.a;
                                                }
                                                if (unit == null) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
                                    }
                                    Unit unit2 = Unit.a;
                                    bufferedReader.close();
                                    iterable = arrayList2;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        l8c.b(bufferedReader, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                iterable = EmptyList.INSTANCE;
                            }
                        } catch (Exception unused) {
                            iterable = EmptyList.INSTANCE;
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (String str3 : iterable) {
                    Joshi joshi = c3055y0.a;
                    joshi.getClass();
                    try {
                        DiskStorageItem diskStorageItem = (DiskStorageItem) joshi.adapter(DiskStorageItem.class, null).fromJson(str3);
                        if (diskStorageItem != null) {
                            arrayList3.add(diskStorageItem);
                        }
                    } catch (Exception unused2) {
                    }
                }
                Iterator it = arrayList3.iterator();
                int i4 = 0;
                while (it.hasNext() && i3 < 500) {
                    DiskStorageItem diskStorageItem2 = (DiskStorageItem) it.next();
                    int i5 = diskStorageItem2.b;
                    SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider = this.g;
                    sDKLoggingRemoteConfigProvider.getClass();
                    String minimalLogsLevel = sDKLoggingRemoteConfigProvider.getMinimalLogsLevel();
                    if (minimalLogsLevel != null) {
                        switch (minimalLogsLevel.hashCode()) {
                            case 3237038:
                                minimalLogsLevel.equals("info");
                                i2 = 2;
                                break;
                            case 3641990:
                                if (minimalLogsLevel.equals("warn")) {
                                    i2 = 3;
                                } else {
                                    i2 = 2;
                                }
                                break;
                            case 95458899:
                                if (minimalLogsLevel.equals(CmImConfig.ENV_DEBUG)) {
                                    i2 = 0;
                                } else {
                                    i2 = 2;
                                }
                                break;
                            case 96784904:
                                if (minimalLogsLevel.equals("error")) {
                                    i2 = 4;
                                } else {
                                    i2 = 2;
                                }
                                break;
                            case 97204770:
                                if (minimalLogsLevel.equals("fault")) {
                                    i2 = 5;
                                } else {
                                    i2 = 2;
                                }
                                break;
                            case 110620997:
                                if (minimalLogsLevel.equals("trace")) {
                                    i2 = 0;
                                } else {
                                    i2 = 2;
                                }
                                break;
                            case 1124446108:
                                if (minimalLogsLevel.equals("warning")) {
                                    i2 = 3;
                                } else {
                                    i2 = 2;
                                }
                                break;
                            case 1952151455:
                                if (minimalLogsLevel.equals("critical")) {
                                    i2 = 5;
                                } else {
                                    i2 = 2;
                                }
                                break;
                            default:
                                i2 = 2;
                                break;
                        }
                    } else {
                        i2 = 2;
                    }
                    boolean z2 = i5 >= i2;
                    if (z || z2) {
                        Object linkedHashMap2 = linkedHashMap.get(str);
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap.put(str, linkedHashMap2);
                        }
                        ((Map) linkedHashMap2).put(Integer.valueOf(i4), diskStorageItem2);
                        i3++;
                    }
                    i4++;
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            a(linkedHashMap);
        }
    }

    public final void a(LinkedHashMap linkedHashMap) {
        Unit unit;
        if (this.k.getAndSet(true)) {
            this.l.set(true);
            return;
        }
        C3038p0 c3038p0 = new C3038p0(this);
        C0 c0 = this.b;
        synchronized (c0) {
            c0.g.set(true);
        }
        try {
            C3022h0 c3022h0 = this.f;
            byte[] bytes = this.f3075i.a(linkedHashMap).getBytes(Charsets.UTF_8);
            bytes.getClass();
            this.f3074h.a(c3022h0.a(bytes), new C3034n0(this, linkedHashMap, c3038p0), new C3036o0(this, c3038p0));
        } catch (Exception e) {
            c3038p0.invoke();
            LogConfig logConfig = this.a;
            if (logConfig == null || logConfig.getLogger() == null) {
                unit = null;
            } else {
                qub.r(this.a.getLogger().warn("Failed to encrypt logs for sending."), new LogTag[]{this.a.getLogTag()}, e);
                unit = Unit.a;
            }
            if (unit == null) {
                e.printStackTrace();
            }
        }
    }
}
