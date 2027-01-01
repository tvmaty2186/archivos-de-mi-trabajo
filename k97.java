package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.BookDetailTotalChapterModel;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailFragment;
import com.crazymaple.reelshort.novel.bookdetails.viewmodel.a;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class k97 extends QuickMultiTypeViewHolder2 {
    public final ds5 a;
    public final a b;
    public final gb6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k97(ds5 ds5Var, a aVar, gb6 gb6Var) {
        super(ds5Var, 4, R.layout.item_novel_book_detail_head_layout);
        gb6Var.getClass();
        this.a = ds5Var;
        this.b = aVar;
        this.c = gb6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, g97 g97Var) {
        holder.getClass();
        g97Var.getClass();
        ub5 ub5Var = (ub5) holder.getDataBinding();
        BookInfoEntity bookInfoEntity = (BookInfoEntity) g97Var.b;
        ImageView imageView = ub5Var.q;
        TextView textView = ub5Var.y;
        TextView textView2 = ub5Var.z;
        AppCompatTextView appCompatTextView = ub5Var.u;
        AppCompatTextView appCompatTextView2 = ub5Var.C;
        ExpandTextView2 expandTextView2 = ub5Var.v;
        f6c.A(imageView, bookInfoEntity.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, false, Integer.valueOf(goa.e(120.0f)), 6136);
        AppCompatTextView appCompatTextView3 = ub5Var.w;
        String book_title = bookInfoEntity.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        appCompatTextView3.setText(book_title);
        String strC = g97Var.c();
        if (strC.length() > 0) {
            appCompatTextView.setText(ji1.p(R.string.author_lab_s, strC));
            appCompatTextView.setVisibility(0);
        } else {
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
        }
        String publisher = bookInfoEntity.getPublisher();
        if (publisher == null || publisher.length() <= 0) {
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(8);
        } else {
            appCompatTextView2.setText(ji1.p(R.string.publisher_lab_s, bookInfoEntity.getPublisher()));
            appCompatTextView2.setVisibility(0);
        }
        ub5Var.F.setText(mq5.R(bookInfoEntity.getRead_num()));
        ub5Var.B.setText(mq5.R(bookInfoEntity.getCollect_num()));
        ub5Var.H.setText(mq5.R(bookInfoEntity.getTotal_words()));
        expandTextView2.setMaxLimitLines(10);
        expandTextView2.setClickExpandAction(new ks6(ub5Var, 12));
        expandTextView2.setClickExpandMaxLimitLinesAction(new h63(29, this, bookInfoEntity));
        String special_desc = bookInfoEntity.getSpecial_desc();
        expandTextView2.setContentText(special_desc != null ? special_desc : "");
        textView2.getClass();
        textView2.setVisibility(8);
        goa.n(new l25(ub5Var, 12), textView2);
        ub5Var.x.setText(bookInfoEntity.getUpdateStatusDesc());
        Integer update_status = bookInfoEntity.getUpdate_status();
        if (update_status != null && update_status.intValue() == 1) {
            textView.getClass();
            textView.setVisibility(8);
        } else {
            textView.getClass();
            w34.M(textView, bookInfoEntity.getUpdateScheduleText());
        }
        RecyclerView recyclerView = ub5Var.s;
        recyclerView.getClass();
        List<TagBean> tag_list = bookInfoEntity.getTag_list();
        List<TagBean> list = tag_list;
        if (list == null || list.isEmpty()) {
            recyclerView.setVisibility(8);
        } else {
            recyclerView.setVisibility(0);
            q adapter = recyclerView.getAdapter();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
            if (observableListMultiTypeAdapter != null) {
                if (tag_list == null) {
                    tag_list = EmptyList.INSTANCE;
                }
                observableListMultiTypeAdapter.setItems(tag_list);
                observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItems().size());
            }
        }
        RecyclerView recyclerView2 = ub5Var.r;
        recyclerView2.getClass();
        ArrayList arrayList = g97Var.a;
        q adapter2 = recyclerView2.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = adapter2 instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter2 : null;
        if (observableListMultiTypeAdapter2 != null) {
            observableListMultiTypeAdapter2.setItems(arrayList);
            observableListMultiTypeAdapter2.notifyItemRangeChanged(0, observableListMultiTypeAdapter2.getItems().size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        RecyclerView recyclerView = ((ub5) holderOnCreateViewHolder.getDataBinding()).s;
        recyclerView.getClass();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        final int i2 = 1;
        Function2 function2 = new Function2(this) { // from class: i97
            public final /* synthetic */ k97 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i3 = i2;
                k97 k97Var = this.b;
                switch (i3) {
                    case 0:
                        ((Integer) obj).getClass();
                        BookCatalog bookCatalog = (BookCatalog) obj2;
                        bookCatalog.getClass();
                        gb6 gb6Var = k97Var.c;
                        gb6Var.getClass();
                        NovelBookDetailFragment novelBookDetailFragment = (NovelBookDetailFragment) gb6Var.a;
                        FragmentActivity activity = novelBookDetailFragment.getActivity();
                        if (activity != null) {
                            int i4 = NovelActivity.E;
                            String str = ((a) novelBookDetailFragment.l()).g;
                            String chapterId = bookCatalog.getChapterId();
                            int i5 = ((a) novelBookDetailFragment.l()).j;
                            String str2 = ((a) novelBookDetailFragment.l()).k;
                            String str3 = ((a) novelBookDetailFragment.l()).l;
                            int i6 = ((a) novelBookDetailFragment.l()).p;
                            int i7 = ((a) novelBookDetailFragment.l()).q;
                            String str4 = ((a) novelBookDetailFragment.l()).r;
                            String chapterId2 = bookCatalog.getChapterId();
                            String str5 = ((a) novelBookDetailFragment.l()).f808h;
                            mf9.k(activity, "story_detail", str, chapterId, i5, str2, str3, i6, i7, str4, !Intrinsics.b(chapterId2, str5 != null ? str5 : ""), ((a) novelBookDetailFragment.l()).n);
                            c.J0(lt8.a, "main_scene", "story_detail", "chap_click", ((a) novelBookDetailFragment.l()).g, "-1", -1, bookCatalog.getLockStatus() != 2 ? 0 : 1, ((a) novelBookDetailFragment.l()).F(), "story_detail", Integer.valueOf(bookCatalog.getSequence()), 0, null, 0, null, 0, 31744);
                        }
                        break;
                    default:
                        ((Integer) obj).getClass();
                        TagBean tagBean = (TagBean) obj2;
                        tagBean.getClass();
                        gb6 gb6Var2 = k97Var.c;
                        gb6Var2.getClass();
                        NovelBookDetailFragment novelBookDetailFragment2 = (NovelBookDetailFragment) gb6Var2.a;
                        BookDetailEntity bookDetailEntity = ((a) novelBookDetailFragment2.l()).W;
                        BookInfoEntity bookInfo = bookDetailEntity != null ? bookDetailEntity.getBookInfo() : null;
                        w childFragmentManager = novelBookDetailFragment2.getChildFragmentManager();
                        childFragmentManager.getClass();
                        String str6 = ((a) novelBookDetailFragment2.l()).m;
                        n39.H(childFragmentManager, str6 == null ? "" : str6, "main_scene", "story_detail", tagBean, bookInfo, 6, 4, new xt6(28));
                        break;
                }
                return Unit.a;
            }
        };
        ds5 ds5Var = this.a;
        observableListMultiTypeAdapter.register(TagBean.class, (ItemViewDelegate) new cra(ds5Var, function2));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        final int i3 = 0;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        lb0.Y(recyclerView, new ql9(z69.a(8.0f), 0, 0, 0, z69.a(16.0f), z69.a(16.0f), null, 78));
        RecyclerView recyclerView2 = ((ub5) holderOnCreateViewHolder.getDataBinding()).r;
        recyclerView2.getClass();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter2.register(BookCatalog.class, (ItemViewDelegate) new o97(new h97(this, 0), new Function2(this) { // from class: i97
            public final /* synthetic */ k97 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i4 = i3;
                k97 k97Var = this.b;
                switch (i4) {
                    case 0:
                        ((Integer) obj).getClass();
                        BookCatalog bookCatalog = (BookCatalog) obj2;
                        bookCatalog.getClass();
                        gb6 gb6Var = k97Var.c;
                        gb6Var.getClass();
                        NovelBookDetailFragment novelBookDetailFragment = (NovelBookDetailFragment) gb6Var.a;
                        FragmentActivity activity = novelBookDetailFragment.getActivity();
                        if (activity != null) {
                            int i5 = NovelActivity.E;
                            String str = ((a) novelBookDetailFragment.l()).g;
                            String chapterId = bookCatalog.getChapterId();
                            int i6 = ((a) novelBookDetailFragment.l()).j;
                            String str2 = ((a) novelBookDetailFragment.l()).k;
                            String str3 = ((a) novelBookDetailFragment.l()).l;
                            int i7 = ((a) novelBookDetailFragment.l()).p;
                            int i8 = ((a) novelBookDetailFragment.l()).q;
                            String str4 = ((a) novelBookDetailFragment.l()).r;
                            String chapterId2 = bookCatalog.getChapterId();
                            String str5 = ((a) novelBookDetailFragment.l()).f808h;
                            mf9.k(activity, "story_detail", str, chapterId, i6, str2, str3, i7, i8, str4, !Intrinsics.b(chapterId2, str5 != null ? str5 : ""), ((a) novelBookDetailFragment.l()).n);
                            c.J0(lt8.a, "main_scene", "story_detail", "chap_click", ((a) novelBookDetailFragment.l()).g, "-1", -1, bookCatalog.getLockStatus() != 2 ? 0 : 1, ((a) novelBookDetailFragment.l()).F(), "story_detail", Integer.valueOf(bookCatalog.getSequence()), 0, null, 0, null, 0, 31744);
                        }
                        break;
                    default:
                        ((Integer) obj).getClass();
                        TagBean tagBean = (TagBean) obj2;
                        tagBean.getClass();
                        gb6 gb6Var2 = k97Var.c;
                        gb6Var2.getClass();
                        NovelBookDetailFragment novelBookDetailFragment2 = (NovelBookDetailFragment) gb6Var2.a;
                        BookDetailEntity bookDetailEntity = ((a) novelBookDetailFragment2.l()).W;
                        BookInfoEntity bookInfo = bookDetailEntity != null ? bookDetailEntity.getBookInfo() : null;
                        w childFragmentManager = novelBookDetailFragment2.getChildFragmentManager();
                        childFragmentManager.getClass();
                        String str6 = ((a) novelBookDetailFragment2.l()).m;
                        n39.H(childFragmentManager, str6 == null ? "" : str6, "main_scene", "story_detail", tagBean, bookInfo, 6, 4, new xt6(28));
                        break;
                }
                return Unit.a;
            }
        }));
        observableListMultiTypeAdapter2.register(BookDetailTotalChapterModel.class, (ItemViewDelegate) new j97(this, ds5Var));
        recyclerView2.setAdapter(observableListMultiTypeAdapter2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 1, false));
        lb0.Y(recyclerView2, new ts9(ji1.g(R.color.line_divider), z69.a(0.5f), 0.0f, 0.0f));
        u8b.r(goa.e(4.0f), recyclerView2);
        return holderOnCreateViewHolder;
    }
}
