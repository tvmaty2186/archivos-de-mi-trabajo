package com.newleaf.app.android.victor.player.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.view.RecyclerViewAtBottomSheetBehavior;
import defpackage.a5;
import defpackage.gf7;
import defpackage.goa;
import defpackage.i11;
import defpackage.i6b;
import defpackage.ij6;
import defpackage.j11;
import defpackage.ji1;
import defpackage.js1;
import defpackage.nl9;
import defpackage.nn4;
import defpackage.qd0;
import defpackage.rl9;
import defpackage.u8b;
import defpackage.v10;
import defpackage.z69;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u0001\u000f\u0018\u00002\u00020\u0001:\u0001\u0014B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/CatalogView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Li6b;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getMBinding", "()Li6b;", "mBinding", "com/newleaf/app/android/victor/player/view/b", "i", "getOnScrollListener", "()Lcom/newleaf/app/android/victor/player/view/b;", "onScrollListener", "GroupName", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CatalogView extends LinearLayout {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mBinding;
    public String b;
    public int c;
    public final ObservableArrayList d;
    public final ObservableArrayList e;
    public final int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function2 f2241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final Lazy onScrollListener;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/CatalogView$GroupName;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "name", "", "begin", "", TtmlNode.END, "<init>", "(Ljava/lang/String;II)V", "getName", "()Ljava/lang/String;", "getBegin", "()I", "getEnd", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GroupName extends BaseBean {
        private final int begin;
        private final int end;

        @NotNull
        private final String name;

        public GroupName(@NotNull String str, int i2, int i3) {
            str.getClass();
            this.name = str;
            this.begin = i2;
            this.end = i3;
        }

        public static /* synthetic */ GroupName copy$default(GroupName groupName, String str, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = groupName.name;
            }
            if ((i4 & 2) != 0) {
                i2 = groupName.begin;
            }
            if ((i4 & 4) != 0) {
                i3 = groupName.end;
            }
            return groupName.copy(str, i2, i3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBegin() {
            return this.begin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        @NotNull
        public final GroupName copy(@NotNull String name, int begin, int end) {
            name.getClass();
            return new GroupName(name, begin, end);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupName)) {
                return false;
            }
            GroupName groupName = (GroupName) other;
            return Intrinsics.b(this.name, groupName.name) && this.begin == groupName.begin && this.end == groupName.end;
        }

        public final int getBegin() {
            return this.begin;
        }

        public final int getEnd() {
            return this.end;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return Integer.hashCode(this.end) + ij6.d(this.begin, this.name.hashCode() * 31, 31);
        }

        @NotNull
        public String toString() {
            String str = this.name;
            int i2 = this.begin;
            return js1.k(v10.l(i2, "GroupName(name=", str, ", begin=", ", end="), ")", this.end);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatalogView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        int i2 = 5;
        this.mBinding = kotlin.a.b(new a5(this, 5));
        this.b = "";
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.d = observableArrayList;
        ObservableArrayList observableArrayList2 = new ObservableArrayList();
        this.e = observableArrayList2;
        this.f = 1;
        this.onScrollListener = kotlin.a.b(new qd0(this, 11));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.orientation}, 0, 0);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 1) == 1 ? 1 : 0;
            this.f = i3;
            typedArrayObtainStyledAttributes.recycle();
            setOrientation(1);
            getMBinding().r.setItemAnimator(null);
            getMBinding().r.setLayoutManager(new LinearLayoutManager(context, 0, false));
            rl9 rl9Var = new rl9(0, 0, goa.e(24.0f), 0);
            u8b.b(rl9Var);
            getMBinding().r.addItemDecoration(rl9Var);
            RecyclerView recyclerView = getMBinding().r;
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList2);
            observableListMultiTypeAdapter.register(GroupName.class, (ItemViewDelegate) new a(this));
            recyclerView.setAdapter(observableListMultiTypeAdapter);
            getMBinding().q.setItemAnimator(null);
            if (i3 == 1) {
                getMBinding().r.setPadding(goa.e(16.0f), 0, goa.e(16.0f), 0);
                getMBinding().q.setPadding(0, 0, 0, goa.e(16.0f));
                RecyclerViewAtBottomSheetBehavior recyclerViewAtBottomSheetBehavior = getMBinding().q;
                if (context.getResources().getConfiguration().orientation == 2) {
                    i2 = 4;
                } else if (z69.c) {
                    i2 = 8;
                }
                recyclerViewAtBottomSheetBehavior.setLayoutManager(new GridLayoutManager(context, i2));
                getMBinding().q.addItemDecoration(new nl9(goa.e(6.0f), goa.e(16.0f), goa.e(6.0f), 0));
            } else {
                getMBinding().q.setLayoutManager(new LinearLayoutManager(context, 0, false));
                rl9 rl9Var2 = new rl9(0, 0, goa.e(6.0f), 0);
                u8b.b(rl9Var2);
                getMBinding().q.addItemDecoration(rl9Var2);
            }
            RecyclerViewAtBottomSheetBehavior recyclerViewAtBottomSheetBehavior2 = getMBinding().q;
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter(observableArrayList);
            observableListMultiTypeAdapter2.register(nn4.class, (ItemViewDelegate) new j11(this));
            recyclerViewAtBottomSheetBehavior2.setAdapter(observableListMultiTypeAdapter2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static final void a(CatalogView catalogView) {
        catalogView.getMBinding().q.removeOnScrollListener(catalogView.getOnScrollListener());
        catalogView.getMBinding().q.addOnScrollListener(catalogView.getOnScrollListener());
    }

    public static final boolean b(CatalogView catalogView, int i2, GroupName groupName) {
        return (i2 > 0 && i2 >= groupName.getBegin() && i2 <= groupName.getEnd()) || (i2 == 0 && groupName.getBegin() == 1);
    }

    public static void f(CatalogView catalogView, String str, List list, Function2 function2) {
        ObservableArrayList observableArrayList = catalogView.d;
        str.getClass();
        list.getClass();
        catalogView.f2241h = function2;
        catalogView.b = str;
        observableArrayList.clear();
        observableArrayList.addAll(list);
        catalogView.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i6b getMBinding() {
        return (i6b) this.mBinding.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b getOnScrollListener() {
        return (b) this.onScrollListener.getValue();
    }

    public final void e() {
        q adapter = getMBinding().q.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final void g() {
        int size;
        String strValueOf;
        ObservableArrayList observableArrayList = this.d;
        if (observableArrayList.isEmpty()) {
            return;
        }
        int size2 = observableArrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            T t = observableArrayList.get(i2);
            i2++;
            nn4 nn4Var = (nn4) t;
            if (Intrinsics.b(nn4Var.getChapterId(), this.b)) {
                nn4Var.setPlaying(true);
                this.c = nn4Var.getSerial_number();
            } else {
                nn4Var.setPlaying(false);
            }
        }
        if (((nn4) CollectionsKt.P(observableArrayList)).getVideo_type() != 1 || ((nn4) CollectionsKt.P(observableArrayList)).getSerial_number() == 0) {
            size = observableArrayList.size() - 1;
            if (size < 0) {
                size = 0;
            }
        } else {
            size = observableArrayList.size();
        }
        if (size <= 1) {
            RecyclerView recyclerView = getMBinding().r;
            recyclerView.getClass();
            recyclerView.setVisibility(8);
        } else {
            RecyclerView recyclerView2 = getMBinding().r;
            recyclerView2.getClass();
            recyclerView2.setVisibility(0);
            int iCeil = (int) Math.ceil(((double) size) / 30.0d);
            if (iCeil < 1) {
                iCeil = 1;
            }
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (i3 < iCeil) {
                int i4 = (int) ((((double) i3) * 30.0d) + 1.0d);
                i3++;
                int i5 = (int) (((double) i3) * 30.0d);
                if (i5 > size) {
                    i5 = size;
                }
                if (i4 == i5) {
                    strValueOf = String.valueOf(i4);
                } else if (ji1.x()) {
                    strValueOf = i5 + "-" + i4;
                } else {
                    strValueOf = i4 + "-" + i5;
                }
                arrayList.add(new GroupName(strValueOf, i4, i5));
            }
            this.e.setNewData(arrayList);
        }
        int i6 = this.c - 1;
        if (i6 < 0) {
            i6 = 0;
        }
        v layoutManager = getMBinding().q.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i6, 0);
        }
        RecyclerViewAtBottomSheetBehavior recyclerViewAtBottomSheetBehavior = getMBinding().q;
        recyclerViewAtBottomSheetBehavior.getClass();
        gf7.a(recyclerViewAtBottomSheetBehavior, new i11(recyclerViewAtBottomSheetBehavior, this, 1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CatalogView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CatalogView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
