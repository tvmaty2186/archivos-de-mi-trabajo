package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h21 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ CategoryFilterViewV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h21(CategoryFilterViewV2 categoryFilterViewV2, AppCompatActivity appCompatActivity) {
        super(appCompatActivity, R.layout.item_category_group_expand_v2_view);
        this.a = categoryFilterViewV2;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, g21 g21Var) {
        baseRecyclerViewRootViewHolder.getClass();
        g21Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, g21Var);
        ImageView imageView = (ImageView) baseRecyclerViewRootViewHolder.view(R.id.img_icon);
        imageView.setRotation(g21Var.a ? 180.0f : 0.0f);
        imageView.setColorFilter(ji1.g(R.color.rs_texticon_default_tertiary));
        ((TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_view)).setText(ji1.o(g21Var.a ? R.string.collapse : R.string.expand));
        jr0.K(100, baseRecyclerViewRootViewHolder.view(R.id.main_layout), new c0(21, g21Var, this.a));
    }
}
