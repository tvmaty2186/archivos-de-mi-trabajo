package com.newleaf.app.android.victor.player.newunlock;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.view.CountDownText;
import defpackage.ds5;
import defpackage.goa;
import defpackage.l7a;
import defpackage.lb0;
import defpackage.mq5;
import defpackage.rl9;
import defpackage.xm9;
import defpackage.xz8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/VipListViewStyle3;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lds5;", "getLifecycleOwner", "()Lds5;", "lifecycleOwner", "xm9", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipListViewStyle3 extends RecyclerView {
    public static final /* synthetic */ int c = 0;
    public final ObservableArrayList a;
    public Function1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipListViewStyle3(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.a = observableArrayList;
        setItemAnimator(null);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        addItemDecoration(new rl9(0, 0, goa.e(8.0f), true));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
        observableListMultiTypeAdapter.register(VipSkuDetail.class, (ItemViewDelegate) new xm9(this));
        setAdapter(observableListMultiTypeAdapter);
    }

    public static final void d(VipListViewStyle3 vipListViewStyle3, VipSkuDetail vipSkuDetail, boolean z, CountDownText countDownText, TextView textView, View view, LinearLayout linearLayout) {
        String mark;
        if (!z) {
            goa.i(countDownText);
            String mark2 = vipSkuDetail.getMark();
            if (mark2 == null || mark2.length() <= 0) {
                goa.i(linearLayout);
                return;
            }
            goa.s(linearLayout);
            linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
            goa.s(textView);
            goa.i(view);
            textView.setText(vipSkuDetail.getMark());
            return;
        }
        if (vipSkuDetail.getCount_down() <= 0 && ((mark = vipSkuDetail.getMark()) == null || mark.length() <= 0)) {
            goa.i(linearLayout);
            return;
        }
        goa.s(linearLayout);
        linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
        if (vipSkuDetail.getCount_down() > 0) {
            goa.s(countDownText);
            if (vipSkuDetail.getDiscountScene() == 1) {
                p pVar = p.a;
                String strF = mq5.f(pVar.i());
                lb0.L(countDownText, strF);
                countDownText.setText(strF);
                ds5 lifecycleOwner = vipListViewStyle3.getLifecycleOwner();
                if (lifecycleOwner != null) {
                    pVar.b(countDownText.hashCode(), lifecycleOwner, new l7a(countDownText, 18));
                }
            } else {
                int realCountDown = vipSkuDetail.getRealCountDown();
                countDownText.setText(mq5.f(realCountDown));
                ds5 lifecycleOwner2 = vipListViewStyle3.getLifecycleOwner();
                if (lifecycleOwner2 != null) {
                    CountDownText.h(countDownText, lifecycleOwner2, realCountDown);
                }
            }
        } else {
            goa.i(countDownText);
        }
        String mark3 = vipSkuDetail.getMark();
        if (mark3 == null || mark3.length() <= 0 || !StringsKt.M(vipSkuDetail.getMark(), "-rateN-", false)) {
            goa.i(view);
            goa.i(textView);
            return;
        }
        Integer numValueOf = Integer.valueOf(vipSkuDetail.getRealRate());
        try {
            String mark4 = vipSkuDetail.getMark();
            String strValueOf = String.valueOf(numValueOf.intValue());
            if (strValueOf == null) {
                strValueOf = "";
            }
            textView.setText(d.u(mark4, "-rateN-", strValueOf, false));
            textView.setVisibility(0);
            if (vipSkuDetail.getCount_down() > 0) {
                goa.s(view);
            } else {
                goa.i(view);
            }
        } catch (Exception unused) {
            goa.i(view);
            goa.i(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ds5 getLifecycleOwner() {
        return xz8.D(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipListViewStyle3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipListViewStyle3(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VipListViewStyle3(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
