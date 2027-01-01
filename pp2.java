package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pp2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ DiscoverFilterRankingBookFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp2(DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment) {
        super(discoverFilterRankingBookFragment, 0, R.layout.item_filter_ranking_book_layout);
        this.a = discoverFilterRankingBookFragment;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:57:0x0206  */
    /* JADX WARN: Code duplicated, block: B:58:0x020f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0229  */
    /* JADX WARN: Code duplicated, block: B:64:0x022d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0231  */
    /* JADX WARN: Code duplicated, block: B:66:0x0235  */
    /* JADX WARN: Code duplicated, block: B:71:0x023f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, final HallBookBean hallBookBean) {
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        ColorStateList colorStateList;
        ImageView imageView;
        int i5;
        ColorStateList colorStateList2;
        ItemFilterTagLayout itemFilterTagLayout;
        List<TagBean> tag_list;
        TagBean tagBean;
        TagBean tagBean2;
        TagBean tagBean3;
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        final int position = getPosition(holder);
        final DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = this.a;
        e eVar = discoverFilterRankingBookFragment.w().f2027i;
        char c = 0;
        int iN = eVar != null ? eVar.n() : 0;
        int i6 = discoverFilterRankingBookFragment.w().g;
        String strO = discoverFilterRankingBookFragment.w().o();
        int i7 = ((d) discoverFilterRankingBookFragment.l()).v > 0 ? ((d) discoverFilterRankingBookFragment.l()).v : 50003;
        final u85 u85Var = (u85) holder.getDataBinding();
        TextView textView = u85Var.y;
        AppCompatTextView appCompatTextView = u85Var.x;
        TextView textView2 = u85Var.z;
        TextView textView3 = u85Var.w;
        List<TagBean> tag_list2 = hallBookBean.getTag_list();
        c6b.g(textView, (tag_list2 == null || (tagBean3 = (TagBean) CollectionsKt.R(0, tag_list2)) == null) ? null : tagBean3.getTagName());
        List<TagBean> tag_list3 = hallBookBean.getTag_list();
        c6b.g(textView2, (tag_list3 == null || (tagBean2 = (TagBean) CollectionsKt.R(1, tag_list3)) == null) ? null : tagBean2.getTagName());
        final int i8 = 0;
        goa.n(new Function0() { // from class: mp2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TagBean tagBean4;
                String tagId;
                TagBean tagBean5;
                String tagId2;
                int i9 = i8;
                HallBookBean hallBookBean2 = hallBookBean;
                u85 u85Var2 = u85Var;
                switch (i9) {
                    case 0:
                        String string = u85Var2.y.getText().toString();
                        String book_id = hallBookBean2.getBook_id();
                        List<TagBean> tag_list4 = hallBookBean2.getTag_list();
                        DiscoverFilterRankingBookFragment.v(discoverFilterRankingBookFragment, string, position, book_id, (tag_list4 == null || (tagBean4 = (TagBean) CollectionsKt.R(0, tag_list4)) == null || (tagId = tagBean4.getTagId()) == null) ? "" : tagId, hallBookBean2.getBook_type());
                        break;
                    default:
                        String string2 = u85Var2.z.getText().toString();
                        String book_id2 = hallBookBean2.getBook_id();
                        List<TagBean> tag_list5 = hallBookBean2.getTag_list();
                        DiscoverFilterRankingBookFragment.v(discoverFilterRankingBookFragment, string2, position, book_id2, (tag_list5 == null || (tagBean5 = (TagBean) CollectionsKt.R(1, tag_list5)) == null || (tagId2 = tagBean5.getTagId()) == null) ? "" : tagId2, hallBookBean2.getBook_type());
                        break;
                }
                return Unit.a;
            }
        }, u85Var.y);
        final int i9 = 1;
        goa.n(new Function0() { // from class: mp2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TagBean tagBean4;
                String tagId;
                TagBean tagBean5;
                String tagId2;
                int i10 = i9;
                HallBookBean hallBookBean2 = hallBookBean;
                u85 u85Var2 = u85Var;
                switch (i10) {
                    case 0:
                        String string = u85Var2.y.getText().toString();
                        String book_id = hallBookBean2.getBook_id();
                        List<TagBean> tag_list4 = hallBookBean2.getTag_list();
                        DiscoverFilterRankingBookFragment.v(discoverFilterRankingBookFragment, string, position, book_id, (tag_list4 == null || (tagBean4 = (TagBean) CollectionsKt.R(0, tag_list4)) == null || (tagId = tagBean4.getTagId()) == null) ? "" : tagId, hallBookBean2.getBook_type());
                        break;
                    default:
                        String string2 = u85Var2.z.getText().toString();
                        String book_id2 = hallBookBean2.getBook_id();
                        List<TagBean> tag_list5 = hallBookBean2.getTag_list();
                        DiscoverFilterRankingBookFragment.v(discoverFilterRankingBookFragment, string2, position, book_id2, (tag_list5 == null || (tagBean5 = (TagBean) CollectionsKt.R(1, tag_list5)) == null || (tagId2 = tagBean5.getTagId()) == null) ? "" : tagId2, hallBookBean2.getBook_type());
                        break;
                }
                return Unit.a;
            }
        }, textView2);
        TextView textView4 = u85Var.t;
        String book_title = hallBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView4.setText(book_title);
        u85Var.v.setText(mq5.R(hallBookBean.getScore()));
        u85Var.u.setText(discoverFilterRankingBookFragment.getString(R.string.d_collect, mq5.R(hallBookBean.getCollect_count())));
        int like_count = hallBookBean.getLike_count();
        View view = u85Var.A;
        if (like_count > 0) {
            view.getClass();
            view.setVisibility(0);
            textView3.getClass();
            textView3.setVisibility(0);
            textView3.setText(discoverFilterRankingBookFragment.getString(R.string.d_like, mq5.R(hallBookBean.getLike_count())));
        } else {
            view.getClass();
            view.setVisibility(8);
            textView3.getClass();
            textView3.setVisibility(8);
        }
        f6c.A(u85Var.q, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(90.0f)), Integer.valueOf(z69.a(120.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(90.0f)), 5560);
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(0);
        int i10 = position + 1;
        String strValueOf = String.valueOf(i10);
        float dimension = appCompatTextView.getResources().getDimension(strValueOf.length() == 1 ? R.dimen.rs_number_title1_bold_text_size : R.dimen.rs_number_title3_bold_text_size);
        if (strValueOf.length() > 2) {
            int iApplyDimension = (int) TypedValue.applyDimension(2, 8.0f, appCompatTextView.getResources().getDisplayMetrics());
            if (iApplyDimension < 1) {
                iApplyDimension = 1;
            }
            r34.H(appCompatTextView, iApplyDimension, (int) dimension);
            c = 0;
        } else {
            r34.I(appCompatTextView, 0);
            appCompatTextView.setTextSize(0, dimension);
        }
        if (i10 == 1) {
            iArr = new int[2];
            iArr[c] = Color.parseColor("#FFE1B8");
            iArr[1] = Color.parseColor("#DBA254");
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    iArr2 = null;
                } else {
                    iArr = new int[2];
                    iArr[c] = Color.parseColor("#FFC6B8");
                    iArr[1] = Color.parseColor("#DB6D54");
                }
                appCompatTextView.setText(strValueOf);
                appCompatTextView.getPaint().setShader(null);
                appCompatTextView.getPaint().setAlpha(255);
                Context context = appCompatTextView.getContext();
                if (iArr2 == null) {
                    i2 = R.color.rs_texticon_default_quaternary;
                } else {
                    i2 = R.color.rs_texticon_default_emphasis;
                }
                appCompatTextView.setTextColor(pq1.getColor(context, i2));
                if (iArr2 == null) {
                    appCompatTextView.invalidate();
                    i3 = i10;
                    i4 = 1;
                    colorStateList = null;
                } else {
                    i3 = i10;
                    i4 = 1;
                    colorStateList = null;
                    appCompatTextView.post(new rb(appCompatTextView, strValueOf, i3, iArr2, 1));
                }
                imageView = u85Var.r;
                imageView.getClass();
                if (i3 != i4) {
                    i5 = R.drawable.icon_ranking_fire_gold_12;
                } else if (i3 != 2) {
                    i5 = R.drawable.icon_ranking_fire_silver_12;
                } else if (i3 != 3) {
                    i5 = R.drawable.ic_rs_texticon_emphasis_default_fire_16;
                } else {
                    i5 = R.drawable.icon_ranking_fire_bronze_12;
                }
                if (i4 <= i3 || i3 >= 4) {
                    colorStateList2 = pq1.getColorStateList(imageView.getContext(), R.color.rs_texticon_default_primary);
                } else {
                    colorStateList2 = colorStateList;
                }
                nu4.c(imageView, colorStateList2);
                imageView.setImageResource(i5);
                goa.n(new rq2(discoverFilterRankingBookFragment, i7, position, i6, hallBookBean, iN, strO, holder), u85Var.d);
                itemFilterTagLayout = u85Var.s;
                itemFilterTagLayout.getClass();
                if (itemFilterTagLayout.isLaidOut() || itemFilterTagLayout.isLayoutRequested()) {
                    itemFilterTagLayout.addOnLayoutChangeListener(new op2(hallBookBean, discoverFilterRankingBookFragment, i6, strO, position, i7, iN));
                }
                ArrayList arrayList = new ArrayList();
                int childCount = itemFilterTagLayout.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    ViewGroup.LayoutParams layoutParams = itemFilterTagLayout.getChildAt(i11).getLayoutParams();
                    if ((layoutParams == null || layoutParams.width != 0) && (tag_list = hallBookBean.getTag_list()) != null && (tagBean = (TagBean) CollectionsKt.R(i11, tag_list)) != null) {
                        String tagId = tagBean.getTagId();
                        if (tagId == null && (tagId = tagBean.getTagName()) == null) {
                            tagId = "";
                        }
                        arrayList.add(tagId);
                    }
                }
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                int type = book_mark != null ? book_mark.getType() : 0;
                ExecutorService executorService = od8.a;
                od8.b(PvPage.Discover, i6, strO, discoverFilterRankingBookFragment.getActivity(), new np2(position, hallBookBean, type, i7, 1, i6, strO, iN, discoverFilterRankingBookFragment, arrayList), 16);
                return;
            }
            iArr = new int[2];
            iArr[c] = Color.parseColor("#D9D9D9");
            iArr[1] = Color.parseColor("#A4A4A4");
        }
        iArr2 = iArr;
        appCompatTextView.setText(strValueOf);
        appCompatTextView.getPaint().setShader(null);
        appCompatTextView.getPaint().setAlpha(255);
        Context context2 = appCompatTextView.getContext();
        if (iArr2 == null) {
            i2 = R.color.rs_texticon_default_quaternary;
        } else {
            i2 = R.color.rs_texticon_default_emphasis;
        }
        appCompatTextView.setTextColor(pq1.getColor(context2, i2));
        if (iArr2 == null) {
            appCompatTextView.invalidate();
            i3 = i10;
            i4 = 1;
            colorStateList = null;
        } else {
            i3 = i10;
            i4 = 1;
            colorStateList = null;
            appCompatTextView.post(new rb(appCompatTextView, strValueOf, i3, iArr2, 1));
        }
        imageView = u85Var.r;
        imageView.getClass();
        if (i3 != i4) {
            i5 = R.drawable.icon_ranking_fire_gold_12;
        } else if (i3 != 2) {
            i5 = R.drawable.icon_ranking_fire_silver_12;
        } else if (i3 != 3) {
            i5 = R.drawable.ic_rs_texticon_emphasis_default_fire_16;
        } else {
            i5 = R.drawable.icon_ranking_fire_bronze_12;
        }
        if (i4 <= i3) {
            colorStateList2 = pq1.getColorStateList(imageView.getContext(), R.color.rs_texticon_default_primary);
        } else {
            colorStateList2 = pq1.getColorStateList(imageView.getContext(), R.color.rs_texticon_default_primary);
        }
        nu4.c(imageView, colorStateList2);
        imageView.setImageResource(i5);
        goa.n(new rq2(discoverFilterRankingBookFragment, i7, position, i6, hallBookBean, iN, strO, holder), u85Var.d);
        itemFilterTagLayout = u85Var.s;
        itemFilterTagLayout.getClass();
        if (itemFilterTagLayout.isLaidOut()) {
        }
        itemFilterTagLayout.addOnLayoutChangeListener(new op2(hallBookBean, discoverFilterRankingBookFragment, i6, strO, position, i7, iN));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }
}
