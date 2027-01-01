package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g5a {
    public static final g5a a = new g5a();

    public final n5a a(Looper looper, Handler.Callback callback) {
        return new n5a(new Handler(looper, callback));
    }
}
