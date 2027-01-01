package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x0b extends o0b {
    public static final PorterDuff.Mode j = PorterDuff.Mode.SRC_IN;
    public v0b b;
    public PorterDuffColorFilter c;
    public ColorFilter d;
    public boolean e;
    public boolean f;
    public final float[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f4531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f4532i;

    public x0b() {
        this.f = true;
        this.g = new float[9];
        this.f4531h = new Matrix();
        this.f4532i = new Rect();
        v0b v0bVar = new v0b();
        v0bVar.c = null;
        v0bVar.d = j;
        v0bVar.b = new u0b();
        this.b = v0bVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return false;
        }
        n03.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f4532i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter == null) {
            colorFilter = this.c;
        }
        Matrix matrix = this.f4531h;
        canvas.getMatrix(matrix);
        float[] fArr = this.g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(VttCssStyle.STYLE_HAS_SHADOW_WIDTH, iWidth);
        int iMin2 = Math.min(VttCssStyle.STYLE_HAS_SHADOW_WIDTH, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && o03.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        v0b v0bVar = this.b;
        Bitmap bitmap = v0bVar.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != v0bVar.f.getHeight()) {
            v0bVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            v0bVar.k = true;
        }
        boolean z = this.f;
        v0b v0bVar2 = this.b;
        if (!z) {
            v0bVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(v0bVar2.f);
            u0b u0bVar = v0bVar2.b;
            u0bVar.a(u0bVar.g, u0b.p, canvas2, iMin, iMin2);
        } else if (v0bVar2.k || v0bVar2.g != v0bVar2.c || v0bVar2.f4331h != v0bVar2.d || v0bVar2.j != v0bVar2.e || v0bVar2.f4332i != v0bVar2.b.getRootAlpha()) {
            v0b v0bVar3 = this.b;
            v0bVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(v0bVar3.f);
            u0b u0bVar2 = v0bVar3.b;
            u0bVar2.a(u0bVar2.g, u0b.p, canvas3, iMin, iMin2);
            v0b v0bVar4 = this.b;
            v0bVar4.g = v0bVar4.c;
            v0bVar4.f4331h = v0bVar4.d;
            v0bVar4.f4332i = v0bVar4.b.getRootAlpha();
            v0bVar4.j = v0bVar4.e;
            v0bVar4.k = false;
        }
        v0b v0bVar5 = this.b;
        if (v0bVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (v0bVar5.l == null) {
                Paint paint2 = new Paint();
                v0bVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            v0bVar5.l.setAlpha(v0bVar5.b.getRootAlpha());
            v0bVar5.l.setColorFilter(colorFilter);
            paint = v0bVar5.l;
        }
        canvas.drawBitmap(v0bVar5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getAlpha() : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.a;
        return drawable != null ? n03.c(drawable) : this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.a != null) {
            return new w0b(this.a.getConstantState());
        }
        this.b.a = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.f4246i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.f4245h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i2;
        int i3;
        int i4;
        int i5;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.a;
        if (drawable != null) {
            n03.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        v0b v0bVar = this.b;
        v0bVar.b = new u0b();
        TypedArray typedArrayB = f6c.B(resources, theme, attributeSet, sa2.a);
        v0b v0bVar2 = this.b;
        u0b u0bVar = v0bVar2.b;
        int iV = f6c.v(typedArrayB, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (iV == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (iV != 5) {
            if (iV != 9) {
                switch (iV) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        v0bVar2.d = mode;
        ColorStateList colorStateListT = f6c.t(typedArrayB, xmlPullParser, theme);
        if (colorStateListT != null) {
            v0bVar2.c = colorStateListT;
        }
        boolean z = v0bVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayB.getBoolean(5, z);
        }
        v0bVar2.e = z;
        float f = u0bVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayB.getFloat(7, f);
        }
        u0bVar.j = f;
        float f2 = u0bVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayB.getFloat(8, f2);
        }
        u0bVar.k = f2;
        if (u0bVar.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayB.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayB.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        u0bVar.f4245h = typedArrayB.getDimension(3, u0bVar.f4245h);
        int i7 = 2;
        float dimension = typedArrayB.getDimension(2, u0bVar.f4246i);
        u0bVar.f4246i = dimension;
        if (u0bVar.f4245h <= 0.0f) {
            throw new XmlPullParserException(typedArrayB.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayB.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = u0bVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayB.getFloat(4, alpha);
        }
        u0bVar.setAlpha(alpha);
        String string = typedArrayB.getString(0);
        if (string != null) {
            u0bVar.m = string;
            u0bVar.o.put(string, u0bVar);
        }
        typedArrayB.recycle();
        v0bVar.a = getChangingConfigurations();
        int i8 = 1;
        v0bVar.k = true;
        v0b v0bVar3 = this.b;
        u0b u0bVar2 = v0bVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        r0b r0bVar = u0bVar2.g;
        uy uyVar = u0bVar2.o;
        arrayDeque.push(r0bVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i8 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
            if (eventType == i7) {
                String name = xmlPullParser.getName();
                r0b r0bVar2 = (r0b) arrayDeque.peek();
                i2 = depth;
                if (MBridgeConstans.DYNAMIC_VIEW_WX_PATH.equals(name)) {
                    q0b q0bVar = new q0b();
                    q0bVar.e = 0.0f;
                    q0bVar.g = 1.0f;
                    q0bVar.f3925h = 1.0f;
                    q0bVar.f3926i = 0.0f;
                    q0bVar.j = 1.0f;
                    q0bVar.k = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    q0bVar.l = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    q0bVar.m = join2;
                    q0bVar.n = 4.0f;
                    TypedArray typedArrayB2 = f6c.B(resources, theme, attributeSet, sa2.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayB2.getString(0);
                        if (string2 != null) {
                            q0bVar.b = string2;
                        }
                        String string3 = typedArrayB2.getString(2);
                        if (string3 != null) {
                            q0bVar.a = n39.h(string3);
                        }
                        q0bVar.f = f6c.u(typedArrayB2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = q0bVar.f3925h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayB2.getFloat(12, f3);
                        }
                        q0bVar.f3925h = f3;
                        int i9 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayB2.getInt(8, -1) : -1;
                        Paint.Cap cap3 = q0bVar.l;
                        if (i9 == 0) {
                            cap = cap2;
                        } else if (i9 != 1) {
                            cap = i9 != 2 ? cap3 : Paint.Cap.SQUARE;
                        } else {
                            cap = Paint.Cap.ROUND;
                        }
                        q0bVar.l = cap;
                        int i10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayB2.getInt(9, -1) : -1;
                        Paint.Join join3 = q0bVar.m;
                        if (i10 == 0) {
                            join = join2;
                        } else if (i10 != 1) {
                            join = i10 != 2 ? join3 : Paint.Join.BEVEL;
                        } else {
                            join = Paint.Join.ROUND;
                        }
                        q0bVar.m = join;
                        float f4 = q0bVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayB2.getFloat(10, f4);
                        }
                        q0bVar.n = f4;
                        q0bVar.d = f6c.u(typedArrayB2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = q0bVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayB2.getFloat(11, f5);
                        }
                        q0bVar.g = f5;
                        float f6 = q0bVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayB2.getFloat(4, f6);
                        }
                        q0bVar.e = f6;
                        float f7 = q0bVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayB2.getFloat(6, f7);
                        }
                        q0bVar.j = f7;
                        float f8 = q0bVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayB2.getFloat(7, f8);
                        }
                        q0bVar.k = f8;
                        float f9 = q0bVar.f3926i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayB2.getFloat(5, f9);
                        }
                        q0bVar.f3926i = f9;
                        int i11 = q0bVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i11 = typedArrayB2.getInt(13, i11);
                        }
                        q0bVar.c = i11;
                    }
                    typedArrayB2.recycle();
                    r0bVar2.b.add(q0bVar);
                    if (q0bVar.getPathName() != null) {
                        uyVar.put(q0bVar.getPathName(), q0bVar);
                    }
                    v0bVar3.a = v0bVar3.a;
                    i5 = 1;
                    z2 = false;
                } else {
                    if ("clip-path".equals(name)) {
                        p0b p0bVar = new p0b();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayB3 = f6c.B(resources, theme, attributeSet, sa2.d);
                            String string4 = typedArrayB3.getString(0);
                            if (string4 != null) {
                                p0bVar.b = string4;
                            }
                            String string5 = typedArrayB3.getString(1);
                            if (string5 != null) {
                                p0bVar.a = n39.h(string5);
                            }
                            p0bVar.c = !f6c.x(xmlPullParser, "fillType") ? 0 : typedArrayB3.getInt(2, 0);
                            typedArrayB3.recycle();
                        }
                        r0bVar2.b.add(p0bVar);
                        if (p0bVar.getPathName() != null) {
                            uyVar.put(p0bVar.getPathName(), p0bVar);
                        }
                        v0bVar3.a = v0bVar3.a;
                    } else if ("group".equals(name)) {
                        r0b r0bVar3 = new r0b();
                        TypedArray typedArrayB4 = f6c.B(resources, theme, attributeSet, sa2.b);
                        float f10 = r0bVar3.c;
                        if (f6c.x(xmlPullParser, TJAdUnitConstants.String.ROTATION)) {
                            f10 = typedArrayB4.getFloat(5, f10);
                        }
                        r0bVar3.c = f10;
                        i5 = 1;
                        r0bVar3.d = typedArrayB4.getFloat(1, r0bVar3.d);
                        r0bVar3.e = typedArrayB4.getFloat(2, r0bVar3.e);
                        float f11 = r0bVar3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayB4.getFloat(3, f11);
                        }
                        r0bVar3.f = f11;
                        float f12 = r0bVar3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayB4.getFloat(4, f12);
                        }
                        r0bVar3.g = f12;
                        float f13 = r0bVar3.f3998h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayB4.getFloat(6, f13);
                        }
                        r0bVar3.f3998h = f13;
                        float f14 = r0bVar3.f3999i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayB4.getFloat(7, f14);
                        }
                        r0bVar3.f3999i = f14;
                        String string6 = typedArrayB4.getString(0);
                        if (string6 != null) {
                            r0bVar3.k = string6;
                        }
                        r0bVar3.c();
                        typedArrayB4.recycle();
                        r0bVar2.b.add(r0bVar3);
                        arrayDeque.push(r0bVar3);
                        if (r0bVar3.getGroupName() != null) {
                            uyVar.put(r0bVar3.getGroupName(), r0bVar3);
                        }
                        v0bVar3.a = v0bVar3.a;
                    }
                    i5 = 1;
                }
                i4 = i5;
                i3 = 3;
            } else {
                i2 = depth;
                i3 = i6;
                i4 = 1;
                if (eventType == i3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i6 = i3;
            i8 = i4;
            depth = i2;
            i7 = 2;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.c = a(v0bVar.c, v0bVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.isAutoMirrored() : this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        v0b v0bVar = this.b;
        if (v0bVar == null) {
            return false;
        }
        u0b u0bVar = v0bVar.b;
        if (u0bVar.n == null) {
            u0bVar.n = Boolean.valueOf(u0bVar.g.a());
        }
        if (u0bVar.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.b.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.e && super.mutate() == this) {
            v0b v0bVar = this.b;
            v0b v0bVar2 = new v0b();
            v0bVar2.c = null;
            v0bVar2.d = j;
            if (v0bVar != null) {
                v0bVar2.a = v0bVar.a;
                u0b u0bVar = new u0b(v0bVar.b);
                v0bVar2.b = u0bVar;
                if (v0bVar.b.e != null) {
                    u0bVar.e = new Paint(v0bVar.b.e);
                }
                if (v0bVar.b.d != null) {
                    v0bVar2.b.d = new Paint(v0bVar.b.d);
                }
                v0bVar2.c = v0bVar.c;
                v0bVar2.d = v0bVar.d;
                v0bVar2.e = v0bVar.e;
            }
            this.b = v0bVar2;
            this.e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        v0b v0bVar = this.b;
        ColorStateList colorStateList = v0bVar.c;
        if (colorStateList == null || (mode = v0bVar.d) == null) {
            z = false;
        } else {
            this.c = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        u0b u0bVar = v0bVar.b;
        if (u0bVar.n == null) {
            u0bVar.n = Boolean.valueOf(u0bVar.g.a());
        }
        if (u0bVar.n.booleanValue()) {
            boolean zB = v0bVar.b.g.b(iArr);
            v0bVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.b.b.getRootAlpha() != i2) {
            this.b.b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.b.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i2) {
        Drawable drawable = this.a;
        if (drawable != null) {
            n03.g(drawable, i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.a;
        if (drawable != null) {
            n03.h(drawable, colorStateList);
            return;
        }
        v0b v0bVar = this.b;
        if (v0bVar.c != colorStateList) {
            v0bVar.c = colorStateList;
            this.c = a(colorStateList, v0bVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.a;
        if (drawable != null) {
            n03.i(drawable, mode);
            return;
        }
        v0b v0bVar = this.b;
        if (v0bVar.d != mode) {
            v0bVar.d = mode;
            this.c = a(v0bVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public x0b(v0b v0bVar) {
        this.f = true;
        this.g = new float[9];
        this.f4531h = new Matrix();
        this.f4532i = new Rect();
        this.b = v0bVar;
        this.c = a(v0bVar.c, v0bVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
