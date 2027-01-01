package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.view.View;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b;
import com.crazymaple.reelshort.novel.widget.SegmentSliderView;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatChildView;
import com.newleaf.app.android.victor.player.view.CompletePlayRewardView;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import com.newleaf.app.android.victor.view.CodeBoxView;
import com.newleaf.app.android.victor.view.PriceAnimTextView;
import com.newleaf.app.android.victor.view.ScrollTextView;
import com.newleaf.app.android.victor.view.ShimmerOverlayTextView;
import com.newleaf.app.android.victor.view.ShimmerView;
import com.newleaf.app.android.victor.view.VerticalRollingView;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import com.newleaf.app.android.victor.view.floatview.c;
import io.adjoe.utils.widget.notification.AdjoeNotification;
import io.adjoe.utils.widget.notification.AdjoeNotificationView;
import io.bidmachine.media3.ui.DefaultTimeBar;
import java.math.BigDecimal;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class lg implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lg(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AdjoeNotification.a((AdjoeNotificationView) obj, valueAnimator);
                break;
            case 1:
                int i3 = BaseVideoCardView.r;
                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                for (View view : ((BaseVideoCardView) obj).l) {
                    view.setScaleX(fFloatValue);
                    view.setScaleY(fFloatValue);
                }
                break;
            case 2:
                valueAnimator.getClass();
                ProgressBar progressBar = ((nl2) ((BeforeCompleteRecommendDialog) obj).o()).s;
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                progressBar.setProgress(((Integer) animatedValue).intValue());
                break;
            case 3:
                CodeBoxView codeBoxView = (CodeBoxView) obj;
                int i4 = CodeBoxView.y;
                valueAnimator.getClass();
                if (codeBoxView.isAttachedToWindow()) {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    animatedValue2.getClass();
                    codeBoxView.q = ((Float) animatedValue2).floatValue() > 0.5f;
                    codeBoxView.invalidate();
                }
                break;
            case 4:
                CompletePlayRewardView.s((CompletePlayRewardView) obj, valueAnimator);
                break;
            case 5:
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) obj;
                int i5 = DefaultTimeBar.P;
                defaultTimeBar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                defaultTimeBar.invalidate(defaultTimeBar.a);
                break;
            case 6:
                com.google.android.exoplayer2.ui.DefaultTimeBar defaultTimeBar2 = (com.google.android.exoplayer2.ui.DefaultTimeBar) obj;
                int i6 = com.google.android.exoplayer2.ui.DefaultTimeBar.P;
                defaultTimeBar2.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                defaultTimeBar2.invalidate(defaultTimeBar2.a);
                break;
            case 7:
                ((DrawerLayout) obj).setScrimColor(ce1.e(-1728053248, ho.c(valueAnimator.getAnimatedFraction(), m13.a, 0)));
                break;
            case 8:
                ((t23) obj).d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                ((Drawable) obj).setAlpha(ofa.c0(((Float) ij6.g(valueAnimator)).floatValue()));
                break;
            case 10:
                b bVar = (b) obj;
                AsyncUpdates asyncUpdates = bVar.O;
                if (asyncUpdates == null) {
                    asyncUpdates = um5.a;
                }
                if (asyncUpdates == AsyncUpdates.ENABLED) {
                    bVar.invalidateSelf();
                } else {
                    cm1 cm1Var = bVar.r;
                    if (cm1Var != null) {
                        cm1Var.q(bVar.b.e());
                    }
                }
                break;
            case 11:
                z86 z86Var = (z86) obj;
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z86Var.j.setAlpha((int) (255.0f * fFloatValue2));
                z86Var.x = fFloatValue2;
                break;
            case 12:
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) obj;
                clippableRoundedCornerLayout.a(clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                int i7 = PlayStatisticsFloatChildView.s;
                ((PlayStatisticsFloatChildView) obj).a(((Float) ij6.g(valueAnimator)).floatValue());
                break;
            case 14:
                PriceAnimTextView priceAnimTextView = (PriceAnimTextView) obj;
                int i8 = PriceAnimTextView.o;
                valueAnimator.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                BigDecimal bigDecimal = animatedValue3 instanceof BigDecimal ? (BigDecimal) animatedValue3 : null;
                if (bigDecimal != null) {
                    String str = priceAnimTextView.j;
                    String string = bigDecimal.toString();
                    string.getClass();
                    try {
                        String str2 = priceAnimTextView.m ? priceAnimTextView.n.format(bigDecimal) : string;
                        str2.getClass();
                        string = str2;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    priceAnimTextView.setText(str + string + priceAnimTextView.k);
                    break;
                }
                break;
            case 15:
                RecommendView recommendView = (RecommendView) obj;
                int i9 = RecommendView.l;
                recommendView.f2249h = ((Integer) ij6.g(valueAnimator)).intValue();
                recommendView.c(false);
                break;
            case 16:
                ScrollTextView scrollTextView = (ScrollTextView) obj;
                int i10 = ScrollTextView.j;
                scrollTextView.d = ((Float) ij6.g(valueAnimator)).floatValue();
                scrollTextView.invalidate();
                break;
            case 17:
                g13 g13Var = (g13) obj;
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (g13Var.f2820i != fFloatValue3) {
                    g13Var.f2820i = fFloatValue3;
                    g13Var.invalidateSelf();
                }
                break;
            case 18:
                ((bk3) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 19:
                SegmentSliderView segmentSliderView = (SegmentSliderView) obj;
                int i11 = SegmentSliderView.q;
                segmentSliderView.f830h = ((Float) ij6.g(valueAnimator)).floatValue();
                segmentSliderView.invalidate();
                break;
            case 20:
                ShimmerOverlayTextView shimmerOverlayTextView = (ShimmerOverlayTextView) obj;
                int i12 = ShimmerOverlayTextView.u;
                shimmerOverlayTextView.l = ((Float) ij6.g(valueAnimator)).floatValue();
                shimmerOverlayTextView.invalidate();
                break;
            case 21:
                ShimmerView shimmerView = (ShimmerView) obj;
                int i13 = ShimmerView.q;
                float fFloatValue4 = ((Float) ij6.g(valueAnimator)).floatValue();
                Matrix matrix = shimmerView.o;
                matrix.setTranslate(fFloatValue4, shimmerView.b * fFloatValue4);
                LinearGradient linearGradient = shimmerView.p;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                shimmerView.postInvalidateOnAnimation();
                break;
            case 22:
                c cVar = (c) obj;
                float fFloatValue5 = ((Float) ij6.g(valueAnimator)).floatValue();
                Lazy lazy = q.a;
                boolean zH = q.h();
                Test3WatchTaskFloatChildView test3WatchTaskFloatChildView2 = cVar.m;
                if (zH) {
                    if (test3WatchTaskFloatChildView2 != null) {
                        test3WatchTaskFloatChildView2.n(100.0f);
                    }
                    Test3WatchTaskFloatChildView test3WatchTaskFloatChildView3 = cVar.m;
                    if (test3WatchTaskFloatChildView3 != null) {
                        test3WatchTaskFloatChildView3.k();
                    }
                } else {
                    if (test3WatchTaskFloatChildView2 != null) {
                        test3WatchTaskFloatChildView2.n(fFloatValue5);
                    }
                    q.m();
                }
                if (q.c() && (test3WatchTaskFloatChildView = cVar.m) != null) {
                    test3WatchTaskFloatChildView.h();
                }
                if (cVar.j == 0) {
                    cVar.j = System.currentTimeMillis();
                    zy5 zy5Var = zy5.a;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - cVar.j;
                if (jCurrentTimeMillis > 500) {
                    cVar.j = System.currentTimeMillis();
                    if (jCurrentTimeMillis < 1000) {
                        cVar.b(jCurrentTimeMillis);
                    }
                }
                break;
            case 23:
                valueAnimator.getClass();
                Window window = ((Activity) obj).getWindow();
                if (window != null) {
                    Object animatedValue4 = valueAnimator.getAnimatedValue();
                    animatedValue4.getClass();
                    window.setStatusBarColor(((Integer) animatedValue4).intValue());
                }
                break;
            case 24:
                UgcSelectedPanelView ugcSelectedPanelView = (UgcSelectedPanelView) obj;
                int i14 = UgcSelectedPanelView.G;
                float fFloatValue6 = ((Float) ij6.g(valueAnimator)).floatValue();
                ugcSelectedPanelView.setTranslationY(fFloatValue6 < 0.0f ? 0.0f : fFloatValue6);
                float f = -fFloatValue6;
                ugcSelectedPanelView.u(m96.c(f >= 0.0f ? f : 0.0f));
                break;
            case 25:
                VerticalRollingView verticalRollingView = (VerticalRollingView) obj;
                int i15 = VerticalRollingView.p;
                verticalRollingView.g = ((Float) ij6.g(valueAnimator)).floatValue();
                verticalRollingView.invalidate();
                break;
            case 26:
                ((k5b) obj).O(((Integer) ij6.g(valueAnimator)).intValue(), true);
                break;
            case 27:
                MediaPlayer mediaPlayer = (MediaPlayer) obj;
                float fFloatValue7 = ((Float) ij6.g(valueAnimator)).floatValue();
                try {
                    mediaPlayer.setVolume(fFloatValue7, fFloatValue7);
                } catch (Exception unused) {
                    valueAnimator.cancel();
                    return;
                }
                break;
            case 28:
                com.mbridge.msdk.config.component.animation.b.a((GradientDrawable) obj, valueAnimator);
                break;
            default:
                com.mbridge.msdk.config.component.animation.b.a((TextView) obj, valueAnimator);
                break;
        }
    }
}
