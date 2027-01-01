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
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailFragment;
import com.crazymaple.reelshort.comic.bookdetails.viewmodel.a;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.BookDetailTotalChapterModel;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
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
public final class cf1 extends QuickMultiTypeViewHolder2 {
    public final ds5 a;
    public final a b;
    public final oz6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf1(ds5 ds5Var, a aVar, oz6 oz6Var) {
        super(null, 4, R.layout.item_comic_book_detail_head_layout);
        oz6Var.getClass();
        this.a = ds5Var;
        this.b = aVar;
        this.c = oz6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ze1 ze1Var) {
        holder.getClass();
        ze1Var.getClass();
        i75 i75Var = (i75) holder.getDataBinding();
        BookInfoEntity bookInfoEntity = (BookInfoEntity) ze1Var.b;
        ImageView imageView = i75Var.q;
        TextView textView = i75Var.y;
        TextView textView2 = i75Var.z;
        AppCompatTextView appCompatTextView = i75Var.u;
        AppCompatTextView appCompatTextView2 = i75Var.C;
        ExpandTextView2 expandTextView2 = i75Var.v;
        f6c.A(imageView, bookInfoEntity.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, false, Integer.valueOf(goa.e(120.0f)), 6136);
        AppCompatTextView appCompatTextView3 = i75Var.w;
        String book_title = bookInfoEntity.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        appCompatTextView3.setText(book_title);
        String strC = ze1Var.c();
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
        i75Var.F.setText(mq5.R(bookInfoEntity.getRead_num()));
        i75Var.B.setText(mq5.R(bookInfoEntity.getCollect_num()));
        expandTextView2.setMaxLimitLines(10);
        String special_desc = bookInfoEntity.getSpecial_desc();
        expandTextView2.setContentText(special_desc != null ? special_desc : "");
        expandTextView2.setClickExpandAction(new op0(i75Var, 9));
        expandTextView2.setClickExpandMaxLimitLinesAction(new hb(17, this, bookInfoEntity));
        textView2.getClass();
        textView2.setVisibility(8);
        goa.n(new qd0(i75Var, 16), textView2);
        i75Var.x.setText(bookInfoEntity.getUpdateStatusDesc());
        Integer update_status = bookInfoEntity.getUpdate_status();
        if (update_status != null && update_status.intValue() == 1) {
            textView.getClass();
            textView.setVisibility(8);
        } else {
            textView.getClass();
            w34.M(textView, bookInfoEntity.getUpdateScheduleText());
        }
        RecyclerView recyclerView = i75Var.s;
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
        RecyclerView recyclerView2 = i75Var.r;
        recyclerView2.getClass();
        ArrayList arrayList = ze1Var.a;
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
        RecyclerView recyclerView = ((i75) holderOnCreateViewHolder.getDataBinding()).s;
        recyclerView.getClass();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        final int i2 = 1;
        observableListMultiTypeAdapter.register(TagBean.class, (ItemViewDelegate) new cra(this.a, new Function2(this) { // from class: af1
            public final /* synthetic */ cf1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i3 = i2;
                cf1 cf1Var = this.b;
                switch (i3) {
                    case 0:
                        ((Integer) obj).getClass();
                        BookCatalog bookCatalog = (BookCatalog) obj2;
                        bookCatalog.getClass();
                        oz6 oz6Var = cf1Var.c;
                        oz6Var.getClass();
                        ComicBookDetailFragment comicBookDetailFragment = (ComicBookDetailFragment) oz6Var.b;
                        FragmentActivity activity = comicBookDetailFragment.getActivity();
                        if (activity != null) {
                            int i4 = ComicActivity.E;
                            jna.J(activity, "story_detail", ((a) comicBookDetailFragment.l()).g, bookCatalog.getChapterId(), ((a) comicBookDetailFragment.l()).j, ((a) comicBookDetailFragment.l()).k, ((a) comicBookDetailFragment.l()).l, ((a) comicBookDetailFragment.l()).p, ((a) comicBookDetailFragment.l()).q, ((a) comicBookDetailFragment.l()).r, !Intrinsics.b(bookCatalog.getChapterId(), ((a) comicBookDetailFragment.l()).C()), ((a) comicBookDetailFragment.l()).n);
                            c.J0(lt8.a, "main_scene", "story_detail", "chap_click", ((a) comicBookDetailFragment.l()).g, "-1", -1, bookCatalog.getLockStatus() != 2 ? 0 : 1, ((a) comicBookDetailFragment.l()).F(), "story_detail", Integer.valueOf(bookCatalog.getSequence()), 0, null, 0, null, 0, 31744);
                        }
                        break;
                    default:
                        ((Integer) obj).getClass();
                        TagBean tagBean = (TagBean) obj2;
                        tagBean.getClass();
                        oz6 oz6Var2 = cf1Var.c;
                        oz6Var2.getClass();
                        ComicBookDetailFragment comicBookDetailFragment2 = (ComicBookDetailFragment) oz6Var2.b;
                        BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment2.l()).W;
                        BookInfoEntity bookInfo = bookDetailEntity != null ? bookDetailEntity.getBookInfo() : null;
                        w childFragmentManager = comicBookDetailFragment2.getChildFragmentManager();
                        childFragmentManager.getClass();
                        n39.H(childFragmentManager, ((a) comicBookDetailFragment2.l()).X, "main_scene", "story_detail", tagBean, bookInfo, 6, 3, new ba1(4));
                        break;
                }
                return Unit.a;
            }
        }));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        final int i3 = 0;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        lb0.Y(recyclerView, new ql9(z69.a(8.0f), 0, 0, 0, z69.a(16.0f), z69.a(16.0f), null, 78));
        RecyclerView recyclerView2 = ((i75) holderOnCreateViewHolder.getDataBinding()).r;
        recyclerView2.getClass();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter2.register(BookCatalog.class, (ItemViewDelegate) new lf1(this.b, new Function2(this) { // from class: af1
            public final /* synthetic */ cf1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i4 = i3;
                cf1 cf1Var = this.b;
                switch (i4) {
                    case 0:
                        ((Integer) obj).getClass();
                        BookCatalog bookCatalog = (BookCatalog) obj2;
                        bookCatalog.getClass();
                        oz6 oz6Var = cf1Var.c;
                        oz6Var.getClass();
                        ComicBookDetailFragment comicBookDetailFragment = (ComicBookDetailFragment) oz6Var.b;
                        FragmentActivity activity = comicBookDetailFragment.getActivity();
                        if (activity != null) {
                            int i5 = ComicActivity.E;
                            jna.J(activity, "story_detail", ((a) comicBookDetailFragment.l()).g, bookCatalog.getChapterId(), ((a) comicBookDetailFragment.l()).j, ((a) comicBookDetailFragment.l()).k, ((a) comicBookDetailFragment.l()).l, ((a) comicBookDetailFragment.l()).p, ((a) comicBookDetailFragment.l()).q, ((a) comicBookDetailFragment.l()).r, !Intrinsics.b(bookCatalog.getChapterId(), ((a) comicBookDetailFragment.l()).C()), ((a) comicBookDetailFragment.l()).n);
                            c.J0(lt8.a, "main_scene", "story_detail", "chap_click", ((a) comicBookDetailFragment.l()).g, "-1", -1, bookCatalog.getLockStatus() != 2 ? 0 : 1, ((a) comicBookDetailFragment.l()).F(), "story_detail", Integer.valueOf(bookCatalog.getSequence()), 0, null, 0, null, 0, 31744);
                        }
                        break;
                    default:
                        ((Integer) obj).getClass();
                        TagBean tagBean = (TagBean) obj2;
                        tagBean.getClass();
                        oz6 oz6Var2 = cf1Var.c;
                        oz6Var2.getClass();
                        ComicBookDetailFragment comicBookDetailFragment2 = (ComicBookDetailFragment) oz6Var2.b;
                        BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment2.l()).W;
                        BookInfoEntity bookInfo = bookDetailEntity != null ? bookDetailEntity.getBookInfo() : null;
                        w childFragmentManager = comicBookDetailFragment2.getChildFragmentManager();
                        childFragmentManager.getClass();
                        n39.H(childFragmentManager, ((a) comicBookDetailFragment2.l()).X, "main_scene", "story_detail", tagBean, bookInfo, 6, 3, new ba1(4));
                        break;
                }
                return Unit.a;
            }
        }));
        observableListMultiTypeAdapter2.register(BookDetailTotalChapterModel.class, (ItemViewDelegate) new bf1(this));
        recyclerView2.setAdapter(observableListMultiTypeAdapter2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 1, false));
        lb0.Y(recyclerView2, new ts9(ji1.g(R.color.line_divider), z69.a(0.5f), 0.0f, 0.0f));
        u8b.r(goa.e(4.0f), recyclerView2);
        return holderOnCreateViewHolder;
    }
}
