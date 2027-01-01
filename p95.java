package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p95 extends o95 {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.g_item_bottom, 4);
        sparseIntArray.put(R.id.tv_online_time, 5);
        sparseIntArray.put(R.id.online_time_line, 6);
        sparseIntArray.put(R.id.view_bottom_gradient, 7);
        sparseIntArray.put(R.id.fl_remind_view, 8);
        sparseIntArray.put(R.id.tv_remind_text, 9);
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        boolean z;
        String str;
        String str2;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        HallBookBean hallBookBean = this.y;
        long j2 = j & 6;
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
            RoundImageView roundImageView = this.s;
            Integer numValueOf = Integer.valueOf(i2);
            Set set = x94.a;
            f6c.z(roundImageView, str, numValueOf, null, null, null, x94.q(138, 184), false, false, z, Integer.valueOf(z69.a(138.0f)));
            sa2.O(this.u, str2);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.A = 4L;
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
        this.y = (HallBookBean) obj;
        synchronized (this) {
            this.A |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
