package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.cd1;
import defpackage.df4;
import defpackage.goa;
import defpackage.ib;
import defpackage.iq4;
import defpackage.ji1;
import defpackage.ql9;
import defpackage.qy3;
import defpackage.s2b;
import defpackage.wk4;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R0\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/newleaf/app/android/victor/view/HorizontalScrollTabView;", "Lcom/newleaf/app/android/victor/view/RecyclerViewAtViewPager2;", "Ldf4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isRightFading", "", "setRightFadingEdge", "(Z)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "setCurrentItem", "(I)V", "", "Liq4;", "list", "setData", "(Ljava/util/List;)V", "", "getLeftFadingEdgeStrength", "()F", "getRightFadingEdgeStrength", "Lql9;", "f", "Lkotlin/Lazy;", "getMItemDecoration", "()Lql9;", "mItemDecoration", "Landroidx/recyclerview/widget/LinearLayoutManager;", "h", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager", "Lkotlin/Function1;", "i", "Lkotlin/jvm/functions/Function1;", "getSelectAction", "()Lkotlin/jvm/functions/Function1;", "setSelectAction", "(Lkotlin/jvm/functions/Function1;)V", "selectAction", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HorizontalScrollTabView extends RecyclerViewAtViewPager2 implements df4 {
    public static final /* synthetic */ int j = 0;
    public final ObservableArrayList e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy mItemDecoration;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Lazy mLayoutManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public Function1 selectAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollTabView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.e = new ObservableArrayList();
        this.mItemDecoration = kotlin.a.b(new qy3(23));
        this.mLayoutManager = kotlin.a.b(new ib(context, 5));
        setClipChildren(false);
        setItemAnimator(null);
        setNestedScrollingEnabled(false);
        setLayoutManager(getMLayoutManager());
        addItemDecoration(getMItemDecoration());
    }

    public static final void d(HorizontalScrollTabView horizontalScrollTabView, ImageView imageView, iq4 iq4Var) {
        String itemName;
        String itemPicture;
        if (iq4Var.isDisplayRedPoint()) {
            Lazy lazy = s2b.a;
            if (!Intrinsics.b(s2b.f(), iq4Var.getDisplayRedPointTabMark()) && (((itemName = iq4Var.getItemName()) != null && itemName.length() > 0) || ((itemPicture = iq4Var.getItemPicture()) != null && itemPicture.length() > 0))) {
                goa.s(imageView);
                return;
            }
        }
        goa.i(imageView);
    }

    private final ql9 getMItemDecoration() {
        return (ql9) this.mItemDecoration.getValue();
    }

    private final LinearLayoutManager getMLayoutManager() {
        return (LinearLayoutManager) this.mLayoutManager.getValue();
    }

    @Override // defpackage.df4
    public final void b(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        ObservableArrayList observableArrayList = this.e;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            iq4 iq4Var = (iq4) t;
            if (Intrinsics.b(iq4Var.getDisplayRedPointTabMark(), str)) {
                iq4Var.setDisplayRedPoint(false);
                q adapter = getAdapter();
                if (adapter != null) {
                    adapter.notifyItemChanged(i2, Boolean.TRUE);
                }
            }
            i2 = i4;
        }
    }

    @Override // defpackage.df4
    public final void c() {
        ObservableArrayList observableArrayList = this.e;
        try {
            if (observableArrayList.isEmpty()) {
                return;
            }
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                ((iq4) t).setItemSelect(false);
            }
            q adapter = getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeChanged(0, observableArrayList.size(), Boolean.TRUE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (this.g && ji1.x()) {
            return super.getLeftFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        if (!this.g || ji1.x()) {
            return 0.0f;
        }
        return super.getRightFadingEdgeStrength();
    }

    @Nullable
    public Function1<Integer, Unit> getSelectAction() {
        return this.selectAction;
    }

    @Override // defpackage.df4
    public void setCurrentItem(int index) {
        Object obj;
        ObservableArrayList observableArrayList = this.e;
        int size = observableArrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            } else {
                obj = observableArrayList.get(i2);
                i2++;
            }
        } while (!((iq4) obj).getIsItemSelect());
        iq4 iq4Var = (iq4) obj;
        if (iq4Var != null) {
            iq4Var.setItemSelect(false);
        }
        iq4 iq4Var2 = (iq4) CollectionsKt.R(index, observableArrayList);
        if (iq4Var2 != null) {
            iq4Var2.setItemSelect(true);
        }
        q adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, observableArrayList.size());
        }
        scrollToPosition(index);
    }

    @Override // defpackage.df4
    public void setData(@NotNull List<? extends iq4> list) {
        list.getClass();
        v layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPosition(0);
        }
        ObservableArrayList observableArrayList = this.e;
        observableArrayList.setNewData(list);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
        observableListMultiTypeAdapter.register(iq4.class, (ItemViewDelegate) new wk4(this, observableListMultiTypeAdapter));
        setAdapter(observableListMultiTypeAdapter);
    }

    @Override // defpackage.df4
    public void setRightFadingEdge(boolean isRightFading) {
        this.g = isRightFading;
    }

    @Override // defpackage.df4
    public void setSelectAction(@Nullable Function1<? super Integer, Unit> function1) {
        this.selectAction = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollTabView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollTabView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ HorizontalScrollTabView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
