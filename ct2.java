package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.discover.HallItemChange;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.f;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ct2 extends QuickMultiTypeViewHolder2 {
    public final c a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_series_book_list_layout);
        cVar.getClass();
        this.a = cVar;
        this.b = a.b(new b52(28));
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0158  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, f fVar) {
        Drawable rhVar;
        String string;
        Object objH;
        holder.getClass();
        fVar.getClass();
        super.onBindViewHolder(holder, fVar);
        j85 j85Var = (j85) holder.getDataBinding();
        View view = j85Var.d;
        RecyclerView recyclerView = j85Var.q;
        TextView textView = j85Var.s;
        int[] iArr = f.o;
        HallBookBean hallBookBean = fVar.b;
        HallBookSeries series = hallBookBean.getSeries();
        List<String> list_gradient_list = series != null ? series.getList_gradient_list() : null;
        if (list_gradient_list == null) {
            list_gradient_list = EmptyList.INSTANCE;
        }
        List<String> list = list_gradient_list;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        final int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = (String) CollectionsKt.R(i3, list);
            int iIntValue = iArr[i3];
            if (str != null && (string = StringsKt.x0(str).toString()) != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    if (!d.y(string, SubSlotAdStatusManager.SPLIT_S, false)) {
                        string = SubSlotAdStatusManager.SPLIT_S.concat(string);
                    }
                    try {
                        px8 px8Var = Result.Companion;
                        objH = Result.m806constructorimpl(Integer.valueOf(Color.parseColor(string)));
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    if (Result.m812isFailureimpl(objH)) {
                        objH = numValueOf;
                    }
                    iIntValue = ((Number) objH).intValue();
                }
            }
            iArr2[i3] = iIntValue;
        }
        final int i4 = 1;
        if (r32.z().booleanValue()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(length > 0 ? iArr2[0] : Color.rgb(7, 16, 28));
            gradientDrawable.setCornerRadius(goa.e(4.0f));
            rhVar = gradientDrawable;
        } else {
            rhVar = new rh(new int[]{length > 0 ? iArr2[0] : Color.rgb(7, 16, 28), 1 < length ? iArr2[1] : Color.rgb(35, 75, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE)}, goa.e(4.0f));
        }
        view.setBackground(rhVar);
        HallBookSeries series2 = hallBookBean.getSeries();
        String name = series2 != null ? series2.getName() : null;
        if (name == null) {
            name = "";
        }
        textView.setText(name);
        goa.n(new Function0(this) { // from class: at2
            public final /* synthetic */ ct2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                ct2 ct2Var = this.b;
                switch (i5) {
                    case 0:
                        ct2Var.c(holder2);
                        ct2Var.b(holder2);
                        break;
                    default:
                        ct2Var.c(holder2);
                        ct2Var.b(holder2);
                        break;
                }
                return Unit.a;
            }
        }, textView);
        TextView textView2 = j85Var.r;
        textView2.getClass();
        HallBookSeries series3 = hallBookBean.getSeries();
        textView2.setVisibility((series3 != null ? series3.getCount() : 0) > 3 ? 0 : 8);
        goa.n(new Function0(this) { // from class: at2
            public final /* synthetic */ ct2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                ct2 ct2Var = this.b;
                switch (i5) {
                    case 0:
                        ct2Var.c(holder2);
                        ct2Var.b(holder2);
                        break;
                    default:
                        ct2Var.c(holder2);
                        ct2Var.b(holder2);
                        break;
                }
                return Unit.a;
            }
        }, textView2);
        Object tag = recyclerView.getTag(R.id.key_tag_series_book_list_child_binder);
        bt2 bt2Var = tag instanceof bt2 ? (bt2) tag : null;
        if (bt2Var != null) {
            HallBookSeries series4 = hallBookBean.getSeries();
            String sort_name = series4 != null ? series4.getSort_name() : null;
            String str2 = sort_name != null ? sort_name : "";
            String str3 = bt2Var.b;
            boolean z = (str3 == null || str3.equals(str2)) ? false : true;
            bt2Var.b = str2;
            i4 = !z ? 0 : 1;
        }
        if (bt2Var != null) {
            bt2Var.a = fVar;
        }
        q adapter = recyclerView.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            hya.r0(observableListMultiTypeAdapter, fVar.c());
        }
        if (i4 != 0 && observableListMultiTypeAdapter != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = observableListMultiTypeAdapter.getItemCount() > 0 ? observableListMultiTypeAdapter : null;
            if (observableListMultiTypeAdapter2 != null) {
                observableListMultiTypeAdapter2.notifyItemRangeChanged(0, observableListMultiTypeAdapter2.getItemCount(), new kf4(bg9.a(HallItemChange.TITLE)));
            }
        }
        c cVar = this.a;
        fVar.a(cVar.n, cVar.s(), getMLifecycleOwner());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    public final void b(QuickMultiTypeViewHolder2.Holder holder) {
        f fVar;
        w wVar;
        w wVarH;
        int position = getPosition(holder);
        if (position == -1) {
            fVar = null;
        } else {
            Object objR = CollectionsKt.R(position, getAdapter().getItems());
            if (objR instanceof f) {
                fVar = (f) objR;
            } else {
                fVar = null;
            }
        }
        if (fVar == null) {
            return;
        }
        ds5 mLifecycleOwner = getMLifecycleOwner();
        if (mLifecycleOwner == null || (wVarH = goa.h(mLifecycleOwner)) == null) {
            Context context = holder.itemView.getContext();
            context.getClass();
            FragmentActivity fragmentActivityC = goa.c(context);
            w supportFragmentManager = fragmentActivityC != null ? fragmentActivityC.getSupportFragmentManager() : null;
            if (supportFragmentManager == null) {
                return;
            } else {
                wVar = supportFragmentManager;
            }
        } else {
            wVar = wVarH;
        }
        ds5 mLifecycleOwner2 = getMLifecycleOwner();
        if (mLifecycleOwner2 == null) {
            Context context2 = holder.itemView.getContext();
            context2.getClass();
            mLifecycleOwner2 = goa.c(context2);
            if (mLifecycleOwner2 == null) {
                return;
            }
        }
        ds5 ds5Var = mLifecycleOwner2;
        c cVar = this.a;
        int i2 = cVar.n;
        Context context3 = holder.itemView.getContext();
        context3.getClass();
        com.newleaf.app.android.victor.hall.series.a.a(context3, wVar, ds5Var, fVar.c, fVar.d, i2, cVar.s(), fVar.b());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    public final void c(QuickMultiTypeViewHolder2.Holder holder) {
        f fVar;
        HallBookBean hallBookBean;
        int position = getPosition(holder);
        String book_id = null;
        if (position == -1) {
            fVar = null;
        } else {
            Object objR = CollectionsKt.R(position, getAdapter().getItems());
            if (objR instanceof f) {
                fVar = (f) objR;
            } else {
                fVar = null;
            }
        }
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "discover");
        linkedHashMapN.put("_element_name", "explore_more");
        if (fVar != null && (hallBookBean = fVar.b) != null) {
            book_id = hallBookBean.getBook_id();
        }
        if (book_id == null) {
            book_id = "";
        }
        linkedHashMapN.put("_story_id", book_id);
        linkedHashMapN.put("shelf_id", Integer.valueOf(fVar != null ? fVar.c : 0));
        linkedHashMapN.put("sort_type", 0);
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.getClass();
        cVar.I("m_widget_click", "", linkedHashMapN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        bt2 bt2Var = new bt2(this, getMLifecycleOwner());
        RecyclerView recyclerView = ((j85) holderOnCreateViewHolder.getDataBinding()).q;
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setRecycledViewPool((tp8) this.b.getValue());
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
        recyclerView.addItemDecoration(new rl9(0, 0, goa.e(8.0f), true));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(BookDetailSeriesItem.class, (ItemViewDelegate) bt2Var);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setTag(R.id.key_tag_series_book_list_child_binder, bt2Var);
        return holderOnCreateViewHolder;
    }
}
