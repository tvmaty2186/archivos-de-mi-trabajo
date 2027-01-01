package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i95 extends w7b {
    public static final SparseIntArray D;
    public final TextView A;
    public final geb B;
    public long C;
    public final BookMarkView q;
    public final FrameLayout r;
    public final Group s;
    public final ConstraintLayout t;
    public final RoundImageView u;
    public final View v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 2);
        sparseIntArray.put(R.id.vs_grid_series_cover_view, 3);
        sparseIntArray.put(R.id.bookMarkView, 4);
        sparseIntArray.put(R.id.play_count_background, 5);
        sparseIntArray.put(R.id.tv_other, 6);
        sparseIntArray.put(R.id.cl_play_count_view, 7);
        sparseIntArray.put(R.id.cl_continue_watch, 8);
        sparseIntArray.put(R.id.tv_continue_watch, 9);
        sparseIntArray.put(R.id.fl_bottom, 10);
        sparseIntArray.put(R.id.tv_book_name, 11);
        sparseIntArray.put(R.id.tv_tag, 12);
    }

    public i95(View view) {
        Object[] objArrM = w7b.m(view, 13, null, D);
        BookMarkView bookMarkView = (BookMarkView) objArrM[4];
        FrameLayout frameLayout = (FrameLayout) objArrM[8];
        Group group = (Group) objArrM[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[10];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        View view2 = (View) objArrM[5];
        TextView textView = (TextView) objArrM[11];
        TextView textView2 = (TextView) objArrM[9];
        TextView textView3 = (TextView) objArrM[6];
        TextView textView4 = (TextView) objArrM[1];
        TextView textView5 = (TextView) objArrM[12];
        geb gebVar = new geb((ViewStub) objArrM[3]);
        super(view, 0, null);
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = group;
        this.t = constraintLayout;
        this.u = roundImageView;
        this.v = view2;
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = textView4;
        this.A = textView5;
        this.B = gebVar;
        this.C = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView4.setTag(null);
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        if ((j & 1) != 0) {
            ou2.a(this.z);
        }
        w7b w7bVar = (w7b) this.B.b;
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
