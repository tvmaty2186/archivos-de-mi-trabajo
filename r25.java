package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerControlView;
import com.newleaf.app.android.victor.interackPlayer.view.InteractUnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.newleaf.app.android.victor.view.RecyclerViewAtPlayer;
import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r25 extends w7b {
    public static final SparseIntArray A;
    public static final rl7 z;
    public final pw4 q;
    public final InteractPlayerControlView r;
    public final RecommendView s;
    public final RecyclerViewAtPlayer t;
    public final tw4 u;
    public final InteractUnlockControlHelpView v;
    public final KoLevelTagView w;
    public final WatchTaskFloatContainer x;
    public long y;

    static {
        rl7 rl7Var = new rl7(10);
        z = rl7Var;
        rl7Var.g0(0, new int[]{1, 2}, new String[]{"include_statusbar_space", "include_layout_level_tag"}, new int[]{R.layout.include_statusbar_space, R.layout.include_layout_level_tag});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.recycle_view, 3);
        sparseIntArray.put(R.id.view_ko_level_tag, 4);
        sparseIntArray.put(R.id.options_container, 5);
        sparseIntArray.put(R.id.player_control_view, 6);
        sparseIntArray.put(R.id.view_watch_float, 7);
        sparseIntArray.put(R.id.player_recommend, 8);
        sparseIntArray.put(R.id.unlock_control_view, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r25(View view) {
        super(view, 2, null);
        Object[] objArrM = w7b.m(view, 10, z, A);
        pw4 pw4Var = (pw4) objArrM[2];
        InteractPlayerControlView interactPlayerControlView = (InteractPlayerControlView) objArrM[6];
        RecommendView recommendView = (RecommendView) objArrM[8];
        RecyclerViewAtPlayer recyclerViewAtPlayer = (RecyclerViewAtPlayer) objArrM[3];
        tw4 tw4Var = (tw4) objArrM[1];
        InteractUnlockControlHelpView interactUnlockControlHelpView = (InteractUnlockControlHelpView) objArrM[9];
        KoLevelTagView koLevelTagView = (KoLevelTagView) objArrM[4];
        WatchTaskFloatContainer watchTaskFloatContainer = (WatchTaskFloatContainer) objArrM[7];
        this.q = pw4Var;
        this.r = interactPlayerControlView;
        this.s = recommendView;
        this.t = recyclerViewAtPlayer;
        this.u = tw4Var;
        this.v = interactUnlockControlHelpView;
        this.w = koLevelTagView;
        this.x = watchTaskFloatContainer;
        this.y = -1L;
        if (pw4Var != null) {
            pw4Var.f4466i = this;
        }
        ((RelativeLayout) objArrM[0]).setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
        this.u.g();
        this.q.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.y != 0) {
                    return true;
                }
                return this.u.j() || this.q.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 4L;
        }
        this.u.k();
        this.q.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 2;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.u.s(ds5Var);
        this.q.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
