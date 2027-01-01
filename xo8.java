package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.profile.record.RecordListActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class xo8 extends SupperMultiViewBinder {
    public final int a;

    public xo8(RecordListActivity recordListActivity, int i2) {
        super(recordListActivity);
        this.a = i2;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        wo8 wo8Var = (wo8) c0Var;
        wo8Var.getClass();
        wo8Var.getDataBinding().u(4, obj);
        wo8Var.getDataBinding().h();
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2;
        layoutInflater.getClass();
        viewGroup.getClass();
        int i3 = this.a;
        if (i3 != 2) {
            i2 = i3 != 3 ? R.layout.item_pay_record_layout : R.layout.item_bonus_record_layout;
        } else {
            i2 = R.layout.item_unlock_record_layout;
        }
        w7b w7bVarC = z02.c(layoutInflater, i2, viewGroup, false);
        w7bVarC.s(getMLifecycleOwner());
        return new wo8(w7bVarC);
    }
}
