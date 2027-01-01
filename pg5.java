package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.VoteCountDownText;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pg5 extends w7b {
    public static final SparseIntArray x;
    public final ImageView q;
    public final RoundImageView r;
    public final ImageView s;
    public final AppCompatTextView t;
    public final VoteCountDownText u;
    public final AppCompatTextView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.img_head, 1);
        sparseIntArray.put(R.id.tv_module_name, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_subtitle, 4);
        sparseIntArray.put(R.id.iv_cover, 5);
        sparseIntArray.put(R.id.iv_icon_play, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        ImageView imageView = (ImageView) objArrM[1];
        RoundImageView roundImageView = (RoundImageView) objArrM[5];
        ImageView imageView2 = (ImageView) objArrM[6];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[2];
        VoteCountDownText voteCountDownText = (VoteCountDownText) objArrM[4];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        this.q = imageView;
        this.r = roundImageView;
        this.s = imageView2;
        this.t = appCompatTextView;
        this.u = voteCountDownText;
        this.v = appCompatTextView2;
        this.w = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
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
