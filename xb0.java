package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.badge.BadgeState$State;
import com.newleaf.app.android.victor.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xb0 extends Drawable implements p9a {
    public final WeakReference a;
    public final g96 b;
    public final q9a c;
    public final Rect d;
    public final yb0 e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4553i;
    public float j;
    public float k;
    public WeakReference l;
    public WeakReference m;

    public xb0(Context context, BadgeState$State badgeState$State) {
        d9a d9aVar;
        WeakReference weakReference = new WeakReference(context);
        this.a = weakReference;
        jna.l(context, jna.g, "Theme.MaterialComponents");
        this.d = new Rect();
        q9a q9aVar = new q9a(this);
        this.c = q9aVar;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = q9aVar.a;
        textPaint.setTextAlign(align);
        yb0 yb0Var = new yb0(context, badgeState$State);
        this.e = yb0Var;
        boolean zF = f();
        BadgeState$State badgeState$State2 = yb0Var.b;
        g96 g96Var = new g96(bh9.a(context, zF ? badgeState$State2.badgeWithTextShapeAppearanceResId.intValue() : badgeState$State2.badgeShapeAppearanceResId.intValue(), f() ? badgeState$State2.badgeWithTextShapeAppearanceOverlayResId.intValue() : badgeState$State2.badgeShapeAppearanceOverlayResId.intValue()).b());
        this.b = g96Var;
        h();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && q9aVar.g != (d9aVar = new d9a(context2, badgeState$State2.badgeTextAppearanceResId.intValue()))) {
            q9aVar.c(d9aVar, context2);
            textPaint.setColor(badgeState$State2.badgeTextColor.intValue());
            invalidateSelf();
            j();
            invalidateSelf();
        }
        if (badgeState$State2.maxCharacterCount != -2) {
            this.f4552h = ((int) Math.pow(10.0d, ((double) badgeState$State2.maxCharacterCount) - 1.0d)) - 1;
        } else {
            this.f4552h = badgeState$State2.maxNumber;
        }
        q9aVar.e = true;
        j();
        invalidateSelf();
        q9aVar.e = true;
        h();
        j();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(badgeState$State2.backgroundColor.intValue());
        if (g96Var.a.c != colorStateListValueOf) {
            g96Var.n(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(badgeState$State2.badgeTextColor.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.l;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.l.get();
            WeakReference weakReference3 = this.m;
            i(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        j();
        setVisible(badgeState$State2.isVisible.booleanValue(), false);
    }

    @Override // defpackage.p9a
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        yb0 yb0Var = this.e;
        BadgeState$State badgeState$State = yb0Var.b;
        BadgeState$State badgeState$State2 = yb0Var.b;
        String str = badgeState$State.text;
        WeakReference weakReference = this.a;
        if (str == null) {
            if (!g()) {
                return null;
            }
            int i2 = this.f4552h;
            if (i2 == -2 || e() <= i2) {
                return NumberFormat.getInstance(badgeState$State2.numberLocale).format(e());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(badgeState$State2.numberLocale, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(i2), Marker.ANY_NON_NULL_MARKER);
        }
        String str2 = yb0Var.b.text;
        int i3 = yb0Var.b.maxCharacterCount;
        if (i3 == -2 || str2 == null || str2.length() <= i3) {
            return str2;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str2.substring(0, i3 - 1), "…");
    }

    public final CharSequence c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        yb0 yb0Var = this.e;
        BadgeState$State badgeState$State = yb0Var.b;
        BadgeState$State badgeState$State2 = yb0Var.b;
        if (badgeState$State.text != null) {
            CharSequence charSequence = badgeState$State2.contentDescriptionForText;
            return charSequence != null ? charSequence : yb0Var.b.text;
        }
        if (!g()) {
            return badgeState$State2.contentDescriptionNumberless;
        }
        if (badgeState$State2.contentDescriptionQuantityStrings == 0 || (context = (Context) this.a.get()) == null) {
            return null;
        }
        int i2 = this.f4552h;
        return (i2 == -2 || e() <= i2) ? context.getResources().getQuantityString(badgeState$State2.contentDescriptionQuantityStrings, e(), Integer.valueOf(e())) : context.getString(badgeState$State2.contentDescriptionExceedsMaxBadgeNumberRes, Integer.valueOf(i2));
    }

    public final FrameLayout d() {
        WeakReference weakReference = this.m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (!f() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        q9a q9aVar = this.c;
        q9aVar.a.getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.g - rect.exactCenterY();
        canvas.drawText(strB, this.f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), q9aVar.a);
    }

    public final int e() {
        yb0 yb0Var = this.e;
        if (yb0Var.b.number != -1) {
            return yb0Var.b.number;
        }
        return 0;
    }

    public final boolean f() {
        return this.e.b.text != null || g();
    }

    public final boolean g() {
        yb0 yb0Var = this.e;
        return yb0Var.b.text == null && yb0Var.b.number != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.e.b.alpha;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        boolean zF = f();
        yb0 yb0Var = this.e;
        this.b.setShapeAppearanceModel(bh9.a(context, zF ? yb0Var.b.badgeWithTextShapeAppearanceResId.intValue() : yb0Var.b.badgeShapeAppearanceResId.intValue(), f() ? yb0Var.b.badgeWithTextShapeAppearanceOverlayResId.intValue() : yb0Var.b.badgeShapeAppearanceOverlayResId.intValue()).b());
        invalidateSelf();
    }

    public final void i(View view, FrameLayout frameLayout) {
        this.l = new WeakReference(view);
        this.m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024f  */
    /* JADX WARN: Code duplicated, block: B:101:0x0267  */
    /* JADX WARN: Code duplicated, block: B:104:0x026c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0279  */
    /* JADX WARN: Code duplicated, block: B:110:0x0286  */
    /* JADX WARN: Code duplicated, block: B:113:0x0293  */
    /* JADX WARN: Code duplicated, block: B:96:0x022e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0246  */
    public final void j() {
        float y;
        float x;
        float y2;
        float x2;
        float height;
        float width;
        WeakReference weakReference = this.a;
        Context context = (Context) weakReference.get();
        WeakReference weakReference2 = this.l;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference3 = this.m;
        ViewGroup viewGroup = weakReference3 != null ? (ViewGroup) weakReference3.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zF = f();
        yb0 yb0Var = this.e;
        float f = zF ? yb0Var.d : yb0Var.c;
        this.f4553i = f;
        if (f != -1.0f) {
            this.j = f;
            this.k = f;
        } else {
            this.j = Math.round((f() ? yb0Var.g : yb0Var.e) / 2.0f);
            this.k = Math.round((f() ? yb0Var.f4616h : yb0Var.f) / 2.0f);
        }
        if (f()) {
            String strB = b();
            float f2 = this.j;
            q9a q9aVar = this.c;
            this.j = Math.max(f2, (q9aVar.a(strB) / 2.0f) + yb0Var.b.badgeHorizontalPadding.intValue());
            float f3 = this.k;
            if (q9aVar.e) {
                q9aVar.b(strB);
            }
            float fMax = Math.max(f3, (q9aVar.d / 2.0f) + yb0Var.b.badgeVerticalPadding.intValue());
            this.k = fMax;
            this.j = Math.max(this.j, fMax);
        }
        BadgeState$State badgeState$State = yb0Var.b;
        BadgeState$State badgeState$State2 = yb0Var.b;
        int i2 = yb0Var.k;
        int iIntValue = badgeState$State.verticalOffsetWithoutText.intValue();
        if (f()) {
            iIntValue = badgeState$State.verticalOffsetWithText.intValue();
            Context context2 = (Context) weakReference.get();
            if (context2 != null) {
                iIntValue = ho.c(ho.b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue, iIntValue - badgeState$State.largeFontVerticalOffsetAdjustment.intValue());
            }
        }
        if (i2 == 0) {
            iIntValue -= Math.round(this.k);
        }
        int iIntValue2 = badgeState$State.additionalVerticalOffset.intValue() + iIntValue;
        int iIntValue3 = badgeState$State2.badgeGravity.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.g = rect3.bottom - iIntValue2;
        } else {
            this.g = rect3.top + iIntValue2;
        }
        int iIntValue4 = f() ? badgeState$State.horizontalOffsetWithText.intValue() : badgeState$State2.horizontalOffsetWithoutText.intValue();
        if (i2 == 1) {
            iIntValue4 += f() ? yb0Var.j : yb0Var.f4617i;
        }
        int iIntValue5 = badgeState$State.additionalHorizontalOffset.intValue() + iIntValue4;
        int iIntValue6 = badgeState$State2.badgeGravity.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            WeakHashMap weakHashMap = d7b.a;
            this.f = view.getLayoutDirection() == 0 ? (rect3.left - this.j) + iIntValue5 : (rect3.right + this.j) - iIntValue5;
        } else {
            WeakHashMap weakHashMap2 = d7b.a;
            this.f = view.getLayoutDirection() == 0 ? (rect3.right + this.j) - iIntValue5 : (rect3.left - this.j) + iIntValue5;
        }
        if (badgeState$State.autoAdjustToWithinGrandparentBounds.booleanValue()) {
            View viewD = d();
            if (viewD != null) {
                FrameLayout frameLayoutD = d();
                if (frameLayoutD == null || frameLayoutD.getId() != R.id.mtrl_anchor_parent) {
                    y = 0.0f;
                    x = 0.0f;
                } else if (viewD.getParent() instanceof View) {
                    y = viewD.getY();
                    x = viewD.getX();
                    viewD = (View) viewD.getParent();
                }
                y2 = viewD.getY() + (this.g - this.k) + y;
                x2 = viewD.getX() + (this.f - this.j) + x;
                if (viewD.getParent() instanceof View) {
                    height = ((this.g + this.k) - (((View) viewD.getParent()).getHeight() - viewD.getY())) + y;
                } else {
                    height = 0.0f;
                }
                if (viewD.getParent() instanceof View) {
                    width = ((this.f + this.j) - (((View) viewD.getParent()).getWidth() - viewD.getX())) + x;
                } else {
                    width = 0.0f;
                }
                if (y2 < 0.0f) {
                    this.g = Math.abs(y2) + this.g;
                }
                if (x2 < 0.0f) {
                    this.f = Math.abs(x2) + this.f;
                }
                if (height > 0.0f) {
                    this.g -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.f -= Math.abs(width);
                }
            } else if (view.getParent() instanceof View) {
                float y3 = view.getY();
                x = view.getX();
                View view2 = (View) view.getParent();
                y = y3;
                viewD = view2;
                y2 = viewD.getY() + (this.g - this.k) + y;
                x2 = viewD.getX() + (this.f - this.j) + x;
                if (viewD.getParent() instanceof View) {
                    height = ((this.g + this.k) - (((View) viewD.getParent()).getHeight() - viewD.getY())) + y;
                } else {
                    height = 0.0f;
                }
                if (viewD.getParent() instanceof View) {
                    width = ((this.f + this.j) - (((View) viewD.getParent()).getWidth() - viewD.getX())) + x;
                } else {
                    width = 0.0f;
                }
                if (y2 < 0.0f) {
                    this.g = Math.abs(y2) + this.g;
                }
                if (x2 < 0.0f) {
                    this.f = Math.abs(x2) + this.f;
                }
                if (height > 0.0f) {
                    this.g -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.f -= Math.abs(width);
                }
            }
        }
        float f4 = this.f;
        float f5 = this.g;
        float f6 = this.j;
        float f7 = this.k;
        rect2.set((int) (f4 - f6), (int) (f5 - f7), (int) (f4 + f6), (int) (f5 + f7));
        float f8 = this.f4553i;
        g96 g96Var = this.b;
        if (f8 != -1.0f) {
            s60 s60VarG = g96Var.a.a.g();
            s60VarG.c(f8);
            g96Var.setShapeAppearanceModel(s60VarG.b());
        }
        if (rect.equals(rect2)) {
            return;
        }
        g96Var.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.p9a
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        yb0 yb0Var = this.e;
        yb0Var.a.alpha = i2;
        yb0Var.b.alpha = i2;
        this.c.a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
