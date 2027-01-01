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
public final class n95 extends w7b {
    public static final SparseIntArray x;
    public final BookMarkView q;
    public final RoundImageView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public HallBookBean v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.play_progress, 4);
        sparseIntArray.put(R.id.tv_current_episode, 5);
        sparseIntArray.put(R.id.tv_total_episode, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        BookMarkView bookMarkView = (BookMarkView) objArrM[2];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[5];
        TextView textView3 = (TextView) objArrM[6];
        this.q = bookMarkView;
        this.r = roundImageView;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.w = -1L;
        bookMarkView.setTag(null);
        roundImageView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        boolean z;
        String str;
        String str2;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        HallBookBean hallBookBean = this.v;
        long j2 = j & 3;
        int i2 = 0;
        BookMarkInfo bookMarkInfo = null;
        if (j2 == 0) {
            z = false;
            str = null;
            str2 = null;
        } else if (hallBookBean != null) {
            boolean zNeedLoadImageForARGB8888 = hallBookBean.needLoadImageForARGB8888();
            String book_pic = hallBookBean.getBook_pic();
            String book_title = hallBookBean.getBook_title();
            BookMarkInfo book_mark = hallBookBean.getBook_mark();
            z = zNeedLoadImageForARGB8888;
            i2 = R.drawable.icon_poster_default;
            str2 = book_title;
            str = book_pic;
            bookMarkInfo = book_mark;
        } else {
            z = false;
            str2 = null;
            i2 = R.drawable.icon_poster_default;
            str = null;
        }
        if (j2 != 0) {
            ou2.b(this.q, bookMarkInfo);
            RoundImageView roundImageView = this.r;
            Integer numValueOf = Integer.valueOf(i2);
            Set set = x94.a;
            f6c.z(roundImageView, str, numValueOf, null, null, null, x94.q(102, 136), false, false, z, Integer.valueOf(z69.a(102.0f)));
            sa2.O(this.s, str2);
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
            this.w = 2L;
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
        this.v = (HallBookBean) obj;
        synchronized (this) {
            this.w |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
