package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o8 extends w7b {
    public static final SparseIntArray x;
    public final ImageView q;
    public final XSlidingTabLayout2 r;
    public final View s;
    public final TextView t;
    public final TextView u;
    public final ViewPager2 v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.rl_title, 2);
        sparseIntArray.put(R.id.iv_back, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_history, 5);
        sparseIntArray.put(R.id.tab_layout, 6);
        sparseIntArray.put(R.id.view_page2, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, x);
        ImageView imageView = (ImageView) objArrM[3];
        XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) objArrM[6];
        View view2 = (View) objArrM[1];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[4];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[7];
        this.q = imageView;
        this.r = xSlidingTabLayout2;
        this.s = view2;
        this.t = textView;
        this.u = textView2;
        this.v = viewPager2;
        this.w = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.s, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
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
