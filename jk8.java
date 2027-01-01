package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.preference.Preference;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jk8 extends r3 {
    public final /* synthetic */ int d;
    public final Object e;

    public jk8() {
        this.d = 0;
        this.e = jk8.class.getSimpleName();
    }

    @Override // defpackage.r3
    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 6:
                DrawerLayout drawerLayout = (DrawerLayout) this.e;
                if (accessibilityEvent.getEventType() != 32) {
                    return this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                }
                accessibilityEvent.getText();
                View viewF = drawerLayout.f();
                if (viewF != null) {
                    int iH = drawerLayout.h(viewF);
                    WeakHashMap weakHashMap = d7b.a;
                    Gravity.getAbsoluteGravity(iH, drawerLayout.getLayoutDirection());
                }
                return true;
            default:
                return super.a(view, accessibilityEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r3
    public void d(View view, AccessibilityEvent accessibilityEvent) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                view.getClass();
                accessibilityEvent.getClass();
                super.d(view, accessibilityEvent);
                boolean z = view instanceof bh8;
                if (!z) {
                    ReactSoftExceptionLogger.logSoftException((String) obj, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: ".concat(view.getClass().getSimpleName())));
                    break;
                } else {
                    Object tag = view.getTag(R.id.accessibility_collection);
                    Integer numValueOf = null;
                    ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
                    if (readableMap != null) {
                        accessibilityEvent.setItemCount(readableMap.getInt("itemCount"));
                        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
                        ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                        if (viewGroup2 != null) {
                            int childCount = viewGroup2.getChildCount();
                            Integer numValueOf2 = null;
                            for (int i3 = 0; i3 < childCount; i3++) {
                                View childAt2 = viewGroup2.getChildAt(i3);
                                if (z) {
                                    childAt2.getClass();
                                    boolean zC = ((bh8) view).c(childAt2);
                                    Object tag2 = childAt2.getTag(R.id.accessibility_collection_item);
                                    tag2.getClass();
                                    ReadableMap readableMap2 = (ReadableMap) tag2;
                                    if (childAt2 instanceof ViewGroup) {
                                        ((ViewGroup) childAt2).getChildCount();
                                        if (zC) {
                                            if (numValueOf == null) {
                                                numValueOf = Integer.valueOf(readableMap2.getInt("itemIndex"));
                                            }
                                            numValueOf2 = Integer.valueOf(readableMap2.getInt("itemIndex"));
                                        }
                                        if (numValueOf != null && numValueOf2 != null) {
                                            accessibilityEvent.setFromIndex(numValueOf.intValue());
                                            accessibilityEvent.setToIndex(numValueOf2.intValue());
                                        }
                                    }
                                }
                                break;
                            }
                            break;
                        }
                    }
                }
                break;
            case 5:
                super.d(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) obj).d);
                break;
            case 6:
                super.d(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                break;
            default:
                super.d(view, accessibilityEvent);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r3
    public void e(View view, l4 l4Var) {
        int i2;
        Preference preferenceA;
        int i3 = this.d;
        int i4 = 0;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (i3) {
            case 0:
                view.getClass();
                AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                boolean z = view instanceof bh8;
                if (!z) {
                    ReactSoftExceptionLogger.logSoftException((String) obj, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: ".concat(view.getClass().getSimpleName())));
                } else {
                    ReactAccessibilityDelegate$AccessibilityRole.Companion.getClass();
                    ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRoleC = wg8.c(view);
                    if (reactAccessibilityDelegate$AccessibilityRoleC != null) {
                        Map map = ah8.u;
                        Context context = view.getContext();
                        context.getClass();
                        d94.P(l4Var, reactAccessibilityDelegate$AccessibilityRoleC, context);
                    }
                    Object tag = view.getTag(R.id.accessibility_collection);
                    ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
                    if (readableMap != null) {
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(readableMap.getInt("rowCount"), readableMap.getInt("columnCount"), readableMap.getBoolean("hierarchical")));
                    }
                    if (z) {
                        l4Var.A(((bh8) view).getScrollEnabled());
                    }
                }
                break;
            case 1:
                view.getClass();
                accessibilityDelegate.onInitializeAccessibilityNodeInfo((TextView) obj, l4Var.a);
                l4Var.v(true);
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo2 = l4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                l4Var.a(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                accessibilityNodeInfo2.setDismissable(true);
                break;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo3 = l4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                if (!((hr0) obj).k) {
                    accessibilityNodeInfo3.setDismissable(false);
                } else {
                    l4Var.a(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                    accessibilityNodeInfo3.setDismissable(true);
                }
                break;
            case 4:
            default:
                super.e(view, l4Var);
                break;
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo4 = l4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                l4Var.p(checkableImageButton.e);
                accessibilityNodeInfo4.setChecked(checkableImageButton.d);
                break;
            case 6:
                int[] iArr = DrawerLayout.C;
                AccessibilityNodeInfo accessibilityNodeInfo5 = l4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo5);
                l4Var.q("androidx.drawerlayout.widget.DrawerLayout");
                accessibilityNodeInfo5.setFocusable(false);
                accessibilityNodeInfo5.setFocused(false);
                accessibilityNodeInfo5.removeAction((AccessibilityNodeInfo.AccessibilityAction) f4.e.a);
                accessibilityNodeInfo5.removeAction((AccessibilityNodeInfo.AccessibilityAction) f4.f.a);
                break;
            case 7:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i5 = MaterialButtonToggleGroup.k;
                if (view instanceof MaterialButton) {
                    int i6 = 0;
                    while (true) {
                        if (i4 >= materialButtonToggleGroup.getChildCount()) {
                            break;
                        }
                        if (materialButtonToggleGroup.getChildAt(i4) == view) {
                            i2 = i6;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i4) instanceof MaterialButton) && materialButtonToggleGroup.c(i4)) {
                                i6++;
                            }
                            i4++;
                        }
                    }
                    i2 = -1;
                } else {
                    i2 = -1;
                }
                l4Var.t(k4.a(0, 1, i2, 1, false, ((MaterialButton) view).o));
                break;
            case 8:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                l4Var.w(materialCalendar.n.getVisibility() == 0 ? materialCalendar.getString(R.string.mtrl_picker_toggle_to_year_selection) : materialCalendar.getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
            case 9:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                l4Var.p(((NavigationMenuItemView) obj).x);
                break;
            case 10:
                u48 u48Var = (u48) obj;
                u48Var.g.e(view, l4Var);
                RecyclerView recyclerView = u48Var.f;
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                q adapter = recyclerView.getAdapter();
                if ((adapter instanceof t48) && (preferenceA = ((t48) adapter).a(childAdapterPosition)) != null) {
                    preferenceA.h(l4Var);
                }
                break;
            case 11:
                view.getClass();
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                ((ScoringDialog) obj).C();
                break;
        }
    }

    @Override // defpackage.r3
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 4:
                super.f(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) this.e;
                    int i2 = BottomSheetDragHandleView.j;
                    bottomSheetDragHandleView.c();
                }
                break;
            default:
                super.f(view, accessibilityEvent);
                break;
        }
    }

    @Override // defpackage.r3
    public boolean g(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 6:
                int[] iArr = DrawerLayout.C;
                return this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            default:
                return super.g(viewGroup, view, accessibilityEvent);
        }
    }

    @Override // defpackage.r3
    public boolean h(View view, int i2, Bundle bundle) {
        int i3 = this.d;
        Object obj = this.e;
        switch (i3) {
            case 2:
                if (i2 != 1048576) {
                    return super.h(view, i2, bundle);
                }
                ((po9) ((mh0) obj)).a(3);
                return true;
            case 3:
                if (i2 == 1048576) {
                    hr0 hr0Var = (hr0) obj;
                    if (hr0Var.k) {
                        hr0Var.cancel();
                        return true;
                    }
                }
                return super.h(view, i2, bundle);
            case 10:
                return ((u48) obj).g.h(view, i2, bundle);
            default:
                return super.h(view, i2, bundle);
        }
    }

    public /* synthetic */ jk8(Object obj, int i2) {
        this.d = i2;
        this.e = obj;
    }

    public jk8(DrawerLayout drawerLayout) {
        this.d = 6;
        this.e = drawerLayout;
        new Rect();
    }
}
