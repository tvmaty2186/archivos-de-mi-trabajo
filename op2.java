package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class op2 implements View.OnLayoutChangeListener {
    public final /* synthetic */ HallBookBean a;
    public final /* synthetic */ DiscoverFilterRankingBookFragment b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    public op2(HallBookBean hallBookBean, DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment, int i2, String str, int i3, int i4, int i5) {
        this.a = hallBookBean;
        this.b = discoverFilterRankingBookFragment;
        this.c = i2;
        this.d = str;
        this.e = i3;
        this.f = i4;
        this.g = i5;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        List<TagBean> tag_list;
        TagBean tagBean;
        view.removeOnLayoutChangeListener(this);
        ArrayList arrayList = new ArrayList();
        boolean z = view instanceof ViewGroup;
        HallBookBean hallBookBean = this.a;
        if (z) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getChildAt(i10).getLayoutParams();
                if ((layoutParams == null || layoutParams.width != 0) && (tag_list = hallBookBean.getTag_list()) != null && (tagBean = (TagBean) CollectionsKt.R(i10, tag_list)) != null) {
                    String tagId = tagBean.getTagId();
                    if (tagId == null && (tagId = tagBean.getTagName()) == null) {
                        tagId = "";
                    }
                    arrayList.add(tagId);
                }
            }
        }
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        int type = book_mark != null ? book_mark.getType() : 0;
        DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = this.b;
        ExecutorService executorService = od8.a;
        PvPage pvPage = PvPage.Discover;
        FragmentActivity activity = discoverFilterRankingBookFragment.getActivity();
        int i11 = this.c;
        int i12 = this.g;
        int i13 = this.e;
        HallBookBean hallBookBean2 = this.a;
        int i14 = this.f;
        String str = this.d;
        od8.b(pvPage, this.c, str, activity, new np2(i13, hallBookBean2, type, i14, 1, i11, str, i12, discoverFilterRankingBookFragment, arrayList), 16);
    }
}
