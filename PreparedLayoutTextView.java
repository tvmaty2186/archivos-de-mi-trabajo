package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.uimanager.style.Overflow;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.ad7;
import defpackage.b68;
import defpackage.d7b;
import defpackage.di8;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.jh8;
import defpackage.jl5;
import defpackage.lu0;
import defpackage.m96;
import defpackage.ox2;
import defpackage.qh1;
import defpackage.qhc;
import defpackage.r3;
import defpackage.vl8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ox2
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002 !R.\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Landroid/view/ViewGroup;", "Ljh8;", "Lcom/facebook/react/views/text/PreparedLayout;", "value", "c", "Lcom/facebook/react/views/text/PreparedLayout;", "getPreparedLayout", "()Lcom/facebook/react/views/text/PreparedLayout;", "setPreparedLayout", "(Lcom/facebook/react/views/text/PreparedLayout;)V", "preparedLayout", "Lcom/facebook/react/uimanager/style/Overflow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/facebook/react/uimanager/style/Overflow;", "getOverflow", "()Lcom/facebook/react/uimanager/style/Overflow;", "setOverflow", "(Lcom/facebook/react/uimanager/style/Overflow;)V", "overflow", "", "e", "Ljava/lang/Integer;", "getSelectionColor", "()Ljava/lang/Integer;", "setSelectionColor", "(Ljava/lang/Integer;)V", "selectionColor", "", "getText", "()Ljava/lang/CharSequence;", "text", "b68", "ad7", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreparedLayoutTextView extends ViewGroup implements jh8 {
    public static final Paint f = new Paint();
    public List a;
    public ad7 b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PreparedLayout preparedLayout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Overflow overflow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Integer selectionColor;

    public final void a() {
        this.b = null;
        invalidate();
    }

    public final Object b(int i2, int i3, Class cls) {
        Layout layout;
        float paragraphRight;
        float lineLeft;
        int paddingLeft = i2 - getPaddingLeft();
        int paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        int i4 = 0;
        int iC = i3 - (paddingTop + (preparedLayout != null ? m96.c(preparedLayout.c) : 0));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        int offsetForHorizontal = -1;
        if (preparedLayout2 != null && (layout = preparedLayout2.a) != null) {
            int lineForVertical = layout.getLineForVertical(iC);
            if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
                lineLeft = layout.getLineLeft(lineForVertical);
                paragraphRight = layout.getLineRight(lineForVertical);
            } else {
                boolean z = layout.getParagraphDirection(lineForVertical) == -1;
                float width = z ? layout.getWidth() - layout.getLineMax(lineForVertical) : layout.getParagraphLeft(lineForVertical);
                paragraphRight = z ? layout.getParagraphRight(lineForVertical) : layout.getLineMax(lineForVertical);
                lineLeft = width;
            }
            float f2 = paddingLeft;
            if (f2 >= lineLeft && f2 <= paragraphRight) {
                try {
                    offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f2);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        if (offsetForHorizontal >= 0) {
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned != null) {
                Object[] spans = spanned.getSpans(offsetForHorizontal, offsetForHorizontal, cls);
                spans.getClass();
                if (spans.length != 0) {
                    if (spans.length > 2) {
                        j2b.h("Check failed.");
                        return null;
                    }
                    while (i4 < spans.length) {
                        int i5 = i4 + 1;
                        try {
                            Object obj = spans[i4];
                            int spanFlags = spanned.getSpanFlags(obj);
                            int i6 = spanFlags & 18;
                            int spanStart = (i6 == 0 && (spanFlags & 17) == 0) ? spanned.getSpanStart(obj) + 1 : spanned.getSpanStart(obj);
                            int spanEnd = (i6 == 0 && (spanFlags & 34) == 0) ? spanned.getSpanEnd(obj) - 1 : spanned.getSpanEnd(obj);
                            if (offsetForHorizontal >= spanStart && offsetForHorizontal <= spanEnd) {
                                return obj;
                            }
                            i4 = i5;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            qh1.d(e.getMessage());
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void c(int i2, int i3) {
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null) {
            j2b.h("Required value was null.");
            return;
        }
        Layout layout = preparedLayout.a;
        if (i2 < 0 || i3 > layout.getText().length() || i2 >= i3) {
            j2b.f(layout.getText().length(), jl5.m(i2, i3, "setSelection start and end are not in valid range. start: ", ", end: ", ", text length: "));
            return;
        }
        ad7 ad7Var = this.b;
        if (ad7Var == null) {
            Path path = new Path();
            layout.getSelectionPath(i2, i3, path);
            ad7 ad7Var2 = new ad7(7, false);
            ad7Var2.b = i2;
            ad7Var2.c = i3;
            ad7Var2.d = path;
            this.b = ad7Var2;
        } else {
            ad7Var.b = i2;
            ad7Var.c = i3;
            layout.getSelectionPath(i2, i3, (Path) ad7Var.d);
        }
        invalidate();
    }

    @Override // defpackage.jh8
    public final int d(float f2, float f3) {
        di8 di8Var = (di8) b(m96.c(f2), m96.c(f3), di8.class);
        if (di8Var != null) {
            int i2 = di8Var.a;
            PreparedLayout preparedLayout = this.preparedLayout;
            Integer numValueOf = preparedLayout != null ? Integer.valueOf(preparedLayout.d[i2]) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        r3 r3VarC = d7b.c(this);
        return ((r3VarC instanceof vl8) && ((vl8) r3VarC).o(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    @NotNull
    public final Overflow getOverflow() {
        return this.overflow;
    }

    @Nullable
    public final PreparedLayout getPreparedLayout() {
        return this.preparedLayout;
    }

    @Nullable
    public final Integer getSelectionColor() {
        return this.selectionColor;
    }

    @ox2
    @Nullable
    public final CharSequence getText() {
        Layout layout;
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null || (layout = preparedLayout.a) == null) {
            return null;
        }
        return layout.getText();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iB;
        canvas.getClass();
        if (this.overflow != Overflow.VISIBLE) {
            lu0.p(this, canvas);
        }
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        canvas.translate(paddingLeft, paddingTop + (preparedLayout != null ? preparedLayout.c : 0.0f));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        Layout layout = preparedLayout2 != null ? preparedLayout2.a : null;
        if (layout != null) {
            ad7 ad7Var = this.b;
            Paint paint = f;
            if (ad7Var != null) {
                Integer num = this.selectionColor;
                if (num != null) {
                    iB = num.intValue();
                } else {
                    Context context = getContext();
                    context.getClass();
                    iB = qhc.B(context);
                }
                paint.setColor(iB);
            }
            int i2 = Build.VERSION.SDK_INT;
            ad7 ad7Var2 = this.b;
            if (i2 >= 34) {
                b68.a.a(layout, canvas, ad7Var2 != null ? (Path) ad7Var2.d : null, paint);
            } else {
                layout.draw(canvas, ad7Var2 != null ? (Path) ad7Var2.d : null, paint, 0);
            }
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        if (!this.a.isEmpty() && !z) {
            a();
        }
        super.onFocusChanged(z, i2, rect);
        r3 r3VarC = d7b.c(this);
        if (r3VarC == null || !(r3VarC instanceof vl8)) {
            return;
        }
        ((vl8) r3VarC).u(z, i2, rect);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!isEnabled() || this.a.isEmpty()) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3) {
            a();
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) b((int) motionEvent.getX(), (int) motionEvent.getY(), ClickableSpan.class);
        if (clickableSpan == null) {
            a();
            return super.onTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            PreparedLayout preparedLayout = this.preparedLayout;
            if (preparedLayout == null) {
                j2b.h("Required value was null.");
                return false;
            }
            Layout layout = preparedLayout.a;
            CharSequence text = layout.getText();
            text.getClass();
            int spanStart = ((Spanned) text).getSpanStart(clickableSpan);
            CharSequence text2 = layout.getText();
            text2.getClass();
            c(spanStart, ((Spanned) text2).getSpanEnd(clickableSpan));
        } else if (actionMasked == 1) {
            a();
            clickableSpan.onClick(this);
        }
        return true;
    }

    public final void setOverflow(@NotNull Overflow overflow) {
        overflow.getClass();
        if (this.overflow != overflow) {
            this.overflow = overflow;
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    public final void setPreparedLayout(@Nullable PreparedLayout preparedLayout) {
        List list;
        Layout layout;
        CharSequence text;
        Layout layout2;
        if (Intrinsics.b(this.preparedLayout, preparedLayout)) {
            return;
        }
        ad7 ad7Var = this.b;
        if (ad7Var != null) {
            if (preparedLayout != null) {
                Layout layout3 = preparedLayout.a;
                PreparedLayout preparedLayout2 = this.preparedLayout;
                if (String.valueOf((preparedLayout2 == null || (layout2 = preparedLayout2.a) == null) ? null : layout2.getText()).equals(layout3.getText().toString())) {
                    layout3.getSelectionPath(ad7Var.b, ad7Var.c, (Path) ad7Var.d);
                } else {
                    a();
                }
            } else {
                a();
            }
        }
        if (preparedLayout == null || (layout = preparedLayout.a) == null || (text = layout.getText()) == null) {
            list = EmptyList.INSTANCE;
        } else {
            if (text instanceof Spanned) {
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                while (i2 < text.length()) {
                    Spanned spanned = (Spanned) text;
                    int iNextSpanTransition = spanned.nextSpanTransition(i2, text.length(), ClickableSpan.class);
                    Object[] spans = spanned.getSpans(i2, iNextSpanTransition, ClickableSpan.class);
                    spans.getClass();
                    hd1.t(arrayList, spans);
                    i2 = iNextSpanTransition;
                }
                list = arrayList;
            } else {
                list = EmptyList.INSTANCE;
            }
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
        }
        this.a = list;
        this.preparedLayout = preparedLayout;
        invalidate();
    }

    public final void setSelectionColor(@Nullable Integer num) {
        this.selectionColor = num;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }
}
