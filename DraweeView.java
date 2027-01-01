package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import defpackage.d13;
import defpackage.d74;
import defpackage.e13;
import defpackage.f13;
import defpackage.i93;
import defpackage.nl4;
import defpackage.pt;
import defpackage.q0;
import defpackage.tv;
import defpackage.vz;
import defpackage.w34;
import defpackage.xi3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class DraweeView<DH extends f13> extends ImageView {
    public static boolean g = false;
    public final vz a;
    public float b;
    public pt c;
    public boolean d;
    public boolean e;
    public Object f;

    public DraweeView(Context context) {
        super(context);
        this.a = new vz(0);
        this.b = 0.0f;
        this.d = false;
        this.e = false;
        this.f = null;
        a(context);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        g = z;
    }

    public final void a(Context context) {
        try {
            w34.y();
            if (this.d) {
                return;
            }
            boolean z = true;
            this.d = true;
            this.c = new pt(null);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!g || context.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.e = z;
        } finally {
            w34.y();
        }
    }

    public final void b() {
        Drawable drawable;
        if (!this.e || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public float getAspectRatio() {
        return this.b;
    }

    public d13 getController() {
        return (d13) this.c.b;
    }

    public Object getExtraData() {
        return this.f;
    }

    public DH getHierarchy() {
        DH dh = (DH) this.c.g;
        dh.getClass();
        return dh;
    }

    public Drawable getTopLevelDrawable() {
        f13 f13Var = (f13) this.c.g;
        if (f13Var == null) {
            return null;
        }
        return ((d74) f13Var).d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        pt ptVar = this.c;
        ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
        ptVar.e = true;
        ptVar.d();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        pt ptVar = this.c;
        ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
        ptVar.e = false;
        ptVar.d();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        b();
        pt ptVar = this.c;
        ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
        ptVar.e = true;
        ptVar.d();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        vz vzVar = this.a;
        vzVar.b = i2;
        vzVar.c = i3;
        float f = this.b;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (f > 0.0f && layoutParams != null) {
            int i4 = layoutParams.height;
            if (i4 == 0 || i4 == -2) {
                vzVar.c = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(vzVar.b) - paddingRight) / f) + paddingBottom), vzVar.c), 1073741824);
            } else {
                int i5 = layoutParams.width;
                if (i5 == 0 || i5 == -2) {
                    vzVar.b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(vzVar.c) - paddingBottom) * f) + paddingRight), vzVar.b), 1073741824);
                }
            }
        }
        super.onMeasure(vzVar.b, vzVar.c);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        b();
        pt ptVar = this.c;
        ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
        ptVar.e = false;
        ptVar.d();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pt ptVar = this.c;
        if (ptVar.f()) {
            q0 q0Var = (q0) ((d13) ptVar.b);
            q0Var.getClass();
            Class cls = q0.s;
            xi3.a.getClass();
            if (nl4.z(2)) {
                xi3.j(cls, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(q0Var)), q0Var.f3921h, motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        b();
    }

    public void setAspectRatio(float f) {
        if (f == this.b) {
            return;
        }
        this.b = f;
        requestLayout();
    }

    public void setController(d13 d13Var) {
        this.c.i(d13Var);
        f13 f13Var = (f13) this.c.g;
        super.setImageDrawable(f13Var == null ? null : ((d74) f13Var).d);
    }

    public void setExtraData(Object obj) {
        this.f = obj;
    }

    public void setHierarchy(DH dh) {
        this.c.j(dh);
        f13 f13Var = (f13) this.c.g;
        super.setImageDrawable(f13Var == null ? null : ((d74) f13Var).d);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        a(getContext());
        this.c.i(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        a(getContext());
        this.c.i(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i2) {
        a(getContext());
        this.c.i(null);
        super.setImageResource(i2);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        a(getContext());
        this.c.i(null);
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public final String toString() {
        i93 i93VarJ0 = tv.j0(this);
        pt ptVar = this.c;
        i93VarJ0.y(ptVar != null ? ptVar.toString() : "<no holder set>", "holder");
        return i93VarJ0.toString();
    }

    public DraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new vz(0);
        this.b = 0.0f;
        this.d = false;
        this.e = false;
        this.f = null;
        a(context);
    }

    public DraweeView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new vz(0);
        this.b = 0.0f;
        this.d = false;
        this.e = false;
        this.f = null;
        a(context);
    }
}
