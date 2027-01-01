package defpackage;

import com.google.android.gms.common.api.internal.BackgroundDetector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class eo3 implements BackgroundDetector.BackgroundStateChangeListener {
    public static final AtomicReference a = new AtomicReference();

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean z) {
        synchronized (go3.k) {
            try {
                ArrayList arrayList = new ArrayList(go3.l.values());
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    go3 go3Var = (go3) obj;
                    if (go3Var.e.get()) {
                        Iterator it = go3Var.f2876i.iterator();
                        while (it.hasNext()) {
                            ((co3) it.next()).a(z);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
