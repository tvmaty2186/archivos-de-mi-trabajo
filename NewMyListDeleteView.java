package com.newleaf.app.android.victor.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.gb6;
import defpackage.h72;
import defpackage.rbb;
import defpackage.v27;
import defpackage.xr2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0013\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/library/widget/NewMyListDeleteView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lv27;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnActionListener", "(Lv27;)V", "Lrbb;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lrbb;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewMyListDeleteView extends ConstraintLayout {
    public static final /* synthetic */ int u = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public v27 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListDeleteView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = a.b(new xr2(this, 21));
        setVisibility(4);
        getMBinding().q.setOnClickListener(new h72(5));
        getMBinding().r.setOnActionListener(new gb6(this));
    }

    private final rbb getMBinding() {
        return (rbb) this.mBinding.getValue();
    }

    public final void q() {
        getMBinding().r.c(0, false);
        setVisibility(8);
    }

    public final void r(int i2, boolean z) {
        getMBinding().r.c(i2, z);
    }

    public final void setOnActionListener(@Nullable v27 listener) {
        this.t = listener;
    }
}
