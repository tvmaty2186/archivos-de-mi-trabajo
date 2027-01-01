package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.player.ad.e;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s4b extends rp8 {
    public int a;
    public final /* synthetic */ e b;

    public s4b(e eVar) {
        this.b = eVar;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        this.a = i2;
    }

    @Override // defpackage.rp8
    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        View childAt;
        if (this.a != 1 || i3 <= 0) {
            return;
        }
        e eVar = this.b;
        if (eVar.l) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 < childCount) {
                childAt = recyclerView.getChildAt(i4);
                if (childAt != null) {
                    v layoutManager = recyclerView.getLayoutManager();
                    EpisodeEntity episodeEntity = (EpisodeEntity) gf8.z(layoutManager != null ? layoutManager.getPosition(childAt) : -1, eVar.a.P());
                    if (episodeEntity != null && e.l(episodeEntity) && !episodeEntity.getIsShowAd()) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            childAt = null;
            break;
        }
        if (childAt == null) {
            return;
        }
        if (childAt.getTop() <= (recyclerView.getHeight() / 3) + recyclerView.getPaddingTop()) {
            eVar.l = true;
            try {
                int top = childAt.getTop() - recyclerView.getPaddingTop();
                if (top != 0) {
                    recyclerView.scrollBy(0, top);
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                recyclerView.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            } finally {
                eVar.l = false;
            }
        }
    }
}
