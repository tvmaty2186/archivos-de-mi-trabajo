package com.newleaf.app.android.victor.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.HDExperienceToWatchTopHintView;
import defpackage.goa;
import defpackage.ji1;
import defpackage.jx1;
import defpackage.nd4;
import defpackage.pq1;
import defpackage.tm;
import defpackage.vx7;
import defpackage.xr2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/view/HDExperienceToWatchTopHintView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lvx7;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getDataBinding", "()Lvx7;", "dataBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"ClickableViewAccessibility"})
public final class HDExperienceToWatchTopHintView extends FrameLayout {
    public static final /* synthetic */ int f = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy dataBinding;
    public float b;
    public float c;
    public final int d;
    public nd4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HDExperienceToWatchTopHintView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.dataBinding = kotlin.a.b(new xr2(this, 8));
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        getDataBinding().u.setOnTouchListener(new tm(this, 3));
    }

    private final vx7 getDataBinding() {
        return (vx7) this.dataBinding.getValue();
    }

    public final void a(String str, Integer num, final jx1 jx1Var, nd4 nd4Var) {
        final int i2 = 0;
        setVisibility(0);
        getDataBinding().s.setText(str);
        if (num != null && num.intValue() == 2) {
            getDataBinding().t.setVisibility(0);
            goa.n(new Function0() { // from class: od4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    jx1 jx1Var2 = jx1Var;
                    switch (i3) {
                        case 0:
                            int i4 = HDExperienceToWatchTopHintView.f;
                            jx1Var2.invoke();
                            break;
                        default:
                            int i5 = HDExperienceToWatchTopHintView.f;
                            jx1Var2.invoke();
                            break;
                    }
                    return Unit.a;
                }
            }, getDataBinding().t);
        } else if (num == null || num.intValue() != 3) {
            if (num != null && num.intValue() == 4) {
                getDataBinding().q.setImageResource(R.drawable.icon_coins_16);
                getDataBinding().s.setTextColor(ji1.g(R.color.texticon_primary));
                getDataBinding().r.setBackgroundResource(R.drawable.bg_3d3d3d_corner_all4);
            } else if (num != null && num.intValue() == 5) {
                getDataBinding().q.setVisibility(8);
                getDataBinding().s.setTextColor(ji1.g(R.color.texticon_primary));
                getDataBinding().r.setBackgroundResource(R.drawable.bg_3d3d3d_corner_all4);
                AppCompatTextView appCompatTextView = getDataBinding().t;
                appCompatTextView.getClass();
                appCompatTextView.setPadding(0, 0, 0, 0);
                getDataBinding().t.setTextColor(pq1.getColor(getContext(), R.color.texticon_yellow_normal));
                getDataBinding().t.setBackgroundDrawable(null);
                getDataBinding().t.setText(ji1.o(R.string.player_definition_weak_network_action));
                getDataBinding().t.setVisibility(0);
                final int i3 = 1;
                goa.n(new Function0() { // from class: od4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        jx1 jx1Var2 = jx1Var;
                        switch (i4) {
                            case 0:
                                int i5 = HDExperienceToWatchTopHintView.f;
                                jx1Var2.invoke();
                                break;
                            default:
                                int i6 = HDExperienceToWatchTopHintView.f;
                                jx1Var2.invoke();
                                break;
                        }
                        return Unit.a;
                    }
                }, getDataBinding().t);
            }
        }
        this.e = nd4Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HDExperienceToWatchTopHintView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ HDExperienceToWatchTopHintView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
