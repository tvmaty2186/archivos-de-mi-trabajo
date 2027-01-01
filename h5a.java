package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class h5a {
    public static final h5a a = new h5a();

    public final m5a a(Looper looper, Handler.Callback callback) {
        return new m5a(new Handler(looper, callback));
    }
}
