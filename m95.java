package defpackage;

import android.view.View;
import android.widget.ImageView;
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
public final class m95 extends w7b {
    public final BookMarkView q;
    public final RoundImageView r;
    public final ImageView s;
    public final TextView t;
    public final TextView u;
    public HallBookBean v;
    public Integer w;
    public long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, null);
        BookMarkView bookMarkView = (BookMarkView) objArrM[2];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        ImageView imageView = (ImageView) objArrM[3];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[4];
        this.q = bookMarkView;
        this.r = roundImageView;
        this.s = imageView;
        this.t = textView;
        this.u = textView2;
        this.x = -1L;
        bookMarkView.setTag(null);
        roundImageView.setTag(null);
        imageView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView.setTag(null);
        textView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String str;
        String book_pic;
        int i2;
        boolean z;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        Integer num = this.w;
        HallBookBean hallBookBean = this.v;
        long j2 = 6 & j;
        BookMarkInfo book_mark = null;
        if (j2 != 0) {
            i2 = R.drawable.icon_poster_default;
            if (hallBookBean != null) {
                boolean zNeedLoadImageForARGB8888 = hallBookBean.needLoadImageForARGB8888();
                book_pic = hallBookBean.getBook_pic();
                String book_title = hallBookBean.getBook_title();
                z = zNeedLoadImageForARGB8888;
                book_mark = hallBookBean.getBook_mark();
                str = book_title;
            } else {
                str = null;
                book_pic = null;
                z = false;
            }
        } else {
            str = null;
            book_pic = null;
            i2 = 0;
            z = false;
        }
        long j3 = j & 5;
        int iR = j3 != 0 ? w7b.r(num) + 1 : 0;
        if (j2 != 0) {
            ou2.b(this.q, book_mark);
            int i3 = i2;
            RoundImageView roundImageView = this.r;
            Integer numValueOf = Integer.valueOf(i3);
            Set set = x94.a;
            f6c.z(roundImageView, book_pic, numValueOf, null, null, null, x94.q(108, 144), false, false, z, Integer.valueOf(z69.a(108.0f)));
            sa2.O(this.t, str);
        }
        if (j3 != 0) {
            ou2.c(this.s, iR);
            ou2.e(this.u, iR);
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
            this.w = (Integer) obj;
            synchronized (this) {
                this.x |= 1;
            }
            notifyPropertyChanged(6);
            q();
            return true;
        }
        if (4 != i2) {
            return false;
        }
        this.v = (HallBookBean) obj;
        synchronized (this) {
            this.x |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
