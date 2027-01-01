package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.v2.RemindStatusImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rg5 extends w7b {
    public static final SparseIntArray E;
    public final AppCompatTextView A;
    public final TextView B;
    public final View C;
    public long D;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final RemindStatusImageView w;
    public final LinearLayout x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.tv_win_phase, 1);
        sparseIntArray.put(R.id.tv_to_ranking, 2);
        sparseIntArray.put(R.id.iv_arrow, 3);
        sparseIntArray.put(R.id.view_line, 4);
        sparseIntArray.put(R.id.cl_previous_wins, 5);
        sparseIntArray.put(R.id.iv_cover, 6);
        sparseIntArray.put(R.id.tv_book_name, 7);
        sparseIntArray.put(R.id.ll_tags, 8);
        sparseIntArray.put(R.id.cl_preview_book, 9);
        sparseIntArray.put(R.id.iv_preview_cover, 10);
        sparseIntArray.put(R.id.tv_preview_book_name, 11);
        sparseIntArray.put(R.id.iv_status, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[9];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[5];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[6];
        ImageView imageView3 = (ImageView) objArrM[10];
        RemindStatusImageView remindStatusImageView = (RemindStatusImageView) objArrM[12];
        LinearLayout linearLayout = (LinearLayout) objArrM[8];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[11];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[2];
        TextView textView3 = (TextView) objArrM[1];
        View view2 = (View) objArrM[4];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = constraintLayout3;
        this.t = imageView;
        this.u = imageView2;
        this.v = imageView3;
        this.w = remindStatusImageView;
        this.x = linearLayout;
        this.y = textView;
        this.z = textView2;
        this.A = appCompatTextView;
        this.B = textView3;
        this.C = view2;
        this.D = -1L;
        constraintLayout3.setTag(null);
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
