package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.goa;
import defpackage.h72;
import defpackage.nbb;
import defpackage.ph6;
import defpackage.u8b;
import defpackage.x17;
import defpackage.xr2;
import defpackage.y17;
import defpackage.zo6;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0013\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/view/NewDeleteHistoryView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ly17;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnDeleteListen", "(Ly17;)V", "Lnbb;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lnbb;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewDeleteHistoryView extends ConstraintLayout {
    public static final /* synthetic */ int u = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public y17 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewDeleteHistoryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = kotlin.a.b(new xr2(this, 19));
        nbb mBinding = getMBinding();
        setVisibility(4);
        goa.n(new x17(this, 0), mBinding.u);
        mBinding.r.setOnClickListener(new h72(4));
        mBinding.q.setOnActionListener(new ph6(this, 5));
        mBinding.s.setOnClickListener(new h72(4));
    }

    private final nbb getMBinding() {
        return (nbb) this.mBinding.getValue();
    }

    public static void q(NewDeleteHistoryView newDeleteHistoryView) {
        newDeleteHistoryView.setVisibility(0);
        ConstraintLayout constraintLayout = newDeleteHistoryView.getMBinding().r;
        constraintLayout.getClass();
        u8b.w(constraintLayout);
        ConstraintLayout constraintLayout2 = newDeleteHistoryView.getMBinding().s;
        constraintLayout2.getClass();
        u8b.v(constraintLayout2, 300L);
    }

    public final void r() {
        nbb mBinding = getMBinding();
        mBinding.q.c(0, false);
        ConstraintLayout constraintLayout = mBinding.r;
        constraintLayout.getClass();
        u8b.h(constraintLayout, new x17(this, 1));
        ConstraintLayout constraintLayout2 = mBinding.s;
        constraintLayout2.getClass();
        u8b.i(constraintLayout2, 300L);
    }

    public final void s(int i2, boolean z) {
        getMBinding().q.c(i2, z);
    }

    public final void setOnDeleteListen(@Nullable y17 listener) {
        this.t = listener;
    }

    public final void t() {
        if (getMeasuredHeight() <= 0) {
            post(new zo6(this, 12));
            return;
        }
        setVisibility(0);
        ConstraintLayout constraintLayout = getMBinding().r;
        constraintLayout.getClass();
        u8b.w(constraintLayout);
        ConstraintLayout constraintLayout2 = getMBinding().s;
        constraintLayout2.getClass();
        u8b.v(constraintLayout2, 300L);
    }
}
