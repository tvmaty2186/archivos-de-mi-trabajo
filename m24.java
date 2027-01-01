package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m24 extends w7b {
    public static final rl7 y;
    public static final SparseIntArray z;
    public final ImageView q;
    public final UgcSelectedPanelView r;
    public final tw4 s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final ViewPager2 w;
    public long x;

    static {
        rl7 rl7Var = new rl7(8);
        y = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.tv_page_title, 3);
        sparseIntArray.put(R.id.tv_tab_saved, 4);
        sparseIntArray.put(R.id.tv_tab_history, 5);
        sparseIntArray.put(R.id.view_page2, 6);
        sparseIntArray.put(R.id.selected_panel, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m24(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 8, y, z);
        ImageView imageView = (ImageView) objArrM[2];
        UgcSelectedPanelView ugcSelectedPanelView = (UgcSelectedPanelView) objArrM[7];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[5];
        TextView textView3 = (TextView) objArrM[4];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[6];
        this.q = imageView;
        this.r = ugcSelectedPanelView;
        this.s = tw4Var;
        this.t = textView;
        this.u = textView2;
        this.v = textView3;
        this.w = viewPager2;
        this.x = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.x != 0) {
                    return true;
                }
                return this.s.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 2L;
        }
        this.s.k();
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
            this.x |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.s.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
