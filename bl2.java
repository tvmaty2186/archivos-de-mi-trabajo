package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.SmartRefreshLayoutV2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bl2 extends w7b {
    public static final SparseIntArray C;
    public final geb A;
    public long B;
    public final Group q;
    public final RoundImageView r;
    public final ImageView s;
    public final LoadFailView t;
    public final SmartRefreshLayoutV2 u;
    public final MaxHeightRecyclerView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.refresh_view, 1);
        sparseIntArray.put(R.id.rlv_list, 2);
        sparseIntArray.put(R.id.group_book_info, 3);
        sparseIntArray.put(R.id.v_book_detail_entry, 4);
        sparseIntArray.put(R.id.iv_book_poster, 5);
        sparseIntArray.put(R.id.tv_book_title, 6);
        sparseIntArray.put(R.id.tv_book_update_status, 7);
        sparseIntArray.put(R.id.iv_arrow, 8);
        sparseIntArray.put(R.id.v_vip_discount_card, 9);
        sparseIntArray.put(R.id.tv_title, 10);
        sparseIntArray.put(R.id.iv_close, 11);
        sparseIntArray.put(R.id.load_fail_view, 12);
    }

    public bl2(View view) {
        Object[] objArrM = w7b.m(view, 13, null, C);
        Group group = (Group) objArrM[3];
        RoundImageView roundImageView = (RoundImageView) objArrM[5];
        ImageView imageView = (ImageView) objArrM[11];
        LoadFailView loadFailView = (LoadFailView) objArrM[12];
        SmartRefreshLayoutV2 smartRefreshLayoutV2 = (SmartRefreshLayoutV2) objArrM[1];
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) objArrM[2];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[10];
        View view2 = (View) objArrM[4];
        geb gebVar = new geb((ViewStub) objArrM[9]);
        super(view, 0, null);
        this.q = group;
        this.r = roundImageView;
        this.s = imageView;
        this.t = loadFailView;
        this.u = smartRefreshLayoutV2;
        this.v = maxHeightRecyclerView;
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = view2;
        this.A = gebVar;
        this.B = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.B = 0L;
        }
        w7b w7bVar = (w7b) this.A.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 1L;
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
