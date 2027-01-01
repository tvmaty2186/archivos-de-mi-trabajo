package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cv7 extends bv7 {
    public static final SparseIntArray N;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.top_bar, 1);
        sparseIntArray.put(R.id.group_price, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.img_subtitle_icon, 4);
        sparseIntArray.put(R.id.tv_subtitle, 5);
        sparseIntArray.put(R.id.group_paywall, 6);
        sparseIntArray.put(R.id.tv_paywall_title, 7);
        sparseIntArray.put(R.id.img_paywall_subtitle_icon, 8);
        sparseIntArray.put(R.id.tv_paywall_subtitle, 9);
        sparseIntArray.put(R.id.line, 10);
        sparseIntArray.put(R.id.balance_group, 11);
        sparseIntArray.put(R.id.tv_balance_label, 12);
        sparseIntArray.put(R.id.iv_balance_coins_icon, 13);
        sparseIntArray.put(R.id.tv_balance_coins_text, 14);
        sparseIntArray.put(R.id.iv_balance_bonus_icon, 15);
        sparseIntArray.put(R.id.tv_balance_bonus_text, 16);
        sparseIntArray.put(R.id.explain_layout_group, 17);
        sparseIntArray.put(R.id.iv_explain_coins_icon, 18);
        sparseIntArray.put(R.id.tv_explain_coins_text, 19);
        sparseIntArray.put(R.id.tv_explain_equal, 20);
        sparseIntArray.put(R.id.iv_explain_bonus_icon, 21);
        sparseIntArray.put(R.id.tv_explain_bonus_text, 22);
        sparseIntArray.put(R.id.iv_close, 23);
        sparseIntArray.put(R.id.rlv_coin, 24);
        sparseIntArray.put(R.id.failView, 25);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.M = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.M = 1L;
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
