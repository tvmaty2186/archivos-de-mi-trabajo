package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cms.ad.sdk.splashfullscreen.CmsSplashFullScreenAdActivity;
import com.mbridge.msdk.config.dynamic.baseview.ComponentButton;
import com.mbridge.msdk.config.dynamic.baseview.ComponentFrameLayout;
import com.mbridge.msdk.config.dynamic.baseview.ComponentGridView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentHorizontalScrollView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentImageView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentInduceClickView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout;
import com.mbridge.msdk.config.dynamic.baseview.ComponentListView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentRelativeLayout;
import com.mbridge.msdk.config.dynamic.baseview.ComponentScrollView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentTextView;
import com.mbridge.msdk.config.dynamic.baseview.webview.ComponentWebView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.view.DiscoverCategoryFilterStickyViewV2;
import com.newleaf.app.android.victor.player.view.CleanScreenButton;
import com.newleaf.app.android.victor.profile.activateVip.AisChangePhoneNumberActivity;
import com.newleaf.app.android.victor.profile.activateVip.AisDoubleVipDetailActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.AffirmDeleteAccountActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$AnimatorsBatch$BatchPlayMode;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import com.newleaf.app.android.victor.view.DeleteLibraryView;
import com.newleaf.app.android.victor.view.DeleteLibraryView2;
import io.adjoe.utils.widget.notification.AdjoeNotification;
import io.adjoe.utils.widget.notification.AdjoeNotificationView;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kg implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kg(AdjoeNotification adjoeNotification, AdjoeNotificationView adjoeNotificationView) {
        this.a = 0;
        this.b = adjoeNotificationView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        final int i3 = 0;
        final int i4 = 1;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AdjoeNotification.a((AdjoeNotificationView) obj, true);
                break;
            case 1:
                int i5 = AffirmDeleteAccountActivity.H;
                ((AffirmDeleteAccountActivity) obj).finish();
                break;
            case 2:
                int i6 = AisChangePhoneNumberActivity.F;
                ((AisChangePhoneNumberActivity) obj).finish();
                break;
            case 3:
                int i7 = AisDoubleVipDetailActivity.F;
                ((AisDoubleVipDetailActivity) obj).finish();
                break;
            case 4:
                final CleanScreenButton cleanScreenButton = (CleanScreenButton) obj;
                boolean z = cleanScreenButton.f;
                LinearInterpolator linearInterpolator = cleanScreenButton.e;
                if (!z) {
                    boolean z2 = cleanScreenButton.a;
                    cleanScreenButton.a = !z2;
                    final int i8 = 2;
                    if (z2) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        final int i9 = 3;
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j81
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                int i10 = i9;
                                CleanScreenButton cleanScreenButton2 = cleanScreenButton;
                                switch (i10) {
                                    case 0:
                                        int i11 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView = cleanScreenButton2.c;
                                        Object animatedValue = valueAnimator.getAnimatedValue();
                                        animatedValue.getClass();
                                        imageView.setScaleX(((Float) animatedValue).floatValue());
                                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                                        animatedValue2.getClass();
                                        imageView.setScaleY(((Float) animatedValue2).floatValue());
                                        break;
                                    case 1:
                                        int i12 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView2 = cleanScreenButton2.c;
                                        Object animatedValue3 = valueAnimator.getAnimatedValue();
                                        animatedValue3.getClass();
                                        imageView2.setAlpha(((Float) animatedValue3).floatValue());
                                        break;
                                    case 2:
                                        int i13 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView3 = cleanScreenButton2.d;
                                        Object animatedValue4 = valueAnimator.getAnimatedValue();
                                        animatedValue4.getClass();
                                        imageView3.setAlpha(((Float) animatedValue4).floatValue());
                                        break;
                                    case 3:
                                        int i14 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView4 = cleanScreenButton2.c;
                                        Object animatedValue5 = valueAnimator.getAnimatedValue();
                                        animatedValue5.getClass();
                                        imageView4.setAlpha(((Float) animatedValue5).floatValue());
                                        break;
                                    default:
                                        int i15 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView5 = cleanScreenButton2.d;
                                        Object animatedValue6 = valueAnimator.getAnimatedValue();
                                        animatedValue6.getClass();
                                        imageView5.setAlpha(((Float) animatedValue6).floatValue());
                                        break;
                                }
                            }
                        });
                        valueAnimatorOfFloat.setDuration(100L);
                        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        final int i10 = 4;
                        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j81
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                int i11 = i10;
                                CleanScreenButton cleanScreenButton2 = cleanScreenButton;
                                switch (i11) {
                                    case 0:
                                        int i12 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView = cleanScreenButton2.c;
                                        Object animatedValue = valueAnimator.getAnimatedValue();
                                        animatedValue.getClass();
                                        imageView.setScaleX(((Float) animatedValue).floatValue());
                                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                                        animatedValue2.getClass();
                                        imageView.setScaleY(((Float) animatedValue2).floatValue());
                                        break;
                                    case 1:
                                        int i13 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView2 = cleanScreenButton2.c;
                                        Object animatedValue3 = valueAnimator.getAnimatedValue();
                                        animatedValue3.getClass();
                                        imageView2.setAlpha(((Float) animatedValue3).floatValue());
                                        break;
                                    case 2:
                                        int i14 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView3 = cleanScreenButton2.d;
                                        Object animatedValue4 = valueAnimator.getAnimatedValue();
                                        animatedValue4.getClass();
                                        imageView3.setAlpha(((Float) animatedValue4).floatValue());
                                        break;
                                    case 3:
                                        int i15 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView4 = cleanScreenButton2.c;
                                        Object animatedValue5 = valueAnimator.getAnimatedValue();
                                        animatedValue5.getClass();
                                        imageView4.setAlpha(((Float) animatedValue5).floatValue());
                                        break;
                                    default:
                                        int i16 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView5 = cleanScreenButton2.d;
                                        Object animatedValue6 = valueAnimator.getAnimatedValue();
                                        animatedValue6.getClass();
                                        imageView5.setAlpha(((Float) animatedValue6).floatValue());
                                        break;
                                }
                            }
                        });
                        valueAnimatorOfFloat2.setDuration(200L);
                        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
                        Map map = y94.a;
                        if (y94.b()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(valueAnimatorOfFloat2).before(valueAnimatorOfFloat);
                            animatorSet.addListener(new l81(cleanScreenButton, i8));
                            cleanScreenButton.f = true;
                            gf8.e(animatorSet, cleanScreenButton, R.id.tag_view_clean_screen_animator);
                        } else {
                            cleanScreenButton.f = true;
                            p pVar = new p();
                            pVar.a(valueAnimatorOfFloat);
                            pVar.a(valueAnimatorOfFloat2);
                            pVar.f(ValueAnimatorSet$PlayMode.SEQUENTIALLY);
                            pVar.f2330i = new Function0() { // from class: k81
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i11 = i4;
                                    CleanScreenButton cleanScreenButton2 = cleanScreenButton;
                                    switch (i11) {
                                        case 0:
                                            cleanScreenButton2.f = false;
                                            break;
                                        default:
                                            cleanScreenButton2.f = false;
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            pVar.g();
                        }
                    } else {
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 1.5f);
                        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j81
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                int i11 = i3;
                                CleanScreenButton cleanScreenButton2 = cleanScreenButton;
                                switch (i11) {
                                    case 0:
                                        int i12 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView = cleanScreenButton2.c;
                                        Object animatedValue = valueAnimator.getAnimatedValue();
                                        animatedValue.getClass();
                                        imageView.setScaleX(((Float) animatedValue).floatValue());
                                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                                        animatedValue2.getClass();
                                        imageView.setScaleY(((Float) animatedValue2).floatValue());
                                        break;
                                    case 1:
                                        int i13 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView2 = cleanScreenButton2.c;
                                        Object animatedValue3 = valueAnimator.getAnimatedValue();
                                        animatedValue3.getClass();
                                        imageView2.setAlpha(((Float) animatedValue3).floatValue());
                                        break;
                                    case 2:
                                        int i14 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView3 = cleanScreenButton2.d;
                                        Object animatedValue4 = valueAnimator.getAnimatedValue();
                                        animatedValue4.getClass();
                                        imageView3.setAlpha(((Float) animatedValue4).floatValue());
                                        break;
                                    case 3:
                                        int i15 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView4 = cleanScreenButton2.c;
                                        Object animatedValue5 = valueAnimator.getAnimatedValue();
                                        animatedValue5.getClass();
                                        imageView4.setAlpha(((Float) animatedValue5).floatValue());
                                        break;
                                    default:
                                        int i16 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView5 = cleanScreenButton2.d;
                                        Object animatedValue6 = valueAnimator.getAnimatedValue();
                                        animatedValue6.getClass();
                                        imageView5.setAlpha(((Float) animatedValue6).floatValue());
                                        break;
                                }
                            }
                        });
                        valueAnimatorOfFloat3.setDuration(200L);
                        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
                        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j81
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                int i11 = i4;
                                CleanScreenButton cleanScreenButton2 = cleanScreenButton;
                                switch (i11) {
                                    case 0:
                                        int i12 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView = cleanScreenButton2.c;
                                        Object animatedValue = valueAnimator.getAnimatedValue();
                                        animatedValue.getClass();
                                        imageView.setScaleX(((Float) animatedValue).floatValue());
                                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                                        animatedValue2.getClass();
                                        imageView.setScaleY(((Float) animatedValue2).floatValue());
                                        break;
                                    case 1:
                                        int i13 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView2 = cleanScreenButton2.c;
                                        Object animatedValue3 = valueAnimator.getAnimatedValue();
                                        animatedValue3.getClass();
                                        imageView2.setAlpha(((Float) animatedValue3).floatValue());
                                        break;
                                    case 2:
                                        int i14 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView3 = cleanScreenButton2.d;
                                        Object animatedValue4 = valueAnimator.getAnimatedValue();
                                        animatedValue4.getClass();
                                        imageView3.setAlpha(((Float) animatedValue4).floatValue());
                                        break;
                                    case 3:
                                        int i15 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView4 = cleanScreenButton2.c;
                                        Object animatedValue5 = valueAnimator.getAnimatedValue();
                                        animatedValue5.getClass();
                                        imageView4.setAlpha(((Float) animatedValue5).floatValue());
                                        break;
                                    default:
                                        int i16 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView5 = cleanScreenButton2.d;
                                        Object animatedValue6 = valueAnimator.getAnimatedValue();
                                        animatedValue6.getClass();
                                        imageView5.setAlpha(((Float) animatedValue6).floatValue());
                                        break;
                                }
                            }
                        });
                        valueAnimatorOfFloat4.addListener(new l81(cleanScreenButton, i4));
                        valueAnimatorOfFloat4.setDuration(200L);
                        valueAnimatorOfFloat4.setInterpolator(linearInterpolator);
                        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j81
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                int i11 = i8;
                                CleanScreenButton cleanScreenButton2 = cleanScreenButton;
                                switch (i11) {
                                    case 0:
                                        int i12 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView = cleanScreenButton2.c;
                                        Object animatedValue = valueAnimator.getAnimatedValue();
                                        animatedValue.getClass();
                                        imageView.setScaleX(((Float) animatedValue).floatValue());
                                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                                        animatedValue2.getClass();
                                        imageView.setScaleY(((Float) animatedValue2).floatValue());
                                        break;
                                    case 1:
                                        int i13 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView2 = cleanScreenButton2.c;
                                        Object animatedValue3 = valueAnimator.getAnimatedValue();
                                        animatedValue3.getClass();
                                        imageView2.setAlpha(((Float) animatedValue3).floatValue());
                                        break;
                                    case 2:
                                        int i14 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView3 = cleanScreenButton2.d;
                                        Object animatedValue4 = valueAnimator.getAnimatedValue();
                                        animatedValue4.getClass();
                                        imageView3.setAlpha(((Float) animatedValue4).floatValue());
                                        break;
                                    case 3:
                                        int i15 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView4 = cleanScreenButton2.c;
                                        Object animatedValue5 = valueAnimator.getAnimatedValue();
                                        animatedValue5.getClass();
                                        imageView4.setAlpha(((Float) animatedValue5).floatValue());
                                        break;
                                    default:
                                        int i16 = CleanScreenButton.g;
                                        valueAnimator.getClass();
                                        ImageView imageView5 = cleanScreenButton2.d;
                                        Object animatedValue6 = valueAnimator.getAnimatedValue();
                                        animatedValue6.getClass();
                                        imageView5.setAlpha(((Float) animatedValue6).floatValue());
                                        break;
                                }
                            }
                        });
                        valueAnimatorOfFloat5.setDuration(100L);
                        valueAnimatorOfFloat5.setInterpolator(linearInterpolator);
                        Map map2 = y94.a;
                        if (y94.b()) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4).before(valueAnimatorOfFloat5);
                            animatorSet2.addListener(new l81(cleanScreenButton, i3));
                            cleanScreenButton.f = true;
                            gf8.e(animatorSet2, cleanScreenButton, R.id.tag_view_clean_screen_animator);
                        } else {
                            cleanScreenButton.f = true;
                            p pVar2 = new p();
                            gza gzaVar = new gza();
                            gzaVar.a(valueAnimatorOfFloat3);
                            gzaVar.a(valueAnimatorOfFloat4);
                            gzaVar.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                            Unit unit = Unit.a;
                            ArrayList arrayList = pVar2.b;
                            arrayList.add(gzaVar);
                            gza gzaVar2 = new gza();
                            gzaVar2.a(valueAnimatorOfFloat5);
                            arrayList.add(gzaVar2);
                            pVar2.f(ValueAnimatorSet$PlayMode.BATCH_SEQUENTIALLY);
                            pVar2.f2330i = new Function0() { // from class: k81
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i11 = i3;
                                    CleanScreenButton cleanScreenButton2 = cleanScreenButton;
                                    switch (i11) {
                                        case 0:
                                            cleanScreenButton2.f = false;
                                            break;
                                        default:
                                            cleanScreenButton2.f = false;
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            pVar2.g();
                        }
                    }
                    Function1 function1 = cleanScreenButton.onCheckClickListener;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(cleanScreenButton.a));
                    }
                    break;
                }
                break;
            case 5:
                w81 w81Var = (w81) obj;
                EditText editText = w81Var.f4470i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    w81Var.p();
                    break;
                }
                break;
            case 6:
                CmsSplashFullScreenAdActivity.closeAd$default((CmsSplashFullScreenAdActivity) obj, false, 1, null);
                break;
            case 7:
                ((ComponentButton) obj).a(view);
                break;
            case 8:
                ((ComponentFrameLayout) obj).a(view);
                break;
            case 9:
                ((ComponentGridView) obj).a(view);
                break;
            case 10:
                ((ComponentHorizontalScrollView) obj).a(view);
                break;
            case 11:
                ((ComponentImageView) obj).a(view);
                break;
            case 12:
                ((ComponentInduceClickView) obj).a(view);
                break;
            case 13:
                ((ComponentLinearLayout) obj).a(view);
                break;
            case 14:
                ((ComponentListView) obj).a(view);
                break;
            case 15:
                ((ComponentRelativeLayout) obj).a(view);
                break;
            case 16:
                ((ComponentScrollView) obj).a(view);
                break;
            case 17:
                ((ComponentTextView) obj).a(view);
                break;
            case 18:
                ((ComponentWebView) obj).a(view);
                break;
            case 19:
                ((w42) obj).dismiss();
                break;
            case 20:
                ((x42) obj).dismiss();
                break;
            case 21:
                int i11 = DeleteAccountActivity.H;
                ((DeleteAccountActivity) obj).finish();
                break;
            case 22:
                DeleteAccountReasonFragmentV2.v((DeleteAccountReasonFragmentV2) obj);
                break;
            case 23:
                int i12 = DeleteHistoryView.v;
                CheckBox checkBox = ((x7b) obj).q;
                checkBox.setChecked(!checkBox.isChecked());
                break;
            case 24:
                int i13 = DeleteLibraryView.u;
                CheckBox checkBox2 = ((z7b) obj).q;
                checkBox2.setChecked(!checkBox2.isChecked());
                break;
            case 25:
                int i14 = DeleteLibraryView2.v;
                CheckBox checkBox3 = ((lbb) obj).q;
                checkBox3.setChecked(!checkBox3.isChecked());
                break;
            case 26:
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) obj;
                if (!discoverCategoryFragmentV2.r) {
                    discoverCategoryFragmentV2.r = true;
                    ((wz3) discoverCategoryFragmentV2.k()).x.y(0);
                    ((wz3) discoverCategoryFragmentV2.k()).x.k(0);
                    discoverCategoryFragmentV2.O().x().stopScroll();
                    FrameLayout frameLayout = ((wz3) discoverCategoryFragmentV2.k()).v;
                    ViewGroup.LayoutParams layoutParams = ((wz3) discoverCategoryFragmentV2.k()).v.getLayoutParams();
                    layoutParams.height = ((wz3) discoverCategoryFragmentV2.k()).v.getMeasuredHeight();
                    frameLayout.setLayoutParams(layoutParams);
                    ((wz3) discoverCategoryFragmentV2.k()).t.setFloatingMode(true);
                    ViewParent parent = ((wz3) discoverCategoryFragmentV2.k()).t.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(((wz3) discoverCategoryFragmentV2.k()).t);
                    }
                    ((wz3) discoverCategoryFragmentV2.k()).u.addView(((wz3) discoverCategoryFragmentV2.k()).t);
                    FrameLayout frameLayout2 = ((wz3) discoverCategoryFragmentV2.k()).u;
                    frameLayout2.getClass();
                    frameLayout2.setVisibility(0);
                    DiscoverCategoryFilterStickyViewV2 discoverCategoryFilterStickyViewV2 = ((wz3) discoverCategoryFragmentV2.k()).s;
                    discoverCategoryFilterStickyViewV2.getClass();
                    discoverCategoryFilterStickyViewV2.setVisibility(8);
                    ((wz3) discoverCategoryFragmentV2.k()).t.setTranslationY(-((wz3) discoverCategoryFragmentV2.k()).t.getMeasuredHeight());
                    ((wz3) discoverCategoryFragmentV2.k()).t.setAlpha(0.0f);
                    ((wz3) discoverCategoryFragmentV2.k()).t.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).start();
                    break;
                }
                break;
            case 27:
                ((ps2) obj).a.invoke();
                break;
            case 28:
                ((t23) obj).t();
                break;
            default:
                ((qd3) obj).dismiss();
                break;
        }
    }

    public /* synthetic */ kg(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
