package com.crazymaple.reelshort.comic.view.refresh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.er8;
import defpackage.goa;
import defpackage.ho5;
import defpackage.kg1;
import defpackage.si5;
import defpackage.w7b;
import defpackage.z02;
import defpackage.z69;
import defpackage.zq8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/crazymaple/reelshort/comic/view/refresh/ComicRefreshView;", "Lcom/scwang/smart/refresh/layout/simple/SimpleComponent;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isHeader", "()Z", "setHeader", "(Z)V", "", "e", "I", "getFullHeight", "()I", "fullHeight", "f", "getLoadingHeight", "setLoadingHeight", "(I)V", "loadingHeight", "Lho5;", "g", "Lho5;", "getBinding", "()Lho5;", "binding", "h", "isEmptyView", "setEmptyView", "Ler8;", "i", "Ler8;", "getRefreshKernel", "()Ler8;", "setRefreshKernel", "(Ler8;)V", "refreshKernel", "module_comic"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ComicRefreshView extends SimpleComponent {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isHeader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int fullHeight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int loadingHeight;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ho5 binding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isEmptyView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public er8 refreshKernel;

    public ComicRefreshView(Context context) {
        super(context, null, 0);
        this.isHeader = true;
        int iF = z69.f();
        this.fullHeight = iF;
        this.loadingHeight = goa.e(88.0f);
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.layout_comic_book_refresh, this, true);
        setLayoutParams(new SmartRefreshLayout.LayoutParams(iF));
        w7bVarC.getClass();
        this.binding = (ho5) w7bVarC;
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
        int i2 = kg1.$EnumSwitchMapping$0[refreshState2.ordinal()];
        ho5 ho5Var = this.binding;
        switch (i2) {
            case 1:
                if (this.isHeader) {
                    LottieAnimationView lottieAnimationView = ho5Var.t;
                    lottieAnimationView.getClass();
                    if (lottieAnimationView.getVisibility() != 0 && !this.isEmptyView && (er8Var = this.refreshKernel) != null && (zq8Var = ((SmartRefreshLayout) ((si5) er8Var).b).v0) != null && (view = zq8Var.a) != null) {
                        view.setAlpha(0.0f);
                    }
                }
                break;
            case 2:
                if (!this.isHeader) {
                    LottieAnimationView lottieAnimationView2 = ho5Var.t;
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
                ho5Var.s.setAlpha(1.0f);
                ho5Var.r.setAlpha(1.0f);
                ho5Var.w.setAlpha(1.0f);
                break;
            default:
                ho5Var.s.setAlpha(0.0f);
                ho5Var.r.setAlpha(0.0f);
                ho5Var.w.setAlpha(0.0f);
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
    public final ho5 getBinding() {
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
                int i2 = kg1.$EnumSwitchMapping$0[smartRefreshLayout.getState().ordinal()];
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
        ho5 ho5Var = this.binding;
        LottieAnimationView lottieAnimationView = ho5Var.t;
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(8);
        Group group = ho5Var.q;
        group.getClass();
        group.setVisibility(0);
        ho5Var.t.h();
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
        this.isEmptyView = false;
        ho5 ho5Var = this.binding;
        LottieAnimationView lottieAnimationView = ho5Var.t;
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(0);
        ho5Var.t.i();
        Group group = ho5Var.q;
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
}
