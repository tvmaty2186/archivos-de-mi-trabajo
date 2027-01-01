package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.reelshort.novel.widget.FullCustomSlider;
import com.crazymaple.reelshort.novel.widget.SegmentSliderView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cl2 extends w7b {
    public static final SparseIntArray E;
    public final FullCustomSlider A;
    public final SegmentSliderView B;
    public final AppCompatTextView C;
    public long D;
    public final ConstraintLayout q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final View w;
    public final View x;
    public final RecyclerView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.cl_bottom_setting, 3);
        sparseIntArray.put(R.id.fl_light, 4);
        sparseIntArray.put(R.id.seek_bar, 5);
        sparseIntArray.put(R.id.iv_light_down, 6);
        sparseIntArray.put(R.id.iv_light_up, 7);
        sparseIntArray.put(R.id.line1, 8);
        sparseIntArray.put(R.id.fl_text_size, 9);
        sparseIntArray.put(R.id.iv_size_down, 10);
        sparseIntArray.put(R.id.iv_size_up, 11);
        sparseIntArray.put(R.id.size_seek_bar, 12);
        sparseIntArray.put(R.id.line2, 13);
        sparseIntArray.put(R.id.list_theme_color, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 15, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[3];
        ImageView imageView = (ImageView) objArrM[2];
        ImageView imageView2 = (ImageView) objArrM[6];
        ImageView imageView3 = (ImageView) objArrM[7];
        ImageView imageView4 = (ImageView) objArrM[10];
        ImageView imageView5 = (ImageView) objArrM[11];
        View view2 = (View) objArrM[8];
        View view3 = (View) objArrM[13];
        RecyclerView recyclerView = (RecyclerView) objArrM[14];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        FullCustomSlider fullCustomSlider = (FullCustomSlider) objArrM[5];
        SegmentSliderView segmentSliderView = (SegmentSliderView) objArrM[12];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = imageView2;
        this.t = imageView3;
        this.u = imageView4;
        this.v = imageView5;
        this.w = view2;
        this.x = view3;
        this.y = recyclerView;
        this.z = constraintLayout2;
        this.A = fullCustomSlider;
        this.B = segmentSliderView;
        this.C = appCompatTextView;
        this.D = -1L;
        constraintLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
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
