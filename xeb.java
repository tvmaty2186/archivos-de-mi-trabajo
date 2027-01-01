package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xeb extends web {
    public static final SparseIntArray E;
    public long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.v_balance_panel_bg, 1);
        sparseIntArray.put(R.id.v_top_line, 2);
        sparseIntArray.put(R.id.layout, 3);
        sparseIntArray.put(R.id.tv_balance_label, 4);
        sparseIntArray.put(R.id.iv_explain_coins_icon, 5);
        sparseIntArray.put(R.id.tv_explain_coins_text, 6);
        sparseIntArray.put(R.id.tv_explain_equal, 7);
        sparseIntArray.put(R.id.iv_explain_bonus_icon, 8);
        sparseIntArray.put(R.id.tv_explain_bonus_text, 9);
        sparseIntArray.put(R.id.iv_balance_coins_icon, 10);
        sparseIntArray.put(R.id.tv_balance_coins_text, 11);
        sparseIntArray.put(R.id.iv_balance_bonus_icon, 12);
        sparseIntArray.put(R.id.tv_balance_bonus_text, 13);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.D = 1L;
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
