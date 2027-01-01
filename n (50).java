package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import com.facebook.j0;
import com.facebook.y0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public final k a;

    public n(Context context) {
        this.a = new k(context, (String) null);
    }

    public final void a(Bundle bundle) {
        if (!((bundle.getInt("previous") & 2) != 0)) {
            j0 j0Var = j0.a;
            if (!y0.c()) {
                return;
            }
        }
        this.a.g(bundle, "fb_sdk_settings_changed");
    }

    public final void b(Bundle bundle, String str) {
        j0 j0Var = j0.a;
        if (y0.c()) {
            this.a.d(bundle, str);
        }
    }

    public final void c(Bundle bundle, String str) {
        j0 j0Var = j0.a;
        if (y0.c()) {
            this.a.g(bundle, str);
        }
    }

    public n(Context context, String str) {
        this.a = new k(context, str);
    }
}
