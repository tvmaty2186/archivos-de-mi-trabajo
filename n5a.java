package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n5a {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public n5a(Handler handler) {
        this.a = handler;
    }

    public static l5a b() {
        l5a l5aVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                l5aVar = arrayList.isEmpty() ? new l5a() : (l5a) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return l5aVar;
    }

    public final l5a a(int i2, Object obj) {
        l5a l5aVarB = b();
        l5aVarB.a = this.a.obtainMessage(i2, obj);
        return l5aVarB;
    }

    public final void c(int i2) {
        this.a.sendEmptyMessage(i2);
    }
}
