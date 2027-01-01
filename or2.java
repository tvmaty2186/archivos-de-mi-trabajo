package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.NegativeFeedBackBookInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverViewV2;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.g;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.manager.l;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class or2 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ int a;
    public final c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or2(int i2, ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_hall_best_list_layout);
        this.a = i2;
        switch (i2) {
            case 1:
                cVar.getClass();
                super(ds5Var, R.layout.item_discover_staggered_grid_series_combine_v2_layout);
                this.b = cVar;
                break;
            case 2:
                cVar.getClass();
                super(ds5Var, R.layout.item_discover_staggered_grid_series_combine_layout);
                this.b = cVar;
                break;
            default:
                this.b = cVar;
                break;
        }
    }

    public void a(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ke0 ke0Var, boolean z) {
        w supportFragmentManager;
        c cVar = this.b;
        int i2 = cVar.n;
        String strS = cVar.s();
        String strK = ji1.k(ke0Var.d + 1, ke0Var.c, ke0Var.a + 1, String.valueOf(i2));
        boolean z2 = true;
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        HallBookBean hallBookBean = ke0Var.b;
        String book_id = hallBookBean.getBook_id();
        int i3 = ke0Var.c;
        String t_book_id = hallBookBean.getT_book_id();
        if (hallBookBean.getBook_type() != 2) {
            z2 = false;
        }
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        com.newleaf.app.android.victor.report.kissreport.c.j(cVar2, "discover", book_id, null, null, i3, 0, t_book_id, null, strK, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, ke0Var.l, i2, strS, 12428);
        if (!z) {
            Activity activityD = os6.a.d();
            if (activityD != null) {
                a.f(activityD, hallBookBean.getBook_id(), hallBookBean.getBook_type(), null, null, "discover", false, ke0Var.c, strK, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, ke0Var.l, i2, strS, null, null, null, null, false, true, 266582364);
                return;
            }
            return;
        }
        NegativeFeedBackBookInfo negativeFeedBackBookInfo = new NegativeFeedBackBookInfo(hallBookBean.getBook_id(), hallBookBean.getBook_type(), hallBookBean.getBookGenre(), hallBookBean.getBookSource(), hallBookBean.getBook_title(), hallBookBean.getBook_pic(), "discover", "main_scene", ke0Var.c, i2, strS, null, 0, 6144, null);
        com.newleaf.app.android.victor.report.kissreport.c.E(cVar2, "entry_click", "discover", null, hallBookBean.getBook_id(), null, 0, i2, strS, ke0Var.c, 564);
        ds5 mLifecycleOwner = getMLifecycleOwner();
        if (mLifecycleOwner == null || (supportFragmentManager = goa.h(mLifecycleOwner)) == null) {
            Context context = baseRecyclerViewRootViewHolder.itemView.getContext();
            context.getClass();
            FragmentActivity fragmentActivityC = goa.c(context);
            supportFragmentManager = fragmentActivityC != null ? fragmentActivityC.getSupportFragmentManager() : null;
        }
        gc1.m(supportFragmentManager, negativeFeedBackBookInfo, new hb(26, this, ke0Var), null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0180  */
    /* JADX WARN: Code duplicated, block: B:48:0x0198  */
    public void b(final BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, final qf4 qf4Var) {
        int i2;
        List<TagBean> tag_list;
        String tagName;
        List<TagBean> tag_list2;
        String tagName2;
        View view;
        int type;
        TagBean tagBean;
        TagBean tagBean2;
        TagBean tagBean3;
        baseRecyclerViewRootViewHolder.getClass();
        qf4Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, qf4Var);
        c cVar = this.b;
        final int i3 = cVar.n;
        final String strS = cVar.s();
        final HallBookBean hallBookBean = qf4Var.b;
        final TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_tag1);
        final TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_tag2);
        f6c.A((ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_book_poster), hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(102.0f)), Integer.valueOf(z69.a(136.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(102.0f)), 5560);
        ((ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_quotation_mark)).setScaleX(ji1.x() ? -1.0f : 1.0f);
        TextView textView3 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_book_name);
        String share_text = hallBookBean.getShare_text();
        String str = "";
        if (share_text == null) {
            share_text = "";
        }
        textView3.setText(share_text);
        TextView textView4 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_mark1);
        TextView textView5 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_mark2);
        TextView textView6 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_special_desc);
        String book_title = hallBookBean.getBook_title();
        if (book_title == null || book_title.length() <= 0) {
            goa.i(textView4);
            goa.i(textView5);
            goa.i(textView6);
        } else {
            goa.s(textView4);
            goa.s(textView5);
            textView4.setText("\"");
            textView5.setText("\"");
            textView6.setText(hallBookBean.getBook_title());
            textView6.setVisibility(0);
        }
        TextView textView7 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_play_count);
        int book_type = hallBookBean.getBook_type();
        long read_count = hallBookBean.getRead_count();
        long score = hallBookBean.getScore();
        ArrayList arrayList = null;
        if (xxa.a.m0()) {
            if (score <= 0) {
                goa.i(textView7);
            } else {
                goa.s(textView7);
                textView7.setText(mq5.R(score));
                i2 = R.drawable.icon_white_hot;
            }
            tag_list = hallBookBean.getTag_list();
            if (tag_list != null || (tagBean3 = (TagBean) CollectionsKt.R(0, tag_list)) == null) {
                tagName = null;
            } else {
                tagName = tagBean3.getTagName();
            }
            c6b.g(textView, tagName);
            tag_list2 = hallBookBean.getTag_list();
            final int i4 = 1;
            if (tag_list2 != null || (tagBean2 = (TagBean) CollectionsKt.R(1, tag_list2)) == null) {
                tagName2 = null;
            } else {
                tagName2 = tagBean2.getTagName();
            }
            c6b.g(textView2, tagName2);
            final int i5 = 0;
            goa.n(new Function0(textView, qf4Var, hallBookBean, this, i3, strS, i5) { // from class: kr2
                public final /* synthetic */ int a;
                public final /* synthetic */ TextView b;
                public final /* synthetic */ qf4 c;
                public final /* synthetic */ HallBookBean d;
                public final /* synthetic */ int e;
                public final /* synthetic */ String f;

                {
                    this.a = i5;
                    this.e = i3;
                    this.f = strS;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TagBean tagBean4;
                    String tagId;
                    TagBean tagBean5;
                    String tagId2;
                    int i6 = this.a;
                    HallBookBean hallBookBean2 = this.d;
                    qf4 qf4Var2 = this.c;
                    TextView textView8 = this.b;
                    switch (i6) {
                        case 0:
                            Context context = textView8.getContext();
                            context.getClass();
                            String string = textView8.getText().toString();
                            int i7 = qf4Var2.a;
                            String book_id = hallBookBean2.getBook_id();
                            List<TagBean> tag_list3 = hallBookBean2.getTag_list();
                            String str2 = (tag_list3 == null || (tagBean4 = (TagBean) CollectionsKt.R(0, tag_list3)) == null || (tagId = tagBean4.getTagId()) == null) ? "" : tagId;
                            int i8 = qf4Var2.l;
                            int i9 = qf4Var2.c;
                            int i10 = qf4Var2.d;
                            Integer numValueOf = Integer.valueOf(qf4Var2.b.getBook_type());
                            int i11 = FilterTagBookActivity.H;
                            q57.g(context, "discover", string, i10, 1, this.e, "", book_id, str2, Integer.valueOf(i7 + 1), null, Integer.valueOf(i8), Integer.valueOf(i9), this.f, numValueOf, null, 33792);
                            break;
                        default:
                            Context context2 = textView8.getContext();
                            context2.getClass();
                            String string2 = textView8.getText().toString();
                            int i12 = qf4Var2.a;
                            String book_id2 = hallBookBean2.getBook_id();
                            List<TagBean> tag_list4 = hallBookBean2.getTag_list();
                            String str3 = (tag_list4 == null || (tagBean5 = (TagBean) CollectionsKt.R(1, tag_list4)) == null || (tagId2 = tagBean5.getTagId()) == null) ? "" : tagId2;
                            int i13 = qf4Var2.l;
                            int i14 = qf4Var2.c;
                            int i15 = qf4Var2.d;
                            Integer numValueOf2 = Integer.valueOf(qf4Var2.b.getBook_type());
                            int i16 = FilterTagBookActivity.H;
                            q57.g(context2, "discover", string2, i15, 1, this.e, "", book_id2, str3, Integer.valueOf(i12 + 1), null, Integer.valueOf(i13), Integer.valueOf(i14), this.f, numValueOf2, null, 33792);
                            break;
                    }
                    return Unit.a;
                }
            }, textView);
            final int i6 = 1;
            goa.n(new Function0(textView2, qf4Var, hallBookBean, this, i3, strS, i6) { // from class: kr2
                public final /* synthetic */ int a;
                public final /* synthetic */ TextView b;
                public final /* synthetic */ qf4 c;
                public final /* synthetic */ HallBookBean d;
                public final /* synthetic */ int e;
                public final /* synthetic */ String f;

                {
                    this.a = i6;
                    this.e = i3;
                    this.f = strS;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TagBean tagBean4;
                    String tagId;
                    TagBean tagBean5;
                    String tagId2;
                    int i7 = this.a;
                    HallBookBean hallBookBean2 = this.d;
                    qf4 qf4Var2 = this.c;
                    TextView textView8 = this.b;
                    switch (i7) {
                        case 0:
                            Context context = textView8.getContext();
                            context.getClass();
                            String string = textView8.getText().toString();
                            int i8 = qf4Var2.a;
                            String book_id = hallBookBean2.getBook_id();
                            List<TagBean> tag_list3 = hallBookBean2.getTag_list();
                            String str2 = (tag_list3 == null || (tagBean4 = (TagBean) CollectionsKt.R(0, tag_list3)) == null || (tagId = tagBean4.getTagId()) == null) ? "" : tagId;
                            int i9 = qf4Var2.l;
                            int i10 = qf4Var2.c;
                            int i11 = qf4Var2.d;
                            Integer numValueOf = Integer.valueOf(qf4Var2.b.getBook_type());
                            int i12 = FilterTagBookActivity.H;
                            q57.g(context, "discover", string, i11, 1, this.e, "", book_id, str2, Integer.valueOf(i8 + 1), null, Integer.valueOf(i9), Integer.valueOf(i10), this.f, numValueOf, null, 33792);
                            break;
                        default:
                            Context context2 = textView8.getContext();
                            context2.getClass();
                            String string2 = textView8.getText().toString();
                            int i13 = qf4Var2.a;
                            String book_id2 = hallBookBean2.getBook_id();
                            List<TagBean> tag_list4 = hallBookBean2.getTag_list();
                            String str3 = (tag_list4 == null || (tagBean5 = (TagBean) CollectionsKt.R(1, tag_list4)) == null || (tagId2 = tagBean5.getTagId()) == null) ? "" : tagId2;
                            int i14 = qf4Var2.l;
                            int i15 = qf4Var2.c;
                            int i16 = qf4Var2.d;
                            Integer numValueOf2 = Integer.valueOf(qf4Var2.b.getBook_type());
                            int i17 = FilterTagBookActivity.H;
                            q57.g(context2, "discover", string2, i16, 1, this.e, "", book_id2, str3, Integer.valueOf(i13 + 1), null, Integer.valueOf(i14), Integer.valueOf(i15), this.f, numValueOf2, null, 33792);
                            break;
                    }
                    return Unit.a;
                }
            }, textView2);
            final int i7 = 0;
            goa.o(baseRecyclerViewRootViewHolder.itemView, new Function0(this) { // from class: lr2
                public final /* synthetic */ or2 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i8 = i7;
                    qf4 qf4Var2 = qf4Var;
                    BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = baseRecyclerViewRootViewHolder;
                    or2 or2Var = this.b;
                    switch (i8) {
                        case 0:
                            if (!ji1.t()) {
                                or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, false);
                            }
                            break;
                        default:
                            if (!ji1.t()) {
                                boolean Z = xxa.a.Z();
                                boolean zL0 = l.l0();
                                if (Z && zL0) {
                                    or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, true);
                                } else {
                                    or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, false);
                                }
                            }
                            break;
                    }
                    return Unit.a;
                }
            }, new Function0(this) { // from class: lr2
                public final /* synthetic */ or2 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i8 = i4;
                    qf4 qf4Var2 = qf4Var;
                    BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = baseRecyclerViewRootViewHolder;
                    or2 or2Var = this.b;
                    switch (i8) {
                        case 0:
                            if (!ji1.t()) {
                                or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, false);
                            }
                            break;
                        default:
                            if (!ji1.t()) {
                                boolean Z = xxa.a.Z();
                                boolean zL0 = l.l0();
                                if (Z && zL0) {
                                    or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, true);
                                } else {
                                    or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, false);
                                }
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            view = baseRecyclerViewRootViewHolder.view(R.id.ll_tag);
            if (view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new mr2(this, qf4Var, textView, textView2, i3, strS));
            }
            try {
                List<TagBean> tag_list3 = hallBookBean.getTag_list();
                if (tag_list3 == null || !(!tag_list3.isEmpty())) {
                    type = 0;
                } else {
                    arrayList = new ArrayList();
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    if (layoutParams == null || layoutParams.width != 0) {
                        type = 0;
                        TagBean tagBean4 = (TagBean) CollectionsKt.R(0, hallBookBean.getTag_list());
                        if (tagBean4 != null) {
                            String tagId = tagBean4.getTagId();
                            if (tagId == null && (tagId = tagBean4.getTagName()) == null) {
                                tagId = "";
                            }
                            arrayList.add(tagId);
                        }
                    } else {
                        type = 0;
                    }
                    ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                    if ((layoutParams2 == null || layoutParams2.width != 0) && (tagBean = (TagBean) CollectionsKt.R(1, hallBookBean.getTag_list())) != null) {
                        String tagId2 = tagBean.getTagId();
                        if (tagId2 == null) {
                            String tagName3 = tagBean.getTagName();
                            if (tagName3 != null) {
                                str = tagName3;
                            }
                        } else {
                            str = tagId2;
                        }
                        arrayList.add(str);
                    }
                }
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                if (book_mark != null) {
                    type = book_mark.getType();
                }
                int i8 = qf4Var.d + 1;
                ExecutorService executorService = od8.a;
                od8.b(PvPage.Discover, i3, strS, getMLifecycleOwner(), new nr2(qf4Var, type, i8, i3, strS, arrayList), 16);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        goa.s(textView7);
        textView7.setText(mq5.R(read_count));
        i2 = (book_type == 3 || book_type == 4) ? R.drawable.icon_reading_count : R.drawable.icon_play_count;
        Drawable drawable = pq1.getDrawable(textView7.getContext(), i2);
        if (drawable != null) {
            drawable.setBounds(0, 0, goa.e(12.0f), goa.e(12.0f));
        } else {
            drawable = null;
        }
        Pair pair = ji1.x() ? new Pair(null, drawable) : new Pair(drawable, null);
        textView7.setCompoundDrawables((Drawable) pair.component1(), null, (Drawable) pair.component2(), null);
        tag_list = hallBookBean.getTag_list();
        if (tag_list != null) {
            tagName = null;
        } else {
            tagName = null;
        }
        c6b.g(textView, tagName);
        tag_list2 = hallBookBean.getTag_list();
        final int i9 = 1;
        if (tag_list2 != null) {
            tagName2 = null;
        } else {
            tagName2 = null;
        }
        c6b.g(textView2, tagName2);
        final int i10 = 0;
        goa.n(new Function0(textView, qf4Var, hallBookBean, this, i3, strS, i10) { // from class: kr2
            public final /* synthetic */ int a;
            public final /* synthetic */ TextView b;
            public final /* synthetic */ qf4 c;
            public final /* synthetic */ HallBookBean d;
            public final /* synthetic */ int e;
            public final /* synthetic */ String f;

            {
                this.a = i10;
                this.e = i3;
                this.f = strS;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TagBean tagBean5;
                String tagId3;
                TagBean tagBean6;
                String tagId4;
                int i11 = this.a;
                HallBookBean hallBookBean2 = this.d;
                qf4 qf4Var2 = this.c;
                TextView textView8 = this.b;
                switch (i11) {
                    case 0:
                        Context context = textView8.getContext();
                        context.getClass();
                        String string = textView8.getText().toString();
                        int i12 = qf4Var2.a;
                        String book_id = hallBookBean2.getBook_id();
                        List<TagBean> tag_list4 = hallBookBean2.getTag_list();
                        String str2 = (tag_list4 == null || (tagBean5 = (TagBean) CollectionsKt.R(0, tag_list4)) == null || (tagId3 = tagBean5.getTagId()) == null) ? "" : tagId3;
                        int i13 = qf4Var2.l;
                        int i14 = qf4Var2.c;
                        int i15 = qf4Var2.d;
                        Integer numValueOf = Integer.valueOf(qf4Var2.b.getBook_type());
                        int i16 = FilterTagBookActivity.H;
                        q57.g(context, "discover", string, i15, 1, this.e, "", book_id, str2, Integer.valueOf(i12 + 1), null, Integer.valueOf(i13), Integer.valueOf(i14), this.f, numValueOf, null, 33792);
                        break;
                    default:
                        Context context2 = textView8.getContext();
                        context2.getClass();
                        String string2 = textView8.getText().toString();
                        int i17 = qf4Var2.a;
                        String book_id2 = hallBookBean2.getBook_id();
                        List<TagBean> tag_list5 = hallBookBean2.getTag_list();
                        String str3 = (tag_list5 == null || (tagBean6 = (TagBean) CollectionsKt.R(1, tag_list5)) == null || (tagId4 = tagBean6.getTagId()) == null) ? "" : tagId4;
                        int i18 = qf4Var2.l;
                        int i19 = qf4Var2.c;
                        int i110 = qf4Var2.d;
                        Integer numValueOf2 = Integer.valueOf(qf4Var2.b.getBook_type());
                        int i111 = FilterTagBookActivity.H;
                        q57.g(context2, "discover", string2, i110, 1, this.e, "", book_id2, str3, Integer.valueOf(i17 + 1), null, Integer.valueOf(i18), Integer.valueOf(i19), this.f, numValueOf2, null, 33792);
                        break;
                }
                return Unit.a;
            }
        }, textView);
        final int i11 = 1;
        goa.n(new Function0(textView2, qf4Var, hallBookBean, this, i3, strS, i11) { // from class: kr2
            public final /* synthetic */ int a;
            public final /* synthetic */ TextView b;
            public final /* synthetic */ qf4 c;
            public final /* synthetic */ HallBookBean d;
            public final /* synthetic */ int e;
            public final /* synthetic */ String f;

            {
                this.a = i11;
                this.e = i3;
                this.f = strS;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TagBean tagBean5;
                String tagId3;
                TagBean tagBean6;
                String tagId4;
                int i12 = this.a;
                HallBookBean hallBookBean2 = this.d;
                qf4 qf4Var2 = this.c;
                TextView textView8 = this.b;
                switch (i12) {
                    case 0:
                        Context context = textView8.getContext();
                        context.getClass();
                        String string = textView8.getText().toString();
                        int i13 = qf4Var2.a;
                        String book_id = hallBookBean2.getBook_id();
                        List<TagBean> tag_list4 = hallBookBean2.getTag_list();
                        String str2 = (tag_list4 == null || (tagBean5 = (TagBean) CollectionsKt.R(0, tag_list4)) == null || (tagId3 = tagBean5.getTagId()) == null) ? "" : tagId3;
                        int i14 = qf4Var2.l;
                        int i15 = qf4Var2.c;
                        int i16 = qf4Var2.d;
                        Integer numValueOf = Integer.valueOf(qf4Var2.b.getBook_type());
                        int i17 = FilterTagBookActivity.H;
                        q57.g(context, "discover", string, i16, 1, this.e, "", book_id, str2, Integer.valueOf(i13 + 1), null, Integer.valueOf(i14), Integer.valueOf(i15), this.f, numValueOf, null, 33792);
                        break;
                    default:
                        Context context2 = textView8.getContext();
                        context2.getClass();
                        String string2 = textView8.getText().toString();
                        int i18 = qf4Var2.a;
                        String book_id2 = hallBookBean2.getBook_id();
                        List<TagBean> tag_list5 = hallBookBean2.getTag_list();
                        String str3 = (tag_list5 == null || (tagBean6 = (TagBean) CollectionsKt.R(1, tag_list5)) == null || (tagId4 = tagBean6.getTagId()) == null) ? "" : tagId4;
                        int i19 = qf4Var2.l;
                        int i110 = qf4Var2.c;
                        int i111 = qf4Var2.d;
                        Integer numValueOf2 = Integer.valueOf(qf4Var2.b.getBook_type());
                        int i112 = FilterTagBookActivity.H;
                        q57.g(context2, "discover", string2, i111, 1, this.e, "", book_id2, str3, Integer.valueOf(i18 + 1), null, Integer.valueOf(i19), Integer.valueOf(i110), this.f, numValueOf2, null, 33792);
                        break;
                }
                return Unit.a;
            }
        }, textView2);
        final int i12 = 0;
        goa.o(baseRecyclerViewRootViewHolder.itemView, new Function0(this) { // from class: lr2
            public final /* synthetic */ or2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                qf4 qf4Var2 = qf4Var;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = baseRecyclerViewRootViewHolder;
                or2 or2Var = this.b;
                switch (i13) {
                    case 0:
                        if (!ji1.t()) {
                            or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, false);
                        }
                        break;
                    default:
                        if (!ji1.t()) {
                            boolean Z = xxa.a.Z();
                            boolean zL0 = l.l0();
                            if (Z && zL0) {
                                or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, true);
                            } else {
                                or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, new Function0(this) { // from class: lr2
            public final /* synthetic */ or2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i9;
                qf4 qf4Var2 = qf4Var;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = baseRecyclerViewRootViewHolder;
                or2 or2Var = this.b;
                switch (i13) {
                    case 0:
                        if (!ji1.t()) {
                            or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, false);
                        }
                        break;
                    default:
                        if (!ji1.t()) {
                            boolean Z = xxa.a.Z();
                            boolean zL0 = l.l0();
                            if (Z && zL0) {
                                or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, true);
                            } else {
                                or2Var.a(baseRecyclerViewRootViewHolder2, qf4Var2, false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        view = baseRecyclerViewRootViewHolder.view(R.id.ll_tag);
        if (view.isLaidOut()) {
        }
        view.addOnLayoutChangeListener(new mr2(this, qf4Var, textView, textView2, i3, strS));
    }

    public void c(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, g gVar) {
        String title;
        int i2 = this.a;
        c cVar = this.b;
        baseRecyclerViewRootViewHolder.getClass();
        gVar.getClass();
        switch (i2) {
            case 1:
                super.onBindViewHolder(baseRecyclerViewRootViewHolder, gVar);
                SeriesCombineCoverViewV2 seriesCombineCoverViewV2 = (SeriesCombineCoverViewV2) baseRecyclerViewRootViewHolder.view(R.id.series_combine_cover_view_v2);
                int[] iArrB = gVar.b();
                String str = gVar.f().a;
                String str2 = gVar.f().b;
                String str3 = gVar.f().c;
                HallBookBean hallBookBean = gVar.b;
                HallBookSeries series = hallBookBean.getSeries();
                String name = series != null ? series.getName() : null;
                String str4 = name == null ? "" : name;
                HallBookSeries series2 = hallBookBean.getSeries();
                title = series2 != null ? series2.getTitle() : null;
                seriesCombineCoverViewV2.f(iArrB[0], iArrB[1], iArrB[2], gVar.h(iArrB), gVar.c(), str, str2, str3, str4, title == null ? "" : title);
                gVar.e(cVar.n, cVar.s(), getMLifecycleOwner());
                break;
            default:
                super.onBindViewHolder(baseRecyclerViewRootViewHolder, gVar);
                SeriesCombineCoverView seriesCombineCoverView = (SeriesCombineCoverView) baseRecyclerViewRootViewHolder.view(R.id.series_combine_cover_view);
                int[] iArrB2 = gVar.b();
                String str5 = gVar.f().a;
                String str6 = gVar.f().b;
                String str7 = gVar.f().c;
                HallBookBean hallBookBean2 = gVar.b;
                HallBookSeries series3 = hallBookBean2.getSeries();
                String name2 = series3 != null ? series3.getName() : null;
                String str8 = name2 == null ? "" : name2;
                HallBookSeries series4 = hallBookBean2.getSeries();
                title = series4 != null ? series4.getTitle() : null;
                seriesCombineCoverView.e(iArrB2[0], iArrB2[1], iArrB2[2], gVar.h(iArrB2), gVar.c(), str5, str6, str7, str8, title == null ? "" : title);
                gVar.e(cVar.n, cVar.s(), getMLifecycleOwner());
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        switch (this.a) {
            case 0:
                b((BaseRecyclerViewRootViewHolder) c0Var, (qf4) obj);
                break;
            case 1:
                c((BaseRecyclerViewRootViewHolder) c0Var, (g) obj);
                break;
            default:
                c((BaseRecyclerViewRootViewHolder) c0Var, (g) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2 = this.a;
        layoutInflater.getClass();
        viewGroup.getClass();
        switch (i2) {
            case 0:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
                View view = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
                view.getClass();
                u8b.t(view);
                return baseRecyclerViewRootViewHolderOnCreateViewHolder;
            case 1:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder2 = super.onCreateViewHolder(layoutInflater, viewGroup);
                goa.n(new gr1(10, this, baseRecyclerViewRootViewHolderOnCreateViewHolder2), baseRecyclerViewRootViewHolderOnCreateViewHolder2.itemView);
                return baseRecyclerViewRootViewHolderOnCreateViewHolder2;
            default:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder3 = super.onCreateViewHolder(layoutInflater, viewGroup);
                goa.n(new gr1(11, this, baseRecyclerViewRootViewHolderOnCreateViewHolder3), baseRecyclerViewRootViewHolderOnCreateViewHolder3.itemView);
                return baseRecyclerViewRootViewHolderOnCreateViewHolder3;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onViewRecycled(c0 c0Var) {
        switch (this.a) {
            case 1:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
                baseRecyclerViewRootViewHolder.getClass();
                SeriesCombineCoverViewV2 seriesCombineCoverViewV2 = (SeriesCombineCoverViewV2) baseRecyclerViewRootViewHolder.view(R.id.series_combine_cover_view_v2);
                seriesCombineCoverViewV2.c();
                seriesCombineCoverViewV2.b = EmptyList.INSTANCE;
                seriesCombineCoverViewV2.g();
                super.onViewRecycled(baseRecyclerViewRootViewHolder);
                break;
            case 2:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = (BaseRecyclerViewRootViewHolder) c0Var;
                baseRecyclerViewRootViewHolder2.getClass();
                SeriesCombineCoverView seriesCombineCoverView = (SeriesCombineCoverView) baseRecyclerViewRootViewHolder2.view(R.id.series_combine_cover_view);
                seriesCombineCoverView.c();
                seriesCombineCoverView.b = EmptyList.INSTANCE;
                seriesCombineCoverView.f();
                super.onViewRecycled(baseRecyclerViewRootViewHolder2);
                break;
            default:
                super.onViewRecycled(c0Var);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    public final /* bridge */ /* synthetic */ void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, Object obj) {
        switch (this.a) {
            case 0:
                b(baseRecyclerViewRootViewHolder, (qf4) obj);
                break;
            case 1:
                c(baseRecyclerViewRootViewHolder, (g) obj);
                break;
            default:
                c(baseRecyclerViewRootViewHolder, (g) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final /* bridge */ /* synthetic */ c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return onCreateViewHolder(layoutInflater, viewGroup);
    }
}
