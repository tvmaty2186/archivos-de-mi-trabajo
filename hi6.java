package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.DrawableLeftTextView;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hi6 extends w7b {
    public static final SparseIntArray v;
    public final TextView q;
    public final TextView r;
    public final TextView s;
    public final View t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.layout_top_tags, 4);
        sparseIntArray.put(R.id.book_mark_view, 5);
        sparseIntArray.put(R.id.ll_tag_container, 6);
        sparseIntArray.put(R.id.iv_icon, 7);
        sparseIntArray.put(R.id.tv_top_name, 8);
        sparseIntArray.put(R.id.iv_tag_open, 9);
        sparseIntArray.put(R.id.tv_ai_badge, 10);
        sparseIntArray.put(R.id.img_details_poster, 11);
        sparseIntArray.put(R.id.cl_detail, 12);
        sparseIntArray.put(R.id.tv_title, 13);
        sparseIntArray.put(R.id.tv_detaile_content, 14);
        sparseIntArray.put(R.id.tv_tag1, 15);
        sparseIntArray.put(R.id.tv_tag2, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hi6(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 17, v);
        View view = viewArr[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrN[1];
        ItemFilterTagLayout itemFilterTagLayout = (ItemFilterTagLayout) objArrN[2];
        TextView textView = (TextView) objArrN[15];
        TextView textView2 = (TextView) objArrN[16];
        TextView textView3 = (TextView) objArrN[13];
        DrawableLeftTextView drawableLeftTextView = (DrawableLeftTextView) objArrN[3];
        View view2 = (View) objArrN[0];
        super(view, 0, null);
        this.q = textView;
        this.r = textView2;
        this.s = textView3;
        this.t = view2;
        this.u = -1L;
        constraintLayout.setTag(null);
        itemFilterTagLayout.setTag(null);
        drawableLeftTextView.setTag(null);
        view2.setTag(null);
        t(viewArr);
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
