package defpackage;

import android.view.animation.LinearInterpolator;
import com.newleaf.app.android.victor.view.AutoPollRecyclerView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s50 implements Runnable {
    public final int a;
    public final WeakReference b;
    public boolean c;

    public s50(AutoPollRecyclerView autoPollRecyclerView, int i2) {
        this.a = i2;
        this.b = new WeakReference(autoPollRecyclerView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AutoPollRecyclerView autoPollRecyclerView = (AutoPollRecyclerView) this.b.get();
        if (autoPollRecyclerView != null && autoPollRecyclerView.c && autoPollRecyclerView.d) {
            if (autoPollRecyclerView.computeHorizontalScrollOffset() + autoPollRecyclerView.computeHorizontalScrollExtent() >= autoPollRecyclerView.computeHorizontalScrollRange()) {
                this.c = true;
            } else if (autoPollRecyclerView.computeHorizontalScrollOffset() == 0) {
                this.c = false;
            }
            boolean z = this.c;
            int i2 = this.a;
            if (z) {
                i2 = -i2;
            }
            autoPollRecyclerView.smoothScrollBy(i2, 0, new LinearInterpolator(), (int) autoPollRecyclerView.getAnimInterval());
            autoPollRecyclerView.postDelayed(autoPollRecyclerView.getAutoPollTask(), autoPollRecyclerView.getAnimInterval());
        }
    }
}
