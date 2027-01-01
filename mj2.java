package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class mj2 extends w7b {
    public static final SparseIntArray D;
    public final geb A;
    public final ViewPager2 B;
    public long C;
    public final Group q;
    public final RoundImageView r;
    public final ImageView s;
    public final LoadFailView t;
    public final XSlidingTabLayout2 u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.group_book_info, 3);
        sparseIntArray.put(R.id.v_book_detail_entry, 4);
        sparseIntArray.put(R.id.iv_book_poster, 5);
        sparseIntArray.put(R.id.tv_book_title, 6);
        sparseIntArray.put(R.id.tv_book_update_status, 7);
        sparseIntArray.put(R.id.iv_arrow, 8);
        sparseIntArray.put(R.id.v_vip_discount_card, 9);
        sparseIntArray.put(R.id.v_line_divider, 10);
        sparseIntArray.put(R.id.tab_layout, 11);
        sparseIntArray.put(R.id.vp_chapters, 12);
        sparseIntArray.put(R.id.load_fail_view, 13);
    }

    public mj2(View view) {
        Object[] objArrM = w7b.m(view, 14, null, D);
        Group group = (Group) objArrM[3];
        RoundImageView roundImageView = (RoundImageView) objArrM[5];
        ImageView imageView = (ImageView) objArrM[2];
        LoadFailView loadFailView = (LoadFailView) objArrM[13];
        XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) objArrM[11];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[1];
        View view2 = (View) objArrM[4];
        View view3 = (View) objArrM[10];
        geb gebVar = new geb((ViewStub) objArrM[9]);
        ViewPager2 viewPager2 = (ViewPager2) objArrM[12];
        super(view, 0, null);
        this.q = group;
        this.r = roundImageView;
        this.s = imageView;
        this.t = loadFailView;
        this.u = xSlidingTabLayout2;
        this.v = textView;
        this.w = textView2;
        this.x = textView3;
        this.y = view2;
        this.z = view3;
        this.A = gebVar;
        this.B = viewPager2;
        this.C = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.C = 0L;
        }
        w7b w7bVar = (w7b) this.A.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.C = 1L;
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
