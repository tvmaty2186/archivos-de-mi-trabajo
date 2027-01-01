package com.newleaf.app.android.victor.player.ad.view;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.RewardVideoCardContent;
import com.newleaf.app.android.victor.player.ad.RewardVideoCardData;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.cd1;
import defpackage.goa;
import defpackage.j72;
import defpackage.jr0;
import defpackage.mf5;
import defpackage.nw7;
import defpackage.of5;
import defpackage.px8;
import defpackage.qx1;
import defpackage.qy9;
import defpackage.rx1;
import defpackage.sy0;
import defpackage.u8b;
import defpackage.v69;
import defpackage.vy8;
import defpackage.wf4;
import defpackage.x3b;
import defpackage.x94;
import defpackage.xx1;
import defpackage.xxa;
import defpackage.y02;
import defpackage.ya;
import defpackage.yy8;
import defpackage.yz7;
import defpackage.z69;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/view/RewardVideoCardView;", "Lcom/newleaf/app/android/victor/player/ad/view/BaseVideoCardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lmf5;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lmf5;", "mBinding", "Lcom/newleaf/app/android/victor/player/ad/RewardVideoCardContent;", "t", "Lcom/newleaf/app/android/victor/player/ad/RewardVideoCardContent;", "getItem", "()Lcom/newleaf/app/android/victor/player/ad/RewardVideoCardContent;", "setItem", "(Lcom/newleaf/app/android/victor/player/ad/RewardVideoCardContent;)V", "item", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardVideoCardView extends BaseVideoCardView {
    public static final /* synthetic */ int v = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public RewardVideoCardContent item;
    public boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardVideoCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = a.b(new nw7(this, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final mf5 getMBinding() {
        return (mf5) this.mBinding.getValue();
    }

    public static Unit u(RewardVideoCardView rewardVideoCardView, RewardVideoCardContent rewardVideoCardContent, int i2) {
        rewardVideoCardContent.getClass();
        rewardVideoCardView.item = rewardVideoCardContent;
        rewardVideoCardView.setCountdownValue(i2);
        rewardVideoCardView.g();
        rewardVideoCardView.m();
        j72 j72Var = rewardVideoCardView.getMBinding().u;
        j72Var.getClass();
        rewardVideoCardView.p(j72Var);
        return Unit.a;
    }

    public static void z(RewardVideoCardView rewardVideoCardView, View view, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i2) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) != 0) {
            num3 = null;
        }
        if ((i2 & 16) != 0) {
            num4 = null;
        }
        if ((i2 & 32) != 0) {
            num5 = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        if (num != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = num.intValue();
        }
        if (num2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = num2.intValue();
        }
        if (num3 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = num3.intValue();
        }
        if (num4 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = num4.intValue();
        }
        if (num5 != null) {
            int iIntValue = num5.intValue();
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iIntValue;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = iIntValue;
            layoutParams2.setMarginStart(iIntValue);
            layoutParams2.setMarginEnd(iIntValue);
        }
        view.setLayoutParams(layoutParams2);
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void f(v69 v69Var) {
        v69Var.getClass();
        post(new yz7(this, 13));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0105  */
    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void g() {
        Object objH;
        Integer numValueOf = Integer.valueOf(R.drawable.bg_transparent);
        ImageView imageView = getMBinding().A.r;
        imageView.getClass();
        imageView.setVisibility(8);
        y();
        w();
        RewardVideoCardContent rewardVideoCardContent = this.item;
        if (rewardVideoCardContent == null) {
            getMBinding().y.i();
            return;
        }
        if (getMBinding().y.e.j()) {
            getMBinding().y.h();
        }
        FrameLayout frameLayout = getMBinding().x;
        frameLayout.getClass();
        frameLayout.setVisibility(8);
        int i2 = 0;
        this.u = false;
        View view = getMBinding().E;
        view.getClass();
        view.setVisibility(0);
        Set set = x94.a;
        String background_img = rewardVideoCardContent.getBackground_img();
        AppCompatImageView appCompatImageView = getMBinding().q;
        appCompatImageView.getClass();
        x94.g(background_img, appCompatImageView, numValueOf, numValueOf, new wf4(this, 3), null, false, false, false, null, 8032);
        String button_background_img = rewardVideoCardContent.getButton_background_img();
        AppCompatImageView appCompatImageView2 = getMBinding().v;
        appCompatImageView2.getClass();
        AppCompatTextView appCompatTextView = getMBinding().s;
        appCompatTextView.getClass();
        n(button_background_img, appCompatImageView2, appCompatTextView);
        String title = rewardVideoCardContent.getTitle();
        if (title != null) {
            if (title.length() <= 0) {
                title = null;
            }
            if (title != null) {
                getMBinding().C.setText(title);
            }
        }
        AppCompatTextView appCompatTextView2 = getMBinding().D;
        String coinText = rewardVideoCardContent.getCoinText();
        if (coinText == null) {
            coinText = "";
        }
        appCompatTextView2.setText(coinText);
        String subtitle = rewardVideoCardContent.getSubtitle();
        if (subtitle != null) {
            if (subtitle.length() <= 0) {
                subtitle = null;
            }
            if (subtitle != null) {
                getMBinding().B.setText(subtitle);
            }
        }
        AppCompatTextView appCompatTextView3 = getMBinding().s;
        String button_text = rewardVideoCardContent.getButton_text();
        if (button_text == null) {
            button_text = "";
        }
        appCompatTextView3.setText(button_text);
        AppCompatTextView appCompatTextView4 = getMBinding().s;
        String button_text_color = rewardVideoCardContent.getButton_text_color();
        if (button_text_color == null) {
            button_text_color = "#531F13";
        } else {
            if (button_text_color.length() <= 0) {
                button_text_color = null;
            }
            if (button_text_color == null) {
                button_text_color = "#531F13";
            }
        }
        if (!d.y(button_text_color, SubSlotAdStatusManager.SPLIT_S, false)) {
            button_text_color = SubSlotAdStatusManager.SPLIT_S.concat(button_text_color);
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Integer.valueOf(Color.parseColor(button_text_color)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m809exceptionOrNullimpl(objH) != null) {
            objH = Integer.valueOf(Color.parseColor("#531F13"));
        }
        appCompatTextView4.setTextColor(((Number) objH).intValue());
        ImageView imageView2 = getMBinding().A.q;
        imageView2.getClass();
        imageView2.setVisibility(8);
        ImageView imageView3 = getMBinding().A.q;
        imageView3.getClass();
        jr0.L(new yy8(this, i2), imageView3);
        AppCompatTextView appCompatTextView5 = getMBinding().s;
        appCompatTextView5.getClass();
        jr0.L(new yy8(this, 1), appCompatTextView5);
        ArrayList arrayList = new ArrayList();
        List<RewardVideoCardData> taskCarousel = rewardVideoCardContent.getTaskCarousel();
        if (taskCarousel != null) {
            for (RewardVideoCardData rewardVideoCardData : taskCarousel) {
                String moduleName = rewardVideoCardData.getModuleName();
                Lazy lazy = qy9.a;
                if (moduleName == null) {
                    moduleName = "";
                }
                String taskName = rewardVideoCardData.getTaskName();
                if (taskName == null) {
                    taskName = "";
                }
                Integer coins = rewardVideoCardData.getCoins();
                arrayList.add(new vy8(moduleName, taskName, coins != null ? String.valueOf(coins.intValue()) : null));
            }
        }
        getMBinding().z.setItems(arrayList);
        if (xxa.a.n0()) {
            getMBinding().t.setImageResource(R.drawable.icon_video_card_reward_head_bonus);
        } else {
            getMBinding().t.setImageResource(R.drawable.icon_video_card_reward_head_coins);
        }
        ConstraintLayout constraintLayout = getMBinding().r;
        ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#8B2C00"), 0.0f), new qx1(Color.parseColor("#3F1100"), 0.2f), new qx1(Color.parseColor("#1D0606"), 0.4f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
        constraintLayout.setBackground(new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), goa.e(16.0f), new rx1(cd1.k(new qx1(Color.parseColor("#FFCF8C"), 0.0f), new qx1(0, 1.0f)), customBackgroundLinearDrawable$Angle), goa.e(1.0f), 0.0f, null, 0.0f, 0.0f, 496));
    }

    @Nullable
    public final RewardVideoCardContent getItem() {
        return this.item;
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void h() {
        ImageView imageView = getMBinding().A.q;
        imageView.getClass();
        goa.s(imageView);
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void i() {
        Handler mainHandler;
        super.i();
        s();
        RewardVideoCardSlideItemView rewardVideoCardSlideItemView = getMBinding().z;
        rewardVideoCardSlideItemView.g = true;
        AnimatorSet animatorSet = rewardVideoCardSlideItemView.d;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        sy0 sy0Var = rewardVideoCardSlideItemView.f;
        if (sy0Var == null || (mainHandler = AppConfig.INSTANCE.getMainHandler()) == null) {
            return;
        }
        mainHandler.removeCallbacks(sy0Var);
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void j() {
        super.j();
        if (this.item != null) {
            j72 j72Var = getMBinding().u;
            j72Var.getClass();
            p(j72Var);
        }
        RewardVideoCardSlideItemView rewardVideoCardSlideItemView = getMBinding().z;
        if (rewardVideoCardSlideItemView.g) {
            rewardVideoCardSlideItemView.g = false;
            AnimatorSet animatorSet = rewardVideoCardSlideItemView.d;
            if (animatorSet != null) {
                animatorSet.resume();
                return;
            }
            sy0 sy0Var = rewardVideoCardSlideItemView.f;
            if (sy0Var == null) {
                rewardVideoCardSlideItemView.k();
                return;
            }
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler != null) {
                mainHandler.postDelayed(sy0Var, 2000L);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void o() {
        super.o();
        if (this.item != null) {
            j72 j72Var = getMBinding().u;
            j72Var.getClass();
            p(j72Var);
        } else {
            com.newleaf.app.android.victor.player.ad.d videoCardManager = getVideoCardManager();
            if (videoCardManager != null) {
                videoCardManager.F(getCacheData(), new ya(this, 27), new yy8(this, 2));
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        x();
    }

    public final void setItem(@Nullable RewardVideoCardContent rewardVideoCardContent) {
        this.item = rewardVideoCardContent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0149  */
    public final void w() {
        int i2 = 0;
        if (z69.c) {
            Context context = getContext();
            context.getClass();
            if (u8b.o(context)) {
                ConstraintLayout constraintLayout = getMBinding().r;
                constraintLayout.getClass();
                z(this, constraintLayout, Integer.valueOf(z69.a(343.0f)), null, Integer.valueOf(z69.a(164.0f)), Integer.valueOf(z69.a(16.0f)), null, 36);
                AppCompatImageView appCompatImageView = getMBinding().t;
                appCompatImageView.getClass();
                z(this, appCompatImageView, Integer.valueOf(z69.a(240.0f)), Integer.valueOf(z69.a(140.0f)), null, null, null, 56);
                AppCompatTextView appCompatTextView = getMBinding().C;
                appCompatTextView.getClass();
                z(this, appCompatTextView, null, null, Integer.valueOf(z69.a(60.0f)), null, null, 54);
                AppCompatTextView appCompatTextView2 = getMBinding().D;
                appCompatTextView2.getClass();
                z(this, appCompatTextView2, null, null, Integer.valueOf(z69.a(77.0f)), null, null, 54);
                AppCompatImageView appCompatImageView2 = getMBinding().w;
                appCompatImageView2.getClass();
                z(this, appCompatImageView2, Integer.valueOf(z69.a(311.0f)), Integer.valueOf(z69.a(10.0f)), Integer.valueOf(z69.a(16.0f)), null, null, 48);
                AppCompatTextView appCompatTextView3 = getMBinding().B;
                appCompatTextView3.getClass();
                z(this, appCompatTextView3, null, null, Integer.valueOf(z69.a(12.0f)), null, null, 54);
                AppCompatImageView appCompatImageView3 = getMBinding().v;
                appCompatImageView3.getClass();
                z(this, appCompatImageView3, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f)), 8);
                AppCompatTextView appCompatTextView4 = getMBinding().s;
                appCompatTextView4.getClass();
                z(this, appCompatTextView4, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f)), 8);
            } else {
                ConstraintLayout constraintLayout2 = getMBinding().r;
                constraintLayout2.getClass();
                z(this, constraintLayout2, Integer.valueOf(z69.a(453.0f)), null, Integer.valueOf(z69.a(208.0f)), Integer.valueOf(z69.a(16.0f)), null, 36);
                AppCompatImageView appCompatImageView4 = getMBinding().t;
                appCompatImageView4.getClass();
                z(this, appCompatImageView4, Integer.valueOf(z69.a(299.0f)), Integer.valueOf(z69.a(173.0f)), null, null, null, 56);
                AppCompatTextView appCompatTextView5 = getMBinding().C;
                appCompatTextView5.getClass();
                z(this, appCompatTextView5, null, null, Integer.valueOf(z69.a(96.0f)), null, null, 54);
                AppCompatTextView appCompatTextView6 = getMBinding().D;
                appCompatTextView6.getClass();
                z(this, appCompatTextView6, null, null, Integer.valueOf(z69.a(123.0f)), null, null, 54);
                AppCompatImageView appCompatImageView5 = getMBinding().w;
                appCompatImageView5.getClass();
                z(this, appCompatImageView5, Integer.valueOf(z69.a(311.0f)), Integer.valueOf(z69.a(10.0f)), Integer.valueOf(z69.a(16.0f)), null, null, 48);
                AppCompatTextView appCompatTextView7 = getMBinding().B;
                appCompatTextView7.getClass();
                z(this, appCompatTextView7, null, null, Integer.valueOf(z69.a(16.0f)), null, null, 54);
                AppCompatImageView appCompatImageView6 = getMBinding().v;
                appCompatImageView6.getClass();
                z(this, appCompatImageView6, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(24.0f)), Integer.valueOf(z69.a(16.0f)), 8);
                AppCompatTextView appCompatTextView8 = getMBinding().s;
                appCompatTextView8.getClass();
                z(this, appCompatTextView8, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(24.0f)), Integer.valueOf(z69.a(16.0f)), 8);
            }
        } else {
            ConstraintLayout constraintLayout3 = getMBinding().r;
            constraintLayout3.getClass();
            z(this, constraintLayout3, Integer.valueOf(z69.a(343.0f)), null, Integer.valueOf(z69.a(164.0f)), Integer.valueOf(z69.a(16.0f)), null, 36);
            AppCompatImageView appCompatImageView7 = getMBinding().t;
            appCompatImageView7.getClass();
            z(this, appCompatImageView7, Integer.valueOf(z69.a(240.0f)), Integer.valueOf(z69.a(140.0f)), null, null, null, 56);
            AppCompatTextView appCompatTextView9 = getMBinding().C;
            appCompatTextView9.getClass();
            z(this, appCompatTextView9, null, null, Integer.valueOf(z69.a(60.0f)), null, null, 54);
            AppCompatTextView appCompatTextView10 = getMBinding().D;
            appCompatTextView10.getClass();
            z(this, appCompatTextView10, null, null, Integer.valueOf(z69.a(77.0f)), null, null, 54);
            AppCompatImageView appCompatImageView8 = getMBinding().w;
            appCompatImageView8.getClass();
            z(this, appCompatImageView8, Integer.valueOf(z69.a(311.0f)), Integer.valueOf(z69.a(10.0f)), Integer.valueOf(z69.a(16.0f)), null, null, 48);
            AppCompatTextView appCompatTextView11 = getMBinding().B;
            appCompatTextView11.getClass();
            z(this, appCompatTextView11, null, null, Integer.valueOf(z69.a(12.0f)), null, null, 54);
            AppCompatImageView appCompatImageView9 = getMBinding().v;
            appCompatImageView9.getClass();
            z(this, appCompatImageView9, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f)), 8);
            AppCompatTextView appCompatTextView12 = getMBinding().s;
            appCompatTextView12.getClass();
            z(this, appCompatTextView12, 0, Integer.valueOf(z69.a(48.0f)), null, Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f)), 8);
        }
        RewardVideoCardSlideItemView rewardVideoCardSlideItemView = getMBinding().z;
        rewardVideoCardSlideItemView.getClass();
        z(this, rewardVideoCardSlideItemView, null, Integer.valueOf(z69.a(200.0f)), Integer.valueOf(z69.a(35.0f)), null, null, 50);
        RewardVideoCardSlideItemView rewardVideoCardSlideItemView2 = getMBinding().z;
        of5 of5Var = rewardVideoCardSlideItemView2.j;
        if (of5Var != null) {
            rewardVideoCardSlideItemView2.g(of5Var);
        }
        ArrayList arrayList = rewardVideoCardSlideItemView2.f2173h;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            of5 of5Var2 = ((vy8) obj).d;
            if (of5Var2 != null) {
                rewardVideoCardSlideItemView2.g(of5Var2);
            }
        }
        rewardVideoCardSlideItemView2.requestLayout();
        rewardVideoCardSlideItemView2.postInvalidate();
    }

    public final void x() {
        y();
        w();
        requestLayout();
        getMBinding().d.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final void y() {
        float f;
        if (z69.c) {
            Context context = getContext();
            context.getClass();
            if (u8b.o(context)) {
                f = 0.56f;
            } else {
                f = 0.88f;
            }
        } else {
            f = 0.56f;
        }
        if (this.u) {
            View view = getMBinding().E;
            view.getClass();
            view.setVisibility(8);
        } else {
            View view2 = getMBinding().E;
            view2.getClass();
            view2.setVisibility(0);
        }
        getMBinding().E.setBackground(new x3b(f));
    }
}
