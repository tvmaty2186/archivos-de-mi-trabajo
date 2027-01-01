package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l6 extends w7b {
    public static final rl7 G;
    public static final SparseIntArray H;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public long F;
    public final ww4 q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        rl7 rl7Var = new rl7(20);
        G = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.v_top_bg, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_des, 4);
        sparseIntArray.put(R.id.v_standard_vip_bg, 5);
        sparseIntArray.put(R.id.iv_standard_vip_icon, 6);
        sparseIntArray.put(R.id.tv_standard_vip_lab, 7);
        sparseIntArray.put(R.id.tv_standard_vip_des1, 8);
        sparseIntArray.put(R.id.tv_standard_vip_des2, 9);
        sparseIntArray.put(R.id.v_standard_vip_line, 10);
        sparseIntArray.put(R.id.tv_standard_vip_des3, 11);
        sparseIntArray.put(R.id.standard_vip_bottom_space, 12);
        sparseIntArray.put(R.id.v_vis_vip_bg, 13);
        sparseIntArray.put(R.id.iv_vis_vip_icon, 14);
        sparseIntArray.put(R.id.tv_vis_vip_lab, 15);
        sparseIntArray.put(R.id.v_vis_vip_line, 16);
        sparseIntArray.put(R.id.tv_vis_vip_des3, 17);
        sparseIntArray.put(R.id.vis_vip_bottom_space, 18);
        sparseIntArray.put(R.id.tv_bottom_des, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 20, G, H);
        ww4 ww4Var = (ww4) objArrM[1];
        TextView textView = (TextView) objArrM[19];
        TextView textView2 = (TextView) objArrM[4];
        TextView textView3 = (TextView) objArrM[8];
        TextView textView4 = (TextView) objArrM[9];
        TextView textView5 = (TextView) objArrM[11];
        TextView textView6 = (TextView) objArrM[7];
        TextView textView7 = (TextView) objArrM[3];
        TextView textView8 = (TextView) objArrM[17];
        TextView textView9 = (TextView) objArrM[15];
        View view2 = (View) objArrM[5];
        View view3 = (View) objArrM[10];
        View view4 = (View) objArrM[2];
        View view5 = (View) objArrM[13];
        View view6 = (View) objArrM[16];
        this.q = ww4Var;
        this.r = textView;
        this.s = textView2;
        this.t = textView3;
        this.u = textView4;
        this.v = textView5;
        this.w = textView6;
        this.x = textView7;
        this.y = textView8;
        this.z = textView9;
        this.A = view2;
        this.B = view3;
        this.C = view4;
        this.D = view5;
        this.E = view6;
        this.F = -1L;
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
            this.F = 0L;
        }
        this.q.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.q.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.F = 2L;
        }
        this.q.k();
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
            this.F |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.q.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
