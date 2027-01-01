package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mr2 implements View.OnLayoutChangeListener {
    public final /* synthetic */ or2 a;
    public final /* synthetic */ qf4 b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;

    public mr2(or2 or2Var, qf4 qf4Var, TextView textView, TextView textView2, int i2, String str) {
        this.a = or2Var;
        this.b = qf4Var;
        this.c = textView;
        this.d = textView2;
        this.e = i2;
        this.f = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        ArrayList arrayList;
        TagBean tagBean;
        TagBean tagBean2;
        String str = this.f;
        qf4 qf4Var = this.b;
        view.removeOnLayoutChangeListener(this);
        try {
            HallBookBean hallBookBean = qf4Var.b;
            HallBookBean hallBookBean2 = qf4Var.b;
            List<TagBean> tag_list = hallBookBean.getTag_list();
            if (tag_list == null || !(!tag_list.isEmpty())) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
                String str2 = "";
                if ((layoutParams == null || layoutParams.width != 0) && (tagBean = (TagBean) CollectionsKt.R(0, hallBookBean2.getTag_list())) != null) {
                    String tagId = tagBean.getTagId();
                    if (tagId == null && (tagId = tagBean.getTagName()) == null) {
                        tagId = "";
                    }
                    arrayList.add(tagId);
                }
                ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
                if ((layoutParams2 == null || layoutParams2.width != 0) && (tagBean2 = (TagBean) CollectionsKt.R(1, hallBookBean2.getTag_list())) != null) {
                    String tagId2 = tagBean2.getTagId();
                    if (tagId2 == null) {
                        String tagName = tagBean2.getTagName();
                        if (tagName != null) {
                            str2 = tagName;
                        }
                    } else {
                        str2 = tagId2;
                    }
                    arrayList.add(str2);
                }
            }
            BookMarkInfo book_mark = hallBookBean2.getBook_mark();
            int type = book_mark != null ? book_mark.getType() : 0;
            int i10 = qf4Var.d + 1;
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Discover, this.e, str, this.a.getMLifecycleOwner(), new nr2(this.b, type, i10, this.e, str, arrayList), 16);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
