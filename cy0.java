package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.splash.a;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cy0 implements w29 {
    public int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;

    public cy0(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i2, bh9 bh9Var, Rect rect) {
        abc.o(rect.left);
        abc.o(rect.top);
        abc.o(rect.right);
        abc.o(rect.bottom);
        this.b = rect;
        this.c = colorStateList2;
        this.d = colorStateList;
        this.e = colorStateList3;
        this.a = i2;
        this.f = bh9Var;
    }

    public static cy0 b(int i2, Context context) {
        abc.n("Cannot create a CalendarItemStyle with a styleResId of 0", i2 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, pe8.C);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListN = jr0.n(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListN2 = jr0.n(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListN3 = jr0.n(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        bh9 bh9VarB = bh9.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0)).b();
        typedArrayObtainStyledAttributes.recycle();
        return new cy0(colorStateListN, colorStateListN2, colorStateListN3, dimensionPixelSize, bh9VarB, rect);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r9 < r2.b) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r9, defpackage.gl7 r11) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.d
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r1 = r8.e
            java.util.PriorityQueue r1 = (java.util.PriorityQueue) r1
            int r2 = r8.a
            if (r2 == 0) goto L9e
            r3 = -1
            if (r2 == r3) goto L27
            int r2 = r1.size()
            int r4 = r8.a
            if (r2 < r4) goto L27
            java.lang.Object r2 = r1.peek()
            qs8 r2 = (defpackage.qs8) r2
            int r4 = defpackage.jya.a
            long r4 = r2.b
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 >= 0) goto L27
            goto L9e
        L27:
            java.lang.Object r2 = r8.c
            java.util.ArrayDeque r2 = (java.util.ArrayDeque) r2
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L37
            gl7 r2 = new gl7
            r2.<init>()
            goto L3d
        L37:
            java.lang.Object r2 = r2.pop()
            gl7 r2 = (defpackage.gl7) r2
        L3d:
            int r4 = r11.a()
            r2.C(r4)
            byte[] r4 = r11.a
            int r11 = r11.b
            byte[] r5 = r2.a
            int r6 = r2.a()
            r7 = 0
            java.lang.System.arraycopy(r4, r11, r5, r7, r6)
            java.lang.Object r11 = r8.f
            qs8 r11 = (defpackage.qs8) r11
            if (r11 == 0) goto L64
            long r4 = r11.b
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 != 0) goto L64
            java.util.ArrayList r8 = r11.a
            r8.add(r2)
            return
        L64:
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L70
            qs8 r11 = new qs8
            r11.<init>()
            goto L76
        L70:
            java.lang.Object r11 = r0.pop()
            qs8 r11 = (defpackage.qs8) r11
        L76:
            java.util.ArrayList r0 = r11.a
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 == 0) goto L82
            r7 = 1
        L82:
            defpackage.bxb.h(r7)
            boolean r4 = r0.isEmpty()
            defpackage.bxb.m(r4)
            r11.b = r9
            r0.add(r2)
            r1.add(r11)
            r8.f = r11
            int r9 = r8.a
            if (r9 == r3) goto L9d
            r8.c(r9)
        L9d:
            return
        L9e:
            java.lang.Object r8 = r8.b
            rs8 r8 = (defpackage.rs8) r8
            r8.c(r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy0.a(long, gl7):void");
    }

    public void c(int i2) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i2) {
            qs8 qs8Var = (qs8) priorityQueue.poll();
            int i3 = jya.a;
            int i4 = 0;
            while (true) {
                arrayList = qs8Var.a;
                if (i4 >= arrayList.size()) {
                    break;
                }
                ((rs8) this.b).c(qs8Var.b, (gl7) arrayList.get(i4));
                ((ArrayDeque) this.c).push((gl7) arrayList.get(i4));
                i4++;
            }
            arrayList.clear();
            qs8 qs8Var2 = (qs8) this.f;
            if (qs8Var2 != null && qs8Var2.b == qs8Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(qs8Var);
        }
    }

    public void d(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        ColorStateList colorStateList3 = (ColorStateList) this.c;
        g96 g96Var = new g96();
        g96 g96Var2 = new g96();
        bh9 bh9Var = (bh9) this.f;
        g96Var.setShapeAppearanceModel(bh9Var);
        g96Var2.setShapeAppearanceModel(bh9Var);
        if (colorStateList == null) {
            colorStateList = (ColorStateList) this.d;
        }
        g96Var.n(colorStateList);
        float f = this.a;
        ColorStateList colorStateList4 = (ColorStateList) this.e;
        g96Var.t(f);
        g96Var.s(colorStateList4);
        if (colorStateList2 == null) {
            colorStateList2 = colorStateList3;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList3.withAlpha(30), g96Var, g96Var2);
        Rect rect = (Rect) this.b;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap weakHashMap = d7b.a;
        textView.setBackground(insetDrawable);
    }

    @Override // defpackage.w29
    public void onError() {
        ((t97) this.f).invoke(null);
    }

    @Override // defpackage.w29
    public void s(d dVar) {
        dVar.getClass();
        SVGAImageView sVGAImageView = (SVGAImageView) this.b;
        sVGAImageView.setImageDrawable(new t29(dVar));
        sVGAImageView.d();
        a aVar = (a) this.c;
        ds5 ds5Var = (ds5) this.d;
        FrameLayout frameLayout = (FrameLayout) this.e;
        int i2 = this.a;
        t97 t97Var = (t97) this.f;
        aVar.getClass();
        a.m(ds5Var, frameLayout, i2, t97Var);
    }

    public cy0(rs8 rs8Var) {
        this.b = rs8Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public cy0(SVGAImageView sVGAImageView, a aVar, ds5 ds5Var, FrameLayout frameLayout, int i2, t97 t97Var) {
        this.b = sVGAImageView;
        this.c = aVar;
        this.d = ds5Var;
        this.e = frameLayout;
        this.a = i2;
        this.f = t97Var;
    }
}
