package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.a7;
import defpackage.b7;
import defpackage.c7;
import defpackage.d7b;
import defpackage.ef8;
import defpackage.j2b;
import defpackage.jw;
import defpackage.o5;
import defpackage.x6;
import defpackage.y5;
import defpackage.y6;
import defpackage.z6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ActivityChooserView extends ViewGroup {
    public final b7 a;
    public final c7 b;
    public final View c;
    public final FrameLayout d;
    public final ImageView e;
    public final FrameLayout f;
    public y5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z6 f91h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ListPopupWindow f92i;
    public PopupWindow.OnDismissListener j;
    public boolean k;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class InnerLayout extends LinearLayout {
        public static final int[] a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            jw jwVarP = jw.p(context, attributeSet, a);
            setBackgroundDrawable(jwVarP.h(0));
            jwVarP.r();
        }
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        int i3 = 0;
        new y6(this, i3);
        this.f91h = new z6(this, i3);
        int[] iArr = ef8.e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
        d7b.n(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        typedArrayObtainStyledAttributes.getInt(1, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(com.newleaf.app.android.victor.R.layout.abc_activity_chooser_view, (ViewGroup) this, true);
        c7 c7Var = new c7(this);
        this.b = c7Var;
        View viewFindViewById = findViewById(com.newleaf.app.android.victor.R.id.activity_chooser_view_content);
        this.c = viewFindViewById;
        viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(com.newleaf.app.android.victor.R.id.default_activity_button);
        this.f = frameLayout;
        frameLayout.setOnClickListener(c7Var);
        frameLayout.setOnLongClickListener(c7Var);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(com.newleaf.app.android.victor.R.id.expand_activities_button);
        frameLayout2.setOnClickListener(c7Var);
        frameLayout2.setAccessibilityDelegate(new a7());
        frameLayout2.setOnTouchListener(new o5(this, frameLayout2, 2));
        this.d = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(com.newleaf.app.android.victor.R.id.image);
        this.e = imageView;
        imageView.setImageDrawable(drawable);
        b7 b7Var = new b7(this);
        this.a = b7Var;
        b7Var.registerDataSetObserver(new y6(this, 1));
        Resources resources = context.getResources();
        Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.abc_config_prefDialogWidth));
    }

    public final void a() {
        if (b()) {
            getListPopupWindow().dismiss();
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this.f91h);
            }
        }
    }

    public final boolean b() {
        return getListPopupWindow().z.isShowing();
    }

    public x6 getDataModel() {
        this.a.getClass();
        return null;
    }

    public ListPopupWindow getListPopupWindow() {
        if (this.f92i == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.f92i = listPopupWindow;
            listPopupWindow.l(this.a);
            ListPopupWindow listPopupWindow2 = this.f92i;
            listPopupWindow2.o = this;
            listPopupWindow2.y = true;
            listPopupWindow2.z.setFocusable(true);
            ListPopupWindow listPopupWindow3 = this.f92i;
            c7 c7Var = this.b;
            listPopupWindow3.p = c7Var;
            listPopupWindow3.z.setOnDismissListener(c7Var);
        }
        return this.f92i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.getClass();
        this.k = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.getClass();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f91h);
        }
        if (b()) {
            a();
        }
        this.k = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.c.layout(0, 0, i4 - i2, i5 - i3);
        if (b()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.f.getVisibility() != 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), 1073741824);
        }
        View view = this.c;
        measureChild(view, i2, i3);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(x6 x6Var) {
        b7 b7Var = this.a;
        b7Var.a.a.getClass();
        b7Var.notifyDataSetChanged();
        if (b()) {
            a();
            if (b() || !this.k) {
                return;
            }
            b7Var.getClass();
            j2b.h("No data model. Did you call #setDataModel?");
        }
    }

    public void setExpandActivityOverflowButtonContentDescription(int i2) {
        this.e.setContentDescription(getContext().getString(i2));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.e.setImageDrawable(drawable);
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.j = onDismissListener;
    }

    public void setProvider(y5 y5Var) {
        this.g = y5Var;
    }

    public void setDefaultActionButtonContentDescription(int i2) {
    }

    public void setInitialActivityCount(int i2) {
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
