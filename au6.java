package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class au6 extends QuickMultiTypeViewHolder2 {
    public final MyListFragment a;
    public final d b;
    public final int c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public au6(MyListFragment myListFragment, d dVar) {
        super(myListFragment, 4, R.layout.item_new_library_recommend_layout);
        this.a = myListFragment;
        this.b = dVar;
        this.c = 20008;
        final int i2 = 0;
        this.d = a.b(new xt6(0));
        this.e = a.b(new Function0(this) { // from class: yt6
            public final /* synthetic */ au6 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                au6 au6Var = this.b;
                switch (i3) {
                    case 0:
                        int i4 = z69.i();
                        Lazy lazy = au6Var.d;
                        return Integer.valueOf((i4 - ((z69.a(16.0f) * 2) + (z69.a(5.0f) * (((Number) lazy.getValue()).intValue() - 1)))) / ((Number) lazy.getValue()).intValue());
                    default:
                        return Integer.valueOf((((Number) au6Var.e.getValue()).intValue() * 148) / 111);
                }
            }
        });
        final int i3 = 1;
        this.f = a.b(new Function0(this) { // from class: yt6
            public final /* synthetic */ au6 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                au6 au6Var = this.b;
                switch (i4) {
                    case 0:
                        int i5 = z69.i();
                        Lazy lazy = au6Var.d;
                        return Integer.valueOf((i5 - ((z69.a(16.0f) * 2) + (z69.a(5.0f) * (((Number) lazy.getValue()).intValue() - 1)))) / ((Number) lazy.getValue()).intValue());
                    default:
                        return Integer.valueOf((((Number) au6Var.e.getValue()).intValue() * 148) / 111);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ss6 ss6Var) {
        String tagName;
        String text;
        holder.getClass();
        ss6Var.getClass();
        int position = getPosition(holder);
        LibraryBookBean libraryBookBean = ss6Var.a;
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Library, 0, null, getMLifecycleOwner(), new lh1(position, libraryBookBean, this, 5), 22);
        lb5 lb5Var = (lb5) holder.getDataBinding();
        RoundImageView roundImageView = lb5Var.s;
        BookMarkView bookMarkView = lb5Var.q;
        ImageView imageView = lb5Var.t;
        AppCompatTextView appCompatTextView = lb5Var.x;
        String book_pic = libraryBookBean.getBook_pic();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        Lazy lazy = this.e;
        f6c.A(roundImageView, book_pic, numValueOf, null, null, new Pair(Integer.valueOf(((Number) lazy.getValue()).intValue()), Integer.valueOf(((Number) this.f.getValue()).intValue())), false, Integer.valueOf(((Number) lazy.getValue()).intValue()), 6072);
        BookMarkInfo book_mark = libraryBookBean.getBook_mark();
        if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
            bookMarkView.getClass();
            bookMarkView.setVisibility(8);
        } else {
            ou2.b(bookMarkView, libraryBookBean.getBook_mark());
        }
        TextView textView = lb5Var.w;
        textView.getClass();
        lb0.a0(textView, libraryBookBean.getBook_type(), libraryBookBean.getRead_count(), libraryBookBean.getScore());
        TextView textView2 = lb5Var.v;
        String book_title = libraryBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView2.setText(book_title);
        List<TagBean> tag_list = libraryBookBean.getTag_list();
        TagBean tagBean = tag_list != null ? (TagBean) CollectionsKt.firstOrNull(tag_list) : null;
        if (tagBean == null || (tagName = tagBean.getTagName()) == null || tagName.length() <= 0) {
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(4);
        } else {
            appCompatTextView.setText(tagBean.getTagName());
            appCompatTextView.setVisibility(0);
        }
        imageView.setContentDescription(libraryBookBean.is_collect() == 1 ? ji1.o(R.string.description_un_collect) : ji1.o(R.string.description_collect));
        imageView.setImageResource(libraryBookBean.is_collect() == 1 ? R.drawable.icon_item_video_collect : R.drawable.icon_item_video_collect_empty);
        goa.n(new zt6(this, position, libraryBookBean, lb5Var), imageView);
        goa.n(new zt6(libraryBookBean, lb5Var, this, position), lb5Var.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        c6b.a(((lb5) holderOnCreateViewHolder.getDataBinding()).r, Integer.valueOf(((Number) this.e.getValue()).intValue()), Integer.valueOf(((Number) this.f.getValue()).intValue()));
        return holderOnCreateViewHolder;
    }
}
