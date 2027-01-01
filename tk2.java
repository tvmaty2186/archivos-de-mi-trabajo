package defpackage;

import androidx.fragment.app.w;
import com.facebook.react.modules.dialog.AlertFragment;
import com.facebook.react.modules.dialog.DialogModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tk2 {
    public final w a;
    public AlertFragment b;
    public final /* synthetic */ DialogModule c;

    public tk2(DialogModule dialogModule, w wVar) {
        wVar.getClass();
        this.c = dialogModule;
        this.a = wVar;
    }

    public final void a() {
        AlertFragment alertFragment;
        if (this.c.isInForeground && (alertFragment = (AlertFragment) this.a.D(DialogModule.FRAGMENT_TAG)) != null && alertFragment.isResumed()) {
            alertFragment.dismiss();
        }
    }
}
