package defpackage;

import android.graphics.Color;
import android.graphics.Matrix;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type;
import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.Layout;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.opensource.svgaplayer.proto.SpriteEntity;
import com.opensource.svgaplayer.proto.Transform;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i39 {
    public final String a;
    public final String b;
    public final List c;

    public i39(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList;
        int i2;
        j39 j39Var;
        j39 j39Var2;
        int i3;
        j39 j39Var3;
        JSONArray jSONArray;
        ArrayList arrayList2;
        int i4;
        String str;
        g39 g39Var;
        int i5;
        this.a = jSONObject.optString("imageKey");
        this.b = jSONObject.optString("matteKey");
        ArrayList arrayList3 = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(b.JSON_KEY_FRAME_ADS);
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            int i6 = 0;
            while (i6 < length) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i6);
                if (jSONObjectOptJSONObject != null) {
                    j39 j39Var4 = new j39();
                    j39Var4.b = new z29(0.0d, 0.0d);
                    Matrix matrix = new Matrix();
                    j39Var4.c = matrix;
                    j39Var4.e = EmptyList.INSTANCE;
                    j39Var4.a = jSONObjectOptJSONObject.optDouble("alpha", 0.0d);
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(TtmlNode.TAG_LAYOUT);
                    if (jSONObjectOptJSONObject2 != null) {
                        jSONObjectOptJSONObject2.optDouble("x", 0.0d);
                        jSONObjectOptJSONObject2.optDouble("y", 0.0d);
                        i2 = 0;
                        j39Var4.b = new z29(jSONObjectOptJSONObject2.optDouble(TJAdUnitConstants.String.WIDTH, 0.0d), jSONObjectOptJSONObject2.optDouble(TJAdUnitConstants.String.HEIGHT, 0.0d));
                    } else {
                        i2 = 0;
                    }
                    String str2 = "transform";
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("transform");
                    int i7 = 2;
                    int i8 = 3;
                    int i9 = 1;
                    int i10 = 4;
                    String str3 = "a";
                    if (jSONObjectOptJSONObject3 != null) {
                        double dOptDouble = jSONObjectOptJSONObject3.optDouble("a", 1.0d);
                        double dOptDouble2 = jSONObjectOptJSONObject3.optDouble("b", 0.0d);
                        double dOptDouble3 = jSONObjectOptJSONObject3.optDouble("c", 0.0d);
                        double dOptDouble4 = jSONObjectOptJSONObject3.optDouble(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, 1.0d);
                        double dOptDouble5 = jSONObjectOptJSONObject3.optDouble("tx", 0.0d);
                        float fOptDouble = (float) jSONObjectOptJSONObject3.optDouble("ty", 0.0d);
                        float[] fArr = new float[9];
                        fArr[i2] = (float) dOptDouble;
                        fArr[1] = (float) dOptDouble3;
                        fArr[2] = (float) dOptDouble5;
                        fArr[3] = (float) dOptDouble2;
                        fArr[4] = (float) dOptDouble4;
                        fArr[5] = fOptDouble;
                        fArr[6] = 0.0f;
                        fArr[7] = 0.0f;
                        fArr[8] = 1.0f;
                        matrix.setValues(fArr);
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("clipPath");
                    if (strOptString == null || strOptString.length() <= 0) {
                        j39Var = j39Var4;
                    } else {
                        ee6 ee6Var = new ee6(strOptString);
                        j39Var = j39Var4;
                        j39Var.d = ee6Var;
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("shapes");
                    if (jSONArrayOptJSONArray2 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        int length2 = jSONArrayOptJSONArray2.length();
                        int i11 = i2;
                        while (i11 < length2) {
                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i11);
                            if (jSONObjectOptJSONObject4 != null) {
                                g39 g39Var2 = new g39();
                                SVGAVideoShapeEntity$Type sVGAVideoShapeEntity$Type = SVGAVideoShapeEntity$Type.shape;
                                g39Var2.a = sVGAVideoShapeEntity$Type;
                                String strOptString2 = jSONObjectOptJSONObject4.optString("type");
                                if (strOptString2 != null) {
                                    if (strOptString2.equalsIgnoreCase("shape")) {
                                        g39Var2.a = sVGAVideoShapeEntity$Type;
                                    } else if (strOptString2.equalsIgnoreCase("rect")) {
                                        g39Var2.a = SVGAVideoShapeEntity$Type.rect;
                                    } else if (strOptString2.equalsIgnoreCase("ellipse")) {
                                        g39Var2.a = SVGAVideoShapeEntity$Type.ellipse;
                                    } else if (strOptString2.equalsIgnoreCase("keep")) {
                                        g39Var2.a = SVGAVideoShapeEntity$Type.keep;
                                    }
                                }
                                HashMap map = new HashMap();
                                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("args");
                                if (jSONObjectOptJSONObject5 != null) {
                                    Iterator<String> itKeys = jSONObjectOptJSONObject5.keys();
                                    itKeys.getClass();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        Object obj = jSONObjectOptJSONObject5.get(next);
                                        if (obj != null) {
                                            map.put(next, obj);
                                        }
                                    }
                                    g39Var2.b = map;
                                }
                                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("styles");
                                if (jSONObjectOptJSONObject6 != null) {
                                    e39 e39Var = new e39();
                                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject6.optJSONArray("fill");
                                    if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() != i10) {
                                        i5 = length2;
                                    } else {
                                        float fB = g39.b(jSONArrayOptJSONArray3);
                                        int i12 = i8;
                                        i5 = length2;
                                        double d = fB;
                                        e39Var.a = Color.argb((int) (((double) (jSONArrayOptJSONArray3.optDouble(i12) <= 1.0d ? 255.0f : 1.0f)) * jSONArrayOptJSONArray3.optDouble(i12)), (int) (jSONArrayOptJSONArray3.optDouble(i2) * d), (int) (jSONArrayOptJSONArray3.optDouble(i9) * d), (int) (jSONArrayOptJSONArray3.optDouble(i7) * d));
                                    }
                                    JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject6.optJSONArray("stroke");
                                    if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() != 4) {
                                        i4 = i5;
                                    } else {
                                        double dB = g39.b(jSONArrayOptJSONArray4);
                                        i4 = i5;
                                        e39Var.b = Color.argb((int) (((double) (jSONArrayOptJSONArray4.optDouble(3) <= 1.0d ? 255.0f : 1.0f)) * jSONArrayOptJSONArray4.optDouble(3)), (int) (jSONArrayOptJSONArray4.optDouble(0) * dB), (int) (jSONArrayOptJSONArray4.optDouble(1) * dB), (int) (jSONArrayOptJSONArray4.optDouble(2) * dB));
                                    }
                                    JSONArray jSONArray2 = jSONArrayOptJSONArray2;
                                    e39Var.c = (float) jSONObjectOptJSONObject6.optDouble("strokeWidth", 0.0d);
                                    String strOptString3 = jSONObjectOptJSONObject6.optString("lineCap", "butt");
                                    strOptString3.getClass();
                                    e39Var.d = strOptString3;
                                    String strOptString4 = jSONObjectOptJSONObject6.optString("lineJoin", "miter");
                                    strOptString4.getClass();
                                    e39Var.e = strOptString4;
                                    e39Var.f = jSONObjectOptJSONObject6.optInt("miterLimit", 0);
                                    JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject6.optJSONArray("lineDash");
                                    if (jSONArrayOptJSONArray5 != null) {
                                        e39Var.g = new float[jSONArrayOptJSONArray5.length()];
                                        int length3 = jSONArrayOptJSONArray5.length();
                                        int i13 = 0;
                                        while (i13 < length3) {
                                            e39Var.g[i13] = (float) jSONArrayOptJSONArray5.optDouble(i13, 0.0d);
                                            i13++;
                                            j39Var = j39Var;
                                            jSONArray2 = jSONArray2;
                                        }
                                    }
                                    jSONArray = jSONArray2;
                                    j39Var3 = j39Var;
                                    g39Var2.c = e39Var;
                                } else {
                                    j39Var3 = j39Var;
                                    jSONArray = jSONArrayOptJSONArray2;
                                    i4 = length2;
                                    i11 = i11;
                                }
                                str2 = str2;
                                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject(str2);
                                if (jSONObjectOptJSONObject7 != null) {
                                    Matrix matrix2 = new Matrix();
                                    String str4 = str3;
                                    str = str4;
                                    i3 = 0;
                                    i9 = 1;
                                    i7 = 2;
                                    i8 = 3;
                                    i10 = 4;
                                    matrix2.setValues(new float[]{(float) jSONObjectOptJSONObject7.optDouble(str4, 1.0d), (float) jSONObjectOptJSONObject7.optDouble("c", 0.0d), (float) jSONObjectOptJSONObject7.optDouble("tx", 0.0d), (float) jSONObjectOptJSONObject7.optDouble("b", 0.0d), (float) jSONObjectOptJSONObject7.optDouble(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, 1.0d), (float) jSONObjectOptJSONObject7.optDouble("ty", 0.0d), 0.0f, 0.0f, 1.0f});
                                    g39Var = g39Var2;
                                    g39Var.d = matrix2;
                                } else {
                                    g39Var = g39Var2;
                                    str = str3;
                                    i3 = 0;
                                    i7 = 2;
                                    i8 = 3;
                                    i9 = 1;
                                    i10 = 4;
                                }
                                arrayList2 = arrayList4;
                                arrayList2.add(g39Var);
                            } else {
                                i3 = i2;
                                j39Var3 = j39Var;
                                jSONArray = jSONArrayOptJSONArray2;
                                arrayList2 = arrayList4;
                                i4 = length2;
                                i11 = i11;
                                str = str3;
                            }
                            i11++;
                            arrayList4 = arrayList2;
                            i2 = i3;
                            length2 = i4;
                            str3 = str;
                            j39Var = j39Var3;
                            jSONArrayOptJSONArray2 = jSONArray;
                        }
                        j39Var2 = j39Var;
                        j39Var2.e = CollectionsKt.q0(arrayList4);
                    } else {
                        j39Var2 = j39Var;
                    }
                    if (!j39Var2.e.isEmpty() && ((g39) CollectionsKt.P(j39Var2.e)).a == SVGAVideoShapeEntity$Type.keep && arrayList3.size() > 0) {
                        List list = ((j39) CollectionsKt.V(arrayList3)).e;
                        list.getClass();
                        j39Var2.e = list;
                    }
                    arrayList = arrayList3;
                    arrayList.add(j39Var2);
                } else {
                    arrayList = arrayList3;
                    length = length;
                    i6 = i6;
                }
                i6++;
                arrayList3 = arrayList;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                length = length;
            }
        }
        this.c = CollectionsKt.q0(arrayList3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public i39(SpriteEntity spriteEntity) {
        ?? arrayList;
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        this.a = spriteEntity.imageKey;
        this.b = spriteEntity.matteKey;
        List<FrameEntity> list = spriteEntity.frames;
        if (list != null) {
            List<FrameEntity> list2 = list;
            int i6 = 10;
            arrayList = new ArrayList(dd1.o(list2, 10));
            Iterator it = list2.iterator();
            j39 j39Var = null;
            while (it.hasNext()) {
                FrameEntity frameEntity = (FrameEntity) it.next();
                frameEntity.getClass();
                j39 j39Var2 = new j39();
                j39Var2.b = new z29(0.0d, 0.0d);
                Matrix matrix = new Matrix();
                j39Var2.c = matrix;
                j39Var2.e = EmptyList.INSTANCE;
                Float f = frameEntity.alpha;
                j39Var2.a = f != null ? f.floatValue() : 0.0f;
                Layout layout = frameEntity.layout;
                if (layout != null) {
                    Float f2 = layout.width;
                    double dFloatValue = f2 != null ? f2.floatValue() : 0.0f;
                    Float f3 = layout.height;
                    j39Var2.b = new z29(dFloatValue, f3 != null ? f3.floatValue() : 0.0f);
                }
                Transform transform = frameEntity.transform;
                if (transform != null) {
                    Float f4 = transform.a;
                    float fFloatValue = f4 != null ? f4.floatValue() : 1.0f;
                    c = 5;
                    Float f5 = transform.b;
                    float fFloatValue2 = f5 != null ? f5.floatValue() : 0.0f;
                    i2 = 4;
                    Float f6 = transform.c;
                    float fFloatValue3 = f6 != null ? f6.floatValue() : 0.0f;
                    i3 = 3;
                    Float f7 = transform.d;
                    float fFloatValue4 = f7 != null ? f7.floatValue() : 1.0f;
                    i4 = 2;
                    Float f8 = transform.tx;
                    float fFloatValue5 = f8 != null ? f8.floatValue() : 0.0f;
                    Float f9 = transform.ty;
                    i5 = 1;
                    matrix.setValues(new float[]{fFloatValue, fFloatValue3, fFloatValue5, fFloatValue2, fFloatValue4, f9 != null ? f9.floatValue() : 0.0f, 0.0f, 0.0f, 1.0f});
                } else {
                    c = 5;
                    i2 = 4;
                    i3 = 3;
                    i4 = 2;
                    i5 = 1;
                }
                String str2 = frameEntity.clipPath;
                if (str2 != null) {
                    str2 = str2.length() <= 0 ? null : str2;
                    if (str2 != null) {
                        j39Var2.d = new ee6(str2);
                    }
                }
                List<ShapeEntity> list3 = frameEntity.shapes;
                list3.getClass();
                List<ShapeEntity> list4 = list3;
                ArrayList arrayList2 = new ArrayList(dd1.o(list4, i6));
                for (ShapeEntity shapeEntity : list4) {
                    shapeEntity.getClass();
                    g39 g39Var = new g39();
                    SVGAVideoShapeEntity$Type sVGAVideoShapeEntity$Type = SVGAVideoShapeEntity$Type.shape;
                    g39Var.a = sVGAVideoShapeEntity$Type;
                    ShapeEntity.ShapeType shapeType = shapeEntity.type;
                    if (shapeType != null) {
                        int i7 = f39.$EnumSwitchMapping$0[shapeType.ordinal()];
                        if (i7 != i5) {
                            if (i7 == i4) {
                                sVGAVideoShapeEntity$Type = SVGAVideoShapeEntity$Type.rect;
                            } else if (i7 != i3) {
                                if (i7 != i2) {
                                    l2c.g();
                                    throw null;
                                }
                                sVGAVideoShapeEntity$Type = SVGAVideoShapeEntity$Type.keep;
                            } else {
                                sVGAVideoShapeEntity$Type = SVGAVideoShapeEntity$Type.ellipse;
                            }
                        }
                        g39Var.a = sVGAVideoShapeEntity$Type;
                    }
                    Float fValueOf = Float.valueOf(0.0f);
                    HashMap map = new HashMap();
                    ShapeEntity.ShapeArgs shapeArgs = shapeEntity.shape;
                    if (shapeArgs != null && (str = shapeArgs.d) != null) {
                        map.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, str);
                    }
                    ShapeEntity.EllipseArgs ellipseArgs = shapeEntity.ellipse;
                    if (ellipseArgs != null) {
                        Float f10 = ellipseArgs.x;
                        map.put("x", f10 == null ? fValueOf : f10);
                        Float f11 = ellipseArgs.y;
                        map.put("y", f11 == null ? fValueOf : f11);
                        Float f12 = ellipseArgs.radiusX;
                        map.put("radiusX", f12 == null ? fValueOf : f12);
                        Float f13 = ellipseArgs.radiusY;
                        map.put("radiusY", f13 == null ? fValueOf : f13);
                    }
                    ShapeEntity.RectArgs rectArgs = shapeEntity.rect;
                    if (rectArgs != null) {
                        Float f14 = rectArgs.x;
                        map.put("x", f14 == null ? fValueOf : f14);
                        Float f15 = rectArgs.y;
                        map.put("y", f15 == null ? fValueOf : f15);
                        Float f16 = rectArgs.width;
                        map.put(TJAdUnitConstants.String.WIDTH, f16 == null ? fValueOf : f16);
                        Float f17 = rectArgs.height;
                        map.put(TJAdUnitConstants.String.HEIGHT, f17 == null ? fValueOf : f17);
                        Float f18 = rectArgs.cornerRadius;
                        map.put("cornerRadius", f18 != null ? f18 : fValueOf);
                    }
                    g39Var.b = map;
                    ShapeEntity.ShapeStyle shapeStyle = shapeEntity.styles;
                    if (shapeStyle != null) {
                        e39 e39Var = new e39();
                        ShapeEntity.ShapeStyle.RGBAColor rGBAColor = shapeStyle.fill;
                        if (rGBAColor != null) {
                            float fA = g39.a(rGBAColor);
                            float f19 = rGBAColor.a.floatValue() <= 1.0f ? 255.0f : 1.0f;
                            Float f20 = rGBAColor.a;
                            int iFloatValue = (int) ((f20 != null ? f20.floatValue() : 0.0f) * f19);
                            Float f21 = rGBAColor.r;
                            int iFloatValue2 = (int) ((f21 != null ? f21.floatValue() : 0.0f) * fA);
                            Float f22 = rGBAColor.g;
                            int iFloatValue3 = (int) ((f22 != null ? f22.floatValue() : 0.0f) * fA);
                            Float f23 = rGBAColor.b;
                            e39Var.a = Color.argb(iFloatValue, iFloatValue2, iFloatValue3, (int) ((f23 != null ? f23.floatValue() : 0.0f) * fA));
                        }
                        ShapeEntity.ShapeStyle.RGBAColor rGBAColor2 = shapeStyle.stroke;
                        if (rGBAColor2 != null) {
                            float fA2 = g39.a(rGBAColor2);
                            float f24 = rGBAColor2.a.floatValue() <= 1.0f ? 255.0f : 1.0f;
                            Float f25 = rGBAColor2.a;
                            int iFloatValue4 = (int) ((f25 != null ? f25.floatValue() : 0.0f) * f24);
                            Float f26 = rGBAColor2.r;
                            int iFloatValue5 = (int) ((f26 != null ? f26.floatValue() : 0.0f) * fA2);
                            Float f27 = rGBAColor2.g;
                            int iFloatValue6 = (int) ((f27 != null ? f27.floatValue() : 0.0f) * fA2);
                            Float f28 = rGBAColor2.b;
                            e39Var.b = Color.argb(iFloatValue4, iFloatValue5, iFloatValue6, (int) ((f28 != null ? f28.floatValue() : 0.0f) * fA2));
                        }
                        Float f29 = shapeStyle.strokeWidth;
                        e39Var.c = f29 != null ? f29.floatValue() : 0.0f;
                        ShapeEntity.ShapeStyle.LineCap lineCap = shapeStyle.lineCap;
                        if (lineCap != null) {
                            int i8 = f39.$EnumSwitchMapping$1[lineCap.ordinal()];
                            if (i8 == 1) {
                                e39Var.d = "butt";
                            } else if (i8 == 2) {
                                e39Var.d = "round";
                            } else if (i8 == 3) {
                                e39Var.d = "square";
                            }
                        }
                        ShapeEntity.ShapeStyle.LineJoin lineJoin = shapeStyle.lineJoin;
                        if (lineJoin != null) {
                            int i9 = f39.$EnumSwitchMapping$2[lineJoin.ordinal()];
                            if (i9 == 1) {
                                e39Var.e = "bevel";
                            } else if (i9 == 2) {
                                e39Var.e = "miter";
                            } else if (i9 == 3) {
                                e39Var.e = "round";
                            }
                        }
                        Float f30 = shapeStyle.miterLimit;
                        e39Var.f = (int) (f30 != null ? f30.floatValue() : 0.0f);
                        e39Var.g = new float[3];
                        Float f31 = shapeStyle.lineDashI;
                        if (f31 != null) {
                            e39Var.g[0] = f31.floatValue();
                        }
                        Float f32 = shapeStyle.lineDashII;
                        if (f32 != null) {
                            e39Var.g[1] = f32.floatValue();
                        }
                        Float f33 = shapeStyle.lineDashIII;
                        if (f33 != null) {
                            e39Var.g[2] = f33.floatValue();
                        }
                        g39Var.c = e39Var;
                    }
                    Transform transform2 = shapeEntity.transform;
                    if (transform2 != null) {
                        Matrix matrix2 = new Matrix();
                        Float f34 = transform2.a;
                        float fFloatValue6 = f34 != null ? f34.floatValue() : 1.0f;
                        Float f35 = transform2.b;
                        float fFloatValue7 = f35 != null ? f35.floatValue() : 0.0f;
                        Float f36 = transform2.c;
                        float fFloatValue8 = f36 != null ? f36.floatValue() : 0.0f;
                        Float f37 = transform2.d;
                        float fFloatValue9 = f37 != null ? f37.floatValue() : 1.0f;
                        Float f38 = transform2.tx;
                        float fFloatValue10 = f38 != null ? f38.floatValue() : 0.0f;
                        Float f39 = transform2.ty;
                        float fFloatValue11 = f39 != null ? f39.floatValue() : 0.0f;
                        float[] fArr = new float[9];
                        fArr[0] = fFloatValue6;
                        i5 = 1;
                        fArr[1] = fFloatValue8;
                        i4 = 2;
                        fArr[2] = fFloatValue10;
                        i3 = 3;
                        fArr[3] = fFloatValue7;
                        i2 = 4;
                        fArr[4] = fFloatValue9;
                        fArr[c] = fFloatValue11;
                        fArr[6] = 0.0f;
                        fArr[7] = 0.0f;
                        fArr[8] = 1.0f;
                        matrix2.setValues(fArr);
                        g39Var.d = matrix2;
                    } else {
                        i2 = 4;
                        i3 = 3;
                        i4 = 2;
                        i5 = 1;
                    }
                    arrayList2.add(g39Var);
                    it = it;
                }
                Iterator it2 = it;
                j39Var2.e = arrayList2;
                if (!arrayList2.isEmpty() && ((g39) CollectionsKt.P(j39Var2.e)).a == SVGAVideoShapeEntity$Type.keep && j39Var != null) {
                    List list5 = j39Var.e;
                    list5.getClass();
                    j39Var2.e = list5;
                }
                arrayList.add(j39Var2);
                j39Var = j39Var2;
                it = it2;
                i6 = 10;
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        this.c = arrayList;
    }
}
