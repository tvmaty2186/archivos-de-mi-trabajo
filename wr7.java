package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CustomHorizontalProgress;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wr7 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ RecyclerView d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr7(ds5 ds5Var, boolean z, boolean z2, RecyclerViewAtViewPager2 recyclerViewAtViewPager2, int i2, String str) {
        super(ds5Var, 0, R.layout.item_plant_grass_series_combine_book_layout);
        this.a = ds5Var;
        this.b = z;
        this.c = z2;
        this.d = recyclerViewAtViewPager2;
        this.e = i2;
        this.f = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, final SeriesCombineBookInfo seriesCombineBookInfo) {
        holder.getClass();
        seriesCombineBookInfo.getClass();
        final dc5 dc5Var = (dc5) holder.getDataBinding();
        HallBookBean bookInfo = seriesCombineBookInfo.getBookInfo();
        BookMarkView bookMarkView = dc5Var.q;
        CustomHorizontalProgress customHorizontalProgress = dc5Var.t;
        bookMarkView.h(bookInfo != null ? bookInfo.getBook_mark() : null);
        customHorizontalProgress.getClass();
        customHorizontalProgress.setVisibility(this.c ? 0 : 8);
        customHorizontalProgress.setProgress(jg8.d(bookInfo != null ? bookInfo.getRead_progress() : 0, 0, 100) / 100.0f);
        f6c.A(dc5Var.s, bookInfo != null ? bookInfo.getBook_pic() : null, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(goa.e(96.0f)), Integer.valueOf(goa.e(128.0f))), false, Integer.valueOf(goa.e(96.0f)), 5816);
        AppCompatTextView appCompatTextView = dc5Var.u;
        String bookTitle = seriesCombineBookInfo.getBookTitle();
        if (bookTitle == null) {
            bookTitle = "";
        }
        appCompatTextView.setText(bookTitle);
        View view = dc5Var.d;
        final RecyclerView recyclerView = this.d;
        final int i2 = this.e;
        final String str = this.f;
        goa.n(new Function0() { // from class: vr7
            /* JADX WARN: Code duplicated, block: B:43:0x0097  */
            /* JADX WARN: Code duplicated, block: B:45:0x009f  */
            /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SeriesCombineBookInfo seriesCombineBookInfo2;
                HallBookBean bookInfo2;
                String resolvedBookId;
                String string;
                int i3;
                int iIntValue;
                Integer intOrNull;
                Object tag = recyclerView.getTag();
                hr7 hr7Var = tag instanceof hr7 ? (hr7) tag : null;
                if (hr7Var == null) {
                    return Unit.a;
                }
                SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
                if (i2 == 2 && seriesCombineInfo.getViewStatus() == 1) {
                    rea.g(R.string.ugc_playlist_temporarily_unavailable);
                    return Unit.a;
                }
                Context context = dc5Var.d.getContext();
                context.getClass();
                int position = this.getPosition(holder);
                int iIntValue2 = -1;
                if (position != -1 && (bookInfo2 = (seriesCombineBookInfo2 = seriesCombineBookInfo).getBookInfo()) != null && (resolvedBookId = seriesCombineBookInfo2.getResolvedBookId()) != null && (string = StringsKt.x0(resolvedBookId).toString()) != null) {
                    String str2 = string.length() > 0 ? string : null;
                    if (str2 != null) {
                        Integer num = hr7Var.d;
                        String str3 = hr7Var.a;
                        String id = seriesCombineInfo.getId();
                        if (id == null) {
                            id = "";
                        }
                        String string2 = StringsKt.x0(id).toString();
                        Integer num2 = hr7Var.e;
                        if (num2 != null) {
                            if (num2.intValue() <= 0) {
                                num2 = null;
                            }
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else if (Intrinsics.b(str3, "discover")) {
                                iIntValue = 50019;
                            } else {
                                i3 = 0;
                            }
                            i3 = iIntValue;
                        } else if (Intrinsics.b(str3, "discover")) {
                            iIntValue = 50019;
                            i3 = iIntValue;
                        } else {
                            i3 = 0;
                        }
                        String str4 = hr7Var.f;
                        if (str4 != null && (intOrNull = StringsKt.toIntOrNull(str4)) != null) {
                            iIntValue2 = intOrNull.intValue();
                        }
                        int i4 = iIntValue2;
                        int i5 = i3;
                        String strL = ji1.l(Intrinsics.b(str3, "for_you") ? "-1" : String.valueOf(i4), "-1", "-1", hr7Var.c + 1, string2, false, i5, position + 1);
                        c cVar = lt8.a;
                        String str5 = hr7Var.a;
                        String t_book_id = bookInfo2.getT_book_id();
                        boolean z = bookInfo2.getBook_type() == 2;
                        BookMarkInfo book_mark = bookInfo2.getBook_mark();
                        c.j(cVar, str5, str2, str, "main_scene", i5, 0, t_book_id, null, strL, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, bookInfo2.getReport(), null, null, num != null ? num.intValue() : 0, i4, hr7Var.g, 12416);
                        a.f(context, str2, bookInfo2.getBook_type(), "", null, hr7Var.a, false, i5, strL, bookInfo2.getStart_play(), null, null, bookInfo2.getReport(), false, num != null ? num.intValue() : 0, i4, hr7Var.g, null, null, null, string2, false, false, 467908952);
                    }
                }
                return Unit.a;
            }
        }, view);
        Object tag = recyclerView.getTag();
        hr7 hr7Var = tag instanceof hr7 ? (hr7) tag : null;
        if (hr7Var != null) {
            boolean zB = Intrinsics.b(hr7Var.a, "for_you");
            ds5 ds5Var = this.a;
            if (zB) {
                recyclerView.post(new fr7(1, recyclerView, ds5Var));
            } else {
                ql4.I(hr7Var, seriesCombineBookInfo, getPosition(holder), ds5Var);
            }
        }
    }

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
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        FrameLayout frameLayout = ((dc5) holderOnCreateViewHolder.getDataBinding()).r;
        frameLayout.getClass();
        u8b.r(goa.e(8.0f), frameLayout);
        if (this.b) {
            BookMarkView bookMarkView = ((dc5) holderOnCreateViewHolder.getDataBinding()).q;
            bookMarkView.setPaddingRelative(bookMarkView.getPaddingStart(), 0, bookMarkView.getPaddingEnd(), 0);
            ViewGroup.LayoutParams layoutParams = bookMarkView.getLayoutParams();
            layoutParams.getClass();
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart(goa.e(4.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = goa.e(4.0f);
            bookMarkView.setLayoutParams(layoutParams2);
        }
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        ((dc5) holder.getDataBinding()).d.setOnClickListener(null);
        super.onViewRecycled(holder);
    }
}
