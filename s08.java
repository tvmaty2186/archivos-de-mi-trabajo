package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s08 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ u08 a;
    public final /* synthetic */ q08 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s08(u08 u08Var, q08 q08Var, SameCastDialog sameCastDialog) {
        super(sameCastDialog, 4, R.layout.item_playing_detail_book);
        this.a = u08Var;
        this.b = q08Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        String tagName;
        TagBean tagBean;
        TagBean tagBean2;
        holder.getClass();
        hallBookBean.getClass();
        if (holder.getDataBinding() instanceof oc5) {
            w7b dataBinding = holder.getDataBinding();
            oc5 oc5Var = dataBinding instanceof oc5 ? (oc5) dataBinding : null;
            if (oc5Var != null) {
                TextView textView = oc5Var.t;
                RoundImageView roundImageView = oc5Var.r;
                ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
                layoutParams.width = z69.a(111.0f);
                layoutParams.height = z69.a(144.0f);
                roundImageView.setLayoutParams(layoutParams);
                f6c.A(oc5Var.r, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(111.0f)), Integer.valueOf(z69.a(144.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(111.0f)), 5560);
                super.onBindViewHolder(holder, hallBookBean);
                int position = getPosition(holder);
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
                View view = oc5Var.d;
                view.getClass();
                u08 u08Var = this.a;
                jr0.L(new qb(u08Var, position, hallBookBean, this, 12), view);
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                int type = book_mark != null ? book_mark.getType() : 0;
                g gVar = u08Var.b;
                int i2 = gVar.f2056i;
                PvPage pvPage = PvPage.SameActor;
                pvPage.setSceneName(gVar.n);
                String str = gVar.o;
                pvPage.setPageName(str != null ? str : "");
                ExecutorService executorService = od8.a;
                od8.b(pvPage, 0, null, getMLifecycleOwner(), new iq2(position, hallBookBean, type, i2, u08Var, this.b), 22);
            }
        }
    }
}
