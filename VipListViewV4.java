package com.newleaf.app.android.victor.vip.v2;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.base.multitype.ItemViewBinder;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.ds5;
import defpackage.goa;
import defpackage.hg5;
import defpackage.lt8;
import defpackage.pr9;
import defpackage.qo8;
import defpackage.qr5;
import defpackage.rl9;
import defpackage.rz9;
import defpackage.u8b;
import defpackage.wgb;
import defpackage.xz8;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00012\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\"\u0010\"\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\"\u0010)\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0015\u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010\u0019R\"\u00101\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&\"\u0004\b0\u0010(R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u0010;\u001a\u0004\u0018\u0001088BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/newleaf/app/android/victor/vip/v2/VipListViewV4;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "getSelectedVipItem", "()Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "setSelectedVipItem", "(Lcom/newleaf/app/android/victor/bean/VipSkuDetail;)V", "selectedVipItem", "", "e", "Ljava/lang/String;", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "sceneName", "f", "getPageName", "setPageName", "pageName", "g", "getLocation", "setLocation", RequestParameters.SUBRESOURCE_LOCATION, "h", "I", "getPayMode", "()I", "setPayMode", "(I)V", "payMode", "i", "getOrderSrc", "setOrderSrc", "orderSrc", "j", "getScene", "setScene", "scene", "wgb", "m", "Lkotlin/Lazy;", "getVipCardHolder", "()Lwgb;", "vipCardHolder", "Lds5;", "getMLifecycleOwner", "()Lds5;", "mLifecycleOwner", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipListViewV4 extends RecyclerView implements LifecycleEventObserver {
    public final ObservableArrayList a;
    public final ArrayList b;
    public Function1 c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public VipSkuDetail selectedVipItem;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String sceneName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String pageName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String location;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int payMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public String orderSrc;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int scene;
    public final ArrayList k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy vipCardHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipListViewV4(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new ObservableArrayList();
        this.b = new ArrayList();
        this.sceneName = "";
        this.pageName = "";
        this.location = "";
        this.orderSrc = "";
        this.k = new ArrayList();
        this.vipCardHolder = kotlin.a.b(new pr9(this, 19));
    }

    public static wgb d(VipListViewV4 vipListViewV4) {
        return new wgb(vipListViewV4, vipListViewV4.getMLifecycleOwner());
    }

    public static final void e(VipListViewV4 vipListViewV4, hg5 hg5Var) {
        int i2;
        float fI;
        float f;
        ObservableArrayList observableArrayList = vipListViewV4.a;
        int size = observableArrayList.size();
        if (size != 1) {
            int i3 = vipListViewV4.scene;
            if (size != 2) {
                if (i3 == 0) {
                    fI = (z69.i() - goa.e(32.0f)) - goa.e(16.0f);
                    f = 2.2f;
                } else {
                    fI = (z69.i() - goa.e(64.0f)) - goa.e(16.0f);
                    f = 2.07f;
                }
                i2 = (int) (fI / f);
            } else {
                i2 = i3 == 0 ? ((z69.i() - goa.e(32.0f)) - goa.e(8.0f)) / 2 : ((z69.i() - goa.e(64.0f)) - goa.e(8.0f)) / 2;
            }
        } else {
            i2 = z69.i() - (vipListViewV4.scene == 0 ? goa.e(32.0f) : goa.e(64.0f));
        }
        ConstraintLayout constraintLayout = hg5Var.q;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.width = i2;
        constraintLayout.setLayoutParams(layoutParams);
        ImageView imageView = hg5Var.r;
        imageView.getClass();
        imageView.setVisibility(observableArrayList.size() == 1 ? 0 : 8);
    }

    public static void g(VipListViewV4 vipListViewV4) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        VipSkuDetail vipSkuDetail;
        ObservableArrayList observableArrayList = vipListViewV4.a;
        ArrayList arrayList = vipListViewV4.k;
        ArrayList arrayList2 = new ArrayList();
        v layoutManager = vipListViewV4.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            while (true) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null) {
                    Rect rect = new Rect();
                    viewFindViewByPosition.getLocalVisibleRect(rect);
                    if (rect.width() >= viewFindViewByPosition.getWidth() / 2 && !arrayList.contains(Integer.valueOf(iFindFirstVisibleItemPosition)) && (vipSkuDetail = (VipSkuDetail) CollectionsKt.R(iFindFirstVisibleItemPosition, observableArrayList)) != null) {
                        arrayList.add(Integer.valueOf(iFindFirstVisibleItemPosition));
                        String report = vipSkuDetail.getReport();
                        if (report != null) {
                            arrayList2.add(report);
                        }
                    }
                }
                if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                    break;
                } else {
                    iFindFirstVisibleItemPosition++;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        c.x0(lt8.a, vipListViewV4.sceneName, vipListViewV4.pageName, arrayList2, vipListViewV4.location, Integer.valueOf(vipListViewV4.payMode), vipListViewV4.orderSrc, 128);
    }

    private final ds5 getMLifecycleOwner() {
        ds5 ds5VarD = xz8.D(this);
        if (ds5VarD != null) {
            return ds5VarD;
        }
        Context context = getContext();
        context.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
        if (activityB instanceof AppCompatActivity) {
            return (AppCompatActivity) activityB;
        }
        return null;
    }

    private final wgb getVipCardHolder() {
        return (wgb) this.vipCardHolder.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        ObservableArrayList observableArrayList = this.a;
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            ((VipSkuDetail) t).set_select(0);
        }
        this.selectedVipItem = null;
        q adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, observableArrayList.size());
        }
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getOrderSrc() {
        return this.orderSrc;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    public final int getPayMode() {
        return this.payMode;
    }

    public final int getScene() {
        return this.scene;
    }

    @NotNull
    public final String getSceneName() {
        return this.sceneName;
    }

    @Nullable
    public final VipSkuDetail getSelectedVipItem() {
        return this.selectedVipItem;
    }

    public final void h(List list, String str, int i2, Function1 function1) {
        Object next;
        Object next2;
        Function1 function2;
        qr5 lifecycle;
        qr5 lifecycle2;
        list.getClass();
        str.getClass();
        this.scene = i2;
        this.sceneName = "main_scene";
        this.pageName = "my_vip";
        this.location = str;
        int i3 = -1;
        this.payMode = -1;
        this.orderSrc = "my_vip";
        this.l = true;
        List list2 = list;
        if (list2.isEmpty()) {
            setVisibility(8);
            return;
        }
        ds5 mLifecycleOwner = getMLifecycleOwner();
        if (mLifecycleOwner != null && (lifecycle2 = mLifecycleOwner.getLifecycle()) != null) {
            lifecycle2.c(this);
        }
        ds5 mLifecycleOwner2 = getMLifecycleOwner();
        if (mLifecycleOwner2 != null && (lifecycle = mLifecycleOwner2.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        List list3 = list;
        Iterator it = list3.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((VipSkuDetail) next).isLimitDiscount());
        VipSkuDetail vipSkuDetail = (VipSkuDetail) next;
        if (vipSkuDetail != null) {
            long count_down = ((long) vipSkuDetail.getCount_down()) - (vipSkuDetail.getCountDownUpdateTime() > 0 ? (System.currentTimeMillis() - vipSkuDetail.getCountDownUpdateTime()) / 1000 : 0L);
            p.a.A((int) (count_down >= 0 ? count_down : 0L));
        }
        this.c = function1;
        Iterator it2 = list3.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((VipSkuDetail) next2).getIs_select() != 1);
        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) next2;
        this.selectedVipItem = vipSkuDetail2;
        if (vipSkuDetail2 != null && (function2 = this.c) != null) {
            function2.invoke(vipSkuDetail2);
        }
        setVisibility(0);
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list2);
        ObservableArrayList observableArrayList = this.a;
        observableArrayList.setNewData(list2);
        if (getAdapter() == null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
            observableListMultiTypeAdapter.register(VipSkuDetail.class, (ItemViewBinder) getVipCardHolder());
            setItemAnimator(null);
            setAdapter(observableListMultiTypeAdapter);
            setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            Context context = getContext();
            context.getClass();
            if (u8b.p(context)) {
                addItemDecoration(new rl9(goa.e(8.0f), 0, 0, true));
            } else {
                addItemDecoration(new rl9(0, goa.e(8.0f), 0, true));
            }
            addOnScrollListener(new qo8(this, 10));
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((VipSkuDetail) list.get(i4)).getIs_select() == 1) {
                i3 = i4;
                break;
            }
        }
        if (i3 >= 0) {
            scrollToPosition(i3);
        }
        post(new rz9(this, 27));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        try {
            if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                ds5Var.getLifecycle().c(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setLocation(@NotNull String str) {
        str.getClass();
        this.location = str;
    }

    public final void setOrderSrc(@NotNull String str) {
        str.getClass();
        this.orderSrc = str;
    }

    public final void setPageName(@NotNull String str) {
        str.getClass();
        this.pageName = str;
    }

    public final void setPayMode(int i2) {
        this.payMode = i2;
    }

    public final void setScene(int i2) {
        this.scene = i2;
    }

    public final void setSceneName(@NotNull String str) {
        str.getClass();
        this.sceneName = str;
    }

    public final void setSelectedVipItem(@Nullable VipSkuDetail vipSkuDetail) {
        this.selectedVipItem = vipSkuDetail;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipListViewV4(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipListViewV4(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VipListViewV4(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
