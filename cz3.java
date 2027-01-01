package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cz3 extends w7b {
    public static final rl7 F;
    public static final SparseIntArray G;
    public final TextView A;
    public final AppCompatTextView B;
    public final View C;
    public final View D;
    public long E;
    public final ConstraintLayout q;
    public final FrameLayout r;
    public final FrameLayout s;
    public final vw4 t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final LinearLayout x;
    public final LoadFailView y;
    public final RecyclerView z;

    static {
        rl7 rl7Var = new rl7(15);
        F = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_playing_detail"}, new int[]{R.layout.include_title_playing_detail});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.fl_mask, 2);
        sparseIntArray.put(R.id.iv_blur_book_poster, 3);
        sparseIntArray.put(R.id.v_blur_book_cover, 4);
        sparseIntArray.put(R.id.v_top_cover, 5);
        sparseIntArray.put(R.id.rlv_list, 6);
        sparseIntArray.put(R.id.cl_bottom, 7);
        sparseIntArray.put(R.id.iv_vip_discount_icon, 8);
        sparseIntArray.put(R.id.tv_vip_discount_des, 9);
        sparseIntArray.put(R.id.fl_collect, 10);
        sparseIntArray.put(R.id.iv_collect, 11);
        sparseIntArray.put(R.id.ll_start_reading, 12);
        sparseIntArray.put(R.id.tv_read, 13);
        sparseIntArray.put(R.id.load_fail_view, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 15, F, G);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[7];
        FrameLayout frameLayout = (FrameLayout) objArrM[10];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[2];
        vw4 vw4Var = (vw4) objArrM[1];
        ImageView imageView = (ImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[11];
        ImageView imageView3 = (ImageView) objArrM[8];
        LinearLayout linearLayout = (LinearLayout) objArrM[12];
        LoadFailView loadFailView = (LoadFailView) objArrM[14];
        RecyclerView recyclerView = (RecyclerView) objArrM[6];
        TextView textView = (TextView) objArrM[13];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[9];
        View view2 = (View) objArrM[4];
        View view3 = (View) objArrM[5];
        this.q = constraintLayout;
        this.r = frameLayout;
        this.s = frameLayout2;
        this.t = vw4Var;
        this.u = imageView;
        this.v = imageView2;
        this.w = imageView3;
        this.x = linearLayout;
        this.y = loadFailView;
        this.z = recyclerView;
        this.A = textView;
        this.B = appCompatTextView;
        this.C = view2;
        this.D = view3;
        this.E = -1L;
        if (vw4Var != null) {
            vw4Var.f4466i = this;
        }
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.E = 0L;
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.t.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.E = 2L;
        }
        this.t.k();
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
            this.E |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.t.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
