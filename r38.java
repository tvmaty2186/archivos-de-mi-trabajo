package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import razerdp.basepopup.BasePopupWindow$GravityMode;
import razerdp.basepopup.a;
import razerdp.basepopup.b;
import razerdp.basepopup.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class r38 extends ViewGroup implements fm5, dg0 {
    public final u38 a;
    public int b;
    public a c;
    public View d;
    public final Rect e;
    public final Rect f;
    public final Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f4010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f4011i;
    public final Rect j;
    public int k;
    public int l;
    public int m;
    public final int[] n;
    public final Rect o;
    public final q38 p;
    public final boolean q;
    public Rect r;
    public boolean s;
    public boolean t;

    /* JADX WARN: Code duplicated, block: B:4:0x0050  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x015e  */
    /* JADX WARN: Code duplicated, block: B:75:0x016c  */
    public r38(Context context, a aVar) {
        boolean z;
        Drawable drawable;
        rl7 rl7Var;
        ef efVar;
        ef efVar2;
        Drawable drawable2;
        b bVar;
        a aVar2;
        super(context);
        this.e = new Rect();
        this.f = new Rect();
        this.g = new Rect();
        this.f4010h = new Rect();
        this.f4011i = new Rect();
        this.j = new Rect();
        this.n = new int[2];
        this.o = new Rect();
        this.p = new q38();
        this.q = true;
        int i2 = 0;
        this.s = false;
        this.t = false;
        HashMap map = w38.a;
        Activity activityS = bh7.s(context, true);
        if (activityS == null) {
            z = true;
        } else {
            try {
                if ((activityS.getWindow().getAttributes().flags & 1024) == 0) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Exception e) {
                razerdp.util.log.b.b("BasePopup", e);
            }
        }
        this.q = z;
        this.c = aVar;
        aVar.b.put(this, this);
        a aVar3 = this.c;
        aVar3.B = this;
        setClipChildren((aVar3.f4029i & 16) != 0);
        Context context2 = getContext();
        a aVar4 = this.c;
        u38 u38Var = new u38(context2);
        u38Var.b = aVar4;
        u38Var.setClickable(true);
        u38Var.c = new RectF();
        AttributeSet attributeSet = null;
        u38Var.setLayoutAnimation(null);
        if (aVar4 == null) {
            u38Var.setBackgroundColor(0);
        } else if (aVar4.q || (bVar = aVar4.a) == null) {
            aVar4.b.put(u38Var, u38Var);
            drawable = aVar4.z;
            if (drawable != null && (!(drawable instanceof ColorDrawable) || ((ColorDrawable) drawable).getColor() != 0)) {
                efVar2 = new ef(context2, attributeSet, i2);
                drawable2 = aVar4.z;
                if (drawable2 != null || ((drawable2 instanceof ColorDrawable) && ((ColorDrawable) drawable2).getColor() == 0)) {
                    efVar2.setVisibility(8);
                } else {
                    efVar2.b = aVar4;
                    efVar2.setVisibility(0);
                    Drawable drawable3 = aVar4.z;
                    HashMap map2 = w38.a;
                    efVar2.setBackground(drawable3);
                }
                u38Var.a = new rl7(u38Var, efVar2, aVar4);
            }
            rl7Var = u38Var.a;
            if (rl7Var != null && (efVar = (ef) rl7Var.b) != null) {
                u38 u38Var2 = (u38) rl7Var.d;
                u38Var2.addViewInLayout(efVar, -1, u38Var2.generateDefaultLayoutParams());
            }
        } else {
            HashMap map3 = stb.a;
            stb stbVar = rtb.a;
            Activity activity = bVar.d;
            stbVar.getClass();
            HashMap map4 = stb.a;
            LinkedList linkedList = (map4 == null || map4.isEmpty()) ? null : (LinkedList) map4.get(String.valueOf(activity));
            if (linkedList == null || linkedList.isEmpty() || !(linkedList.size() != 1 || (aVar2 = ((c) linkedList.get(0)).c) == null || (2 & aVar2.e) == 0)) {
                aVar4.b.put(u38Var, u38Var);
                drawable = aVar4.z;
                if (drawable != null) {
                    efVar2 = new ef(context2, attributeSet, i2);
                    drawable2 = aVar4.z;
                    if (drawable2 != null) {
                        efVar2.setVisibility(8);
                    } else {
                        efVar2.setVisibility(8);
                    }
                    u38Var.a = new rl7(u38Var, efVar2, aVar4);
                }
                rl7Var = u38Var.a;
                if (rl7Var != null) {
                    u38 u38Var3 = (u38) rl7Var.d;
                    u38Var3.addViewInLayout(efVar, -1, u38Var3.generateDefaultLayoutParams());
                }
            } else {
                Iterator it = linkedList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        a aVar5 = ((c) it.next()).c;
                        if (aVar5 != null) {
                            Drawable drawable4 = aVar5.z;
                            if (drawable4 instanceof ColorDrawable) {
                                if (((ColorDrawable) drawable4).getColor() != 0 && aVar5.z.getAlpha() > 0) {
                                    u38Var.setBackgroundColor(0);
                                }
                            } else if (drawable4 != null) {
                                u38Var.setBackgroundColor(0);
                            }
                        }
                    } else {
                        aVar4.b.put(u38Var, u38Var);
                        drawable = aVar4.z;
                        if (drawable != null) {
                            efVar2 = new ef(context2, attributeSet, i2);
                            drawable2 = aVar4.z;
                            if (drawable2 != null) {
                                efVar2.setVisibility(8);
                            } else {
                                efVar2.setVisibility(8);
                            }
                            u38Var.a = new rl7(u38Var, efVar2, aVar4);
                        }
                        rl7Var = u38Var.a;
                        if (rl7Var != null) {
                            u38 u38Var4 = (u38) rl7Var.d;
                            u38Var4.addViewInLayout(efVar, -1, u38Var4.generateDefaultLayoutParams());
                        }
                    }
                }
            }
        }
        this.a = u38Var;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addViewInLayout(this.a, -1, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // defpackage.dg0
    public final void a(Message message) {
        Rect rect;
        if (message.what != 3 || (rect = this.r) == null) {
            return;
        }
        f(rect, this.s);
    }

    public final int b(int i2, int i3) {
        if ((805306368 & i3) == 0) {
            return i2;
        }
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if ((this.c.I & i3) == 0 && this.q) {
            size -= w38.a();
        }
        a aVar = this.c;
        if ((i3 & aVar.J) == 0) {
            int iD = aVar.d();
            Rect rect = this.c.G;
            int iMin = Math.min(rect.width(), rect.height());
            if (iD == 48 || iD == 80) {
                size -= iMin;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    public final int c(int i2, int i3) {
        if ((805306368 & i3) == 0) {
            return i2;
        }
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        a aVar = this.c;
        if ((i3 & aVar.J) == 0) {
            int iD = aVar.d();
            Rect rect = this.c.G;
            int iMin = Math.min(rect.width(), rect.height());
            if (iD == 3 || iD == 5) {
                size -= iMin;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    public final void d() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.e = 0;
            aVar.B = null;
            aVar.b.remove(this);
        }
        u38 u38Var = this.a;
        if (u38Var != null) {
            rl7 rl7Var = u38Var.a;
            if (rl7Var != null) {
                rl7Var.b = null;
                rl7Var.c = null;
            }
            u38Var.b = null;
            u38Var.a = null;
        }
        View view = this.d;
        if (view != null) {
            view.setOnClickListener(null);
        }
        this.c = null;
        this.d = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        a aVar;
        a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.a.getClass();
        }
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.startTracking(keyEvent, this);
            }
            return true;
        }
        if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled() || (aVar = this.c) == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = aVar.a;
        if ((bVar.c.f4029i & 4) == 0) {
            return false;
        }
        bVar.b(true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        u38 u38Var = this.a;
        if (u38Var == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            boolean zContains = false;
            if (this.d != null) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                View viewFindViewById = this.d.findViewById(this.c.f4028h);
                if (viewFindViewById != null) {
                    Rect rect = this.j;
                    viewFindViewById.getGlobalVisibleRect(rect);
                    zContains = rect.contains(x, y);
                }
            }
            this.t = zContains;
        }
        return this.t ? super.dispatchTouchEvent(motionEvent) : u38Var.dispatchTouchEvent(motionEvent);
    }

    public final WindowManager.LayoutParams e(View view, WindowManager.LayoutParams layoutParams) {
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
        layoutParams2.copyFrom(layoutParams);
        layoutParams2.x = 0;
        layoutParams2.y = 0;
        View viewFindViewById = view.findViewById(this.c.f4028h);
        layoutParams2.width = this.c.c().width;
        layoutParams2.height = this.c.c().height;
        this.k = this.c.c().leftMargin;
        this.l = this.c.c().topMargin;
        this.m = this.c.c().rightMargin;
        this.b = this.c.c().bottomMargin;
        a aVar = this.c;
        Rect rect = aVar.G;
        Activity activity = aVar.a.d;
        HashMap map = w38.a;
        int i2 = 1;
        Activity activityS = bh7.s(activity, true);
        if (activityS != null && !activityS.isFinishing() && !activityS.isDestroyed()) {
            ViewGroup viewGroup = (ViewGroup) activityS.getWindow().getDecorView();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getId() != -1 && childAt.isShown()) {
                    try {
                        if (w38.a.containsKey(activityS.getResources().getResourceEntryName(childAt.getId()).toLowerCase())) {
                            rect.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            break;
                        }
                        continue;
                    } catch (Exception unused) {
                        continue;
                    }
                }
            }
        }
        if (viewFindViewById != null) {
            if (viewFindViewById.hasOnClickListeners()) {
                view.setOnClickListener(null);
            } else {
                view.setOnClickListener(this.p);
            }
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new FrameLayout.LayoutParams(this.c.c());
            } else {
                layoutParams3.width = layoutParams2.width;
                layoutParams3.height = layoutParams2.height;
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams.leftMargin = this.k;
                    marginLayoutParams.rightMargin = this.m;
                    marginLayoutParams.topMargin = this.l;
                    marginLayoutParams.bottomMargin = this.b;
                }
            }
            View view2 = (View) viewFindViewById.getParent();
            if (view2 != null && TextUtils.equals(view2.getClass().getName(), "android.widget.PopupWindow$PopupBackgroundView")) {
                ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                if (layoutParams4 == null) {
                    layoutParams4 = new ViewGroup.LayoutParams(-1, -1);
                } else {
                    layoutParams4.height = -1;
                    layoutParams4.width = -1;
                }
                view2.setLayoutParams(layoutParams4);
            }
            viewFindViewById.setLayoutParams(layoutParams3);
            if (viewFindViewById.isFocusable()) {
                if (viewFindViewById instanceof ViewGroup) {
                    ((ViewGroup) viewFindViewById).setDescendantFocusability(262144);
                }
                if (viewFindViewById.isInTouchMode()) {
                    viewFindViewById.requestFocusFromTouch();
                } else {
                    viewFindViewById.requestFocus();
                }
            }
            a aVar2 = this.c;
            if ((aVar2.f4029i & 1024) != 0) {
                aVar2.getClass();
                View viewFindFocus = viewFindViewById.findFocus();
                if (viewFindFocus != null) {
                    viewFindViewById = viewFindFocus;
                }
                viewFindViewById.postDelayed(new gi5(viewFindViewById, i2), this.c.t);
            }
        }
        return layoutParams2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00ff  */
    public final void f(Rect rect, boolean z) {
        int i2;
        int i3 = this.c.f4029i;
        if ((i3 & 2) == 0 || (i3 & 8) != 0) {
            if ((i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) == 0) {
                HashMap map = w38.a;
                if (py5.e.getResources().getConfiguration().orientation == 2) {
                    return;
                }
                int i4 = this.c.C;
                if (i4 != 32 && i4 != 16) {
                    return;
                }
            }
            if (this.r == null) {
                this.r = new Rect();
            }
            this.r.set(rect);
            this.s = z;
            this.c.getClass();
            a aVar = this.c;
            int i5 = aVar.f4029i;
            View view = this.d;
            int i6 = aVar.x;
            int iHeight = 0;
            boolean z2 = (i5 & 524288) != 0;
            view.getLocationOnScreen(this.n);
            int[] iArr = this.n;
            int i7 = iArr[0];
            int i8 = iArr[1];
            view.getWidth();
            int height = view.getHeight() + i8;
            int i9 = (i8 + height) >> 1;
            int i10 = i6 & 112;
            if (i10 == 16) {
                i2 = (rect.top >> 1) - i9;
            } else if (i10 != 48) {
                i2 = i10 != 80 ? 0 : rect.top - height;
            } else {
                i2 = -i8;
            }
            if (z && rect.height() > 0) {
                a aVar2 = this.c;
                if ((aVar2.f4029i & 262144) != 0) {
                    if (height > rect.height() || !this.o.isEmpty()) {
                        iHeight = i2;
                    }
                } else if (aVar2.e()) {
                    Rect rect2 = this.e;
                    Rect rect3 = this.g;
                    HashMap map2 = w38.a;
                    int iCenterX = rect2.centerX() - rect3.centerX();
                    int iCenterY = rect2.centerY() - rect3.centerY();
                    int i11 = 17;
                    if (iCenterX == 0) {
                        if (iCenterY == 0) {
                            iHeight = 17;
                        } else {
                            iHeight = (iCenterY > 0 ? 80 : 48) | 1;
                        }
                    }
                    if (iCenterY == 0) {
                        if (iCenterX != 0) {
                            i11 = (iCenterX > 0 ? 5 : 3) | 16;
                        }
                        iHeight = i11;
                    }
                    if (iHeight == 0) {
                        iHeight = (iCenterX <= 0 ? 3 : 5) | (iCenterY <= 0 ? 48 : 80);
                    }
                    if ((iHeight & 112) == 48) {
                        iHeight = i2 - this.c.y.height();
                    } else {
                        iHeight = i2;
                    }
                } else {
                    iHeight = i2;
                }
                this.c.getClass();
                this.c.getClass();
            }
            View view2 = this.d;
            if (z2) {
                view2.animate().cancel();
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                viewPropertyAnimatorAnimate.translationX(0.0f);
                if (iHeight != 0) {
                    viewPropertyAnimatorAnimate.translationYBy(iHeight);
                } else {
                    viewPropertyAnimatorAnimate.translationY(0.0f);
                }
                viewPropertyAnimatorAnimate.start();
            } else {
                view2.setTranslationX(z ? 0.0f + view2.getTranslationX() : 0.0f);
                View view3 = this.d;
                view3.setTranslationY(z ? view3.getTranslationY() + iHeight : iHeight);
            }
            Rect rect4 = this.o;
            if (z) {
                rect4.set(rect);
            } else {
                rect4.setEmpty();
            }
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        a aVar = this.c;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        Rect rect = aVar.G;
        if (windowInsets.hasStableInsets() && rect.isEmpty() && measuredWidth > 0 && measuredHeight > 0) {
            rect.set(0, measuredHeight - windowInsets.getStableInsetBottom(), measuredWidth, measuredHeight);
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.c;
        if (aVar != null) {
            aVar.e &= -2;
            uz uzVar = aVar.c;
            if (uzVar != null) {
                post(uzVar);
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new gi5(this, configuration));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a.getClass();
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a.getClass();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0265  */
    /* JADX WARN: Code duplicated, block: B:158:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:163:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:166:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:176:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:183:0x0324  */
    /* JADX WARN: Code duplicated, block: B:185:0x0328  */
    /* JADX WARN: Code duplicated, block: B:186:0x0329 A[PHI: r4
      0x0329: PHI (r4v23 int) = (r4v22 int), (r4v27 int) binds: [B:182:0x0322, B:185:0x0328] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:187:0x032b  */
    /* JADX WARN: Code duplicated, block: B:197:0x034e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0359  */
    /* JADX WARN: Code duplicated, block: B:207:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int iMin;
        int[] iArr;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Rect rect;
        b bVar;
        Rect rect2;
        a aVar;
        int i13;
        int i14;
        int left;
        int top;
        int right;
        int bottom;
        int i15;
        rl7 rl7Var;
        ef efVar;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int[] iArr2 = this.n;
        getLocationOnScreen(iArr2);
        int childCount = getChildCount();
        int i29 = 0;
        int i30 = 0;
        while (i30 < childCount) {
            View childAt = getChildAt(i30);
            if (childAt.getVisibility() == 8) {
                iArr = iArr2;
                i6 = childCount;
                i12 = i29;
                i8 = i30;
            } else {
                Rect rect3 = this.f4011i;
                rect3.set(i2, i3, i4, i5);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i31 = this.c.I;
                u38 u38Var = this.a;
                if ((i31 & (childAt == u38Var ? 268435456 : 536870912)) == 0) {
                    int iA = rect3.top;
                    if (iA == 0) {
                        iA = w38.a() + iA;
                    }
                    rect3.top = iA;
                } else {
                    rect3.top = i29;
                }
                int iD = this.c.d();
                a aVar2 = this.c;
                if ((aVar2.J & (childAt != u38Var ? 536870912 : 268435456)) == 0) {
                    Rect rect4 = aVar2.G;
                    iMin = Math.min(rect4.width(), rect4.height());
                } else {
                    iMin = 0;
                }
                iArr = iArr2;
                if (iD == 3) {
                    rect3.left += iMin;
                } else if (iD == 5) {
                    rect3.right -= iMin;
                } else if (iD == 48) {
                    rect3.top += iMin;
                } else if (iD == 80) {
                    rect3.bottom -= iMin;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(this.c.w, 0);
                this.c.getClass();
                this.c.getClass();
                a aVar3 = this.c;
                int i32 = aVar3.f4029i;
                if ((i32 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0) {
                    z2 = false;
                } else {
                    if ((i32 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 && aVar3.A == 0) {
                        aVar3.A = 48;
                    }
                    if (aVar3.A != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (childAt == u38Var) {
                    aVar3.getClass();
                    this.c.getClass();
                    rect3.offset(0, 0);
                    int i33 = rect3.left;
                    childAt.layout(i33, rect3.top, getMeasuredWidth() + i33, getMeasuredHeight() + rect3.top);
                    i6 = childCount;
                    i8 = i30;
                    i12 = 0;
                } else {
                    Rect rect5 = aVar3.y;
                    Rect rect6 = this.g;
                    rect6.set(rect5);
                    i6 = childCount;
                    rect6.offset(-iArr[0], -iArr[1]);
                    boolean zE = this.c.e();
                    a aVar4 = this.c;
                    BasePopupWindow$GravityMode basePopupWindow$GravityMode = aVar4.u;
                    BasePopupWindow$GravityMode basePopupWindow$GravityMode2 = BasePopupWindow$GravityMode.ALIGN_TO_ANCHOR_SIDE;
                    boolean z3 = basePopupWindow$GravityMode == basePopupWindow$GravityMode2;
                    boolean z4 = aVar4.v == basePopupWindow$GravityMode2;
                    int i34 = absoluteGravity & 7;
                    boolean z5 = z3;
                    Rect rect7 = this.f4010h;
                    boolean z6 = z4;
                    if (i34 == 1) {
                        if (zE) {
                            rect7.left = (rect6.centerX() - (rect6.left + (measuredWidth >> 1))) + rect6.left;
                        } else {
                            rect7.left = rect3.left + ((rect3.width() - measuredWidth) >> 1);
                        }
                        i7 = this.k - this.m;
                    } else if (i34 != 3) {
                        if (i34 != 5) {
                            if (zE) {
                                rect7.left = rect6.left;
                            } else {
                                rect7.left = rect3.left;
                            }
                            i7 = this.k;
                        } else {
                            if (zE) {
                                int i35 = rect6.right;
                                if (z5) {
                                    i35 -= measuredWidth;
                                }
                                rect7.left = i35;
                                if (z5) {
                                    i28 = this.m;
                                } else {
                                    i7 = this.k;
                                }
                            } else {
                                rect7.left = rect3.right - measuredWidth;
                                i28 = this.m;
                            }
                            i7 = -i28;
                        }
                    } else if (zE) {
                        int i36 = rect6.left;
                        if (!z5) {
                            i36 -= measuredWidth;
                        }
                        rect7.left = i36;
                        if (z5) {
                            i7 = this.k;
                        } else {
                            i28 = this.m;
                            i7 = -i28;
                        }
                    } else {
                        rect7.left = rect3.left;
                        i7 = this.k;
                    }
                    int i37 = i7;
                    int i38 = absoluteGravity & 112;
                    i8 = i30;
                    if (i38 == 16) {
                        if (zE) {
                            rect7.top = (rect6.centerY() - (rect6.bottom + (measuredHeight >> 1))) + rect6.bottom;
                        } else {
                            rect7.top = rect3.top + ((rect3.height() - measuredHeight) >> 1);
                        }
                        i9 = this.l - this.b;
                    } else if (i38 == 80) {
                        if (zE) {
                            int i39 = rect6.bottom;
                            if (z6) {
                                i39 -= measuredHeight;
                            }
                            rect7.top = i39;
                            if (z6) {
                                i27 = this.b;
                            } else {
                                i9 = this.l;
                            }
                        } else {
                            rect7.top = rect3.bottom - measuredHeight;
                            i27 = this.b;
                        }
                        i9 = -i27;
                    } else if (zE) {
                        int i40 = rect6.top;
                        if (!z6) {
                            i40 -= measuredHeight;
                        }
                        rect7.top = i40;
                        if (z6) {
                            i9 = this.l;
                        } else {
                            i27 = this.b;
                            i9 = -i27;
                        }
                    } else {
                        rect7.top = rect3.top;
                        i9 = this.l;
                    }
                    int i41 = i9;
                    a aVar5 = this.c;
                    if ((aVar5.f4029i & 256) == 0 || !aVar5.e()) {
                        i10 = i41;
                    } else {
                        if (i38 != 48) {
                            if (!z6 && measuredHeight > rect3.bottom - rect6.bottom) {
                                i10 = i41 - (((rect7.top + measuredHeight) + i41) - rect6.top);
                            } else {
                                i10 = i41;
                            }
                        } else if (!z6 && measuredHeight > rect6.top) {
                            i10 = (rect6.bottom - rect7.top) + i41;
                        } else {
                            i10 = i41;
                        }
                        if (i34 != 3) {
                            if (i34 == 5 && !z5 && measuredWidth > rect3.right - rect6.right) {
                                i11 = (rect6.left - ((rect7.left + measuredWidth) + i37)) + i37;
                            }
                        } else if (!z5 && measuredWidth > rect6.left) {
                            i11 = (rect6.right - rect7.left) + i37;
                        }
                        int i42 = rect7.left;
                        int i43 = rect7.top;
                        rect7.set(i42, i43, measuredWidth + i42, measuredHeight + i43);
                        rect7.offset(i11, i10);
                        if (rect3.contains(rect7)) {
                            i12 = 0;
                        } else {
                            i16 = rect7.left;
                            i17 = rect3.left;
                            if (i16 < i17) {
                                rect7.offsetTo(i17, rect7.top);
                            }
                            i18 = rect7.right;
                            i19 = rect3.right;
                            if (i18 > i19) {
                                i24 = i18 - i19;
                                i25 = rect7.left;
                                i26 = rect3.left;
                                if (i24 > i25 - i26) {
                                    rect7.offsetTo(i26, rect7.top);
                                    rect7.right = rect3.right;
                                } else {
                                    rect7.offset(-i24, 0);
                                }
                            }
                            i20 = rect7.top;
                            i21 = rect3.top;
                            if (i20 < i21) {
                                rect7.offsetTo(rect7.left, i21);
                            }
                            i22 = rect7.bottom;
                            i23 = rect3.bottom;
                            if (i22 > i23) {
                                i12 = 0;
                                rect7.offset(0, -(i22 - i23));
                            } else {
                                i12 = 0;
                            }
                        }
                        childAt.layout(rect7.left, rect7.top, rect7.right, rect7.bottom);
                        if (z2) {
                            aVar = this.c;
                            if ((aVar.f4029i & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 && aVar.A == 0) {
                                aVar.A = 48;
                            }
                            int i44 = aVar.A;
                            i13 = rect7.top;
                            i14 = rect7.bottom;
                            left = u38Var.getLeft();
                            top = u38Var.getTop();
                            right = u38Var.getRight();
                            bottom = u38Var.getBottom();
                            i15 = i44 & 112;
                            if (i15 == 48) {
                                i14 = bottom;
                            } else if (i15 != 80) {
                                i13 = top;
                                i14 = bottom;
                            } else {
                                i13 = top;
                            }
                            rl7Var = u38Var.a;
                            if (rl7Var != null && (efVar = (ef) rl7Var.b) != null) {
                                efVar.layout(left, i13, right, i14);
                            }
                            u38Var.c.set(left, i13, right, i14);
                        }
                        rect = this.e;
                        rect.set(rect7);
                        bVar = this.c.a;
                        if (bVar != null) {
                            bVar.g(rect, rect6);
                        }
                        rect2 = this.f;
                        if (!rect2.equals(rect7)) {
                            a aVar6 = this.c;
                            rect2.width();
                            rect2.height();
                            rect7.width();
                            rect7.height();
                            b bVar2 = aVar6.a;
                            rect2.set(rect7);
                        }
                    }
                    i11 = i37;
                    int i45 = rect7.left;
                    int i46 = rect7.top;
                    rect7.set(i45, i46, measuredWidth + i45, measuredHeight + i46);
                    rect7.offset(i11, i10);
                    if (rect3.contains(rect7)) {
                        i16 = rect7.left;
                        i17 = rect3.left;
                        if (i16 < i17) {
                            rect7.offsetTo(i17, rect7.top);
                        }
                        i18 = rect7.right;
                        i19 = rect3.right;
                        if (i18 > i19) {
                            i24 = i18 - i19;
                            i25 = rect7.left;
                            i26 = rect3.left;
                            if (i24 > i25 - i26) {
                                rect7.offsetTo(i26, rect7.top);
                                rect7.right = rect3.right;
                            } else {
                                rect7.offset(-i24, 0);
                            }
                        }
                        i20 = rect7.top;
                        i21 = rect3.top;
                        if (i20 < i21) {
                            rect7.offsetTo(rect7.left, i21);
                        }
                        i22 = rect7.bottom;
                        i23 = rect3.bottom;
                        if (i22 > i23) {
                            i12 = 0;
                            rect7.offset(0, -(i22 - i23));
                        } else {
                            i12 = 0;
                        }
                    } else {
                        i12 = 0;
                    }
                    childAt.layout(rect7.left, rect7.top, rect7.right, rect7.bottom);
                    if (z2) {
                        aVar = this.c;
                        if ((aVar.f4029i & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                            aVar.A = 48;
                        }
                        int i47 = aVar.A;
                        i13 = rect7.top;
                        i14 = rect7.bottom;
                        left = u38Var.getLeft();
                        top = u38Var.getTop();
                        right = u38Var.getRight();
                        bottom = u38Var.getBottom();
                        i15 = i47 & 112;
                        if (i15 == 48) {
                            i14 = bottom;
                        } else if (i15 != 80) {
                            i13 = top;
                            i14 = bottom;
                        } else {
                            i13 = top;
                        }
                        rl7Var = u38Var.a;
                        if (rl7Var != null) {
                            efVar.layout(left, i13, right, i14);
                        }
                        u38Var.c.set(left, i13, right, i14);
                    }
                    rect = this.e;
                    rect.set(rect7);
                    bVar = this.c.a;
                    if (bVar != null) {
                        bVar.g(rect, rect6);
                    }
                    rect2 = this.f;
                    if (!rect2.equals(rect7)) {
                        a aVar7 = this.c;
                        rect2.width();
                        rect2.height();
                        rect7.width();
                        rect7.height();
                        b bVar3 = aVar7.a;
                        rect2.set(rect7);
                    }
                }
            }
            i30 = i8 + 1;
            i29 = i12;
            iArr2 = iArr;
            childCount = i6;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        eg0 eg0Var;
        eg0 eg0Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        int childCount = getChildCount();
        int i9 = 0;
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt == this.a) {
                measureChild(childAt, c(i2, 268435456), b(i3, 268435456));
            } else {
                int iC = c(i2, 536870912);
                int iB = b(i3, 536870912);
                if (childAt != null && childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    int size = View.MeasureSpec.getSize(iC);
                    int size2 = View.MeasureSpec.getSize(iB);
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(iC, i9, layoutParams.width);
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(iB, i9, layoutParams.height);
                    int size3 = View.MeasureSpec.getSize(childMeasureSpec);
                    int size4 = View.MeasureSpec.getSize(childMeasureSpec2);
                    int mode = View.MeasureSpec.getMode(childMeasureSpec);
                    int mode2 = View.MeasureSpec.getMode(childMeasureSpec2);
                    int absoluteGravity = Gravity.getAbsoluteGravity(this.c.w, i9);
                    a aVar = this.c;
                    boolean z = (aVar.f4029i & 4096) != 0;
                    if (aVar.e()) {
                        a aVar2 = this.c;
                        Rect rect = aVar2.y;
                        int i11 = rect.left;
                        int i12 = rect.top;
                        int i13 = rect.right;
                        int i14 = size - i13;
                        int i15 = rect.bottom;
                        int i16 = size2 - i15;
                        BasePopupWindow$GravityMode basePopupWindow$GravityMode = aVar2.u;
                        BasePopupWindow$GravityMode basePopupWindow$GravityMode2 = BasePopupWindow$GravityMode.ALIGN_TO_ANCHOR_SIDE;
                        if (basePopupWindow$GravityMode == basePopupWindow$GravityMode2) {
                            i5 = size - i11;
                            i6 = i13;
                        } else {
                            i5 = i11;
                            i6 = i14;
                        }
                        if (aVar2.v == basePopupWindow$GravityMode2) {
                            i7 = size2 - i12;
                            i8 = i15;
                        } else {
                            i7 = i12;
                            i8 = i16;
                        }
                        int i17 = absoluteGravity & 7;
                        i4 = childCount;
                        boolean z2 = z;
                        if (i17 != 3) {
                            if (i17 == 5) {
                                if (layoutParams.width == -1) {
                                    size3 = i6;
                                } else if (z2) {
                                    size3 = Math.min(size3, i6);
                                }
                            }
                        } else if (layoutParams.width == -1) {
                            size3 = i5;
                        } else if (z2) {
                            size3 = Math.min(size3, i5);
                        }
                        int i18 = absoluteGravity & 112;
                        if (i18 != 48) {
                            if (i18 == 80) {
                                if (layoutParams.height == -1) {
                                    size4 = i8;
                                } else if (z2) {
                                    size4 = Math.min(size4, i8);
                                }
                            }
                        } else if (layoutParams.height == -1) {
                            size4 = i7;
                        } else if (z2) {
                            size4 = Math.min(size4, i7);
                        }
                    } else {
                        i4 = childCount;
                    }
                    a aVar3 = this.c;
                    if (aVar3.e() && (((eg0Var2 = aVar3.E) == null || !eg0Var2.a) && (aVar3.f4029i & 33554432) != 0)) {
                        size3 = this.c.y.width();
                    }
                    a aVar4 = this.c;
                    if (aVar4.e() && (((eg0Var = aVar4.E) == null || !eg0Var.a) && (aVar4.f4029i & 67108864) != 0)) {
                        size4 = this.c.y.height();
                    }
                    this.c.getClass();
                    this.c.getClass();
                    this.c.getClass();
                    this.c.getClass();
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, mode);
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size4, mode2);
                    View viewFindViewById = childAt.findViewById(this.c.f4028h);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                        int i19 = layoutParams2.width;
                        if (i19 > 0) {
                            layoutParams2.width = Math.min(i19, size3);
                        }
                        int i20 = layoutParams2.height;
                        if (i20 > 0) {
                            layoutParams2.height = Math.min(i20, size4);
                        }
                    }
                    childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                i10++;
                childCount = i4;
                i9 = 0;
            }
            i4 = childCount;
            i10++;
            childCount = i4;
            i9 = 0;
        }
        setMeasuredDimension(i2, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a.getClass();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        b bVar;
        super.onWindowFocusChanged(z);
        a aVar = this.c;
        if (aVar == null || (bVar = aVar.a) == null) {
            return;
        }
        bVar.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
