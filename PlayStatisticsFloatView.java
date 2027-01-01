package com.newleaf.app.android.victor.player.statistics;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.modules.appstate.AppStateModule;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.view.floatview.BaseFloatView;
import defpackage.goa;
import defpackage.vs7;
import defpackage.z69;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fR0\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R8\u0010 \u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatView;", "Lcom/newleaf/app/android/victor/view/floatview/BaseFloatView;", "Landroid/view/View;", "getChildView", "()Landroid/view/View;", "", "getIsCanDrag", "()Z", "", "getAdsorbType", "()I", "getTopAvoidHeight", AppStateModule.APP_STATE_ACTIVE, "", "setActive", "(Z)V", "Lkotlin/Function1;", "Landroid/graphics/PointF;", "B", "Lkotlin/jvm/functions/Function1;", "getOnMove", "()Lkotlin/jvm/functions/Function1;", "setOnMove", "(Lkotlin/jvm/functions/Function1;)V", "onMove", "Lkotlin/Function2;", "C", "Lkotlin/jvm/functions/Function2;", "getOnRelease", "()Lkotlin/jvm/functions/Function2;", "setOnRelease", "(Lkotlin/jvm/functions/Function2;)V", "onRelease", "Lkotlin/Function0;", "D", "Lkotlin/jvm/functions/Function0;", "getOnCancel", "()Lkotlin/jvm/functions/Function0;", "setOnCancel", "(Lkotlin/jvm/functions/Function0;)V", "onCancel", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayStatisticsFloatView extends BaseFloatView {
    public PlayStatisticsFloatChildView A;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Function1 onMove;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Function2 onRelease;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Function0 onCancel;

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float c() {
        return 0.0f;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float d() {
        PlayStatisticsFloatChildView playStatisticsFloatChildView = this.A;
        return (playStatisticsFloatChildView != null ? playStatisticsFloatChildView.getShape() : null) == PlayStatisticsFloatChildView.Shape.CIRCLE ? 6.0f : 0.0f;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void g() {
        PlayStatisticsFloatChildView playStatisticsFloatChildView = this.A;
        if (playStatisticsFloatChildView != null) {
            playStatisticsFloatChildView.removeCallbacks(playStatisticsFloatChildView.q);
            playStatisticsFloatChildView.removeCallbacks(playStatisticsFloatChildView.r);
            PlayStatisticsFloatChildView.d(playStatisticsFloatChildView, PlayStatisticsFloatChildView.Shape.CIRCLE, 2);
        }
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getAdsorbType() {
        return 1002;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    @NotNull
    public View getChildView() {
        Context context = getContext();
        context.getClass();
        PlayStatisticsFloatChildView playStatisticsFloatChildView = new PlayStatisticsFloatChildView(context);
        playStatisticsFloatChildView.setLayoutParams(new FrameLayout.LayoutParams(goa.e(60.0f), goa.e(60.0f)));
        return playStatisticsFloatChildView;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public boolean getIsCanDrag() {
        return true;
    }

    @Nullable
    public final Function0<Unit> getOnCancel() {
        return this.onCancel;
    }

    @Nullable
    public final Function1<PointF, Unit> getOnMove() {
        return this.onMove;
    }

    @Nullable
    public final Function2<PointF, Boolean, Unit> getOnRelease() {
        return this.onRelease;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getTopAvoidHeight() {
        return goa.e(44.0f) + z69.b;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void i(int i2, boolean z) {
        PointF pendantCenterOnScreen;
        Function1 function1;
        Function0 function0;
        PlayStatisticsFloatChildView playStatisticsFloatChildView = this.A;
        if (playStatisticsFloatChildView != null) {
            vs7 vs7Var = playStatisticsFloatChildView.q;
            vs7 vs7Var2 = playStatisticsFloatChildView.r;
            if (i2 == 0) {
                playStatisticsFloatChildView.removeCallbacks(vs7Var);
                playStatisticsFloatChildView.removeCallbacks(vs7Var2);
            } else if ((i2 == 1 || i2 == 3) && playStatisticsFloatChildView.j) {
                PlayStatisticsFloatChildView.Shape shape = playStatisticsFloatChildView.shape;
                if (shape == PlayStatisticsFloatChildView.Shape.EDGE_LONG) {
                    playStatisticsFloatChildView.removeCallbacks(vs7Var2);
                    playStatisticsFloatChildView.postDelayed(vs7Var2, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                } else if (shape == PlayStatisticsFloatChildView.Shape.CIRCLE) {
                    playStatisticsFloatChildView.removeCallbacks(vs7Var);
                    playStatisticsFloatChildView.postDelayed(vs7Var, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
        }
        if (i2 == 1) {
            Function2 function2 = this.onRelease;
            if (function2 != null) {
                function2.invoke(playStatisticsFloatChildView != null ? playStatisticsFloatChildView.getPendantCenterOnScreen() : null, Boolean.valueOf(z));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3 && (function0 = this.onCancel) != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!z || playStatisticsFloatChildView == null || (pendantCenterOnScreen = playStatisticsFloatChildView.getPendantCenterOnScreen()) == null || (function1 = this.onMove) == null) {
            return;
        }
        function1.invoke(pendantCenterOnScreen);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        setMViewWidth(getMeasuredWidth());
        setMViewHeight(getMeasuredHeight());
    }

    public final void setActive(boolean active) {
        PlayStatisticsFloatChildView playStatisticsFloatChildView = this.A;
        if (playStatisticsFloatChildView != null) {
            playStatisticsFloatChildView.setActive(active);
        }
    }

    public final void setOnCancel(@Nullable Function0<Unit> function0) {
        this.onCancel = function0;
    }

    public final void setOnMove(@Nullable Function1<? super PointF, Unit> function1) {
        this.onMove = function1;
    }

    public final void setOnRelease(@Nullable Function2<? super PointF, ? super Boolean, Unit> function2) {
        this.onRelease = function2;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void f() {
    }
}
