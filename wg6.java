package defpackage;

import android.util.AtomicFile;
import androidx.core.app.NotificationCompat;
import com.crazymaple.apm.runtime.incident.InvalidIncidentEvidence;
import com.crazymaple.apm.runtime.recovery.ExitEvidenceDispatcher$Route;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wg6 extends lw4 {
    public static final wg6 c = new wg6("memory", 0);
    public static final wg6 d = new wg6("page_foreground", 1);
    public static final wg6 e = new wg6("stacks", 2);
    public static final wg6 f = new wg6("system_trace", 3);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wg6(String str, int i2) {
        super(str);
        this.b = i2;
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null) {
            jSONObject.put("android_exit_evidence", new JSONObject(jSONObject2.toString()));
        }
    }

    public static JSONObject d(JSONObject jSONObject, String str, boolean z, String str2) throws JSONException {
        jSONObject.getClass();
        str.getClass();
        str2.getClass();
        JSONObject jSONObjectPut = jSONObject.put("page", str).put("in_fg", z);
        if (str2.length() > 0) {
            jSONObjectPut.put("activity", str2);
        }
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    public static JSONObject e(zq zqVar) {
        if (zqVar.c <= 0 || StringsKt.V(zqVar.b) || StringsKt.V(zqVar.a)) {
            throw new InvalidIncidentEvidence("invalid_identity");
        }
        FileInputStream fileInputStreamOpenRead = new AtomicFile(zqVar.f).openRead();
        try {
            fileInputStreamOpenRead.getClass();
            byte[] bArrG = e94.G(fileInputStreamOpenRead, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
            fileInputStreamOpenRead.close();
            if (bArrG == null) {
                throw new InvalidIncidentEvidence("oversized");
            }
            try {
                return new JSONObject(new String(bArrG, Charsets.UTF_8));
            } catch (JSONException unused) {
                throw new InvalidIncidentEvidence("invalid_json");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(fileInputStreamOpenRead, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.lw4
    public List a() {
        switch (this.b) {
            case 2:
                return cd1.i(yp.a("crash"), yp.a("anr"), yp.a("stacks"), yp.a("main_looper"));
            case 3:
                return a.b(yp.a("system_trace"));
            default:
                return super.a();
        }
    }

    @Override // defpackage.lw4
    public final void b(gw4 gw4Var) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject jSONObjectOptJSONObject2;
        Object next;
        ExitEvidenceDispatcher$Route exitEvidenceDispatcher$Route;
        JSONObject jSONObjectOptJSONObject3;
        int i2 = this.b;
        as4 as4Var = as4.b;
        switch (i2) {
            case 0:
                JSONArray jSONArray = gw4Var.f;
                JSONObject jSONObject = gw4Var.d;
                if (jSONArray != null) {
                    jSONObject.put("resource_samples", jSONArray);
                    as4Var.getClass();
                    EventEnvelope eventEnvelopeD = as4.d(jSONObject);
                    JSONObject jSONObjectPut = (eventEnvelopeD != null ? new JSONObject(eventEnvelopeD.getPropertiesJson()) : new JSONObject()).put("memory_sample_status", "unavailable");
                    if (jSONArray.length() > 0) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(jSONArray.length() - 1);
                        if (jSONObject2.optBoolean("cpu_sample_ready")) {
                            jSONObjectPut.put("cpu_usage", jSONObject2.getDouble("process_cpu_percent"));
                        }
                        if (jSONObject2.has("memory_footprint_mb")) {
                            jSONObjectPut.put("memory_sample_status", "captured").put("memory_footprint_mb", jSONObject2.getDouble("memory_footprint_mb")).put("memory_sample_elapsed_ms", jSONObject2.optLong("memory_sample_elapsed_ms"));
                        }
                        jSONObjectPut.put("resource_sample_elapsed_ms", jSONObject2.optLong("captured_elapsed_ms"));
                    }
                    jSONObjectPut.getClass();
                    as4.e(jSONObject, jSONObjectPut);
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("crash_evidence");
                if (jSONObjectOptJSONObject4 == null) {
                    jSONObjectOptJSONObject4 = jSONObject.optJSONObject("anr_evidence");
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject(NotificationCompat.CATEGORY_EVENT) : null;
                if (jSONObjectOptJSONObject5 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject("device")) == null) {
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                for (String str : cd1.i("freeMemory", "totalMemory")) {
                    if (jSONObjectOptJSONObject.has(str)) {
                        jSONObject3.put(str, jSONObjectOptJSONObject.get(str));
                    }
                }
                if (jSONObject3.length() > 0) {
                    jSONObject.put("captured_memory", jSONObject3);
                    return;
                }
                return;
            case 1:
                JSONObject jSONObject4 = gw4Var.d;
                as4Var.getClass();
                jSONObject4.getClass();
                EventEnvelope eventEnvelopeD2 = as4.d(jSONObject4);
                JSONObject jSONObject5 = eventEnvelopeD2 != null ? new JSONObject(eventEnvelopeD2.getPropertiesJson()) : new JSONObject();
                JSONObject jSONObjectOptJSONObject6 = jSONObject4.optJSONObject("crash_evidence");
                if (jSONObjectOptJSONObject6 == null) {
                    jSONObjectOptJSONObject6 = jSONObject4.optJSONObject("anr_evidence");
                }
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optJSONObject(NotificationCompat.CATEGORY_EVENT) : null;
                if (jSONObject5.has("page")) {
                    jSONObject4.put("page", jSONObject5.get("page"));
                } else if (jSONObjectOptJSONObject7 != null && (strOptString = jSONObjectOptJSONObject7.optString("context")) != null) {
                    String str2 = strOptString.length() > 0 ? strOptString : null;
                    if (str2 != null) {
                        jSONObject4.put("page", str2);
                    }
                }
                if (jSONObject5.has("in_fg")) {
                    jSONObject4.put("in_fg", jSONObject5.get("in_fg"));
                    return;
                } else {
                    if (jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject7.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP)) == null || !jSONObjectOptJSONObject2.has("inForeground")) {
                        return;
                    }
                    jSONObject4.put("in_fg", jSONObjectOptJSONObject2.get("inForeground"));
                    return;
                }
            case 2:
                en5 en5Var = gw4Var.e;
                JSONObject jSONObject6 = gw4Var.d;
                if (en5Var == null) {
                    return;
                }
                Map map = en5Var.l;
                Map map2 = en5Var.f2697h;
                List list = en5Var.g;
                List list2 = en5Var.e;
                List list3 = list2;
                ArrayList arrayList = new ArrayList(dd1.o(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(new JSONArray((Collection) it.next()));
                }
                JSONObject jSONObjectPut2 = jSONObject6.put("samples", new JSONArray((Collection) arrayList));
                IntRange intRangeG = cd1.g(list2);
                ArrayList arrayList2 = new ArrayList(dd1.o(intRangeG, 10));
                e05 it2 = intRangeG.iterator();
                while (it2.c) {
                    Integer num = (Integer) CollectionsKt.R(it2.nextInt(), list);
                    arrayList2.add(Integer.valueOf(num != null ? num.intValue() : 1));
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("sample_counts", new JSONArray((Collection) arrayList2)).put("sample_encoding", "consecutive_rle_v1").put("representative_stack", new JSONArray((Collection) tv.Y(list2, list))).put("representative_stack_method", "weighted_most_frequent_call_path");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it3 = list2.iterator();
                int i3 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        Iterator it4 = linkedHashMap.entrySet().iterator();
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (it4.hasNext()) {
                                long jLongValue = ((Number) ((Map.Entry) next).getValue()).longValue();
                                do {
                                    Object next2 = it4.next();
                                    long jLongValue2 = ((Number) ((Map.Entry) next2).getValue()).longValue();
                                    if (jLongValue < jLongValue2) {
                                        next = next2;
                                        jLongValue = jLongValue2;
                                    }
                                } while (it4.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        Map.Entry entry = (Map.Entry) next;
                        List list4 = entry != null ? (List) entry.getKey() : null;
                        if (list4 == null) {
                            list4 = EmptyList.INSTANCE;
                        }
                        jSONObjectPut3.put("culprit_stack", new JSONArray((Collection) list4)).put("culprit_method", "weighted_non_framework_call_path_candidate").put("all_threads_status", en5Var.k).put("all_threads_complete", false).put("all_threads_count", map2.size());
                        if (!map2.isEmpty()) {
                            jSONObject6.put("all_threads", new JSONObject(map2)).put("all_threads_capture_stage", "after_report_admission");
                        }
                        if (map.isEmpty()) {
                            return;
                        }
                        jSONObject6.put("main_looper", new JSONObject(map));
                        return;
                    }
                    Object next3 = it3.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        cd1.n();
                        throw null;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : (List) next3) {
                        String strA0 = StringsKt.a0(StringsKt.x0((String) obj).toString(), "at ");
                        List listI = cd1.i("java.", "javax.", "android.", "com.android.", "dalvik.", "sun.");
                        Iterator it5 = it3;
                        if ((listI instanceof Collection) && listI.isEmpty()) {
                            arrayList3.add(obj);
                            break;
                            break;
                        }
                        Iterator it6 = listI.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                arrayList3.add(obj);
                                break;
                            }
                            Iterator it7 = it6;
                            if (d.y(strA0, (String) it6.next(), false)) {
                                break;
                            } else {
                                it6 = it7;
                            }
                        }
                        it3 = it5;
                    }
                    Iterator it8 = it3;
                    if (!arrayList3.isEmpty()) {
                        Long l = (Long) linkedHashMap.get(arrayList3);
                        long jLongValue3 = l != null ? l.longValue() : 0L;
                        Integer num2 = (Integer) CollectionsKt.R(i3, list);
                        int iIntValue = num2 != null ? num2.intValue() : 1;
                        if (iIntValue < 1) {
                            iIntValue = 1;
                        }
                        linkedHashMap.put(arrayList3, Long.valueOf(jLongValue3 + ((long) iIntValue)));
                    }
                    i3 = i4;
                    it3 = it8;
                }
                break;
            default:
                JSONObject jSONObject7 = gw4Var.d;
                JSONObject jSONObjectOptJSONObject8 = jSONObject7.optJSONObject("android_exit_evidence");
                if (jSONObjectOptJSONObject8 != null) {
                    if (jSONObjectOptJSONObject8.has("trace_base64") || ((jSONObjectOptJSONObject3 = jSONObject7.optJSONObject("attachment_refs")) != null && jSONObjectOptJSONObject3.has("exit_trace_base64"))) {
                        int iOptInt = jSONObjectOptJSONObject8.optInt("reason");
                        if (iOptInt == 3) {
                            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.LOW_MEMORY;
                        } else if (iOptInt == 4) {
                            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.JAVA_CRASH;
                        } else if (iOptInt != 5) {
                            exitEvidenceDispatcher$Route = iOptInt != 6 ? ExitEvidenceDispatcher$Route.OTHER : ExitEvidenceDispatcher$Route.ANR;
                        } else {
                            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.NATIVE_CRASH;
                        }
                        int i5 = se3.$EnumSwitchMapping$0[exitEvidenceDispatcher$Route.ordinal()];
                        jSONObjectOptJSONObject8.put("trace_format", i5 != 2 ? i5 != 3 ? "unknown" : "anr_trace" : "native_tombstone");
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
