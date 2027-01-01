package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.d;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sv7 implements qp8 {
    public float a;
    public float b;
    public VelocityTracker c;
    public final /* synthetic */ d d;

    public sv7(d dVar) {
        this.d = dVar;
    }

    @Override // defpackage.qp8
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // defpackage.qp8
    public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        EpisodeEntity episodeEntity;
        d dVar = this.d;
        h hVar = dVar.b;
        if (this.c == null) {
            this.c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        int actionIndex = motionEvent.getActionIndex();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a = motionEvent.getY();
            motionEvent.getPointerId(0);
            return false;
        }
        if (action != 1) {
            if (action == 2) {
                this.b = motionEvent.getY() - this.a;
                return false;
            }
            if (action != 3) {
                if (action != 5) {
                    return false;
                }
                motionEvent.getPointerId(actionIndex);
                this.a = motionEvent.getY(actionIndex);
                return false;
            }
        }
        this.b = motionEvent.getY() - this.a;
        EpisodeEntity episodeEntity2 = hVar.F;
        String chapter_id = episodeEntity2 != null ? episodeEntity2.getChapter_id() : null;
        CatalogBean catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
        if ((Intrinsics.b(chapter_id, catalogBean != null ? catalogBean.getChapter_id() : null) && (((episodeEntity = hVar.F) == null || episodeEntity.getIs_lock() != 1) && this.b < 0.0f)) || (dVar.a.getMCurrentPosition() == 0 && this.b > 0.0f && Intrinsics.b(hVar.b0.getValue(), Boolean.TRUE))) {
            VelocityTracker velocityTracker2 = this.c;
            if (velocityTracker2 != null) {
                velocityTracker2.computeCurrentVelocity(1000);
            }
            VelocityTracker velocityTracker3 = this.c;
            float fAbs = Math.abs(velocityTracker3 != null ? velocityTracker3.getYVelocity() : 0.0f);
            float f = this.b;
            if (fAbs > 2000.0f) {
                d.a(dVar, f < 0.0f);
                return false;
            }
            if (Math.abs(f) > goa.e(150.0f)) {
                d.a(dVar, this.b < 0.0f);
            }
        }
        this.b = 0.0f;
        VelocityTracker velocityTracker4 = this.c;
        if (velocityTracker4 != null) {
            velocityTracker4.clear();
        }
        VelocityTracker velocityTracker5 = this.c;
        if (velocityTracker5 != null) {
            velocityTracker5.recycle();
        }
        this.c = null;
        return false;
    }

    @Override // defpackage.qp8
    public final void e(boolean z) {
    }
}
