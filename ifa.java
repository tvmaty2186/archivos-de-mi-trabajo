package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ifa implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static ifa k;
    public static ifa l;
    public final View a;
    public final CharSequence b;
    public final int c;
    public final hfa d;
    public final hfa e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public kfa f3018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3019i;
    public boolean j;

    /* JADX WARN: Type inference failed for: r0v0, types: [hfa] */
    /* JADX WARN: Type inference failed for: r0v1, types: [hfa] */
    public ifa(View view, CharSequence charSequence) {
        final int i2 = 0;
        this.d = new Runnable(this) { // from class: hfa
            public final /* synthetic */ ifa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                ifa ifaVar = this.b;
                switch (i3) {
                    case 0:
                        ifaVar.c(false);
                        break;
                    default:
                        ifaVar.a();
                        break;
                }
            }
        };
        final int i3 = 1;
        this.e = new Runnable(this) { // from class: hfa
            public final /* synthetic */ ifa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                ifa ifaVar = this.b;
                switch (i4) {
                    case 0:
                        ifaVar.c(false);
                        break;
                    default:
                        ifaVar.a();
                        break;
                }
            }
        };
        this.a = view;
        this.b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = n7b.a;
        this.c = Build.VERSION.SDK_INT >= 28 ? l7b.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.j = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(ifa ifaVar) {
        ifa ifaVar2 = k;
        if (ifaVar2 != null) {
            ifaVar2.a.removeCallbacks(ifaVar2.d);
        }
        k = ifaVar;
        if (ifaVar != null) {
            ifaVar.a.postDelayed(ifaVar.d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        ifa ifaVar = l;
        View view = this.a;
        if (ifaVar == this) {
            l = null;
            kfa kfaVar = this.f3018h;
            if (kfaVar != null) {
                View view2 = (View) kfaVar.b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) kfaVar.a).getSystemService("window")).removeView(view2);
                }
                this.f3018h = null;
                this.j = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (k == this) {
            b(null);
        }
        view.removeCallbacks(this.e);
    }

    public final void c(boolean z) {
        int height;
        int i2;
        int i3;
        int i4;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.a;
        if (view.isAttachedToWindow()) {
            b(null);
            ifa ifaVar = l;
            if (ifaVar != null) {
                ifaVar.a();
            }
            l = this;
            this.f3019i = z;
            Context context = view.getContext();
            kfa kfaVar = new kfa();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            kfaVar.d = layoutParams;
            kfaVar.e = new Rect();
            kfaVar.f = new int[2];
            kfaVar.g = new int[2];
            kfaVar.a = context;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
            kfaVar.b = viewInflate;
            kfaVar.c = (TextView) viewInflate.findViewById(R.id.message);
            layoutParams.setTitle(kfa.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            View view2 = (View) kfaVar.b;
            Context context2 = (Context) kfaVar.a;
            this.f3018h = kfaVar;
            int width = this.f;
            int i5 = this.g;
            boolean z2 = this.f3019i;
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) kfaVar.d;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) kfaVar.c).setText(this.b);
            int[] iArr = (int[]) kfaVar.g;
            int[] iArr2 = (int[]) kfaVar.f;
            Rect rect = (Rect) kfaVar.e;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i5 + dimensionPixelOffset2;
                i2 = i5 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i2 = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = context2.getResources().getDimensionPixelOffset(z2 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            int i6 = width;
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                for (Context context3 = view.getContext(); context3 instanceof ContextWrapper; context3 = ((ContextWrapper) context3).getBaseContext()) {
                    if (context3 instanceof Activity) {
                        rootView = ((Activity) context3).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i4 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i3 = 0;
                    i4 = 1;
                } else {
                    Resources resources = context2.getResources();
                    i4 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i3 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i7 = iArr2[i3] - iArr[i3];
                iArr2[i3] = i7;
                iArr2[i4] = iArr2[i4] - iArr[i4];
                layoutParams2.x = (i7 + i6) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, i3);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i8 = iArr2[i4];
                int i9 = ((i8 + i2) - dimensionPixelOffset3) - measuredHeight;
                int i10 = i8 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i9 >= 0) {
                        layoutParams2.y = i9;
                    } else {
                        layoutParams2.y = i10;
                    }
                } else if (measuredHeight + i10 <= rect.height()) {
                    layoutParams2.y = i10;
                } else {
                    layoutParams2.y = i9;
                }
            }
            ((WindowManager) context2.getSystemService("window")).addView(view2, layoutParams2);
            view.addOnAttachStateChangeListener(this);
            if (this.f3019i) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = d7b.a;
                if ((view.getWindowSystemUiVisibility() & 1) == i4) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            hfa hfaVar = this.e;
            view.removeCallbacks(hfaVar);
            view.postDelayed(hfaVar, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f3018h == null || !this.f3019i) {
            View view2 = this.a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.j = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f3018h == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (this.j) {
                        this.f = x;
                        this.g = y;
                        this.j = false;
                        b(this);
                    } else {
                        int iAbs = Math.abs(x - this.f);
                        int i2 = this.c;
                        if (iAbs > i2 || Math.abs(y - this.g) > i2) {
                            this.f = x;
                            this.g = y;
                            this.j = false;
                            b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f = view.getWidth() / 2;
        this.g = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
