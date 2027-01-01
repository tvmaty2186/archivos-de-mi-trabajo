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
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import defpackage.b21;
import defpackage.cd1;
import defpackage.g21;
import defpackage.h21;
import defpackage.i21;
import defpackage.ib;
import defpackage.j21;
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
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0007*\u0003',1\u0018\u00002\u00020\u0001:\u00016B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u001dR*\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0010\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0010\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u0010\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/newleaf/app/android/victor/hall/category/CategoryFilterViewV2;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lb21;", "data", "", "setData", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Lkotlin/Lazy;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/newleaf/app/android/victor/base/multitype/ObservableArrayList;", "", "b", "getItems", "()Lcom/newleaf/app/android/victor/base/multitype/ObservableArrayList;", "items", "", "c", "getAllItems", "()Ljava/util/List;", "allItems", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "getOnClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onClickListener", "h21", "e", "getExpandViewHolder", "()Lh21;", "expandViewHolder", "j21", "f", "getItemViewHolder", "()Lj21;", "itemViewHolder", "i21", "g", "getGroupViewHolder", "()Li21;", "groupViewHolder", "g21", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CategoryFilterViewV2 extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f1998h = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy recyclerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy items;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy allItems;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function0 onClickListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy expandViewHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy itemViewHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy groupViewHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryFilterViewV2(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.recyclerView = kotlin.a.b(new ib(context, 3));
        this.items = kotlin.a.b(new xc0(26));
        this.allItems = kotlin.a.b(new xc0(27));
        final int i2 = 0;
        this.expandViewHolder = kotlin.a.b(new Function0() { // from class: f21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                CategoryFilterViewV2 categoryFilterViewV2 = this;
                Context context2 = context;
                switch (i3) {
                    case 0:
                        int i4 = CategoryFilterViewV2.f1998h;
                        return new h21(categoryFilterViewV2, a.c(context2));
                    case 1:
                        int i5 = CategoryFilterViewV2.f1998h;
                        return new j21(categoryFilterViewV2, a.c(context2));
                    default:
                        int i6 = CategoryFilterViewV2.f1998h;
                        return new i21(context2, categoryFilterViewV2, a.c(context2));
                }
            }
        });
        final int i3 = 1;
        this.itemViewHolder = kotlin.a.b(new Function0() { // from class: f21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                CategoryFilterViewV2 categoryFilterViewV2 = this;
                Context context2 = context;
                switch (i4) {
                    case 0:
                        int i5 = CategoryFilterViewV2.f1998h;
                        return new h21(categoryFilterViewV2, a.c(context2));
                    case 1:
                        int i6 = CategoryFilterViewV2.f1998h;
                        return new j21(categoryFilterViewV2, a.c(context2));
                    default:
                        int i7 = CategoryFilterViewV2.f1998h;
                        return new i21(context2, categoryFilterViewV2, a.c(context2));
                }
            }
        });
        final int i4 = 2;
        this.groupViewHolder = kotlin.a.b(new Function0() { // from class: f21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                CategoryFilterViewV2 categoryFilterViewV2 = this;
                Context context2 = context;
                switch (i5) {
                    case 0:
                        int i6 = CategoryFilterViewV2.f1998h;
                        return new h21(categoryFilterViewV2, a.c(context2));
                    case 1:
                        int i7 = CategoryFilterViewV2.f1998h;
                        return new j21(categoryFilterViewV2, a.c(context2));
                    default:
                        int i8 = CategoryFilterViewV2.f1998h;
                        return new i21(context2, categoryFilterViewV2, a.c(context2));
                }
            }
        });
    }

    public static final void b(CategoryFilterViewV2 categoryFilterViewV2, g21 g21Var) {
        ObservableArrayList<Object> items = categoryFilterViewV2.getItems();
        int size = items.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            Object obj = items.get(i3);
            i3++;
            if (obj instanceof g21) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        if (g21Var.a) {
            categoryFilterViewV2.getItems().addAll(i2, CollectionsKt.J(categoryFilterViewV2.getAllItems(), 7));
        } else if (i2 > 7) {
            categoryFilterViewV2.getItems().subList(7, i2).clear();
        }
        categoryFilterViewV2.getItems().remove(g21Var);
        categoryFilterViewV2.getItems().add(g21Var);
    }

    private final List<b21> getAllItems() {
        return (List) this.allItems.getValue();
    }

    private final h21 getExpandViewHolder() {
        return (h21) this.expandViewHolder.getValue();
    }

    private final i21 getGroupViewHolder() {
        return (i21) this.groupViewHolder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j21 getItemViewHolder() {
        return (j21) this.itemViewHolder.getValue();
    }

    private final ObservableArrayList<Object> getItems() {
        return (ObservableArrayList) this.items.getValue();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnClickListener() {
        return this.onClickListener;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public final void setData(@NotNull List<b21> data) {
        boolean z;
        CategoryFilterViewV2 categoryFilterViewV2;
        ql9 ql9Var;
        data.getClass();
        Object objW = CollectionsKt.W(getItems());
        g21 g21Var = objW instanceof g21 ? (g21) objW : null;
        if (g21Var != null) {
            z = g21Var.a;
        }
        getAllItems().clear();
        List<b21> list = data;
        getAllItems().addAll(list);
        if (getChildCount() == 0) {
            getRecyclerView().setOverScrollMode(2);
            getRecyclerView().setItemAnimator(null);
            getRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
            RecyclerView recyclerView = getRecyclerView();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(getItems());
            observableListMultiTypeAdapter.register((KClass) wq8.a(b21.class), (ItemViewBinder) getGroupViewHolder());
            observableListMultiTypeAdapter.register((KClass) wq8.a(g21.class), (ItemViewBinder) getExpandViewHolder());
            recyclerView.setAdapter(observableListMultiTypeAdapter);
            RecyclerView recyclerView2 = getRecyclerView();
            if (getAllItems().size() > 7) {
                ql9Var = new ql9(0, uo5.b(8), 0, 0, uo5.b(8), 0, cd1.e(0), 45);
            } else {
                ql9Var = new ql9(0, uo5.b(8), 0, 0, uo5.b(8), uo5.b(16), cd1.e(0), 13);
            }
            lb0.Y(recyclerView2, ql9Var);
            categoryFilterViewV2 = this;
            categoryFilterViewV2.addView(getRecyclerView(), new FrameLayout.LayoutParams(-1, -2));
        } else {
            categoryFilterViewV2 = this;
        }
        if (data.size() <= 7) {
            categoryFilterViewV2.getItems().setNewData(list);
            return;
        }
        categoryFilterViewV2.getItems().setNewData(z ? data : CollectionsKt.l0(data, 7));
        ObservableArrayList<Object> items = categoryFilterViewV2.getItems();
        g21 g21Var2 = new g21();
        g21Var2.a = z;
        items.add(g21Var2);
    }

    public final void setOnClickListener(@Nullable Function0<Unit> function0) {
        this.onClickListener = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CategoryFilterViewV2(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CategoryFilterViewV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
