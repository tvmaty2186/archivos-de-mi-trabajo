package com.newleaf.app.android.victor.player.newunlock;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.multitype.ItemViewBinder;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ds5;
import defpackage.goa;
import defpackage.lt8;
import defpackage.on7;
import defpackage.qo8;
import defpackage.qr5;
import defpackage.rl9;
import defpackage.tgb;
import defpackage.u8b;
import defpackage.ugb;
import defpackage.vgb;
import defpackage.xz8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001:B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00101\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R\"\u00105\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u0010 R\u0016\u00109\u001a\u0004\u0018\u0001068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/VipListViewV3;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "f", "Ljava/lang/String;", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "sceneName", "g", "getPageName", "setPageName", "pageName", "h", "getLocation", "setLocation", RequestParameters.SUBRESOURCE_LOCATION, "i", "I", "getPayMode", "()I", "setPayMode", "(I)V", "payMode", "j", "getOrderSrc", "setOrderSrc", "orderSrc", "", CampaignEx.JSON_KEY_AD_K, "Z", "getVipFolding", "()Z", "setVipFolding", "(Z)V", "vipFolding", "l", "getVipFoldingMax", "setVipFoldingMax", "vipFoldingMax", "p", "getOrientation", "setOrientation", TJAdUnitConstants.String.ORIENTATION, "Lds5;", "getMLifecycleOwner", "()Lds5;", "mLifecycleOwner", "ugb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipListViewV3 extends RecyclerView implements LifecycleEventObserver {
    public final ObservableArrayList a;
    public final ArrayList b;
    public Function1 c;
    public Function0 d;
    public Function0 e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String sceneName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String pageName;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public String location;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int payMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String orderSrc;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean vipFolding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int vipFoldingMax;
    public boolean m;
    public final ArrayList n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int orientation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipListViewV3(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new ObservableArrayList();
        this.b = new ArrayList();
        this.sceneName = "";
        this.pageName = "";
        this.location = "";
        this.orderSrc = "";
        this.vipFoldingMax = 2;
        this.n = new ArrayList();
        this.orientation = 1;
    }

    public static void f(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
            if (vipSkuDetail.getGestureDaily() <= 0 || z) {
                vipSkuDetail.setGestureDaily(0);
            } else {
                z = true;
            }
        }
    }

    public static void g(VipListViewV3 vipListViewV3) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        Object objR;
        String report;
        ObservableArrayList observableArrayList = vipListViewV3.a;
        ArrayList arrayList = vipListViewV3.n;
        ArrayList arrayList2 = new ArrayList();
        v layoutManager = vipListViewV3.getLayoutManager();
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
        c cVar = lt8.a;
        String str = vipListViewV3.sceneName;
        String str2 = vipListViewV3.pageName;
        String str3 = vipListViewV3.location;
        Integer numValueOf = Integer.valueOf(vipListViewV3.payMode);
        String str4 = vipListViewV3.orderSrc;
        cVar.w0(str, str2, arrayList2, str3, numValueOf, str4, Intrinsics.b(str4, "chap_fast_pay_v2") ? 2 : -1);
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

    public final ArrayList d(int i2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        if (!z2) {
            arrayList.addAll(arrayList2);
            return arrayList;
        }
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add((VipSkuDetail) arrayList2.get(i3));
            if (z && i3 >= i2 - 1) {
                break;
            }
        }
        if (arrayList2.size() > i2) {
            ugb ugbVar = new ugb();
            ugbVar.a = z;
            arrayList.add(ugbVar);
        }
        return arrayList;
    }

    public final void e() {
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.a);
        observableListMultiTypeAdapter.register(VipSkuDetail.class, (ItemViewBinder) new on7(getMLifecycleOwner(), !Intrinsics.b(this.pageName, "my_vip"), this.orientation, this.m, this.c));
        observableListMultiTypeAdapter.register(ugb.class, (ItemViewBinder) new vgb(this, getMLifecycleOwner()));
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
        addOnScrollListener(new qo8(this, 9));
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

    public final boolean getVipFolding() {
        return this.vipFolding;
    }

    public final int getVipFoldingMax() {
        return this.vipFoldingMax;
    }

    public final void h(List list, String str, String str2, String str3, int i2, String str4, boolean z, int i3, Function0 function0, Function0 function1, Function1 function2) {
        Object obj;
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
        this.o = z;
        this.vipFolding = i3 != 0;
        this.vipFoldingMax = i3;
        this.e = function1;
        this.d = function0;
        List list2 = list;
        if (list2.isEmpty()) {
            setVisibility(8);
            return;
        }
        ds5 mLifecycleOwner = getMLifecycleOwner();
        if (mLifecycleOwner != null && (lifecycle = mLifecycleOwner.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        this.c = function2;
        setVisibility(0);
        this.m = false;
        List list3 = list;
        Iterator it = list3.iterator();
        do {
            obj = null;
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
        for (Object obj2 : list3) {
            String vipSubtitle = ((VipSkuDetail) obj2).getVipSubtitle();
            if (vipSubtitle != null && vipSubtitle.length() != 0) {
                obj = obj2;
                break;
            }
        }
        if (((VipSkuDetail) obj) != null) {
            this.m = true;
        }
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list2);
        f(arrayList);
        this.a.setNewData(d(i3, true, this.vipFolding));
        if (getAdapter() == null) {
            e();
        }
        if (z) {
            post(new tgb(this, 0));
        }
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

    public final void setVipFolding(boolean z) {
        this.vipFolding = z;
    }

    public final void setVipFoldingMax(int i2) {
        this.vipFoldingMax = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipListViewV3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipListViewV3(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VipListViewV3(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
