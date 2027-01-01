package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.AtomicFile;
import com.crazymaple.apm.transport.ApmDiagnosticResult;
import com.crazymaple.apm.transport.c;
import com.crazymaple.apm.transport.internal.ApmBatchRequestRejectedException;
import com.crazymaple.apm.transport.internal.ApmRequestDeadlineException;
import com.crazymaple.eventtracking.ApmUploadFormat;
import com.crazymaple.eventtracking.ApmUploadResponse;
import com.crazymaple.eventtracking.ApmUploadResponseType;
import com.crazymaple.eventtracking.ApmUploader;
import com.crazymaple.eventtracking.apm.BatchUploadRequest;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import com.crazymaple.eventtracking.apm.DiagnosticFileType;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.crazymaple.eventtracking.apm.EventResult;
import com.crazymaple.eventtracking.apm.EventType;
import com.crazymaple.eventtracking.apm.FileUploadConfig;
import com.crazymaple.eventtracking.apm.FileUploadResponse;
import com.crazymaple.eventtracking.apm.FileUploadResult;
import com.crazymaple.eventtracking.apm.IngestStatus;
import com.crazymaple.eventtracking.apm.SamplingRule;
import com.newleaf.app.android.victor.VictorApplication;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gq {
    public final uq a;
    public final cr b;
    public final File c;
    public final Lazy d;
    public final File e;
    public final File f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f2881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2882i;
    public volatile boolean j;
    public volatile boolean k;
    public volatile ClientAPMConfig l;
    public ClientAPMConfig m;
    public iq n;
    public final ConcurrentHashMap o;
    public final LinkedHashSet p;
    public ClientAPMConfig q;
    public final AtomicBoolean r;
    public long s;
    public int t;
    public volatile long u;
    public final er v;
    public ScheduledFuture w;
    public boolean x;
    public ScheduledFuture y;
    public final mr z;

    public gq(VictorApplication victorApplication, uq uqVar) throws NoSuchAlgorithmException {
        uqVar.getClass();
        this.a = uqVar;
        this.b = new cr(victorApplication);
        File noBackupFilesDir = victorApplication.getNoBackupFilesDir();
        String str = uqVar.a;
        str.getClass();
        Lazy lazy = rs.a;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        File file = new File(noBackupFilesDir, "apm-v1/".concat(rs.b(bArrDigest)));
        this.c = file;
        this.d = a.b(new cq(victorApplication, this));
        this.e = new File(file, "config.pb");
        this.f = new File(file, "config-refresh.json");
        this.g = a.b(new cq(this, victorApplication));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zo(1));
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setKeepAliveTime(30L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f2881h = scheduledThreadPoolExecutor;
        this.f2882i = a.b(new dq(this, 0));
        this.n = new iq();
        this.o = new ConcurrentHashMap();
        this.p = new LinkedHashSet();
        this.r = new AtomicBoolean(false);
        this.v = new er(10000L, 300000L);
        Context applicationContext = victorApplication.getApplicationContext();
        applicationContext.getClass();
        this.z = new mr((Application) applicationContext, new dq(this, 1));
    }

    public static String b(String str) {
        int i2;
        int iCharCount = 0;
        int i3 = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt <= 127) {
                i2 = 1;
            } else if (iCodePointAt <= 2047) {
                i2 = 2;
            } else {
                i2 = iCodePointAt <= 65535 ? 3 : 4;
            }
            i3 += i2;
            if (i3 > 256) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return iCharCount == str.length() ? str : str.substring(0, iCharCount);
    }

    public static EventEnvelope h(gq gqVar, String str, String str2, String str3, long j, fr frVar, int i2) throws JSONException {
        if ((i2 & 8) != 0) {
            j = System.currentTimeMillis();
        }
        EventType eventType = EventType.EVENT_TYPE_PERFORMANCE;
        gqVar.getClass();
        str.getClass();
        str3.getClass();
        eventType.getClass();
        frVar.getClass();
        int i3 = frVar.f2788h;
        if (!StringsKt.V(str)) {
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            if (bytes.length <= 256 && j > 0) {
                JSONObject jSONObject = new JSONObject(str3);
                String str4 = frVar.r;
                String str5 = frVar.a;
                if (i3 < 0 || i3 >= 6) {
                    zg0.p("Failed requirement.");
                    return null;
                }
                if (!StringsKt.V(str5)) {
                    byte[] bytes2 = str5.getBytes(charset);
                    bytes2.getClass();
                    if (bytes2.length <= 256) {
                        byte[] bytes3 = str2.getBytes(charset);
                        bytes3.getClass();
                        if (bytes3.length > 128) {
                            zg0.p("Failed requirement.");
                            return null;
                        }
                        if (str4.length() > 0) {
                            jSONObject.put("host_install_id", b(str4));
                        }
                        EventEnvelope eventEnvelopeBuild = EventEnvelope.newBuilder().setEventId(str).setSchemaVersion(1).setAppId(gqVar.a.a).setEventTimeUnixMs(j).setEventType(eventType).setEventName("m_performance_event").setSubEventName(str2).setPropertiesJson(jSONObject.toString()).setAppInstallId(str5).setAppVersion(b(frVar.b)).setAppChannelId(b(frVar.c)).setAppUserId(b(frVar.d)).setAppActivateId(b(frVar.o)).setAdId(b(frVar.p)).setIdentifier(frVar.q).setDeviceId(b(frVar.e)).setDeviceBrand(b(frVar.f)).setDeviceModel(b(frVar.g)).setDeviceNetworkType(i3).setOsType("Android").setOsVersion(b(frVar.f2789i)).setPackageName(b(frVar.j)).setAppLang(b(frVar.k)).setOsTimezoneOffset(b(frVar.l)).build();
                        eventEnvelopeBuild.getClass();
                        return eventEnvelopeBuild;
                    }
                }
                zg0.p("Failed requirement.");
                return null;
            }
        }
        zg0.p("Failed requirement.");
        return null;
    }

    public final int a(List list) {
        if (!this.a.f) {
            return BatchUploadRequest.newBuilder().addAllEvents(list).build().getSerializedSize();
        }
        list.getClass();
        JSONObject jSONObject = new JSONObject();
        List list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(bt.b((EventEnvelope) it.next()));
        }
        String string = jSONObject.put("events", new JSONArray((Collection) arrayList)).toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return bytes.length;
    }

    public final synchronized void c() {
        if (this.j) {
            return;
        }
        this.j = true;
        if (this.b.a) {
            try {
                xz8.G("transport.close");
                Process.myPid();
                SystemClock.elapsedRealtime();
            } catch (Throwable unused) {
            }
        }
        mr mrVar = this.z;
        mrVar.d = true;
        mrVar.c = false;
        mrVar.b.b(mrVar.f);
        this.f2881h.shutdownNow();
    }

    public final boolean d(EventEnvelope eventEnvelope) {
        iq iqVar;
        ClientAPMConfig clientAPMConfig = this.l;
        if (clientAPMConfig == null || !clientAPMConfig.getEnabled()) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.m != clientAPMConfig) {
                    this.n = r32.J(clientAPMConfig);
                    this.m = clientAPMConfig;
                }
                iqVar = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eventEnvelope.getEventType() == EventType.EVENT_TYPE_CRASH || Intrinsics.b(eventEnvelope.getSubEventName(), "crash_report")) {
            return iqVar.b();
        }
        if (Intrinsics.b(eventEnvelope.getSubEventName(), "anr_report")) {
            return iqVar.c;
        }
        if (Intrinsics.b(eventEnvelope.getSubEventName(), "lag_report")) {
            return iqVar.f;
        }
        if (Intrinsics.b(eventEnvelope.getSubEventName(), "app_stability")) {
            return clientAPMConfig.getEnabled();
        }
        return true;
    }

    public final void e(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.v.a((String) it.next());
        }
    }

    public final ApmDiagnosticResult f(String str, String str2) {
        if (this.b.a) {
            try {
                xz8.G("file.skip");
                Process.myPid();
                SystemClock.elapsedRealtime();
                xz8.A(str);
            } catch (Throwable unused) {
            }
        }
        return ApmDiagnosticResult.UNSENT;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0149  */
    public final boolean g(EventEnvelope eventEnvelope) throws NoSuchAlgorithmException {
        Object objM806constructorimpl;
        Boolean bool;
        boolean zBooleanValue = false;
        if (!this.j) {
            if (!Intrinsics.b(eventEnvelope.getAppId(), this.a.a)) {
                zg0.p("Failed requirement.");
                return false;
            }
            if (eventEnvelope.getSerializedSize() <= 1048560) {
                if (!d(eventEnvelope)) {
                    return true;
                }
                ir irVar = k().e;
                synchronized (irVar) {
                    try {
                        irVar.d();
                        String eventId = eventEnvelope.getEventId();
                        eventId.getClass();
                        Lazy lazy = rs.a;
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        byte[] bytes = eventId.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        byte[] bArrDigest = messageDigest.digest(bytes);
                        bArrDigest.getClass();
                        String strB = rs.b(bArrDigest);
                        String eventId2 = eventEnvelope.getEventId();
                        eventId2.getClass();
                        if (!irVar.g(eventId2)) {
                            File file = new File((File) irVar.b, strB.concat(".pb"));
                            File file2 = new File((File) irVar.b, strB.concat(".waiting"));
                            if (!file.exists() && !new File((File) irVar.b, strB.concat(".pb.bak")).exists() && (file2.exists() || new File((File) irVar.b, strB.concat(".waiting.bak")).exists())) {
                                file = file2;
                            }
                            if (file.exists()) {
                                px8 px8Var = Result.Companion;
                                objM806constructorimpl = Result.m806constructorimpl(Boolean.valueOf(Intrinsics.b(EventEnvelope.parseFrom(new AtomicFile(file).readFully()).getEventId(), eventEnvelope.getEventId())));
                                bool = Boolean.FALSE;
                                if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                    objM806constructorimpl = bool;
                                }
                                zBooleanValue = ((Boolean) objM806constructorimpl).booleanValue();
                            } else {
                                if (new File(file.getPath() + ".bak").exists()) {
                                    try {
                                        px8 px8Var2 = Result.Companion;
                                        objM806constructorimpl = Result.m806constructorimpl(Boolean.valueOf(Intrinsics.b(EventEnvelope.parseFrom(new AtomicFile(file).readFully()).getEventId(), eventEnvelope.getEventId())));
                                    } catch (Throwable th) {
                                        px8 px8Var3 = Result.Companion;
                                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                                    }
                                    bool = Boolean.FALSE;
                                    if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                        objM806constructorimpl = bool;
                                    }
                                    zBooleanValue = ((Boolean) objM806constructorimpl).booleanValue();
                                } else {
                                    irVar.c();
                                    byte[] byteArray = eventEnvelope.toByteArray();
                                    if (irVar.s() + ((long) byteArray.length) > ServiceProvider.HTTP_CACHE_DISK_SIZE) {
                                        irVar.e(byteArray.length);
                                    }
                                    if (irVar.s() + ((long) byteArray.length) <= ServiceProvider.HTTP_CACHE_DISK_SIZE) {
                                        irVar.t(file, byteArray);
                                    }
                                }
                            }
                        }
                        zBooleanValue = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (zBooleanValue) {
                    ConcurrentHashMap concurrentHashMap = this.o;
                    String eventId3 = eventEnvelope.getEventId();
                    eventId3.getClass();
                    Lazy lazy2 = rs.a;
                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                    byte[] bytes2 = eventId3.getBytes(Charsets.UTF_8);
                    bytes2.getClass();
                    byte[] bArrDigest2 = messageDigest2.digest(bytes2);
                    bArrDigest2.getClass();
                    concurrentHashMap.put(rs.b(bArrDigest2), Boolean.TRUE);
                }
                if (this.b.a) {
                    try {
                        xz8.G("event.persist");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        String eventId4 = eventEnvelope.getEventId();
                        eventId4.getClass();
                        xz8.A(eventId4);
                        String subEventName = eventEnvelope.getSubEventName();
                        subEventName.getClass();
                        xz8.A(subEventName);
                    } catch (Throwable unused) {
                    }
                }
                if (zBooleanValue && this.k) {
                    try {
                        px8 px8Var4 = Result.Companion;
                        this.f2881h.execute(new ae(7, eventEnvelope, this));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th3) {
                        px8 px8Var5 = Result.Companion;
                        js1.u(th3);
                    }
                }
                return zBooleanValue;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0429 A[PHI: r4
      0x0429: PHI (r4v13 ??) = (r4v7 ??), (r4v9 ??) binds: [B:149:0x0427, B:157:0x0443] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:156:0x0441  */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x03a8, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.b(r0.getConfigVersion(), r4) != false) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.qq i() throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq.i():qq");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f8  */
    public final void j() {
        long jLongValue;
        if (this.j) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.a.g == xj6.e;
        Set setV = v();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setV) {
            if (jElapsedRealtime >= this.v.b(this.u, (String) obj)) {
                arrayList.add(obj);
            }
        }
        Set setT0 = CollectionsKt.t0(arrayList);
        if (setT0.isEmpty()) {
            return;
        }
        try {
            k().e.n(this.a.g);
            ArrayList arrayListJ = k().e.j(this.a.a, setT0, z);
            ArrayList arrayList2 = new ArrayList(dd1.o(arrayListJ, 10));
            int size = arrayListJ.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayListJ.get(i2);
                i2++;
                String eventId = ((EventEnvelope) obj2).getEventId();
                eventId.getClass();
                Lazy lazy = rs.a;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = eventId.getBytes(Charsets.UTF_8);
                bytes.getClass();
                byte[] bArrDigest = messageDigest.digest(bytes);
                bArrDigest.getClass();
                arrayList2.add(rs.b(bArrDigest));
            }
            e(CollectionsKt.S(dg9.d(setT0, CollectionsKt.t0(arrayList2)), k().e.k(z)));
            if (arrayListJ.isEmpty()) {
                return;
            }
            u(arrayListJ);
            ClientAPMConfig clientAPMConfig = this.l;
            if (clientAPMConfig != null) {
                long reportIntervalSeconds = ((long) clientAPMConfig.getReportIntervalSeconds()) & 4294967295L;
                Long lValueOf = Long.valueOf(reportIntervalSeconds);
                if (reportIntervalSeconds <= 0) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 10;
                }
            } else {
                jLongValue = 10;
            }
            this.u = (jLongValue * 1000) + SystemClock.elapsedRealtime();
        } catch (Throwable th) {
            if (this.b.a) {
                try {
                    xz8.G("event.queue.failed");
                    Process.myPid();
                    SystemClock.elapsedRealtime();
                } catch (Throwable unused) {
                }
            }
            e(setT0);
            try {
                px8 px8Var = Result.Companion;
                this.a.f4310h.invoke("", 0, "UPLOAD_" + th.getClass().getSimpleName());
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var2 = Result.Companion;
                js1.u(th2);
            }
        }
    }

    public final c k() {
        return (c) this.d.getValue();
    }

    public final void l(ClientAPMConfig clientAPMConfig, String str) {
        cr crVar = this.b;
        boolean z = crVar.a;
        if (z) {
            if (z) {
                try {
                    xz8.G("config.snapshot");
                    Process.myPid();
                    SystemClock.elapsedRealtime();
                    String configVersion = clientAPMConfig.getConfigVersion();
                    configVersion.getClass();
                    xz8.A(configVersion);
                    clientAPMConfig.getEnabled();
                    clientAPMConfig.getReportIntervalSeconds();
                    clientAPMConfig.getMaxBatchEvents();
                    r32.J(clientAPMConfig);
                    r32.J(clientAPMConfig);
                    clientAPMConfig.getFileUpload().getEnabled();
                    clientAPMConfig.getFileUpload().getMaxFileBytes();
                    clientAPMConfig.getSamplingRulesCount();
                    if (clientAPMConfig.getStabilityConfig().hasDupStackLimit24H()) {
                        jg8.d(clientAPMConfig.getStabilityConfig().getDupStackLimit24H(), 0, 100);
                    }
                    if (clientAPMConfig.getStabilityConfig().hasDailyReportLimit()) {
                        jg8.d(clientAPMConfig.getStabilityConfig().getDailyReportLimit(), 0, 1000);
                    }
                } catch (Throwable unused) {
                }
            }
            List<SamplingRule> samplingRulesList = clientAPMConfig.getSamplingRulesList();
            samplingRulesList.getClass();
            for (SamplingRule samplingRule : samplingRulesList) {
                if (crVar.a) {
                    try {
                        xz8.G("config.sampling");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        samplingRule.getEventTypeValue();
                        String eventName = samplingRule.getEventName();
                        eventName.getClass();
                        xz8.A(eventName);
                        String subEventName = samplingRule.getSubEventName();
                        subEventName.getClass();
                        xz8.A(subEventName);
                        samplingRule.getSampleRatePpm();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    public final void m(long j) throws IOException {
        this.s = SystemClock.elapsedRealtime() + j;
        JSONObject jSONObject = new JSONObject();
        ClientAPMConfig clientAPMConfig = this.q;
        String configVersion = clientAPMConfig != null ? clientAPMConfig.getConfigVersion() : null;
        if (configVersion == null) {
            configVersion = "";
        }
        String string = jSONObject.put("version", configVersion).put("fetched_at_ms", System.currentTimeMillis()).put("delay_ms", j).toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        File file = this.f;
        file.getClass();
        bytes.getClass();
        AtomicFile atomicFile = new AtomicFile(file);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    public final void n() {
        ScheduledFuture scheduledFuture = this.y;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.y = null;
        if (this.x && !this.j && this.z.c) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f2881h;
            bq bqVar = new bq(this, 1);
            long jElapsedRealtime = this.s - SystemClock.elapsedRealtime();
            if (jElapsedRealtime < 0) {
                jElapsedRealtime = 0;
            }
            this.y = scheduledThreadPoolExecutor.schedule(bqVar, jElapsedRealtime, TimeUnit.MILLISECONDS);
        }
    }

    public final void o() {
        Long lValueOf;
        long jLongValue;
        if (this.j) {
            return;
        }
        ScheduledFuture scheduledFuture = this.w;
        int i2 = 0;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Set setV = v();
            er erVar = this.v;
            erVar.getClass();
            setV.getClass();
            erVar.c.keySet().retainAll(setV);
            Iterator it = setV.iterator();
            ScheduledFuture<?> scheduledFutureSchedule = null;
            if (it.hasNext()) {
                lValueOf = Long.valueOf(this.v.b(this.u, (String) it.next()));
                while (it.hasNext()) {
                    Long lValueOf2 = Long.valueOf(this.v.b(this.u, (String) it.next()));
                    if (lValueOf.compareTo(lValueOf2) > 0) {
                        lValueOf = lValueOf2;
                    }
                }
            } else {
                lValueOf = null;
            }
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue() - jElapsedRealtime;
                if (jLongValue < 1000) {
                    jLongValue = 1000;
                }
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            if (jLongValue != Long.MAX_VALUE) {
                scheduledFutureSchedule = this.f2881h.schedule(new bq(this, 4), jLongValue, TimeUnit.MILLISECONDS);
            }
            this.w = scheduledFutureSchedule;
        } catch (Throwable th) {
            try {
                px8 px8Var = Result.Companion;
                this.a.f4310h.invoke("", 0, "QUEUE_" + th.getClass().getSimpleName());
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var2 = Result.Companion;
                js1.u(th2);
            }
            if (this.j) {
                return;
            }
            this.w = this.f2881h.schedule(new bq(this, i2), 60L, TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    public final void p(ArrayList arrayList) throws ApmBatchRequestRejectedException {
        ApmUploadFormat apmUploadFormat;
        Object status;
        Pair pair;
        EventResult eventResultL;
        Integer code;
        jr jrVar = (jr) this.f2882i.getValue();
        String str = "TRACKING_RESPONSE_MISSING";
        uq uqVar = jrVar.a;
        cr crVar = jrVar.b;
        if (arrayList.isEmpty()) {
            zg0.p("Failed requirement.");
            return;
        }
        jrVar.e = do3.d();
        SystemClock.elapsedRealtime();
        if (crVar.a) {
            try {
                xz8.G("event.upload.begin");
                Process.myPid();
                SystemClock.elapsedRealtime();
                arrayList.size();
                boolean z = uqVar.f;
            } catch (Throwable unused) {
            }
        }
        if (crVar.a) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                EventEnvelope eventEnvelope = (EventEnvelope) obj;
                if (crVar.a) {
                    xz8.G("event.upload.item");
                    Process.myPid();
                    SystemClock.elapsedRealtime();
                    String eventId = eventEnvelope.getEventId();
                    eventId.getClass();
                    xz8.A(eventId);
                    String subEventName = eventEnvelope.getSubEventName();
                    subEventName.getClass();
                    xz8.A(subEventName);
                }
            }
        }
        br brVar = (br) uqVar.c.invoke();
        ApmUploader apmUploaderBuild = jrVar.d;
        if (apmUploaderBuild == null) {
            ApmUploader.Builder apmSecret = new ApmUploader.Builder().setEndpoint(uqVar.b).setAppId(uqVar.a).setApmKeyId(brVar.a).setApmSecret(brVar.b);
            if (uqVar.f) {
                apmUploadFormat = ApmUploadFormat.JSON;
            } else {
                apmUploadFormat = ApmUploadFormat.PB;
            }
            apmUploaderBuild = apmSecret.setApmUploadFormat(apmUploadFormat).setHeadersProvider(new zc(jrVar, 12)).setRetryCount(0).setLoggingEnabled(false).build();
            jrVar.d = apmUploaderBuild;
            jrVar.c = brVar;
        } else {
            br brVar2 = jrVar.c;
            if (Intrinsics.b(brVar2 != null ? brVar2.a : null, brVar.a)) {
                br brVar3 = jrVar.c;
                if (!Intrinsics.b(brVar3 != null ? brVar3.b : null, brVar.b)) {
                    ApmUploader.Builder apmSecret2 = new ApmUploader.Builder().setEndpoint(uqVar.b).setAppId(uqVar.a).setApmKeyId(brVar.a).setApmSecret(brVar.b);
                    if (uqVar.f) {
                        apmUploadFormat = ApmUploadFormat.JSON;
                    } else {
                        apmUploadFormat = ApmUploadFormat.PB;
                    }
                    apmUploaderBuild = apmSecret2.setApmUploadFormat(apmUploadFormat).setHeadersProvider(new zc(jrVar, 12)).setRetryCount(0).setLoggingEnabled(false).build();
                    jrVar.d = apmUploaderBuild;
                    jrVar.c = brVar;
                }
            } else {
                ApmUploader.Builder apmSecret3 = new ApmUploader.Builder().setEndpoint(uqVar.b).setAppId(uqVar.a).setApmKeyId(brVar.a).setApmSecret(brVar.b);
                if (uqVar.f) {
                    apmUploadFormat = ApmUploadFormat.JSON;
                } else {
                    apmUploadFormat = ApmUploadFormat.PB;
                }
                apmUploaderBuild = apmSecret3.setApmUploadFormat(apmUploadFormat).setHeadersProvider(new zc(jrVar, 12)).setRetryCount(0).setLoggingEnabled(false).build();
                jrVar.d = apmUploaderBuild;
                jrVar.c = brVar;
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            String string = bt.b((EventEnvelope) obj2).toString();
            string.getClass();
            arrayList2.add(string);
        }
        ApmUploadResponse apmUploadResponseUploadJson = apmUploaderBuild.uploadJson(arrayList2);
        Integer httpCode = apmUploadResponseUploadJson.getHttpCode();
        int iIntValue = httpCode != null ? httpCode.intValue() : 0;
        if (!apmUploadResponseUploadJson.isSuccessful() || 200 > iIntValue || iIntValue >= 300 || (code = apmUploadResponseUploadJson.getCode()) == null || code.intValue() != 0) {
            str = "TRACKING_REQUEST_FAILED";
        } else if ((apmUploadResponseUploadJson.getType() != ApmUploadResponseType.SINGLE || apmUploadResponseUploadJson.getSingleData() != null) && (apmUploadResponseUploadJson.getType() != ApmUploadResponseType.BATCH || apmUploadResponseUploadJson.getBatchData() != null)) {
            str = "";
        }
        String str2 = str;
        try {
            px8 px8Var = Result.Companion;
            uqVar.f4310h.invoke(jrVar.e, Integer.valueOf(iIntValue), str2);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        List listA = qs.a(apmUploadResponseUploadJson);
        if (crVar.a) {
            try {
                xz8.G("event.upload.response");
                Process.myPid();
                SystemClock.elapsedRealtime();
                apmUploadResponseUploadJson.getCode();
                Objects.toString(apmUploadResponseUploadJson.getType());
                listA.size();
                SystemClock.elapsedRealtime();
            } catch (Throwable unused2) {
            }
        }
        if (iIntValue == 400 && listA.isEmpty()) {
            throw new ApmBatchRequestRejectedException();
        }
        if (str2.length() != 0 && listA.isEmpty()) {
            zg0.u(str2);
            return;
        }
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayList, 10));
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList.get(i4);
            i4++;
            arrayList3.add(((EventEnvelope) obj3).getEventId());
        }
        Set setT0 = CollectionsKt.t0(arrayList3);
        List list = listA;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list) {
            EventResult eventResult = (EventResult) obj4;
            if (setT0.contains(eventResult.getEventId())) {
                String errorCode = eventResult.getErrorCode();
                errorCode.getClass();
                if (errorCode.length() > 0) {
                    arrayList4.add(obj4);
                }
            }
        }
        int size4 = arrayList4.size();
        int i5 = 0;
        while (i5 < size4) {
            int i6 = i5 + 1;
            EventResult eventResult2 = (EventResult) arrayList4.get(i5);
            try {
                px8 px8Var3 = Result.Companion;
                u44 u44Var = uqVar.f4310h;
                String str3 = jrVar.e;
                Integer numValueOf = Integer.valueOf(iIntValue);
                String errorCode2 = eventResult2.getErrorCode();
                errorCode2.getClass();
                u44Var.invoke(str3, numValueOf, errorCode2);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                js1.u(th2);
            }
            i5 = i6;
        }
        ArrayList arrayList5 = new ArrayList(dd1.o(arrayList, 10));
        int size5 = arrayList.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj5 = arrayList.get(i7);
            i7++;
            arrayList5.add(((EventEnvelope) obj5).getEventId());
        }
        Map mapA = kc4.a(new fq(arrayList5));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapA.entrySet()) {
            if (((Number) entry.getValue()).intValue() == 1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj6 : list) {
            String eventId2 = ((EventResult) obj6).getEventId();
            Object arrayList6 = linkedHashMap2.get(eventId2);
            if (arrayList6 == null) {
                arrayList6 = new ArrayList();
                linkedHashMap2.put(eventId2, arrayList6);
            }
            ((List) arrayList6).add(obj6);
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str4 = (String) entry2.getKey();
            EventResult eventResult3 = (EventResult) CollectionsKt.f0((List) entry2.getValue());
            if (setKeySet.contains(str4) && eventResult3 != null && (xj6.d.a(eventResult3) || eventResult3.getStatus() == IngestStatus.INGEST_STATUS_VALIDATED)) {
                ir irVar = k().e;
                synchronized (irVar) {
                    String eventId3 = eventResult3.getEventId();
                    eventId3.getClass();
                    synchronized (irVar) {
                        irVar.d();
                        eventResultL = irVar.l(l8c.p(eventId3));
                        if (eventResultL == null || !Intrinsics.b(eventResultL.getEventId(), eventId3)) {
                            eventResultL = null;
                        }
                    }
                }
                if (!Intrinsics.b(eventResultL, eventResult3)) {
                    File file = (File) irVar.b;
                    String eventId4 = eventResult3.getEventId();
                    eventId4.getClass();
                    File file2 = new File(file, l8c.p(eventId4).concat(".receipt"));
                    byte[] byteArray = eventResult3.toByteArray();
                    byteArray.getClass();
                    irVar.t(file2, byteArray);
                    LinkedHashMap linkedHashMap3 = (LinkedHashMap) irVar.e;
                    String eventId5 = eventResult3.getEventId();
                    eventId5.getClass();
                    linkedHashMap3.put(l8c.p(eventId5), eventResult3);
                }
            }
        }
        ArrayList arrayList7 = new ArrayList(dd1.o(arrayList, 10));
        int size6 = arrayList.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj7 = arrayList.get(i8);
            i8++;
            arrayList7.add(((EventEnvelope) obj7).getEventId());
        }
        Set<String> setY = l55.y(arrayList7, listA, this.a.g);
        int size7 = arrayList.size();
        int i9 = 0;
        while (i9 < size7) {
            Object obj8 = arrayList.get(i9);
            i9++;
            EventEnvelope eventEnvelope2 = (EventEnvelope) obj8;
            if (this.b.a) {
                try {
                    xz8.G("event.receipt");
                    Process.myPid();
                    SystemClock.elapsedRealtime();
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj9 : listA) {
                        if (Intrinsics.b(((EventResult) obj9).getEventId(), eventEnvelope2.getEventId())) {
                            arrayList8.add(obj9);
                        }
                    }
                    EventResult eventResult4 = (EventResult) CollectionsKt.f0(arrayList8);
                    String eventId6 = eventEnvelope2.getEventId();
                    eventId6.getClass();
                    xz8.A(eventId6);
                    String subEventName2 = eventEnvelope2.getSubEventName();
                    subEventName2.getClass();
                    xz8.A(subEventName2);
                    arrayList8.size();
                    if (eventResult4 == null || (status = eventResult4.getStatus()) == null) {
                        status = "MISSING_OR_DUPLICATE";
                    }
                    status.toString();
                    String errorCode3 = eventResult4 != null ? eventResult4.getErrorCode() : null;
                    if (errorCode3 == null) {
                        errorCode3 = "";
                    }
                    xz8.A(errorCode3);
                    setY.contains(eventEnvelope2.getEventId());
                } catch (Throwable unused3) {
                }
            }
            if (this.b.a && setKeySet.contains(eventEnvelope2.getEventId())) {
                Iterator it = listA.iterator();
                Object obj10 = null;
                boolean z2 = false;
                while (true) {
                    if (!it.hasNext()) {
                        if (z2) {
                            break;
                        } else {
                            break;
                        }
                    } else {
                        Object next = it.next();
                        if (Intrinsics.b(((EventResult) next).getEventId(), eventEnvelope2.getEventId())) {
                            if (!z2) {
                                z2 = true;
                                obj10 = next;
                            }
                        }
                    }
                    obj10 = null;
                    break;
                }
                EventResult eventResult5 = (EventResult) obj10;
                IngestStatus status2 = eventResult5 != null ? eventResult5.getStatus() : null;
                int i10 = status2 == null ? -1 : eq.$EnumSwitchMapping$0[status2.ordinal()];
                if (i10 == 1) {
                    pair = new Pair("success", "事件上报成功，服务端已接收");
                } else if (i10 != 2) {
                    pair = i10 != 3 ? null : new Pair("validated", "事件仅通过校验，未确认接收；本地保留不重发");
                } else {
                    pair = new Pair("rejected", "事件被服务端拒绝，结束重试");
                }
                if (pair != null) {
                    cr crVar2 = this.b;
                    String str5 = "event.upload." + ((String) pair.getFirst());
                    if (crVar2.a) {
                        try {
                            xz8.G(str5);
                            Process.myPid();
                            SystemClock.elapsedRealtime();
                            String eventId7 = eventEnvelope2.getEventId();
                            eventId7.getClass();
                            xz8.A(eventId7);
                            String subEventName3 = eventEnvelope2.getSubEventName();
                            subEventName3.getClass();
                            xz8.A(subEventName3);
                            Objects.toString(eventResult5 != null ? eventResult5.getStatus() : null);
                            String errorCode4 = eventResult5 != null ? eventResult5.getErrorCode() : null;
                            if (errorCode4 == null) {
                                errorCode4 = "";
                            }
                            xz8.A(errorCode4);
                        } catch (Throwable unused4) {
                        }
                    }
                }
            }
        }
        for (String str6 : setY) {
            ir irVar2 = k().e;
            synchronized (irVar2) {
                str6.getClass();
                irVar2.a(l8c.p(str6));
            }
            if (this.b.a) {
                xz8.G("event.acknowledged");
                Process.myPid();
                SystemClock.elapsedRealtime();
                xz8.A(str6);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v21, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.util.ArrayList] */
    public final boolean q(EventEnvelope eventEnvelope) throws NoSuchAlgorithmException {
        Object obj;
        ?? arrayList;
        eventEnvelope.getClass();
        if (d(eventEnvelope)) {
            if (oz.Q(new String[]{"app_stability", "anr_report", "crash_report"}).contains(eventEnvelope.getSubEventName()) || eventEnvelope.getEventType() == EventType.EVENT_TYPE_CRASH || eventEnvelope.getEventType() == EventType.EVENT_TYPE_ERROR) {
                return true;
            }
            ClientAPMConfig clientAPMConfig = this.l;
            try {
                if (clientAPMConfig != null) {
                    if (clientAPMConfig.getEnabled()) {
                        List<SamplingRule> samplingRulesList = clientAPMConfig.getSamplingRulesList();
                        samplingRulesList.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : samplingRulesList) {
                            SamplingRule samplingRule = (SamplingRule) obj2;
                            if (samplingRule.getEventTypeValue() == eventEnvelope.getEventTypeValue()) {
                                String eventName = samplingRule.getEventName();
                                eventName.getClass();
                                if (eventName.length() == 0 || Intrinsics.b(samplingRule.getEventName(), eventEnvelope.getEventName())) {
                                    String subEventName = samplingRule.getSubEventName();
                                    subEventName.getClass();
                                    if (subEventName.length() != 0) {
                                        String eventName2 = samplingRule.getEventName();
                                        eventName2.getClass();
                                        if (eventName2.length() <= 0 || !Intrinsics.b(samplingRule.getSubEventName(), eventEnvelope.getSubEventName())) {
                                        }
                                    }
                                    arrayList2.add(obj2);
                                }
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                SamplingRule samplingRule2 = (SamplingRule) next;
                                String eventName3 = samplingRule2.getEventName();
                                eventName3.getClass();
                                int i2 = (eventName3.length() == 0 ? 1 : 0) ^ 1;
                                String subEventName2 = samplingRule2.getSubEventName();
                                subEventName2.getClass();
                                int i3 = i2 + ((subEventName2.length() == 0 ? 1 : 0) ^ 1);
                                do {
                                    Object next2 = it.next();
                                    SamplingRule samplingRule3 = (SamplingRule) next2;
                                    String eventName4 = samplingRule3.getEventName();
                                    eventName4.getClass();
                                    int i4 = (eventName4.length() == 0 ? 1 : 0) ^ 1;
                                    String subEventName3 = samplingRule3.getSubEventName();
                                    subEventName3.getClass();
                                    int i5 = i4 + ((subEventName3.length() == 0 ? 1 : 0) ^ 1);
                                    if (i3 < i5) {
                                        next = next2;
                                        i3 = i5;
                                    }
                                } while (it.hasNext());
                            }
                            obj = next;
                        } else {
                            obj = null;
                        }
                        SamplingRule samplingRule4 = (SamplingRule) obj;
                        int iD = samplingRule4 != null ? jg8.d(samplingRule4.getSampleRatePpm(), 0, 1000000) : 0;
                        String str = clientAPMConfig.getSamplingSalt() + (char) 0 + eventEnvelope.getAppInstallId() + (char) 0 + eventEnvelope.getEventId();
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        byte[] bytes = str.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        byte[] bArrDigest = messageDigest.digest(bytes);
                        bArrDigest.getClass();
                        if (4 >= bArrDigest.length) {
                            int length = bArrDigest.length;
                            if (length == 0) {
                                arrayList = EmptyList.INSTANCE;
                            } else if (length != 1) {
                                arrayList = new ArrayList(bArrDigest.length);
                                for (byte b : bArrDigest) {
                                    arrayList.add(Byte.valueOf(b));
                                }
                            } else {
                                arrayList = kotlin.collections.a.b(Byte.valueOf(bArrDigest[0]));
                            }
                        } else {
                            arrayList = new ArrayList(4);
                            int i6 = 0;
                            for (byte b2 : bArrDigest) {
                                arrayList.add(Byte.valueOf(b2));
                                i6++;
                                if (i6 == 4) {
                                    break;
                                }
                            }
                        }
                        Iterator it2 = ((Iterable) arrayList).iterator();
                        long jByteValue = 0;
                        while (it2.hasNext()) {
                            jByteValue = (jByteValue << 8) | (((long) ((Number) it2.next()).byteValue()) & 255);
                        }
                        boolean z = jByteValue % 1000000 < ((long) iD);
                        if (this.b.a) {
                            try {
                                xz8.G("sampling.result");
                                Process.myPid();
                                SystemClock.elapsedRealtime();
                                String eventId = eventEnvelope.getEventId();
                                eventId.getClass();
                                xz8.A(eventId);
                                String subEventName4 = eventEnvelope.getSubEventName();
                                subEventName4.getClass();
                                xz8.A(subEventName4);
                            } catch (Throwable unused) {
                            }
                        }
                        return z;
                    }
                    if (this.b.a) {
                        xz8.G("sampling.skip");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        String eventId2 = eventEnvelope.getEventId();
                        eventId2.getClass();
                        xz8.A(eventId2);
                    }
                } else if (this.b.a) {
                    xz8.G("sampling.skip");
                    Process.myPid();
                    SystemClock.elapsedRealtime();
                    String eventId3 = eventEnvelope.getEventId();
                    eventId3.getClass();
                    xz8.A(eventId3);
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    public final void r() {
        if (!this.k || this.j) {
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            this.f2881h.execute(new bq(this, 2));
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final boolean s(sr srVar) {
        Object objH;
        Pair pair;
        int iB = srVar.b();
        boolean z = false;
        if (200 <= iB && iB < 300) {
            z = true;
        }
        uq uqVar = this.a;
        if (z) {
            pair = new Pair("", 0L);
        } else {
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(bt.a(srVar.a(), uqVar.f));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Pair pair2 = new Pair("INVALID_RESPONSE", 0L);
            if (Result.m812isFailureimpl(objH)) {
                objH = pair2;
            }
            pair = (Pair) objH;
        }
        if (Intrinsics.b(pair.getFirst(), "SIGNATURE_EXPIRED") && ((Number) pair.getSecond()).longValue() > 0) {
            ((rr) this.g.getValue()).c(((Number) pair.getSecond()).longValue() - (System.currentTimeMillis() / 1000));
        }
        try {
            px8 px8Var3 = Result.Companion;
            uqVar.f4310h.invoke(srVar.c(), Integer.valueOf(srVar.b()), pair.getFirst());
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th2) {
            px8 px8Var4 = Result.Companion;
            js1.u(th2);
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:147:0x02f1  */
    public final ApmDiagnosticResult t(File file, String str, String str2) throws IOException {
        ClientAPMConfig clientAPMConfig;
        FileUploadConfig fileUpload;
        Object objH;
        int iIntValue;
        FileUploadResponse from;
        DiagnosticFileType diagnosticFileType;
        boolean z;
        Object objH2;
        if (!this.j && (clientAPMConfig = this.l) != null) {
            if (clientAPMConfig.getEnabled()) {
                ClientAPMConfig clientAPMConfig2 = this.l;
                if (clientAPMConfig2 == null || (fileUpload = clientAPMConfig2.getFileUpload()) == null) {
                    return f(str, "没有可用文件上传配置");
                }
                if (!fileUpload.getEnabled()) {
                    return f(str, "远端文件上传开关关闭");
                }
                if (!fileUpload.getCompressionTypesList().contains("zip")) {
                    return f(str, "远端未允许 ZIP 格式");
                }
                String uploadPath = fileUpload.getUploadPath();
                uploadPath.getClass();
                if (uploadPath.length() > 0 && !Intrinsics.b(fileUpload.getUploadPath(), "/v1/files/upload")) {
                    return f(str, "远端上传路径不符合协议");
                }
                long maxFileBytes = fileUpload.getMaxFileBytes();
                Long lValueOf = Long.valueOf(maxFileBytes);
                if (maxFileBytes == 0) {
                    lValueOf = null;
                }
                long jE = jg8.e(lValueOf != null ? lValueOf.longValue() : PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED, 0L, PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED);
                long length = file.length();
                if (1 > length || length > jE) {
                    return f(str, "文件为空或超出上传大小限制");
                }
                int length2 = str.length();
                if (1 <= length2 && length2 < 257) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= str.length()) {
                            if (!oz.Q(new String[]{"stacktrace", "minidump", "diagnostic"}).contains(str2)) {
                                zg0.p("Failed requirement.");
                                return null;
                            }
                            byte[] bArrD = tm3.d(file);
                            if (bArrD.length > jE || bArrD.length < 4 || bArrD[0] != 80 || bArrD[1] != 75) {
                                return f(str, "文件大小或 ZIP 文件头校验失败");
                            }
                            if (this.b.a) {
                                try {
                                    xz8.G("file.upload.begin");
                                    Process.myPid();
                                    SystemClock.elapsedRealtime();
                                    xz8.A(str);
                                } catch (Throwable unused) {
                                }
                            }
                            try {
                                sr srVarA = ((rr) this.g.getValue()).a("/v1/files/upload", "application/zip", b.h(new Pair("x-apm-event-id", str), new Pair("x-apm-file-type", str2)), bArrD);
                                if (!s(srVarA)) {
                                    if (this.b.a) {
                                        try {
                                            xz8.G("file.upload.failed");
                                            Process.myPid();
                                            SystemClock.elapsedRealtime();
                                            xz8.A(str);
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    try {
                                        px8 px8Var = Result.Companion;
                                        objH2 = Result.m806constructorimpl((String) bt.a(srVarA.a(), this.a.f).getFirst());
                                    } catch (Throwable th) {
                                        px8 px8Var2 = Result.Companion;
                                        objH2 = y02.h(th);
                                    }
                                    String str3 = (String) (Result.m812isFailureimpl(objH2) ? "" : objH2);
                                    if (srVarA.b() == 401 || Intrinsics.b(str3, "INVALID_CLIENT_HEADER")) {
                                        return ApmDiagnosticResult.UNSENT;
                                    }
                                    int iB = srVarA.b();
                                    if (iB == 400 || iB == 413 || iB == 415) {
                                        return ApmDiagnosticResult.REJECTED;
                                    }
                                    return (iB == 429 || iB == 503) ? ApmDiagnosticResult.BUSY : ApmDiagnosticResult.FAILED;
                                }
                                byte[] bArrA = srVarA.a();
                                if (this.a.f) {
                                    JSONObject jSONObject = new JSONObject(new String(bArrA, Charsets.UTF_8));
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONObjectOptJSONObject = new JSONObject();
                                    }
                                    JSONObject jSONObject2 = jSONObjectOptJSONObject;
                                    bt.c(jSONObject2, "file_id", "event_id", "file_type", "size_bytes", "uploaded_at_unix_ms");
                                    Object objOpt = jSONObject2.opt("fileType");
                                    if (objOpt instanceof Number) {
                                        iIntValue = ((Number) objOpt).intValue();
                                    } else {
                                        try {
                                            px8 px8Var3 = Result.Companion;
                                            String string = objOpt != null ? objOpt.toString() : null;
                                            objH = Result.m806constructorimpl(Integer.valueOf(DiagnosticFileType.valueOf(string == null ? "" : string).getNumber()));
                                        } catch (Throwable th2) {
                                            px8 px8Var4 = Result.Companion;
                                            objH = y02.h(th2);
                                        }
                                        if (Result.m812isFailureimpl(objH)) {
                                            objH = 0;
                                        }
                                        iIntValue = ((Number) objH).intValue();
                                    }
                                    FileUploadResponse fileUploadResponseBuild = FileUploadResponse.newBuilder().setCode(jSONObject.optInt("code", -1)).setData(FileUploadResult.newBuilder().setFileId(jSONObject2.optString("fileId")).setEventId(jSONObject2.optString("eventId")).setSizeBytes(jSONObject2.optLong("sizeBytes")).setFileTypeValue(iIntValue).setUploadedAtUnixMs(jSONObject2.optLong("uploadedAtUnixMs")).setSha256(jSONObject2.optString("sha256"))).build();
                                    fileUploadResponseBuild.getClass();
                                    from = fileUploadResponseBuild;
                                } else {
                                    from = FileUploadResponse.parseFrom(bArrA);
                                    from.getClass();
                                }
                                if (str2.equals("stacktrace")) {
                                    diagnosticFileType = DiagnosticFileType.DIAGNOSTIC_FILE_TYPE_STACKTRACE;
                                } else {
                                    diagnosticFileType = str2.equals("minidump") ? DiagnosticFileType.DIAGNOSTIC_FILE_TYPE_MINIDUMP : DiagnosticFileType.DIAGNOSTIC_FILE_TYPE_DIAGNOSTIC;
                                }
                                if (from.getCode() == 0) {
                                    String fileId = from.getData().getFileId();
                                    fileId.getClass();
                                    if (!StringsKt.V(fileId) && Intrinsics.b(from.getData().getEventId(), str) && from.getData().getFileType() == diagnosticFileType && from.getData().getSizeBytes() == bArrD.length) {
                                        String sha256 = from.getData().getSha256();
                                        Lazy lazy = rs.a;
                                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrD);
                                        bArrDigest.getClass();
                                        z = d.q(sha256, rs.b(bArrDigest), true);
                                    }
                                }
                                if (this.b.a) {
                                    try {
                                        xz8.G("file.receipt");
                                        Process.myPid();
                                        SystemClock.elapsedRealtime();
                                        xz8.A(str);
                                        String fileId2 = from.getData().getFileId();
                                        fileId2.getClass();
                                        xz8.A(fileId2);
                                        from.getCode();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (z && this.b.a) {
                                    try {
                                        xz8.G("file.upload.success");
                                        Process.myPid();
                                        SystemClock.elapsedRealtime();
                                        xz8.A(str);
                                        String fileId3 = from.getData().getFileId();
                                        fileId3.getClass();
                                        xz8.A(fileId3);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                return z ? ApmDiagnosticResult.CONFIRMED : ApmDiagnosticResult.FAILED;
                            } catch (ApmRequestDeadlineException unused5) {
                                return ApmDiagnosticResult.FAILED;
                            }
                        }
                        char cCharAt = str.charAt(i2);
                        if ('!' > cCharAt || cCharAt >= 127) {
                            break;
                        }
                        i2++;
                    }
                }
                zg0.p("Failed requirement.");
                return null;
            }
        }
        return f(str, "传输通道关闭或本次配置未启用");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fa  */
    public final void u(ArrayList arrayList) throws NoSuchAlgorithmException {
        String str;
        int iIntValue;
        long jLongValue;
        cp cpVar = xj6.e;
        if (this.j) {
            return;
        }
        k().e.n(this.a.g);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (hashSet.add(((EventEnvelope) obj).getEventId())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            if (d((EventEnvelope) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i4 = 0;
        while (true) {
            str = "SHA-256";
            if (i4 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i4);
            i4++;
            EventEnvelope eventEnvelope = (EventEnvelope) obj3;
            LinkedHashSet linkedHashSet = this.p;
            String eventId = eventEnvelope.getEventId();
            eventId.getClass();
            Lazy lazy = rs.a;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = eventId.getBytes(Charsets.UTF_8);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            bArrDigest.getClass();
            if (!linkedHashSet.contains(rs.b(bArrDigest))) {
                ir irVar = k().e;
                String eventId2 = eventEnvelope.getEventId();
                eventId2.getClass();
                if (irVar.r(eventId2, this.a.g == cpVar)) {
                    arrayList4.add(obj3);
                }
            }
        }
        ClientAPMConfig clientAPMConfig = this.l;
        if (clientAPMConfig != null) {
            int maxBatchEvents = clientAPMConfig.getMaxBatchEvents();
            Integer numValueOf = Integer.valueOf(maxBatchEvents);
            if (maxBatchEvents <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 200;
            }
        } else {
            iIntValue = 200;
        }
        int iD = jg8.d(iIntValue, 1, 200);
        ClientAPMConfig clientAPMConfig2 = this.l;
        if (clientAPMConfig2 != null) {
            long maxBatchBytes = clientAPMConfig2.getMaxBatchBytes();
            Long lValueOf = maxBatchBytes > 0 ? Long.valueOf(maxBatchBytes) : null;
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
        } else {
            jLongValue = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        int iE = (int) jg8.e(jLongValue, 1L, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList4.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj4 = arrayList4.get(i5);
            i5++;
            EventEnvelope eventEnvelope2 = (EventEnvelope) obj4;
            if (!this.j && !Thread.currentThread().isInterrupted()) {
                if (!arrayList5.isEmpty() && (arrayList5.size() == iD || a(CollectionsKt.c0(arrayList5, eventEnvelope2)) > iE)) {
                    break;
                }
                if (a(kotlin.collections.a.b(eventEnvelope2)) <= iE) {
                    arrayList5.add(eventEnvelope2);
                } else {
                    String eventId3 = eventEnvelope2.getEventId();
                    eventId3.getClass();
                    Lazy lazy2 = rs.a;
                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                    byte[] bytes2 = eventId3.getBytes(Charsets.UTF_8);
                    bytes2.getClass();
                    byte[] bArrDigest2 = messageDigest2.digest(bytes2);
                    bArrDigest2.getClass();
                    e(kotlin.collections.a.b(rs.b(bArrDigest2)));
                }
            } else {
                return;
            }
        }
        if (!arrayList5.isEmpty()) {
            String str2 = "event.retry";
            uq uqVar = this.a;
            LinkedHashSet linkedHashSet2 = this.p;
            cr crVar = this.b;
            er erVar = this.v;
            try {
                try {
                    try {
                        p(arrayList5);
                        ArrayList arrayList6 = new ArrayList();
                        int size5 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size5) {
                            Object obj5 = arrayList5.get(i6);
                            i6++;
                            EventEnvelope eventEnvelope3 = (EventEnvelope) obj5;
                            String eventId4 = eventEnvelope3.getEventId();
                            eventId4.getClass();
                            Lazy lazy3 = rs.a;
                            String str3 = str2;
                            MessageDigest messageDigest3 = MessageDigest.getInstance(str);
                            String str4 = str;
                            byte[] bytes3 = eventId4.getBytes(Charsets.UTF_8);
                            bytes3.getClass();
                            byte[] bArrDigest3 = messageDigest3.digest(bytes3);
                            bArrDigest3.getClass();
                            if (!linkedHashSet2.contains(rs.b(bArrDigest3))) {
                                ir irVar2 = k().e;
                                String eventId5 = eventEnvelope3.getEventId();
                                eventId5.getClass();
                                if (irVar2.r(eventId5, uqVar.g == cpVar)) {
                                    arrayList6.add(obj5);
                                }
                            }
                            str2 = str3;
                            str = str4;
                        }
                        String str5 = str2;
                        String str6 = str;
                        ArrayList arrayList7 = new ArrayList(dd1.o(arrayList6, 10));
                        int size6 = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size6) {
                            Object obj6 = arrayList6.get(i7);
                            i7++;
                            String eventId6 = ((EventEnvelope) obj6).getEventId();
                            eventId6.getClass();
                            Lazy lazy4 = rs.a;
                            MessageDigest messageDigest4 = MessageDigest.getInstance(str6);
                            byte[] bytes4 = eventId6.getBytes(Charsets.UTF_8);
                            bytes4.getClass();
                            byte[] bArrDigest4 = messageDigest4.digest(bytes4);
                            bArrDigest4.getClass();
                            arrayList7.add(rs.b(bArrDigest4));
                        }
                        e(arrayList7);
                        int size7 = arrayList6.size();
                        int i8 = 0;
                        while (i8 < size7) {
                            Object obj7 = arrayList6.get(i8);
                            i8++;
                            EventEnvelope eventEnvelope4 = (EventEnvelope) obj7;
                            if (crVar.a) {
                                xz8.G(str5);
                                Process.myPid();
                                SystemClock.elapsedRealtime();
                                String eventId7 = eventEnvelope4.getEventId();
                                eventId7.getClass();
                                xz8.A(eventId7);
                                String eventId8 = eventEnvelope4.getEventId();
                                eventId8.getClass();
                                Lazy lazy5 = rs.a;
                                MessageDigest messageDigest5 = MessageDigest.getInstance(str6);
                                byte[] bytes5 = eventId8.getBytes(Charsets.UTF_8);
                                bytes5.getClass();
                                byte[] bArrDigest5 = messageDigest5.digest(bytes5);
                                bArrDigest5.getClass();
                                erVar.b(0L, rs.b(bArrDigest5));
                                SystemClock.elapsedRealtime();
                            }
                        }
                        Iterator it = CollectionsKt.Z(arrayList5, CollectionsKt.t0(arrayList6)).iterator();
                        while (it.hasNext()) {
                            String eventId9 = ((EventEnvelope) it.next()).getEventId();
                            eventId9.getClass();
                            Lazy lazy6 = rs.a;
                            MessageDigest messageDigest6 = MessageDigest.getInstance(str6);
                            byte[] bytes6 = eventId9.getBytes(Charsets.UTF_8);
                            bytes6.getClass();
                            byte[] bArrDigest6 = messageDigest6.digest(bytes6);
                            bArrDigest6.getClass();
                            String strB = rs.b(bArrDigest6);
                            erVar.getClass();
                            erVar.c.remove(strB);
                        }
                    } catch (Throwable th) {
                        ArrayList arrayList8 = new ArrayList();
                        int size8 = arrayList5.size();
                        int i9 = 0;
                        while (i9 < size8) {
                            Object obj8 = arrayList5.get(i9);
                            i9++;
                            EventEnvelope eventEnvelope5 = (EventEnvelope) obj8;
                            String eventId10 = eventEnvelope5.getEventId();
                            eventId10.getClass();
                            Lazy lazy7 = rs.a;
                            MessageDigest messageDigest7 = MessageDigest.getInstance("SHA-256");
                            byte[] bytes7 = eventId10.getBytes(Charsets.UTF_8);
                            bytes7.getClass();
                            byte[] bArrDigest7 = messageDigest7.digest(bytes7);
                            bArrDigest7.getClass();
                            if (!linkedHashSet2.contains(rs.b(bArrDigest7))) {
                                ir irVar3 = k().e;
                                String eventId11 = eventEnvelope5.getEventId();
                                eventId11.getClass();
                                if (irVar3.r(eventId11, uqVar.g == cpVar)) {
                                    arrayList8.add(obj8);
                                }
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(dd1.o(arrayList8, 10));
                        int size9 = arrayList8.size();
                        int i10 = 0;
                        while (i10 < size9) {
                            Object obj9 = arrayList8.get(i10);
                            i10++;
                            String eventId12 = ((EventEnvelope) obj9).getEventId();
                            eventId12.getClass();
                            Lazy lazy8 = rs.a;
                            MessageDigest messageDigest8 = MessageDigest.getInstance("SHA-256");
                            byte[] bytes8 = eventId12.getBytes(Charsets.UTF_8);
                            bytes8.getClass();
                            byte[] bArrDigest8 = messageDigest8.digest(bytes8);
                            bArrDigest8.getClass();
                            arrayList9.add(rs.b(bArrDigest8));
                        }
                        e(arrayList9);
                        int size10 = arrayList8.size();
                        int i11 = 0;
                        while (i11 < size10) {
                            Object obj10 = arrayList8.get(i11);
                            i11++;
                            EventEnvelope eventEnvelope6 = (EventEnvelope) obj10;
                            if (crVar.a) {
                                try {
                                    xz8.G("event.retry");
                                    Process.myPid();
                                    SystemClock.elapsedRealtime();
                                    String eventId13 = eventEnvelope6.getEventId();
                                    eventId13.getClass();
                                    xz8.A(eventId13);
                                    String eventId14 = eventEnvelope6.getEventId();
                                    eventId14.getClass();
                                    Lazy lazy9 = rs.a;
                                    MessageDigest messageDigest9 = MessageDigest.getInstance("SHA-256");
                                    byte[] bytes9 = eventId14.getBytes(Charsets.UTF_8);
                                    bytes9.getClass();
                                    byte[] bArrDigest9 = messageDigest9.digest(bytes9);
                                    bArrDigest9.getClass();
                                    erVar.b(0L, rs.b(bArrDigest9));
                                    SystemClock.elapsedRealtime();
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        Iterator it2 = CollectionsKt.Z(arrayList5, CollectionsKt.t0(arrayList8)).iterator();
                        while (it2.hasNext()) {
                            String eventId15 = ((EventEnvelope) it2.next()).getEventId();
                            eventId15.getClass();
                            Lazy lazy10 = rs.a;
                            MessageDigest messageDigest10 = MessageDigest.getInstance("SHA-256");
                            byte[] bytes10 = eventId15.getBytes(Charsets.UTF_8);
                            bytes10.getClass();
                            byte[] bArrDigest10 = messageDigest10.digest(bytes10);
                            bArrDigest10.getClass();
                            String strB2 = rs.b(bArrDigest10);
                            erVar.getClass();
                            erVar.c.remove(strB2);
                        }
                        throw th;
                    }
                } catch (ApmBatchRequestRejectedException unused2) {
                    ArrayList arrayList10 = new ArrayList(dd1.o(arrayList5, 10));
                    int size11 = arrayList5.size();
                    int i12 = 0;
                    while (i12 < size11) {
                        Object obj11 = arrayList5.get(i12);
                        i12++;
                        String eventId16 = ((EventEnvelope) obj11).getEventId();
                        eventId16.getClass();
                        Lazy lazy11 = rs.a;
                        MessageDigest messageDigest11 = MessageDigest.getInstance("SHA-256");
                        byte[] bytes11 = eventId16.getBytes(Charsets.UTF_8);
                        bytes11.getClass();
                        byte[] bArrDigest11 = messageDigest11.digest(bytes11);
                        bArrDigest11.getClass();
                        arrayList10.add(rs.b(bArrDigest11));
                    }
                    linkedHashSet2.addAll(arrayList10);
                    if (crVar.a) {
                        try {
                            xz8.G("event.request.rejected");
                            Process.myPid();
                            SystemClock.elapsedRealtime();
                            arrayList5.size();
                        } catch (Throwable unused3) {
                        }
                    }
                    ArrayList arrayList11 = new ArrayList();
                    int size12 = arrayList5.size();
                    int i13 = 0;
                    while (i13 < size12) {
                        Object obj12 = arrayList5.get(i13);
                        i13++;
                        EventEnvelope eventEnvelope7 = (EventEnvelope) obj12;
                        String eventId17 = eventEnvelope7.getEventId();
                        eventId17.getClass();
                        Lazy lazy12 = rs.a;
                        MessageDigest messageDigest12 = MessageDigest.getInstance("SHA-256");
                        byte[] bytes12 = eventId17.getBytes(Charsets.UTF_8);
                        bytes12.getClass();
                        byte[] bArrDigest12 = messageDigest12.digest(bytes12);
                        bArrDigest12.getClass();
                        if (!linkedHashSet2.contains(rs.b(bArrDigest12))) {
                            ir irVar4 = k().e;
                            String eventId18 = eventEnvelope7.getEventId();
                            eventId18.getClass();
                            if (irVar4.r(eventId18, uqVar.g == cpVar)) {
                                arrayList11.add(obj12);
                            }
                        }
                    }
                    ArrayList arrayList12 = new ArrayList(dd1.o(arrayList11, 10));
                    int size13 = arrayList11.size();
                    int i14 = 0;
                    while (i14 < size13) {
                        Object obj13 = arrayList11.get(i14);
                        i14++;
                        String eventId19 = ((EventEnvelope) obj13).getEventId();
                        eventId19.getClass();
                        Lazy lazy13 = rs.a;
                        MessageDigest messageDigest13 = MessageDigest.getInstance("SHA-256");
                        byte[] bytes13 = eventId19.getBytes(Charsets.UTF_8);
                        bytes13.getClass();
                        byte[] bArrDigest13 = messageDigest13.digest(bytes13);
                        bArrDigest13.getClass();
                        arrayList12.add(rs.b(bArrDigest13));
                    }
                    e(arrayList12);
                    int size14 = arrayList11.size();
                    int i15 = 0;
                    while (i15 < size14) {
                        Object obj14 = arrayList11.get(i15);
                        i15++;
                        EventEnvelope eventEnvelope8 = (EventEnvelope) obj14;
                        if (crVar.a) {
                            xz8.G("event.retry");
                            Process.myPid();
                            SystemClock.elapsedRealtime();
                            String eventId20 = eventEnvelope8.getEventId();
                            eventId20.getClass();
                            xz8.A(eventId20);
                            String eventId21 = eventEnvelope8.getEventId();
                            eventId21.getClass();
                            Lazy lazy14 = rs.a;
                            MessageDigest messageDigest14 = MessageDigest.getInstance("SHA-256");
                            byte[] bytes14 = eventId21.getBytes(Charsets.UTF_8);
                            bytes14.getClass();
                            byte[] bArrDigest14 = messageDigest14.digest(bytes14);
                            bArrDigest14.getClass();
                            erVar.b(0L, rs.b(bArrDigest14));
                            SystemClock.elapsedRealtime();
                        }
                    }
                    Iterator it3 = CollectionsKt.Z(arrayList5, CollectionsKt.t0(arrayList11)).iterator();
                    while (it3.hasNext()) {
                        String eventId22 = ((EventEnvelope) it3.next()).getEventId();
                        eventId22.getClass();
                        Lazy lazy15 = rs.a;
                        MessageDigest messageDigest15 = MessageDigest.getInstance("SHA-256");
                        byte[] bytes15 = eventId22.getBytes(Charsets.UTF_8);
                        bytes15.getClass();
                        byte[] bArrDigest15 = messageDigest15.digest(bytes15);
                        bArrDigest15.getClass();
                        String strB3 = rs.b(bArrDigest15);
                        erVar.getClass();
                        erVar.c.remove(strB3);
                    }
                }
            } catch (Throwable th2) {
                if (crVar.a) {
                    try {
                        xz8.G("event.upload.failed");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        arrayList5.size();
                    } catch (Throwable unused4) {
                    }
                }
                try {
                    px8 px8Var = Result.Companion;
                    uqVar.f4310h.invoke("", 0, "UPLOAD_".concat(th2.getClass().getSimpleName()));
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th3) {
                    px8 px8Var2 = Result.Companion;
                    Result.m806constructorimpl(new Result.Failure(th3));
                }
                ArrayList arrayList13 = new ArrayList();
                int size15 = arrayList5.size();
                int i16 = 0;
                while (i16 < size15) {
                    Object obj15 = arrayList5.get(i16);
                    i16++;
                    EventEnvelope eventEnvelope9 = (EventEnvelope) obj15;
                    String eventId23 = eventEnvelope9.getEventId();
                    eventId23.getClass();
                    Lazy lazy16 = rs.a;
                    MessageDigest messageDigest16 = MessageDigest.getInstance("SHA-256");
                    byte[] bytes16 = eventId23.getBytes(Charsets.UTF_8);
                    bytes16.getClass();
                    byte[] bArrDigest16 = messageDigest16.digest(bytes16);
                    bArrDigest16.getClass();
                    if (!linkedHashSet2.contains(rs.b(bArrDigest16))) {
                        ir irVar5 = k().e;
                        String eventId24 = eventEnvelope9.getEventId();
                        eventId24.getClass();
                        if (irVar5.r(eventId24, uqVar.g == cpVar)) {
                            arrayList13.add(obj15);
                        }
                    }
                }
                ArrayList arrayList14 = new ArrayList(dd1.o(arrayList13, 10));
                int size16 = arrayList13.size();
                int i17 = 0;
                while (i17 < size16) {
                    Object obj16 = arrayList13.get(i17);
                    i17++;
                    String eventId25 = ((EventEnvelope) obj16).getEventId();
                    eventId25.getClass();
                    Lazy lazy17 = rs.a;
                    MessageDigest messageDigest17 = MessageDigest.getInstance("SHA-256");
                    byte[] bytes17 = eventId25.getBytes(Charsets.UTF_8);
                    bytes17.getClass();
                    byte[] bArrDigest17 = messageDigest17.digest(bytes17);
                    bArrDigest17.getClass();
                    arrayList14.add(rs.b(bArrDigest17));
                }
                e(arrayList14);
                int size17 = arrayList13.size();
                int i18 = 0;
                while (i18 < size17) {
                    Object obj17 = arrayList13.get(i18);
                    i18++;
                    EventEnvelope eventEnvelope10 = (EventEnvelope) obj17;
                    if (crVar.a) {
                        xz8.G("event.retry");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        String eventId26 = eventEnvelope10.getEventId();
                        eventId26.getClass();
                        xz8.A(eventId26);
                        String eventId27 = eventEnvelope10.getEventId();
                        eventId27.getClass();
                        Lazy lazy18 = rs.a;
                        MessageDigest messageDigest18 = MessageDigest.getInstance("SHA-256");
                        byte[] bytes18 = eventId27.getBytes(Charsets.UTF_8);
                        bytes18.getClass();
                        byte[] bArrDigest18 = messageDigest18.digest(bytes18);
                        bArrDigest18.getClass();
                        erVar.b(0L, rs.b(bArrDigest18));
                        SystemClock.elapsedRealtime();
                    }
                }
                Iterator it4 = CollectionsKt.Z(arrayList5, CollectionsKt.t0(arrayList13)).iterator();
                while (it4.hasNext()) {
                    String eventId28 = ((EventEnvelope) it4.next()).getEventId();
                    eventId28.getClass();
                    Lazy lazy19 = rs.a;
                    MessageDigest messageDigest19 = MessageDigest.getInstance("SHA-256");
                    byte[] bytes19 = eventId28.getBytes(Charsets.UTF_8);
                    bytes19.getClass();
                    byte[] bArrDigest19 = messageDigest19.digest(bytes19);
                    bArrDigest19.getClass();
                    String strB4 = rs.b(bArrDigest19);
                    erVar.getClass();
                    erVar.c.remove(strB4);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        int size18 = arrayList2.size();
        int i19 = 0;
        while (i19 < size18) {
            Object obj18 = arrayList2.get(i19);
            i19++;
            ir irVar6 = k().e;
            String eventId29 = ((EventEnvelope) obj18).getEventId();
            eventId29.getClass();
            if (!irVar6.g(eventId29)) {
                return;
            }
        }
    }

    public final Set v() throws NoSuchAlgorithmException {
        ClientAPMConfig clientAPMConfig = this.l;
        if (clientAPMConfig != null) {
            if (clientAPMConfig.getEnabled()) {
                int i2 = 0;
                boolean z = this.a.g == xj6.e;
                Set setK = k().e.k(z);
                this.p.retainAll(setK);
                Set setD = dg9.d(setK, this.p);
                this.o.keySet().retainAll(setD);
                Set setKeySet = this.o.keySet();
                setKeySet.getClass();
                ArrayList arrayListJ = k().e.j(this.a.a, dg9.d(setD, setKeySet), z);
                int size = arrayListJ.size();
                while (i2 < size) {
                    Object obj = arrayListJ.get(i2);
                    i2++;
                    EventEnvelope eventEnvelope = (EventEnvelope) obj;
                    ConcurrentHashMap concurrentHashMap = this.o;
                    String eventId = eventEnvelope.getEventId();
                    eventId.getClass();
                    Lazy lazy = rs.a;
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    byte[] bytes = eventId.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    bArrDigest.getClass();
                    concurrentHashMap.put(rs.b(bArrDigest), Boolean.valueOf(d(eventEnvelope)));
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj2 : setD) {
                    if (!Intrinsics.b(this.o.get((String) obj2), Boolean.FALSE)) {
                        linkedHashSet.add(obj2);
                    }
                }
                return linkedHashSet;
            }
        }
        return EmptySet.INSTANCE;
    }
}
