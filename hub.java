package defpackage;

import android.os.Binder;
import android.os.Process;
import com.google.firebase.messaging.EnhancedIntentService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hub extends Binder {
    public final opb a;

    public hub(opb opbVar) {
        this.a = opbVar;
    }

    public final void a(jub jubVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            m53.i("Binding only allowed within app");
        } else {
            ((EnhancedIntentService) this.a.b).b(jubVar.a).addOnCompleteListener(new sx(1), new eya(jubVar, 8));
        }
    }
}
