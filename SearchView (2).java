package com.google.android.material.search;

import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.c;
import com.google.android.material.search.e;
import com.google.android.material.search.g;
import com.newleaf.app.android.victor.R;
import defpackage.bfa;
import defpackage.bk3;
import defpackage.ct8;
import defpackage.d7b;
import defpackage.dv9;
import defpackage.e96;
import defpackage.f94;
import defpackage.fb0;
import defpackage.g13;
import defpackage.i93;
import defpackage.jna;
import defpackage.jx6;
import defpackage.k89;
import defpackage.ktb;
import defpackage.l89;
import defpackage.lb0;
import defpackage.lu0;
import defpackage.m89;
import defpackage.n03;
import defpackage.n89;
import defpackage.o86;
import defpackage.p86;
import defpackage.pe8;
import defpackage.r6b;
import defpackage.tm;
import defpackage.v53;
import defpackage.xv7;
import defpackage.yk7;
import defpackage.yzb;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class SearchView extends FrameLayout implements androidx.coordinatorlayout.widget.a, o86 {
    public static final /* synthetic */ int D = 0;
    public boolean A;
    public TransitionState B;
    public HashMap C;
    public final View a;
    public final ClippableRoundedCornerLayout b;
    public final View c;
    public final View d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final MaterialToolbar g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Toolbar f1054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f1055i;
    public final EditText j;
    public final ImageButton k;
    public final View l;
    public final TouchObserverFrameLayout m;
    public final boolean n;
    public final g o;
    public final i93 p;
    public final boolean q;
    public final v53 r;
    public final LinkedHashSet s;
    public SearchBar t;
    public int u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final int y;
    public boolean z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum TransitionState {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_Material3_SearchView), attributeSet, i2);
        this.p = new i93(this, this);
        this.s = new LinkedHashSet();
        this.u = 16;
        this.B = TransitionState.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.W, i2, R.style.Widget_Material3_SearchView, new int[0]);
        this.y = typedArrayL.getColor(11, 0);
        int resourceId = typedArrayL.getResourceId(16, -1);
        int resourceId2 = typedArrayL.getResourceId(0, -1);
        String string = typedArrayL.getString(3);
        String string2 = typedArrayL.getString(4);
        String string3 = typedArrayL.getString(24);
        boolean z = typedArrayL.getBoolean(27, false);
        this.v = typedArrayL.getBoolean(8, true);
        this.w = typedArrayL.getBoolean(7, true);
        boolean z2 = typedArrayL.getBoolean(17, false);
        this.x = typedArrayL.getBoolean(9, true);
        this.q = typedArrayL.getBoolean(10, true);
        typedArrayL.recycle();
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_view, this);
        this.n = true;
        this.a = findViewById(R.id.open_search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) findViewById(R.id.open_search_view_root);
        this.b = clippableRoundedCornerLayout;
        this.c = findViewById(R.id.open_search_view_background);
        View viewFindViewById = findViewById(R.id.open_search_view_status_bar_spacer);
        this.d = viewFindViewById;
        this.e = (FrameLayout) findViewById(R.id.open_search_view_header_container);
        this.f = (FrameLayout) findViewById(R.id.open_search_view_toolbar_container);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.open_search_view_toolbar);
        this.g = materialToolbar;
        this.f1054h = (Toolbar) findViewById(R.id.open_search_view_dummy_toolbar);
        this.f1055i = (TextView) findViewById(R.id.open_search_view_search_prefix);
        EditText editText = (EditText) findViewById(R.id.open_search_view_edit_text);
        this.j = editText;
        ImageButton imageButton = (ImageButton) findViewById(R.id.open_search_view_clear_button);
        this.k = imageButton;
        View viewFindViewById2 = findViewById(R.id.open_search_view_divider);
        this.l = viewFindViewById2;
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) findViewById(R.id.open_search_view_content_container);
        this.m = touchObserverFrameLayout;
        this.o = new g(this);
        this.r = new v53(context2);
        clippableRoundedCornerLayout.setOnTouchListener(new n89(0));
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        if (resourceId2 != -1) {
            editText.setTextAppearance(resourceId2);
        }
        editText.setText(string);
        editText.setHint(string2);
        if (z2) {
            materialToolbar.setNavigationIcon((Drawable) null);
        } else {
            materialToolbar.setNavigationOnClickListener(new m89(this, 1));
            if (z) {
                g13 g13Var = new g13(getContext());
                int iY = lb0.y(R.attr.colorOnSurface, this);
                Paint paint = g13Var.a;
                if (iY != paint.getColor()) {
                    paint.setColor(iY);
                    g13Var.invalidateSelf();
                }
                materialToolbar.setNavigationIcon(g13Var);
            }
        }
        imageButton.setOnClickListener(new m89(this, 2));
        editText.addTextChangedListener(new ct8(this, 3));
        touchObserverFrameLayout.setOnTouchListener(new tm(this, 5));
        f94.o(materialToolbar, new l89(this));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        xv7 xv7Var = new xv7(marginLayoutParams.leftMargin, marginLayoutParams.rightMargin, 1, marginLayoutParams);
        WeakHashMap weakHashMap = d7b.a;
        r6b.u(viewFindViewById2, xv7Var);
        setUpStatusBarSpacer(getStatusBarHeight());
        r6b.u(viewFindViewById, new l89(this));
    }

    public static /* synthetic */ void e(SearchView searchView, ktb ktbVar) {
        int iD = ktbVar.d();
        searchView.setUpStatusBarSpacer(iD);
        if (searchView.A) {
            return;
        }
        searchView.setStatusBarSpacerEnabledInternal(iD > 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    @Nullable
    private Window getActivityWindow() {
        Activity activity;
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (activity == null) {
                    return null;
                }
                return activity.getWindow();
            }
        }
        activity = null;
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.t;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R.dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z) {
        this.d.setVisibility(z ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        View view;
        v53 v53Var = this.r;
        if (v53Var == null || (view = this.c) == null) {
            return;
        }
        view.setBackgroundColor(v53Var.b(f, this.y));
    }

    private void setUpHeaderLayout(int i2) {
        if (i2 != -1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            FrameLayout frameLayout = this.e;
            frameLayout.addView(layoutInflaterFrom.inflate(i2, (ViewGroup) frameLayout, false));
            frameLayout.setVisibility(0);
        }
    }

    private void setUpStatusBarSpacer(int i2) {
        View view = this.d;
        if (view.getLayoutParams().height != i2) {
            view.getLayoutParams().height = i2;
            view.requestLayout();
        }
    }

    @Override // defpackage.o86
    public final void a(fb0 fb0Var) {
        if (h() || this.t == null) {
            return;
        }
        g gVar = this.o;
        e96 e96Var = gVar.m;
        SearchBar searchBar = gVar.o;
        e96Var.f = fb0Var;
        float f = fb0Var.b;
        View view = e96Var.b;
        e96Var.j = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        if (searchBar != null) {
            e96Var.k = f94.h(view, searchBar);
        }
        e96Var.f2666i = f;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.n) {
            this.m.addView(view, i2, layoutParams);
        } else {
            super.addView(view, i2, layoutParams);
        }
    }

    @Override // defpackage.o86
    public final void b() {
        if (h()) {
            return;
        }
        g gVar = this.o;
        e96 e96Var = gVar.m;
        fb0 fb0Var = e96Var.f;
        e96Var.f = null;
        if (Build.VERSION.SDK_INT < 34 || this.t == null || fb0Var == null) {
            if (this.B.equals(TransitionState.HIDDEN) || this.B.equals(TransitionState.HIDING)) {
                return;
            }
            gVar.k();
            return;
        }
        long totalDuration = gVar.k().getTotalDuration();
        e96 e96Var2 = gVar.m;
        AnimatorSet animatorSetA = e96Var2.a(gVar.o);
        animatorSetA.setDuration(totalDuration);
        animatorSetA.start();
        e96Var2.f2666i = 0.0f;
        e96Var2.j = null;
        e96Var2.k = null;
        if (gVar.n != null) {
            gVar.d(false).start();
            gVar.n.resume();
        }
        gVar.n = null;
    }

    @Override // defpackage.o86
    public final void c(fb0 fb0Var) {
        if (h() || this.t == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.o.l(fb0Var);
    }

    @Override // defpackage.o86
    public final void d() {
        if (h() || this.t == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.o.c();
    }

    public final void f() {
        this.j.post(new k89(this, 2));
    }

    public final boolean g() {
        return this.u == 48;
    }

    public e96 getBackHelper() {
        return this.o.m;
    }

    @Override // androidx.coordinatorlayout.widget.a
    @NonNull
    public CoordinatorLayout.Behavior<SearchView> getBehavior() {
        return new Behavior();
    }

    @NonNull
    public TransitionState getCurrentTransitionState() {
        return this.B;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_arrow_back_black_24;
    }

    @NonNull
    public EditText getEditText() {
        return this.j;
    }

    @Nullable
    public CharSequence getHint() {
        return this.j.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f1055i;
    }

    @Nullable
    public CharSequence getSearchPrefixText() {
        return this.f1055i.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.u;
    }

    @NonNull
    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.j.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.g;
    }

    public final boolean h() {
        return this.B.equals(TransitionState.HIDDEN) || this.B.equals(TransitionState.HIDING);
    }

    public final void i() {
        if (this.x) {
            this.j.postDelayed(new k89(this, 0), 100L);
        }
    }

    public final void j(TransitionState transitionState, boolean z) {
        if (this.B.equals(transitionState)) {
            return;
        }
        if (z) {
            if (transitionState == TransitionState.SHOWN) {
                setModalForAccessibility(true);
            } else if (transitionState == TransitionState.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        this.B = transitionState;
        Iterator it = new LinkedHashSet(this.s).iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
        m(transitionState);
    }

    public final void k() {
        if (this.B.equals(TransitionState.SHOWN)) {
            return;
        }
        TransitionState transitionState = this.B;
        TransitionState transitionState2 = TransitionState.SHOWING;
        if (transitionState.equals(transitionState2)) {
            return;
        }
        final g gVar = this.o;
        SearchView searchView = gVar.a;
        SearchBar searchBar = gVar.o;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = gVar.c;
        if (searchBar == null) {
            if (searchView.g()) {
                searchView.postDelayed(new k89(searchView, 3), 150L);
            }
            clippableRoundedCornerLayout.setVisibility(4);
            final int i2 = 1;
            clippableRoundedCornerLayout.post(new Runnable() { // from class: v89
                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = i2;
                    g gVar2 = gVar;
                    switch (i3) {
                        case 0:
                            AnimatorSet animatorSetE = gVar2.e(true);
                            animatorSetE.addListener(new c(gVar2));
                            animatorSetE.start();
                            break;
                        default:
                            ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = gVar2.c;
                            clippableRoundedCornerLayout2.setTranslationY(clippableRoundedCornerLayout2.getHeight());
                            AnimatorSet animatorSetI = gVar2.i(true);
                            animatorSetI.addListener(new e(gVar2));
                            animatorSetI.start();
                            break;
                    }
                }
            });
            return;
        }
        EditText editText = gVar.f1057i;
        if (searchView.g()) {
            searchView.i();
        }
        searchView.setTransitionState(transitionState2);
        Toolbar toolbar = gVar.g;
        Menu menu = toolbar.getMenu();
        if (menu != null) {
            menu.clear();
        }
        final int i3 = 0;
        if (gVar.o.getMenuResId() == -1 || !searchView.w) {
            toolbar.setVisibility(8);
        } else {
            toolbar.m(gVar.o.getMenuResId());
            ActionMenuView actionMenuViewS = yzb.s(toolbar);
            if (actionMenuViewS != null) {
                for (int i4 = 0; i4 < actionMenuViewS.getChildCount(); i4++) {
                    View childAt = actionMenuViewS.getChildAt(i4);
                    childAt.setClickable(false);
                    childAt.setFocusable(false);
                    childAt.setFocusableInTouchMode(false);
                }
            }
            toolbar.setVisibility(0);
        }
        editText.setText(gVar.o.getText());
        editText.setSelection(editText.getText().length());
        clippableRoundedCornerLayout.setVisibility(4);
        clippableRoundedCornerLayout.post(new Runnable() { // from class: v89
            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i3;
                g gVar2 = gVar;
                switch (i5) {
                    case 0:
                        AnimatorSet animatorSetE = gVar2.e(true);
                        animatorSetE.addListener(new c(gVar2));
                        animatorSetE.start();
                        break;
                    default:
                        ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = gVar2.c;
                        clippableRoundedCornerLayout2.setTranslationY(clippableRoundedCornerLayout2.getHeight());
                        AnimatorSet animatorSetI = gVar2.i(true);
                        animatorSetI.addListener(new e(gVar2));
                        animatorSetI.start();
                        break;
                }
            }
        });
    }

    public final void l(ViewGroup viewGroup, boolean z) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt != this) {
                if (childAt.findViewById(this.b.getId()) != null) {
                    l((ViewGroup) childAt, z);
                } else {
                    HashMap map = this.C;
                    if (z) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap weakHashMap = d7b.a;
                        childAt.setImportantForAccessibility(4);
                    } else if (map != null && map.containsKey(childAt)) {
                        int iIntValue = ((Integer) this.C.get(childAt)).intValue();
                        WeakHashMap weakHashMap2 = d7b.a;
                        childAt.setImportantForAccessibility(iIntValue);
                    }
                }
            }
        }
    }

    public final void m(TransitionState transitionState) {
        p86 p86Var;
        if (this.t == null || !this.q) {
            return;
        }
        boolean zEquals = transitionState.equals(TransitionState.SHOWN);
        i93 i93Var = this.p;
        if (zEquals) {
            i93Var.S(false);
        } else {
            if (!transitionState.equals(TransitionState.HIDDEN) || (p86Var = (p86) i93Var.b) == null) {
                return;
            }
            p86Var.c((View) i93Var.d);
        }
    }

    public final void n() {
        ImageButton imageButtonT = yzb.t(this.g);
        if (imageButtonT == null) {
            return;
        }
        int i2 = this.b.getVisibility() == 0 ? 1 : 0;
        Drawable drawable = imageButtonT.getDrawable();
        if (drawable instanceof g13) {
            g13 g13Var = (g13) drawable;
            float f = i2;
            if (g13Var.f2820i != f) {
                g13Var.f2820i = f;
                g13Var.invalidateSelf();
            }
        }
        if (drawable instanceof bk3) {
            ((bk3) drawable).a(i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lu0.x0(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.u = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.a);
        setVisible(savedState.b == 0);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.a = text == null ? null : text.toString();
        savedState.b = this.b.getVisibility();
        return savedState;
    }

    public void setAnimatedNavigationIcon(boolean z) {
        this.v = z;
    }

    public void setAutoShowKeyboard(boolean z) {
        this.x = z;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.j.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z) {
        this.w = z;
    }

    public void setModalForAccessibility(boolean z) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z) {
            this.C = new HashMap(viewGroup.getChildCount());
        }
        l(viewGroup, z);
        if (z) {
            return;
        }
        this.C = null;
    }

    public void setOnMenuItemClickListener(@Nullable bfa bfaVar) {
        this.g.setOnMenuItemClickListener(bfaVar);
    }

    public void setSearchPrefixText(@Nullable CharSequence charSequence) {
        TextView textView = this.f1055i;
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z) {
        this.A = true;
        setStatusBarSpacerEnabledInternal(z);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(@Nullable CharSequence charSequence) {
        this.j.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z) {
        this.g.setTouchscreenBlocksFocus(z);
    }

    public void setTransitionState(@NonNull TransitionState transitionState) {
        j(transitionState, true);
    }

    public void setUseWindowInsetsController(boolean z) {
        this.z = z;
    }

    public void setVisible(boolean z) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.b;
        boolean z2 = clippableRoundedCornerLayout.getVisibility() == 0;
        clippableRoundedCornerLayout.setVisibility(z ? 0 : 8);
        n();
        j(z ? TransitionState.SHOWN : TransitionState.HIDDEN, z2 != z);
    }

    public void setupWithSearchBar(@Nullable SearchBar searchBar) {
        this.t = searchBar;
        this.o.o = searchBar;
        if (searchBar != null) {
            searchBar.setOnClickListener(new m89(this, 0));
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new k89(this, 1));
                    this.j.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        MaterialToolbar materialToolbar = this.g;
        if (materialToolbar != null && !(materialToolbar.getNavigationIcon() instanceof g13)) {
            int defaultNavigationIconResource = getDefaultNavigationIconResource();
            if (this.t == null) {
                materialToolbar.setNavigationIcon(defaultNavigationIconResource);
            } else {
                Drawable drawableMutate = jx6.p(getContext(), defaultNavigationIconResource).mutate();
                if (materialToolbar.getNavigationIconTint() != null) {
                    n03.g(drawableMutate, materialToolbar.getNavigationIconTint().intValue());
                }
                materialToolbar.setNavigationIcon(new bk3(this.t.getNavigationIcon(), drawableMutate));
                n();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        m(getCurrentTransitionState());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Behavior extends CoordinatorLayout.Behavior<SearchView> {
        public Behavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.t != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }

        public Behavior() {
        }
    }

    public void setHint(int i2) {
        this.j.setHint(i2);
    }

    public void setText(int i2) {
        this.j.setText(i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();
        public String a;
        public int b;

        public SavedState(Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readString();
            this.b = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeString(this.a);
            parcel.writeInt(this.b);
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }
}
