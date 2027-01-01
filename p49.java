package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p49 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ SameTagDialog a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p49(SameTagDialog sameTagDialog, int i2, int i3) {
        super(sameTagDialog, 4, R.layout.item_playing_detail_book);
        this.a = sameTagDialog;
        this.b = i2;
        this.c = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        String tagName;
        TagBean tagBean;
        TagBean tagBean2;
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        int position = getPosition(holder);
        oc5 oc5Var = (oc5) holder.getDataBinding();
        if (oc5Var != null) {
            TextView textView = oc5Var.t;
            RoundImageView roundImageView = oc5Var.r;
            String book_pic = hallBookBean.getBook_pic();
            Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
            SameTagDialog sameTagDialog = this.a;
            Pair pair = sameTagDialog.n;
            boolean zNeedLoadImageForARGB8888 = hallBookBean.needLoadImageForARGB8888();
            Pair pair2 = sameTagDialog.n;
            f6c.A(roundImageView, book_pic, numValueOf, null, null, pair, zNeedLoadImageForARGB8888, pair2 != null ? (Integer) pair2.getFirst() : null, 5560);
            List<TagBean> tag_list = hallBookBean.getTag_list();
            if (tag_list == null || tag_list.isEmpty()) {
                textView.getClass();
                textView.setVisibility(8);
            } else {
                textView.getClass();
                List<TagBean> tag_list2 = hallBookBean.getTag_list();
                if (tag_list2 != null && (tagBean2 = (TagBean) CollectionsKt.P(tag_list2)) != null) {
                    tagBean2.getTagName();
                }
                List<TagBean> tag_list3 = hallBookBean.getTag_list();
                if (tag_list3 == null || (tagBean = (TagBean) CollectionsKt.P(tag_list3)) == null || (tagName = tagBean.getTagName()) == null) {
                    tagName = "";
                }
                textView.setText(tagName);
                textView.setVisibility(0);
            }
            oc5Var.s.getClass();
            hallBookBean.getBook_title();
            TextView textView2 = oc5Var.u;
            textView2.getClass();
            lb0.a0(textView2, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
            goa.n(new qb(sameTagDialog, position, hallBookBean, this, 14), oc5Var.d);
            BookMarkInfo book_mark = hallBookBean.getBook_mark();
            int type = book_mark != null ? book_mark.getType() : 0;
            int i2 = ((h) sameTagDialog.p()).k;
            PvPage pvPage = PvPage.SameTag;
            pvPage.setSceneName(((h) sameTagDialog.p()).p);
            String str = ((h) sameTagDialog.p()).n;
            pvPage.setPageName(str != null ? str : "");
            ExecutorService executorService = od8.a;
            od8.b(pvPage, 0, null, getMLifecycleOwner(), new yd0(position, hallBookBean, type, i2, sameTagDialog), 22);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        RoundImageView roundImageView = ((oc5) holderOnCreateViewHolder.getDataBinding()).r;
        roundImageView.getClass();
        u8b.a(roundImageView, Integer.valueOf(this.b), Integer.valueOf(this.c));
        return holderOnCreateViewHolder;
    }
}
