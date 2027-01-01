package defpackage;

import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.crazymaple.apm.runtime.recovery.ExitEvidenceDispatcher$Route;
import com.crazymaple.apm.transport.ApmDiagnosticResult;
import com.crazymaple.apm.transport.c;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gs {
    public final gq a;
    public final ts b;
    public final c c;
    public final c0 d;
    public final Function1 e;
    public final cr f;
    public final kq g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zk4 f2885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ScheduledFuture f2886i;
    public final er j;
    public long k;
    public int l;
    public volatile boolean m;
    public volatile boolean n;
    public String o;

    public gs(gq gqVar, ts tsVar, c cVar, c0 c0Var, Function1 function1, cr crVar, or orVar, kq kqVar) {
        gqVar.getClass();
        cVar.getClass();
        this.a = gqVar;
        this.b = tsVar;
        this.c = cVar;
        this.d = c0Var;
        this.e = function1;
        this.f = crVar;
        this.g = kqVar;
        this.f2885h = new zk4(orVar);
        this.j = new er(30000L, 480000L);
        this.k = SystemClock.elapsedRealtime() + DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.o = "";
        cVar.l = new db(this, 24);
    }

    public final long a(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("id");
        string.getClass();
        long jMax = Math.max(jSONObject.has("anr_incident_id") ? 65000L : DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, jg8.e(jSONObject.optLong("retry_delay_ms"), 0L, 480000L)) + SystemClock.elapsedRealtime();
        er erVar = this.j;
        erVar.getClass();
        LinkedHashMap linkedHashMap = erVar.c;
        Object drVar = linkedHashMap.get(string);
        if (drVar == null) {
            drVar = new dr(jMax, erVar.a);
            linkedHashMap.put(string, drVar);
        }
        return ((dr) drVar).a();
    }

    public final boolean b(JSONObject jSONObject) {
        ExitEvidenceDispatcher$Route exitEvidenceDispatcher$Route;
        jSONObject.getClass();
        ts tsVar = this.b;
        iq iqVar = tsVar.e;
        if (!tsVar.a || !jSONObject.optBoolean("ready")) {
            return false;
        }
        if (jSONObject.optBoolean("crash")) {
            if (!iqVar.b()) {
                return false;
            }
            if (jSONObject.optBoolean("session_summary")) {
                return true;
            }
            String strOptString = jSONObject.optString("crash_incident_id");
            strOptString.getClass();
            return !StringsKt.V(strOptString);
        }
        Regex regex = c.n;
        if (xj6.m(jSONObject)) {
            return iqVar.f;
        }
        if (!iqVar.c) {
            return false;
        }
        if (jSONObject.has("anr_incident_id")) {
            return true;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("android_exit_evidence");
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("reason", -1);
        if (iOptInt == 3) {
            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.LOW_MEMORY;
        } else if (iOptInt == 4) {
            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.JAVA_CRASH;
        } else if (iOptInt != 5) {
            exitEvidenceDispatcher$Route = iOptInt != 6 ? ExitEvidenceDispatcher$Route.OTHER : ExitEvidenceDispatcher$Route.ANR;
        } else {
            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.NATIVE_CRASH;
        }
        return exitEvidenceDispatcher$Route == ExitEvidenceDispatcher$Route.ANR;
    }

    public final void c(String str) {
        if (str.equals(this.o)) {
            return;
        }
        this.o = str;
        if (this.f.a) {
            try {
                xz8.G("file.wait");
                Process.myPid();
                SystemClock.elapsedRealtime();
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean d(JSONObject jSONObject) {
        return Intrinsics.b(jSONObject.optString("launch_id"), us.f4315i) || ((Boolean) this.g.invoke()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0350  */
    /* JADX WARN: Code duplicated, block: B:143:0x035f  */
    /* JADX WARN: Code duplicated, block: B:146:0x038a  */
    /* JADX WARN: Code duplicated, block: B:149:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:153:0x03d3 A[Catch: all -> 0x02c2, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x02c2, blocks: (B:107:0x02a1, B:135:0x034a, B:138:0x0352, B:144:0x0361, B:153:0x03d3, B:134:0x033f), top: B:223:0x02a1 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:161:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:165:0x0402  */
    /* JADX WARN: Code duplicated, block: B:168:0x040e A[Catch: all -> 0x0412, TryCatch #3 {all -> 0x0412, blocks: (B:166:0x0404, B:168:0x040e, B:171:0x0416, B:172:0x041b, B:187:0x0450, B:175:0x0430, B:190:0x049d, B:191:0x04a2, B:192:0x04a3, B:196:0x04d2, B:200:0x04e3), top: B:222:0x0404 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x042d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0430 A[Catch: all -> 0x0412, TryCatch #3 {all -> 0x0412, blocks: (B:166:0x0404, B:168:0x040e, B:171:0x0416, B:172:0x041b, B:187:0x0450, B:175:0x0430, B:190:0x049d, B:191:0x04a2, B:192:0x04a3, B:196:0x04d2, B:200:0x04e3), top: B:222:0x0404 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0438  */
    /* JADX WARN: Code duplicated, block: B:178:0x043b  */
    /* JADX WARN: Code duplicated, block: B:180:0x043f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0442 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0444  */
    /* JADX WARN: Code duplicated, block: B:183:0x0447  */
    /* JADX WARN: Code duplicated, block: B:185:0x044b  */
    /* JADX WARN: Code duplicated, block: B:186:0x044e  */
    /* JADX WARN: Code duplicated, block: B:255:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.io.Closeable, java.io.OutputStream, java.util.zip.ZipOutputStream] */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r5v28, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v58, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v63, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    public final File e(JSONObject jSONObject, long j) throws Exception {
        long j2;
        Throwable th;
        List list;
        Object objH;
        File file;
        Throwable th2;
        ?? r0;
        boolean z;
        boolean z2;
        int length;
        String strK;
        StringBuilder sb;
        int length2;
        ?? r27;
        int i2;
        String str;
        char cCharAt;
        Object objM806constructorimpl;
        String string;
        ?? r5;
        Object objRemove;
        String string2;
        ?? r6;
        Object obj;
        zk4 zk4Var = this.f2885h;
        String str2 = us.f4315i;
        zk4Var.getClass();
        str2.getClass();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("attachment_policy");
        long jE = 3145728;
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeJ = jg8.j(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
            e05 it = intRangeJ.iterator();
            while (it.c) {
                arrayList.add(jSONArrayOptJSONArray.getJSONObject(it.nextInt()));
            }
            int size = arrayList.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i3);
                i3++;
            } while (!Intrinsics.b(((JSONObject) obj).optString("name"), "logs"));
            JSONObject jSONObject2 = (JSONObject) obj;
            if (jSONObject2 != null) {
                jE = jg8.e(jSONObject2.optLong("limit_bytes", 3145728L), 0L, 3145728L);
            }
        }
        long j3 = 0;
        if (jE <= 0) {
            list = EmptyList.INSTANCE;
            j2 = 0;
            th = null;
        } else {
            or orVar = zk4Var.b;
            if (orVar != null) {
                boolean zB = Intrinsics.b(jSONObject.optString("launch_id"), str2);
                if (((File) orVar.b.getValue()) == null) {
                    list = EmptyList.INSTANCE;
                    j2 = 0;
                    th = null;
                } else {
                    Function0 function0 = orVar.a;
                    try {
                        px8 px8Var = Result.Companion;
                        objH = Result.m806constructorimpl(function0.invoke());
                    } catch (Throwable th3) {
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th3);
                    }
                    Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                    if (thM809exceptionOrNullimpl == null) {
                        jSONObject.put("host_logs_flush", "completed");
                        jSONObject.remove("host_logs_flush_error");
                    } else {
                        jSONObject.put("host_logs_flush", "failed").put("host_logs_flush_error", thM809exceptionOrNullimpl.getClass().getSimpleName());
                    }
                    long jOptLong = jSONObject.optLong("session_start_ms") - ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                    Map map = orVar.c;
                    ArrayList arrayList2 = new ArrayList();
                    List listA = orVar.a();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listA) {
                        if (((File) obj2).lastModified() >= jOptLong) {
                            arrayList3.add(obj2);
                        }
                    }
                    th = null;
                    for (File file2 : CollectionsKt.i0(arrayList3, new se7(4))) {
                        if (jE <= j3) {
                            break;
                        }
                        long length3 = file2.length();
                        if (!zB) {
                            Long l = (Long) map.get(file2.getName());
                            length3 = Math.min(length3, (l != null ? l.longValue() : j3) + PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
                        }
                        if (length3 > j3) {
                            long jMin = Math.min(length3, jE);
                            arrayList2.add(new ur(file2, length3 - jMin, jMin));
                            jE -= jMin;
                        }
                        j3 = j3;
                    }
                    j2 = j3;
                    list = arrayList2;
                }
            } else {
                j2 = 0;
                th = null;
                list = null;
            }
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
        }
        List list2 = list;
        c cVar = this.c;
        String string3 = jSONObject.getString("id");
        string3.getClass();
        cVar.getClass();
        list2.getClass();
        long j4 = j > PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED ? 4194304L : j;
        JSONObject jSONObjectG = cVar.g(jSONObject);
        Object objRemove2 = jSONObjectG.remove("representative_stack");
        if (objRemove2 != null) {
            jSONObjectG.put("main_stack", objRemove2);
        }
        Object objRemove3 = jSONObjectG.remove("representative_stack_method");
        if (objRemove3 != null) {
            jSONObjectG.put("main_stack_method", objRemove3);
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectG.optJSONObject("android_exit_evidence");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObjectOptJSONObject != null && (objRemove = jSONObjectOptJSONObject.remove("trace_base64")) != null && (string2 = objRemove.toString()) != null) {
            if (string2.length() <= 0) {
                r6 = string2;
                r6 = th;
            }
            if (r6 != 0) {
                linkedHashMap.put("system/exit.trace", Base64.decode((String) r6, 2));
            }
        }
        Object objRemove4 = jSONObjectG.remove("profiling_trace_base64");
        if (objRemove4 != null && (string = objRemove4.toString()) != null) {
            if (StringsKt.V(string)) {
                r5 = string;
                r5 = th;
            }
            if (r5 != 0) {
                linkedHashMap.put("system/anr-profile.trace", Base64.decode((String) r5, 2));
            }
        }
        Iterator it2 = CollectionsKt.l0(list2, 16).iterator();
        long j5 = j2;
        while (it2.hasNext()) {
            long jB = ((ur) it2.next()).b();
            if (jB < j2) {
                jB = j2;
            }
            j5 += jB;
        }
        hw4 hw4VarC = tv.c(jSONObjectG, j4, linkedHashMap, j5);
        long jB2 = hw4VarC.b();
        String string4 = jSONObjectG.toString();
        string4.getClass();
        byte[] bytes = string4.getBytes(Charsets.UTF_8);
        bytes.getClass();
        File file3 = new File(cVar.a, string3.concat(".zip"));
        try {
            try {
                ?? zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file3), 8192));
                try {
                    zipOutputStream.putNextEntry(new ZipEntry("evidence.json"));
                    zipOutputStream.write(bytes);
                    zipOutputStream.closeEntry();
                    for (Map.Entry entry : ((LinkedHashMap) hw4VarC.a()).entrySet()) {
                        try {
                            String str3 = (String) entry.getKey();
                            byte[] bArr = (byte[]) entry.getValue();
                            zipOutputStream.putNextEntry(new ZipEntry(str3));
                            zipOutputStream.write(bArr);
                            zipOutputStream.closeEntry();
                        } catch (Throwable th4) {
                            th2 = th4;
                            file = file3;
                        }
                    }
                    JSONArray jSONArray = new JSONArray();
                    Iterator it3 = CollectionsKt.l0(list2, 16).iterator();
                    int i4 = 0;
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            cd1.n();
                            throw th;
                        }
                        ur urVar = (ur) next;
                        File fileA = urVar.a();
                        long jMin2 = Math.min(urVar.b(), jB2);
                        long length4 = jB2;
                        long jC = (urVar.c() + urVar.b()) - jMin2;
                        if (!fileA.isFile() || jMin2 <= j2) {
                            list2 = list2;
                            r0 = th;
                        } else {
                            try {
                                px8 px8Var3 = Result.Companion;
                                RandomAccessFile randomAccessFile = new RandomAccessFile(fileA, "r");
                                try {
                                    byte[] bArr2 = new byte[(int) jMin2];
                                    randomAccessFile.seek(jC);
                                    randomAccessFile.readFully(bArr2);
                                    randomAccessFile.close();
                                    objM806constructorimpl = Result.m806constructorimpl(bArr2);
                                    list2 = list2;
                                    if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                        objM806constructorimpl = th;
                                    }
                                    r0 = (byte[]) objM806constructorimpl;
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        try {
                                            l8c.b(randomAccessFile, th5);
                                            throw th6;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            px8 px8Var4 = Result.Companion;
                                            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                                            if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                                objM806constructorimpl = th;
                                            }
                                            r0 = (byte[]) objM806constructorimpl;
                                            if (r0 != 0) {
                                                zipOutputStream.putNextEntry(new ZipEntry("logs/" + i4 + ".log"));
                                                zipOutputStream.write(r0);
                                                zipOutputStream.closeEntry();
                                                length4 -= (long) r0.length;
                                            }
                                            JSONObject jSONObjectPut = new JSONObject().put("source_bytes", urVar.c() + urVar.b());
                                            z = true;
                                            if (r0 != 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            JSONObject jSONObjectPut2 = jSONObjectPut.put("included", z2).put("file", "logs/" + i4 + ".log").put("offset", jC);
                                            if (r0 != 0) {
                                                length = r0.length;
                                            } else {
                                                length = 0;
                                            }
                                            JSONObject jSONObjectPut3 = jSONObjectPut2.put("bytes", length);
                                            if (r0 != 0) {
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            JSONObject jSONObjectPut4 = jSONObjectPut3.put("truncated", z);
                                            strK = ez9.K(16, vm3.l(fileA));
                                            sb = new StringBuilder();
                                            length2 = strK.length();
                                            r27 = r0;
                                            i2 = 0;
                                            while (i2 < length2) {
                                                file = file3;
                                                try {
                                                    cCharAt = strK.charAt(i2);
                                                    if (Character.isLetterOrDigit(cCharAt)) {
                                                        sb.append(cCharAt);
                                                    }
                                                    i2++;
                                                    file3 = file;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                }
                                            }
                                            File file4 = file3;
                                            JSONObject jSONObjectPut5 = jSONObjectPut4.put("source_format", sb.toString());
                                            if (!fileA.isFile()) {
                                                str = "source_missing";
                                            } else if (urVar.b() <= j2) {
                                                str = "source_empty";
                                            } else if (jMin2 <= j2) {
                                                str = "budget_exhausted";
                                            } else if (r27 == 0) {
                                                str = "source_changed";
                                            } else if (jC > j2) {
                                                str = "tail_slice";
                                            } else {
                                                str = CampaignEx.JSON_NATIVE_VIDEO_COMPLETE;
                                            }
                                            JSONObject jSONObjectPut6 = jSONObjectPut5.put("reason", str);
                                            jSONArray.put(jSONObjectPut6);
                                            zipOutputStream.putNextEntry(new ZipEntry("logs/" + i4 + ".json"));
                                            String string5 = jSONObjectPut6.toString();
                                            string5.getClass();
                                            byte[] bytes2 = string5.getBytes(Charsets.UTF_8);
                                            bytes2.getClass();
                                            zipOutputStream.write(bytes2);
                                            zipOutputStream.closeEntry();
                                            i4 = i5;
                                            list2 = list2;
                                            it3 = it3;
                                            jB2 = length4;
                                            file3 = file4;
                                        }
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        }
                        if (r0 != 0) {
                            zipOutputStream.putNextEntry(new ZipEntry("logs/" + i4 + ".log"));
                            zipOutputStream.write(r0);
                            zipOutputStream.closeEntry();
                            length4 -= (long) r0.length;
                        }
                        JSONObject jSONObjectPut7 = new JSONObject().put("source_bytes", urVar.c() + urVar.b());
                        z = true;
                        if (r0 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        JSONObject jSONObjectPut8 = jSONObjectPut7.put("included", z2).put("file", "logs/" + i4 + ".log").put("offset", jC);
                        if (r0 != 0) {
                            length = r0.length;
                        } else {
                            length = 0;
                        }
                        JSONObject jSONObjectPut9 = jSONObjectPut8.put("bytes", length);
                        if (r0 != 0 || jC <= j2) {
                            z = false;
                        }
                        JSONObject jSONObjectPut10 = jSONObjectPut9.put("truncated", z);
                        strK = ez9.K(16, vm3.l(fileA));
                        sb = new StringBuilder();
                        length2 = strK.length();
                        r27 = r0;
                        i2 = 0;
                        while (i2 < length2) {
                            file = file3;
                            cCharAt = strK.charAt(i2);
                            if (Character.isLetterOrDigit(cCharAt)) {
                                sb.append(cCharAt);
                            }
                            i2++;
                            file3 = file;
                        }
                        File file5 = file3;
                        JSONObject jSONObjectPut11 = jSONObjectPut10.put("source_format", sb.toString());
                        if (!fileA.isFile()) {
                            str = "source_missing";
                        } else if (urVar.b() <= j2) {
                            str = "source_empty";
                        } else if (jMin2 <= j2) {
                            str = "budget_exhausted";
                        } else if (r27 == 0) {
                            str = "source_changed";
                        } else if (jC > j2) {
                            str = "tail_slice";
                        } else {
                            str = CampaignEx.JSON_NATIVE_VIDEO_COMPLETE;
                        }
                        JSONObject jSONObjectPut12 = jSONObjectPut11.put("reason", str);
                        jSONArray.put(jSONObjectPut12);
                        zipOutputStream.putNextEntry(new ZipEntry("logs/" + i4 + ".json"));
                        String string6 = jSONObjectPut12.toString();
                        string6.getClass();
                        byte[] bytes3 = string6.getBytes(Charsets.UTF_8);
                        bytes3.getClass();
                        zipOutputStream.write(bytes3);
                        zipOutputStream.closeEntry();
                        i4 = i5;
                        list2 = list2;
                        it3 = it3;
                        jB2 = length4;
                        file3 = file5;
                        th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th10) {
                            l8c.b(zipOutputStream, th2);
                            throw th10;
                        }
                    }
                    List list3 = list2;
                    File file6 = file3;
                    JSONObject jSONObjectPut13 = new JSONObject().put("event_id", string3).put("launch_id", jSONObject.optString("launch_id")).put("provided_count", list3.size());
                    int size2 = list3.size() - 16;
                    JSONObject jSONObjectPut14 = jSONObjectPut13.put("omitted_by_count_limit", size2 < 0 ? 0 : size2).put(NotificationCompat.CATEGORY_STATUS, list3.isEmpty() ? "no_host_logs_provided" : "see_entries").put("entries", jSONArray);
                    zipOutputStream.putNextEntry(new ZipEntry("logs/manifest.json"));
                    String string7 = jSONObjectPut14.toString();
                    string7.getClass();
                    byte[] bytes4 = string7.getBytes(Charsets.UTF_8);
                    bytes4.getClass();
                    zipOutputStream.write(bytes4);
                    zipOutputStream.closeEntry();
                    Unit unit = Unit.a;
                    zipOutputStream.close();
                    if (file6.length() <= j4) {
                        return file6;
                    }
                    file6.delete();
                    return th;
                } catch (Throwable th11) {
                    th = th11;
                    file = file3;
                }
            } catch (Exception e) {
                e = e;
                file.delete();
                throw e;
            }
        } catch (Exception e2) {
            e = e2;
            file = file3;
            file.delete();
            throw e;
        }
    }

    public final void f() {
        String str;
        ScheduledFuture scheduledFuture = this.f2886i;
        int i2 = 0;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        Long lValueOf = null;
        this.f2886i = null;
        if (!this.n && this.m && ((Boolean) this.d.invoke()).booleanValue()) {
            ts tsVar = this.b;
            if (tsVar.a && tsVar.e.a()) {
                ClientAPMConfig clientAPMConfig = this.a.l;
                if (clientAPMConfig == null) {
                    c("等待远端配置");
                    return;
                }
                if (!clientAPMConfig.getFileUpload().getEnabled()) {
                    c("远端文件上传开关关闭");
                    return;
                }
                List listH = this.c.h();
                ArrayList arrayList = new ArrayList(dd1.o(listH, 10));
                Iterator it = listH.iterator();
                while (it.hasNext()) {
                    arrayList.add((JSONObject) ((Pair) it.next()).getSecond());
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    JSONObject jSONObject = (JSONObject) obj;
                    if (b(jSONObject) && i(jSONObject) && d(jSONObject)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    arrayList3.add(((JSONObject) obj2).getString("id"));
                }
                Set setT0 = CollectionsKt.t0(arrayList3);
                er erVar = this.j;
                erVar.getClass();
                setT0.getClass();
                erVar.c.keySet().retainAll(setT0);
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    lValueOf = Long.valueOf(a((JSONObject) it2.next()));
                    while (it2.hasNext()) {
                        Long lValueOf2 = Long.valueOf(a((JSONObject) it2.next()));
                        if (lValueOf.compareTo(lValueOf2) > 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                }
                if (lValueOf != null) {
                    long jLongValue = lValueOf.longValue();
                    this.o = "";
                    long jMax = Math.max(this.k, jLongValue) - SystemClock.elapsedRealtime();
                    if (jMax < 0) {
                        jMax = 0;
                    }
                    gq gqVar = this.a;
                    cs csVar = new cs(this, 0);
                    gqVar.getClass();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    timeUnit.getClass();
                    ScheduledFuture<?> scheduledFutureSchedule = gqVar.f2881h.schedule(csVar, jMax, timeUnit);
                    scheduledFutureSchedule.getClass();
                    this.f2886i = scheduledFutureSchedule;
                    return;
                }
                if (!arrayList.isEmpty()) {
                    if (!arrayList.isEmpty()) {
                        int size3 = arrayList.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size3) {
                                str = "报告材料未就绪或事件类型不需要诊断文件";
                                break;
                            }
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            if (b((JSONObject) obj3)) {
                                if (!arrayList.isEmpty()) {
                                    int size4 = arrayList.size();
                                    while (true) {
                                        if (i2 >= size4) {
                                            break;
                                        }
                                        Object obj4 = arrayList.get(i2);
                                        i2++;
                                        JSONObject jSONObject2 = (JSONObject) obj4;
                                        if (b(jSONObject2) && i(jSONObject2)) {
                                            if (!((Boolean) this.g.invoke()).booleanValue()) {
                                                str = "旧会话报告等待启动窗口结束，宿主日志尚未合并";
                                                break;
                                            } else {
                                                str = "没有可上传报告";
                                                break;
                                            }
                                        }
                                    }
                                    str = "本次启动的历史报告上传预算已用尽";
                                    break;
                                }
                                str = "本次启动的历史报告上传预算已用尽";
                                break;
                            }
                        }
                    } else {
                        str = "报告材料未就绪或事件类型不需要诊断文件";
                        break;
                    }
                } else {
                    str = "报告队列为空，无需上传";
                }
                c(str);
                return;
            }
        }
        c("门禁未开放：未就绪、后台或本地停用");
    }

    public final void g() {
        if (this.n) {
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            gq gqVar = this.a;
            cs csVar = new cs(this, 1);
            gqVar.getClass();
            gqVar.f2881h.execute(csVar);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01cf A[Catch: all -> 0x022d, TryCatch #6 {all -> 0x022d, blocks: (B:37:0x00bf, B:40:0x00cf, B:45:0x00e7, B:47:0x00f4, B:48:0x00f9, B:53:0x0119, B:55:0x0121, B:58:0x0129, B:62:0x013a, B:77:0x0184, B:85:0x019e, B:87:0x01a5, B:105:0x01cb, B:107:0x01cf, B:109:0x01db, B:110:0x01e5, B:97:0x01bb, B:98:0x01c0, B:114:0x01fd, B:118:0x0229, B:119:0x022c, B:65:0x0159, B:67:0x015d, B:69:0x016b, B:75:0x017d, B:76:0x0182), top: B:135:0x00bf, outer: #2, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01db A[Catch: all -> 0x022d, TryCatch #6 {all -> 0x022d, blocks: (B:37:0x00bf, B:40:0x00cf, B:45:0x00e7, B:47:0x00f4, B:48:0x00f9, B:53:0x0119, B:55:0x0121, B:58:0x0129, B:62:0x013a, B:77:0x0184, B:85:0x019e, B:87:0x01a5, B:105:0x01cb, B:107:0x01cf, B:109:0x01db, B:110:0x01e5, B:97:0x01bb, B:98:0x01c0, B:114:0x01fd, B:118:0x0229, B:119:0x022c, B:65:0x0159, B:67:0x015d, B:69:0x016b, B:75:0x017d, B:76:0x0182), top: B:135:0x00bf, outer: #2, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01ed A[Catch: all -> 0x0223, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0223, blocks: (B:112:0x01ed, B:116:0x0214, B:122:0x0235, B:37:0x00bf, B:40:0x00cf, B:45:0x00e7, B:47:0x00f4, B:48:0x00f9, B:53:0x0119, B:55:0x0121, B:58:0x0129, B:62:0x013a, B:77:0x0184, B:85:0x019e, B:87:0x01a5, B:105:0x01cb, B:107:0x01cf, B:109:0x01db, B:110:0x01e5, B:97:0x01bb, B:98:0x01c0, B:114:0x01fd, B:118:0x0229, B:119:0x022c), top: B:135:0x00bf, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0214 A[Catch: all -> 0x0223, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0223, blocks: (B:112:0x01ed, B:116:0x0214, B:122:0x0235, B:37:0x00bf, B:40:0x00cf, B:45:0x00e7, B:47:0x00f4, B:48:0x00f9, B:53:0x0119, B:55:0x0121, B:58:0x0129, B:62:0x013a, B:77:0x0184, B:85:0x019e, B:87:0x01a5, B:105:0x01cb, B:107:0x01cf, B:109:0x01db, B:110:0x01e5, B:97:0x01bb, B:98:0x01c0, B:114:0x01fd, B:118:0x0229, B:119:0x022c), top: B:135:0x00bf, inners: #6 }] */
    public final void h() throws JSONException {
        ClientAPMConfig clientAPMConfig;
        Object next;
        ApmDiagnosticResult apmDiagnosticResultT;
        String str;
        if (this.n || !this.m || !((Boolean) this.d.invoke()).booleanValue() || (clientAPMConfig = this.a.l) == null || !this.b.a || !clientAPMConfig.getFileUpload().getEnabled()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = this.c.h().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            JSONObject jSONObject = (JSONObject) ((Pair) next).component2();
            if (b(jSONObject) && i(jSONObject) && d(jSONObject) && a(jSONObject) <= jElapsedRealtime) {
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null) {
            return;
        }
        File file = (File) pair.component1();
        JSONObject jSONObject2 = (JSONObject) pair.component2();
        String string = jSONObject2.getString("id");
        if (this.f.a) {
            try {
                xz8.G("file.prepare");
                Process.myPid();
                SystemClock.elapsedRealtime();
                string.getClass();
                xz8.A(string);
                Intrinsics.b(jSONObject2.optString("launch_id"), us.f4315i);
            } catch (Throwable unused) {
            }
        }
        er erVar = this.j;
        string.getClass();
        long jA = erVar.a(string);
        this.k = jElapsedRealtime + DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.c.f(string);
        try {
            try {
                try {
                    if (((Boolean) this.e.invoke(jSONObject2)).booleanValue()) {
                        if (!Intrinsics.b(jSONObject2.optString("launch_id"), us.f4315i)) {
                            this.l++;
                        }
                        this.c.m(string, new le(jA, 1));
                        long maxFileBytes = clientAPMConfig.getFileUpload().getMaxFileBytes();
                        Long lValueOf = Long.valueOf(maxFileBytes);
                        if (maxFileBytes <= 0) {
                            lValueOf = null;
                        }
                        File fileE = e(jSONObject2, lValueOf != null ? lValueOf.longValue() : PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED);
                        cr crVar = this.f;
                        if (fileE != null) {
                            if (crVar.a) {
                                try {
                                    xz8.G("file.archive");
                                    Process.myPid();
                                    SystemClock.elapsedRealtime();
                                    xz8.A(string);
                                    String name = fileE.getName();
                                    name.getClass();
                                    xz8.A(name);
                                    fileE.length();
                                } catch (Throwable unused2) {
                                }
                            }
                            try {
                                try {
                                    if (this.m && ((Boolean) this.d.invoke()).booleanValue()) {
                                        apmDiagnosticResultT = this.a.t(fileE, string, jSONObject2.optBoolean("crash") ? "diagnostic" : "stacktrace");
                                    } else {
                                        apmDiagnosticResultT = ApmDiagnosticResult.UNSENT;
                                    }
                                    fileE.delete();
                                    int i2 = fs.$EnumSwitchMapping$0[apmDiagnosticResultT.ordinal()];
                                    if (i2 != 1) {
                                        str = i2 != 2 ? null : "upload_busy";
                                    } else {
                                        str = "upload_failures";
                                    }
                                    int iOptInt = str != null ? jSONObject2.optInt(str) + 1 : 0;
                                    int i3 = es.$EnumSwitchMapping$0[apmDiagnosticResultT.ordinal()];
                                    if (i3 == 1 || i3 == 2) {
                                        this.c.i(file);
                                        er erVar2 = this.j;
                                        erVar2.getClass();
                                        erVar2.c.remove(string);
                                        if (this.f.a) {
                                            xz8.G("file.complete");
                                            Process.myPid();
                                            SystemClock.elapsedRealtime();
                                            xz8.A(string);
                                            apmDiagnosticResultT.toString();
                                        }
                                    } else if (i3 != 3) {
                                        if (i3 != 4) {
                                            if (i3 != 5) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        } else if (iOptInt >= 16) {
                                            this.c.i(file);
                                            er erVar3 = this.j;
                                            erVar3.getClass();
                                            erVar3.c.remove(string);
                                            if (this.f.a) {
                                                xz8.G("file.complete");
                                                Process.myPid();
                                                SystemClock.elapsedRealtime();
                                                xz8.A(string);
                                                apmDiagnosticResultT.toString();
                                            }
                                        }
                                        if (apmDiagnosticResultT == ApmDiagnosticResult.BUSY) {
                                            this.k = SystemClock.elapsedRealtime() + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                                        }
                                        if (str != null) {
                                            this.c.m(string, new ds(str, iOptInt, 0));
                                        }
                                        if (this.f.a) {
                                            xz8.G("file.retry");
                                            Process.myPid();
                                            SystemClock.elapsedRealtime();
                                            xz8.A(string);
                                            apmDiagnosticResultT.toString();
                                        }
                                    } else if (iOptInt >= 8) {
                                        this.c.i(file);
                                        er erVar4 = this.j;
                                        erVar4.getClass();
                                        erVar4.c.remove(string);
                                        if (this.f.a) {
                                            xz8.G("file.complete");
                                            Process.myPid();
                                            SystemClock.elapsedRealtime();
                                            xz8.A(string);
                                            apmDiagnosticResultT.toString();
                                        }
                                    } else {
                                        if (apmDiagnosticResultT == ApmDiagnosticResult.BUSY) {
                                            this.k = SystemClock.elapsedRealtime() + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                                        }
                                        if (str != null) {
                                            this.c.m(string, new ds(str, iOptInt, 0));
                                        }
                                        if (this.f.a) {
                                            xz8.G("file.retry");
                                            Process.myPid();
                                            SystemClock.elapsedRealtime();
                                            xz8.A(string);
                                            apmDiagnosticResultT.toString();
                                        }
                                    }
                                } finally {
                                    this.c.f(null);
                                }
                            } catch (Throwable th) {
                                fileE.delete();
                                throw th;
                            }
                        } else if (crVar.a) {
                            xz8.G("file.defer");
                            Process.myPid();
                            SystemClock.elapsedRealtime();
                            xz8.A(string);
                        }
                        return;
                    }
                    if (this.f.a) {
                        xz8.G("file.defer");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        xz8.A(string);
                    }
                } catch (Throwable unused3) {
                }
                this.c.f(null);
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            if (this.f.a) {
                xz8.G("file.failed");
                Process.myPid();
                SystemClock.elapsedRealtime();
                xz8.A(string);
            }
        }
    }

    public final boolean i(JSONObject jSONObject) {
        return Intrinsics.b(jSONObject.optString("launch_id"), us.f4315i) || this.l < 10;
    }
}
