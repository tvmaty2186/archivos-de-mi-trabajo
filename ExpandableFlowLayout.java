package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.he7;
import defpackage.re8;
import defpackage.yz0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR*\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R$\u0010 \u001a\u00020\b2\u0006\u0010 \u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010#R$\u0010$\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010#R$\u0010(\u001a\u00020'2\u0006\u0010(\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/view/ExpandableFlowLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "value", "h", "I", "getMaxRows", "()I", "maxRows", "", "n", "Z", "isSupportExpanded", "()Z", "setSupportExpanded", "(Z)V", "Lhe7;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lhe7;", "getListener", "()Lhe7;", "setListener", "(Lhe7;)V", "flow", "isFlow", "setFlow", "childSpacing", "getChildSpacing", "setChildSpacing", "(I)V", "childSpacingForLastRow", "getChildSpacingForLastRow", "setChildSpacingForLastRow", "", "rowSpacing", "getRowSpacing", "()F", "setRowSpacing", "(F)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExpandableFlowLayout extends ViewGroup {
    public final Paint a;
    public boolean b;
    public int c;
    public int d;
    public float e;
    public float f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final int maxRows;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2363i;
    public final float j;
    public int k;
    public float l;
    public float m;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isSupportExpanded;
    public final ArrayList o;
    public final ArrayList p;
    public final ArrayList q;
    public final ArrayList r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableFlowLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = true;
        this.c = 0;
        this.d = -65538;
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = 0;
        this.maxRows = Integer.MAX_VALUE;
        this.j = 16.0f;
        this.isSupportExpanded = true;
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, re8.f4044h, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            this.b = typedArrayObtainStyledAttributes.getBoolean(2, true);
            try {
                this.c = typedArrayObtainStyledAttributes.getInt(0, 0);
            } catch (NumberFormatException unused) {
                this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) a(0.0f));
            }
            try {
                this.d = typedArrayObtainStyledAttributes.getInt(1, -65538);
            } catch (NumberFormatException unused2) {
                this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) a(0.0f));
            }
            try {
                this.e = typedArrayObtainStyledAttributes.getInt(5, 0);
            } catch (NumberFormatException unused3) {
                this.e = typedArrayObtainStyledAttributes.getDimension(5, a(0.0f));
            }
            this.maxRows = typedArrayObtainStyledAttributes.getInt(4, Integer.MAX_VALUE);
            setSupportExpanded(typedArrayObtainStyledAttributes.getBoolean(6, true));
            this.g = typedArrayObtainStyledAttributes.getInteger(3, 0);
            typedArrayObtainStyledAttributes.recycle();
            setWillNotDraw(false);
            this.a = new Paint();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static float b(int i2, int i3, int i4, int i5) {
        if (i2 != -65536) {
            return i2;
        }
        if (i5 > 1) {
            return (i3 - i4) / (i5 - 1);
        }
        return 0.0f;
    }

    public final float a(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public final boolean c() {
        if (this.isSupportExpanded) {
            return this.maxRows < this.r.size();
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (indexOfChild(view) < this.s || this.f2363i) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        attributeSet.getClass();
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: getChildSpacing, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: getChildSpacingForLastRow, reason: from getter */
    public final int getD() {
        return this.d;
    }

    @Nullable
    public final he7 getListener() {
        return null;
    }

    public final int getMaxRows() {
        return this.maxRows;
    }

    /* JADX INFO: renamed from: getRowSpacing, reason: from getter */
    public final float getE() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (c()) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), this.f2363i ? R.drawable.flowlayout_fold : R.drawable.flowlayout_expand);
            int width = bitmapDecodeResource.getWidth();
            int height = bitmapDecodeResource.getHeight();
            int iA = (int) a(this.j);
            canvas.drawBitmap(bitmapDecodeResource, (getMeasuredWidth() - width) / 2, ((iA - height) / 2) + (getMeasuredHeight() - iA), this.a);
            bitmapDecodeResource.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!c()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int pointerId = motionEvent.getPointerId(0);
        float x = motionEvent.getX(pointerId);
        float y = motionEvent.getY(pointerId);
        return x > 0.0f && x < ((float) getWidth()) && y > ((float) getHeight()) - a(this.j) && y < ((float) getHeight());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int width;
        int i6;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList;
        int i10;
        int i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        ArrayList arrayList2 = this.r;
        int size = arrayList2.size();
        int i12 = this.maxRows;
        if (i12 < size) {
            size = i12;
        }
        if (this.f2363i) {
            size = arrayList2.size();
        }
        int i13 = size - 1;
        if (i13 < 0) {
            return;
        }
        int i14 = 0;
        int i15 = 0;
        while (true) {
            Object obj = arrayList2.get(i14);
            obj.getClass();
            int iIntValue = ((Number) obj).intValue();
            Object obj2 = this.p.get(i14);
            obj2.getClass();
            int iIntValue2 = ((Number) obj2).intValue();
            Object obj3 = this.q.get(i14);
            obj3.getClass();
            int iIntValue3 = ((Number) obj3).intValue();
            Object obj4 = this.o.get(i14);
            obj4.getClass();
            float fFloatValue = ((Number) obj4).floatValue();
            int measuredWidth = (getMeasuredWidth() - paddingLeft) - paddingRight;
            int i16 = this.g;
            int i17 = 8;
            if (i16 == 0) {
                width = paddingLeft;
            } else if (i16 == 8) {
                width = ((measuredWidth - iIntValue2) / 2) + paddingLeft;
            } else if (i16 == 4) {
                width = getWidth() - paddingRight;
            } else {
                width = paddingLeft;
            }
            int i18 = 0;
            while (i18 < iIntValue && i15 < getChildCount()) {
                i15++;
                View childAt = getChildAt(i15);
                paddingLeft = paddingLeft;
                if (childAt.getVisibility() != i17) {
                    int i19 = i18 + 1;
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        i7 = marginLayoutParams.leftMargin;
                        i6 = marginLayoutParams.rightMargin;
                        i8 = marginLayoutParams.topMargin;
                    } else {
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                    }
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (i16 == 0) {
                        i9 = paddingTop;
                        int i20 = width + i7;
                        arrayList = arrayList2;
                        int i21 = i9 + i8;
                        i10 = iIntValue;
                        i11 = i19;
                        childAt.layout(i20, i21, i20 + measuredWidth2, i21 + measuredHeight);
                    } else {
                        i9 = paddingTop;
                        arrayList = arrayList2;
                        i10 = iIntValue;
                        i11 = i19;
                        if (i16 == 8) {
                            int i22 = width + i7;
                            int i23 = i9 + i8;
                            childAt.layout(i22, i23, i22 + measuredWidth2, i23 + measuredHeight);
                        } else if (i16 == 4) {
                            int i24 = width - i6;
                            int i25 = i9 + i8;
                            childAt.layout(i24 - measuredWidth2, i25, i24, i25 + measuredHeight);
                            width -= (int) (((measuredWidth2 + fFloatValue) + i7) + i6);
                            paddingRight = paddingRight;
                            paddingTop = i9;
                            arrayList2 = arrayList;
                            iIntValue = i10;
                            i18 = i11;
                            i17 = 8;
                        } else {
                            paddingLeft = paddingLeft;
                            paddingRight = paddingRight;
                            i15 = i15;
                            arrayList2 = arrayList;
                            iIntValue = i10;
                            i18 = i11;
                            i17 = 8;
                            paddingTop = i9;
                        }
                    }
                    width += (int) (measuredWidth2 + fFloatValue + i7 + i6);
                    paddingRight = paddingRight;
                    paddingTop = i9;
                    arrayList2 = arrayList;
                    iIntValue = i10;
                    i18 = i11;
                    i17 = 8;
                }
            }
            int i26 = paddingLeft;
            int i27 = paddingRight;
            ArrayList arrayList3 = arrayList2;
            paddingTop += (int) (iIntValue3 + this.f);
            if (i14 == i13) {
                return;
            }
            i14++;
            paddingLeft = i26;
            paddingRight = i27;
            arrayList2 = arrayList3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x027b  */
    /* JADX WARN: Code duplicated, block: B:104:0x027f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0283  */
    /* JADX WARN: Code duplicated, block: B:107:0x0285  */
    /* JADX WARN: Code duplicated, block: B:75:0x0223  */
    /* JADX WARN: Code duplicated, block: B:78:0x0228  */
    /* JADX WARN: Code duplicated, block: B:85:0x023c  */
    /* JADX WARN: Code duplicated, block: B:87:0x023f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0247  */
    /* JADX WARN: Code duplicated, block: B:90:0x024d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0252  */
    /* JADX WARN: Code duplicated, block: B:93:0x025b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0266  */
    /* JADX WARN: Code duplicated, block: B:99:0x026d  */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Float fValueOf;
        int paddingRight;
        int i10;
        int paddingBottom;
        int size;
        float f2;
        int iA;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        super.onMeasure(i2, i3);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size3 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        ArrayList arrayList = this.o;
        arrayList.clear();
        ArrayList arrayList2 = this.r;
        arrayList2.clear();
        ArrayList arrayList3 = this.p;
        arrayList3.clear();
        ArrayList arrayList4 = this.q;
        arrayList4.clear();
        this.s = 0;
        int childCount = getChildCount();
        int paddingLeft = (size2 - getPaddingLeft()) - getPaddingRight();
        boolean z = mode != 0 && this.b;
        int i18 = this.c;
        if (i18 == -65536 && mode == 0) {
            i18 = 0;
        }
        float f3 = i18 == -65536 ? 0 : i18;
        int i19 = childCount - 1;
        int size4 = this.maxRows;
        if (i19 >= 0) {
            i4 = i18;
            f = f3;
            int i20 = 0;
            i6 = 0;
            i7 = 0;
            int i21 = 0;
            i8 = 0;
            int i22 = 0;
            while (true) {
                i19 = i19;
                View childAt = getChildAt(i20);
                if (childAt.getVisibility() == 8) {
                    i17 = i20;
                    size2 = size2;
                    i5 = i21;
                    i4 = i4;
                    f = f;
                } else {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        i14 = i20;
                        measureChildWithMargins(childAt, i2, 0, i3, i6);
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        i15 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                        i16 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    } else {
                        i14 = i20;
                        measureChild(childAt, i2, i3);
                        i15 = 0;
                        i16 = 0;
                    }
                    int measuredWidth = childAt.getMeasuredWidth() + i15;
                    int measuredHeight = childAt.getMeasuredHeight() + i16;
                    if (!z || i8 + measuredWidth <= paddingLeft) {
                        i5 = i21;
                        int i23 = i7 + 1;
                        i8 += (int) (measuredWidth + f);
                        int i24 = i22;
                        i22 = i24 > measuredHeight ? i24 : measuredHeight;
                        i7 = i23;
                        i17 = i14;
                    } else {
                        int i25 = (int) f;
                        float fB = b(i4, paddingLeft, i8 - i25, i7);
                        arrayList.add(Float.valueOf(fB));
                        arrayList2.add(Integer.valueOf(i7));
                        arrayList3.add(Integer.valueOf((int) (((i7 - 1) * fB) + (i8 - (i25 * i7)))));
                        arrayList4.add(Integer.valueOf(i22));
                        if (arrayList.size() <= size4 || this.f2363i) {
                            i6 += i22;
                            this.s += i7;
                        }
                        int i26 = i21;
                        if (i26 > i8) {
                            i8 = i26;
                        }
                        int i27 = i8;
                        i8 = measuredWidth + i25;
                        i5 = i27;
                        i22 = measuredHeight;
                        i17 = i14;
                        i7 = 1;
                    }
                }
                if (i17 == i19) {
                    break;
                }
                i20 = i17 + 1;
                i4 = i4;
                f = f;
                size2 = size2;
                i21 = i5;
            }
            i9 = i22;
        } else {
            size2 = size2;
            i4 = i18;
            f = f3;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        int i28 = this.d;
        if (i28 == -65537) {
            fValueOf = arrayList.size() >= 1 ? (Float) yz0.e(1, arrayList) : Float.valueOf(b(i4, paddingLeft, i8, i7));
        } else {
            fValueOf = i28 != -65538 ? Float.valueOf(b(i28, paddingLeft, i8, i7)) : Float.valueOf(b(i4, paddingLeft, i8, i7));
        }
        fValueOf.getClass();
        float fFloatValue = fValueOf.floatValue();
        arrayList.add(Float.valueOf(fFloatValue));
        arrayList2.add(Integer.valueOf(i7));
        arrayList3.add(Integer.valueOf((int) (((i7 - 1) * fFloatValue) + (i8 - (((int) f) * i7)))));
        arrayList4.add(Integer.valueOf(i9));
        if (arrayList.size() <= size4 || this.f2363i) {
            i6 += i9;
            this.s += i7;
        }
        if (i5 > i8) {
            i8 = i5;
        }
        if (i4 != -65536) {
            if (mode == 0) {
                paddingRight = getPaddingRight() + getPaddingLeft() + i8;
                i10 = size2;
            } else {
                paddingRight = getPaddingRight() + getPaddingLeft() + i8;
                i10 = size2;
                if (paddingRight >= i10) {
                }
            }
            paddingBottom = getPaddingBottom() + getPaddingTop() + i6;
            size = arrayList.size();
            if (size < size4) {
                size4 = size;
            }
            if (this.f2363i) {
                size4 = arrayList.size();
            }
            f2 = this.e;
            if (f2 == -65536.0f && mode2 == 0) {
                f2 = 0.0f;
            }
            if (f2 == -65536.0f) {
                if (size4 > 1) {
                    this.f = (size3 - paddingBottom) / (size4 - 1);
                } else {
                    this.f = 0.0f;
                }
                iA = size3;
                i11 = iA;
            } else {
                this.f = f2;
                if (mode2 == 0) {
                    iA = (int) ((f2 * (size4 - 1)) + paddingBottom);
                    i11 = size3;
                } else {
                    iA = (int) ((f2 * (size4 - 1)) + paddingBottom);
                    i11 = size3;
                    if (iA >= i11) {
                        iA = i11;
                    }
                }
            }
            if (c()) {
                iA += (int) a(this.j);
            }
            if (mode == 1073741824) {
                i12 = i10;
            } else {
                i12 = paddingRight;
            }
            if (mode2 == 1073741824) {
                i13 = i11;
            } else {
                i13 = iA;
            }
            setMeasuredDimension(i12, i13);
        }
        i10 = size2;
        paddingRight = i10;
        paddingBottom = getPaddingBottom() + getPaddingTop() + i6;
        size = arrayList.size();
        if (size < size4) {
            size4 = size;
        }
        if (this.f2363i) {
            size4 = arrayList.size();
        }
        f2 = this.e;
        if (f2 == -65536.0f) {
            f2 = 0.0f;
        }
        if (f2 == -65536.0f) {
            if (size4 > 1) {
                this.f = (size3 - paddingBottom) / (size4 - 1);
            } else {
                this.f = 0.0f;
            }
            iA = size3;
            i11 = iA;
        } else {
            this.f = f2;
            if (mode2 == 0) {
                iA = (int) ((f2 * (size4 - 1)) + paddingBottom);
                i11 = size3;
            } else {
                iA = (int) ((f2 * (size4 - 1)) + paddingBottom);
                i11 = size3;
                if (iA >= i11) {
                    iA = i11;
                }
            }
        }
        if (c()) {
            iA += (int) a(this.j);
        }
        if (mode == 1073741824) {
            i12 = i10;
        } else {
            i12 = paddingRight;
        }
        if (mode2 == 1073741824) {
            i13 = i11;
        } else {
            i13 = iA;
        }
        setMeasuredDimension(i12, i13);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!c()) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            int pointerId = motionEvent.getPointerId(0);
            this.k = pointerId;
            this.l = motionEvent.getX(pointerId);
            this.m = motionEvent.getY(this.k);
            float f = this.l;
            return f > 0.0f && f < ((float) getWidth()) && this.m > ((float) getHeight()) - a(this.j) && this.m < ((float) getHeight());
        }
        if (action == 1) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.k);
            float fAbs = Math.abs((iFindPointerIndex < 0 ? -1.0f : motionEvent.getX(iFindPointerIndex)) - this.l);
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.k);
            float fAbs2 = Math.abs((iFindPointerIndex2 >= 0 ? motionEvent.getY(iFindPointerIndex2) : -1.0f) - this.m);
            if (fAbs <= 10.0f && fAbs2 <= 10.0f) {
                this.f2363i = !this.f2363i;
                requestLayout();
                invalidate();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setChildSpacing(int i2) {
        this.c = i2;
        requestLayout();
    }

    public final void setChildSpacingForLastRow(int i2) {
        this.d = i2;
        requestLayout();
    }

    public final void setFlow(boolean z) {
        this.b = z;
        requestLayout();
    }

    public final void setRowSpacing(float f) {
        this.e = f;
        requestLayout();
    }

    public final void setSupportExpanded(boolean z) {
        this.isSupportExpanded = z;
        requestLayout();
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.getClass();
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public final void setListener(@Nullable he7 he7Var) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExpandableFlowLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ExpandableFlowLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
