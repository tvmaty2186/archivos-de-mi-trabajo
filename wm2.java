package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ActorOverlapView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wm2 extends w7b {
    public static final SparseIntArray x;
    public final ActorOverlapView q;
    public final FrameLayout r;
    public final RoundImageView s;
    public final ConstraintLayout t;
    public final AppCompatTextView u;
    public final FrameLayout v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.main_container, 1);
        sparseIntArray.put(R.id.fl_poster, 2);
        sparseIntArray.put(R.id.img_poster, 3);
        sparseIntArray.put(R.id.aol_actor_list, 4);
        sparseIntArray.put(R.id.tv_msg, 5);
        sparseIntArray.put(R.id.iv_arrow_right, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        ActorOverlapView actorOverlapView = (ActorOverlapView) objArrM[4];
        FrameLayout frameLayout = (FrameLayout) objArrM[2];
        RoundImageView roundImageView = (RoundImageView) objArrM[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        this.q = actorOverlapView;
        this.r = frameLayout;
        this.s = roundImageView;
        this.t = constraintLayout;
        this.u = appCompatTextView;
        this.w = -1L;
        FrameLayout frameLayout2 = (FrameLayout) objArrM[0];
        this.v = frameLayout2;
        frameLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
