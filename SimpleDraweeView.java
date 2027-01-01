package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.drawee.a;
import defpackage.gf8;
import defpackage.l09;
import defpackage.qwa;
import defpackage.rq7;
import defpackage.sq7;
import defpackage.t0;
import defpackage.ut4;
import defpackage.w34;
import defpackage.xt4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class SimpleDraweeView extends GenericDraweeView {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static sq7 f897i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t0 f898h;

    public SimpleDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context, attributeSet);
    }

    public final void d(Context context, AttributeSet attributeSet) {
        int resourceId;
        try {
            w34.y();
            if (isInEditMode()) {
                getTopLevelDrawable().setVisible(true, false);
                getTopLevelDrawable().invalidateSelf();
            } else {
                gf8.l(f897i, "SimpleDraweeView was not initialized!");
                this.f898h = f897i.get();
            }
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.b);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(1)) {
                        e(Uri.parse(typedArrayObtainStyledAttributes.getString(1)));
                    } else if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1)) != -1) {
                        if (isInEditMode()) {
                            setImageResource(resourceId);
                        } else {
                            setActualImageResource(resourceId);
                        }
                    }
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
            w34.y();
        } catch (Throwable th2) {
            w34.y();
            throw th2;
        }
    }

    public final void e(Uri uri) {
        t0 t0Var = this.f898h;
        t0Var.b = null;
        rq7 rq7Var = (rq7) t0Var;
        if (uri == null) {
            rq7Var.c = null;
        } else {
            xt4 xt4VarD = xt4.d(uri);
            xt4VarD.e = l09.d;
            rq7Var.c = xt4VarD.a();
        }
        rq7Var.g = getController();
        setController(rq7Var.a());
    }

    public t0 getControllerBuilder() {
        return this.f898h;
    }

    public void setActualImageResource(int i2) {
        Uri uri = qwa.a;
        e(new Uri.Builder().scheme("res").path(String.valueOf(i2)).build());
    }

    public void setImageRequest(ut4 ut4Var) {
        t0 t0Var = this.f898h;
        t0Var.c = ut4Var;
        t0Var.g = getController();
        setController(t0Var.a());
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageResource(int i2) {
        super.setImageResource(i2);
    }

    public void setImageURI(String str) {
        e(str != null ? Uri.parse(str) : null);
    }

    public SimpleDraweeView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        d(context, attributeSet);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        e(uri);
    }
}
