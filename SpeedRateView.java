package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedRateDialog;
import defpackage.gb6;
import defpackage.goa;
import defpackage.ji1;
import defpackage.mr9;
import defpackage.ql2;
import defpackage.re8;
import defpackage.rea;
import defpackage.rv;
import defpackage.u8b;
import defpackage.yz0;
import defpackage.z69;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/SpeedRateView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lmr9;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setChangeCallbackListener", "(Lmr9;)V", "", RequestParameters.POSITION, "setDefaultPosition", "(F)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpeedRateView extends View {
    public final Paint A;
    public float B;
    public final ArrayList C;
    public LinearGradient D;
    public LinearGradient E;
    public mr9 F;
    public final String[] a;
    public final float[] b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2254i;
    public int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public int t;
    public int u;
    public float v;
    public final Paint w;
    public final Paint x;
    public final Paint y;
    public final Paint z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeedRateView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = new String[]{"0.5x", "0.75x", "1.0x", "1.25x", "1.5x", "2.0x"};
        this.b = new float[]{0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
        this.c = Color.rgb(33, 33, 33);
        this.e = 5;
        this.f = -1;
        this.f2253h = 1;
        this.f2254i = 1;
        this.j = 1;
        this.k = 7;
        this.l = -16777216;
        this.n = ji1.g(R.color.color_ffffff_alpha_70);
        this.o = 14;
        this.p = 16;
        this.q = 28;
        this.s = -1;
        this.C = new ArrayList();
        this.d = z69.a(2.0f);
        this.g = z69.a(35.0f);
        this.m = z69.a(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.f4045i);
        typedArrayObtainStyledAttributes.getClass();
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        int i2 = 0;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 4) {
                this.l = typedArrayObtainStyledAttributes.getColor(index, this.c);
            } else if (index == 1) {
                this.s = typedArrayObtainStyledAttributes.getColor(index, this.f);
            } else if (index == 5) {
                this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.d);
            } else if (index == 2) {
                this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.g);
            } else if (index == 9) {
                this.k = typedArrayObtainStyledAttributes.getInt(index, this.e);
            } else if (index == 8) {
                this.n = typedArrayObtainStyledAttributes.getColor(index, this.n);
            } else if (index == 6) {
                this.o = typedArrayObtainStyledAttributes.getInt(index, this.o);
            } else if (index == 7) {
                this.p = typedArrayObtainStyledAttributes.getInt(index, this.p);
            } else if (index == 0) {
                this.q = typedArrayObtainStyledAttributes.getInt(index, this.q);
            } else if (index == 3) {
                this.f2254i = typedArrayObtainStyledAttributes.getInt(index, this.f2254i);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        paint.setColor(this.l);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(this.m);
        this.w = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(this.n);
        paint2.setStyle(style);
        paint2.setTextSize(z69.r(this.p));
        this.x = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(ji1.g(R.color.color_ffffff_alpha_90));
        paint3.setStyle(style);
        paint3.setTypeface(Typeface.DEFAULT_BOLD);
        paint3.setTextSize(z69.r(this.p));
        this.y = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(this.s);
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        this.z = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(ji1.g(R.color.color_666666));
        paint5.setStyle(style2);
        this.A = paint5;
        setLayerType(1, null);
        Paint paint6 = this.z;
        if (paint6 == null) {
            Intrinsics.h("mSelectCirclePaint");
            throw null;
        }
        paint6.setShadowLayer(2.0f, 0.0f, 0.0f, Color.rgb(33, 33, 33));
        if (!u8b.p(context)) {
            return;
        }
        String[] strArr = this.a;
        strArr.getClass();
        int length = (strArr.length / 2) - 1;
        if (length >= 0) {
            int length2 = strArr.length - 1;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    String str = strArr[i4];
                    strArr[i4] = strArr[length2];
                    strArr[length2] = str;
                    length2--;
                    if (i4 == length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        float[] fArr = this.b;
        fArr.getClass();
        int length3 = (fArr.length / 2) - 1;
        if (length3 < 0) {
            return;
        }
        int length4 = fArr.length - 1;
        if (length3 < 0) {
            return;
        }
        while (true) {
            float f = fArr[i2];
            fArr[i2] = fArr[length4];
            fArr[length4] = f;
            length4--;
            if (i2 == length3) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.getClass();
        super.onDraw(canvas);
        ArrayList arrayList = this.C;
        if (arrayList.size() >= 3) {
            int size = arrayList.size() - 2;
            String[] strArr = this.a;
            if (size > strArr.length) {
                return;
            }
            Paint paint = this.w;
            if (paint == null) {
                Intrinsics.h("mLinePaint");
                throw null;
            }
            paint.setShader(this.D);
            float f2 = ((Point) arrayList.get(0)).x;
            int i2 = this.r;
            float f3 = (i2 * 3) + f2;
            float f4 = this.v;
            float f5 = ((Point) arrayList.get(1)).x;
            float f6 = this.v;
            Paint paint2 = this.w;
            if (paint2 == null) {
                Intrinsics.h("mLinePaint");
                throw null;
            }
            canvas.drawLine(f3, f4, f5, f6, paint2);
            if (paint == null) {
                Intrinsics.h("mLinePaint");
                throw null;
            }
            paint.setShader(this.E);
            float f7 = ((Point) arrayList.get(arrayList.size() - 2)).x;
            float f8 = this.v;
            float f9 = ((Point) yz0.e(1, arrayList)).x - (i2 * 3);
            float f10 = this.v;
            Paint paint3 = this.w;
            if (paint3 == null) {
                Intrinsics.h("mLinePaint");
                throw null;
            }
            canvas.drawLine(f7, f8, f9, f10, paint3);
            if (paint == null) {
                Intrinsics.h("mLinePaint");
                throw null;
            }
            paint.setColor(this.l);
            if (paint == null) {
                Intrinsics.h("mLinePaint");
                throw null;
            }
            paint.setShader(null);
            float f11 = ((Point) arrayList.get(1)).x;
            float f12 = this.v;
            float f13 = ((Point) yz0.e(2, arrayList)).x;
            float f14 = this.v;
            Paint paint4 = this.w;
            if (paint4 == null) {
                Intrinsics.h("mLinePaint");
                throw null;
            }
            canvas.drawLine(f11, f12, f13, f14, paint4);
            int size2 = arrayList.size() - 1;
            int i3 = 1;
            while (i3 < size2) {
                boolean z = i3 == this.f2253h;
                Paint paint5 = this.x;
                if (paint5 == null) {
                    Intrinsics.h("mText2Paint");
                    throw null;
                }
                int i4 = i3 - 1;
                float fMeasureText = paint5.measureText(strArr[i4]);
                if (z) {
                    String str = strArr[i4];
                    float f15 = ((Point) arrayList.get(i3)).x - (fMeasureText / 2.0f);
                    float fE = this.v - goa.e(26.0f);
                    Paint paint6 = this.y;
                    if (paint6 == null) {
                        Intrinsics.h("mSelectText2Paint");
                        throw null;
                    }
                    canvas.drawText(str, f15, fE, paint6);
                    f = 1.0f;
                } else {
                    String str2 = strArr[i4];
                    float f16 = ((Point) arrayList.get(i3)).x - (fMeasureText / 2.0f);
                    f = 1.0f;
                    float fE2 = this.v - goa.e(26.0f);
                    if (paint5 == null) {
                        Intrinsics.h("mText2Paint");
                        throw null;
                    }
                    canvas.drawText(str2, f16, fE2, paint5);
                }
                float f17 = ((Point) arrayList.get(i3)).x + f;
                float f18 = this.v;
                float f19 = i2 / 2.0f;
                Paint paint7 = this.A;
                if (paint7 == null) {
                    Intrinsics.h("mDotPaint");
                    throw null;
                }
                canvas.drawCircle(f17, f18, f19, paint7);
                i3++;
            }
            float f20 = ((Point) arrayList.get(this.f2253h)).x + 1.0f;
            float f21 = this.v;
            float f22 = i2;
            Paint paint8 = this.z;
            if (paint8 != null) {
                canvas.drawCircle(f20, f21, f22, paint8);
            } else {
                Intrinsics.h("mSelectCirclePaint");
                throw null;
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.u = i3;
        this.t = (i2 - (this.r * 2)) / this.k;
        this.v = (i3 / 2.0f) + 50.0f;
        ArrayList arrayList = this.C;
        arrayList.clear();
        int i6 = 0;
        int i7 = this.k;
        if (i7 >= 0) {
            int i8 = 0;
            while (true) {
                arrayList.add(new Point((this.t * i8) + this.r, this.u / 2));
                if (i8 == i7) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.B = ((Point) arrayList.get(this.f2254i)).x;
        int[] iArr = {0, this.l};
        this.D = new LinearGradient((this.r * 3) + ((Point) arrayList.get(0)).x, this.v, ((Point) arrayList.get(1)).x, this.v, iArr, (float[]) null, Shader.TileMode.CLAMP);
        float f = ((Point) yz0.e(2, arrayList)).x;
        float f2 = ((Point) yz0.e(1, arrayList)).x - (this.r * 3);
        int[] iArr2 = new int[2];
        while (true) {
            iArr2[1 - i6] = iArr[i6];
            if (i6 == 1) {
                this.E = new LinearGradient(f, 0.0f, f2, 0.0f, iArr2, (float[]) null, Shader.TileMode.CLAMP);
                return;
            }
            i6++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0062, please report this as an issue */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i2;
        int i3;
        mr9 mr9Var;
        float f;
        PlayerSpeedRateDialog playerSpeedRateDialog;
        Function1 function1;
        motionEvent.getClass();
        this.B = motionEvent.getX();
        int action = motionEvent.getAction();
        ArrayList arrayList = this.C;
        if (action == 0) {
            int size = arrayList.size() - 1;
            for (int i4 = 1; i4 < size; i4++) {
                Object obj = arrayList.get(i4);
                obj.getClass();
                if (Math.abs(((Point) obj).x - this.B) < this.t / 2 && this.f2253h != i4) {
                    this.f2253h = i4;
                    this.B = ((Point) arrayList.get(i4)).x;
                    invalidate();
                }
            }
        } else if (action == 1) {
            i2 = this.j;
            i3 = this.f2253h;
            if (i2 != i3) {
                this.j = i3;
                mr9Var = this.F;
                if (mr9Var != null) {
                    f = this.b[i3 - 1];
                    playerSpeedRateDialog = (PlayerSpeedRateDialog) ((gb6) mr9Var).a;
                    rv.S("VideoPlay", "onClick   mCurOption=" + f);
                    if (!ji1.w(AppConfig.INSTANCE.getApplication())) {
                        rea.j(ji1.o(R.string.common_load_fail_network_error));
                        return true;
                    }
                    if (playerSpeedRateDialog.f2194i != f) {
                        function1 = playerSpeedRateDialog.g;
                        if (function1 != null) {
                            function1.invoke(Float.valueOf(f));
                        }
                        playerSpeedRateDialog.f2194i = f;
                    }
                    ((ql2) playerSpeedRateDialog.o()).r.sendAccessibilityEvent(16);
                    ((ql2) playerSpeedRateDialog.o()).r.setContentDescription(ji1.o(R.string.player_switch_speed_des) + f);
                    return true;
                }
            }
        } else if (action == 2) {
            int size2 = arrayList.size() - 1;
            for (int i5 = 1; i5 < size2; i5++) {
                Object obj2 = arrayList.get(i5);
                obj2.getClass();
                if (Math.abs(((Point) obj2).x - this.B) < this.t / 2 && this.f2253h != i5) {
                    this.f2253h = i5;
                    this.B = ((Point) arrayList.get(i5)).x;
                    invalidate();
                }
            }
        } else if (action == 3) {
            i2 = this.j;
            i3 = this.f2253h;
            if (i2 != i3) {
                this.j = i3;
                mr9Var = this.F;
                if (mr9Var != null) {
                    f = this.b[i3 - 1];
                    playerSpeedRateDialog = (PlayerSpeedRateDialog) ((gb6) mr9Var).a;
                    rv.S("VideoPlay", "onClick   mCurOption=" + f);
                    if (!ji1.w(AppConfig.INSTANCE.getApplication())) {
                        rea.j(ji1.o(R.string.common_load_fail_network_error));
                        return true;
                    }
                    if (playerSpeedRateDialog.f2194i != f) {
                        function1 = playerSpeedRateDialog.g;
                        if (function1 != null) {
                            function1.invoke(Float.valueOf(f));
                        }
                        playerSpeedRateDialog.f2194i = f;
                    }
                    ((ql2) playerSpeedRateDialog.o()).r.sendAccessibilityEvent(16);
                    ((ql2) playerSpeedRateDialog.o()).r.setContentDescription(ji1.o(R.string.player_switch_speed_des) + f);
                    return true;
                }
            }
        }
        return true;
    }

    public final void setChangeCallbackListener(@NotNull mr9 listener) {
        listener.getClass();
        this.F = listener;
    }

    public final void setDefaultPosition(float position) {
        float[] fArr = this.b;
        int length = fArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (position == fArr[i2]) {
                int i3 = i2 + 1;
                this.f2254i = i3;
                this.j = i3;
                this.f2253h = i3;
                invalidate();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SpeedRateView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ SpeedRateView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
