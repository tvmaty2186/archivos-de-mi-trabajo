package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bm2 extends am2 {
    public static final SparseIntArray R;
    public long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.iv_close, 1);
        sparseIntArray.put(R.id.ll_payment_protection, 2);
        sparseIntArray.put(R.id.tv_select_method, 3);
        sparseIntArray.put(R.id.nsv_pay_method, 4);
        sparseIntArray.put(R.id.cl_order_detail_iap, 5);
        sparseIntArray.put(R.id.ll_iap_coins, 6);
        sparseIntArray.put(R.id.iv_coin, 7);
        sparseIntArray.put(R.id.tv_coins, 8);
        sparseIntArray.put(R.id.tv_plus_sign, 9);
        sparseIntArray.put(R.id.iv_bonus, 10);
        sparseIntArray.put(R.id.tv_bonus, 11);
        sparseIntArray.put(R.id.tv_price, 12);
        sparseIntArray.put(R.id.cl_order_detail_sub, 13);
        sparseIntArray.put(R.id.cl_detail_sub, 14);
        sparseIntArray.put(R.id.iv_vip_coin, 15);
        sparseIntArray.put(R.id.tv_vip_type, 16);
        sparseIntArray.put(R.id.tv_vip_price, 17);
        sparseIntArray.put(R.id.tv_vip_original_price, 18);
        sparseIntArray.put(R.id.view_line, 19);
        sparseIntArray.put(R.id.tv_vip_desc, 20);
        sparseIntArray.put(R.id.group_divider, 21);
        sparseIntArray.put(R.id.tv_pay_method, 22);
        sparseIntArray.put(R.id.rv_pay_method, 23);
        sparseIntArray.put(R.id.tv_show_more, 24);
        sparseIntArray.put(R.id.view_line1, 25);
        sparseIntArray.put(R.id.ll_pay_button, 26);
        sparseIntArray.put(R.id.ll_continue_content, 27);
        sparseIntArray.put(R.id.tv_continue, 28);
        sparseIntArray.put(R.id.iv_continue_icon, 29);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.Q = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.Q = 1L;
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
