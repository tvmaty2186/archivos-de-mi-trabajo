package com.newleaf.app.android.victor.hall.discover.floating;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.RewardWebFloatingInfo;
import com.newleaf.app.android.victor.hall.discover.viewmodel.a;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.FloatingBoxActionParams;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.b;
import defpackage.goa;
import defpackage.ip2;
import defpackage.it8;
import defpackage.je1;
import defpackage.k17;
import defpackage.kqb;
import defpackage.ndb;
import defpackage.nr;
import defpackage.qc4;
import defpackage.u58;
import defpackage.v57;
import defpackage.yz0;
import defpackage.z02;
import defpackage.zy5;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/floating/RewardFloatingView;", "Lcom/newleaf/app/android/victor/hall/discover/floating/BaseWebFloatingView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setRendererGoneListener", "(Lkotlin/jvm/functions/Function0;)V", "getTopAvoidHeight", "()I", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "Lcom/newleaf/app/android/victor/webReward/EarnRewardWebView;", "getWebView", "()Lcom/newleaf/app/android/victor/webReward/EarnRewardWebView;", "Lkotlin/Function1;", "", "getParams", "()Lkotlin/jvm/functions/Function1;", "Lcom/newleaf/app/android/victor/hall/bean/RewardWebFloatingInfo;", "info", "setDataInfo", "(Lcom/newleaf/app/android/victor/hall/bean/RewardWebFloatingInfo;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RewardFloatingView extends BaseWebFloatingView {
    public static final /* synthetic */ int F = 0;
    public RewardWebFloatingInfo B;
    public ndb C;
    public EarnRewardWebView D;
    public final k17 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardFloatingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setMBottomAvoidHeight(e(61.0f));
        this.E = new k17(this, 8);
    }

    @Override // com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView
    @NotNull
    public View getContentView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.view_reward_float_web_layout, (ViewGroup) this, false);
        ndb ndbVar = (ndb) z02.a(viewInflate);
        if (ndbVar != null) {
            FrameLayout frameLayout = ndbVar.q;
            frameLayout.removeAllViews();
            Stack stack = kqb.a;
            Context context = getContext();
            context.getClass();
            EarnRewardWebView earnRewardWebViewB = kqb.b(context, null);
            this.D = earnRewardWebViewB;
            if (earnRewardWebViewB != null) {
                earnRewardWebViewB.setTag("RewardFloatingView");
            }
            EarnRewardWebView earnRewardWebView = this.D;
            if (earnRewardWebView != null) {
                earnRewardWebView.setRendererGoneListener(new u58(this, 11));
                frameLayout.addView(earnRewardWebView);
                goa.n(new je1(earnRewardWebView, 1), ndbVar.r);
            }
        } else {
            ndbVar = null;
        }
        this.C = ndbVar;
        viewInflate.getClass();
        return viewInflate;
    }

    @Override // com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView
    @NotNull
    public Function1<String, String> getParams() {
        return new it8(5);
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getTopAvoidHeight() {
        a aVar = ip2.a;
        return ip2.c;
    }

    @Override // com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView
    @Nullable
    /* JADX INFO: renamed from: getWebView, reason: from getter */
    public EarnRewardWebView getD() {
        return this.D;
    }

    @Override // com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView
    public final Function1 m() {
        return new it8(6);
    }

    @Override // com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView
    public final void n(View view) {
        view.getClass();
        try {
            NativeProtocol nativeProtocol = new NativeProtocol(null, 0, null, "floatingBoxAction", new FloatingBoxActionParams("click", null, null, 6, null), 7, null);
            EarnRewardWebView earnRewardWebView = this.D;
            if (earnRewardWebView != null) {
                String json = qc4.a.toJson(nativeProtocol);
                json.getClass();
                earnRewardWebView.a(json);
            }
        } catch (Exception e) {
            e.printStackTrace();
            zy5 zy5Var = zy5.a;
            yz0.D("RewardFloatingChildView(), jumpClick exception-->", e);
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView, com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getContext() instanceof AppCompatActivity) {
            Observable observable = LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_REWARD_FLOATING, String.class);
            Context context = getContext();
            context.getClass();
            observable.observe((AppCompatActivity) context, this.E);
        }
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_REWARD_FLOATING, String.class).removeObserver(this.E);
        l();
    }

    public final void setDataInfo(@NotNull RewardWebFloatingInfo info) {
        ImageView imageView;
        info.getClass();
        this.B = info;
        Lazy lazy = b.d;
        b bVarP = v57.p();
        String url = info.getUrl();
        bVarP.getClass();
        String strE = b.e(url);
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "RewardFloatingChildView(), load url-->".concat(strE));
        setVisibility(4);
        EarnRewardWebView earnRewardWebView = this.D;
        if (earnRewardWebView != null) {
            earnRewardWebView.loadUrl(strE);
        }
        ndb ndbVar = this.C;
        if (ndbVar == null || (imageView = ndbVar.r) == null) {
            return;
        }
        imageView.setVisibility(info.getShowClose() == 1 ? 0 : 8);
    }

    public final void setRendererGoneListener(@NotNull Function0<Unit> listener) {
        listener.getClass();
        EarnRewardWebView earnRewardWebView = this.D;
        if (earnRewardWebView != null) {
            earnRewardWebView.setRendererGoneListener(new nr(8, listener));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardFloatingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ RewardFloatingView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }
}
