package defpackage;

import android.view.Choreographer;
import androidx.compose.ui.platform.e;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class km implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ e a;

    public km(e eVar) {
        this.a = eVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.a.c.removeCallbacks(this);
        e.n0(this.a);
        e eVar = this.a;
        synchronized (eVar.d) {
            if (eVar.f160i) {
                eVar.f160i = false;
                ArrayList arrayList = eVar.f;
                eVar.f = eVar.g;
                eVar.g = arrayList;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Choreographer.FrameCallback) arrayList.get(i2)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.n0(this.a);
        e eVar = this.a;
        synchronized (eVar.d) {
            try {
                if (eVar.f.isEmpty()) {
                    eVar.b.removeFrameCallback(this);
                    eVar.f160i = false;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
