package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.newleaf.app.android.victor.xbanner.XBanner;
import com.newleaf.app.android.victor.xbanner.XBannerViewPager;
import defpackage.ds5;
import defpackage.iub;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class XBannerAtViewPager2 extends XBanner implements LifecycleEventObserver {
    public static final /* synthetic */ int f = 0;
    public int a;
    public int b;
    public int c;
    public final int d;
    public boolean e;

    public XBannerAtViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = -1;
        this.e = true;
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    @Override // com.newleaf.app.android.victor.xbanner.XBanner, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        boolean z = true;
        if (actionMasked == 0) {
            this.c = motionEvent.getPointerId(0);
            this.a = (int) (motionEvent.getX() + 0.5f);
            this.b = (int) (motionEvent.getY() + 0.5f);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (actionMasked == 1) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.c);
            if (iFindPointerIndex < 0) {
                try {
                    return super.dispatchTouchEvent(motionEvent);
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                    return false;
                }
            }
            int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            int i2 = x - this.a;
            int i3 = y - this.b;
            int iAbs = Math.abs(i2);
            int i4 = this.d;
            if (iAbs > i4) {
                ViewParent parent = getParent();
                if (!this.e && getViewPager() != null && getViewPager().getChildCount() <= 1) {
                    z = false;
                }
                parent.requestDisallowInterceptTouchEvent(z);
            } else if (Math.abs(i3) > i4) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked != 3) {
            if (actionMasked == 5) {
                this.c = motionEvent.getPointerId(actionIndex);
                this.a = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.b = (int) (motionEvent.getY(actionIndex) + 0.5f);
            }
        } else if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.newleaf.app.android.victor.xbanner.XBanner, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new iub(this, 2));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event != Lifecycle$Event.ON_RESUME) {
            if (lifecycle$Event == Lifecycle$Event.ON_PAUSE) {
                stopAutoPlay();
                return;
            } else {
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    stopAutoPlay();
                    ds5Var.getLifecycle().c(this);
                    return;
                }
                return;
            }
        }
        XBannerViewPager viewPager = getViewPager();
        if (viewPager != null) {
            try {
                viewPager.setImportantForAccessibility(2);
                Class<? super Object> superclass = viewPager.getClass().getSuperclass();
                if (superclass != null) {
                    Field declaredField = superclass.getDeclaredField("mFirstLayout");
                    declaredField.setAccessible(true);
                    declaredField.set(viewPager, Boolean.FALSE);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        startAutoPlay();
    }

    public void setOnlyOneInterceptTouch(boolean z) {
        this.e = z;
    }

    public XBannerAtViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XBannerAtViewPager2(Context context) {
        this(context, null);
    }
}
