package defpackage;

import java.util.List;
import kotlin.collections.a;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zk4 extends lw4 {
    public final or b;

    public zk4(or orVar) {
        super("host_logs");
        this.b = orVar;
    }

    @Override // defpackage.lw4
    public final List a() {
        return a.b(yp.a("logs"));
    }

    @Override // defpackage.lw4
    public final void b(gw4 gw4Var) throws JSONException {
        gw4Var.e().put("host_logs_stage", "deferred_until_upload");
    }
}
