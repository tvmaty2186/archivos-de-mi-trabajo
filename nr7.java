package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nr7 extends QuickMultiTypeViewHolder2 {
    public final Function2 a;
    public final Function2 b;

    public nr7(ds5 ds5Var, Function2 function2, Function2 function3) {
        super(ds5Var, 0, R.layout.item_plant_grass_series_detail_book);
        this.a = function2;
        this.b = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        ec5 ec5Var = (ec5) holder.getDataBinding();
        AppCompatTextView appCompatTextView = ec5Var.y;
        ItemFilterTagLayout itemFilterTagLayout = ec5Var.t;
        String book_title = hallBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        appCompatTextView.setText(book_title);
        AppCompatTextView appCompatTextView2 = ec5Var.v;
        String special_desc = hallBookBean.getSpecial_desc();
        if (special_desc == null) {
            special_desc = "";
        }
        appCompatTextView2.setText(special_desc);
        List<TagBean> tag_list = hallBookBean.getTag_list();
        int i2 = 8;
        if (tag_list == null || !(!tag_list.isEmpty())) {
            itemFilterTagLayout.getClass();
            itemFilterTagLayout.setVisibility(8);
        } else {
            itemFilterTagLayout.getClass();
            itemFilterTagLayout.setVisibility(0);
            AppCompatTextView appCompatTextView3 = ec5Var.w;
            appCompatTextView3.getClass();
            TagBean tagBean = (TagBean) CollectionsKt.R(0, hallBookBean.getTag_list());
            String tagName = tagBean != null ? tagBean.getTagName() : null;
            appCompatTextView3.setText(tagName == null ? "" : tagName);
            appCompatTextView3.setVisibility((tagName == null || StringsKt.V(tagName)) ? 8 : 0);
            AppCompatTextView appCompatTextView4 = ec5Var.x;
            appCompatTextView4.getClass();
            TagBean tagBean2 = (TagBean) CollectionsKt.R(1, hallBookBean.getTag_list());
            String tagName2 = tagBean2 != null ? tagBean2.getTagName() : null;
            appCompatTextView4.setText(tagName2 != null ? tagName2 : "");
            if (tagName2 != null && !StringsKt.V(tagName2)) {
                i2 = 0;
            }
            appCompatTextView4.setVisibility(i2);
        }
        ec5Var.q.h(hallBookBean.getBook_mark());
        ec5Var.u.setProgress(jg8.d(hallBookBean.getRead_progress(), 0, 100) / 100.0f);
        f6c.A(ec5Var.s, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(goa.e(96.0f)), Integer.valueOf(goa.e(128.0f))), false, null, 7864);
        goa.n(new ft6(this, 4, hallBookBean, holder), ec5Var.d);
        this.b.invoke(hallBookBean, Integer.valueOf(getPosition(holder)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        FrameLayout frameLayout = ((ec5) holderOnCreateViewHolder.getDataBinding()).r;
        frameLayout.getClass();
        u8b.r(goa.e(8.0f), frameLayout);
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        ec5 ec5Var = (ec5) holder.getDataBinding();
        ec5Var.d.setOnClickListener(null);
        ec5Var.s.setImageDrawable(null);
        super.onViewRecycled(holder);
    }
}
