package com.crazymaple.reelshort.novel.widget.refresh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.ea7;
import defpackage.er8;
import defpackage.goa;
import defpackage.hp5;
import defpackage.pq1;
import defpackage.si5;
import defpackage.w7b;
import defpackage.z02;
import defpackage.z69;
import defpackage.zq8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b&\u0018\u00002\u00020\u00012\u00020\u0002R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010%\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0005\u001a\u0004\b%\u0010\u0007\"\u0004\b&\u0010\tR*\u0010(\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0005\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\tR\"\u0010+\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0005\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\t¨\u0006-"}, d2 = {"Lcom/crazymaple/reelshort/novel/widget/refresh/NovelRefreshView;", "Lcom/scwang/smart/refresh/layout/simple/SimpleComponent;", "Lyq8;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isHeader", "()Z", "setHeader", "(Z)V", "", "e", "I", "getFullHeight", "()I", "fullHeight", "f", "getLoadingHeight", "setLoadingHeight", "(I)V", "loadingHeight", "Lhp5;", "g", "Lhp5;", "getBinding", "()Lhp5;", "binding", "Ler8;", "h", "Ler8;", "getRefreshKernel", "()Ler8;", "setRefreshKernel", "(Ler8;)V", "refreshKernel", "value", "i", "isShowTopFront", "setShowTopFront", "j", "isDart", "setDart", CampaignEx.JSON_KEY_AD_K, "isEmptyView", "setEmptyView", "module_novel"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NovelRefreshView extends SimpleComponent {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isHeader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int fullHeight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int loadingHeight;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final hp5 binding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public er8 refreshKernel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean isShowTopFront;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isDart;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isEmptyView;
    public String l;
    public final String m;
    public final String n;

    public NovelRefreshView(Context context) {
        super(context, null, 0);
        this.isHeader = true;
        int iE = goa.e(72.0f) + z69.f();
        this.fullHeight = iE;
        this.loadingHeight = goa.e(88.0f);
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.layout_novel_book_refresh, this, true);
        setLayoutParams(new SmartRefreshLayout.LayoutParams(iE));
        w7bVarC.getClass();
        this.binding = (hp5) w7bVarC;
        this.isShowTopFront = true;
        this.isDart = true;
        this.l = "";
        this.m = "novel_loading_light.json";
        this.n = "novel_loading_night.json";
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.ze7
    public final void b(SmartRefreshLayout smartRefreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        er8 er8Var;
        zq8 zq8Var;
        View view;
        er8 er8Var2;
        zq8 zq8Var2;
        View view2;
        zq8 zq8Var3;
        View view3;
        refreshState.getClass();
        refreshState2.getClass();
        super.b(smartRefreshLayout, refreshState, refreshState2);
        int i2 = ea7.$EnumSwitchMapping$0[refreshState2.ordinal()];
        hp5 hp5Var = this.binding;
        switch (i2) {
            case 1:
                if (this.isHeader) {
                    LottieAnimationView lottieAnimationView = hp5Var.t;
                    lottieAnimationView.getClass();
                    if (lottieAnimationView.getVisibility() != 0 && !this.isEmptyView && (er8Var = this.refreshKernel) != null && (zq8Var = ((SmartRefreshLayout) ((si5) er8Var).b).v0) != null && (view = zq8Var.a) != null) {
                        view.setAlpha(0.0f);
                    }
                }
                break;
            case 2:
                if (!this.isHeader) {
                    LottieAnimationView lottieAnimationView2 = hp5Var.t;
                    lottieAnimationView2.getClass();
                    if (lottieAnimationView2.getVisibility() != 0 && !this.isEmptyView && (er8Var2 = this.refreshKernel) != null && (zq8Var2 = ((SmartRefreshLayout) ((si5) er8Var2).b).v0) != null && (view2 = zq8Var2.a) != null) {
                        view2.setAlpha(0.0f);
                    }
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                hp5Var.v.setAlpha(this.isShowTopFront ? 1.0f : 0.5f);
                break;
            default:
                hp5Var.v.setAlpha(1.0f);
                er8 er8Var3 = this.refreshKernel;
                if (er8Var3 != null && (zq8Var3 = ((SmartRefreshLayout) ((si5) er8Var3).b).v0) != null && (view3 = zq8Var3.a) != null) {
                    view3.setAlpha(1.0f);
                    break;
                }
                break;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.yq8
    public final void e(er8 er8Var, int i2, int i3) {
        er8Var.getClass();
        super.e(er8Var, i2, i3);
        this.refreshKernel = er8Var;
    }

    @NotNull
    public final hp5 getBinding() {
        return this.binding;
    }

    public final int getFullHeight() {
        return this.fullHeight;
    }

    public final int getLoadingHeight() {
        return this.loadingHeight;
    }

    @Nullable
    public final er8 getRefreshKernel() {
        return this.refreshKernel;
    }

    public final void j() {
        er8 er8Var = this.refreshKernel;
        if (er8Var != null) {
            ((si5) er8Var).v(0, false);
        }
        if (getParent() instanceof SmartRefreshLayout) {
            ViewParent parent = getParent();
            SmartRefreshLayout smartRefreshLayout = parent instanceof SmartRefreshLayout ? (SmartRefreshLayout) parent : null;
            if (smartRefreshLayout != null) {
                int i2 = ea7.$EnumSwitchMapping$0[smartRefreshLayout.getState().ordinal()];
                if (i2 == 1) {
                    smartRefreshLayout.t(0, true, null);
                    return;
                }
                if (i2 == 2) {
                    smartRefreshLayout.q(0, true, false);
                    return;
                }
                er8 er8Var2 = this.refreshKernel;
                if (er8Var2 != null) {
                    ((si5) er8Var2).F(RefreshState.None);
                }
            }
        }
    }

    public final void k() {
        this.isEmptyView = false;
        hp5 hp5Var = this.binding;
        LottieAnimationView lottieAnimationView = hp5Var.t;
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(8);
        Group group = hp5Var.q;
        group.getClass();
        group.setVisibility(0);
        hp5Var.t.h();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int i2 = layoutParams.height;
            int i3 = this.fullHeight;
            if (i2 != i3) {
                layoutParams.height = i3;
                setLayoutParams(layoutParams);
                er8 er8Var = this.refreshKernel;
                if (er8Var != null) {
                    ((si5) er8Var).E(this);
                }
            }
        }
    }

    public final void l() {
        hp5 hp5Var = this.binding;
        hp5Var.w.setTextColor(pq1.getColor(getContext(), R.color.texticon_primary));
        hp5Var.r.setColorFilter(pq1.getColor(getContext(), R.color.texticon_primary));
        String str = this.l;
        String str2 = this.n;
        if (Intrinsics.b(str, str2)) {
            return;
        }
        hp5Var.t.setAnimation(str2);
        hp5Var.t.i();
        this.l = str2;
    }

    public final void m() {
        this.isEmptyView = false;
        hp5 hp5Var = this.binding;
        LottieAnimationView lottieAnimationView = hp5Var.t;
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(0);
        hp5Var.t.i();
        Group group = hp5Var.q;
        group.getClass();
        group.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int i2 = layoutParams.height;
            int i3 = this.loadingHeight;
            if (i2 != i3) {
                layoutParams.height = i3;
                setLayoutParams(layoutParams);
                er8 er8Var = this.refreshKernel;
                if (er8Var != null) {
                    ((si5) er8Var).E(this);
                }
            }
        }
    }

    public final void n() {
        if (this.isDart) {
            l();
            return;
        }
        hp5 hp5Var = this.binding;
        AppCompatTextView appCompatTextView = hp5Var.w;
        LottieAnimationView lottieAnimationView = hp5Var.t;
        appCompatTextView.setTextColor(pq1.getColor(getContext(), R.color.novel_texticon_primary));
        hp5Var.r.setColorFilter(pq1.getColor(getContext(), R.color.novel_texticon_primary));
        String str = this.l;
        String str2 = this.m;
        if (Intrinsics.b(str, str2)) {
            return;
        }
        lottieAnimationView.setAnimation(str2);
        lottieAnimationView.i();
        this.l = str2;
    }

    public final void setDart(boolean z) {
        this.isDart = z;
        n();
    }

    public final void setEmptyView(boolean z) {
        this.isEmptyView = z;
    }

    public final void setHeader(boolean z) {
        this.isHeader = z;
    }

    public final void setLoadingHeight(int i2) {
        this.loadingHeight = i2;
    }

    public final void setRefreshKernel(@Nullable er8 er8Var) {
        this.refreshKernel = er8Var;
    }

    public final void setShowTopFront(boolean z) {
        this.isShowTopFront = z;
        AppCompatImageView appCompatImageView = this.binding.s;
        appCompatImageView.getClass();
        appCompatImageView.setVisibility(z ? 0 : 8);
        if (z) {
            l();
        } else {
            n();
        }
    }
}
