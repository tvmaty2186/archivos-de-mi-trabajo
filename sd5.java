package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sd5 extends w7b {
    public static final SparseIntArray E;
    public final TextView A;
    public HallBookBean B;
    public Integer C;
    public long D;
    public final BookMarkView q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final RoundImageView t;
    public final ImageView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 6);
        sparseIntArray.put(R.id.bookMarkView, 7);
        sparseIntArray.put(R.id.cl_play_count_view, 8);
        sparseIntArray.put(R.id.tv_book_sub_name, 9);
        sparseIntArray.put(R.id.tv_theme, 10);
        sparseIntArray.put(R.id.img_collect_icon, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, E);
        BookMarkView bookMarkView = (BookMarkView) objArrM[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[8];
        ImageView imageView = (ImageView) objArrM[11];
        RoundImageView roundImageView = (RoundImageView) objArrM[6];
        ImageView imageView2 = (ImageView) objArrM[4];
        TextView textView = (TextView) objArrM[2];
        TextView textView2 = (TextView) objArrM[9];
        TextView textView3 = (TextView) objArrM[1];
        TextView textView4 = (TextView) objArrM[5];
        TextView textView5 = (TextView) objArrM[3];
        TextView textView6 = (TextView) objArrM[10];
        this.q = bookMarkView;
        this.r = constraintLayout;
        this.s = imageView;
        this.t = roundImageView;
        this.u = imageView2;
        this.v = textView;
        this.w = textView2;
        this.x = textView3;
        this.y = textView4;
        this.z = textView5;
        this.A = textView6;
        this.D = -1L;
        imageView2.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView.setTag(null);
        textView3.setTag(null);
        textView4.setTag(null);
        textView5.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String special_desc;
        String book_title;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        Integer num = this.C;
        HallBookBean hallBookBean = this.B;
        long j2 = 5 & j;
        int iR = j2 != 0 ? w7b.r(num) + 1 : 0;
        long j3 = 6 & j;
        if (j3 == 0 || hallBookBean == null) {
            special_desc = null;
            book_title = null;
        } else {
            special_desc = hallBookBean.getSpecial_desc();
            book_title = hallBookBean.getBook_title();
        }
        if (j2 != 0) {
            ou2.c(this.u, iR);
            ou2.e(this.y, iR);
        }
        if (j3 != 0) {
            sa2.O(this.v, book_title);
            sa2.O(this.z, special_desc);
        }
        if ((j & 4) != 0) {
            ou2.a(this.x);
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
            this.D = 4L;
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
            x((Integer) obj);
            return true;
        }
        if (4 != i2) {
            return false;
        }
        w((HallBookBean) obj);
        return true;
    }

    public final void w(HallBookBean hallBookBean) {
        this.B = hallBookBean;
        synchronized (this) {
            this.D |= 2;
        }
        notifyPropertyChanged(4);
        q();
    }

    public final void x(Integer num) {
        this.C = num;
        synchronized (this) {
            this.D |= 1;
        }
        notifyPropertyChanged(6);
        q();
    }
}
