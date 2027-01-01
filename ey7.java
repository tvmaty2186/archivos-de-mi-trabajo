package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ey7 extends dy7 {
    public static final rl7 Q;
    public static final SparseIntArray R;
    public long P;

    static {
        rl7 rl7Var = new rl7(25);
        Q = rl7Var;
        rl7Var.g0(0, new int[]{1, 2}, new String[]{"include_statusbar_space", "include_layout_level_tag"}, new int[]{R.layout.include_statusbar_space, R.layout.include_layout_level_tag});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.recycle_view, 3);
        sparseIntArray.put(R.id.view_ko_level_tag, 4);
        sparseIntArray.put(R.id.vs_ai_level_tag, 5);
        sparseIntArray.put(R.id.tv_landing_toast, 6);
        sparseIntArray.put(R.id.player_control_view, 7);
        sparseIntArray.put(R.id.view_stub_player_land_control_view, 8);
        sparseIntArray.put(R.id.view_watch_float, 9);
        sparseIntArray.put(R.id.view_play_statistics_float, 10);
        sparseIntArray.put(R.id.tv_pip_tips, 11);
        sparseIntArray.put(R.id.vs_preview, 12);
        sparseIntArray.put(R.id.player_recommend, 13);
        sparseIntArray.put(R.id.vs_serial_before_complete, 14);
        sparseIntArray.put(R.id.view_complete_reward, 15);
        sparseIntArray.put(R.id.vs_recommend, 16);
        sparseIntArray.put(R.id.vs_remind, 17);
        sparseIntArray.put(R.id.promotion_container, 18);
        sparseIntArray.put(R.id.unlock_control_view, 19);
        sparseIntArray.put(R.id.ima_container, 20);
        sparseIntArray.put(R.id.vs_speed_player, 21);
        sparseIntArray.put(R.id.view_stub_hd_overlayView, 22);
        sparseIntArray.put(R.id.view_stub_hd_experience_overlay_view_su, 23);
        sparseIntArray.put(R.id.vs_opening_anim, 24);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.P = 0L;
        }
        this.x.g();
        this.r.g();
        w7b w7bVar = (w7b) this.q.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
        w7b w7bVar2 = (w7b) this.E.b;
        if (w7bVar2 != null) {
            w7bVar2.g();
        }
        w7b w7bVar3 = (w7b) this.F.b;
        if (w7bVar3 != null) {
            w7bVar3.g();
        }
        w7b w7bVar4 = (w7b) this.G.b;
        if (w7bVar4 != null) {
            w7bVar4.g();
        }
        w7b w7bVar5 = (w7b) this.I.b;
        if (w7bVar5 != null) {
            w7bVar5.g();
        }
        w7b w7bVar6 = (w7b) this.J.b;
        if (w7bVar6 != null) {
            w7bVar6.g();
        }
        w7b w7bVar7 = (w7b) this.L.b;
        if (w7bVar7 != null) {
            w7bVar7.g();
        }
        w7b w7bVar8 = (w7b) this.M.b;
        if (w7bVar8 != null) {
            w7bVar8.g();
        }
        w7b w7bVar9 = (w7b) this.N.b;
        if (w7bVar9 != null) {
            w7bVar9.g();
        }
        w7b w7bVar10 = (w7b) this.O.b;
        if (w7bVar10 != null) {
            w7bVar10.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.P != 0) {
                    return true;
                }
                return this.x.j() || this.r.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.P = 4L;
        }
        this.x.k();
        this.r.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 1;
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
            this.P |= 2;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.x.s(ds5Var);
        this.r.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
