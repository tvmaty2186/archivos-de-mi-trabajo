package io.adjoe.protection;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class d extends e.d {
    final /* synthetic */ m a;
    final /* synthetic */ Context b;
    final /* synthetic */ boolean c;

    public d(m mVar, Context context, boolean z) {
        this.a = mVar;
        this.b = context;
        this.c = z;
    }

    @Override // io.adjoe.protection.e.d
    public final void a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("uuid");
            String unused = AdjoeProtectionLibrary.c = jSONObject.getString("externalUserId");
            String strOptString = jSONObject.optString("integrityCPN");
            this.a.a("user_uuid", string);
            AdjoeProtectionLibrary.a.a("init_success", this.a);
            this.b.getSharedPreferences("adjoe-protection", 0).edit().putBoolean("create-finished", true).putString("uuid", string).commit();
            AdjoeProtectionLibrary.a(this.b, strOptString, this.c);
            AdjoeProtectionLibrary.c(string, AdjoeProtectionLibrary.c);
        } catch (JSONException e) {
            AdjoeProtectionLibrary.a.a("init_fail", this.a, e);
            AdjoeProtectionLibrary.c(new AdjoeProtectionException("Can not get user ids", e));
            AdjoeProtectionLibrary.k = false;
        }
    }

    @Override // io.adjoe.protection.e.c
    public final void a(Exception exc) {
        AdjoeProtectionLibrary.a.a("init_fail", this.a, exc);
        AdjoeProtectionLibrary.c(new AdjoeProtectionException("Could not post create", exc));
        AdjoeProtectionLibrary.k = false;
    }
}
