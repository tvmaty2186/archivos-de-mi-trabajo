package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class oqa extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ UgcRemoveSeriesFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqa(UgcRemoveSeriesFragment ugcRemoveSeriesFragment, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_ugc_remove_book);
        this.a = ugcRemoveSeriesFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, UgcDraftBook ugcDraftBook) {
        holder.getClass();
        ugcDraftBook.getClass();
        super.onBindViewHolder(holder, ugcDraftBook);
        cf5 cf5Var = (cf5) holder.getDataBinding();
        ImageView imageView = cf5Var.t;
        TextView textView = cf5Var.v;
        f6c.A(imageView, ugcDraftBook.getPic(), Integer.valueOf(R.drawable.icon_poster_default), null, Float.valueOf(8.0f), null, false, null, 8168);
        cf5Var.q.h(ugcDraftBook.getBookMark());
        TextView textView2 = cf5Var.w;
        String title = ugcDraftBook.getTitle();
        if (title == null) {
            title = "";
        }
        textView2.setText(title);
        List<TagBean> tagList = ugcDraftBook.getTagList();
        if (tagList == null) {
            tagList = EmptyList.INSTANCE;
        }
        List<TagBean> list = tagList;
        boolean zIsEmpty = list.isEmpty();
        ItemFilterTagLayout itemFilterTagLayout = cf5Var.u;
        if (zIsEmpty) {
            itemFilterTagLayout.getClass();
            itemFilterTagLayout.setVisibility(8);
        } else {
            itemFilterTagLayout.getClass();
            itemFilterTagLayout.setVisibility(0);
            TextView textView3 = cf5Var.x;
            if (list.isEmpty()) {
                textView3.getClass();
                textView3.setVisibility(8);
            } else {
                textView3.getClass();
                textView3.setVisibility(0);
                textView3.setText(tagList.get(0).getTagName());
            }
            TextView textView4 = cf5Var.y;
            if (tagList.size() > 1) {
                textView4.getClass();
                textView4.setVisibility(0);
                textView4.setText(tagList.get(1).getTagName());
            } else {
                textView4.getClass();
                textView4.setVisibility(8);
            }
        }
        boolean zIsOffline = ugcDraftBook.isOffline();
        ConstraintLayout constraintLayout = cf5Var.r;
        if (zIsOffline) {
            constraintLayout.setAlpha(0.4f);
            textView.getClass();
            textView.setVisibility(0);
            textView.setText(ugcDraftBook.getDesc());
        } else {
            constraintLayout.setAlpha(1.0f);
            String desc = ugcDraftBook.getDesc();
            if (desc == null || StringsKt.V(desc)) {
                textView.getClass();
                textView.setVisibility(8);
            } else {
                textView.getClass();
                textView.setVisibility(0);
                textView.setText(ugcDraftBook.getDesc());
            }
        }
        ImageView imageView2 = cf5Var.s;
        UgcRemoveSeriesFragment ugcRemoveSeriesFragment = this.a;
        imageView2.setImageResource(ugcRemoveSeriesFragment.f2301i.contains(ugcDraftBook.getBookId()) ? R.drawable.icon_item_library_check_true3 : R.drawable.icon_ugc_playlist_unselected);
        goa.n(new vr9(6, ugcRemoveSeriesFragment, ugcDraftBook), cf5Var.d);
    }
}
