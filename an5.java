package defpackage;

import android.os.Process;
import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class an5 implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ an5(long j, e16 e16Var) {
        this.b = j;
        this.c = e16Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        int i2 = this.a;
        Object obj = this.c;
        long j = this.b;
        switch (i2) {
            case 0:
                cn5 cn5Var = (cn5) obj;
                if (((Boolean) cn5Var.b.invoke()).booleanValue() && cn5Var.a.c.e.f) {
                    JSONObject jSONObjectE = cn5Var.e();
                    jSONObjectE.getClass();
                    jSONObjectE.put("lag_count", jSONObjectE.optLong("lag_count") + 1).put("lag_total_ms", jSONObjectE.optLong("lag_total_ms") + j);
                    if (cn5Var.f.a) {
                        try {
                            xz8.G("lag.light");
                            Process.myPid();
                            SystemClock.elapsedRealtime();
                            ((in5) cn5Var.t.getValue()).getClass();
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                }
                break;
            default:
                e16 e16Var = (e16) obj;
                if (e16.j == j) {
                    e16Var.j();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ an5(cn5 cn5Var, long j) {
        this.c = cn5Var;
        this.b = j;
    }
}
