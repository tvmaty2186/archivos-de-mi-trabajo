package defpackage;

import android.util.AtomicFile;
import com.crazymaple.apm.runtime.recovery.ExitEvidenceDispatcher$Route;
import com.crazymaple.apm.transport.c;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gh7 extends lw4 {
    public final c b;
    public final Function0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh7(c cVar, Function0 function0) {
        super("optional_evidence");
        function0.getClass();
        this.b = cVar;
        this.c = function0;
    }

    @Override // defpackage.lw4
    public final List a() {
        return a.b(yp.a("profiling"));
    }

    @Override // defpackage.lw4
    public final void b(gw4 gw4Var) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectE = gw4Var.e();
        if (jSONObjectE.has("profiling_trace_base64") || ((jSONObjectOptJSONObject = jSONObjectE.optJSONObject("attachment_refs")) != null && jSONObjectOptJSONObject.has("profiling_trace_base64"))) {
            gw4Var.e().put("profiling_status", "captured");
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01c2 A[PHI: r16
      0x01c2: PHI (r16v2 long) = (r16v1 long), (r16v3 long) binds: [B:78:0x01cd, B:73:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c() {
        wp wpVar;
        int i2;
        ArrayList arrayList;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        long j;
        long jOptLong;
        ExitEvidenceDispatcher$Route exitEvidenceDispatcher$Route;
        Object objM806constructorimpl;
        c cVar = this.b;
        if (cVar == null || (wpVar = (wp) this.c.invoke()) == null) {
            return;
        }
        synchronized (wpVar) {
            try {
                wpVar.a();
                File[] fileArrListFiles = wpVar.a.listFiles(new l(2));
                i2 = 0;
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList2 = new ArrayList(fileArrListFiles.length);
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    name.getClass();
                    if (d.o(name, ".bak", false)) {
                        File file2 = wpVar.a;
                        String name2 = file.getName();
                        name2.getClass();
                        file = new File(file2, StringsKt.b0(name2, ".bak"));
                    }
                    arrayList2.add(file);
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    if (hashSet.add(((File) obj).getName())) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList();
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    int i5 = i4 + 1;
                    File file3 = (File) arrayList3.get(i4);
                    try {
                        px8 px8Var = Result.Companion;
                        File file4 = wpVar.a;
                        StringBuilder sb = new StringBuilder();
                        file3.getClass();
                        sb.append(vm3.m(file3));
                        sb.append(".json");
                        byte[] fully = new AtomicFile(new File(file4, sb.toString())).readFully();
                        fully.getClass();
                        objM806constructorimpl = Result.m806constructorimpl(new Pair(file3, Long.valueOf(new JSONObject(new String(fully, Charsets.UTF_8)).getLong("modified_at_ms"))));
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                    }
                    if (Result.m812isFailureimpl(objM806constructorimpl)) {
                        objM806constructorimpl = null;
                    }
                    Pair pair = (Pair) objM806constructorimpl;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                    i4 = i5;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj2 = arrayList.get(i2);
            i2++;
            Pair pair2 = (Pair) obj2;
            File file5 = (File) pair2.component1();
            long jLongValue = ((Number) pair2.component2()).longValue();
            List listH = cVar.h();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listH) {
                JSONObject jSONObject2 = (JSONObject) ((Pair) obj3).component2();
                if (jSONObject2.optBoolean("ready") && !jSONObject2.has("profiling_trace_base64") && ((jSONObjectOptJSONObject = jSONObject2.optJSONObject("attachment_refs")) == null || !jSONObjectOptJSONObject.has("profiling_trace_base64"))) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("android_exit_evidence");
                    as4.b.getClass();
                    EventEnvelope eventEnvelopeD = as4.d(jSONObject2);
                    if (Intrinsics.b(jSONObject2.optString("incident_type"), "anr")) {
                        jOptLong = jSONObject2.optLong("occurred_at_ms");
                        j = 0;
                    } else {
                        if (jSONObjectOptJSONObject2 != null) {
                            j = 0;
                            int iOptInt = jSONObjectOptJSONObject2.optInt("reason", -1);
                            if (iOptInt == 3) {
                                exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.LOW_MEMORY;
                            } else if (iOptInt == 4) {
                                exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.JAVA_CRASH;
                            } else if (iOptInt != 5) {
                                exitEvidenceDispatcher$Route = iOptInt != 6 ? ExitEvidenceDispatcher$Route.OTHER : ExitEvidenceDispatcher$Route.ANR;
                            } else {
                                exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.NATIVE_CRASH;
                            }
                            if (exitEvidenceDispatcher$Route == ExitEvidenceDispatcher$Route.ANR) {
                                if (jSONObjectOptJSONObject2 != null) {
                                    jOptLong = jSONObjectOptJSONObject2.optLong("timestamp_ms");
                                } else {
                                    jOptLong = j;
                                }
                            }
                        } else {
                            j = 0;
                        }
                        if (jSONObject2.has("anr_evidence")) {
                            jOptLong = jSONObject2.optLong("duration_ms") + (eventEnvelopeD != null ? eventEnvelopeD.getEventTimeUnixMs() : j);
                        } else {
                            jOptLong = j;
                        }
                    }
                    if (jOptLong > j && jLongValue >= jOptLong && jLongValue - jOptLong <= ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
                        arrayList4.add(obj3);
                    }
                }
            }
            Pair pair3 = (Pair) CollectionsKt.f0(arrayList4);
            if (pair3 != null && (jSONObject = (JSONObject) pair3.getSecond()) != null) {
                FileInputStream fileInputStreamOpenRead = new AtomicFile(file5).openRead();
                try {
                    fileInputStreamOpenRead.getClass();
                    byte[] bArrG = e94.G(fileInputStreamOpenRead, 2097152);
                    fileInputStreamOpenRead.close();
                    if (bArrG == null) {
                        continue;
                    } else {
                        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                        String string = jSONObject.getString("id");
                        string.getClass();
                        cVar.m(string, new t97(6, bArrG, ref$BooleanRef));
                        if (ref$BooleanRef.element) {
                            synchronized (wpVar) {
                                file5.getClass();
                                if (!Intrinsics.b(file5.getCanonicalFile().getParentFile(), wpVar.a.getCanonicalFile())) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                new AtomicFile(file5).delete();
                                new AtomicFile(new File(wpVar.a, vm3.m(file5).concat(".json"))).delete();
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        l8c.b(fileInputStreamOpenRead, th3);
                        throw th4;
                    }
                }
            }
        }
    }
}
