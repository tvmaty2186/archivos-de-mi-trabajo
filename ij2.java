package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ij2 extends gj2 {
    public static final SparseIntArray L;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.tv_select_method, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.cl_order_detail_iap, 3);
        sparseIntArray.put(R.id.iv_coin, 4);
        sparseIntArray.put(R.id.tv_coins, 5);
        sparseIntArray.put(R.id.tv_price, 6);
        sparseIntArray.put(R.id.cl_order_detail_sub, 7);
        sparseIntArray.put(R.id.iv_vip_coin, 8);
        sparseIntArray.put(R.id.tv_vip_type, 9);
        sparseIntArray.put(R.id.tv_vip_price, 10);
        sparseIntArray.put(R.id.tv_vip_original_price, 11);
        sparseIntArray.put(R.id.view_line, 12);
        sparseIntArray.put(R.id.view_barrier, 13);
        sparseIntArray.put(R.id.tv_vip_desc, 14);
        sparseIntArray.put(R.id.tv_pay_method, 15);
        sparseIntArray.put(R.id.rv_pay_method, 16);
        sparseIntArray.put(R.id.tv_show_more, 17);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.K = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.K = 1L;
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
