package com.crazymaple.apm.runtime.incident;

import android.os.Process;
import android.os.SystemClock;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.crazymaple.apm.transport.c;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.crazymaple.eventtracking.apm.StabilityConfig;
import defpackage.as4;
import defpackage.cb;
import defpackage.cd1;
import defpackage.cr;
import defpackage.dd1;
import defpackage.dn5;
import defpackage.e05;
import defpackage.en5;
import defpackage.fr;
import defpackage.gq;
import defpackage.hya;
import defpackage.jg8;
import defpackage.kw4;
import defpackage.lq;
import defpackage.oz;
import defpackage.tb9;
import defpackage.tv;
import defpackage.wg6;
import defpackage.xj6;
import defpackage.xz8;
import defpackage.ya;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final gq a;
    public final c b;
    public final File c;
    public final String d;
    public final lq e;
    public final lq f;
    public final ya g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f739i;
    public final long j;
    public final kw4 k;
    public final cr l;
    public JSONObject m;
    public final long n;
    public final long o;
    public final LinkedHashMap p;
    public final LinkedHashSet q;
    public final LinkedHashSet r;
    public final LinkedHashMap s;

    public a(gq gqVar, c cVar, File file, String str, boolean z, lq lqVar, lq lqVar2, ya yaVar, Function1 function1, long j, kw4 kw4Var) {
        ApmLagReportPipeline$2 apmLagReportPipeline$2 = new ApmLagReportPipeline$2(gqVar);
        gqVar.getClass();
        cVar.getClass();
        file.getClass();
        str.getClass();
        this.a = gqVar;
        this.b = cVar;
        this.c = file;
        this.d = str;
        this.e = lqVar;
        this.f = lqVar2;
        this.g = yaVar;
        this.f738h = function1;
        this.f739i = apmLagReportPipeline$2;
        this.j = j;
        this.k = kw4Var;
        this.l = new cr(z);
        this.m = new JSONObject();
        this.n = System.currentTimeMillis();
        this.o = SystemClock.elapsedRealtime();
        this.p = new LinkedHashMap();
        this.q = new LinkedHashSet();
        this.r = new LinkedHashSet();
        this.s = new LinkedHashMap();
    }

    public final void a(String str) {
        Object obj;
        Object next;
        JSONObject jSONObject;
        str.getClass();
        this.p.remove(str);
        this.q.remove(str);
        this.r.remove(str);
        Pair pair = (Pair) this.s.remove(str);
        File file = this.c;
        int i2 = 0;
        if (pair != null) {
            String str2 = (String) pair.component1();
            long jLongValue = ((Number) pair.component2()).longValue();
            JSONObject jSONObjectOptJSONObject = this.m.optJSONObject("suppressed");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(str2);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            IntRange intRangeJ = jg8.j(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
            e05 it = intRangeJ.iterator();
            while (it.c) {
                arrayList.add(Long.valueOf(jSONArrayOptJSONArray.optLong(it.nextInt())));
            }
            ArrayList arrayListR0 = CollectionsKt.r0(arrayList);
            if (arrayListR0.remove(Long.valueOf(jLongValue))) {
                if (arrayListR0.isEmpty()) {
                    jSONObjectOptJSONObject.remove(str2);
                } else {
                    jSONObjectOptJSONObject.put(str2, new JSONArray((Collection) arrayListR0));
                }
                this.m.put("suppressed", jSONObjectOptJSONObject);
                Regex regex = c.n;
                String string = this.m.toString();
                string.getClass();
                xj6.v(file, string);
                this.g.invoke(str2, -1);
            }
        }
        c cVar = this.b;
        Iterator it2 = cVar.h().iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.b(((JSONObject) ((Pair) next).getSecond()).optString("id"), str));
        Pair pair2 = (Pair) next;
        if (pair2 == null || (jSONObject = (JSONObject) pair2.getSecond()) == null || !jSONObject.optBoolean("ready")) {
            JSONArray jSONArrayOptJSONArray2 = this.m.optJSONArray("reports");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            IntRange intRangeJ2 = jg8.j(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList2 = new ArrayList(dd1.o(intRangeJ2, 10));
            e05 it3 = intRangeJ2.iterator();
            while (it3.c) {
                arrayList2.add(jSONArrayOptJSONArray2.getJSONObject(it3.nextInt()));
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                if (!Intrinsics.b(((JSONObject) obj2).optString("id"), str)) {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList3.size() != jSONArrayOptJSONArray2.length()) {
                this.m.put("reports", new JSONArray((Collection) arrayList3));
                Regex regex2 = c.n;
                String string2 = this.m.toString();
                string2.getClass();
                xj6.v(file, string2);
            }
            for (Object obj3 : cVar.h()) {
                Pair pair3 = (Pair) obj3;
                if (Intrinsics.b(((JSONObject) pair3.getSecond()).optString("id"), str) && !((JSONObject) pair3.getSecond()).optBoolean("ready")) {
                    obj = obj3;
                    break;
                }
            }
            Pair pair4 = (Pair) obj;
            if (pair4 != null) {
                cVar.i((File) pair4.getFirst());
            }
        }
    }

    public final void b(en5 en5Var, String str, fr frVar, String str2) {
        en5 en5Var2;
        String str3;
        long j;
        ApmLagReportPipeline$Admission apmLagReportPipeline$Admission;
        dn5 dn5VarA;
        int i2;
        int i3;
        ApmLagReportPipeline$Admission apmLagReportPipeline$Admission2;
        ApmLagReportPipeline$Admission apmLagReportPipeline$Admission3;
        en5Var.getClass();
        str.getClass();
        str2.getClass();
        if (this.r.contains(en5Var.c())) {
            if (en5Var.g()) {
                this.r.remove(en5Var.c());
                this.s.remove(en5Var.c());
                return;
            }
            return;
        }
        JSONObject jSONObjectPut = (JSONObject) this.p.get(en5Var.c());
        String str4 = "lag";
        if (jSONObjectPut == null) {
            String strU = CollectionsKt.U(tv.Y(en5Var.i(), en5Var.h()), "\n", null, null, null, 62);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = strU.getBytes(Charsets.UTF_8);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            bArrDigest.getClass();
            String strE = oz.E(bArrDigest, "", new cb(14), 30);
            wg6 wg6Var = wg6.d;
            JSONObject jSONObjectC = c(en5Var, "lag", strE);
            wg6Var.getClass();
            JSONObject jSONObjectD = wg6.d(jSONObjectC, str, true, str2);
            as4 as4Var = as4.b;
            gq gqVar = this.a;
            String strC = en5Var.c();
            long jE = en5Var.e();
            as4Var.getClass();
            EventEnvelope eventEnvelopeC = as4.c(gqVar, strC, "lag_report", jSONObjectD, jE, frVar);
            boolean zBooleanValue = ((Boolean) this.f739i.invoke(eventEnvelopeC)).booleanValue();
            Long lValueOf = null;
            if (zBooleanValue) {
                j = 86400000;
                String strC2 = en5Var.c();
                long jElapsedRealtime = (SystemClock.elapsedRealtime() + this.n) - this.o;
                JSONArray jSONArrayOptJSONArray = this.m.optJSONArray("reports");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                IntRange intRangeJ = jg8.j(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
                e05 it = intRangeJ.iterator();
                while (it.c) {
                    arrayList.add(jSONArrayOptJSONArray.getJSONObject(it.nextInt()));
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    int i5 = size;
                    Object obj = arrayList.get(i4);
                    int i6 = i4 + 1;
                    long jOptLong = jElapsedRealtime - ((JSONObject) obj).optLong("time");
                    if (0 <= jOptLong && jOptLong < 86400000) {
                        arrayList2.add(obj);
                    }
                    size = i5;
                    i4 = i6;
                }
                ClientAPMConfig clientAPMConfig = this.a.l;
                StabilityConfig stabilityConfig = clientAPMConfig != null ? clientAPMConfig.getStabilityConfig() : null;
                int iD = (stabilityConfig == null || !stabilityConfig.hasDupStackLimit24H()) ? 3 : jg8.d(stabilityConfig.getDupStackLimit24H(), 0, 100);
                int iD2 = (stabilityConfig == null || !stabilityConfig.hasDailyReportLimit()) ? 100 : jg8.d(stabilityConfig.getDailyReportLimit(), 0, 1000);
                if (arrayList2.isEmpty()) {
                    i2 = 0;
                } else {
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList2.get(i7);
                        i7++;
                        int i9 = size2;
                        if (Intrinsics.b(((JSONObject) obj2).optString("fingerprint"), strE) && (i8 = i8 + 1) < 0) {
                            cd1.m();
                            throw null;
                        }
                        size2 = i9;
                    }
                    i2 = i8;
                }
                if (i2 >= iD) {
                    apmLagReportPipeline$Admission2 = ApmLagReportPipeline$Admission.DUPLICATE;
                } else {
                    if (arrayList2.isEmpty()) {
                        i3 = 0;
                    } else {
                        int size3 = arrayList2.size();
                        i3 = 0;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj3 = arrayList2.get(i10);
                            i10++;
                            int i11 = size3;
                            if (((JSONObject) obj3).optLong("time") / 86400000 == jElapsedRealtime / 86400000 && (i3 = i3 + 1) < 0) {
                                cd1.m();
                                throw null;
                            }
                            size3 = i11;
                        }
                    }
                    apmLagReportPipeline$Admission2 = i3 >= iD2 ? ApmLagReportPipeline$Admission.DAILY_LIMIT : ApmLagReportPipeline$Admission.ADMITTED;
                }
                boolean z = apmLagReportPipeline$Admission2 != ApmLagReportPipeline$Admission.ADMITTED;
                if (this.l.a) {
                    try {
                        xz8.G("lag.quota");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        if (arrayList2.isEmpty()) {
                            apmLagReportPipeline$Admission3 = apmLagReportPipeline$Admission2;
                        } else {
                            int size4 = arrayList2.size();
                            apmLagReportPipeline$Admission3 = apmLagReportPipeline$Admission2;
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < size4) {
                                try {
                                    Object obj4 = arrayList2.get(i12);
                                    int i14 = i12 + 1;
                                    if (Intrinsics.b(((JSONObject) obj4).optString("fingerprint"), strE) && (i13 = i13 + 1) < 0) {
                                        cd1.m();
                                        throw null;
                                    }
                                    i12 = i14;
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            int size5 = arrayList2.size();
                            int i15 = 0;
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj5 = arrayList2.get(i16);
                                i16++;
                                int i17 = size5;
                                if (((JSONObject) obj5).optLong("time") / 86400000 == jElapsedRealtime / 86400000 && (i15 = i15 + 1) < 0) {
                                    cd1.m();
                                    throw null;
                                }
                                size5 = i17;
                            }
                        }
                    } catch (Throwable unused2) {
                        apmLagReportPipeline$Admission3 = apmLagReportPipeline$Admission2;
                    }
                } else {
                    apmLagReportPipeline$Admission3 = apmLagReportPipeline$Admission2;
                }
                JSONArray jSONArray = new JSONArray((Collection) arrayList2);
                if (!z) {
                    jSONArray.put(new JSONObject().put("id", strC2).put("time", jElapsedRealtime).put("fingerprint", strE));
                }
                this.m.put("reports", jSONArray);
                Regex regex = c.n;
                File file = this.c;
                String string = this.m.toString();
                string.getClass();
                xj6.v(file, string);
                apmLagReportPipeline$Admission = apmLagReportPipeline$Admission3;
            } else {
                j = 86400000;
                apmLagReportPipeline$Admission = null;
            }
            boolean z2 = apmLagReportPipeline$Admission == ApmLagReportPipeline$Admission.ADMITTED;
            dn5 dn5VarA2 = en5Var.a();
            if (dn5VarA2 != null) {
                dn5VarA2.a(z2);
            }
            if (this.l.a) {
                try {
                    xz8.G("lag.selection");
                    Process.myPid();
                    SystemClock.elapsedRealtime();
                } catch (Throwable unused3) {
                }
            }
            if (!zBooleanValue) {
                if (en5Var.g()) {
                    return;
                }
                this.r.add(en5Var.c());
                return;
            }
            if (!z2) {
                if (apmLagReportPipeline$Admission == ApmLagReportPipeline$Admission.DUPLICATE) {
                    long jElapsedRealtime2 = (SystemClock.elapsedRealtime() + this.n) - this.o;
                    JSONObject jSONObjectOptJSONObject = this.m.optJSONObject("suppressed");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    itKeys.getClass();
                    for (String str5 : kotlin.sequences.a.n(tb9.c(itKeys))) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(str5);
                        if (jSONArrayOptJSONArray2 == null) {
                            jSONArrayOptJSONArray2 = new JSONArray();
                        }
                        IntRange intRangeJ2 = jg8.j(0, jSONArrayOptJSONArray2.length());
                        ArrayList arrayList3 = new ArrayList(dd1.o(intRangeJ2, 10));
                        e05 it2 = intRangeJ2.iterator();
                        while (it2.c) {
                            arrayList3.add(Long.valueOf(jSONArrayOptJSONArray2.optLong(it2.nextInt())));
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int size6 = arrayList3.size();
                        int i18 = 0;
                        while (i18 < size6) {
                            Object obj6 = arrayList3.get(i18);
                            i18++;
                            long jLongValue = jElapsedRealtime2 - ((Number) obj6).longValue();
                            if (0 <= jLongValue && jLongValue < j) {
                                arrayList4.add(obj6);
                            }
                        }
                        JSONArray jSONArray2 = new JSONArray((Collection) arrayList4);
                        if (jSONArray2.length() == 0) {
                            jSONObjectOptJSONObject.remove(str5);
                        } else {
                            jSONObjectOptJSONObject.put(str5, jSONArray2);
                        }
                    }
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray(strE);
                    if (jSONArrayOptJSONArray3 == null) {
                        jSONArrayOptJSONArray3 = new JSONArray();
                    }
                    jSONArrayOptJSONArray3.put(jElapsedRealtime2);
                    jSONObjectOptJSONObject.put(strE, jSONArrayOptJSONArray3);
                    if (jSONObjectOptJSONObject.length() > 100) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        itKeys2.getClass();
                        String str6 = (String) kotlin.sequences.a.g(tb9.c(itKeys2));
                        if (str6 != null) {
                            jSONObjectOptJSONObject.remove(str6);
                        }
                    }
                    this.m.put("suppressed", jSONObjectOptJSONObject);
                    Regex regex2 = c.n;
                    File file2 = this.c;
                    String string2 = this.m.toString();
                    string2.getClass();
                    xj6.v(file2, string2);
                    this.g.invoke(strE, 1);
                    lValueOf = Long.valueOf(jElapsedRealtime2);
                }
                Long l = lValueOf;
                if (en5Var.g()) {
                    return;
                }
                this.r.add(en5Var.c());
                if (l != null) {
                    this.s.put(en5Var.c(), new Pair(strE, l));
                    return;
                }
                return;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectPut2 = new JSONObject().put("id", en5Var.c()).put("launch_id", this.d);
            String strEncodeToString = Base64.encodeToString(eventEnvelopeC.toByteArray(), 2);
            strEncodeToString.getClass();
            str3 = NotificationCompat.CATEGORY_EVENT;
            jSONObjectPut = jSONObjectPut2.put(str3, strEncodeToString).put("session_start_ms", this.j).put("heartbeat_window_id", en5Var.c()).put("incident_type", "lag").put("ready", false).put("all_threads", jSONObject).put("fingerprint", strE);
            this.p.put(en5Var.c(), jSONObjectPut);
            if (en5Var.g() || !((dn5VarA = en5Var.a()) == null || dn5VarA.c())) {
                en5Var2 = en5Var;
            } else {
                en5Var2 = en5Var;
                this.f738h.invoke(en5Var2);
            }
        } else {
            en5Var2 = en5Var;
            str3 = NotificationCompat.CATEGORY_EVENT;
        }
        if (en5Var2.g() && en5Var2.b() >= en5Var2.f().b()) {
            str4 = "freeze_recovered";
        }
        String string3 = jSONObjectPut.getString(str3);
        string3.getClass();
        EventEnvelope from = EventEnvelope.parseFrom(Base64.decode(string3, 2));
        from.getClass();
        JSONObject jSONObject2 = new JSONObject(from.getPropertiesJson());
        JSONArray jSONArray3 = (JSONArray) this.e.invoke(Long.valueOf(en5Var2.e()));
        wg6 wg6Var2 = wg6.d;
        String string4 = jSONObjectPut.getString("fingerprint");
        string4.getClass();
        JSONObject jSONObjectC2 = c(en5Var2, str4, string4);
        String strOptString = jSONObject2.optString("page");
        strOptString.getClass();
        boolean zOptBoolean = jSONObject2.optBoolean("in_fg");
        String strOptString2 = jSONObject2.optString("activity");
        strOptString2.getClass();
        wg6Var2.getClass();
        JSONObject jSONObjectD2 = wg6.d(jSONObjectC2, strOptString, zOptBoolean, strOptString2);
        as4.b.getClass();
        as4.e(jSONObjectPut, jSONObjectD2);
        jSONObjectPut.put("duration_ms", en5Var2.b()).put("freeze_ms", en5Var2.f().b()).put("session_end_ms", en5Var2.b() + en5Var2.e()).put("ready", en5Var2.g());
        if (en5Var2.g()) {
            jSONObjectPut.put("ready_at_ms", System.currentTimeMillis());
        }
        boolean zQ = hya.q(jSONObjectPut, en5Var2, jSONArray3, this.k, this.q.contains(en5Var2.c()));
        if (zQ) {
            this.q.add(en5Var2.c());
        }
        if (zQ) {
            if (en5Var2.g()) {
                if (this.l.a) {
                    try {
                        xz8.G("lag.ready");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                    } catch (Throwable unused4) {
                    }
                }
                this.p.remove(en5Var2.c());
                this.q.remove(en5Var2.c());
                this.f.invoke(jSONObjectPut);
                return;
            }
            return;
        }
        this.p.remove(en5Var2.c());
        this.q.remove(en5Var2.c());
        if (!en5Var2.g()) {
            this.r.add(en5Var2.c());
        }
        if (this.l.a) {
            try {
                xz8.G("lag.evicted");
                Process.myPid();
                SystemClock.elapsedRealtime();
            } catch (Throwable unused5) {
            }
        }
    }

    public final JSONObject c(en5 en5Var, String str, String str2) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectPut = new JSONObject().put("launch_id", this.d).put("lag_type", str).put("duration_ms", en5Var.b()).put("heartbeat_window_id", en5Var.c()).put("threshold_ms", str.equals("lag") ? en5Var.f().d() : en5Var.f().b());
        e05 it = cd1.g(en5Var.i()).iterator();
        int i2 = 0;
        int iIntValue = 0;
        while (it.c) {
            Integer num = (Integer) CollectionsKt.R(it.nextInt(), en5Var.h());
            iIntValue += num != null ? num.intValue() : 1;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("sample_count", iIntValue).put("sample_interval_ms", en5Var.f().e()).put("evidence_source", "android_main_thread_heartbeat").put("duration_measurement", "heartbeat_wait_lower_bound").put("heartbeat_interval_ms", en5Var.f().c() / 2).put("monitor_delayed", en5Var.d()).put("stack_hash", str2);
        JSONObject jSONObjectOptJSONObject = this.m.optJSONObject("suppressed");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(str2)) != null) {
            long jElapsedRealtime = (SystemClock.elapsedRealtime() + this.n) - this.o;
            Iterable iterableJ = jg8.j(0, jSONArrayOptJSONArray.length());
            if (!(iterableJ instanceof Collection) || !((Collection) iterableJ).isEmpty()) {
                e05 it2 = iterableJ.iterator();
                while (it2.c) {
                    long jOptLong = jElapsedRealtime - jSONArrayOptJSONArray.optLong(it2.nextInt());
                    if (0 <= jOptLong && jOptLong < 86400000 && (i2 = i2 + 1) < 0) {
                        cd1.m();
                        throw null;
                    }
                }
            }
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("repeat_suppressed_count", i2).put("memory_sample_status", "unavailable");
        jSONObjectPut3.getClass();
        return jSONObjectPut3;
    }
}
