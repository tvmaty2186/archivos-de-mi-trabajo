package com.facebook.react.uimanager;

import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import defpackage.d12;
import defpackage.d94;
import defpackage.ez9;
import defpackage.jm;
import defpackage.qia;
import defpackage.xi3;
import kotlin.Metadata;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J:\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0083 ¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/facebook/react/uimanager/TransformHelper;", "", "Lcom/facebook/react/bridge/NativeArray;", "transforms", "", "result", "", "viewWidth", "viewHeight", "transformOrigin", "", "nativeProcessTransform", "(Lcom/facebook/react/bridge/NativeArray;[DFFLcom/facebook/react/bridge/NativeArray;)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class TransformHelper {
    public static final jm a = new jm(6);

    public static double a(ReadableMap readableMap, String str) {
        double d;
        boolean z = true;
        if (readableMap.getType(str) == ReadableType.String) {
            String string = readableMap.getString(str);
            string.getClass();
            if (d.o(string, "rad", false)) {
                string = ez9.H(3, string);
            } else if (d.o(string, "deg", false)) {
                string = ez9.H(3, string);
                z = false;
            }
            d = Double.parseDouble(string);
        } else {
            d = readableMap.getDouble(str);
        }
        return z ? d : (d * 3.141592653589793d) / 180.0d;
    }

    public static double b(String str, double d) {
        try {
            return d.o(str, "%", false) ? (Double.parseDouble(ez9.H(1, str)) * d) / 100.0d : Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            xi3.o("ReactNative", "Invalid translate value: ".concat(str));
            return 0.0d;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:134:0x0380 A[PHI: r16 r23 r24 r29
      0x0380: PHI (r16v18 char) = 
      (r16v1 char)
      (r16v2 char)
      (r16v3 char)
      (r16v4 char)
      (r16v5 char)
      (r16v6 char)
      (r16v7 char)
      (r16v8 char)
      (r16v9 char)
      (r16v10 char)
      (r16v19 char)
     binds: [B:133:0x037e, B:124:0x034d, B:118:0x0329, B:114:0x02f6, B:110:0x02d8, B:106:0x02be, B:102:0x02a0, B:98:0x0282, B:94:0x0262, B:90:0x0243, B:56:0x0149] A[DONT_GENERATE, DONT_INLINE]
      0x0380: PHI (r23v17 char) = 
      (r23v0 char)
      (r23v1 char)
      (r23v2 char)
      (r23v3 char)
      (r23v4 char)
      (r23v5 char)
      (r23v6 char)
      (r23v7 char)
      (r23v8 char)
      (r23v9 char)
      (r23v18 char)
     binds: [B:133:0x037e, B:124:0x034d, B:118:0x0329, B:114:0x02f6, B:110:0x02d8, B:106:0x02be, B:102:0x02a0, B:98:0x0282, B:94:0x0262, B:90:0x0243, B:56:0x0149] A[DONT_GENERATE, DONT_INLINE]
      0x0380: PHI (r24v17 int) = 
      (r24v0 int)
      (r24v1 int)
      (r24v2 int)
      (r24v3 int)
      (r24v4 int)
      (r24v5 int)
      (r24v6 int)
      (r24v7 int)
      (r24v8 int)
      (r24v9 int)
      (r24v18 int)
     binds: [B:133:0x037e, B:124:0x034d, B:118:0x0329, B:114:0x02f6, B:110:0x02d8, B:106:0x02be, B:102:0x02a0, B:98:0x0282, B:94:0x0262, B:90:0x0243, B:56:0x0149] A[DONT_GENERATE, DONT_INLINE]
      0x0380: PHI (r29v18 char) = 
      (r29v1 char)
      (r29v2 char)
      (r29v3 char)
      (r29v4 char)
      (r29v5 char)
      (r29v6 char)
      (r29v7 char)
      (r29v8 char)
      (r29v9 char)
      (r29v10 char)
      (r29v19 char)
     binds: [B:133:0x037e, B:124:0x034d, B:118:0x0329, B:114:0x02f6, B:110:0x02d8, B:106:0x02be, B:102:0x02a0, B:98:0x0282, B:94:0x0262, B:90:0x0243, B:56:0x0149] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0149  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(ReadableArray readableArray, double[] dArr, float f, float f2, ReadableArray readableArray2, boolean z) {
        int i2;
        double d;
        double[] dArr2;
        double dB;
        double dB2;
        char c;
        double dB3;
        double dB4;
        int i3;
        dArr.getClass();
        int i4 = 1;
        if (z && d12.c.useNativeTransformHelperAndroid() && (readableArray instanceof NativeArray)) {
            if (readableArray2 == 0 ? true : readableArray2 instanceof NativeArray) {
                nativeProcessTransform((NativeArray) readableArray, dArr, f, f2, (NativeArray) readableArray2);
                return;
            }
        }
        Object obj = a.get();
        obj.getClass();
        double[] dArr3 = (double[]) obj;
        d94.M(dArr);
        int i5 = 2;
        if (readableArray2 == 0 || (f2 == 0.0f && f == 0.0f)) {
            i2 = 2;
            d = 0.0d;
            dArr2 = null;
        } else {
            double d2 = ((double) f) / 2.0d;
            double d3 = ((double) f2) / 2.0d;
            double[] dArr4 = new double[3];
            dArr4[0] = d2;
            dArr4[1] = d3;
            dArr4[2] = 0.0d;
            d = 0.0d;
            int iMin = Math.min(readableArray2.size(), 3);
            int i6 = 0;
            while (i6 < iMin) {
                int i7 = qia.$EnumSwitchMapping$0[readableArray2.getType(i6).ordinal()];
                if (i7 == i4) {
                    i3 = i5;
                    dArr4[i6] = readableArray2.getDouble(i6);
                } else if (i7 == i5 && z) {
                    String string = readableArray2.getString(i6);
                    string.getClass();
                    i3 = i5;
                    if (d.o(string, "%", false)) {
                        dArr4[i6] = (((double) (i6 == 0 ? f : f2)) * Double.parseDouble(ez9.H(1, string))) / 100.0d;
                    }
                } else {
                    i3 = i5;
                }
                i6++;
                i5 = i3;
                i4 = 1;
            }
            i2 = i5;
            double d4 = (-d2) + dArr4[0];
            double d5 = (-d3) + dArr4[1];
            double d6 = dArr4[i2];
            dArr2 = new double[3];
            dArr2[0] = d4;
            dArr2[1] = d5;
            dArr2[i2] = d6;
        }
        char c2 = 14;
        char c3 = '\r';
        char c4 = '\f';
        if (dArr2 != null) {
            d94.M(dArr3);
            double d7 = dArr2[0];
            double d8 = dArr2[1];
            double d9 = dArr2[i2];
            dArr3[12] = d7;
            dArr3[13] = d8;
            dArr3[14] = d9;
            d94.H(dArr, dArr, dArr3);
        }
        if (readableArray.size() == 16 && readableArray.getType(0) == ReadableType.Number) {
            d94.M(dArr3);
            int size = readableArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                dArr3[i8] = readableArray.getDouble(i8);
            }
            d94.H(dArr, dArr, dArr3);
        } else {
            int size2 = readableArray.size();
            int i9 = 0;
            while (i9 < size2) {
                ReadableMap map = readableArray.getMap(i9);
                map.getClass();
                String strNextKey = map.keySetIterator().nextKey();
                d94.M(dArr3);
                switch (strNextKey.hashCode()) {
                    case -1721943862:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("translateX")) {
                            if (map.getType(strNextKey) == ReadableType.String && z) {
                                String string2 = map.getString(strNextKey);
                                string2.getClass();
                                dB = b(string2, f);
                            } else {
                                dB = map.getDouble(strNextKey);
                            }
                            dArr3[c4] = dB;
                            dArr3[c3] = d;
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -1721943861:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("translateY")) {
                            if (map.getType(strNextKey) == ReadableType.String && z) {
                                String string3 = map.getString(strNextKey);
                                string3.getClass();
                                dB2 = b(string3, f2);
                            } else {
                                dB2 = map.getDouble(strNextKey);
                            }
                            dArr3[c4] = d;
                            dArr3[c3] = dB2;
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -1081239615:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("matrix")) {
                            ReadableArray array = map.getArray(strNextKey);
                            array.getClass();
                            for (int i10 = 0; i10 < 16; i10++) {
                                dArr3[i10] = array.getDouble(i10);
                            }
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -925180581:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        c = 0;
                        if (strNextKey.equals("rotate")) {
                            double dA = a(map, strNextKey);
                            dArr3[c] = Math.cos(dA);
                            dArr3[1] = Math.sin(dA);
                            dArr3[4] = -Math.sin(dA);
                            dArr3[5] = Math.cos(dA);
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -908189618:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("scaleX")) {
                            dArr3[0] = map.getDouble(strNextKey);
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -908189617:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("scaleY")) {
                            dArr3[5] = map.getDouble(strNextKey);
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109250890:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("scale")) {
                            double d10 = map.getDouble(strNextKey);
                            dArr3[0] = d10;
                            dArr3[5] = d10;
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109493390:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("skewX")) {
                            dArr3[4] = Math.tan(a(map, strNextKey));
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109493391:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("skewY")) {
                            dArr3[1] = Math.tan(a(map, strNextKey));
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 207960636:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("perspective")) {
                            dArr3[11] = (-1.0d) / map.getDouble(strNextKey);
                        } else {
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 1052832078:
                        if (strNextKey.equals("translate")) {
                            ReadableArray array2 = map.getArray(strNextKey);
                            array2.getClass();
                            ReadableType type = array2.getType(0);
                            ReadableType readableType = ReadableType.String;
                            if (type == readableType && z) {
                                String string4 = array2.getString(0);
                                string4.getClass();
                                dB3 = b(string4, f);
                            } else {
                                dB3 = array2.getDouble(0);
                            }
                            if (array2.getType(1) == readableType && z) {
                                String string5 = array2.getString(1);
                                string5.getClass();
                                dB4 = b(string5, f2);
                            } else {
                                dB4 = array2.getDouble(1);
                            }
                            int i11 = i2;
                            double d11 = array2.size() > i11 ? array2.getDouble(i11) : d;
                            dArr3[c4] = dB3;
                            dArr3[c3] = dB4;
                            dArr3[c2] = d11;
                        } else {
                            c2 = c2;
                            c3 = c3;
                            c4 = c4;
                            size2 = size2;
                            xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 1384173149:
                        if (strNextKey.equals("rotateX")) {
                            double dA2 = a(map, strNextKey);
                            dArr3[5] = Math.cos(dA2);
                            dArr3[6] = Math.sin(dA2);
                            dArr3[9] = -Math.sin(dA2);
                            dArr3[10] = Math.cos(dA2);
                            c2 = c2;
                            c3 = c3;
                            c4 = c4;
                            size2 = size2;
                        }
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        break;
                    case 1384173150:
                        if (strNextKey.equals("rotateY")) {
                            double dA3 = a(map, strNextKey);
                            dArr3[0] = Math.cos(dA3);
                            dArr3[i2] = -Math.sin(dA3);
                            dArr3[8] = Math.sin(dA3);
                            dArr3[10] = Math.cos(dA3);
                            c2 = c2;
                            c3 = c3;
                            c4 = c4;
                            size2 = size2;
                        }
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        break;
                    case 1384173151:
                        if (strNextKey.equals("rotateZ")) {
                            c2 = c2;
                            c3 = c3;
                            c4 = c4;
                            size2 = size2;
                            c = 0;
                            double dA4 = a(map, strNextKey);
                            dArr3[c] = Math.cos(dA4);
                            dArr3[1] = Math.sin(dA4);
                            dArr3[4] = -Math.sin(dA4);
                            dArr3[5] = Math.cos(dA4);
                        }
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        break;
                    default:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        xi3.o("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        break;
                }
                d94.H(dArr, dArr, dArr3);
                i9++;
                c2 = c2;
                c3 = c3;
                c4 = c4;
                size2 = size2;
                i2 = 2;
            }
        }
        char c5 = c2;
        char c6 = c3;
        char c7 = c4;
        if (dArr2 != null) {
            d94.M(dArr3);
            double d12 = -dArr2[0];
            double d13 = -dArr2[1];
            double d14 = -dArr2[2];
            dArr3[c7] = d12;
            dArr3[c6] = d13;
            dArr3[c5] = d14;
            d94.H(dArr, dArr, dArr3);
        }
    }

    private static final native void nativeProcessTransform(NativeArray transforms, double[] result, float viewWidth, float viewHeight, NativeArray transformOrigin);
}
