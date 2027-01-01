package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.InteractiveListActivity;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.a;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m35 extends QuickMultiTypeViewHolder2 {
    public final InteractiveListActivity a;
    public final a b;
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m35(InteractiveListActivity interactiveListActivity, a aVar, String str) {
        super(interactiveListActivity, 4, R.layout.item_interactive_list_layout);
        str.getClass();
        this.a = interactiveListActivity;
        this.b = aVar;
        this.c = str;
    }

    public static void a(Context context, String str, int i2, String str2, String str3, Integer num) {
        int i3 = FilterTagBookActivity.H;
        q57.g(context, "props_interactive_list", str, 0, 1, 0, "", str2, str3, Integer.valueOf(i2 + 1), null, null, 97004, null, num, null, 44032);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, final HallBookBean hallBookBean) {
        TagBean tagBean;
        TagBean tagBean2;
        TagBean tagBean3;
        TagBean tagBean4;
        holder.getClass();
        hallBookBean.getClass();
        final int position = getPosition(holder);
        final t95 t95Var = (t95) holder.getDataBinding();
        RoundImageView roundImageView = t95Var.s;
        ImageView imageView = t95Var.r;
        TextView textView = t95Var.v;
        TextView textView2 = t95Var.y;
        TextView textView3 = t95Var.x;
        f6c.A(roundImageView, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(90.0f)), Integer.valueOf(z69.a(120.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(90.0f)), 5560);
        TextView textView4 = t95Var.u;
        String book_title = hallBookBean.getBook_title();
        String str = "";
        if (book_title == null) {
            book_title = "";
        }
        textView4.setText(book_title);
        w34.m(textView4);
        String special_desc = hallBookBean.getSpecial_desc();
        if (special_desc == null) {
            special_desc = "";
        }
        textView.setText(special_desc);
        w34.m(textView);
        TextView textView5 = t95Var.w;
        textView5.getClass();
        lb0.a0(textView5, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        ou2.b(t95Var.q, hallBookBean.getBook_mark());
        List<TagBean> tag_list = hallBookBean.getTag_list();
        ArrayList arrayList = null;
        c6b.g(textView3, (tag_list == null || (tagBean4 = (TagBean) CollectionsKt.R(0, tag_list)) == null) ? null : tagBean4.getTagName());
        List<TagBean> tag_list2 = hallBookBean.getTag_list();
        c6b.g(textView2, (tag_list2 == null || (tagBean3 = (TagBean) CollectionsKt.R(1, tag_list2)) == null) ? null : tagBean3.getTagName());
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: j35
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TagBean tagBean5;
                String tagId;
                TagBean tagBean6;
                String tagId2;
                int i3 = i2;
                HallBookBean hallBookBean2 = hallBookBean;
                t95 t95Var2 = t95Var;
                switch (i3) {
                    case 0:
                        TextView textView6 = t95Var2.x;
                        Context context = textView6.getContext();
                        context.getClass();
                        String string = textView6.getText().toString();
                        String book_id = hallBookBean2.getBook_id();
                        List<TagBean> tag_list3 = hallBookBean2.getTag_list();
                        m35.a(context, string, position, book_id, (tag_list3 == null || (tagBean5 = (TagBean) CollectionsKt.R(0, tag_list3)) == null || (tagId = tagBean5.getTagId()) == null) ? "" : tagId, Integer.valueOf(hallBookBean2.getBook_type()));
                        break;
                    default:
                        TextView textView7 = t95Var2.y;
                        Context context2 = textView7.getContext();
                        context2.getClass();
                        String string2 = textView7.getText().toString();
                        String book_id2 = hallBookBean2.getBook_id();
                        List<TagBean> tag_list4 = hallBookBean2.getTag_list();
                        m35.a(context2, string2, position, book_id2, (tag_list4 == null || (tagBean6 = (TagBean) CollectionsKt.R(1, tag_list4)) == null || (tagId2 = tagBean6.getTagId()) == null) ? "" : tagId2, Integer.valueOf(hallBookBean2.getBook_type()));
                        break;
                }
                return Unit.a;
            }
        }, textView3);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: j35
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TagBean tagBean5;
                String tagId;
                TagBean tagBean6;
                String tagId2;
                int i4 = i3;
                HallBookBean hallBookBean2 = hallBookBean;
                t95 t95Var2 = t95Var;
                switch (i4) {
                    case 0:
                        TextView textView6 = t95Var2.x;
                        Context context = textView6.getContext();
                        context.getClass();
                        String string = textView6.getText().toString();
                        String book_id = hallBookBean2.getBook_id();
                        List<TagBean> tag_list3 = hallBookBean2.getTag_list();
                        m35.a(context, string, position, book_id, (tag_list3 == null || (tagBean5 = (TagBean) CollectionsKt.R(0, tag_list3)) == null || (tagId = tagBean5.getTagId()) == null) ? "" : tagId, Integer.valueOf(hallBookBean2.getBook_type()));
                        break;
                    default:
                        TextView textView7 = t95Var2.y;
                        Context context2 = textView7.getContext();
                        context2.getClass();
                        String string2 = textView7.getText().toString();
                        String book_id2 = hallBookBean2.getBook_id();
                        List<TagBean> tag_list4 = hallBookBean2.getTag_list();
                        m35.a(context2, string2, position, book_id2, (tag_list4 == null || (tagBean6 = (TagBean) CollectionsKt.R(1, tag_list4)) == null || (tagId2 = tagBean6.getTagId()) == null) ? "" : tagId2, Integer.valueOf(hallBookBean2.getBook_type()));
                        break;
                }
                return Unit.a;
            }
        }, textView2);
        imageView.getClass();
        lb0.X(imageView, hallBookBean.isCollect());
        goa.n(new k35(hallBookBean, t95Var, this, position), imageView);
        goa.n(new k35(position, hallBookBean, this, t95Var), t95Var.d);
        ItemFilterTagLayout itemFilterTagLayout = t95Var.t;
        itemFilterTagLayout.getClass();
        if (!itemFilterTagLayout.isLaidOut() || itemFilterTagLayout.isLayoutRequested()) {
            itemFilterTagLayout.addOnLayoutChangeListener(new gn3(t95Var, hallBookBean, position));
            return;
        }
        try {
            List<TagBean> tag_list3 = hallBookBean.getTag_list();
            if (tag_list3 != null && (!tag_list3.isEmpty())) {
                arrayList = new ArrayList();
                ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
                if ((layoutParams == null || layoutParams.width != 0) && (tagBean = (TagBean) CollectionsKt.R(0, hallBookBean.getTag_list())) != null) {
                    String tagId = tagBean.getTagId();
                    if (tagId == null && (tagId = tagBean.getTagName()) == null) {
                        tagId = "";
                    }
                    arrayList.add(tagId);
                }
                ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                if ((layoutParams2 == null || layoutParams2.width != 0) && (tagBean2 = (TagBean) CollectionsKt.R(1, hallBookBean.getTag_list())) != null) {
                    String tagId2 = tagBean2.getTagId();
                    if (tagId2 == null) {
                        String tagName = tagBean2.getTagName();
                        if (tagName != null) {
                            str = tagName;
                        }
                    } else {
                        str = tagId2;
                    }
                    arrayList.add(str);
                }
            }
            BookMarkInfo book_mark = hallBookBean.getBook_mark();
            int type = book_mark != null ? book_mark.getType() : 0;
            ExecutorService executorService = od8.a;
            od8.b(PvPage.PropsInteractiveList, 0, null, null, new l35(position, hallBookBean, type, arrayList), 30);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
