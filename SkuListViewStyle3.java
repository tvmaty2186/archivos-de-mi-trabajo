package com.newleaf.app.android.victor.player.newunlock;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;
import defpackage.ds5;
import defpackage.goa;
import defpackage.mq5;
import defpackage.rl9;
import defpackage.tm9;
import defpackage.xm9;
import defpackage.xz8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/SkuListViewStyle3;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lds5;", "getLifecycleOwner", "()Lds5;", "lifecycleOwner", "xm9", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SkuListViewStyle3 extends RecyclerView {
    public final ObservableArrayList a;
    public Function0 b;
    public Function1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkuListViewStyle3(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.a = observableArrayList;
        setItemAnimator(null);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        addItemDecoration(new rl9(0, 0, goa.e(8.0f), true));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
        observableListMultiTypeAdapter.register(SkuDetail.class, (ItemViewDelegate) new xm9(this));
        setAdapter(observableListMultiTypeAdapter);
    }

    public static final void d(SkuListViewStyle3 skuListViewStyle3, SkuDetail skuDetail, CountDownText countDownText, AppCompatTextView appCompatTextView, View view, ConstraintLayout constraintLayout) {
        constraintLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
        SkuDetail skuDetailC = tm9.c(skuDetail);
        int count_down = skuDetailC != null ? skuDetailC.getCount_down() : skuDetail.getCount_down();
        String mark = skuDetail.getMark();
        boolean z = mark == null || mark.length() == 0;
        boolean z2 = count_down > 0;
        constraintLayout.setVisibility((!z || z2) ? 0 : 8);
        if (constraintLayout.getVisibility() != 0) {
            goa.i(appCompatTextView);
            goa.i(countDownText);
            goa.i(view);
            return;
        }
        skuDetail.setCount_down(count_down);
        appCompatTextView.setVisibility(!z ? 0 : 8);
        if (!z) {
            appCompatTextView.setText(skuDetail.getMark());
        }
        countDownText.setVisibility(z2 ? 0 : 8);
        if (z2) {
            countDownText.setText(mq5.f(count_down));
            ds5 lifecycleOwner = skuListViewStyle3.getLifecycleOwner();
            if (lifecycleOwner != null) {
                countDownText.setDownOverAction(skuListViewStyle3.b);
                CountDownText.h(countDownText, lifecycleOwner, count_down);
            }
        }
        view.setVisibility((!z2 || z) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ds5 getLifecycleOwner() {
        return xz8.D(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SkuListViewStyle3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SkuListViewStyle3(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SkuListViewStyle3(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
