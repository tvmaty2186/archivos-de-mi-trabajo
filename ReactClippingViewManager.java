package com.facebook.react.views.view;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.views.view.ReactViewGroup;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.dk8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.kd4;
import defpackage.l2c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\nH\u0017¢\u0006\u0002\u0010\u000bJ%\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00112\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/facebook/react/views/view/ReactClippingViewManager;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/facebook/react/views/view/ReactViewGroup;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "<init>", "()V", "setRemoveClippedSubviews", "", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "removeClippedSubviews", "", "(Lcom/facebook/react/views/view/ReactViewGroup;Z)V", "addView", "parent", "child", "Landroid/view/View;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "(Lcom/facebook/react/views/view/ReactViewGroup;Landroid/view/View;I)V", "getChildCount", "(Lcom/facebook/react/views/view/ReactViewGroup;)I", "getChildAt", "(Lcom/facebook/react/views/view/ReactViewGroup;I)Landroid/view/View;", "removeViewAt", "(Lcom/facebook/react/views/view/ReactViewGroup;I)V", "removeAllViews", "(Lcom/facebook/react/views/view/ReactViewGroup;)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ReactClippingViewManager<T extends ReactViewGroup> extends ViewGroupManager<T> {
    public ReactClippingViewManager() {
        super(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(@NotNull T parent, @NotNull View child, int index) {
        parent.getClass();
        child.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!parent.get_removeClippedSubviews()) {
            parent.addView(child, index);
            return;
        }
        if (!parent._removeClippedSubviews) {
            j2b.h("Check failed.");
            return;
        }
        ViewGroup.LayoutParams layoutParams = ReactViewGroup.u;
        child.setTag(R.id.view_clipped, Boolean.TRUE);
        View[] viewArr = parent.e;
        if (viewArr == null) {
            j2b.h("Required value was null.");
            return;
        }
        int i2 = parent.allChildrenCount;
        int length = viewArr.length;
        if (index == i2) {
            if (length == i2) {
                View[] viewArr2 = new View[length + 12];
                System.arraycopy(viewArr, 0, viewArr2, 0, length);
                parent.e = viewArr2;
                viewArr = viewArr2;
            }
            int i3 = parent.allChildrenCount;
            parent.allChildrenCount = i3 + 1;
            viewArr[i3] = child;
        } else {
            if (index >= i2) {
                l2c.i(jl5.e(index, i2, "index=", " count="));
                return;
            }
            if (length == i2) {
                View[] viewArr3 = new View[length + 12];
                System.arraycopy(viewArr, 0, viewArr3, 0, index);
                System.arraycopy(viewArr, index, viewArr3, index + 1, i2 - index);
                parent.e = viewArr3;
                viewArr = viewArr3;
            } else {
                System.arraycopy(viewArr, index, viewArr, index + 1, i2 - index);
            }
            viewArr[index] = child;
            parent.allChildrenCount++;
        }
        Rect rect = parent.clippingRect;
        if (rect == null) {
            j2b.h("Required value was null.");
            return;
        }
        View[] viewArr4 = parent.e;
        if (viewArr4 == null) {
            j2b.h("Required value was null.");
            return;
        }
        parent.d = true;
        int i4 = 0;
        for (int i5 = 0; i5 < index; i5++) {
            if (parent.k(viewArr4[i5], Integer.valueOf(i5))) {
                i4++;
            }
        }
        parent.q(rect, index, i4, null);
        parent.d = false;
        child.addOnLayoutChangeListener(parent.k);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    @Nullable
    public View getChildAt(@NotNull T parent, int index) {
        parent.getClass();
        if (!parent.get_removeClippedSubviews()) {
            return parent.getChildAt(index);
        }
        if (index >= 0 && index < parent.allChildrenCount) {
            View[] viewArr = parent.e;
            if (viewArr != null) {
                return viewArr[index];
            }
            j2b.h("Required value was null.");
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(@NotNull T parent) {
        parent.getClass();
        return parent.get_removeClippedSubviews() ? parent.getAllChildrenCount() : parent.getChildCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.pq4
    public void removeAllViews(@NotNull T parent) {
        parent.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!parent.get_removeClippedSubviews()) {
            parent.removeAllViews();
            return;
        }
        if (!parent._removeClippedSubviews) {
            j2b.h("Check failed.");
            return;
        }
        View[] viewArr = parent.e;
        if (viewArr == null) {
            j2b.h("Required value was null.");
            return;
        }
        int i2 = parent.allChildrenCount;
        for (int i3 = 0; i3 < i2; i3++) {
            View view = viewArr[i3];
            if (view != null) {
                view.removeOnLayoutChangeListener(parent.k);
            }
        }
        parent.removeAllViewsInLayout();
        parent.allChildrenCount = 0;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(@NotNull T parent, int index) {
        parent.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!parent.get_removeClippedSubviews()) {
            parent.removeViewAt(index);
            return;
        }
        View childAt = getChildAt((ReactViewGroup) parent, index);
        if (childAt != null) {
            UiThreadUtil.assertOnUiThread();
            if (!parent._removeClippedSubviews) {
                j2b.h("Check failed.");
                return;
            }
            View[] viewArr = parent.e;
            if (viewArr == null) {
                j2b.h("Required value was null.");
                return;
            }
            childAt.removeOnLayoutChangeListener(parent.k);
            int i2 = parent.allChildrenCount;
            View[] viewArr2 = parent.e;
            if (viewArr2 == null) {
                j2b.h("Required value was null.");
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    i3 = -1;
                    break;
                } else if (viewArr2[i3] == childAt) {
                    break;
                } else {
                    i3++;
                }
            }
            if (!parent.k(viewArr[i3], Integer.valueOf(i3))) {
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    if (parent.k(viewArr[i5], Integer.valueOf(i5))) {
                        i4++;
                    }
                }
                parent.removeViewsInLayout(i3 - i4, 1);
                parent.invalidate();
            }
            View[] viewArr3 = parent.e;
            if (viewArr3 == null) {
                j2b.h("Required value was null.");
                return;
            }
            int i6 = parent.allChildrenCount;
            if (i3 == i6 - 1) {
                int i7 = i6 - 1;
                parent.allChildrenCount = i7;
                viewArr3[i7] = null;
            } else {
                if (i3 < 0 || i3 >= i6) {
                    kd4.l();
                    return;
                }
                System.arraycopy(viewArr3, i3 + 1, viewArr3, i3, (i6 - i3) - 1);
                int i8 = parent.allChildrenCount - 1;
                parent.allChildrenCount = i8;
                viewArr3[i8] = null;
            }
        }
    }

    @dk8(name = "removeClippedSubviews")
    public void setRemoveClippedSubviews(@NotNull T view, boolean removeClippedSubviews) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }
}
