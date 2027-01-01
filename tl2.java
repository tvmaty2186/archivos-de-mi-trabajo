package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tl2 extends w7b {
    public static final SparseIntArray y;
    public final ImageView q;
    public final LoadFailView r;
    public final RecyclerView s;
    public final SmartRefreshLayout t;
    public final View u;
    public final TextView v;
    public h w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.touch_bar, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.close, 4);
        sparseIntArray.put(R.id.smart_layout, 5);
        sparseIntArray.put(R.id.rc_list, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl2(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 7, null, y);
        ImageView imageView = (ImageView) objArrM[4];
        LoadFailView loadFailView = (LoadFailView) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[6];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[5];
        View view2 = (View) objArrM[2];
        TextView textView = (TextView) objArrM[3];
        this.q = imageView;
        this.r = loadFailView;
        this.s = recyclerView;
        this.t = smartRefreshLayout;
        this.u = view2;
        this.v = textView;
        this.x = -1L;
        loadFailView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        h hVar = this.w;
        long j2 = j & 7;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = hVar != null ? hVar.g : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.e(this.r, uIStatus);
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
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.w = (h) obj;
        synchronized (this) {
            this.x |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
