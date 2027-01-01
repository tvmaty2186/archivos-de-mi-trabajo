package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookCoverView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j95 extends w7b {
    public static final SparseIntArray u;
    public final BookCoverView q;
    public final geb r;
    public final FrameLayout s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.book_cover_view, 1);
        sparseIntArray.put(R.id.vs_grid_series_cover_view_v2, 2);
    }

    public j95(View view) {
        Object[] objArrM = w7b.m(view, 3, null, u);
        BookCoverView bookCoverView = (BookCoverView) objArrM[1];
        geb gebVar = new geb((ViewStub) objArrM[2]);
        super(view, 0, null);
        this.q = bookCoverView;
        this.r = gebVar;
        this.t = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.s = frameLayout;
        frameLayout.setTag(null);
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
        w7b w7bVar = (w7b) this.r.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.t = 1L;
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
