package defpackage;

import android.content.Context;
import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tt6 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt6(MyListFragment myListFragment, Context context) {
        super(myListFragment, 4, R.layout.item_my_list_empty_data_layout);
        this.a = context;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, qs6 qs6Var) {
        holder.getClass();
        qs6Var.getClass();
        super.onBindViewHolder(holder, qs6Var);
        View view = holder.getDataBinding().d;
        LoadFailView loadFailView = view instanceof LoadFailView ? (LoadFailView) view : null;
        if (loadFailView != null) {
            loadFailView.setAsyncBackground(true);
            loadFailView.setEmptyIconResId(R.drawable.icon_empty_night);
            loadFailView.setEmptyErrorMsg(this.a.getString(R.string.my_library_empty_data_desc));
            loadFailView.setShowButtonToEmpty(false);
            loadFailView.h();
        }
    }
}
