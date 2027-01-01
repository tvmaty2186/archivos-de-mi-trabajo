package defpackage;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class iac extends ve {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Map f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iac(do5 do5Var, dl4 dl4Var, Activity activity, String str, String str2, Map map) {
        super(dl4Var, 12);
        this.c = activity;
        this.d = str;
        this.e = str2;
        this.f = map;
    }

    @Override // defpackage.dl4
    public final void onAffordanceEnded() {
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // defpackage.dl4
    public final void onAffordanceStarted() {
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // defpackage.dl4
    public final void onDeepLinkStarted() {
        throw new UnsupportedOperationException("HSDP Activity should not be started in service based HSDP.");
    }

    @Override // defpackage.ve, defpackage.dl4
    public final void onError(Bundle bundle) {
        Activity activity = this.c;
        activity.runOnUiThread(new t01(9, activity, this.d, this.e, this.f, false));
        super.onError(bundle);
    }
}
