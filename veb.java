package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class veb extends w7b {
    public static final SparseIntArray w;
    public final TextView q;
    public final ConstraintLayout r;
    public final Group s;
    public final RecyclerView t;
    public final TextView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.group_upload, 1);
        sparseIntArray.put(R.id.iv_upload_tip, 2);
        sparseIntArray.put(R.id.tv_upload_tip, 3);
        sparseIntArray.put(R.id.rv_selected, 4);
        sparseIntArray.put(R.id.tv_selected_count, 5);
        sparseIntArray.put(R.id.btn_add, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public veb(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, w);
        TextView textView = (TextView) objArrM[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        Group group = (Group) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[4];
        TextView textView2 = (TextView) objArrM[5];
        this.q = textView;
        this.r = constraintLayout;
        this.s = group;
        this.t = recyclerView;
        this.u = textView2;
        this.v = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 1L;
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
