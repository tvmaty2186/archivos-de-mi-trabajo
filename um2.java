package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.GuideHighlightView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class um2 extends w7b {
    public static final SparseIntArray y;
    public final ImageView q;
    public final ConstraintLayout r;
    public final LinearLayout s;
    public final GuideHighlightView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final FrameLayout w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.guide_highlight_view, 1);
        sparseIntArray.put(R.id.guide_container, 2);
        sparseIntArray.put(R.id.guide_content, 3);
        sparseIntArray.put(R.id.tv_guide_message, 4);
        sparseIntArray.put(R.id.tv_guide_confirm, 5);
        sparseIntArray.put(R.id.guide_arrow, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, y);
        ImageView imageView = (ImageView) objArrM[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[2];
        LinearLayout linearLayout = (LinearLayout) objArrM[3];
        GuideHighlightView guideHighlightView = (GuideHighlightView) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[4];
        this.q = imageView;
        this.r = constraintLayout;
        this.s = linearLayout;
        this.t = guideHighlightView;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.x = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.w = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 1L;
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
