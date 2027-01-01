package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xbb extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final CheckBox q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final LinearLayout t;
    public final RecyclerView u;
    public final View v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final ConstraintLayout y;
    public final geb z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.ll_title, 1);
        sparseIntArray.put(R.id.title_view, 2);
        sparseIntArray.put(R.id.fl_back, 3);
        sparseIntArray.put(R.id.unlock_container_layout, 4);
        sparseIntArray.put(R.id.tv_unlock_title, 5);
        sparseIntArray.put(R.id.tv_sub_title, 6);
        sparseIntArray.put(R.id.rv_unlock, 7);
        sparseIntArray.put(R.id.checkbox, 8);
        sparseIntArray.put(R.id.vs_balance_panel, 9);
    }

    public xbb(View view) {
        Object[] objArrM = w7b.m(view, 10, null, B);
        CheckBox checkBox = (CheckBox) objArrM[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[3];
        LinearLayout linearLayout = (LinearLayout) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[7];
        View view2 = (View) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[5];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[4];
        geb gebVar = new geb((ViewStub) objArrM[9]);
        super(view, 0, null);
        this.q = checkBox;
        this.r = constraintLayout;
        this.s = imageView;
        this.t = linearLayout;
        this.u = recyclerView;
        this.v = view2;
        this.w = appCompatTextView;
        this.x = appCompatTextView2;
        this.y = constraintLayout2;
        this.z = gebVar;
        this.A = -1L;
        constraintLayout.setTag(null);
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.A = 0L;
        }
        w7b w7bVar = (w7b) this.z.b;
        if (w7bVar != null) {
            w7bVar.g();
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
            this.A = 1L;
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
