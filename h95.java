package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h95 extends w7b {
    public static final SparseIntArray y;
    public final BookMarkView q;
    public final RoundImageView r;
    public final View s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public HallBookBean w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.play_count_background, 5);
        sparseIntArray.put(R.id.tv_theme, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, y);
        BookMarkView bookMarkView = (BookMarkView) objArrM[2];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        View view2 = (View) objArrM[5];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[3];
        TextView textView3 = (TextView) objArrM[6];
        this.q = bookMarkView;
        this.r = roundImageView;
        this.s = view2;
        this.t = textView;
        this.u = textView2;
        this.v = textView3;
        this.x = -1L;
        bookMarkView.setTag(null);
        roundImageView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView.setTag(null);
        textView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.w7b
    public final void d() {
        long j;
        String str;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        HallBookBean hallBookBean = this.w;
        long j2 = 6 & j;
        int i2 = 0;
        boolean z = false;
        BookMarkInfo bookMarkInfo = null;
        String str2 = null;
        if (j2 != 0) {
            if (hallBookBean != null) {
                boolean zNeedLoadImageForARGB8888 = hallBookBean.needLoadImageForARGB8888();
                String book_pic = hallBookBean.getBook_pic();
                String book_title = hallBookBean.getBook_title();
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                z = zNeedLoadImageForARGB8888;
                i2 = R.drawable.icon_poster_default;
                str = book_pic;
                bookMarkInfo = book_mark;
                str2 = book_title;
            } else {
                i2 = R.drawable.icon_poster_default;
            }
            if (j2 != 0) {
                ou2.b(this.q, bookMarkInfo);
                RoundImageView roundImageView = this.r;
                Integer numValueOf = Integer.valueOf(i2);
                Set set = x94.a;
                f6c.z(roundImageView, str, numValueOf, null, null, null, x94.q(162, 216), false, false, z, null);
                sa2.O(this.t, str2);
            }
            if ((j & 4) != 0) {
                ou2.a(this.u);
            }
        }
        str = null;
        if (j2 != 0) {
            ou2.b(this.q, bookMarkInfo);
            RoundImageView roundImageView2 = this.r;
            Integer numValueOf2 = Integer.valueOf(i2);
            Set set2 = x94.a;
            f6c.z(roundImageView2, str, numValueOf2, null, null, null, x94.q(162, 216), false, false, z, null);
            sa2.O(this.t, str2);
        }
        if ((j & 4) != 0) {
            ou2.a(this.u);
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
            this.x = 4L;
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
        this.w = (HallBookBean) obj;
        synchronized (this) {
            this.x |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
