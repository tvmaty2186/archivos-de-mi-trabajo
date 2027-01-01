package defpackage;

import android.view.View;
import android.view.autofill.AutofillManager$AutofillCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ca0 extends AutofillManager$AutofillCallback {
    public static final ca0 a = new ca0();

    public final void a(@NotNull lk lkVar) {
        lkVar.getClass();
        lkVar.c.registerCallback(this);
    }

    public final void b(@NotNull lk lkVar) {
        lkVar.getClass();
        lkVar.c.unregisterCallback(this);
    }

    public final void onAutofillEvent(View view, int i2, int i3) {
        view.getClass();
        super.onAutofillEvent(view, i2, i3);
    }
}
