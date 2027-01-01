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
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.e;
import com.newleaf.app.android.victor.view.BookMarkView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h85 extends w7b {
    public static final SparseIntArray E;
    public final TextView A;
    public final TextView B;
    public e C;
    public long D;
    public final BookMarkView q;
    public final FrameLayout r;
    public final FrameLayout s;
    public final ImageView t;
    public final ImageView u;
    public final LinearLayout v;
    public final View w;
    public final AppCompatTextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.fl_poster, 2);
        sparseIntArray.put(R.id.iv_book_poster, 3);
        sparseIntArray.put(R.id.iv_book_gif, 4);
        sparseIntArray.put(R.id.cl_continue_watch, 5);
        sparseIntArray.put(R.id.tv_continue_watch, 6);
        sparseIntArray.put(R.id.play_count_background, 7);
        sparseIntArray.put(R.id.tv_chapter_count, 8);
        sparseIntArray.put(R.id.tv_play_count, 9);
        sparseIntArray.put(R.id.tv_book_name, 10);
        sparseIntArray.put(R.id.ll_content, 11);
        sparseIntArray.put(R.id.tv_top_name, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h85(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, E);
        BookMarkView bookMarkView = (BookMarkView) objArrM[1];
        FrameLayout frameLayout = (FrameLayout) objArrM[5];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[2];
        ImageView imageView = (ImageView) objArrM[4];
        ImageView imageView2 = (ImageView) objArrM[3];
        LinearLayout linearLayout = (LinearLayout) objArrM[11];
        View view2 = (View) objArrM[7];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[10];
        TextView textView = (TextView) objArrM[8];
        TextView textView2 = (TextView) objArrM[6];
        TextView textView3 = (TextView) objArrM[9];
        TextView textView4 = (TextView) objArrM[12];
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = frameLayout2;
        this.t = imageView;
        this.u = imageView2;
        this.v = linearLayout;
        this.w = view2;
        this.x = appCompatTextView;
        this.y = textView;
        this.z = textView2;
        this.A = textView3;
        this.B = textView4;
        this.D = -1L;
        bookMarkView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        e eVar = this.C;
        long j2 = j & 3;
        BookMarkInfo book_mark = null;
        if (j2 != 0) {
            HallBookBean hallBookBean = eVar != null ? eVar.b : null;
            if (hallBookBean != null) {
                book_mark = hallBookBean.getBook_mark();
            }
        }
        if (j2 != 0) {
            ou2.b(this.q, book_mark);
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
            this.D = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.C = (e) obj;
        synchronized (this) {
            this.D |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
