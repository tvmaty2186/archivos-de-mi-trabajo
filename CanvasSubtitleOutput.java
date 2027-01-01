package io.bidmachine.media3.ui;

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
import defpackage.ax1;
import defpackage.b2a;
import defpackage.i01;
import defpackage.in7;
import defpackage.te6;
import defpackage.v1a;
import defpackage.yw1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class CanvasSubtitleOutput extends View implements b2a {
    public final ArrayList a;
    public List b;
    public float c;
    public i01 d;
    public float e;

    public CanvasSubtitleOutput(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.b = Collections.EMPTY_LIST;
        this.c = 0.0533f;
        this.d = i01.g;
        this.e = 0.08f;
    }

    @Override // defpackage.b2a
    public final void a(List list, i01 i01Var, float f, float f2) {
        this.b = list;
        this.d = i01Var;
        this.c = f;
        this.e = f2;
        while (true) {
            ArrayList arrayList = this.a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new v1a(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0457  */
    /* JADX WARN: Code duplicated, block: B:188:0x045a  */
    /* JADX WARN: Code duplicated, block: B:190:0x045d  */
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
        float fD0 = in7.D0(0, canvasSubtitleOutput.c, height, i7);
        float f4 = 0.0f;
        if (fD0 <= 0.0f) {
            return;
        }
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            ax1 ax1VarA = (ax1) list.get(i8);
            float f5 = f4;
            if (ax1VarA.p != Integer.MIN_VALUE) {
                yw1 yw1VarA = ax1VarA.a();
                yw1VarA.f4667h = -3.4028235E38f;
                yw1VarA.f4668i = Integer.MIN_VALUE;
                yw1VarA.c = null;
                int i9 = ax1VarA.f;
                float f6 = ax1VarA.e;
                if (i9 == 0) {
                    yw1VarA.e = 1.0f - f6;
                    i6 = 0;
                    yw1VarA.f = 0;
                } else {
                    i6 = 0;
                    yw1VarA.e = (-f6) - 1.0f;
                    yw1VarA.f = 1;
                }
                int i10 = ax1VarA.g;
                if (i10 == 0) {
                    yw1VarA.g = 2;
                } else if (i10 == 2) {
                    yw1VarA.g = i6;
                }
                ax1VarA = yw1VarA.a();
            }
            float fD1 = in7.D0(ax1VarA.n, ax1VarA.o, height, i7);
            v1a v1aVar = (v1a) canvasSubtitleOutput.a.get(i8);
            i01 i01Var = canvasSubtitleOutput.d;
            List list2 = list;
            float f7 = canvasSubtitleOutput.e;
            TextPaint textPaint = v1aVar.f;
            int i11 = height;
            Bitmap bitmap = ax1VarA.d;
            int i12 = i7;
            float f8 = ax1VarA.k;
            int i13 = size;
            float f9 = ax1VarA.j;
            int i14 = i8;
            int i15 = ax1VarA.f304i;
            float f10 = ax1VarA.f303h;
            int i16 = ax1VarA.g;
            float f11 = fD0;
            int i17 = ax1VarA.f;
            float f12 = ax1VarA.e;
            Layout.Alignment alignment = ax1VarA.b;
            CharSequence charSequence = ax1VarA.a;
            boolean z2 = bitmap == null;
            if (z2) {
                if (TextUtils.isEmpty(charSequence)) {
                    paddingLeft = paddingLeft;
                    z = false;
                } else {
                    f = f10;
                    i2 = ax1VarA.l ? ax1VarA.m : i01Var.c;
                }
                i8 = i14 + 1;
                canvasSubtitleOutput = this;
                f4 = f5;
                list = list2;
                height = i11;
                i7 = i12;
                size = i13;
                fD0 = f11;
                paddingLeft = paddingLeft;
            } else {
                f = f10;
                i2 = -16777216;
            }
            CharSequence charSequence2 = v1aVar.f4337i;
            if ((charSequence2 == charSequence || (charSequence2 != null && charSequence2.equals(charSequence))) && Objects.equals(v1aVar.j, alignment) && v1aVar.k == bitmap && v1aVar.l == f12 && v1aVar.m == i17) {
                i3 = i16;
                if (Integer.valueOf(v1aVar.n).equals(Integer.valueOf(i3)) && v1aVar.o == f && Integer.valueOf(v1aVar.p).equals(Integer.valueOf(i15)) && v1aVar.q == f9 && v1aVar.r == f8 && v1aVar.s == i01Var.a && v1aVar.t == i01Var.b && v1aVar.u == i2 && v1aVar.w == i01Var.d && v1aVar.v == i01Var.e && Objects.equals(textPaint.getTypeface(), i01Var.f) && v1aVar.x == f11 && v1aVar.y == fD1 && v1aVar.z == f7 && v1aVar.A == paddingLeft && v1aVar.B == paddingTop && v1aVar.C == width && v1aVar.D == paddingBottom) {
                    v1aVar.a(canvas, z2);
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
                fD0 = f11;
                paddingLeft = paddingLeft;
            } else {
                i3 = i16;
            }
            v1aVar.f4337i = charSequence;
            v1aVar.j = alignment;
            v1aVar.k = bitmap;
            v1aVar.l = f12;
            v1aVar.m = i17;
            v1aVar.n = i3;
            v1aVar.o = f;
            v1aVar.p = i15;
            v1aVar.q = f9;
            v1aVar.r = f8;
            v1aVar.s = i01Var.a;
            v1aVar.t = i01Var.b;
            v1aVar.u = i2;
            v1aVar.w = i01Var.d;
            v1aVar.v = i01Var.e;
            textPaint.setTypeface(i01Var.f);
            f11 = f11;
            v1aVar.x = f11;
            v1aVar.y = fD1;
            v1aVar.z = f7;
            v1aVar.A = paddingLeft;
            v1aVar.B = paddingTop;
            v1aVar.C = width;
            v1aVar.D = paddingBottom;
            if (z2) {
                v1aVar.f4337i.getClass();
                CharSequence charSequence3 = v1aVar.f4337i;
                SpannableStringBuilder spannableStringBuilder = charSequence3 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence3 : new SpannableStringBuilder(v1aVar.f4337i);
                int i18 = v1aVar.C - v1aVar.A;
                int i19 = v1aVar.D - v1aVar.B;
                textPaint.setTextSize(v1aVar.x);
                int i20 = (int) ((v1aVar.x * 0.125f) + 0.5f);
                int i21 = i20 * 2;
                int i22 = i18 - i21;
                float f13 = v1aVar.q;
                if (f13 != -3.4028235E38f) {
                    i22 = (int) (i22 * f13);
                }
                int i23 = i22;
                if (i23 <= 0) {
                    te6.J0("Skipped drawing subtitle cue (insufficient space)");
                    f11 = f11;
                    paddingLeft = paddingLeft;
                } else {
                    if (v1aVar.y > f5) {
                        i5 = 0;
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) v1aVar.y), 0, spannableStringBuilder.length(), 16711680);
                    } else {
                        i5 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    if (v1aVar.w == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(i5, spannableStringBuilder2.length(), ForegroundColorSpan.class);
                        int i24 = 0;
                        for (int length = foregroundColorSpanArr.length; i24 < length; length = length) {
                            spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i24]);
                            i24++;
                        }
                    }
                    if (Color.alpha(v1aVar.t) > 0) {
                        int i25 = v1aVar.w;
                        if (i25 == 0 || i25 == 2) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(v1aVar.t), 0, spannableStringBuilder.length(), 16711680);
                        } else {
                            spannableStringBuilder2.setSpan(new BackgroundColorSpan(v1aVar.t), 0, spannableStringBuilder2.length(), 16711680);
                        }
                    }
                    Layout.Alignment alignment2 = v1aVar.j;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder3, textPaint, i23, alignment3, v1aVar.d, v1aVar.e, true);
                    v1aVar.E = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int lineCount = v1aVar.E.getLineCount();
                    int i26 = 0;
                    int iMax2 = 0;
                    while (i26 < lineCount) {
                        iMax2 = Math.max((int) Math.ceil(v1aVar.E.getLineWidth(i26)), iMax2);
                        i26++;
                        height2 = height2;
                        lineCount = lineCount;
                        spannableStringBuilder2 = spannableStringBuilder2;
                    }
                    int i27 = height2;
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    int i28 = ((v1aVar.q == -3.4028235E38f || iMax2 >= i23) ? iMax2 : i23) + i21;
                    float f14 = v1aVar.o;
                    if (f14 != -3.4028235E38f) {
                        int iRound2 = Math.round(i18 * f14);
                        int i29 = v1aVar.A;
                        int i30 = iRound2 + i29;
                        int i31 = v1aVar.p;
                        if (i31 == 1) {
                            i30 = ((i30 * 2) - i28) / 2;
                        } else if (i31 == 2) {
                            i30 -= i28;
                        }
                        iMax = Math.max(i30, i29);
                        iMin = Math.min(iMax + i28, v1aVar.C);
                    } else {
                        iMax = v1aVar.A + ((i18 - i28) / 2);
                        iMin = iMax + i28;
                    }
                    int i32 = iMin - iMax;
                    if (i32 <= 0) {
                        te6.J0("Skipped drawing subtitle cue (invalid horizontal positioning)");
                    } else {
                        float f15 = v1aVar.l;
                        if (f15 != -3.4028235E38f) {
                            if (v1aVar.m == 0) {
                                iRound = Math.round(i19 * f15) + v1aVar.B;
                                int i33 = v1aVar.n;
                                if (i33 == 2) {
                                    iRound -= i27;
                                } else if (i33 == 1) {
                                    iRound = ((iRound * 2) - i27) / 2;
                                }
                                z = false;
                            } else {
                                z = false;
                                int lineBottom = v1aVar.E.getLineBottom(0) - v1aVar.E.getLineTop(0);
                                float f16 = v1aVar.l;
                                iRound = f16 >= f5 ? Math.round(f16 * lineBottom) + v1aVar.B : (Math.round((f16 + 1.0f) * lineBottom) + v1aVar.D) - i27;
                            }
                            int i34 = iRound + i27;
                            int i35 = v1aVar.D;
                            if (i34 > i35) {
                                iRound = i35 - i27;
                            } else {
                                int i36 = v1aVar.B;
                                if (iRound < i36) {
                                    iRound = i36;
                                }
                            }
                        } else {
                            z = false;
                            iRound = (v1aVar.D - i27) - ((int) (i19 * v1aVar.z));
                        }
                        v1aVar.E = new StaticLayout(spannableStringBuilder3, textPaint, i32, alignment3, v1aVar.d, v1aVar.e, true);
                        v1aVar.F = new StaticLayout(spannableStringBuilder4, textPaint, i32, alignment3, v1aVar.d, v1aVar.e, true);
                        v1aVar.G = iMax;
                        v1aVar.H = iRound;
                        v1aVar.I = i20;
                    }
                }
                z = false;
            } else {
                f11 = f11;
                paddingLeft = paddingLeft;
                z = false;
                v1aVar.k.getClass();
                Bitmap bitmap2 = v1aVar.k;
                int i37 = v1aVar.C;
                int i38 = v1aVar.A;
                int i39 = v1aVar.D;
                int i40 = v1aVar.B;
                float f17 = i37 - i38;
                float f18 = (v1aVar.o * f17) + i38;
                float f19 = i39 - i40;
                float f20 = (v1aVar.l * f19) + i40;
                int iRound3 = Math.round(f17 * v1aVar.q);
                float f21 = v1aVar.r;
                int iRound4 = f21 != -3.4028235E38f ? Math.round(f19 * f21) : Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * iRound3);
                int i41 = v1aVar.p;
                if (i41 == 2) {
                    f2 = iRound3;
                } else {
                    if (i41 == 1) {
                        f2 = iRound3 / 2;
                    }
                    int iRound5 = Math.round(f18);
                    i4 = v1aVar.n;
                    if (i4 == 2) {
                        f3 = iRound4;
                    } else {
                        if (i4 == 1) {
                            f3 = iRound4 / 2;
                        }
                        int iRound6 = Math.round(f20);
                        v1aVar.J = new Rect(iRound5, iRound6, iRound3 + iRound5, iRound4 + iRound6);
                    }
                    f20 -= f3;
                    int iRound7 = Math.round(f20);
                    v1aVar.J = new Rect(iRound5, iRound7, iRound3 + iRound5, iRound4 + iRound7);
                }
                f18 -= f2;
                int iRound8 = Math.round(f18);
                i4 = v1aVar.n;
                if (i4 == 2) {
                    f3 = iRound4;
                } else {
                    if (i4 == 1) {
                        f3 = iRound4 / 2;
                    }
                    int iRound9 = Math.round(f20);
                    v1aVar.J = new Rect(iRound8, iRound9, iRound3 + iRound8, iRound4 + iRound9);
                }
                f20 -= f3;
                int iRound10 = Math.round(f20);
                v1aVar.J = new Rect(iRound8, iRound10, iRound3 + iRound8, iRound4 + iRound10);
            }
            v1aVar.a(canvas, z2);
            i8 = i14 + 1;
            canvasSubtitleOutput = this;
            f4 = f5;
            list = list2;
            height = i11;
            i7 = i12;
            size = i13;
            fD0 = f11;
            paddingLeft = paddingLeft;
        }
    }
}
