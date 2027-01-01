package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.e;
import com.newleaf.app.android.victor.view.BookMarkView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g85 extends w7b {
    public static final SparseIntArray D;
    public final TextView A;
    public e B;
    public long C;
    public final BookMarkView q;
    public final FrameLayout r;
    public final ImageView s;
    public final ImageView t;
    public final LinearLayout u;
    public final View v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 4);
        sparseIntArray.put(R.id.iv_book_gif, 5);
        sparseIntArray.put(R.id.cl_continue_watch, 6);
        sparseIntArray.put(R.id.tv_continue_watch, 7);
        sparseIntArray.put(R.id.play_count_background, 8);
        sparseIntArray.put(R.id.tv_title, 9);
        sparseIntArray.put(R.id.tv_share_text, 10);
        sparseIntArray.put(R.id.ll_content, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g85(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, D);
        BookMarkView bookMarkView = (BookMarkView) objArrM[1];
        FrameLayout frameLayout = (FrameLayout) objArrM[6];
        ImageView imageView = (ImageView) objArrM[5];
        ImageView imageView2 = (ImageView) objArrM[4];
        LinearLayout linearLayout = (LinearLayout) objArrM[11];
        View view2 = (View) objArrM[8];
        TextView textView = (TextView) objArrM[2];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[3];
        TextView textView4 = (TextView) objArrM[10];
        TextView textView5 = (TextView) objArrM[9];
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = imageView;
        this.t = imageView2;
        this.u = linearLayout;
        this.v = view2;
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = textView4;
        this.A = textView5;
        this.C = -1L;
        bookMarkView.setTag(null);
        ((CardView) objArrM[0]).setTag(null);
        textView.setTag(null);
        textView3.setTag(null);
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
        e eVar = this.B;
        long j2 = 6 & j;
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
        if ((j & 4) != 0) {
            ou2.a(this.w);
            ou2.a(this.y);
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
            this.C = 4L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (6 == i2) {
            return true;
        }
        if (4 != i2) {
            return false;
        }
        this.B = (e) obj;
        synchronized (this) {
            this.C |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
