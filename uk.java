package defpackage;

import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class uk implements ga1 {
    public final ClipboardManager a;

    public uk(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("clipboard");
        if (systemService != null) {
            this.a = (ClipboardManager) systemService;
        } else {
            j2b.o("null cannot be cast to non-null type android.content.ClipboardManager");
            throw null;
        }
    }
}
