package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class m5a {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public m5a(Handler handler) {
        this.a = handler;
    }

    public static k5a b() {
        k5a k5aVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                k5aVar = arrayList.isEmpty() ? new k5a() : (k5a) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return k5aVar;
    }

    public final k5a a(int i2, Object obj) {
        k5a k5aVarB = b();
        k5aVarB.a = this.a.obtainMessage(i2, obj);
        return k5aVarB;
    }

    public final void c(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void d(int i2) {
        bxb.h(i2 != 0);
        this.a.removeMessages(i2);
    }

    public final void e(int i2) {
        this.a.sendEmptyMessage(i2);
    }
}
