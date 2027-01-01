package defpackage;

import android.os.Bundle;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m04 implements LifecycleEventObserver {
    public final /* synthetic */ l14 a;
    public final /* synthetic */ qr5 b;
    public final /* synthetic */ w c;

    public m04(w wVar, l14 l14Var, qr5 qr5Var) {
        this.c = wVar;
        this.a = l14Var;
        this.b = qr5Var;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        Bundle bundle;
        w wVar = this.c;
        Map map = wVar.l;
        if (lifecycle$Event == Lifecycle$Event.ON_START && (bundle = (Bundle) map.get("choose_uid_dialog_request")) != null) {
            this.a.a(bundle);
            map.remove("choose_uid_dialog_request");
        }
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.b.c(this);
            wVar.m.remove("choose_uid_dialog_request");
        }
    }
}
