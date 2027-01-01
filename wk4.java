package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.view.HorizontalScrollTabView;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wk4 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ HorizontalScrollTabView a;
    public final /* synthetic */ ObservableListMultiTypeAdapter b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk4(HorizontalScrollTabView horizontalScrollTabView, ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        super(null, 4, R.layout.item_discover_second_tab_layout);
        this.a = horizontalScrollTabView;
        this.b = observableListMultiTypeAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, final iq4 iq4Var) {
        holder.getClass();
        iq4Var.getClass();
        String itemName = iq4Var.getItemName();
        if (itemName == null || itemName.length() == 0) {
            TextView textView = ((z75) holder.getDataBinding()).s;
            textView.getClass();
            textView.setVisibility(8);
        } else {
            TextView textView2 = ((z75) holder.getDataBinding()).s;
            textView2.getClass();
            textView2.setVisibility(0);
            ((z75) holder.getDataBinding()).s.setText(iq4Var.getItemName());
            TextView textView3 = ((z75) holder.getDataBinding()).s;
            textView3.getClass();
            boolean isItemSelect = iq4Var.getIsItemSelect();
            int i2 = HorizontalScrollTabView.j;
            textView3.setTextColor(isItemSelect ? ji1.g(R.color.texticon_primary) : ji1.g(R.color.texticon_tertiary));
            textView3.setBackgroundResource(isItemSelect ? R.drawable.bg_ffffff_alpha_20_corner4 : R.drawable.bg_ffffff_alpha_10_corner4);
        }
        ImageView imageView = ((z75) holder.getDataBinding()).r;
        imageView.getClass();
        imageView.setVisibility(8);
        String itemPicture = iq4Var.getItemPicture();
        if (itemPicture != null && itemPicture.length() > 0) {
            ImageView imageView2 = ((z75) holder.getDataBinding()).r;
            imageView2.getClass();
            boolean isItemSelect2 = iq4Var.getIsItemSelect();
            int i3 = HorizontalScrollTabView.j;
            nu4.c(imageView2, isItemSelect2 ? null : ColorStateList.valueOf(ji1.g(R.color.color_ffffff_alpha_50)));
            ImageView imageView3 = ((z75) holder.getDataBinding()).r;
            imageView3.getClass();
            String itemPicture2 = iq4Var.getItemPicture();
            nd4 nd4Var = new nd4(holder, 4);
            Set set = x94.a;
            Context context = imageView3.getContext();
            context.getClass();
            x94.n(context, itemPicture2, new wf4(nd4Var, 1), 8);
        }
        ImageView imageView4 = ((z75) holder.getDataBinding()).q;
        imageView4.getClass();
        final HorizontalScrollTabView horizontalScrollTabView = this.a;
        HorizontalScrollTabView.d(horizontalScrollTabView, imageView4, iq4Var);
        View view = ((z75) holder.getDataBinding()).d;
        final ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.b;
        view.setOnClickListener(new View.OnClickListener() { // from class: vk4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HorizontalScrollTabView horizontalScrollTabView2 = horizontalScrollTabView;
                ObservableArrayList observableArrayList = horizontalScrollTabView2.e;
                int size = observableArrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    T t = observableArrayList.get(i4);
                    i4++;
                    iq4 iq4Var2 = (iq4) t;
                    iq4Var2.setItemSelect(Intrinsics.b(iq4Var2, iq4Var));
                }
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = observableListMultiTypeAdapter;
                observableListMultiTypeAdapter2.notifyItemRangeChanged(0, observableListMultiTypeAdapter2.getItemCount(), Boolean.TRUE);
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                View view3 = holder2.itemView;
                view3.getClass();
                try {
                    if (horizontalScrollTabView2.getChildCount() > 0) {
                        horizontalScrollTabView2.smoothScrollBy(view3.getLeft() - ((horizontalScrollTabView2.getWidth() / 2) - (view3.getWidth() / 2)), 0);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                Function1<Integer, Unit> selectAction = horizontalScrollTabView2.getSelectAction();
                if (selectAction != null) {
                    selectAction.invoke(Integer.valueOf(this.getPosition(holder2)));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        iq4 iq4Var = (iq4) obj;
        holder.getClass();
        iq4Var.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, iq4Var, list);
            return;
        }
        ImageView imageView = ((z75) holder.getDataBinding()).r;
        imageView.getClass();
        if (imageView.getVisibility() == 0) {
            TextView textView = ((z75) holder.getDataBinding()).s;
            textView.getClass();
            textView.setVisibility(8);
            ImageView imageView2 = ((z75) holder.getDataBinding()).r;
            imageView2.getClass();
            boolean isItemSelect = iq4Var.getIsItemSelect();
            int i2 = HorizontalScrollTabView.j;
            nu4.c(imageView2, isItemSelect ? null : ColorStateList.valueOf(ji1.g(R.color.color_ffffff_alpha_50)));
        } else {
            TextView textView2 = ((z75) holder.getDataBinding()).s;
            textView2.getClass();
            boolean isItemSelect2 = iq4Var.getIsItemSelect();
            int i3 = HorizontalScrollTabView.j;
            textView2.setTextColor(isItemSelect2 ? ji1.g(R.color.texticon_primary) : ji1.g(R.color.texticon_tertiary));
            textView2.setBackgroundResource(isItemSelect2 ? R.drawable.bg_ffffff_alpha_20_corner4 : R.drawable.bg_ffffff_alpha_10_corner4);
        }
        ImageView imageView3 = ((z75) holder.getDataBinding()).q;
        imageView3.getClass();
        HorizontalScrollTabView.d(this.a, imageView3, iq4Var);
    }
}
