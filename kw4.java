package defpackage;

import android.os.Process;
import android.os.SystemClock;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.crazymaple.apm.crash.b;
import com.crazymaple.apm.runtime.incident.InvalidIncidentEvidence;
import com.crazymaple.apm.runtime.recovery.ExitEvidenceDispatcher$Route;
import com.crazymaple.apm.transport.c;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class kw4 {
    public final gq a;
    public final ts b;
    public final String c;
    public final us d;
    public final zr e;
    public final cr f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gh7 f3532i;

    public kw4(gq gqVar, ts tsVar, String str, us usVar, File file, zr zrVar, cr crVar) {
        gqVar.getClass();
        str.getClass();
        this.a = gqVar;
        this.b = tsVar;
        this.c = str;
        this.d = usVar;
        this.e = zrVar;
        this.f = crVar;
        c cVarK = gqVar.k();
        this.g = cVarK;
        this.f3531h = a.b(new jx1(file, 26));
        this.f3532i = new gh7(cVarK, new jx1(this, 27));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x014f  */
    public final void a() {
        Object obj;
        Iterable<zq> iterable;
        Object objH;
        zq zqVar;
        boolean z;
        String str;
        Object obj2;
        Pair pair;
        boolean zBooleanValue;
        Object objM806constructorimpl;
        String str2 = "anr_incident_id";
        b bVar = this.b.d;
        if (bVar == null) {
            return;
        }
        yq yqVar = bVar.e;
        if (yqVar == null) {
            iterable = EmptyList.INSTANCE;
            obj = null;
        } else {
            com.crazymaple.apm.crash.c cVar = yqVar.q;
            if (cVar == null) {
                Intrinsics.h("importer");
                throw null;
            }
            cVar.a();
            rt1 rt1Var = yqVar.c;
            long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
            ArrayList arrayListF = rt1Var.f();
            ArrayList arrayList = new ArrayList();
            int size = arrayListF.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayListF.get(i2);
                i2++;
                if (!rt1Var.c.contains(((File) obj3).getName())) {
                    arrayList.add(obj3);
                }
            }
            obj = null;
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                File file = (File) arrayList.get(i3);
                try {
                    px8 px8Var = Result.Companion;
                    File file2 = new File(file.getPath() + ".bak");
                    if (!file2.exists()) {
                        file2 = null;
                    }
                    if (file2 == null) {
                        file2 = file;
                    }
                    JSONObject jSONObject = new JSONObject(tm3.e(file2, Charsets.UTF_8));
                    if (jSONObject.getLong("occurred_at_ms") < jCurrentTimeMillis) {
                        zqVar = null;
                    } else {
                        String string = jSONObject.getString("id");
                        string.getClass();
                        String string2 = jSONObject.getString("launch_id");
                        string2.getClass();
                        long j = jSONObject.getLong("occurred_at_ms");
                        String string3 = jSONObject.getString("kind");
                        string3.getClass();
                        String string4 = jSONObject.getString("source");
                        string4.getClass();
                        zqVar = new zq(string, string2, j, string3, string4, file);
                    }
                    objH = Result.m806constructorimpl(zqVar);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                zq zqVar2 = (zq) objH;
                if (zqVar2 != null) {
                    arrayList2.add(zqVar2);
                }
                i3 = i4;
            }
            iterable = arrayList2;
        }
        for (zq zqVar3 : iterable) {
            switch (zqVar3.b()) {
                case "native_crash":
                    z = this.b.e.b;
                    break;
                case "java_oom":
                    z = this.b.e.d;
                    break;
                case "java_crash":
                    z = this.b.e.a;
                    break;
                case "anr":
                    z = this.b.e.c;
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                try {
                    List listH = this.g.h();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : listH) {
                        JSONObject jSONObject2 = (JSONObject) ((Pair) obj4).component2();
                        if (Intrinsics.b(jSONObject2.optString("launch_id"), zqVar3.c()) && (!Intrinsics.b(zqVar3.b(), "anr") || !jSONObject2.has(str2) || Intrinsics.b(jSONObject2.optString(str2), zqVar3.a()))) {
                            arrayList3.add(obj4);
                        }
                    }
                    if (Intrinsics.b(zqVar3.b(), "anr")) {
                        ArrayList arrayList4 = new ArrayList();
                        int size3 = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj5 = arrayList3.get(i5);
                            int i6 = i5 + 1;
                            JSONObject jSONObject3 = (JSONObject) ((Pair) obj5).component2();
                            if (!jSONObject3.optBoolean("ready") || jSONObject3.optBoolean("session_summary")) {
                                str = str2;
                                zBooleanValue = false;
                            } else {
                                try {
                                    px8 px8Var3 = Result.Companion;
                                    String string5 = jSONObject3.getString(NotificationCompat.CATEGORY_EVENT);
                                    string5.getClass();
                                    EventEnvelope from = EventEnvelope.parseFrom(Base64.decode(string5, 2));
                                    from.getClass();
                                    JSONObject jSONObject4 = new JSONObject(from.getPropertiesJson());
                                    str = str2;
                                    try {
                                        objM806constructorimpl = Result.m806constructorimpl(Boolean.valueOf(Intrinsics.b(from.getSubEventName(), "lag_report") && c94.v(from.getEventTimeUnixMs(), jSONObject4.optLong("duration_ms"), zqVar3.d(), jSONObject4.optBoolean("duration_is_lower_bound"))));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        px8 px8Var4 = Result.Companion;
                                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    str = str2;
                                }
                                try {
                                    Boolean bool = Boolean.FALSE;
                                    if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                        objM806constructorimpl = bool;
                                    }
                                    zBooleanValue = ((Boolean) objM806constructorimpl).booleanValue();
                                } catch (InvalidIncidentEvidence e) {
                                    e = e;
                                    this.e.d("incident_" + e.getReason(), ez9.K(256, zqVar3.a()));
                                    try {
                                        px8 px8Var5 = Result.Companion;
                                        bVar.a(zqVar3.a());
                                        Result.m806constructorimpl(Unit.a);
                                    } catch (Throwable th4) {
                                        px8 px8Var6 = Result.Companion;
                                        js1.u(th4);
                                    }
                                    str2 = str;
                                } catch (Exception unused) {
                                    if (this.f.a) {
                                        try {
                                            xz8.G("evidence.retry");
                                            Process.myPid();
                                            SystemClock.elapsedRealtime();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    str2 = str;
                                }
                            }
                            if (zBooleanValue) {
                                arrayList4.add(obj5);
                            }
                            i5 = i6;
                            str2 = str;
                        }
                        str = str2;
                        pair = (Pair) CollectionsKt.f0(arrayList4);
                    } else {
                        str = str2;
                        int size4 = arrayList3.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size4) {
                                obj2 = obj;
                                break;
                            }
                            obj2 = arrayList3.get(i7);
                            i7++;
                            Pair pair2 = (Pair) obj2;
                            if (((JSONObject) pair2.getSecond()).optBoolean("crash") && ((JSONObject) pair2.getSecond()).optBoolean("session_summary")) {
                                break;
                            }
                        }
                        pair = (Pair) obj2;
                    }
                    if (pair != null) {
                        wg6.e.getClass();
                        JSONObject jSONObjectE = wg6.e(zqVar3);
                        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                        c cVar2 = this.g;
                        String string6 = ((JSONObject) pair.getSecond()).getString("id");
                        string6.getClass();
                        cVar2.m(string6, new wd0(zqVar3, 10, jSONObjectE, ref$BooleanRef));
                        if (ref$BooleanRef.element) {
                            bVar.a(zqVar3.a());
                            if (this.f.a) {
                                xz8.G("evidence.recovered");
                                Process.myPid();
                                SystemClock.elapsedRealtime();
                                xz8.A(zqVar3.a());
                                String string7 = ((JSONObject) pair.getSecond()).getString("id");
                                string7.getClass();
                                xz8.A(string7);
                                xz8.A(zqVar3.b());
                            }
                        }
                    } else if (Intrinsics.b(zqVar3.b(), "anr") && !Intrinsics.b(zqVar3.c(), this.c)) {
                        this.e.d("anr_unmatched", ez9.K(256, zqVar3.a()));
                        bVar.a(zqVar3.a());
                    }
                } catch (InvalidIncidentEvidence e2) {
                    e = e2;
                    str = str2;
                } catch (Exception unused3) {
                    str = str2;
                }
            } else {
                str = str2;
            }
            str2 = str;
        }
    }

    public final boolean b(JSONObject jSONObject) throws JSONException {
        Object next;
        jSONObject.getClass();
        Regex regex = c.n;
        if ((!xj6.m(jSONObject) || this.b.e.f) && c(jSONObject)) {
            if (!jSONObject.optBoolean("event_queued")) {
                String strOptString = jSONObject.optString(NotificationCompat.CATEGORY_EVENT);
                strOptString.getClass();
                gq gqVar = this.a;
                EventEnvelope eventEnvelopeS = rv.s(strOptString, gqVar.a.a, this.e);
                c cVar = this.g;
                if (eventEnvelopeS == null) {
                    Iterator it = cVar.h().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.b(((JSONObject) ((Pair) next).getSecond()).optString("id"), jSONObject.getString("id")));
                    Pair pair = (Pair) next;
                    if (pair != null) {
                        cVar.i((File) pair.getFirst());
                        return false;
                    }
                } else if (gqVar.g(eventEnvelopeS)) {
                    jSONObject.put("event_queued", true);
                    String string = jSONObject.getString("id");
                    string.getClass();
                    cVar.m(string, new b73(25));
                    if (this.f.a) {
                        try {
                            xz8.G("report.event.queued");
                            Process.myPid();
                            SystemClock.elapsedRealtime();
                            String eventId = eventEnvelopeS.getEventId();
                            eventId.getClass();
                            xz8.A(eventId);
                            String subEventName = eventEnvelopeS.getSubEventName();
                            subEventName.getClass();
                            xz8.A(subEventName);
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean c(JSONObject jSONObject) {
        ExitEvidenceDispatcher$Route exitEvidenceDispatcher$Route;
        ts tsVar = this.b;
        iq iqVar = tsVar.e;
        jSONObject.getClass();
        if (jSONObject.optBoolean("crash")) {
            if (tsVar.a && iqVar.b()) {
                return jSONObject.optBoolean("session_summary") || jSONObject.has("crash_incident_id");
            }
            return false;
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
}
