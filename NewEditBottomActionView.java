package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.NewEditBottomActionView;
import defpackage.b27;
import defpackage.goa;
import defpackage.ji1;
import defpackage.pbb;
import defpackage.xr2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/view/NewEditBottomActionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lb27;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnActionListener", "(Lb27;)V", "Lpbb;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getBinding", "()Lpbb;", "binding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewEditBottomActionView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy binding;
    public int b;
    public boolean c;
    public b27 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewEditBottomActionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.binding = kotlin.a.b(new xr2(this, 20));
        final int i3 = 0;
        goa.n(new Function0(this) { // from class: a27
            public final /* synthetic */ NewEditBottomActionView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                NewEditBottomActionView newEditBottomActionView = this.b;
                switch (i4) {
                    case 0:
                        b27 b27Var = newEditBottomActionView.d;
                        if (b27Var != null) {
                            b27Var.c(!newEditBottomActionView.c);
                        }
                        return Unit.a;
                    default:
                        return NewEditBottomActionView.a(newEditBottomActionView);
                }
            }
        }, getBinding().r);
        final int i4 = 1;
        goa.n(new Function0(this) { // from class: a27
            public final /* synthetic */ NewEditBottomActionView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                NewEditBottomActionView newEditBottomActionView = this.b;
                switch (i5) {
                    case 0:
                        b27 b27Var = newEditBottomActionView.d;
                        if (b27Var != null) {
                            b27Var.c(!newEditBottomActionView.c);
                        }
                        return Unit.a;
                    default:
                        return NewEditBottomActionView.a(newEditBottomActionView);
                }
            }
        }, getBinding().t);
        b();
    }

    public static Unit a(NewEditBottomActionView newEditBottomActionView) {
        b27 b27Var;
        if (newEditBottomActionView.getBinding().t.isEnabled() && (b27Var = newEditBottomActionView.d) != null) {
            b27Var.D();
        }
        return Unit.a;
    }

    private final pbb getBinding() {
        return (pbb) this.binding.getValue();
    }

    public final void b() {
        boolean z = this.b > 0;
        int iG = ji1.g(z ? R.color.rs_texticon_default_primary : R.color.rs_texticon_default_disabled);
        pbb binding = getBinding();
        CheckBox checkBox = binding.q;
        TextView textView = binding.u;
        checkBox.setChecked(this.c);
        binding.v.setText(getContext().getString(R.string.select_all));
        binding.t.setEnabled(z);
        textView.setText(this.b > 0 ? getContext().getString(R.string.delete_count, Integer.valueOf(this.b)) : getContext().getString(R.string.remove));
        textView.setTextColor(iG);
        binding.s.setImageTintList(ColorStateList.valueOf(iG));
    }

    public final void c(int i2, boolean z) {
        boolean z2 = false;
        if (i2 < 0) {
            i2 = 0;
        }
        this.b = i2;
        if (z && i2 > 0) {
            z2 = true;
        }
        this.c = z2;
        b();
    }

    public final void setOnActionListener(@Nullable b27 listener) {
        this.d = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewEditBottomActionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewEditBottomActionView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ NewEditBottomActionView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
