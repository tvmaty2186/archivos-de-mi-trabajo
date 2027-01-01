package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jq2 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jq2(ds5 ds5Var, int i2, int i3) {
        super(ds5Var, i2);
        this.a = i3;
    }

    public static void a(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, lf4 lf4Var) {
        baseRecyclerViewRootViewHolder.getClass();
        lf4Var.getClass();
        View view = baseRecyclerViewRootViewHolder.itemView;
        view.getClass();
        LoadFailView loadFailView = (LoadFailView) view;
        loadFailView.setAsyncBackground(true);
        loadFailView.setEmptyIconResId(R.drawable.icon_rotary_grey);
        String str = lf4Var.a;
        if (str == null) {
            str = "";
        }
        loadFailView.setEmptyErrorMsg(str);
        loadFailView.h();
    }

    public void b(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ag4 ag4Var) {
        boolean z;
        int i2 = this.a;
        baseRecyclerViewRootViewHolder.getClass();
        ag4Var.getClass();
        switch (i2) {
            case 1:
                super.onBindViewHolder(baseRecyclerViewRootViewHolder, ag4Var);
                TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_shelf_name);
                z = ag4Var.a.length() > 0;
                View view = baseRecyclerViewRootViewHolder.itemView;
                view.getClass();
                goa.b(z69.a(z ? 12.0f : 1.0f), view);
                textView.setText(ag4Var.a);
                textView.setVisibility(z ? 0 : 8);
                break;
            default:
                super.onBindViewHolder(baseRecyclerViewRootViewHolder, ag4Var);
                TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_shelf_name);
                z = ag4Var.a.length() > 0;
                View view2 = baseRecyclerViewRootViewHolder.itemView;
                view2.getClass();
                goa.b(z69.a(z ? 8.0f : 1.0f), view2);
                textView2.setText(ag4Var.a);
                textView2.setVisibility(z ? 0 : 8);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        switch (this.a) {
            case 0:
                a((BaseRecyclerViewRootViewHolder) c0Var, (lf4) obj);
                break;
            case 1:
                b((BaseRecyclerViewRootViewHolder) c0Var, (ag4) obj);
                break;
            case 2:
                b((BaseRecyclerViewRootViewHolder) c0Var, (ag4) obj);
                break;
            default:
                super.onBindViewHolder(c0Var, obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2 = this.a;
        layoutInflater.getClass();
        viewGroup.getClass();
        switch (i2) {
            case 0:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
                View view = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
                view.getClass();
                u8b.t(view);
                return baseRecyclerViewRootViewHolderOnCreateViewHolder;
            case 1:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder2 = super.onCreateViewHolder(layoutInflater, viewGroup);
                View view2 = baseRecyclerViewRootViewHolderOnCreateViewHolder2.itemView;
                view2.getClass();
                u8b.t(view2);
                return baseRecyclerViewRootViewHolderOnCreateViewHolder2;
            case 2:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder3 = super.onCreateViewHolder(layoutInflater, viewGroup);
                View view3 = baseRecyclerViewRootViewHolderOnCreateViewHolder3.itemView;
                view3.getClass();
                u8b.t(view3);
                return baseRecyclerViewRootViewHolderOnCreateViewHolder3;
            default:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder4 = super.onCreateViewHolder(layoutInflater, viewGroup);
                ((ImageView) baseRecyclerViewRootViewHolderOnCreateViewHolder4.view(R.id.iv_arrow)).setScaleX(ji1.x() ? -1.0f : 1.0f);
                goa.n(new hu2(baseRecyclerViewRootViewHolderOnCreateViewHolder4, 2), baseRecyclerViewRootViewHolderOnCreateViewHolder4.itemView);
                return baseRecyclerViewRootViewHolderOnCreateViewHolder4;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    public /* bridge */ /* synthetic */ void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, Object obj) {
        switch (this.a) {
            case 0:
                a(baseRecyclerViewRootViewHolder, (lf4) obj);
                break;
            case 1:
                b(baseRecyclerViewRootViewHolder, (ag4) obj);
                break;
            case 2:
                b(baseRecyclerViewRootViewHolder, (ag4) obj);
                break;
            default:
                super.onBindViewHolder(baseRecyclerViewRootViewHolder, obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final /* bridge */ /* synthetic */ c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return onCreateViewHolder(layoutInflater, viewGroup);
    }
}
