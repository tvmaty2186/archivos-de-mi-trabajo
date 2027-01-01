package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sz {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ boolean sya;
        View ycx = null;
        final /* synthetic */ ViewGroup zb;

        public ycx(ViewGroup viewGroup, boolean z) {
            this.zb = viewGroup;
            this.sya = z;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                zb zbVar = (zb) this.zb.getTag(520093765);
                if (this.ycx == null) {
                    ViewGroup viewGroup = this.zb;
                    sz.zb(viewGroup, zbVar, (Integer) viewGroup.getTag(520093766), this.sya);
                    return;
                }
                Rect rect = new Rect();
                this.ycx.getGlobalVisibleRect(rect);
                Rect rect2 = new Rect();
                this.zb.getGlobalVisibleRect(rect2);
                if (rect.contains(rect2)) {
                    if (zbVar != null) {
                        zbVar.ycx(this.zb, false);
                    }
                    this.zb.setTag(520093763, Boolean.FALSE);
                } else {
                    if (zbVar != null) {
                        zbVar.ycx(this.zb, true);
                    }
                    this.zb.setTag(520093763, Boolean.TRUE);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "becogjaoYMuTDoZxjQivPU/CJIYXuWfCkg==", "VOAKmQy+aMusS85SmQU=", 73);
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.zb.getTag(520093765), "ViewUtils", e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx();

        void ycx(View view, boolean z);

        void ycx(boolean z);

        void zb();
    }

    public static void ycx(final ViewGroup viewGroup, boolean z, int i2, final boolean z2, zb zbVar, List<ViewGroup> list) {
        viewGroup.setTag(520093765, zbVar);
        viewGroup.setTag(520093766, Integer.valueOf(i2));
        if (viewGroup.getTag(520093764) == Boolean.TRUE) {
            return;
        }
        final ycx ycxVar = new ycx(viewGroup, z2);
        if (list != null && list.size() > 0) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.sz.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        ycxVar.ycx = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        ycxVar.ycx = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(ycxVar);
        if (z) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.sz.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        zb zbVar2 = (zb) viewGroup.getTag(520093765);
                        ViewGroup viewGroup2 = viewGroup;
                        sz.zb(viewGroup2, zbVar2, (Integer) viewGroup2.getTag(520093766), z2);
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "becogjaoYMuTDoU=", "VOAelhGzZcujQtZTixSk", 108);
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.sz.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z3) {
                try {
                    zb zbVar2 = (zb) viewGroup.getTag(520093765);
                    if (zbVar2 != null) {
                        zbVar2.ycx(z3);
                        ViewGroup viewGroup2 = viewGroup;
                        sz.zb(viewGroup2, zbVar2, (Integer) viewGroup2.getTag(520093766), z2);
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "becogjaoYMuTDoQ=", "VOAanA24ZtCmRdRInzKoKVXpKJE=", 142);
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.sz.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                zb zbVar2 = (zb) viewGroup.getTag(520093765);
                if (zbVar2 != null) {
                    zbVar2.ycx();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                zb zbVar2 = (zb) viewGroup.getTag(520093765);
                if (zbVar2 != null) {
                    zbVar2.zb();
                }
            }
        });
        viewGroup.setTag(520093764, Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(View view, zb zbVar, Integer num, boolean z) {
        if (zbVar == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        zbVar.ycx(view, ycx(view, num.intValue(), z));
    }

    private static boolean ycx(View view, int i2, boolean z) {
        return com.bytedance.sdk.openadsdk.core.ifb.ycx(view, 20, i2, z);
    }

    public static ArrayList<View> ycx(View view, int i2) {
        ArrayList<View> arrayList = new ArrayList<>();
        if (view != null && i2 > 0) {
            Object parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                for (int iIndexOfChild = viewGroup.indexOfChild(view) + 1; iIndexOfChild < viewGroup.getChildCount(); iIndexOfChild++) {
                    arrayList.add(viewGroup.getChildAt(iIndexOfChild));
                }
            }
            if (i2 > 1 && parent != null) {
                arrayList.addAll(ycx((View) parent, i2 - 1));
            }
        }
        return arrayList;
    }

    public static View ycx(View view, Class<? extends View> cls) {
        Object parent;
        if (view == null || cls == null || (parent = view.getParent()) == null) {
            return null;
        }
        if (cls.isInstance(parent)) {
            return (View) parent;
        }
        return ycx((View) parent, cls);
    }
}
