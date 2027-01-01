package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.ranking.b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gn3 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ HallBookBean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public gn3(t95 t95Var, HallBookBean hallBookBean, int i2) {
        this.d = t95Var;
        this.b = hallBookBean;
        this.c = i2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int type;
        List<TagBean> tag_list;
        TagBean tagBean;
        ArrayList arrayList;
        TagBean tagBean2;
        TagBean tagBean3;
        int i10 = this.a;
        HallBookBean hallBookBean = this.b;
        Object obj = this.d;
        String str = "";
        switch (i10) {
            case 0:
                FilterRankingBookFragment filterRankingBookFragment = (FilterRankingBookFragment) obj;
                view.removeOnLayoutChangeListener(this);
                ArrayList arrayList2 = new ArrayList();
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        ViewGroup.LayoutParams layoutParams = viewGroup.getChildAt(i11).getLayoutParams();
                        if ((layoutParams == null || layoutParams.width != 0) && (tag_list = hallBookBean.getTag_list()) != null && (tagBean = (TagBean) CollectionsKt.R(i11, tag_list)) != null) {
                            String tagId = tagBean.getTagId();
                            if (tagId == null && (tagId = tagBean.getTagName()) == null) {
                                tagId = "";
                            }
                            arrayList2.add(tagId);
                        }
                    }
                }
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                type = book_mark != null ? book_mark.getType() : 0;
                int iL = ((b) filterRankingBookFragment.l()).l();
                int i12 = ((b) filterRankingBookFragment.l()).o + 1;
                ExecutorService executorService = od8.a;
                od8.b(PvPage.Rank, 0, null, filterRankingBookFragment.getActivity(), new fn3(this.c, this.b, type, iL, i12, filterRankingBookFragment, arrayList2), 22);
                break;
            default:
                t95 t95Var = (t95) obj;
                view.removeOnLayoutChangeListener(this);
                try {
                    List<TagBean> tag_list2 = hallBookBean.getTag_list();
                    if (tag_list2 == null || !(!tag_list2.isEmpty())) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        ViewGroup.LayoutParams layoutParams2 = t95Var.x.getLayoutParams();
                        if ((layoutParams2 == null || layoutParams2.width != 0) && (tagBean2 = (TagBean) CollectionsKt.R(0, hallBookBean.getTag_list())) != null) {
                            String tagId2 = tagBean2.getTagId();
                            if (tagId2 == null && (tagId2 = tagBean2.getTagName()) == null) {
                                tagId2 = "";
                            }
                            arrayList.add(tagId2);
                        }
                        ViewGroup.LayoutParams layoutParams3 = t95Var.y.getLayoutParams();
                        if ((layoutParams3 == null || layoutParams3.width != 0) && (tagBean3 = (TagBean) CollectionsKt.R(1, hallBookBean.getTag_list())) != null) {
                            String tagId3 = tagBean3.getTagId();
                            if (tagId3 == null) {
                                String tagName = tagBean3.getTagName();
                                if (tagName != null) {
                                    str = tagName;
                                }
                            } else {
                                str = tagId3;
                            }
                            arrayList.add(str);
                        }
                    }
                    BookMarkInfo book_mark2 = hallBookBean.getBook_mark();
                    type = book_mark2 != null ? book_mark2.getType() : 0;
                    ExecutorService executorService2 = od8.a;
                    od8.b(PvPage.PropsInteractiveList, 0, null, null, new l35(this.c, hallBookBean, type, arrayList), 30);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
    }

    public gn3(HallBookBean hallBookBean, FilterRankingBookFragment filterRankingBookFragment, int i2) {
        this.b = hallBookBean;
        this.d = filterRankingBookFragment;
        this.c = i2;
    }
}
