package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.AutoPollRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sm2 extends rm2 {
    public static final SparseIntArray I;
    public final FrameLayout G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.view_content, 1);
        sparseIntArray.put(R.id.iv_top_light_spot, 2);
        sparseIntArray.put(R.id.iv_close, 3);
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
        sparseIntArray.put(R.id.tv_affirm, 14);
        sparseIntArray.put(R.id.tv_jump, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public sm2(View view) {
        Object[] objArrM = w7b.m(view, 16, null, I);
        Group group = (Group) objArrM[5];
        ImageView imageView = (ImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[6];
        ImageView imageView3 = (ImageView) objArrM[11];
        ImageView imageView4 = (ImageView) objArrM[8];
        ImageView imageView5 = (ImageView) objArrM[2];
        super(null, view, group, imageView, imageView2, imageView3, imageView4, imageView5, (AutoPollRecyclerView) objArrM[13], null, (TextView) objArrM[14], (TextView) objArrM[15], (TextView) objArrM[10], (TextView) objArrM[9], (TextView) objArrM[4], null, null, (ConstraintLayout) objArrM[1]);
        this.H = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.G = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.H = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.H = 1L;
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
