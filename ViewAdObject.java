package io.bidmachine;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.az5;
import defpackage.eb0;
import defpackage.md;
import defpackage.pra;
import defpackage.rra;
import defpackage.rya;
import defpackage.u5b;
import defpackage.ve;
import defpackage.wra;
import io.bidmachine.AdRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ViewAdObject<AdRequestType extends AdRequest<AdRequestType, ?, UnifiedAdRequestParamsType>, UnifiedAdType extends wra, UnifiedAdRequestParamsType extends pra> extends AdObjectImpl<AdRequestType, md, UnifiedAdType, rra, UnifiedAdRequestParamsType> {

    @Nullable
    View adView;
    private int height;

    @NonNull
    private MeasureMode heightMeasureMode;
    private int width;

    @NonNull
    private MeasureMode widthMeasureMode;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum MeasureMode {
        Match,
        Wrap,
        Direct;

        public int getSize(@NonNull Context context, int i2) {
            int i3 = m.a[ordinal()];
            if (i3 != 1) {
                return i3 != 2 ? -1 : -2;
            }
            float f = i2;
            Handler handler = rya.a;
            return Math.round(f * context.getResources().getDisplayMetrics().density);
        }
    }

    public ViewAdObject(@NonNull ContextProvider contextProvider, @NonNull AdProcessCallback adProcessCallback, @NonNull AdRequestType adrequesttype, @NonNull md mdVar, @NonNull UnifiedAdType unifiedadtype) {
        super(contextProvider, adProcessCallback, adrequesttype, mdVar, unifiedadtype);
        MeasureMode measureMode = MeasureMode.Direct;
        this.widthMeasureMode = measureMode;
        this.heightMeasureMode = measureMode;
    }

    private int getScaledHeight(@NonNull Context context) {
        return this.heightMeasureMode.getSize(context, getHeight());
    }

    private int getScaledWidth(@NonNull Context context) {
        return this.widthMeasureMode.getSize(context, getWidth());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAdView(@Nullable View view) {
        hide();
        this.adView = view;
    }

    @Override // io.bidmachine.AdObjectImpl, defpackage.jd
    @NonNull
    public rra createUnifiedCallback(@NonNull AdProcessCallback adProcessCallback) {
        return new u5b(this, adProcessCallback);
    }

    public int getHeight() {
        return this.height;
    }

    @NonNull
    public MeasureMode getHeightMeasureMode() {
        return this.heightMeasureMode;
    }

    public int getWidth() {
        return this.width;
    }

    @NonNull
    public MeasureMode getWidthMeasureMode() {
        return this.widthMeasureMode;
    }

    @Override // io.bidmachine.AdObjectImpl, defpackage.jd
    public void hide() {
        super.hide();
        stopViewabilityTracker();
        View view = this.adView;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    @Override // io.bidmachine.AdObjectImpl, defpackage.jd
    public void onDestroy() {
        hide();
        super.onDestroy();
    }

    public void setHeight(int i2) {
        this.height = i2;
    }

    public void setHeightMeasureMode(@NonNull MeasureMode measureMode) {
        this.heightMeasureMode = measureMode;
    }

    public void setWidth(int i2) {
        this.width = i2;
    }

    public void setWidthMeasureMode(@NonNull MeasureMode measureMode) {
        this.widthMeasureMode = measureMode;
    }

    public void show(@Nullable ViewGroup viewGroup, @Nullable RendererConfiguration rendererConfiguration) {
        if (viewGroup == null) {
            Object obj = (rra) getUnifiedAdCallback();
            eb0 eb0VarD = eb0.d("Target container");
            ve veVar = (ve) obj;
            veVar.getClass();
            ((AdProcessCallback) veVar.b).processShowFail(eb0VarD);
            return;
        }
        View view = this.adView;
        if (view == null) {
            Object obj2 = (rra) getUnifiedAdCallback();
            eb0 eb0VarC = eb0.c("Ad view is null");
            ve veVar2 = (ve) obj2;
            veVar2.getClass();
            ((AdProcessCallback) veVar2.b).processShowFail(eb0VarC);
            return;
        }
        MeasureMode widthMeasureMode = getWidthMeasureMode();
        MeasureMode measureMode = MeasureMode.Direct;
        if ((widthMeasureMode == measureMode && getWidth() == 0) || (getHeightMeasureMode() == measureMode && getHeight() == 0)) {
            Object obj3 = (rra) getUnifiedAdCallback();
            eb0 eb0VarB = eb0.b("Width or height are not provided");
            ve veVar3 = (ve) obj3;
            veVar3.getClass();
            ((AdProcessCallback) veVar3.b).processShowFail(eb0VarB);
            return;
        }
        Context context = viewGroup.getContext();
        ViewGroup.LayoutParams layoutParams = viewGroup instanceof FrameLayout ? new FrameLayout.LayoutParams(getScaledWidth(context), getScaledHeight(context), 17) : new ViewGroup.LayoutParams(getScaledWidth(context), getScaledHeight(context));
        startViewabilityTracker(view);
        try {
            viewGroup.removeAllViews();
        } catch (Exception e) {
            az5.i(e);
        }
        try {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            viewGroup.addView(view, layoutParams);
        } catch (Exception e2) {
            az5.i(e2);
        }
        getAdProcessCallback().processFillAd();
        try {
            getUnifiedAd().f(rendererConfiguration);
        } catch (Throwable th) {
            az5.i(th);
        }
    }
}
