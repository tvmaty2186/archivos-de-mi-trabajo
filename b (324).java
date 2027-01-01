package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.ce1;
import defpackage.eza;
import defpackage.hn;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.k05;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends eza {
    public static final Pattern p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double[] f932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f933i;
    public final InterpolationAnimatedNode$OutputType j;
    public final String k;
    public final String l;
    public final String m;
    public eza n;
    public Object o;

    static {
        Pattern patternCompile = Pattern.compile("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
        patternCompile.getClass();
        p = patternCompile;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ReadableMap readableMap) {
        double[] dArr;
        double[] dArr2;
        int[] iArr;
        super(null);
        readableMap.getClass();
        ReadableArray array = readableMap.getArray("inputRange");
        int i2 = 0;
        if (array != null) {
            int size = array.size();
            dArr = new double[size];
            for (int i3 = 0; i3 < size; i3++) {
                dArr[i3] = array.getDouble(i3);
            }
        } else {
            dArr = new double[0];
        }
        this.f932h = dArr;
        this.l = readableMap.getString("extrapolateLeft");
        this.m = readableMap.getString("extrapolateRight");
        ReadableArray array2 = readableMap.getArray("outputRange");
        if (TtmlNode.ATTR_TTS_COLOR.equals(readableMap.getString("outputType"))) {
            this.j = InterpolationAnimatedNode$OutputType.Color;
            if (array2 != null) {
                int size2 = array2.size();
                iArr = new int[size2];
                while (i2 < size2) {
                    iArr[i2] = array2.getInt(i2);
                    i2++;
                }
            } else {
                iArr = new int[0];
            }
            this.f933i = iArr;
            return;
        }
        if ((array2 != null ? array2.getType(0) : null) != ReadableType.String) {
            this.j = InterpolationAnimatedNode$OutputType.Number;
            if (array2 != null) {
                int size3 = array2.size();
                dArr2 = new double[size3];
                while (i2 < size3) {
                    dArr2[i2] = array2.getDouble(i2);
                    i2++;
                }
            } else {
                dArr2 = new double[0];
            }
            this.f933i = dArr2;
            return;
        }
        this.j = InterpolationAnimatedNode$OutputType.String;
        int size4 = array2.size();
        double[][] dArr3 = new double[size4][];
        String string = array2.getString(0);
        string = string == null ? "" : string;
        Pattern pattern = p;
        Matcher matcher = pattern.matcher(string);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String strGroup = matcher.group();
            strGroup.getClass();
            arrayList.add(Double.valueOf(Double.parseDouble(strGroup)));
        }
        int size5 = arrayList.size();
        double[] dArr4 = new double[size5];
        int size6 = arrayList.size();
        for (int i4 = 0; i4 < size6; i4++) {
            dArr4[i4] = ((Number) arrayList.get(i4)).doubleValue();
        }
        dArr3[0] = dArr4;
        for (int i5 = 1; i5 < size4; i5++) {
            double[] dArr5 = new double[size5];
            String string2 = array2.getString(i5);
            Matcher matcher2 = pattern.matcher(string2 == null ? "" : string2);
            for (int i6 = 0; matcher2.find() && i6 < size5; i6++) {
                String strGroup2 = matcher2.group();
                strGroup2.getClass();
                dArr5[i6] = Double.parseDouble(strGroup2);
            }
            dArr3[i5] = dArr5;
        }
        this.f933i = dArr3;
        this.k = array2.getString(0);
    }

    @Override // defpackage.hn
    public final void a(hn hnVar) {
        if (this.n != null) {
            j2b.h("Parent already attached");
        } else if (hnVar instanceof eza) {
            this.n = (eza) hnVar;
        } else {
            zg0.p("Parent is of an invalid type");
        }
    }

    @Override // defpackage.hn
    public final void b(hn hnVar) {
        if (hnVar == this.n) {
            this.n = null;
        } else {
            zg0.p("Invalid parent node provided");
        }
    }

    @Override // defpackage.eza, defpackage.hn
    public final String c() {
        return jl5.f(this.d, "InterpolationAnimatedNode[", "] super: ", super.c());
    }

    @Override // defpackage.hn
    public final void d() {
        String str;
        eza ezaVar = this.n;
        if (ezaVar != null) {
            double dF = ezaVar.f();
            InterpolationAnimatedNode$OutputType interpolationAnimatedNode$OutputType = this.j;
            int i2 = interpolationAnimatedNode$OutputType == null ? -1 : a.$EnumSwitchMapping$0[interpolationAnimatedNode$OutputType.ordinal()];
            Object obj = this.f933i;
            double[] dArr = this.f932h;
            if (i2 == 1) {
                obj.getClass();
                double[] dArr2 = (double[]) obj;
                dArr.getClass();
                int iB = k05.b(dF, dArr);
                int i3 = iB + 1;
                this.e = k05.e(dF, dArr[iB], dArr[i3], dArr2[iB], dArr2[i3], this.l, this.m);
                return;
            }
            if (i2 == 2) {
                obj.getClass();
                int[] iArr = (int[]) obj;
                dArr.getClass();
                int iB2 = k05.b(dF, dArr);
                int iB3 = iArr[iB2];
                int i4 = iB2 + 1;
                int i5 = iArr[i4];
                if (iB3 != i5) {
                    double d = dArr[iB2];
                    double d2 = dArr[i4];
                    if (d != d2) {
                        iB3 = ce1.b((float) ((dF - d) / (d2 - d)), iB3, i5);
                    } else if (dF > d) {
                        iB3 = i5;
                    }
                }
                this.o = Integer.valueOf(iB3);
                return;
            }
            if (i2 == 3 && (str = this.k) != null) {
                obj.getClass();
                double[][] dArr3 = (double[][]) obj;
                dArr.getClass();
                int iB4 = k05.b(dF, dArr);
                StringBuffer stringBuffer = new StringBuffer(str.length());
                Matcher matcher = p.matcher(str);
                int i6 = 0;
                while (matcher.find()) {
                    double[] dArr4 = dArr3[iB4];
                    if (i6 >= dArr4.length) {
                        break;
                    }
                    int i7 = iB4 + 1;
                    StringBuffer stringBuffer2 = stringBuffer;
                    int i8 = i6;
                    double[][] dArr5 = dArr3;
                    double dE = k05.e(dF, dArr[iB4], dArr[i7], dArr4[i6], dArr3[i7][i6], this.l, this.m);
                    int i9 = (int) dE;
                    matcher.appendReplacement(stringBuffer2, ((double) i9) == dE ? String.valueOf(i9) : String.valueOf(dE));
                    i6 = i8 + 1;
                    stringBuffer = stringBuffer2;
                    dArr3 = dArr5;
                }
                StringBuffer stringBuffer3 = stringBuffer;
                matcher.appendTail(stringBuffer3);
                String string = stringBuffer3.toString();
                string.getClass();
                this.o = string;
            }
        }
    }

    @Override // defpackage.eza
    public final Object e() {
        return this.o;
    }
}
