package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import defpackage.bx1;
import defpackage.c2a;
import defpackage.gf8;
import defpackage.hw6;
import defpackage.iya;
import defpackage.j01;
import defpackage.w1a;
import defpackage.zw1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class CanvasSubtitleOutput extends View implements c2a {
    public final ArrayList a;
    public List b;
    public float c;
    public j01 d;
    public float e;

    public CanvasSubtitleOutput(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.b = Collections.EMPTY_LIST;
        this.c = 0.0533f;
        this.d = j01.g;
        this.e = 0.08f;
    }

    @Override // defpackage.c2a
    public final void a(List list, j01 j01Var, float f, float f2) {
        this.b = list;
        this.d = j01Var;
        this.c = f;
        this.e = f2;
        while (true) {
            ArrayList arrayList = this.a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new w1a(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0453  */
    /* JADX WARN: Code duplicated, block: B:188:0x0456  */
    /* JADX WARN: Code duplicated, block: B:190:0x0459  */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i2;
        int i3;
        boolean z;
        float f2;
        int i4;
        float f3;
        int i5;
        int iMax;
        int iMin;
        int iRound;
        int i6;
        CanvasSubtitleOutput canvasSubtitleOutput = this;
        List list = canvasSubtitleOutput.b;
        if (list.isEmpty()) {
            return;
        }
        int height = canvasSubtitleOutput.getHeight();
        int paddingLeft = canvasSubtitleOutput.getPaddingLeft();
        int paddingTop = canvasSubtitleOutput.getPaddingTop();
        int width = canvasSubtitleOutput.getWidth() - canvasSubtitleOutput.getPaddingRight();
        int paddingBottom = height - canvasSubtitleOutput.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i7 = paddingBottom - paddingTop;
        float fQ = gf8.Q(0, canvasSubtitleOutput.c, height, i7);
        float f4 = 0.0f;
        if (fQ <= 0.0f) {
            return;
        }
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            bx1 bx1VarA = (bx1) list.get(i8);
            float f5 = f4;
            if (bx1VarA.p != Integer.MIN_VALUE) {
                zw1 zw1VarA = bx1VarA.a();
                zw1VarA.f4779h = -3.4028235E38f;
                zw1VarA.f4780i = Integer.MIN_VALUE;
                zw1VarA.c = null;
                int i9 = bx1VarA.f;
                float f6 = bx1VarA.e;
                if (i9 == 0) {
                    zw1VarA.e = 1.0f - f6;
                    i6 = 0;
                    zw1VarA.f = 0;
                } else {
                    i6 = 0;
                    zw1VarA.e = (-f6) - 1.0f;
                    zw1VarA.f = 1;
                }
                int i10 = bx1VarA.g;
                if (i10 == 0) {
                    zw1VarA.g = 2;
                } else if (i10 == 2) {
                    zw1VarA.g = i6;
                }
                bx1VarA = zw1VarA.a();
            }
            float fQ2 = gf8.Q(bx1VarA.n, bx1VarA.o, height, i7);
            w1a w1aVar = (w1a) canvasSubtitleOutput.a.get(i8);
            j01 j01Var = canvasSubtitleOutput.d;
            List list2 = list;
            float f7 = canvasSubtitleOutput.e;
            TextPaint textPaint = w1aVar.f;
            int i11 = height;
            Bitmap bitmap = bx1VarA.d;
            int i12 = i7;
            float f8 = bx1VarA.k;
            int i13 = size;
            float f9 = bx1VarA.j;
            int i14 = i8;
            int i15 = bx1VarA.f388i;
            float f10 = bx1VarA.f387h;
            int i16 = bx1VarA.g;
            float f11 = fQ;
            int i17 = bx1VarA.f;
            float f12 = bx1VarA.e;
            Layout.Alignment alignment = bx1VarA.b;
            CharSequence charSequence = bx1VarA.a;
            boolean z2 = bitmap == null;
            if (z2) {
                if (TextUtils.isEmpty(charSequence)) {
                    paddingLeft = paddingLeft;
                    z = false;
                } else {
                    f = f10;
                    i2 = bx1VarA.l ? bx1VarA.m : j01Var.c;
                }
                i8 = i14 + 1;
                canvasSubtitleOutput = this;
                f4 = f5;
                list = list2;
                height = i11;
                i7 = i12;
                size = i13;
                fQ = f11;
                paddingLeft = paddingLeft;
            } else {
                f = f10;
                i2 = -16777216;
            }
            CharSequence charSequence2 = w1aVar.f4436i;
            if ((charSequence2 == charSequence || (charSequence2 != null && charSequence2.equals(charSequence))) && iya.a(w1aVar.j, alignment) && w1aVar.k == bitmap && w1aVar.l == f12 && w1aVar.m == i17) {
                i3 = i16;
                if (Integer.valueOf(w1aVar.n).equals(Integer.valueOf(i3)) && w1aVar.o == f && Integer.valueOf(w1aVar.p).equals(Integer.valueOf(i15)) && w1aVar.q == f9 && w1aVar.r == f8 && w1aVar.s == j01Var.a && w1aVar.t == j01Var.b && w1aVar.u == i2 && w1aVar.w == j01Var.d && w1aVar.v == j01Var.e && iya.a(textPaint.getTypeface(), j01Var.f) && w1aVar.x == f11 && w1aVar.y == fQ2 && w1aVar.z == f7 && w1aVar.A == paddingLeft && w1aVar.B == paddingTop && w1aVar.C == width && w1aVar.D == paddingBottom) {
                    w1aVar.a(canvas, z2);
                    paddingLeft = paddingLeft;
                    z = false;
                }
                i8 = i14 + 1;
                canvasSubtitleOutput = this;
                f4 = f5;
                list = list2;
                height = i11;
                i7 = i12;
                size = i13;
                fQ = f11;
                paddingLeft = paddingLeft;
            } else {
                i3 = i16;
            }
            w1aVar.f4436i = charSequence;
            w1aVar.j = alignment;
            w1aVar.k = bitmap;
            w1aVar.l = f12;
            w1aVar.m = i17;
            w1aVar.n = i3;
            w1aVar.o = f;
            w1aVar.p = i15;
            w1aVar.q = f9;
            w1aVar.r = f8;
            w1aVar.s = j01Var.a;
            w1aVar.t = j01Var.b;
            w1aVar.u = i2;
            w1aVar.w = j01Var.d;
            w1aVar.v = j01Var.e;
            textPaint.setTypeface(j01Var.f);
            f11 = f11;
            w1aVar.x = f11;
            w1aVar.y = fQ2;
            w1aVar.z = f7;
            w1aVar.A = paddingLeft;
            w1aVar.B = paddingTop;
            w1aVar.C = width;
            w1aVar.D = paddingBottom;
            if (z2) {
                w1aVar.f4436i.getClass();
                CharSequence charSequence3 = w1aVar.f4436i;
                SpannableStringBuilder spannableStringBuilder = charSequence3 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence3 : new SpannableStringBuilder(w1aVar.f4436i);
                int i18 = w1aVar.C - w1aVar.A;
                int i19 = w1aVar.D - w1aVar.B;
                textPaint.setTextSize(w1aVar.x);
                int i20 = (int) ((w1aVar.x * 0.125f) + 0.5f);
                int i21 = i20 * 2;
                int i22 = i18 - i21;
                float f13 = w1aVar.q;
                if (f13 != -3.4028235E38f) {
                    i22 = (int) (i22 * f13);
                }
                int i23 = i22;
                if (i23 <= 0) {
                    hw6.u0();
                    f11 = f11;
                    paddingLeft = paddingLeft;
                } else {
                    if (w1aVar.y > f5) {
                        i5 = 0;
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) w1aVar.y), 0, spannableStringBuilder.length(), 16711680);
                    } else {
                        i5 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    if (w1aVar.w == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(i5, spannableStringBuilder2.length(), ForegroundColorSpan.class);
                        int i24 = 0;
                        for (int length = foregroundColorSpanArr.length; i24 < length; length = length) {
                            spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i24]);
                            i24++;
                        }
                    }
                    if (Color.alpha(w1aVar.t) > 0) {
                        int i25 = w1aVar.w;
                        if (i25 == 0 || i25 == 2) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(w1aVar.t), 0, spannableStringBuilder.length(), 16711680);
                        } else {
                            spannableStringBuilder2.setSpan(new BackgroundColorSpan(w1aVar.t), 0, spannableStringBuilder2.length(), 16711680);
                        }
                    }
                    Layout.Alignment alignment2 = w1aVar.j;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder3, textPaint, i23, alignment3, w1aVar.d, w1aVar.e, true);
                    w1aVar.E = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int lineCount = w1aVar.E.getLineCount();
                    int i26 = 0;
                    int iMax2 = 0;
                    while (i26 < lineCount) {
                        iMax2 = Math.max((int) Math.ceil(w1aVar.E.getLineWidth(i26)), iMax2);
                        i26++;
                        height2 = height2;
                        lineCount = lineCount;
                        spannableStringBuilder2 = spannableStringBuilder2;
                    }
                    int i27 = height2;
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    int i28 = ((w1aVar.q == -3.4028235E38f || iMax2 >= i23) ? iMax2 : i23) + i21;
                    float f14 = w1aVar.o;
                    if (f14 != -3.4028235E38f) {
                        int iRound2 = Math.round(i18 * f14);
                        int i29 = w1aVar.A;
                        int i30 = iRound2 + i29;
                        int i31 = w1aVar.p;
                        if (i31 == 1) {
                            i30 = ((i30 * 2) - i28) / 2;
                        } else if (i31 == 2) {
                            i30 -= i28;
                        }
                        iMax = Math.max(i30, i29);
                        iMin = Math.min(iMax + i28, w1aVar.C);
                    } else {
                        iMax = w1aVar.A + ((i18 - i28) / 2);
                        iMin = iMax + i28;
                    }
                    int i32 = iMin - iMax;
                    if (i32 <= 0) {
                        hw6.u0();
                    } else {
                        float f15 = w1aVar.l;
                        if (f15 != -3.4028235E38f) {
                            if (w1aVar.m == 0) {
                                iRound = Math.round(i19 * f15) + w1aVar.B;
                                int i33 = w1aVar.n;
                                if (i33 == 2) {
                                    iRound -= i27;
                                } else if (i33 == 1) {
                                    iRound = ((iRound * 2) - i27) / 2;
                                }
                                z = false;
                            } else {
                                z = false;
                                int lineBottom = w1aVar.E.getLineBottom(0) - w1aVar.E.getLineTop(0);
                                float f16 = w1aVar.l;
                                iRound = f16 >= f5 ? Math.round(f16 * lineBottom) + w1aVar.B : (Math.round((f16 + 1.0f) * lineBottom) + w1aVar.D) - i27;
                            }
                            int i34 = iRound + i27;
                            int i35 = w1aVar.D;
                            if (i34 > i35) {
                                iRound = i35 - i27;
                            } else {
                                int i36 = w1aVar.B;
                                if (iRound < i36) {
                                    iRound = i36;
                                }
                            }
                        } else {
                            z = false;
                            iRound = (w1aVar.D - i27) - ((int) (i19 * w1aVar.z));
                        }
                        w1aVar.E = new StaticLayout(spannableStringBuilder3, textPaint, i32, alignment3, w1aVar.d, w1aVar.e, true);
                        w1aVar.F = new StaticLayout(spannableStringBuilder4, textPaint, i32, alignment3, w1aVar.d, w1aVar.e, true);
                        w1aVar.G = iMax;
                        w1aVar.H = iRound;
                        w1aVar.I = i20;
                    }
                }
                z = false;
            } else {
                f11 = f11;
                paddingLeft = paddingLeft;
                z = false;
                w1aVar.k.getClass();
                Bitmap bitmap2 = w1aVar.k;
                int i37 = w1aVar.C;
                int i38 = w1aVar.A;
                int i39 = w1aVar.D;
                int i40 = w1aVar.B;
                float f17 = i37 - i38;
                float f18 = (w1aVar.o * f17) + i38;
                float f19 = i39 - i40;
                float f20 = (w1aVar.l * f19) + i40;
                int iRound3 = Math.round(f17 * w1aVar.q);
                float f21 = w1aVar.r;
                int iRound4 = f21 != -3.4028235E38f ? Math.round(f19 * f21) : Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * iRound3);
                int i41 = w1aVar.p;
                if (i41 == 2) {
                    f2 = iRound3;
                } else {
                    if (i41 == 1) {
                        f2 = iRound3 / 2;
                    }
                    int iRound5 = Math.round(f18);
                    i4 = w1aVar.n;
                    if (i4 == 2) {
                        f3 = iRound4;
                    } else {
                        if (i4 == 1) {
                            f3 = iRound4 / 2;
                        }
                        int iRound6 = Math.round(f20);
                        w1aVar.J = new Rect(iRound5, iRound6, iRound3 + iRound5, iRound4 + iRound6);
                    }
                    f20 -= f3;
                    int iRound7 = Math.round(f20);
                    w1aVar.J = new Rect(iRound5, iRound7, iRound3 + iRound5, iRound4 + iRound7);
                }
                f18 -= f2;
                int iRound8 = Math.round(f18);
                i4 = w1aVar.n;
                if (i4 == 2) {
                    f3 = iRound4;
                } else {
                    if (i4 == 1) {
                        f3 = iRound4 / 2;
                    }
                    int iRound9 = Math.round(f20);
                    w1aVar.J = new Rect(iRound8, iRound9, iRound3 + iRound8, iRound4 + iRound9);
                }
                f20 -= f3;
                int iRound10 = Math.round(f20);
                w1aVar.J = new Rect(iRound8, iRound10, iRound3 + iRound8, iRound4 + iRound10);
            }
            w1aVar.a(canvas, z2);
            i8 = i14 + 1;
            canvasSubtitleOutput = this;
            f4 = f5;
            list = list2;
            height = i11;
            i7 = i12;
            size = i13;
            fQ = f11;
            paddingLeft = paddingLeft;
        }
    }
}
