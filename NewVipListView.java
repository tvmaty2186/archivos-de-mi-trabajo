package com.newleaf.app.android.victor.player.newunlock;

import android.animation.ObjectAnimator;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.base.multitype.ItemViewBinder;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tapjoy.TJAdUnitConstants;
import defpackage.d57;
import defpackage.ds5;
import defpackage.e57;
import defpackage.goa;
import defpackage.i57;
import defpackage.j57;
import defpackage.jg5;
import defpackage.lt8;
import defpackage.ob;
import defpackage.qr5;
import defpackage.rl9;
import defpackage.sq4;
import defpackage.u8b;
import defpackage.uhb;
import defpackage.xxa;
import defpackage.xz8;
import defpackage.ya;
import defpackage.yt9;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u00012B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010!\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\"\u0010%\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010\u0010R\"\u0010)\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0014\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\"\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\f\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010\u0010R\u0016\u00101\u001a\u0004\u0018\u00010.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/NewVipListView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "c", "I", "getItemWidth", "()I", "setItemWidth", "(I)V", "itemWidth", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "sceneName", "e", "getPageName", "setPageName", "pageName", "f", "getLocation", "setLocation", RequestParameters.SUBRESOURCE_LOCATION, "g", "getPayMode", "setPayMode", "payMode", "h", "getOrderSrc", "setOrderSrc", "orderSrc", "l", "getOrientation", "setOrientation", TJAdUnitConstants.String.ORIENTATION, "Lds5;", "getMLifecycleOwner", "()Lds5;", "mLifecycleOwner", "f57", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewVipListView extends RecyclerView implements LifecycleEventObserver {
    public static final /* synthetic */ int q = 0;
    public final ObservableArrayList a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int itemWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String sceneName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String pageName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String location;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int payMode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public String orderSrc;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2218i;
    public final String j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int orientation;
    public final ArrayList m;
    public boolean n;
    public final SparseArray o;
    public yt9 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewVipListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new ObservableArrayList();
        this.itemWidth = z69.a(160.0f);
        this.sceneName = "";
        this.pageName = "";
        this.location = "";
        this.orderSrc = "";
        this.f2218i = "-F_P-";
        this.j = "-S_P-";
        this.k = "-rateN-";
        this.orientation = 1;
        this.m = new ArrayList();
        this.n = true;
        this.o = new SparseArray();
    }

    public static final void d(NewVipListView newVipListView, jg5 jg5Var, sq4 sq4Var) {
        jg5Var.u.setBackground(sq4Var.B());
        jg5Var.s.setBackground(sq4Var.i());
        jg5Var.z.setTextColor(sq4Var.k());
        jg5Var.B.setTextColor(sq4Var.k());
        jg5Var.A.setTextColor(sq4Var.r());
        jg5Var.x.setTextColor(sq4Var.r());
    }

    public static void f(NewVipListView newVipListView) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        VipSkuDetail vipSkuDetail;
        ObservableArrayList observableArrayList = newVipListView.a;
        ArrayList arrayList = newVipListView.m;
        if (!Intrinsics.b(newVipListView.pageName, "novel_reader") || newVipListView.n) {
            ArrayList arrayList2 = new ArrayList();
            v layoutManager = newVipListView.getLayoutManager();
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
            c.x0(lt8.a, newVipListView.sceneName, newVipListView.pageName, arrayList2, newVipListView.location, Integer.valueOf(newVipListView.payMode), newVipListView.orderSrc, 128);
        }
    }

    private final ds5 getMLifecycleOwner() {
        ds5 ds5VarD = xz8.D(this);
        if (ds5VarD == null) {
            Context context = getContext();
            ds5VarD = null;
            ComponentCallbacks2 componentCallbacks2B = context != null ? com.newleaf.app.android.victor.common.a.b(context) : null;
            if (componentCallbacks2B instanceof ds5) {
                return (ds5) componentCallbacks2B;
            }
        }
        return ds5VarD;
    }

    public final void e() {
        UserInfo userInfoB = xxa.a.B();
        ItemViewBinder uhbVar = userInfoB != null ? userInfoB.getVip_list_new_ui_switch() : false ? new uhb(getMLifecycleOwner(), Integer.valueOf(this.orientation), new ya(this, 21), new e57(this, 0), this.b) : new i57(this, getMLifecycleOwner());
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.a);
        observableListMultiTypeAdapter.register(VipSkuDetail.class, uhbVar);
        setItemAnimator(null);
        setAdapter(observableListMultiTypeAdapter);
        setLayoutManager(new LinearLayoutManager(getContext(), this.orientation, false));
        if (this.orientation == 1) {
            addItemDecoration(new rl9(0, 0, goa.e(8.0f), true));
        } else {
            Context context = getContext();
            context.getClass();
            if (u8b.p(context)) {
                addItemDecoration(new rl9(goa.e(8.0f), 0, 0, true));
            } else {
                addItemDecoration(new rl9(0, goa.e(8.0f), 0, true));
            }
        }
        addOnScrollListener(new ob(this, 19));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(int i2, View view) {
        goa.i(view);
        int i3 = 0;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, (goa.e(236.0f) + i2) * 2);
        objectAnimatorOfFloat.setDuration(3000L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatCount(2);
        objectAnimatorOfFloat.addListener(new j57(0, view));
        int iHashCode = view.hashCode();
        SparseArray sparseArray = this.o;
        sparseArray.put(iHashCode, objectAnimatorOfFloat);
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = this.a;
        int size = observableArrayList.size();
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            if (((VipSkuDetail) t).getVipCategory() != 2) {
                arrayList.add(t);
            }
        }
        if (sparseArray.size() == arrayList.size()) {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            this.p = com.newleaf.app.android.victor.util.c.c(null, null, null, new NewVipListView$shimmerAnimate$2(this, null));
        }
    }

    public final int getItemWidth() {
        return this.itemWidth;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getOrderSrc() {
        return this.orderSrc;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    public final int getPayMode() {
        return this.payMode;
    }

    @NotNull
    public final String getSceneName() {
        return this.sceneName;
    }

    public final void h(List list, String str, String str2, String str3, int i2, String str4, boolean z, Function1 function1) {
        Object next;
        qr5 lifecycle;
        list.getClass();
        str3.getClass();
        str4.getClass();
        this.sceneName = str;
        this.pageName = str2;
        this.location = str3;
        this.payMode = i2;
        this.orderSrc = str4;
        this.n = z;
        List list2 = list;
        if (list2.isEmpty()) {
            setVisibility(8);
            return;
        }
        ds5 mLifecycleOwner = getMLifecycleOwner();
        if (mLifecycleOwner != null && (lifecycle = mLifecycleOwner.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        this.b = function1;
        setVisibility(0);
        Iterator it = list.iterator();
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
        this.a.setNewData(list2);
        if (getAdapter() == null) {
            e();
        }
        if (z) {
            post(new d57(this, 0));
        }
    }

    public final void i() {
        yt9 yt9Var = this.p;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        SparseArray sparseArray = this.o;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            sparseArray.keyAt(i2);
            ObjectAnimator objectAnimator = (ObjectAnimator) sparseArray.valueAt(i2);
            objectAnimator.cancel();
            Object target = objectAnimator.getTarget();
            View view = target instanceof View ? (View) target : null;
            if (view != null) {
                view.setVisibility(8);
                view.setTranslationX(0.0f);
            }
        }
        sparseArray.clear();
    }

    public final void j(List list, boolean z, Function1 function1) {
        Object next;
        list.getClass();
        this.n = z;
        List list2 = list;
        if (list2.isEmpty()) {
            setVisibility(8);
            return;
        }
        this.b = function1;
        setVisibility(0);
        Iterator it = list.iterator();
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
        this.a.setNewData(list2);
        if (getAdapter() == null) {
            e();
        }
        if (z) {
            post(new d57(this, 1));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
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

    public final void setItemWidth(int i2) {
        this.itemWidth = i2;
    }

    public final void setLocation(@NotNull String str) {
        str.getClass();
        this.location = str;
    }

    public final void setOrderSrc(@NotNull String str) {
        str.getClass();
        this.orderSrc = str;
    }

    public final void setOrientation(int i2) {
        this.orientation = i2;
    }

    public final void setPageName(@NotNull String str) {
        str.getClass();
        this.pageName = str;
    }

    public final void setPayMode(int i2) {
        this.payMode = i2;
    }

    public final void setSceneName(@NotNull String str) {
        str.getClass();
        this.sceneName = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewVipListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewVipListView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ NewVipListView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
