package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.cd1;
import defpackage.df4;
import defpackage.iq4;
import defpackage.ji1;
import defpackage.nu4;
import defpackage.pt2;
import defpackage.ql9;
import defpackage.s2b;
import defpackage.w34;
import defpackage.z69;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001aR0\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/view/HallSecondChannelTabViewV2;", "Lcom/newleaf/app/android/victor/view/RecyclerViewAtViewPager2;", "Ldf4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isRightFading", "", "setRightFadingEdge", "(Z)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "setCurrentItem", "(I)V", "", "Liq4;", "list", "setData", "(Ljava/util/List;)V", "", "getLeftFadingEdgeStrength", "()F", "getRightFadingEdgeStrength", "Lkotlin/Function1;", "g", "Lkotlin/jvm/functions/Function1;", "getSelectAction", "()Lkotlin/jvm/functions/Function1;", "setSelectAction", "(Lkotlin/jvm/functions/Function1;)V", "selectAction", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HallSecondChannelTabViewV2 extends RecyclerViewAtViewPager2 implements df4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f2368h = 0;
    public final ObservableArrayList e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Function1 selectAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallSecondChannelTabViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.e = new ObservableArrayList();
        setClipChildren(false);
        setItemAnimator(null);
        setNestedScrollingEnabled(false);
        setLayoutManager(new LinearLayoutManager(context, 0, false));
        addItemDecoration(new ql9(0, 0, z69.a(8.0f), 0, z69.a(16.0f), z69.a(16.0f), null, 75));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    public static void d(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, iq4 iq4Var) {
        int i2;
        String itemName;
        String itemPicture;
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_tab);
        textView.setTextColor(ji1.g(iq4Var.getIsItemSelect() ? R.color.rs_texticon_default_primary : R.color.rs_texticon_default_secondary));
        if (iq4Var.getIsItemSelect()) {
            w34.O(textView);
        } else {
            w34.P(textView, null);
        }
        textView.setBackgroundResource(iq4Var.getIsItemSelect() ? R.drawable.bg_rs_fills_default_fill_3_stroke_line_3_corner49 : R.drawable.bg_rs_line_default_line_3_stroke_corner49);
        ImageView imageView = (ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_tab);
        nu4.c(imageView, iq4Var.getIsItemSelect() ? null : ColorStateList.valueOf(ji1.g(R.color.rs_texticon_default_tertiary)));
        imageView.setBackground(null);
        ImageView imageView2 = (ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_red_point);
        if (iq4Var.isDisplayRedPoint()) {
            Lazy lazy = s2b.a;
            if (Intrinsics.b(s2b.f(), iq4Var.getDisplayRedPointTabMark()) || (((itemName = iq4Var.getItemName()) == null || itemName.length() == 0) && ((itemPicture = iq4Var.getItemPicture()) == null || itemPicture.length() == 0))) {
                i2 = 8;
            } else {
                i2 = 0;
            }
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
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
                    adapter.notifyItemChanged(i2, "hall_second_tab_v2_state");
                    return;
                }
                return;
            }
            i2 = i4;
        }
    }

    @Override // defpackage.df4
    public final void c() {
        ObservableArrayList observableArrayList = this.e;
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            ((iq4) t).setItemSelect(false);
        }
        q adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, observableArrayList.size(), "hall_second_tab_v2_state");
        }
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (this.f && ji1.x()) {
            return super.getLeftFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        if (!this.f || ji1.x()) {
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
            ((iq4) t).setItemSelect(i2 == index);
            i2 = i4;
        }
        q adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, observableArrayList.size(), "hall_second_tab_v2_state");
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
        observableListMultiTypeAdapter.register(iq4.class, (ItemViewDelegate) new pt2(this, observableListMultiTypeAdapter));
        setAdapter(observableListMultiTypeAdapter);
    }

    @Override // defpackage.df4
    public void setRightFadingEdge(boolean isRightFading) {
        this.f = isRightFading;
    }

    @Override // defpackage.df4
    public void setSelectAction(@Nullable Function1<? super Integer, Unit> function1) {
        this.selectAction = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HallSecondChannelTabViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HallSecondChannelTabViewV2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ HallSecondChannelTabViewV2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
