package defpackage;

import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cra extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ Function2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cra(ds5 ds5Var, Function2 function2) {
        super(ds5Var, 4, R.layout.item_book_detail_common_tag_layout);
        this.a = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, TagBean tagBean) {
        holder.getClass();
        tagBean.getClass();
        int position = getPosition(holder);
        s65 s65Var = (s65) holder.getDataBinding();
        TextView textView = s65Var.q;
        String tagName = tagBean.getTagName();
        if (tagName == null) {
            tagName = "";
        }
        textView.setText(tagName);
        goa.n(new vb(this.a, position, tagBean, 18), s65Var.d);
    }
}
