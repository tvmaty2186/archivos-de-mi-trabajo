package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b5b extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qpa f318i;
    public int k;
    public HallBookBean l;
    public final ArrayList j = new ArrayList();
    public int m = -1;

    public b5b(qpa qpaVar) {
        this.f318i = qpaVar;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.j.size();
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0175  */
    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, final int i2) {
        final HallBookBean bookInfo;
        String tagName;
        String string;
        String id;
        a5b a5bVar = (a5b) c0Var;
        a5bVar.getClass();
        SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) this.j.get(i2);
        boolean z = i2 == this.k;
        boolean z2 = seriesCombineBookInfo.isPlaying() == 1 || z;
        y4b y4bVar = new y4b(z, this, seriesCombineBookInfo, i2);
        View view = a5bVar.g;
        View view2 = a5bVar.f;
        ImageView imageView = a5bVar.d;
        f6c.A(a5bVar.c, seriesCombineBookInfo.getBookPic(), Integer.valueOf(R.drawable.icon_poster_default), null, Float.valueOf(8.0f), new Pair(Integer.valueOf(z69.a(48.0f)), Integer.valueOf(z69.a(64.0f))), false, Integer.valueOf(goa.e(48.0f)), 6056);
        SLoadingIndicatorView2 sLoadingIndicatorView2 = a5bVar.e;
        String str = null;
        if (z2) {
            sLoadingIndicatorView2.getClass();
            sLoadingIndicatorView2.setVisibility(0);
            imageView.getClass();
            imageView.setVisibility(0);
            imageView.setImageDrawable(null);
            imageView.setBackgroundResource(R.drawable.bg_foryou_playlist_selected_mask_corner8);
            imageView.setAlpha(1.0f);
            view2.getClass();
            view2.setVisibility(8);
            view.getClass();
            view.setVisibility(0);
        } else {
            sLoadingIndicatorView2.getClass();
            sLoadingIndicatorView2.setVisibility(8);
            imageView.getClass();
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
            imageView.setBackground(null);
            imageView.setAlpha(1.0f);
            view.getClass();
            view.setVisibility(z ? 0 : 8);
            view2.getClass();
            view2.setVisibility(z ? 8 : 0);
            view2.setAlpha(0.4f);
        }
        View view3 = a5bVar.itemView;
        String bookTitle = seriesCombineBookInfo.getBookTitle();
        if (bookTitle == null) {
            bookTitle = "";
        }
        view3.setContentDescription(bookTitle);
        a5bVar.itemView.setClickable(!z);
        goa.n(new pr9(y4bVar, 15), a5bVar.itemView);
        HallBookBean hallBookBean = this.l;
        if (hallBookBean != null && hallBookBean.getIsForYouPlayListCardCandidate()) {
            SeriesCombineInfo playList = hallBookBean.getPlayList();
            String string2 = (playList == null || (id = playList.getId()) == null) ? null : StringsKt.x0(id).toString();
            final String str2 = string2 == null ? "" : string2;
            if (str2.length() == 0 || (bookInfo = seriesCombineBookInfo.getBookInfo()) == null) {
                return;
            }
            String resolvedBookId = seriesCombineBookInfo.getResolvedBookId();
            final String str3 = (resolvedBookId == null || (string = StringsKt.x0(resolvedBookId).toString()) == null || string.length() <= 0) ? null : string;
            if (str3 == null) {
                return;
            }
            List<TagBean> tag_list = bookInfo.getTag_list();
            TagBean tagBean = tag_list != null ? (TagBean) CollectionsKt.firstOrNull(tag_list) : null;
            if (tagBean != null && (tagName = tagBean.getTagName()) != null) {
                if (StringsKt.V(tagName)) {
                    tagName = null;
                }
                if (tagName != null) {
                    String tagId = tagBean.getTagId();
                    if (tagId == null) {
                        str = tagName;
                    } else {
                        str = StringsKt.V(tagId) ? null : tagId;
                        if (str == null) {
                            str = tagName;
                        }
                    }
                }
            }
            final String str4 = str;
            ExecutorService executorService = od8.a;
            od8.b(PvPage.ForYouWatchList, 0, null, null, new Function1() { // from class: z4b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    pd8 pd8Var = (pd8) obj;
                    pd8Var.a = js1.f(pd8Var, i2, 1);
                    pd8Var.b = str3;
                    HallBookBean hallBookBean2 = bookInfo;
                    BookMarkInfo book_mark = hallBookBean2.getBook_mark();
                    pd8Var.c = Integer.valueOf(book_mark != null ? book_mark.getType() : 0);
                    pd8Var.d = 10018;
                    pd8Var.e = Integer.valueOf(this.m + 1);
                    pd8Var.l = hallBookBean2.getReport();
                    pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean2.getScore(), "1:") : y02.i(hallBookBean2.getRead_count(), "2:");
                    pd8Var.u = str2;
                    String str5 = str4;
                    if (str5 != null) {
                        pd8Var.a(a.b(str5));
                    }
                    return Unit.a;
                }
            }, 30);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_foryou_playlist_cover, viewGroup, false);
        viewInflate.getClass();
        return new a5b(viewInflate);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewRecycled(c0 c0Var) {
        a5b a5bVar = (a5b) c0Var;
        a5bVar.getClass();
        super.onViewRecycled(a5bVar);
        View view = a5bVar.f;
        ImageView imageView = a5bVar.d;
        SLoadingIndicatorView2 sLoadingIndicatorView2 = a5bVar.e;
        Animation animation = sLoadingIndicatorView2.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        goa.i(sLoadingIndicatorView2);
        imageView.getClass();
        goa.i(imageView);
        imageView.setImageDrawable(null);
        imageView.setBackground(null);
        imageView.setAlpha(1.0f);
        view.getClass();
        goa.i(view);
        view.setAlpha(1.0f);
        View view2 = a5bVar.g;
        view2.getClass();
        goa.i(view2);
    }
}
