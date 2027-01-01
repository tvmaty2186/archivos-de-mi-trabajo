package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tg5 extends sg5 {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.shimmer_parent, 1);
        sparseIntArray.put(R.id.view_shimmer, 2);
        sparseIntArray.put(R.id.iv_avatar, 3);
        sparseIntArray.put(R.id.iv_avatar_stroke, 4);
        sparseIntArray.put(R.id.group_avatar, 5);
        sparseIntArray.put(R.id.tv_content, 6);
        sparseIntArray.put(R.id.tv_heat_value, 7);
        sparseIntArray.put(R.id.cl_hot_parent, 8);
        sparseIntArray.put(R.id.alpha_hot, 9);
        sparseIntArray.put(R.id.iv_heat, 10);
        sparseIntArray.put(R.id.fl_like_pop_container, 11);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 1L;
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
