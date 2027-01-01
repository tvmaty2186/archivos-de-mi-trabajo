package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import defpackage.db;
import defpackage.goa;
import defpackage.ib;
import defpackage.jb;
import defpackage.kb;
import defpackage.lb0;
import defpackage.re8;
import defpackage.rv;
import defpackage.xz8;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/view/ActorOverlapView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "list", "", "setData", "(Ljava/util/List;)V", "Ljb;", "f", "Lkotlin/Lazy;", "getMItemDecoration", "()Ljb;", "mItemDecoration", "Landroidx/recyclerview/widget/LinearLayoutManager;", "g", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActorOverlapView extends RecyclerView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f2331h = 0;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy mItemDecoration;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy mLayoutManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public ActorOverlapView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, i2);
        context.getClass();
        this.a = 3;
        this.b = goa.e(10.0f);
        this.e = R.drawable.bg_background4_oval;
        this.mItemDecoration = kotlin.a.b(new db(this, 1));
        this.mLayoutManager = kotlin.a.b(new ib(context, 0));
        ?? r6 = 0;
        try {
            if (attributeSet != null) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.a);
                    try {
                        this.a = typedArrayObtainStyledAttributes.getInt(3, 3);
                        this.b = (int) typedArrayObtainStyledAttributes.getDimension(2, goa.g(10.0f));
                        this.c = (int) typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
                        this.d = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
                        this.e = typedArrayObtainStyledAttributes.getResourceId(0, R.drawable.bg_background4_oval);
                        context = typedArrayObtainStyledAttributes;
                    } catch (Exception e) {
                        e = e;
                        rv.C("ActorOverlapView", "Exception=" + e);
                        context = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        setOverScrollMode(2);
                        setHasFixedSize(true);
                        setItemAnimator(null);
                        setNestedScrollingEnabled(false);
                        setLayoutManager(getMLayoutManager());
                        lb0.Y(this, getMItemDecoration());
                    }
                } catch (Exception e2) {
                    e = e2;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th) {
                    th = th;
                    if (r6 != 0) {
                        r6.recycle();
                    }
                    throw th;
                }
                context.recycle();
            }
            setOverScrollMode(2);
            setHasFixedSize(true);
            setItemAnimator(null);
            setNestedScrollingEnabled(false);
            setLayoutManager(getMLayoutManager());
            lb0.Y(this, getMItemDecoration());
        } catch (Throwable th2) {
            th = th2;
            r6 = context;
        }
    }

    private final jb getMItemDecoration() {
        return (jb) this.mItemDecoration.getValue();
    }

    private final LinearLayoutManager getMLayoutManager() {
        return (LinearLayoutManager) this.mLayoutManager.getValue();
    }

    public final void setData(@Nullable List<String> list) {
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(CollectionsKt.l0(list, this.a));
        observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) new kb(this, xz8.D(this)));
        setAdapter(observableListMultiTypeAdapter);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActorOverlapView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActorOverlapView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ActorOverlapView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
