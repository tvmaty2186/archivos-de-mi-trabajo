package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t7b extends s7b {
    public static final SparseIntArray z;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.cl_header, 1);
        sparseIntArray.put(R.id.cl_balance_info, 2);
        sparseIntArray.put(R.id.tv_my_votes, 3);
        sparseIntArray.put(R.id.iv_vote_icon, 4);
        sparseIntArray.put(R.id.tv_vote_count, 5);
        sparseIntArray.put(R.id.tv_daily_tip, 6);
        sparseIntArray.put(R.id.tv_get_vote, 7);
        sparseIntArray.put(R.id.cl_vip, 8);
        sparseIntArray.put(R.id.iv_vip, 9);
        sparseIntArray.put(R.id.tv_vip_tip, 10);
        sparseIntArray.put(R.id.iv_arrow, 11);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 1L;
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
