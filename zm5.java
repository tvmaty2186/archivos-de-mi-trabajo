package defpackage;

import android.os.Process;
import android.os.SystemClock;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zm5 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cn5 b;

    public /* synthetic */ zm5(cn5 cn5Var, int i2) {
        this.a = i2;
        this.b = cn5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        int i2 = this.a;
        boolean z = false;
        cn5 cn5Var = this.b;
        switch (i2) {
            case 0:
                return Long.valueOf(cn5Var.a.d.j.g.b);
            case 1:
                cn5Var.i(new zm5(cn5Var, 3));
                return Unit.a;
            case 2:
                vq vqVar = cn5Var.a;
                if (!vqVar.c.e.c) {
                    return b.d();
                }
                vqVar.f4405i.getClass();
                return v46.a().n();
            case 3:
                vq vqVar2 = cn5Var.a;
                if (cn5Var.f.a) {
                    try {
                        xz8.G("lag.monitor.started");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        break;
                    } catch (Throwable unused) {
                    }
                }
                if (((Boolean) cn5Var.b.invoke()).booleanValue() && vqVar2.c.e.f) {
                    JSONObject jSONObjectE = cn5Var.e();
                    in5 in5Var = (in5) cn5Var.t.getValue();
                    jSONObjectE.getClass();
                    in5Var.getClass();
                    if (!jSONObjectE.optBoolean("lag_monitor_active")) {
                        jSONObjectE.put("lag_monitor_active", true).put("lag_notify_ms", in5Var.b).put("lag_report_ms", in5Var.c).put("lag_freeze_ms", in5Var.d);
                        vqVar2.j.b();
                    }
                }
                return Unit.a;
            case 4:
                cn5Var.f();
                return Unit.a;
            case 5:
                cn5Var.f();
                return Unit.a;
            case 6:
                cn5Var.f();
                return Unit.a;
            case 7:
                ts tsVar = cn5Var.a.c;
                iq iqVar = tsVar.e;
                return new in5(tsVar.a && iqVar.e && (iqVar.c || iqVar.f), iqVar.g, iqVar.f3318h, iqVar.f3319i, iqVar.j).f();
            default:
                if (!cn5Var.f463i && ((Boolean) cn5Var.c.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
