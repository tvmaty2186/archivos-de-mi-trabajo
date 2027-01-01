package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ip0 extends QuickMultiTypeViewHolder2 {
    public static int c;
    public int a;
    public Pair b;

    public ip0() {
        super(null, 4, R.layout.item_book_detail_recommend_book_layout);
        this.a = 3;
        this.b = jx6.e(3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookInfoEntity bookInfoEntity) {
        boolean z;
        TagBean tagBean;
        String tagName;
        holder.getClass();
        bookInfoEntity.getClass();
        Context context = ((u65) holder.getDataBinding()).d.getContext();
        if (context != null) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                z = u8b.n(activity);
            }
        }
        int i2 = (z69.c || z) ? 4 : 3;
        int i3 = z69.i();
        if (this.a != i2 || c != i3) {
            this.a = i2;
            this.b = jx6.e(i2);
        }
        u65 u65Var = (u65) holder.getDataBinding();
        RoundImageView roundImageView = u65Var.q;
        if (roundImageView.getWidth() != ((Number) this.b.getFirst()).intValue() || roundImageView.getHeight() != ((Number) this.b.getSecond()).intValue()) {
            c6b.a(roundImageView, (Integer) this.b.getFirst(), (Integer) this.b.getSecond());
        }
        f6c.A(u65Var.q, bookInfoEntity.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, false, (Integer) this.b.getFirst(), 6136);
        TextView textView = u65Var.r;
        String book_title = bookInfoEntity.getBook_title();
        String str = "";
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        TextView textView2 = u65Var.s;
        List<TagBean> tag_list = bookInfoEntity.getTag_list();
        if (tag_list != null && (tagBean = (TagBean) CollectionsKt.R(0, tag_list)) != null && (tagName = tagBean.getTagName()) != null) {
            str = tagName;
        }
        textView2.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        Context context = viewGroup.getContext();
        boolean z = false;
        if (context != null) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && u8b.n(activity)) {
                z = true;
            }
        }
        int i2 = (z69.c || z) ? 4 : 3;
        this.a = i2;
        this.b = jx6.e(i2);
        c6b.a(((u65) holderOnCreateViewHolder.getDataBinding()).q, (Integer) this.b.getFirst(), (Integer) this.b.getSecond());
        return holderOnCreateViewHolder;
    }
}
