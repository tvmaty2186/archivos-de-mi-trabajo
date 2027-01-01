package defpackage;

import com.crazymaple.apm.transport.c;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jw4 {
    public final vq a;
    public final kw4 b;
    public final gs c;
    public final nq d;
    public volatile boolean e;
    public ScheduledFuture f;
    public Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final nd4 f3439h;

    public jw4(vq vqVar, kw4 kw4Var, gs gsVar, nq nqVar) {
        kw4Var.getClass();
        this.a = vqVar;
        this.b = kw4Var;
        this.c = gsVar;
        this.d = nqVar;
        this.f3439h = new nd4(this, 11);
    }

    public final void a() {
        if (this.e || !((Boolean) this.d.invoke()).booleanValue()) {
            return;
        }
        kw4 kw4Var = this.b;
        us usVar = kw4Var.d;
        ts tsVar = kw4Var.b;
        if (tsVar.e.c()) {
            try {
                px8 px8Var = Result.Companion;
                kw4Var.a();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
        if (tsVar.e.c) {
            try {
                px8 px8Var3 = Result.Companion;
                kw4Var.f3532i.c();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                js1.u(th2);
            }
        }
        JSONArray jSONArrayOptJSONArray = usVar.e.optJSONArray("pending_events");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        int length = jSONArrayOptJSONArray.length();
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            Object objOpt = jSONArrayOptJSONArray.opt(i2);
            String str = objOpt instanceof String ? (String) objOpt : null;
            EventEnvelope eventEnvelopeS = rv.s(str == null ? "" : str, kw4Var.a.a.a, kw4Var.e);
            if (eventEnvelopeS != null && !kw4Var.a.g(eventEnvelopeS)) {
                jSONArray.put(str);
            }
            i2++;
        }
        if (jSONArray.length() != jSONArrayOptJSONArray.length()) {
            usVar.e.put("pending_events", jSONArray);
            usVar.b();
        }
        if (tsVar.e.a()) {
            List listH = kw4Var.g.h();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listH) {
                Pair pair = (Pair) obj;
                if (((JSONObject) pair.getSecond()).optBoolean("ready")) {
                    Regex regex = c.n;
                    if (!xj6.m((JSONObject) pair.getSecond()) || tsVar.e.f) {
                        if (kw4Var.c((JSONObject) pair.getSecond())) {
                            arrayList.add(obj);
                        }
                    }
                }
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                Pair pair2 = (Pair) obj2;
                try {
                    px8 px8Var5 = Result.Companion;
                    Result.m806constructorimpl(Boolean.valueOf(kw4Var.b((JSONObject) pair2.getSecond())));
                } catch (Throwable th3) {
                    px8 px8Var6 = Result.Companion;
                    js1.u(th3);
                }
            }
        }
        boolean z = this.a.l.g.a;
        gs gsVar = this.c;
        if (!z) {
            gsVar.m = false;
            gsVar.g();
        } else if (!gsVar.n) {
            gsVar.m = true;
            gsVar.g();
        }
        ScheduledFuture scheduledFuture = this.f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f = null;
        JSONArray jSONArrayOptJSONArray2 = this.a.j.e.optJSONArray("pending_events");
        if ((jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0) <= 0 || !this.a.l.g.a) {
            return;
        }
        this.f = kr.b().schedule(new iw4(this, 1), 30L, TimeUnit.SECONDS);
    }
}
