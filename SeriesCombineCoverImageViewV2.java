package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.tiktok.util.UrlConst;
import defpackage.cd1;
import defpackage.e05;
import defpackage.fd9;
import defpackage.hd9;
import defpackage.l2c;
import defpackage.ld9;
import defpackage.lu0;
import defpackage.m31;
import defpackage.m96;
import defpackage.md9;
import defpackage.mv8;
import defpackage.nz;
import defpackage.pq1;
import defpackage.px8;
import defpackage.q7a;
import defpackage.qt4;
import defpackage.re8;
import defpackage.wt4;
import defpackage.wu8;
import defpackage.y02;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/newleaf/app/android/victor/view/SeriesCombineCoverImageViewV2;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "", "urls", "", "setImageUrls", "(Ljava/util/List;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesCombineCoverImageViewV2 extends View {
    public static final /* synthetic */ int p = 0;
    public final Paint a;
    public final Paint b;
    public final int[] c;
    public final Drawable d;
    public final ArrayList e;
    public final ArrayList f;
    public final Path g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ld9 f2388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f2389i;
    public List j;
    public final ArrayList k;
    public mv8 l;
    public wt4 m;
    public int n;
    public ImageLoadState o;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.view.SeriesCombineCoverImageViewV2$setImageUrls$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, StringsKt.class, "trim", "trim(Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String str) {
            str.getClass();
            return StringsKt.x0(str).toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesCombineCoverImageViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Object next;
        Object next2;
        super(context, attributeSet);
        context.getClass();
        this.a = new Paint(7);
        this.b = new Paint(1);
        this.c = new int[]{pq1.getColor(context, R.color.rs_fills_backgrounds_bg_5), pq1.getColor(context, R.color.rs_fills_backgrounds_bg_4), pq1.getColor(context, R.color.rs_fills_backgrounds_bg_3)};
        Drawable drawable = pq1.getDrawable(context, R.drawable.bg_rs_fills_backgrounds_bg_5_corner8_icon_r_v2);
        ld9 ld9Var = null;
        this.d = drawable != null ? drawable.mutate() : null;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new Path();
        float f = getResources().getDisplayMetrics().density;
        int iC = m96.c(91.0f * f);
        int iC2 = m96.c(120.0f * f);
        float f2 = f * 8.0f;
        int iC3 = m96.c(f2);
        int iC4 = m96.c(f2);
        SeriesCombineCoverDirection seriesCombineCoverDirection = SeriesCombineCoverDirection.START;
        ld9 ld9Var2 = new ld9(iC, iC2, 0.9f, 3, iC3, iC4, seriesCombineCoverDirection, SeriesCombineCoverAlignment.CENTER);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, re8.r);
            typedArrayObtainStyledAttributes.getClass();
            try {
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, iC);
                int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iC2);
                float f3 = typedArrayObtainStyledAttributes.getFloat(5, 0.9f);
                int i2 = typedArrayObtainStyledAttributes.getInt(4, 3);
                int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, iC3);
                int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iC4);
                hd9 hd9Var = SeriesCombineCoverDirection.Companion;
                int i3 = typedArrayObtainStyledAttributes.getInt(2, seriesCombineCoverDirection.getValue());
                hd9Var.getClass();
                Iterator<E> it = SeriesCombineCoverDirection.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((SeriesCombineCoverDirection) next).getValue() != i3);
                SeriesCombineCoverDirection seriesCombineCoverDirection2 = (SeriesCombineCoverDirection) next;
                SeriesCombineCoverDirection seriesCombineCoverDirection3 = seriesCombineCoverDirection2 == null ? SeriesCombineCoverDirection.START : seriesCombineCoverDirection2;
                fd9 fd9Var = SeriesCombineCoverAlignment.Companion;
                int i4 = typedArrayObtainStyledAttributes.getInt(0, ld9Var2.f3556h.getValue());
                fd9Var.getClass();
                Iterator<E> it2 = SeriesCombineCoverAlignment.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (((SeriesCombineCoverAlignment) next2).getValue() != i4);
                SeriesCombineCoverAlignment seriesCombineCoverAlignment = (SeriesCombineCoverAlignment) next2;
                ld9 ld9Var3 = new ld9(dimensionPixelSize, dimensionPixelSize2, f3, i2, dimensionPixelSize3, dimensionPixelSize4, seriesCombineCoverDirection3, seriesCombineCoverAlignment == null ? SeriesCombineCoverAlignment.CENTER : seriesCombineCoverAlignment);
                if (dimensionPixelSize > 0 && dimensionPixelSize2 > 0 && 1 <= i2 && i2 < 11 && Math.abs(f3) <= Float.MAX_VALUE && f3 > 0.0f && f3 <= 1.0f && dimensionPixelSize3 >= 0 && dimensionPixelSize4 >= 0) {
                    int i5 = i2 - 1;
                    if ((((long) dimensionPixelSize3) * ((long) i5)) + ((long) dimensionPixelSize) <= 2147483647L) {
                        if (dimensionPixelSize3 <= dimensionPixelSize * ((float) Math.pow(f3, i5))) {
                            ld9Var = ld9Var3;
                        }
                    }
                }
                ld9Var2 = ld9Var != null ? ld9Var : ld9Var2;
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f2388h = ld9Var2;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f2389i = emptyList;
        this.j = emptyList;
        this.k = new ArrayList();
        this.o = ImageLoadState.EMPTY;
        f();
    }

    public final void a(Canvas canvas, RectF rectF, int i2) {
        Drawable drawable;
        if (i2 == 0 && (drawable = this.d) != null) {
            drawable.setBounds(m96.c(rectF.left), m96.c(rectF.top), m96.c(rectF.right), m96.c(rectF.bottom));
            drawable.draw(canvas);
            return;
        }
        int[] iArr = this.c;
        iArr.getClass();
        int length = iArr.length - 1;
        if (i2 > length) {
            i2 = length;
        }
        int i3 = iArr[i2];
        Paint paint = this.b;
        paint.setColor(i3);
        canvas.drawRect(rectF, paint);
    }

    public final void b(wt4 wt4Var, int i2) {
        if (isAttachedToWindow() && this.m == wt4Var && wt4Var.a == this.n && !wt4Var.f && i2 >= 0) {
            ArrayList arrayList = this.k;
            if (i2 < arrayList.size()) {
                arrayList.set(i2, null);
                wt4Var.e = true;
                c(wt4Var, i2);
                invalidate();
            }
        }
    }

    public final void c(wt4 wt4Var, int i2) {
        Set set = wt4Var.d;
        if (set.add(Integer.valueOf(i2)) && set.size() >= wt4Var.b) {
            this.o = wt4Var.e ? ImageLoadState.FAILED : ImageLoadState.READY;
        }
    }

    public final void d(ImageLoadState imageLoadState) {
        wt4 wt4Var = this.m;
        if (wt4Var != null) {
            wt4Var.f = true;
        }
        this.n++;
        this.m = null;
        mv8 mv8Var = this.l;
        this.l = null;
        this.k.clear();
        this.o = imageLoadState;
        if (wt4Var != null) {
            List list = wt4Var.c;
            if (mv8Var != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    mv8Var.l((q7a) it.next());
                }
            }
            list.clear();
            wt4Var.d.clear();
        }
    }

    public final void e() {
        Object objH;
        if (!isAttachedToWindow() || this.j.isEmpty()) {
            return;
        }
        IntRange intRangeG = cd1.g(this.j);
        ArrayList arrayList = new ArrayList();
        e05 it = intRangeG.iterator();
        while (it.c) {
            Object next = it.next();
            String str = (String) this.j.get(((Number) next).intValue());
            if (d.y(str, "http://", true) || d.y(str, UrlConst.HTTPS, true)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            this.o = ImageLoadState.READY;
            invalidate();
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(com.bumptech.glide.a.e(this));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        mv8 mv8Var = (mv8) objH;
        if (mv8Var == null) {
            this.o = ImageLoadState.FAILED;
            invalidate();
            return;
        }
        wt4 wt4Var = new wt4(this.n, arrayList.size());
        this.l = mv8Var;
        this.m = wt4Var;
        this.o = ImageLoadState.LOADING;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int iIntValue = ((Number) obj).intValue();
            String str2 = (String) this.j.get(iIntValue);
            c cVar = new c(this, wt4Var, iIntValue);
            wt4Var.c.add(cVar);
            ld9 ld9Var = this.f2388h;
            float fPow = (float) Math.pow(ld9Var.c, iIntValue);
            int iC = m96.c(ld9Var.a * fPow);
            if (iC < 1) {
                iC = 1;
            }
            int iC2 = m96.c(ld9Var.b * fPow);
            if (iC2 < 1) {
                iC2 = 1;
            }
            wu8 wu8VarH = mv8Var.h();
            List list = qt4.a;
            wu8 wu8Var = (wu8) ((wu8) wu8VarH.S(qt4.a(str2, new ImageProcessOptions(Integer.valueOf(iC), null, null, 6, null))).t(iC, iC2)).B(new m31());
            wu8Var.L(cVar, null, wu8Var, lu0.g);
        }
    }

    public final void f() {
        ResolvedCoverDirection resolvedCoverDirection;
        float f;
        RectF rectF;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ld9 ld9Var = this.f2388h;
        int i2 = ld9Var.d;
        int i3 = ld9Var.a;
        float f2 = ld9Var.e;
        boolean z = getLayoutDirection() == 1;
        int i4 = md9.$EnumSwitchMapping$1[ld9Var.g.ordinal()];
        if (i4 == 1) {
            resolvedCoverDirection = z ? ResolvedCoverDirection.RIGHT : ResolvedCoverDirection.LEFT;
        } else {
            if (i4 != 2) {
                l2c.g();
                return;
            }
            resolvedCoverDirection = z ? ResolvedCoverDirection.LEFT : ResolvedCoverDirection.RIGHT;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            float fPow = (float) Math.pow(ld9Var.c, i5);
            float f3 = i3 * fPow;
            int i6 = ld9Var.b;
            float f4 = i6 * fPow;
            int i7 = md9.$EnumSwitchMapping$0[ld9Var.f3556h.ordinal()];
            if (i7 == 1) {
                f = 0.0f;
            } else if (i7 == 2) {
                f = (i6 - f4) / 2.0f;
            } else {
                if (i7 != 3) {
                    l2c.g();
                    return;
                }
                f = i6 - f4;
            }
            ResolvedCoverDirection resolvedCoverDirection2 = ResolvedCoverDirection.LEFT;
            float f5 = resolvedCoverDirection == resolvedCoverDirection2 ? ((i2 - 1) - i5) * f2 : (i3 - f3) + (i5 * f2);
            RectF rectF2 = new RectF(f5, f, f3 + f5, f4 + f);
            arrayList.add(rectF2);
            if (i5 == 0) {
                rectF = null;
            } else {
                if (resolvedCoverDirection == resolvedCoverDirection2) {
                    float f6 = rectF2.left;
                    rectF = new RectF(f6, rectF2.top, f6 + f2, rectF2.bottom);
                } else {
                    float f7 = rectF2.right;
                    rectF = new RectF(f7 - f2, rectF2.top, f7, rectF2.bottom);
                }
                rectF.intersect(rectF2);
            }
            arrayList2.add(rectF);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        ImageLoadState imageLoadState;
        super.onAttachedToWindow();
        if (this.j.isEmpty() || (imageLoadState = this.o) == ImageLoadState.LOADING || imageLoadState == ImageLoadState.READY) {
            return;
        }
        ArrayList arrayList = this.k;
        if (arrayList.size() != this.j.size()) {
            arrayList.clear();
            int size = this.j.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(null);
            }
            invalidate();
        }
        e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        d(ImageLoadState.EMPTY);
        invalidate();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:9:0x0037, B:12:0x0041, B:15:0x0047, B:17:0x0059, B:19:0x005f, B:20:0x0066), top: B:28:0x0037 }] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        ArrayList arrayList = this.e;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i2 = size - 1;
            Bitmap bitmap = (Bitmap) CollectionsKt.R(size, this.k);
            RectF rectF = (RectF) arrayList.get(size);
            RectF rectF2 = (RectF) CollectionsKt.R(size, this.f);
            Path path = this.g;
            if (!rectF.isEmpty()) {
                int iSave = canvas.save();
                if (rectF2 != null) {
                    try {
                        if (!rectF2.isEmpty()) {
                            canvas.clipRect(rectF2);
                            path.reset();
                            float f = this.f2388h.f;
                            path.addRoundRect(rectF, f, f, Path.Direction.CW);
                            canvas.clipPath(path);
                            if (bitmap != null || bitmap.isRecycled()) {
                                a(canvas, rectF, size);
                            } else {
                                canvas.drawBitmap(bitmap, (Rect) null, rectF, this.a);
                            }
                        }
                    } catch (Throwable th) {
                        canvas.restoreToCount(iSave);
                        throw th;
                    }
                } else {
                    path.reset();
                    float f2 = this.f2388h.f;
                    path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
                    canvas.clipPath(path);
                    if (bitmap != null) {
                        a(canvas, rectF, size);
                    } else {
                        a(canvas, rectF, size);
                    }
                }
                canvas.restoreToCount(iSave);
            }
            if (i2 < 0) {
                return;
            } else {
                size = i2;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        ld9 ld9Var = this.f2388h;
        setMeasuredDimension(View.resolveSize(((ld9Var.d - 1) * ld9Var.e) + ld9Var.a, i2), View.resolveSize(ld9Var.b, i3));
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        f();
        invalidate();
    }

    public final void setImageUrls(@NotNull List<String> urls) {
        ImageLoadState imageLoadState;
        urls.getClass();
        List listN = kotlin.sequences.a.n(kotlin.sequences.a.m(kotlin.sequences.a.j(new nz(urls, 1), AnonymousClass1.INSTANCE), 10));
        this.f2389i = listN;
        List listL0 = CollectionsKt.l0(listN, this.f2388h.d);
        if (Intrinsics.b(listL0, this.j) && ((imageLoadState = this.o) == ImageLoadState.LOADING || imageLoadState == ImageLoadState.READY)) {
            return;
        }
        this.j = listL0;
        d(ImageLoadState.EMPTY);
        ArrayList arrayList = this.k;
        arrayList.clear();
        int size = this.j.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(null);
        }
        invalidate();
        if (!isAttachedToWindow() || this.j.isEmpty()) {
            return;
        }
        e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SeriesCombineCoverImageViewV2(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ SeriesCombineCoverImageViewV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
