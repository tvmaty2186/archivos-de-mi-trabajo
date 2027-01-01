package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tm2 extends rm2 {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.view_content, 1);
        sparseIntArray.put(R.id.iv_top_light_spot, 2);
        sparseIntArray.put(R.id.iv_vip_crown, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.group_reward, 5);
        sparseIntArray.put(R.id.iv_gold_wheat_ears_left, 6);
        sparseIntArray.put(R.id.cl_amount, 7);
        sparseIntArray.put(R.id.iv_reward_icon, 8);
        sparseIntArray.put(R.id.tv_reward_num, 9);
        sparseIntArray.put(R.id.tv_reward_des, 10);
        sparseIntArray.put(R.id.iv_gold_wheat_ears_right, 11);
        sparseIntArray.put(R.id.iv_vip_interests_line, 12);
        sparseIntArray.put(R.id.rlv_interests, 13);
        sparseIntArray.put(R.id.space_list_bottom, 14);
        sparseIntArray.put(R.id.cl_bottom, 15);
        sparseIntArray.put(R.id.v_top, 16);
        sparseIntArray.put(R.id.v_bottom, 17);
        sparseIntArray.put(R.id.tv_affirm, 18);
        sparseIntArray.put(R.id.tv_jump, 19);
        sparseIntArray.put(R.id.iv_close, 20);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.G = 1L;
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
