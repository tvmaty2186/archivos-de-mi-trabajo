package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import com.newleaf.app.android.victor.vip.v2.VipListViewV4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ta extends w7b {
    public static final rl7 E;
    public static final SparseIntArray F;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public long D;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final ImageView t;
    public final LoadFailView u;
    public final ResumeSubscriptionModuleView v;
    public final RecyclerView w;
    public final VipListViewV4 x;
    public final ww4 y;
    public final TextView z;

    static {
        rl7 rl7Var = new rl7(17);
        E = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.iv_head_img, 2);
        sparseIntArray.put(R.id.rv_list, 3);
        sparseIntArray.put(R.id.cl_sub_panel, 4);
        sparseIntArray.put(R.id.resume_subscription_module, 5);
        sparseIntArray.put(R.id.tv_sub_title, 6);
        sparseIntArray.put(R.id.rv_sub, 7);
        sparseIntArray.put(R.id.cl_sub, 8);
        sparseIntArray.put(R.id.iv_crown, 9);
        sparseIntArray.put(R.id.tv_sub, 10);
        sparseIntArray.put(R.id.tv_promotion, 11);
        sparseIntArray.put(R.id.load_fail_view, 12);
        sparseIntArray.put(R.id.cl_title_vip_point, 13);
        sparseIntArray.put(R.id.iv_diamond, 14);
        sparseIntArray.put(R.id.tv_vip_points, 15);
        sparseIntArray.put(R.id.iv_arrow_right, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 17, E, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[8];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[4];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[13];
        ImageView imageView = (ImageView) objArrM[2];
        LoadFailView loadFailView = (LoadFailView) objArrM[12];
        ResumeSubscriptionModuleView resumeSubscriptionModuleView = (ResumeSubscriptionModuleView) objArrM[5];
        RecyclerView recyclerView = (RecyclerView) objArrM[3];
        VipListViewV4 vipListViewV4 = (VipListViewV4) objArrM[7];
        ww4 ww4Var = (ww4) objArrM[1];
        TextView textView = (TextView) objArrM[11];
        TextView textView2 = (TextView) objArrM[10];
        TextView textView3 = (TextView) objArrM[6];
        TextView textView4 = (TextView) objArrM[15];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = constraintLayout3;
        this.t = imageView;
        this.u = loadFailView;
        this.v = resumeSubscriptionModuleView;
        this.w = recyclerView;
        this.x = vipListViewV4;
        this.y = ww4Var;
        this.z = textView;
        this.A = textView2;
        this.B = textView3;
        this.C = textView4;
        this.D = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (ww4Var != null) {
            ww4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.D = 0L;
        }
        this.y.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.y.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.D = 4L;
        }
        this.y.k();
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
            this.D |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.y.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        return true;
    }
}
