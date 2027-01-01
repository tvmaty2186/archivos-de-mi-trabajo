package com.newleaf.app.android.victor.player.ad.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.player.ad.CommonVideoCardData;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.util.c;
import defpackage.a5;
import defpackage.b46;
import defpackage.bbb;
import defpackage.c0;
import defpackage.c81;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.goa;
import defpackage.ib;
import defpackage.if5;
import defpackage.j72;
import defpackage.jr0;
import defpackage.li1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pq;
import defpackage.px8;
import defpackage.u81;
import defpackage.v69;
import defpackage.wq8;
import defpackage.x94;
import defpackage.xw5;
import defpackage.y02;
import defpackage.ya;
import defpackage.z69;
import defpackage.zg0;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR#\u0010\u0016\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/view/CommonVideoCardView;", "Lcom/newleaf/app/android/victor/player/ad/view/BaseVideoCardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/newleaf/app/android/victor/player/view/h;", "getPlayerViewModel", "()Lcom/newleaf/app/android/victor/player/view/h;", "Lcom/newleaf/app/android/victor/player/ad/CommonVideoCardData;", "item", "", "setButtonBackground", "(Lcom/newleaf/app/android/victor/player/ad/CommonVideoCardData;)V", "Lif5;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lif5;", "mBinding", "Lxw5;", "t", "getMLoadingDialog", "()Lxw5;", "mLoadingDialog", "u", "Lcom/newleaf/app/android/victor/player/ad/CommonVideoCardData;", "getItem", "()Lcom/newleaf/app/android/victor/player/ad/CommonVideoCardData;", "setItem", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CommonVideoCardView extends BaseVideoCardView {
    public static final /* synthetic */ int v = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy mLoadingDialog;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public CommonVideoCardData item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonVideoCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = a.b(new a5(this, 11));
        this.mLoadingDialog = a.b(new ib(context, 4));
    }

    private final if5 getMBinding() {
        return (if5) this.mBinding.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final xw5 getMLoadingDialog() {
        return (xw5) this.mLoadingDialog.getValue();
    }

    private final h getPlayerViewModel() {
        AppCompatActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        ebb viewModelStore = activity.getViewModelStore();
        bbb defaultViewModelProviderFactory = activity.getDefaultViewModelProviderFactory();
        cw1 defaultViewModelCreationExtras = activity.getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        c81 c81VarA = wq8.a(h.class);
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName != null) {
            return (h) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        }
        zg0.p("Local and anonymous classes can not be ViewModels");
        return null;
    }

    private final void setButtonBackground(CommonVideoCardData item) {
        String button_background_img = item.getButton_background_img();
        AppCompatImageView appCompatImageView = getMBinding().s;
        appCompatImageView.getClass();
        AppCompatTextView appCompatTextView = getMBinding().w;
        appCompatTextView.getClass();
        n(button_background_img, appCompatImageView, appCompatTextView);
    }

    public static Unit u(CommonVideoCardView commonVideoCardView, CommonVideoCardData commonVideoCardData) {
        commonVideoCardView.k("ori_btn_click");
        commonVideoCardView.c();
        h playerViewModel = commonVideoCardView.getPlayerViewModel();
        EpisodeEntity episodeEntity = playerViewModel != null ? playerViewModel.F : null;
        Lazy lazy = c.a;
        pa2 pa2Var = ow2.a;
        c.b(b46.a, null, new CommonVideoCardView$initView$3$1(commonVideoCardData, episodeEntity, playerViewModel, commonVideoCardView, null), 5);
        return Unit.a;
    }

    public static Unit v(CommonVideoCardView commonVideoCardView, CommonVideoCardData commonVideoCardData, int i2) {
        commonVideoCardData.getClass();
        commonVideoCardView.item = commonVideoCardData;
        commonVideoCardView.setCountdownValue(i2);
        commonVideoCardView.g();
        commonVideoCardView.m();
        j72 j72Var = commonVideoCardView.getMBinding().r;
        j72Var.getClass();
        commonVideoCardView.p(j72Var);
        return Unit.a;
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void f(v69 v69Var) {
        v69Var.getClass();
        post(new u81(this, 5));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b2  */
    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void g() {
        Object objH;
        ImageView imageView = getMBinding().v.r;
        imageView.getClass();
        imageView.setVisibility(8);
        int i2 = 0;
        x(false);
        CommonVideoCardData commonVideoCardData = this.item;
        if (commonVideoCardData == null) {
            FrameLayout frameLayout = getMBinding().t;
            frameLayout.getClass();
            frameLayout.setVisibility(0);
            getMBinding().u.i();
            return;
        }
        if (getMBinding().u.e.j()) {
            getMBinding().u.h();
        }
        FrameLayout frameLayout2 = getMBinding().t;
        frameLayout2.getClass();
        frameLayout2.setVisibility(8);
        Set set = x94.a;
        String background_img = commonVideoCardData.getBackground_img();
        AppCompatImageView appCompatImageView = getMBinding().q;
        appCompatImageView.getClass();
        x94.g(background_img, appCompatImageView, null, null, null, null, false, false, false, null, 8188);
        ImageView imageView2 = getMBinding().v.q;
        imageView2.getClass();
        imageView2.setVisibility(8);
        ImageView imageView3 = getMBinding().v.q;
        imageView3.getClass();
        jr0.L(new li1(this, i2), imageView3);
        AppCompatTextView appCompatTextView = getMBinding().w;
        String button_text = commonVideoCardData.getButton_text();
        if (button_text == null) {
            button_text = "";
        }
        appCompatTextView.setText(button_text);
        String button_text_color = commonVideoCardData.getButton_text_color();
        if (button_text_color == null) {
            button_text_color = "#401A06";
        } else {
            if (button_text_color.length() <= 0) {
                button_text_color = null;
            }
            if (button_text_color == null) {
                button_text_color = "#401A06";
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
            objH = Integer.valueOf(Color.parseColor("#401A06"));
        }
        getMBinding().w.setTextColor(((Number) objH).intValue());
        setButtonBackground(commonVideoCardData);
        goa.n(new c0(29, this, commonVideoCardData), getMBinding().w);
    }

    @Nullable
    public final CommonVideoCardData getItem() {
        return this.item;
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void h() {
        ImageView imageView = getMBinding().v.q;
        imageView.getClass();
        goa.s(imageView);
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void i() {
        super.i();
        s();
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void j() {
        super.j();
        if (this.item != null) {
            j72 j72Var = getMBinding().r;
            j72Var.getClass();
            p(j72Var);
        }
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void o() {
        super.o();
        if (this.item != null) {
            j72 j72Var = getMBinding().r;
            j72Var.getClass();
            p(j72Var);
        } else {
            com.newleaf.app.android.victor.player.ad.d videoCardManager = getVideoCardManager();
            if (videoCardManager != null) {
                videoCardManager.D(getCacheData(), new ya(this, 5), new li1(this, 1));
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        x(true);
    }

    public final void setItem(@Nullable CommonVideoCardData commonVideoCardData) {
        this.item = commonVideoCardData;
    }

    public final void x(boolean z) {
        ViewGroup.LayoutParams layoutParams = getMBinding().q.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        if (z69.c) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
            layoutParams2.G = "W,375:726";
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
            layoutParams2.G = null;
        }
        getMBinding().q.setLayoutParams(layoutParams2);
        if (z) {
            requestLayout();
            getMBinding().d.requestLayout();
        }
    }
}
