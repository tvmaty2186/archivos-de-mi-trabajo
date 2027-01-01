package defpackage;

import android.view.autofill.AutofillManager;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lk implements z90 {
    public final AndroidComposeView a;
    public final ea0 b;
    public final AutofillManager c;

    public lk(AndroidComposeView androidComposeView, ea0 ea0Var) {
        ea0Var.getClass();
        this.a = androidComposeView;
        this.b = ea0Var;
        AutofillManager autofillManager = (AutofillManager) androidComposeView.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            j2b.h("Autofill service could not be located.");
            throw null;
        }
        this.c = autofillManager;
        androidComposeView.setImportantForAutofill(1);
    }
}
