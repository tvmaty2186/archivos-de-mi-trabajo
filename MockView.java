package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import defpackage.we8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MockView extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public boolean d;
    public boolean e;
    public String f;
    public final Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f189i;
    public int j;
    public int k;

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.g = new Rect();
        this.f188h = Color.argb(255, 0, 0, 0);
        this.f189i = Color.argb(255, 200, 200, 200);
        this.j = Color.argb(255, 50, 50, 50);
        this.k = 4;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, we8.m);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 1) {
                    this.f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                } else if (index == 0) {
                    this.f188h = typedArrayObtainStyledAttributes.getColor(index, this.f188h);
                } else if (index == 2) {
                    this.j = typedArrayObtainStyledAttributes.getColor(index, this.j);
                } else if (index == 3) {
                    this.f189i = typedArrayObtainStyledAttributes.getColor(index, this.f189i);
                } else if (index == 5) {
                    this.e = typedArrayObtainStyledAttributes.getBoolean(index, this.e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f == null) {
            try {
                this.f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i3 = this.f188h;
        Paint paint = this.a;
        paint.setColor(i3);
        paint.setAntiAlias(true);
        int i4 = this.f189i;
        Paint paint2 = this.b;
        paint2.setColor(i4);
        paint2.setAntiAlias(true);
        this.c.setColor(this.j);
        this.k = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.k);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.d) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f, f2, this.a);
            canvas2.drawLine(0.0f, f2, f, 0.0f, this.a);
            canvas2.drawLine(0.0f, 0.0f, f, 0.0f, this.a);
            canvas2.drawLine(f, 0.0f, f, f2, this.a);
            canvas2.drawLine(f, f2, 0.0f, f2, this.a);
            canvas2.drawLine(0.0f, f2, 0.0f, 0.0f, this.a);
        } else {
            canvas2 = canvas;
        }
        String str = this.f;
        if (str == null || !this.e) {
            return;
        }
        int length = str.length();
        Paint paint = this.b;
        Rect rect = this.g;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i2 = rect.left;
        int i3 = this.k;
        rect.set(i2 - i3, rect.top - i3, rect.right + i3, rect.bottom + i3);
        canvas2.drawRect(rect, this.c);
        canvas2.drawText(this.f, fWidth, fHeight, paint);
    }

    public MockView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.g = new Rect();
        this.f188h = Color.argb(255, 0, 0, 0);
        this.f189i = Color.argb(255, 200, 200, 200);
        this.j = Color.argb(255, 50, 50, 50);
        this.k = 4;
        a(context, attributeSet);
    }
}
