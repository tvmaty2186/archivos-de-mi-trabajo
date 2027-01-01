package io.bidmachine.nativead.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.R;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class NativeAdContentLayout extends a {
    public View b;
    public View c;
    public View d;
    public View e;
    public View f;
    public View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public NativeMediaView f3228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f3229i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NativeAdContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) throws Exception {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        super(context, attributeSet, i2);
        TimeUnit timeUnit = TimeUnit.DAYS;
        this.f3229i = new HashSet();
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        if (attributeSet == null) {
            return;
        }
        boolean z = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.NativeAdContentLayout, i2, 0);
        try {
            this.j = typedArrayObtainStyledAttributes.getResourceId(R.styleable.NativeAdContentLayout_titleViewId, -1);
            this.k = typedArrayObtainStyledAttributes.getResourceId(R.styleable.NativeAdContentLayout_callToActionViewId, -1);
            this.l = typedArrayObtainStyledAttributes.getResourceId(R.styleable.NativeAdContentLayout_ratingViewId, -1);
            this.m = typedArrayObtainStyledAttributes.getResourceId(R.styleable.NativeAdContentLayout_descriptionViewId, -1);
            this.n = typedArrayObtainStyledAttributes.getResourceId(R.styleable.NativeAdContentLayout_providerViewId, -1);
            this.o = typedArrayObtainStyledAttributes.getResourceId(R.styleable.NativeAdContentLayout_iconViewId, -1);
            this.p = typedArrayObtainStyledAttributes.getResourceId(R.styleable.NativeAdContentLayout_mediaViewId, -1);
            if (typedArrayObtainStyledAttributes instanceof AutoCloseable) {
                typedArrayObtainStyledAttributes.close();
                return;
            }
            if (!(typedArrayObtainStyledAttributes instanceof ExecutorService)) {
                typedArrayObtainStyledAttributes.recycle();
                return;
            }
            ExecutorService executorService = (ExecutorService) typedArrayObtainStyledAttributes;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated2 = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            while (!zIsTerminated2) {
                try {
                    zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != 0) {
                try {
                    if (typedArrayObtainStyledAttributes instanceof AutoCloseable) {
                        typedArrayObtainStyledAttributes.close();
                    } else if (typedArrayObtainStyledAttributes instanceof ExecutorService) {
                        ExecutorService executorService2 = (ExecutorService) typedArrayObtainStyledAttributes;
                        if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated = executorService2.isTerminated())) {
                            executorService2.shutdown();
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService2.awaitTermination(1L, timeUnit);
                                } catch (InterruptedException unused2) {
                                    if (!z) {
                                        executorService2.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else {
                        typedArrayObtainStyledAttributes.recycle();
                    }
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @NonNull
    private Set<View> getAllAvailableClickableViews() {
        HashSet hashSet = new HashSet();
        View view = this.b;
        if (view != null) {
            hashSet.add(view);
        }
        View view2 = this.c;
        if (view2 != null) {
            hashSet.add(view2);
        }
        View view3 = this.d;
        if (view3 != null) {
            hashSet.add(view3);
        }
        View view4 = this.e;
        if (view4 != null) {
            hashSet.add(view4);
        }
        View view5 = this.f;
        if (view5 != null) {
            hashSet.add(view5);
        }
        View view6 = this.g;
        if (view6 != null) {
            hashSet.add(view6);
        }
        NativeMediaView nativeMediaView = this.f3228h;
        if (nativeMediaView != null) {
            hashSet.add(nativeMediaView);
        }
        return hashSet;
    }

    @Nullable
    public View getCallToActionView() {
        return this.c;
    }

    @NonNull
    public Set<View> getClickableViews() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f3229i.iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) it.next()).get();
            if (view != null) {
                hashSet.add(view);
            }
        }
        return hashSet;
    }

    @Nullable
    public View getDescriptionView() {
        return this.e;
    }

    @Nullable
    public View getIconView() {
        return this.g;
    }

    @Nullable
    public NativeMediaView getMediaView() {
        return this.f3228h;
    }

    @Nullable
    public View getProviderView() {
        return this.f;
    }

    @Nullable
    public View getRatingView() {
        return this.d;
    }

    @Nullable
    public View getTitleView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setTitleView(findViewById(this.j));
        setCallToActionView(findViewById(this.k));
        setRatingView(findViewById(this.l));
        setDescriptionView(findViewById(this.m));
        setProviderView(findViewById(this.n));
        setIconView(findViewById(this.o));
        setMediaView((NativeMediaView) findViewById(this.p));
    }

    public void setCallToActionView(@Nullable View view) {
        this.c = view;
    }

    public void setDescriptionView(@Nullable View view) {
        this.e = view;
    }

    public void setIconView(@Nullable View view) {
        this.g = view;
    }

    public void setMediaView(@Nullable NativeMediaView nativeMediaView) {
        this.f3228h = nativeMediaView;
    }

    public void setProviderView(@Nullable View view) {
        this.f = view;
    }

    public void setRatingView(@Nullable View view) {
        this.d = view;
    }

    public void setTitleView(@Nullable View view) {
        this.b = view;
    }

    public NativeAdContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
