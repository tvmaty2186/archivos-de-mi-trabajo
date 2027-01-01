package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tdb extends sdb {
    public static final SparseIntArray z;
    public final FrameLayout x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.content_container, 1);
        sparseIntArray.put(R.id.view_title_bg, 2);
        sparseIntArray.put(R.id.fl_image_area, 3);
        sparseIntArray.put(R.id.view_image_bg, 4);
        sparseIntArray.put(R.id.view_combine_cover, 5);
        sparseIntArray.put(R.id.tv_title, 6);
        sparseIntArray.put(R.id.tv_subtitle, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public tdb(View view) {
        Object[] objArrM = w7b.m(view, 8, null, z);
        super(null, view, (ConstraintLayout) objArrM[1], (ConstraintLayout) objArrM[3], (AppCompatTextView) objArrM[7], (AppCompatTextView) objArrM[6], (SeriesCombineCoverImageView) objArrM[5], (View) objArrM[4], (View) objArrM[2]);
        this.y = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.x = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 1L;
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
