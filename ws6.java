package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.view.CustomHorizontalProgress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ws6 extends QuickMultiTypeViewHolder2 {
    public final String a;
    public final boolean b;
    public final Function1 c;
    public final Function2 d;
    public final x85 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws6(ds5 ds5Var, String str, boolean z, Function1 function1, Function2 function2) {
        super(ds5Var, 0, R.layout.item_my_list_book);
        ds5Var.getClass();
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = function1;
        this.d = function2;
        this.e = new x85();
    }

    public final void a(db5 db5Var, LibraryBookBean libraryBookBean) {
        LinearLayout linearLayout = db5Var.v;
        LinearLayout linearLayout2 = db5Var.v;
        linearLayout.getClass();
        x85 x85Var = this.e;
        x85Var.b(linearLayout);
        List<TagBean> tag_list = libraryBookBean.getTag_list();
        if (tag_list == null) {
            tag_list = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tag_list.iterator();
        while (it.hasNext()) {
            String tagName = ((TagBean) it.next()).getTagName();
            if (tagName == null || tagName.length() <= 0) {
                tagName = null;
            }
            if (tagName != null) {
                arrayList.add(tagName);
            }
        }
        List<String> listL0 = CollectionsKt.l0(arrayList, 2);
        linearLayout2.getClass();
        linearLayout2.setVisibility(!listL0.isEmpty() ? 0 : 8);
        if (listL0.isEmpty() || linearLayout2.getWidth() <= 0) {
            return;
        }
        x85Var.a = linearLayout2.getWidth();
        for (String str : listL0) {
            linearLayout2.getClass();
            TextView textViewA = x85Var.a(linearLayout2, str, R.layout.view_my_list_book_tag);
            if (textViewA == null) {
                break;
            } else {
                textViewA.setText(str);
            }
        }
        linearLayout2.getClass();
        linearLayout2.setVisibility(linearLayout2.getChildCount() > 0 ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, LibraryBookBean libraryBookBean) {
        String string;
        String schedule_text;
        holder.getClass();
        libraryBookBean.getClass();
        boolean z = this.b;
        if (!z) {
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Library, 0, null, getMLifecycleOwner(), new wd0(this, 17, holder, libraryBookBean), 22);
        }
        db5 db5Var = (db5) holder.getDataBinding();
        CheckBox checkBox = db5Var.r;
        View view = db5Var.d;
        CustomHorizontalProgress customHorizontalProgress = db5Var.w;
        checkBox.getClass();
        checkBox.setVisibility(z ? 0 : 8);
        db5Var.r.setChecked(((Boolean) this.c.invoke(libraryBookBean)).booleanValue());
        TextView textView = db5Var.y;
        String book_title = libraryBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        db5Var.v.setTag(R.id.ll_tags, libraryBookBean);
        a(db5Var, libraryBookBean);
        db5Var.q.h(libraryBookBean.getBook_mark());
        customHorizontalProgress.getClass();
        int i2 = 1;
        customHorizontalProgress.setVisibility((libraryBookBean.is_preview() == 1 || libraryBookBean.getRead_episode() <= 0) ? 8 : 0);
        View view2 = db5Var.s;
        view2.getClass();
        view2.setVisibility(customHorizontalProgress.getVisibility() == 0 ? 0 : 8);
        customHorizontalProgress.setProgress(jg8.d(libraryBookBean.getRead_progress(), 0, 100) / 100.0f);
        f6c.A(db5Var.u, libraryBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(goa.e(96.0f)), Integer.valueOf(goa.e(128.0f))), false, Integer.valueOf(goa.e(96.0f)), 5816);
        Context context = view.getContext();
        TextView textView2 = db5Var.x;
        if (libraryBookBean.is_preview() == 1) {
            if (libraryBookBean.getOnline_at() > 0) {
                context.getClass();
                String strR = bh7.r(context, "yMMMd", libraryBookBean.getOnline_at() * 1000);
                if (ji1.x()) {
                    strR = yz0.h("\u202a", strR, "\u202c");
                }
                string = context.getString(R.string.my_list_coming_date, strR);
            } else {
                string = context.getString(R.string.my_list_coming_soon);
            }
        } else if (!Intrinsics.b(this.a, "400") && libraryBookBean.getChapter_count() > 0 && libraryBookBean.getRead_episode() >= libraryBookBean.getChapter_count() && (schedule_text = libraryBookBean.getSchedule_text()) != null && !StringsKt.V(schedule_text)) {
            string = libraryBookBean.getSchedule_text();
        } else if (libraryBookBean.getRead_episode() < 0 || (libraryBookBean.getRead_episode() == 0 && !libraryBookBean.getHas_watched())) {
            string = context.getString(R.string.ep_d, Integer.valueOf(libraryBookBean.getChapter_count()));
        } else {
            String string2 = context.getString(R.string.ep_d, Integer.valueOf(libraryBookBean.getRead_episode()));
            string2.getClass();
            String string3 = context.getString(R.string.ep_d, Integer.valueOf(libraryBookBean.getChapter_count()));
            string3.getClass();
            string = string2 + "/" + string3;
        }
        textView2.setText(string);
        view.setOnClickListener(new p25(this, i2, libraryBookBean, holder));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        final QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        FrameLayout frameLayout = ((db5) holderOnCreateViewHolder.getDataBinding()).t;
        frameLayout.getClass();
        u8b.r(goa.e(8.0f), frameLayout);
        ((db5) holderOnCreateViewHolder.getDataBinding()).v.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: vs6
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                if (i4 - i2 != i8 - i6) {
                    view.post(new bw4(view, 12, this.a, holderOnCreateViewHolder));
                }
            }
        });
        return holderOnCreateViewHolder;
    }
}
