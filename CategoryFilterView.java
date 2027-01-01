package com.newleaf.app.android.victor.hall.category;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.base.multitype.ItemViewBinder;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;
import defpackage.a21;
import defpackage.b21;
import defpackage.c21;
import defpackage.cd1;
import defpackage.d21;
import defpackage.e21;
import defpackage.ib;
import defpackage.lb0;
import defpackage.ql9;
import defpackage.uo5;
import defpackage.wq8;
import defpackage.xc0;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\b*\u0003&+0\u0018\u00002\u00020\u0001:\u0003\t56B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR*\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0010\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0010\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0010\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/newleaf/app/android/victor/hall/category/CategoryFilterView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lb21;", "items", "", "setData", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Lkotlin/Lazy;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/newleaf/app/android/victor/base/multitype/ObservableArrayList;", "", "b", "getItems", "()Lcom/newleaf/app/android/victor/base/multitype/ObservableArrayList;", "", "c", "getItemsTemp", "()Ljava/util/List;", "itemsTemp", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "getOnClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onClickListener", "c21", "e", "getExpandViewHolder", "()Lc21;", "expandViewHolder", "d21", "f", "getGroupViewHolder", "()Ld21;", "groupViewHolder", "e21", "g", "getItemViewHolder", "()Le21;", "itemViewHolder", "z11", "a21", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CategoryFilterView extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f1997h = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy recyclerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy items;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy itemsTemp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function0 onClickListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy expandViewHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy groupViewHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy itemViewHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryFilterView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        final int i2 = 2;
        this.recyclerView = kotlin.a.b(new ib(context, 2));
        this.items = kotlin.a.b(new xc0(24));
        this.itemsTemp = kotlin.a.b(new xc0(25));
        final int i3 = 0;
        this.expandViewHolder = kotlin.a.b(new Function0() { // from class: y11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                CategoryFilterView categoryFilterView = this;
                Context context2 = context;
                switch (i4) {
                    case 0:
                        int i5 = CategoryFilterView.f1997h;
                        return new c21(categoryFilterView, a.c(context2));
                    case 1:
                        int i6 = CategoryFilterView.f1997h;
                        return new d21(context2, categoryFilterView, a.c(context2));
                    default:
                        int i7 = CategoryFilterView.f1997h;
                        return new e21(categoryFilterView, a.c(context2));
                }
            }
        });
        final int i4 = 1;
        this.groupViewHolder = kotlin.a.b(new Function0() { // from class: y11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                CategoryFilterView categoryFilterView = this;
                Context context2 = context;
                switch (i5) {
                    case 0:
                        int i6 = CategoryFilterView.f1997h;
                        return new c21(categoryFilterView, a.c(context2));
                    case 1:
                        int i7 = CategoryFilterView.f1997h;
                        return new d21(context2, categoryFilterView, a.c(context2));
                    default:
                        int i8 = CategoryFilterView.f1997h;
                        return new e21(categoryFilterView, a.c(context2));
                }
            }
        });
        this.itemViewHolder = kotlin.a.b(new Function0() { // from class: y11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                CategoryFilterView categoryFilterView = this;
                Context context2 = context;
                switch (i5) {
                    case 0:
                        int i6 = CategoryFilterView.f1997h;
                        return new c21(categoryFilterView, a.c(context2));
                    case 1:
                        int i7 = CategoryFilterView.f1997h;
                        return new d21(context2, categoryFilterView, a.c(context2));
                    default:
                        int i8 = CategoryFilterView.f1997h;
                        return new e21(categoryFilterView, a.c(context2));
                }
            }
        });
    }

    public static final void b(CategoryFilterView categoryFilterView, boolean z) {
        int i2;
        if (categoryFilterView.getItemsTemp().size() <= 6) {
            return;
        }
        ObservableArrayList<Object> items = categoryFilterView.getItems();
        int size = items.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i2 = -1;
            if (i5 >= size) {
                i4 = -1;
                break;
            }
            Object obj = items.get(i5);
            i5++;
            if (obj instanceof a21) {
                break;
            } else {
                i4++;
            }
        }
        Object objR = CollectionsKt.R(i4, categoryFilterView.getItems());
        a21 a21Var = objR instanceof a21 ? (a21) objR : null;
        if (a21Var == null) {
            return;
        }
        if (z) {
            if (i4 < categoryFilterView.getItemsTemp().size()) {
                categoryFilterView.getItems().addAll(i4, categoryFilterView.getItemsTemp().subList(i4, categoryFilterView.getItemsTemp().size()));
            }
        } else if (i4 > 6) {
            categoryFilterView.getItems().subList(6, i4).clear();
        }
        ObservableArrayList<Object> items2 = categoryFilterView.getItems();
        int size2 = items2.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = items2.get(i6);
            i6++;
            if (obj2 instanceof a21) {
                i2 = i3;
                break;
            }
            i3++;
        }
        if (i2 < 0 || i2 == cd1.h(categoryFilterView.getItems())) {
            categoryFilterView.getItems().notifyChanged(cd1.h(categoryFilterView.getItems()));
        } else {
            categoryFilterView.getItems().remove(i2);
            categoryFilterView.getItems().add(a21Var);
        }
    }

    private final c21 getExpandViewHolder() {
        return (c21) this.expandViewHolder.getValue();
    }

    private final d21 getGroupViewHolder() {
        return (d21) this.groupViewHolder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e21 getItemViewHolder() {
        return (e21) this.itemViewHolder.getValue();
    }

    private final ObservableArrayList<Object> getItems() {
        return (ObservableArrayList) this.items.getValue();
    }

    private final List<Object> getItemsTemp() {
        return (List) this.itemsTemp.getValue();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public final void setData(@NotNull List<b21> items) {
        CategoryFilterView categoryFilterView;
        ql9 ql9Var;
        items.getClass();
        getItemsTemp().clear();
        List<b21> list = items;
        getItemsTemp().addAll(list);
        if (getChildCount() == 0) {
            getRecyclerView().setOverScrollMode(2);
            getRecyclerView().setItemAnimator(null);
            getRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
            RecyclerView recyclerView = getRecyclerView();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(getItems());
            observableListMultiTypeAdapter.register((KClass) wq8.a(b21.class), (ItemViewBinder) getGroupViewHolder());
            observableListMultiTypeAdapter.register((KClass) wq8.a(a21.class), (ItemViewBinder) getExpandViewHolder());
            recyclerView.setAdapter(observableListMultiTypeAdapter);
            if (getItemsTemp().size() > 6) {
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                ql9Var = new ql9(i2, uo5.b(8), i3, i4, uo5.b(16), 0, cd1.e(0), 45);
            } else {
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                ql9Var = new ql9(i6, uo5.b(8), i7, i5, uo5.b(16), uo5.b(16), cd1.e(0), 13);
            }
            lb0.Y(getRecyclerView(), ql9Var);
            categoryFilterView = this;
            categoryFilterView.addView(getRecyclerView(), new FrameLayout.LayoutParams(-1, -2));
        } else {
            categoryFilterView = this;
        }
        if (items.size() <= 6) {
            categoryFilterView.getItems().setNewData(list);
            return;
        }
        categoryFilterView.getItems().setNewData(items.subList(0, 6));
        ObservableArrayList<Object> items2 = categoryFilterView.getItems();
        a21 a21Var = new a21();
        a21Var.a = false;
        items2.add(a21Var);
    }

    public final void setOnClickListener(@Nullable Function0<Unit> function0) {
        this.onClickListener = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CategoryFilterView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CategoryFilterView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
