package io.bidmachine.iab.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.g00;
import defpackage.sya;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class IabElementStyle implements Serializable {
    private Integer a;
    private Integer b;
    private Boolean c;
    private Boolean d;
    private Integer e;
    private Integer f;
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Float f3169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Float f3170i;
    private Integer j;
    private Integer k;
    private Integer l;
    private Integer m;
    private Integer n;
    private Integer o;
    private Integer p;
    private Integer q;
    private String r;
    private Float s;
    private Float t;
    private Float u;
    private Integer v;
    private Float w;

    public IabElementStyle(@Nullable IabElementStyle iabElementStyle) {
        merge(iabElementStyle);
    }

    public void applyAlignment(@NonNull FrameLayout.LayoutParams layoutParams) {
        layoutParams.gravity = positionAsGravity();
    }

    public void applyMargin(@NonNull Context context, @NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        marginLayoutParams.leftMargin = getMarginLeft(context).intValue();
        marginLayoutParams.topMargin = getMarginTop(context).intValue();
        marginLayoutParams.rightMargin = getMarginRight(context).intValue();
        marginLayoutParams.bottomMargin = getMarginBottom(context).intValue();
    }

    public void applyPadding(@NonNull Context context, @NonNull View view) {
        view.setPadding(getPaddingLeft(context).intValue(), getPaddingTop(context).intValue(), getPaddingRight(context).intValue(), getPaddingBottom(context).intValue());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public void applyRelativeAlignment(@NonNull RelativeLayout.LayoutParams layoutParams) {
        int iIntValue = getHorizontalPosition().intValue();
        if (iIntValue == 1) {
            layoutParams.addRule(14);
        } else if (iIntValue == 3) {
            layoutParams.addRule(9);
        } else if (iIntValue == 5) {
            layoutParams.addRule(11);
        } else if (iIntValue == 17) {
            layoutParams.addRule(14);
        }
        int iIntValue2 = getVerticalPosition().intValue();
        if (iIntValue2 == 16 || iIntValue2 == 17) {
            layoutParams.addRule(15);
        } else if (iIntValue2 == 48) {
            layoutParams.addRule(10);
        } else {
            if (iIntValue2 != 80) {
                return;
            }
            layoutParams.addRule(12);
        }
    }

    @NonNull
    public IabElementStyle copyWith(@Nullable IabElementStyle iabElementStyle) {
        IabElementStyle iabElementStyle2 = new IabElementStyle();
        iabElementStyle2.merge(this);
        iabElementStyle2.merge(iabElementStyle);
        return iabElementStyle2;
    }

    @Nullable
    public String getContent() {
        return this.r;
    }

    @NonNull
    public Integer getFillColor() {
        Integer num = this.b;
        return num != null ? num : Integer.valueOf(g00.b);
    }

    @NonNull
    public Float getFontSize(@NonNull Context context) {
        Float f = this.w;
        return f != null ? Float.valueOf(sya.d(context, f.floatValue())) : Float.valueOf(sya.d(context, 16.0f));
    }

    @NonNull
    public Integer getFontStyle() {
        Integer num = this.v;
        if (num != null) {
            return num;
        }
        return 0;
    }

    @NonNull
    public Integer getHeight(@NonNull Context context) {
        Float f = this.u;
        if (f == null) {
            return -2;
        }
        float fFloatValue = f.floatValue();
        Float f2 = this.u;
        if (fFloatValue == -1.0f) {
            return Integer.valueOf(f2.intValue());
        }
        float fFloatValue2 = f2.floatValue();
        Float f3 = this.u;
        return fFloatValue2 == -2.0f ? Integer.valueOf(f3.intValue()) : Integer.valueOf(sya.d(context, f3.floatValue()));
    }

    @Nullable
    public Float getHideAfter() {
        return this.f3170i;
    }

    @NonNull
    public Integer getHorizontalPosition() {
        Integer num = this.e;
        if (num != null) {
            return num;
        }
        return 3;
    }

    @NonNull
    public Integer getMarginBottom(@NonNull Context context) {
        Integer num = this.q;
        if (num != null) {
            return Integer.valueOf(sya.d(context, num.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getMarginLeft(@NonNull Context context) {
        Integer num = this.n;
        if (num != null) {
            return Integer.valueOf(sya.d(context, num.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getMarginRight(@NonNull Context context) {
        Integer num = this.p;
        if (num != null) {
            return Integer.valueOf(sya.d(context, num.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getMarginTop(@NonNull Context context) {
        Integer num = this.o;
        if (num != null) {
            return Integer.valueOf(sya.d(context, num.intValue()));
        }
        return 0;
    }

    @NonNull
    public Float getOpacity() {
        Float f = this.f3169h;
        return f != null ? f : Float.valueOf(1.0f);
    }

    @NonNull
    public Integer getPaddingBottom(@NonNull Context context) {
        Integer num = this.m;
        if (num != null) {
            return Integer.valueOf(sya.d(context, num.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getPaddingLeft(@NonNull Context context) {
        Integer num = this.j;
        if (num != null) {
            return Integer.valueOf(sya.d(context, num.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getPaddingRight(@NonNull Context context) {
        Integer num = this.k;
        if (num != null) {
            return Integer.valueOf(sya.d(context, num.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getPaddingTop(@NonNull Context context) {
        Integer num = this.l;
        if (num != null) {
            return Integer.valueOf(sya.d(context, num.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getStrokeColor() {
        Integer num = this.a;
        return num != null ? num : Integer.valueOf(g00.a);
    }

    @NonNull
    public Float getStrokeWidth(@NonNull Context context) {
        Float f = this.s;
        return f != null ? Float.valueOf(sya.d(context, f.floatValue())) : Float.valueOf(0.0f);
    }

    @Nullable
    public String getStyle() {
        return this.g;
    }

    @NonNull
    public Integer getVerticalPosition() {
        Integer num = this.f;
        if (num != null) {
            return num;
        }
        return 48;
    }

    @NonNull
    public Integer getWidth(@NonNull Context context) {
        Float f = this.t;
        if (f == null) {
            return -2;
        }
        float fFloatValue = f.floatValue();
        Float f2 = this.t;
        if (fFloatValue == -1.0f) {
            return Integer.valueOf(f2.intValue());
        }
        float fFloatValue2 = f2.floatValue();
        Float f3 = this.t;
        return fFloatValue2 == -2.0f ? Integer.valueOf(f3.intValue()) : Integer.valueOf(sya.d(context, f3.floatValue()));
    }

    public boolean hasFillColor() {
        return this.b != null;
    }

    public boolean hasStrokeColor() {
        return this.a != null;
    }

    @NonNull
    public Boolean isOutlined() {
        Boolean bool = this.c;
        return bool != null ? bool : Boolean.FALSE;
    }

    @NonNull
    public Boolean isVisible() {
        Boolean bool = this.d;
        return bool != null ? bool : Boolean.TRUE;
    }

    public void merge(@Nullable IabElementStyle iabElementStyle) {
        if (iabElementStyle == null) {
            return;
        }
        Integer num = iabElementStyle.a;
        if (num != null) {
            this.a = num;
        }
        Integer num2 = iabElementStyle.b;
        if (num2 != null) {
            this.b = num2;
        }
        Boolean bool = iabElementStyle.c;
        if (bool != null) {
            this.c = bool;
        }
        Boolean bool2 = iabElementStyle.d;
        if (bool2 != null) {
            this.d = bool2;
        }
        Integer num3 = iabElementStyle.e;
        if (num3 != null) {
            this.e = num3;
        }
        Integer num4 = iabElementStyle.f;
        if (num4 != null) {
            this.f = num4;
        }
        String str = iabElementStyle.g;
        if (str != null) {
            this.g = str;
        }
        Float f = iabElementStyle.f3169h;
        if (f != null) {
            this.f3169h = f;
        }
        Float f2 = iabElementStyle.f3170i;
        if (f2 != null) {
            this.f3170i = f2;
        }
        Integer num5 = iabElementStyle.j;
        if (num5 != null) {
            this.j = num5;
        }
        Integer num6 = iabElementStyle.k;
        if (num6 != null) {
            this.k = num6;
        }
        Integer num7 = iabElementStyle.l;
        if (num7 != null) {
            this.l = num7;
        }
        Integer num8 = iabElementStyle.m;
        if (num8 != null) {
            this.m = num8;
        }
        Integer num9 = iabElementStyle.n;
        if (num9 != null) {
            this.n = num9;
        }
        Integer num10 = iabElementStyle.p;
        if (num10 != null) {
            this.p = num10;
        }
        Integer num11 = iabElementStyle.o;
        if (num11 != null) {
            this.o = num11;
        }
        Integer num12 = iabElementStyle.q;
        if (num12 != null) {
            this.q = num12;
        }
        String str2 = iabElementStyle.r;
        if (str2 != null) {
            this.r = str2;
        }
        Float f3 = iabElementStyle.s;
        if (f3 != null) {
            this.s = f3;
        }
        Float f4 = iabElementStyle.t;
        if (f4 != null) {
            this.t = f4;
        }
        Float f5 = iabElementStyle.u;
        if (f5 != null) {
            this.u = f5;
        }
        Integer num13 = iabElementStyle.v;
        if (num13 != null) {
            this.v = num13;
        }
        Float f6 = iabElementStyle.w;
        if (f6 != null) {
            this.w = f6;
        }
    }

    public int positionAsGravity() {
        return getHorizontalPosition().intValue() | getVerticalPosition().intValue();
    }

    public void setContent(@Nullable String str) {
        this.r = str;
    }

    public void setFillColor(@Nullable Integer num) {
        this.b = num;
    }

    public void setFontSize(@Nullable Float f) {
        this.w = f;
    }

    public void setFontStyle(@Nullable Integer num) {
        this.v = num;
    }

    public void setHeight(@Nullable Number number) {
        this.u = number != null ? Float.valueOf(number.floatValue()) : null;
    }

    public void setHideAfter(@Nullable Float f) {
        this.f3170i = f;
    }

    public void setHorizontalPosition(@Nullable Integer num) {
        this.e = num;
    }

    public void setMargin(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            setMargin(null, null, null, null);
            return;
        }
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length == 1) {
            int iIntValue = sya.c(strArrSplit[0]).intValue();
            setMargin(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue));
            return;
        }
        if (strArrSplit.length == 2) {
            int iIntValue2 = sya.c(strArrSplit[0]).intValue();
            int iIntValue3 = sya.c(strArrSplit[1]).intValue();
            setMargin(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue2));
        } else {
            if (strArrSplit.length == 3) {
                int iIntValue4 = sya.c(strArrSplit[0]).intValue();
                int iIntValue5 = sya.c(strArrSplit[1]).intValue();
                setMargin(Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5), Integer.valueOf(sya.c(strArrSplit[2]).intValue()));
                return;
            }
            if (strArrSplit.length == 4) {
                setMargin(Integer.valueOf(sya.c(strArrSplit[3]).intValue()), Integer.valueOf(sya.c(strArrSplit[0]).intValue()), Integer.valueOf(sya.c(strArrSplit[1]).intValue()), Integer.valueOf(sya.c(strArrSplit[2]).intValue()));
            }
        }
    }

    public void setMarginBottom(@Nullable Integer num) {
        this.q = num;
    }

    public void setMarginLeft(@Nullable Integer num) {
        this.n = num;
    }

    public void setMarginRight(@Nullable Integer num) {
        this.p = num;
    }

    public void setMarginTop(@Nullable Integer num) {
        this.o = num;
    }

    public void setOpacity(@Nullable Float f) {
        this.f3169h = f;
    }

    public void setOutlined(@Nullable Boolean bool) {
        this.c = bool;
    }

    public void setPadding(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            setPadding(null, null, null, null);
            return;
        }
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length == 1) {
            int iIntValue = sya.c(strArrSplit[0]).intValue();
            setPadding(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue));
            return;
        }
        if (strArrSplit.length == 2) {
            int iIntValue2 = sya.c(strArrSplit[0]).intValue();
            int iIntValue3 = sya.c(strArrSplit[1]).intValue();
            setPadding(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue2));
        } else {
            if (strArrSplit.length == 3) {
                int iIntValue4 = sya.c(strArrSplit[0]).intValue();
                int iIntValue5 = sya.c(strArrSplit[1]).intValue();
                setPadding(Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5), Integer.valueOf(sya.c(strArrSplit[2]).intValue()));
                return;
            }
            if (strArrSplit.length == 4) {
                setPadding(Integer.valueOf(sya.c(strArrSplit[3]).intValue()), Integer.valueOf(sya.c(strArrSplit[0]).intValue()), Integer.valueOf(sya.c(strArrSplit[1]).intValue()), Integer.valueOf(sya.c(strArrSplit[2]).intValue()));
            }
        }
    }

    public void setPaddingBottom(@Nullable Integer num) {
        this.m = num;
    }

    public void setPaddingLeft(@Nullable Integer num) {
        this.j = num;
    }

    public void setPaddingRight(@Nullable Integer num) {
        this.k = num;
    }

    public void setPaddingTop(@Nullable Integer num) {
        this.l = num;
    }

    public void setStrokeColor(@Nullable Integer num) {
        this.a = num;
    }

    public void setStrokeWidth(@Nullable Float f) {
        this.s = f;
    }

    public void setStyle(@Nullable String str) {
        this.g = str;
    }

    public void setVerticalPosition(@Nullable Integer num) {
        this.f = num;
    }

    public void setVisible(@Nullable Boolean bool) {
        this.d = bool;
    }

    public void setWidth(@Nullable Number number) {
        this.t = number != null ? Float.valueOf(number.floatValue()) : null;
    }

    public IabElementStyle() {
    }

    public void setMargin(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this.n = num;
        this.o = num2;
        this.p = num3;
        this.q = num4;
    }

    public void setPadding(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this.j = num;
        this.l = num2;
        this.k = num3;
        this.m = num4;
    }
}
