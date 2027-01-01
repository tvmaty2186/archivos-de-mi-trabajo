package defpackage;

import android.text.TextWatcher;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ja extends w7b {
    public static final rl7 A;
    public static final SparseIntArray B;
    public final EditText q;
    public final ImageView r;
    public final ImageView s;
    public final LoadFailView t;
    public final RecyclerView u;
    public final SmartRefreshLayout v;
    public final tw4 w;
    public SearchViewModel x;
    public final h9c y;
    public long z;

    static {
        rl7 rl7Var = new rl7(11);
        A = rl7Var;
        rl7Var.g0(0, new int[]{3}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.ll_title_search, 4);
        sparseIntArray.put(R.id.iv_back, 5);
        sparseIntArray.put(R.id.ll_search, 6);
        sparseIntArray.put(R.id.iv_search_icon, 7);
        sparseIntArray.put(R.id.img_search_close, 8);
        sparseIntArray.put(R.id.smart_layout, 9);
        sparseIntArray.put(R.id.rc_list, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(View view) {
        super(view, 3, null);
        Object[] objArrM = w7b.m(view, 11, A, B);
        EditText editText = (EditText) objArrM[1];
        ImageView imageView = (ImageView) objArrM[8];
        ImageView imageView2 = (ImageView) objArrM[5];
        LoadFailView loadFailView = (LoadFailView) objArrM[2];
        RecyclerView recyclerView = (RecyclerView) objArrM[10];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[9];
        tw4 tw4Var = (tw4) objArrM[3];
        this.q = editText;
        this.r = imageView;
        this.s = imageView2;
        this.t = loadFailView;
        this.u = recyclerView;
        this.v = smartRefreshLayout;
        this.w = tw4Var;
        this.y = new h9c(this, 2);
        this.z = -1L;
        editText.setTag(null);
        loadFailView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    @Override // defpackage.w7b
    public final void d() {
        long j;
        String str;
        UIStatus uIStatus;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        SearchViewModel searchViewModel = this.x;
        if ((30 & j) != 0) {
            if ((j & 26) == 0) {
                uIStatus = null;
            } else {
                mr6 mr6Var = searchViewModel != null ? searchViewModel.g : null;
                v(1, mr6Var);
                if (mr6Var != null) {
                    uIStatus = (UIStatus) mr6Var.getValue();
                } else {
                    uIStatus = null;
                }
            }
            if ((j & 28) == 0) {
                str = null;
            } else {
                mr6 mr6Var2 = searchViewModel != null ? searchViewModel.f2323i : null;
                v(2, mr6Var2);
                if (mr6Var2 != null) {
                    str = (String) mr6Var2.getValue();
                } else {
                    str = null;
                }
            }
        } else {
            str = null;
            uIStatus = null;
        }
        if ((28 & j) != 0) {
            sa2.O(this.q, str);
        }
        if ((16 & j) != 0) {
            EditText editText = this.q;
            h9c h9cVar = this.y;
            ct8 ct8Var = h9cVar != null ? new ct8(h9cVar, 4) : null;
            int i2 = qv5.a;
            Object tag = editText.getTag(R.id.textWatcher);
            editText.setTag(R.id.textWatcher, ct8Var);
            TextWatcher textWatcher = (TextWatcher) tag;
            if (textWatcher != null) {
                editText.removeTextChangedListener(textWatcher);
            }
            if (ct8Var != null) {
                editText.addTextChangedListener(ct8Var);
            }
        }
        if ((j & 26) != 0) {
            c6b.e(this.t, uIStatus);
        }
        this.w.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.w.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 16L;
        }
        this.w.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 4;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.w.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.x = (SearchViewModel) obj;
        synchronized (this) {
            this.z |= 8;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
