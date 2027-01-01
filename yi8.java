package defpackage;

import android.app.Activity;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yi8 {
    public final ReactHostImpl a;

    public yi8(ReactHostImpl reactHostImpl) {
        this.a = reactHostImpl;
    }

    public final Activity a() {
        WeakReference weakReference = (WeakReference) this.a.m.get();
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }
}
