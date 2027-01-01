package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cr {
    public final boolean a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cr(Application application) {
        this((application.getApplicationInfo().flags & 2) != 0);
        application.getClass();
    }

    public cr(boolean z) {
        this.a = z;
    }
}
