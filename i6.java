package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i6 extends w7b {
    public static final rl7 F;
    public static final SparseIntArray G;
    public final AppCompatTextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public long E;
    public final FrameLayout q;
    public final ImageView r;
    public final RoundImageView s;
    public final LinearLayout t;
    public final LinearLayout u;
    public final LinearLayout v;
    public final ItemFilterTagLayout w;
    public final tw4 x;
    public final AppCompatTextView y;
    public final AppCompatTextView z;

    static {
        rl7 rl7Var = new rl7(16);
        F = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.fl_play, 2);
        sparseIntArray.put(R.id.img_bg, 3);
        sparseIntArray.put(R.id.ll_buttons, 4);
        sparseIntArray.put(R.id.ll_play, 5);
        sparseIntArray.put(R.id.ll_collect, 6);
        sparseIntArray.put(R.id.img_collect, 7);
        sparseIntArray.put(R.id.tv_collect_text, 8);
        sparseIntArray.put(R.id.tv_content_desc, 9);
        sparseIntArray.put(R.id.img_poster, 10);
        sparseIntArray.put(R.id.tv_title, 11);
        sparseIntArray.put(R.id.ll_tag, 12);
        sparseIntArray.put(R.id.tv_tag1, 13);
        sparseIntArray.put(R.id.tv_tag2, 14);
        sparseIntArray.put(R.id.tv_skip, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 16, F, G);
        FrameLayout frameLayout = (FrameLayout) objArrM[2];
        ImageView imageView = (ImageView) objArrM[7];
        RoundImageView roundImageView = (RoundImageView) objArrM[10];
        LinearLayout linearLayout = (LinearLayout) objArrM[4];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[6];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[5];
        ItemFilterTagLayout itemFilterTagLayout = (ItemFilterTagLayout) objArrM[12];
        tw4 tw4Var = (tw4) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[8];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[9];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[15];
        TextView textView = (TextView) objArrM[13];
        TextView textView2 = (TextView) objArrM[14];
        TextView textView3 = (TextView) objArrM[11];
        this.q = frameLayout;
        this.r = imageView;
        this.s = roundImageView;
        this.t = linearLayout;
        this.u = linearLayout2;
        this.v = linearLayout3;
        this.w = itemFilterTagLayout;
        this.x = tw4Var;
        this.y = appCompatTextView;
        this.z = appCompatTextView2;
        this.A = appCompatTextView3;
        this.B = textView;
        this.C = textView2;
        this.D = textView3;
        this.E = -1L;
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
            this.E = 0L;
        }
        this.x.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.x.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.E = 4L;
        }
        this.x.k();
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
        this.x.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        return true;
    }
}
