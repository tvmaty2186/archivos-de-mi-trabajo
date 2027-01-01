package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.nativead.NativeVideoListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\b¨\u0006\u0012"}, d2 = {"Lcom/vungle/ads/internal/ui/view/MediaView;", "Landroid/widget/RelativeLayout;", "Lcom/vungle/ads/nativead/a;", "getVideoControl", "Lcom/vungle/ads/nativead/NativeVideoListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setNativeVideoListener", "", "getDuration", "getCurrentTime", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class MediaView extends RelativeLayout {
    public NativeVideoListener a;
    public e b;

    public /* synthetic */ MediaView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final com.vungle.ads.nativead.a getVideoControl() {
        ViewParent viewParent = this.b;
        if (viewParent instanceof com.vungle.ads.nativead.a) {
            return (com.vungle.ads.nativead.a) viewParent;
        }
        return null;
    }

    public final void a(o1 o1Var) throws Throwable {
        o1Var.getClass();
        boolean zT = o1Var.t();
        e eVar = this.b;
        if (zT) {
            if (eVar == null) {
                Context context = getContext();
                context.getClass();
                m mVar = new m(context, o1Var);
                mVar.setNativeVideoListener(this.a);
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                k2 k2Var = new k2(Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE);
                k2Var.a((Long) 1L);
                AnalyticsClient.a(analyticsClient, k2Var, o1Var.e(), 4);
                this.b = mVar;
            }
        } else if (eVar == null) {
            Context context2 = getContext();
            context2.getClass();
            e eVar2 = new e(context2, o1Var);
            AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
            k2 k2Var2 = new k2(Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE);
            k2Var2.a((Long) 2L);
            AnalyticsClient.a(analyticsClient2, k2Var2, o1Var.e(), 4);
            this.b = eVar2;
        }
        e eVar3 = this.b;
        if (eVar3 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            eVar3.setLayoutParams(layoutParams);
            if (!Intrinsics.b(eVar3.getParent(), this)) {
                ViewGroup viewGroup = (ViewGroup) eVar3.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(eVar3);
                }
                addView(eVar3);
            }
            Context context3 = getContext();
            context3.getClass();
            eVar3.a(context3);
        }
    }

    public final int getCurrentTime() {
        com.vungle.ads.nativead.a videoControl = getVideoControl();
        return (videoControl != null ? ((m) videoControl).getCurrentTime() : 0) / 1000;
    }

    public final int getDuration() {
        com.vungle.ads.nativead.a videoControl = getVideoControl();
        return (videoControl != null ? ((m) videoControl).getDuration() : 0) / 1000;
    }

    public final void setNativeVideoListener(@NotNull NativeVideoListener listener) {
        listener.getClass();
        this.a = listener;
        e eVar = this.b;
        m mVar = eVar instanceof m ? (m) eVar : null;
        if (mVar == null) {
            return;
        }
        mVar.setNativeVideoListener(listener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    public final void a() {
        setOnClickListener(null);
        setOnTouchListener(null);
        removeAllViews();
        e eVar = this.b;
        if (eVar != null) {
            eVar.a();
        }
        this.b = null;
    }
}
