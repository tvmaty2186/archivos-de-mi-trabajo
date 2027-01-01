package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class av7 extends yu7 {
    public static final rl7 A;
    public static final SparseIntArray B;
    public long z;

    static {
        rl7 rl7Var = new rl7(9);
        A = rl7Var;
        rl7Var.g0(1, new int[]{2}, new String[]{"layout_player_catalog_book_info"}, new int[]{R.layout.layout_player_catalog_book_info});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.tab_layout, 3);
        sparseIntArray.put(R.id.props_scroll_view, 4);
        sparseIntArray.put(R.id.props_container, 5);
        sparseIntArray.put(R.id.iv_close, 6);
        sparseIntArray.put(R.id.v_line_divider, 7);
        sparseIntArray.put(R.id.view_page2, 8);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.z = 0L;
        }
        this.q.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.q.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 2L;
        }
        this.q.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.q.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
