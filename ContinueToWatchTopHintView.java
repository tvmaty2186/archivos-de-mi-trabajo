package com.newleaf.app.android.victor.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.a5;
import defpackage.goa;
import defpackage.o7b;
import defpackage.op0;
import defpackage.qd0;
import defpackage.tm;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/view/ContinueToWatchTopHintView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lo7b;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getDataBinding", "()Lo7b;", "dataBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"ClickableViewAccessibility"})
public final class ContinueToWatchTopHintView extends FrameLayout {
    public static final /* synthetic */ int f = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy dataBinding;
    public float b;
    public float c;
    public final int d;
    public op0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinueToWatchTopHintView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.dataBinding = kotlin.a.b(new a5(this, 17));
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        getDataBinding().s.setOnTouchListener(new tm(this, 1));
    }

    private final o7b getDataBinding() {
        return (o7b) this.dataBinding.getValue();
    }

    public final void a(String str, qd0 qd0Var, op0 op0Var) {
        setVisibility(0);
        getDataBinding().r.setText(str);
        goa.n(new qd0(qd0Var, 25), getDataBinding().q);
        this.e = op0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContinueToWatchTopHintView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ContinueToWatchTopHintView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
