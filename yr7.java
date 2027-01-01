package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import defpackage.hr7;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yr7 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Function1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f4655h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr7(ds5 ds5Var, boolean z, boolean z2, int i2, String str, boolean z3, Function1 function1, Function1 function2) {
        super(ds5Var, 0, R.layout.view_plant_grass_series_combine_layout);
        this.a = ds5Var;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = str;
        this.f = z3;
        this.g = function1;
        this.f4655h = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, final hr7 hr7Var) {
        int i2;
        boolean z;
        Triple triple;
        holder.getClass();
        hr7Var.getClass();
        SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
        final vcb vcbVar = (vcb) holder.getDataBinding();
        final int i3 = this.d;
        boolean z2 = i3 == 2 && seriesCombineInfo.getViewStatus() == 1;
        AppCompatTextView appCompatTextView = vcbVar.z;
        AppCompatImageView appCompatImageView = vcbVar.t;
        View view = vcbVar.C;
        ConstraintLayout constraintLayout = vcbVar.q;
        View view2 = vcbVar.d;
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = vcbVar.u;
        Group group = vcbVar.s;
        AppCompatTextView appCompatTextView2 = vcbVar.y;
        AppCompatTextView appCompatTextView3 = vcbVar.x;
        AppCompatTextView appCompatTextView4 = vcbVar.B;
        String title = seriesCombineInfo.getTitle();
        String string = "";
        appCompatTextView.setText(title == null ? "" : title);
        final boolean z3 = z2;
        appCompatTextView4.setText(appCompatTextView4.getContext().getString(R.string.watched_x_y, String.valueOf(seriesCombineInfo.getReadCount()), String.valueOf(seriesCombineInfo.getTotalCount())));
        if (i3 != 2) {
            if (i3 != 3) {
                view2.setAlpha(1.0f);
                appCompatTextView3.getClass();
                appCompatTextView3.setVisibility(8);
                appCompatTextView2.getClass();
                appCompatTextView2.setVisibility(8);
                i2 = 0;
                appCompatTextView4.setVisibility(0);
                group.getClass();
                group.setVisibility(0);
            } else {
                view2.setAlpha(1.0f);
                appCompatTextView3.getClass();
                appCompatTextView3.setVisibility(8);
                appCompatTextView2.getClass();
                appCompatTextView2.setVisibility(0);
                appCompatTextView4.setVisibility(8);
                group.getClass();
                group.setVisibility(0);
                int auditStatus = seriesCombineInfo.getAuditStatus();
                Integer numValueOf = Integer.valueOf(R.color.rs_texticon_default_tertiary);
                Integer numValueOf2 = Integer.valueOf(R.drawable.bg_rs_fills_default_fill_5_corner10);
                Integer numValueOf3 = Integer.valueOf(R.string.ugc_audit_rejected);
                if (auditStatus == 1) {
                    triple = new Triple(Integer.valueOf(R.string.ugc_audit_under_review), Integer.valueOf(R.drawable.bg_rs_fills_warning_secondary_corner10), Integer.valueOf(R.color.rs_texticon_warning_default));
                } else if (auditStatus != 2) {
                    triple = auditStatus != 3 ? new Triple(numValueOf3, numValueOf2, numValueOf) : new Triple(numValueOf3, Integer.valueOf(R.drawable.bg_rs_fills_error_secondary_corner10), Integer.valueOf(R.color.rs_texticon_error_default));
                } else {
                    triple = new Triple(Integer.valueOf(R.string.ugc_audit_published), numValueOf2, numValueOf);
                }
                int iIntValue = ((Number) triple.component1()).intValue();
                int iIntValue2 = ((Number) triple.component2()).intValue();
                int iIntValue3 = ((Number) triple.component3()).intValue();
                appCompatTextView2.setText(iIntValue);
                appCompatTextView2.setBackgroundResource(iIntValue2);
                appCompatTextView2.setTextColor(pq1.getColor(appCompatTextView2.getContext(), iIntValue3));
                i2 = 0;
            }
            z = true;
        } else {
            view2.setAlpha(z3 ? 0.3f : 1.0f);
            appCompatTextView3.setText(appCompatTextView3.getContext().getString(R.string.new_my_list_my_creations));
            appCompatTextView3.setVisibility(seriesCombineInfo.isCreatedByMe() == 1 ? 0 : 8);
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(8);
            i2 = 0;
            appCompatTextView4.setVisibility(0);
            group.getClass();
            group.setVisibility(8);
            z = false;
        }
        boolean z4 = this.c;
        if (z4 && i3 == 1) {
            String markText = seriesCombineInfo.getMarkText();
            string = StringsKt.x0(markText != null ? markText : "").toString();
        }
        String str = string;
        constraintLayout.getClass();
        if (str.length() <= 0) {
            i2 = 8;
        }
        constraintLayout.setVisibility(i2);
        vcbVar.A.setText(str);
        vcbVar.v.setText(appCompatTextView4.getText());
        if (str.length() > 0) {
            appCompatTextView4.setVisibility(8);
        }
        if (z4 && i3 == 1) {
            int id = str.length() > 0 ? constraintLayout.getId() : appCompatTextView4.getId();
            ViewGroup.LayoutParams layoutParams = recyclerViewAtViewPager2.getLayoutParams();
            layoutParams.getClass();
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.j = id;
            recyclerViewAtViewPager2.setLayoutParams(layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            layoutParams3.getClass();
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams4.l = id;
            view.setLayoutParams(layoutParams4);
        }
        recyclerViewAtViewPager2.setTag(hr7Var);
        q adapter = recyclerViewAtViewPager2.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            List<SeriesCombineBookInfo> list = seriesCombineInfo.getList();
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            hya.r0(observableListMultiTypeAdapter, list);
        }
        if (z) {
            vcbVar.w.setText(mq5.R(seriesCombineInfo.getCollectCount()));
            ql4.l(vcbVar, hr7Var, this.a, this.b);
        } else {
            view.setOnClickListener(null);
            appCompatImageView.clearAnimation();
            appCompatImageView.setTag(null);
        }
        ConstraintLayout constraintLayout2 = vcbVar.r;
        final Function1 function1 = this.f4655h;
        goa.n(new Function0() { // from class: xr7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                hr7 hr7Var2 = hr7Var;
                String id2 = hr7Var2.f2952h.getId();
                if (id2 == null) {
                    id2 = "";
                }
                String string2 = StringsKt.x0(id2).toString();
                if (string2.length() == 0) {
                    return Unit.a;
                }
                if (z3) {
                    rea.g(R.string.ugc_playlist_temporarily_unavailable);
                    return Unit.a;
                }
                function1.invoke(hr7Var2);
                if (i3 != 3) {
                    int i4 = PlantGrassSeriesDetailActivity.G;
                    Context context = vcbVar.r.getContext();
                    context.getClass();
                    String str2 = hr7Var2.a;
                    Integer num = hr7Var2.d;
                    ol4.B(context, str2, num != null ? num.intValue() : 0, string2);
                }
                return Unit.a;
            }
        }, constraintLayout2);
        this.g.invoke(hr7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        hr7 hr7Var = (hr7) obj;
        holder.getClass();
        hr7Var.getClass();
        list.getClass();
        if (!list.isEmpty()) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof sr7)) {
                    }
                }
            }
            vcb vcbVar = (vcb) holder.getDataBinding();
            vcbVar.w.setText(mq5.R(hr7Var.f2952h.getCollectCount()));
            ql4.l(vcbVar, hr7Var, this.a, this.b);
            return;
        }
        onBindViewHolder(holder, hr7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        boolean z = this.b;
        final int i2 = this.d;
        if (z || (this.c && i2 == 1)) {
            AppCompatTextView appCompatTextView = ((vcb) holderOnCreateViewHolder.getDataBinding()).z;
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            layoutParams.getClass();
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            layoutParams2.W = true;
            layoutParams2.E = 0.0f;
            appCompatTextView.setLayoutParams(layoutParams2);
        }
        if (z) {
            RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((vcb) holderOnCreateViewHolder.getDataBinding()).u;
            ViewGroup.LayoutParams layoutParams3 = recyclerViewAtViewPager2.getLayoutParams();
            layoutParams3.getClass();
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams4.j = ((vcb) holderOnCreateViewHolder.getDataBinding()).B.getId();
            recyclerViewAtViewPager2.setLayoutParams(layoutParams4);
            View view = ((vcb) holderOnCreateViewHolder.getDataBinding()).C;
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            layoutParams5.getClass();
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            layoutParams6.l = ((vcb) holderOnCreateViewHolder.getDataBinding()).B.getId();
            view.setLayoutParams(layoutParams6);
        }
        final RecyclerViewAtViewPager2 recyclerViewAtViewPager3 = ((vcb) holderOnCreateViewHolder.getDataBinding()).u;
        recyclerViewAtViewPager3.getClass();
        ds5 ds5Var = this.a;
        wr7 wr7Var = new wr7(ds5Var, z, this.f, recyclerViewAtViewPager3, i2, this.e);
        recyclerViewAtViewPager3.addOnScrollListener(new ob(ds5Var, 27));
        recyclerViewAtViewPager3.setItemAnimator(null);
        recyclerViewAtViewPager3.setHasFixedSize(true);
        final Context context = recyclerViewAtViewPager3.getContext();
        recyclerViewAtViewPager3.setLayoutManager(new LinearLayoutManager(context) { // from class: com.newleaf.app.android.victor.hall.discover.widget.PlantGrassUiHelper$initSeriesRecyclerView$1$2
            /* JADX WARN: Code duplicated, block: B:16:0x0025  */
            /* JADX WARN: Code duplicated, block: B:18:0x002b A[RETURN] */
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
            public final boolean canScrollHorizontally() {
                Object tag = recyclerViewAtViewPager3.getTag();
                hr7 hr7Var = tag instanceof hr7 ? (hr7) tag : null;
                if (hr7Var != null) {
                    if (!(i2 == 2 && hr7Var.f2952h.getViewStatus() == 1)) {
                        if (super.canScrollHorizontally()) {
                            return true;
                        }
                    }
                } else if (super.canScrollHorizontally()) {
                    return true;
                }
                return false;
            }
        });
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(SeriesCombineBookInfo.class, (ItemViewDelegate) wr7Var);
        recyclerViewAtViewPager3.setAdapter(observableListMultiTypeAdapter);
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        lb0.Y(recyclerViewAtViewPager3, new ql9(goa.e(8.0f), i3, i4, i5, goa.e(12.0f), goa.e(12.0f), null, 78));
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        vcb vcbVar = (vcb) holder.getDataBinding();
        vcbVar.r.setOnClickListener(null);
        View view = vcbVar.C;
        view.setOnClickListener(null);
        view.setEnabled(true);
        AppCompatImageView appCompatImageView = vcbVar.t;
        appCompatImageView.clearAnimation();
        appCompatImageView.setTag(null);
        vcbVar.u.setTag(null);
        super.onViewRecycled(holder);
    }
}
