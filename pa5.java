package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.view.VipContainerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pa5 extends w7b {
    public static final SparseIntArray v;
    public final TextView q;
    public final AppCompatTextView r;
    public final VipContainerView s;
    public final NewVipListView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_tips_vip, 1);
        sparseIntArray.put(R.id.tv_tips_vip_sub, 2);
        sparseIntArray.put(R.id.vip_tab, 3);
        sparseIntArray.put(R.id.vip_view, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, v);
        TextView textView = (TextView) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[2];
        VipContainerView vipContainerView = (VipContainerView) objArrM[3];
        NewVipListView newVipListView = (NewVipListView) objArrM[4];
        this.q = textView;
        this.r = appCompatTextView;
        this.s = vipContainerView;
        this.t = newVipListView;
        this.u = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 1L;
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
