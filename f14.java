package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.crazymaple.reelshort.novel.widget.recyclerview.NovelRecyclerView;
import com.newleaf.app.android.victor.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f14 extends w7b {
    public static final SparseIntArray t;
    public final NovelRecyclerView q;
    public final SmartRefreshLayout r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 1);
        sparseIntArray.put(R.id.rv_list, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 3, null, t);
        NovelRecyclerView novelRecyclerView = (NovelRecyclerView) objArrM[2];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[1];
        this.q = novelRecyclerView;
        this.r = smartRefreshLayout;
        this.s = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.s = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.s != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.s = 1L;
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
