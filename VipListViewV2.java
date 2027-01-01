package com.newleaf.app.android.victor.player.newunlock;

import android.animation.ObjectAnimator;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.multitype.ItemViewBinder;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.ds5;
import defpackage.goa;
import defpackage.j57;
import defpackage.lt8;
import defpackage.ngb;
import defpackage.pr9;
import defpackage.qo8;
import defpackage.qpa;
import defpackage.qr5;
import defpackage.rgb;
import defpackage.rl9;
import defpackage.rz9;
import defpackage.sgb;
import defpackage.uhb;
import defpackage.xxa;
import defpackage.xz8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0002*+B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011R\u0016\u0010)\u001a\u0004\u0018\u00010&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/VipListViewV2;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "e", "Ljava/lang/String;", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "sceneName", "f", "getPageName", "setPageName", "pageName", "g", "getLocation", "setLocation", RequestParameters.SUBRESOURCE_LOCATION, "h", "I", "getPayMode", "()I", "setPayMode", "(I)V", "payMode", "i", "getOrderSrc", "setOrderSrc", "orderSrc", "Lds5;", "getMLifecycleOwner", "()Lds5;", "mLifecycleOwner", "ngb", "ogb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipListViewV2 extends RecyclerView implements LifecycleEventObserver {
    public static final /* synthetic */ int p = 0;
    public final ObservableArrayList a;
    public final ArrayList b;
    public Function1 c;
    public Function0 d;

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
    public final String j;
    public final String k;
    public final String l;
    public final ArrayList m;
    public boolean n;
    public ObjectAnimator o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipListViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new ObservableArrayList();
        this.b = new ArrayList();
        this.sceneName = "";
        this.pageName = "";
        this.location = "";
        this.orderSrc = "";
        this.j = "-F_P-";
        this.k = "-S_P-";
        this.l = "-rateN-";
        this.m = new ArrayList();
    }

    public static void e(VipListViewV2 vipListViewV2) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        Object objR;
        String report;
        ObservableArrayList observableArrayList = vipListViewV2.a;
        ArrayList arrayList = vipListViewV2.m;
        ArrayList arrayList2 = new ArrayList();
        v layoutManager = vipListViewV2.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            while (true) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null) {
                    Rect rect = new Rect();
                    viewFindViewByPosition.getLocalVisibleRect(rect);
                    if (rect.width() >= viewFindViewByPosition.getWidth() / 2 && !arrayList.contains(Integer.valueOf(iFindFirstVisibleItemPosition)) && (objR = CollectionsKt.R(iFindFirstVisibleItemPosition, observableArrayList)) != null) {
                        arrayList.add(Integer.valueOf(iFindFirstVisibleItemPosition));
                        if ((objR instanceof VipSkuDetail) && (report = ((VipSkuDetail) objR).getReport()) != null) {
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
        c.x0(lt8.a, vipListViewV2.sceneName, vipListViewV2.pageName, arrayList2, vipListViewV2.location, Integer.valueOf(vipListViewV2.payMode), vipListViewV2.orderSrc, 128);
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

    public final ArrayList d(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add((VipSkuDetail) arrayList2.get(i2));
            if (z && i2 >= 1) {
                break;
            }
        }
        if (arrayList2.size() > 2) {
            ngb ngbVar = new ngb();
            ngbVar.a = z;
            arrayList.add(ngbVar);
        }
        return arrayList;
    }

    public final void f(int i2, View view) {
        goa.s(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, (goa.e(236.0f) + i2) * 2);
        objectAnimatorOfFloat.setDuration(3000L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatCount(2);
        objectAnimatorOfFloat.addListener(new j57(4, view));
        objectAnimatorOfFloat.start();
        this.o = objectAnimatorOfFloat;
    }

    public final void g(List list, String str, String str2, String str3, int i2, String str4, boolean z, Function0 function0, Function1 function1) {
        Object next;
        qr5 lifecycle;
        list.getClass();
        str3.getClass();
        this.sceneName = str;
        this.pageName = str2;
        this.location = str3;
        this.payMode = i2;
        this.orderSrc = str4;
        this.n = z;
        this.d = function0;
        List list2 = list;
        int i3 = 8;
        if (list2.isEmpty()) {
            setVisibility(8);
            return;
        }
        ds5 mLifecycleOwner = getMLifecycleOwner();
        if (mLifecycleOwner != null && (lifecycle = mLifecycleOwner.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        this.c = function1;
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
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list2);
        ArrayList arrayListD = d(true);
        ObservableArrayList observableArrayList = this.a;
        observableArrayList.setNewData(arrayListD);
        if (getAdapter() == null) {
            UserInfo userInfoB = xxa.a.B();
            ItemViewBinder uhbVar = userInfoB != null ? userInfoB.getVip_list_new_ui_switch() : false ? new uhb(getMLifecycleOwner(), 1, new qpa(this, 4), new pr9(this, 18), this.c) : new rgb(this, getMLifecycleOwner());
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
            observableListMultiTypeAdapter.register(VipSkuDetail.class, uhbVar);
            observableListMultiTypeAdapter.register(ngb.class, (ItemViewBinder) new sgb(this, getMLifecycleOwner()));
            setItemAnimator(null);
            setAdapter(observableListMultiTypeAdapter);
            setLayoutManager(new LinearLayoutManager(getContext()));
            addItemDecoration(new rl9(0, 0, goa.e(8.0f), true));
            addOnScrollListener(new qo8(this, i3));
        }
        if (z) {
            post(new rz9(this, 26));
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

    @NotNull
    public final String getSceneName() {
        return this.sceneName;
    }

    public final void h() {
        ObjectAnimator objectAnimator = this.o;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.o = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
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

    public final void setSceneName(@NotNull String str) {
        str.getClass();
        this.sceneName = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipListViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipListViewV2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VipListViewV2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
