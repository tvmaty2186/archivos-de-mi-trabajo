package io.adjoe.protection;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class c extends e.d {
    final /* synthetic */ m a;
    final /* synthetic */ Context b;
    final /* synthetic */ boolean c;
    final /* synthetic */ String d;

    public c(m mVar, Context context, boolean z, String str) {
        this.a = mVar;
        this.b = context;
        this.c = z;
        this.d = str;
    }

    @Override // io.adjoe.protection.e.d
    public final void a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("integrityCPN");
        AdjoeProtectionLibrary.a.a("init_success", this.a);
        AdjoeProtectionLibrary.a(this.b, strOptString, this.c);
        AdjoeProtectionLibrary.c(this.d, AdjoeProtectionLibrary.c);
    }

    @Override // io.adjoe.protection.e.c
    public final void a(Exception exc) {
        AdjoeProtectionLibrary.a.a("init_fail", this.a, exc);
        AdjoeProtectionLibrary.c(new AdjoeProtectionException("Could not post update", exc));
        AdjoeProtectionLibrary.k = false;
    }
}
