package defpackage;

import android.R;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.platform.i;
import androidx.versionedparcelable.ParcelImpl;
import androidx.work.impl.WorkDatabase;
import com.facebook.hermes.intl.a;
import com.facebook.internal.p0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import com.facebook.share.internal.CameraEffectFeature;
import com.facebook.share.internal.ShareDialogFeature;
import com.facebook.share.internal.ShareStoryFeature;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.manager.l;
import io.bidmachine.media3.common.util.GlUtil$GlException;
import io.bidmachine.rendering.model.SideType;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yk7 {
    public static final int[] a = new int[0];
    public static final Object[] b = new Object[0];
    public static final int[] c = {R.attr.theme, com.newleaf.app.android.victor.R.attr.theme};
    public static final int[] d = {com.newleaf.app.android.victor.R.attr.materialThemeOverlay};
    public static final Object e = new Object();
    public static String f = null;
    public static boolean g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f4640h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Application f4641i = null;
    public static String j = null;
    public static String k = null;
    public static JSONObject l = null;
    public static String m = "CN";
    public static JSONObject n = null;
    public static String o = null;
    public static boolean p = true;

    public static boolean A() {
        return !m.equalsIgnoreCase("CN");
    }

    public static String B(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i2 = 0;
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e2);
                    StringBuilder sbO = js1.o("<", str2, " threw ");
                    sbO.append(e2.getClass().getName());
                    sbO.append(">");
                    string = sbO.toString();
                }
            }
            objArr[i3] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i4 = 0;
        while (i2 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i4)) != -1) {
            sb.append((CharSequence) strValueOf, i4, iIndexOf);
            sb.append(objArr[i2]);
            i4 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) strValueOf, i4, strValueOf.length());
        if (i2 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void C(Context context, s2a s2aVar) {
        context.getClass();
        s2aVar.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i2 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i3 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            s2aVar.v();
            try {
                s2aVar.p0(new Object[]{"next_job_scheduler_id", Integer.valueOf(i2)});
                s2aVar.p0(new Object[]{"next_alarm_manager_id", Integer.valueOf(i3)});
                sharedPreferences.edit().clear().apply();
                s2aVar.c0();
            } finally {
                s2aVar.f0();
            }
        }
    }

    public static void D(String str) {
        if (str == null) {
            zg0.p("MIME type may not be null");
        } else if (d12.F(str)) {
            zg0.p("MIME type may not be blank");
        }
    }

    public static void E(String str, String str2) {
        if (str == null) {
            zg0.p(str2.concat(" may not be null"));
        } else {
            if (str.length() != 0) {
                return;
            }
            zg0.p(str2.concat(" may not be empty"));
        }
    }

    public static void F(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        zg0.p(str.concat(" may not be negative"));
    }

    public static void G(Object obj, String str) {
        if (obj != null) {
            return;
        }
        zg0.p(str.concat(" may not be null"));
    }

    public static final void H(ReactApplicationContext reactApplicationContext, int i2, String str, WritableMap writableMap, byte[] bArr) {
        bArr.getClass();
        if (d12.c.enableNetworkEventReporting()) {
            String strEncodeToString = Base64.encodeToString(bArr, 2);
            strEncodeToString.getClass();
            InspectorNetworkReporter.maybeStoreResponseBody(str, strEncodeToString, true);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i2);
            writableArrayCreateArray.pushMap(writableMap);
            Unit unit = Unit.a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static final void I(ReactApplicationContext reactApplicationContext, int i2, String str, String str2, String str3) {
        str3.getClass();
        if (d12.c.enableNetworkEventReporting()) {
            InspectorNetworkReporter.maybeStoreResponseBody(str, str2 == null ? "" : str2, str3.equals("base64"));
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i2);
            readableArrayBuilder.add(str2);
            Unit unit = Unit.a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static final void L(ReactApplicationContext reactApplicationContext, int i2, String str, String str2, long j2, long j3) {
        str.getClass();
        if (d12.c.enableNetworkEventReporting()) {
            InspectorNetworkReporter.reportDataReceived(str, str2);
            InspectorNetworkReporter.maybeStoreResponseBodyIncremental(str, str2);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i2);
            readableArrayBuilder.add(str2);
            readableArrayBuilder.add((int) j2);
            readableArrayBuilder.add((int) j3);
            Unit unit = Unit.a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkIncrementalData", writableArrayCreateArray);
        }
    }

    public static final void M(ReactApplicationContext reactApplicationContext, int i2, String str, String str2, Throwable th) {
        str.getClass();
        if (d12.c.enableNetworkEventReporting()) {
            InspectorNetworkReporter.reportRequestFailed(str, false);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i2);
            readableArrayBuilder.add(str2);
            if (Intrinsics.b(th != null ? th.getClass() : null, SocketTimeoutException.class)) {
                readableArrayBuilder.add(true);
            }
            Unit unit = Unit.a;
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void N(ReactApplicationContext reactApplicationContext, int i2, String str, long j2) {
        if (d12.c.enableNetworkEventReporting()) {
            InspectorNetworkReporter.reportResponseEnd(str, j2);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i2);
            readableArrayBuilder.addNull();
            Unit unit = Unit.a;
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void O(ReactApplicationContext reactApplicationContext, int i2, String str, String str2, int i3, Map map, long j2) {
        int i4;
        str.getClass();
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (d12.c.enableNetworkEventReporting()) {
            i4 = i3;
            InspectorNetworkReporter.reportResponseStart(str, str2 == null ? "" : str2, i4, map, j2);
        } else {
            i4 = i3;
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i2);
            writableArrayCreateArray.pushInt(i4);
            writableArrayCreateArray.pushMap(Arguments.fromBundle(bundle));
            writableArrayCreateArray.pushString(str2);
            Unit unit = Unit.a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final bm6 P(bm6 bm6Var, wi7 wi7Var) {
        bm6Var.getClass();
        wi7Var.getClass();
        return bm6Var.w(new j(wi7Var, i.a));
    }

    public static final bm6 Q(bm6 bm6Var, float f2) {
        bm6Var.getClass();
        return bm6Var.w(new androidx.compose.foundation.layout.i(f2, f2, f2, f2, i.a));
    }

    public static JSONObject R(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[16384];
            fileInputStream.read(bArr);
            return new JSONObject(new String(bArr, C.UTF8_NAME));
        } catch (IOException | JSONException e2) {
            Log.e("Utils", "readJsonObject: " + e2.getMessage() + "\n" + e2.toString());
            return null;
        }
    }

    public static HashMap S(List list, HashMap map, List list2) {
        j72 j72VarJ;
        Object obj;
        Object obj2;
        String str;
        HashMap map2 = new HashMap();
        if (((String) f94.a(map, "localeMatcher")).equals("lookup")) {
            String[] strArr = (String[]) list.toArray(new String[list.size()]);
            String[] strArrZ = iw6.z();
            j72VarJ = new j72(27);
            int length = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    j72VarJ.b = new xx5(ULocale.getDefault(ULocale.Category.FORMAT));
                    break;
                }
                xx5 xx5VarL = jx6.l(strArr[i2]);
                xx5VarL.a();
                ULocale.Builder builder = new ULocale.Builder();
                builder.setLocale(xx5VarL.a);
                builder.clearExtensions();
                String strA = iw6.a(builder.build().toLanguageTag(), strArrZ);
                if (!strA.isEmpty()) {
                    j72VarJ.b = jx6.l(strA);
                    j72VarJ.c = xx5VarL.b();
                    break;
                }
                i2++;
            }
        } else {
            j72VarJ = iw6.j((String[]) list.toArray(new String[list.size()]));
        }
        HashSet<String> hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            kh5 kh5Var = f94.f;
            if (((HashMap) j72VarJ.c).isEmpty() || !((HashMap) j72VarJ.c).containsKey(str2)) {
                obj = kh5Var;
            } else {
                String str3 = (String) ((HashMap) j72VarJ.c).get(str2);
                if (str3.isEmpty()) {
                    str = str3;
                    str = "true";
                }
                str = str3;
                hashSet.add(str2);
                obj = str;
            }
            Object obj3 = obj;
            if (map.containsKey(str2)) {
                Object objA = f94.a(map, str2);
                if ((objA instanceof String) && ((String) objA).isEmpty()) {
                    obj2 = objA;
                    obj2 = objA;
                    obj2 = Boolean.TRUE;
                }
                obj2 = objA;
                obj2 = objA;
                obj2 = objA;
                obj3 = obj;
                if (!(obj2 instanceof lh5) && !obj2.equals(obj)) {
                    obj3 = obj;
                    hashSet.remove(str2);
                    obj3 = obj2;
                }
            }
            obj3 = obj;
            boolean z = obj3 instanceof kh5;
            Object objC = obj3;
            if (!z) {
                objC = a.c(obj3, str2);
            }
            if (!(objC instanceof String) || a.a(str2, (String) objC, (xx5) j72VarJ.b)) {
                map2.put(str2, objC);
            } else {
                map2.put(str2, kh5Var);
            }
        }
        for (String str4 : hashSet) {
            ArrayList arrayList = new ArrayList();
            String str5 = (String) a.c((String) ((HashMap) j72VarJ.c).get(str4), str4);
            if (str5 == null || a.a(str4, str5, (xx5) j72VarJ.b)) {
                arrayList.add(str5);
                ((xx5) j72VarJ.b).c(str4, arrayList);
            }
        }
        map2.put("locale", (xx5) j72VarJ.b);
        return map2;
    }

    public static int T(int i2, int i3) {
        int i4 = i2 + i3;
        if ((i2 ^ i4) >= 0 || (i2 ^ i3) < 0) {
            return i4;
        }
        throw new ArithmeticException(jl5.e(i2, i3, "The calculation caused an overflow: ", " + "));
    }

    public static long U(long j2, long j3) {
        long j4 = j2 + j3;
        if ((j2 ^ j4) >= 0 || (j2 ^ j3) < 0) {
            return j4;
        }
        StringBuilder sbR = ij6.r(j2, "The calculation caused an overflow: ", " + ");
        sbR.append(j3);
        throw new ArithmeticException(sbR.toString());
    }

    public static int V(int i2, int i3) {
        long j2 = ((long) i2) * ((long) i3);
        if (j2 < -2147483648L || j2 > 2147483647L) {
            throw new ArithmeticException(jl5.e(i2, i3, "Multiplication overflows an int: ", " * "));
        }
        return (int) j2;
    }

    public static long W(int i2, long j2) {
        if (i2 == -1) {
            if (j2 != Long.MIN_VALUE) {
                return -j2;
            }
            throw new ArithmeticException("Multiplication overflows a long: " + j2 + " * " + i2);
        }
        if (i2 == 0) {
            return 0L;
        }
        if (i2 == 1) {
            return j2;
        }
        long j3 = i2;
        long j4 = j2 * j3;
        if (j4 / j3 == j2) {
            return j4;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j2 + " * " + i2);
    }

    public static long X(long j2, long j3) {
        if (j3 == 1) {
            return j2;
        }
        if (j2 == 1) {
            return j3;
        }
        if (j2 == 0 || j3 == 0) {
            return 0L;
        }
        long j4 = j2 * j3;
        if (j4 / j3 == j2 && ((j2 != Long.MIN_VALUE || j3 != -1) && (j3 != Long.MIN_VALUE || j2 != -1))) {
            return j4;
        }
        StringBuilder sbR = ij6.r(j2, "Multiplication overflows a long: ", " * ");
        sbR.append(j3);
        throw new ArithmeticException(sbR.toString());
    }

    public static int Y(int i2) {
        if (i2 != Integer.MIN_VALUE) {
            return -i2;
        }
        throw new ArithmeticException("Integer.MIN_VALUE cannot be negated");
    }

    public static long Z(long j2, long j3) {
        long j4 = j2 - j3;
        if ((j2 ^ j4) >= 0 || (j2 ^ j3) >= 0) {
            return j4;
        }
        StringBuilder sbR = ij6.r(j2, "The calculation caused an overflow: ", " - ");
        sbR.append(j3);
        throw new ArithmeticException(sbR.toString());
    }

    public static final long a(float f2, float f3) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f3)) & 4294967295L) | (Float.floatToIntBits(f2) << 32);
        int i2 = a03.c;
        return jFloatToIntBits;
    }

    public static int a0(long j2) {
        if (-2147483648L > j2 || j2 > 2147483647L) {
            throw new ArithmeticException(y02.i(j2, "Value cannot fit in an int: "));
        }
        return (int) j2;
    }

    public static final long b(float f2, float f3) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f3)) & 4294967295L) | (Float.floatToIntBits(f2) << 32);
        int i2 = b03.c;
        return jFloatToIntBits;
    }

    public static void b0(String str) {
        if (str == null || str.equalsIgnoreCase("") || str.equalsIgnoreCase(m)) {
            return;
        }
        if ((!str.equalsIgnoreCase("CN")) == A()) {
            m = str;
        } else {
            m = str;
            com.alibaba.netspeed.network.Log.e();
        }
    }

    public static qk9 c(String str, String str2) {
        SideType sideType;
        if (str2 != null && !StringsKt.V(str2)) {
            if (str != null && !StringsKt.V(str)) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                switch (StringsKt.x0(lowerCase).toString()) {
                    case "bottom":
                        sideType = SideType.Bottom;
                        break;
                    case "top":
                        sideType = SideType.Top;
                        break;
                    case "left":
                        sideType = SideType.Left;
                        break;
                    case "right":
                        sideType = SideType.Right;
                        break;
                    case "centerx":
                        sideType = SideType.CenterX;
                        break;
                    case "centery":
                        sideType = SideType.CenterY;
                        break;
                    default:
                        sideType = null;
                        break;
                }
            } else {
                sideType = null;
            }
            if (sideType != null) {
                return new qk9(sideType, str2);
            }
        }
        return null;
    }

    public static void c0(vn1 vn1Var, View view, float[] fArr) {
        Class<?> cls = view.getClass();
        String str = "set" + vn1Var.b;
        try {
            int i2 = ny1.a[vn1Var.c.ordinal()];
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            boolean z = true;
            switch (i2) {
                case 1:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 3:
                    Method method = cls.getMethod(str, Drawable.class);
                    int iN = (n((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (n((int) (fArr[3] * 255.0f)) << 24) | (n((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | n((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iN);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((n((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (n((int) (fArr[3] * 255.0f)) << 24) | (n((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | n((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + vn1Var.b);
                case 6:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    if (fArr[0] <= 0.5f) {
                        z = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z));
                    return;
                case 7:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e2) {
            StringBuilder sbO = js1.o("cannot access method ", str, " on View \"");
            sbO.append(bxb.C(view));
            sbO.append("\"");
            Log.e("CustomSupport", sbO.toString());
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            StringBuilder sbO2 = js1.o("no method ", str, " on View \"");
            sbO2.append(bxb.C(view));
            sbO2.append("\"");
            Log.e("CustomSupport", sbO2.toString());
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    public static final void d(gr9 gr9Var) {
        int i2 = gr9Var.d;
        int[] iArr = gr9Var.b;
        Object[] objArr = gr9Var.c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != e) {
                if (i4 != i3) {
                    iArr[i3] = iArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        gr9Var.a = false;
        gr9Var.d = i3;
    }

    public static final void d0(TextView textView, int i2, String str, int i3) {
        if (textView != null) {
            String str2 = "-";
            if (i2 != 1 && i3 != 1) {
                str2 = Marker.ANY_NON_NULL_MARKER;
            }
            textView.setText(i2 == 1 ? js1.i(str2, "$", str) : do3.i(str2, str));
        }
    }

    public static final int e(WorkDatabase workDatabase, String str) {
        Long lZ = ((py5) workDatabase.preferenceDao()).z(str);
        int iLongValue = lZ != null ? (int) lZ.longValue() : 0;
        ((py5) workDatabase.preferenceDao()).C(new p48(str, Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
        return iLongValue;
    }

    public static final void e0(TextView textView, String str, boolean z) {
        if (textView != null) {
            String str2 = "";
            if (str != null) {
                try {
                    String string = new JSONObject(str).getString(z ? "book_title" : "chapter_name");
                    string.getClass();
                    str2 = string;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            textView.setText(str2);
        }
    }

    public static String f(Context context, String str) {
        if (!StringsKt.V(str)) {
            l lVar = xxa.a;
            if (lVar.Y()) {
                String string = Uri.parse(str).buildUpon().appendQueryParameter("bottomNavigationInset", String.valueOf(m96.c(context.getResources().getDimensionPixelSize(lVar.Y() ? com.newleaf.app.android.victor.R.dimen.main_bottom_navigation_floating_occupied_height : com.newleaf.app.android.victor.R.dimen.main_bottom_navigation_height) / context.getResources().getDisplayMetrics().density))).build().toString();
                string.getClass();
                return string;
            }
        }
        return str;
    }

    public static void f0(Map map) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                jSONObject.put(str, map.get(str));
            }
            l = jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static final pj5 g(Decoder decoder) {
        decoder.getClass();
        pj5 pj5Var = decoder instanceof pj5 ? (pj5) decoder : null;
        if (pj5Var != null) {
            return pj5Var;
        }
        x7c.j(wq8.a(decoder.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    public static void g0(PopupWindow popupWindow) {
        x38.d(popupWindow, 2);
    }

    public static final uj5 h(Encoder encoder) {
        encoder.getClass();
        uj5 uj5Var = encoder instanceof uj5 ? (uj5) encoder : null;
        if (uj5Var != null) {
            return uj5Var;
        }
        x7c.j(wq8.a(encoder.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
        return null;
    }

    public static void h0(String str, JSONObject jSONObject) {
        try {
            String string = jSONObject.toString();
            File file = new File(str);
            if (!file.exists()) {
                new File(file.getParent()).mkdirs();
                file.createNewFile();
            }
            file.setWritable(true);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(string.getBytes(Charset.forName(C.UTF8_NAME)));
            fileOutputStream.close();
        } catch (IOException e2) {
            Log.e("Utils", "storeJsonObject: " + e2.getMessage() + "\n" + e2.toString());
        }
    }

    public static final int i(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static void i0(q22 q22Var, int i2, int i3, int i4) {
        if (i2 < i3 || i2 > i4) {
            throw new IllegalFieldValueException(q22Var.getType(), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
    }

    public static void j(int i2, int i3) throws GlUtil$GlException {
        GLES20.glBindTexture(i2, i3);
        l();
        GLES20.glTexParameteri(i2, 10240, 9729);
        l();
        GLES20.glTexParameteri(i2, 10241, 9729);
        l();
        GLES20.glTexParameteri(i2, 10242, 33071);
        l();
        GLES20.glTexParameteri(i2, 10243, 33071);
        l();
    }

    public static void j0(DateTimeFieldType dateTimeFieldType, int i2, int i3, int i4) {
        if (i2 < i3 || i2 > i4) {
            throw new IllegalFieldValueException(dateTimeFieldType, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
    }

    public static boolean k(Class cls) {
        com.facebook.internal.j jVarV = v(cls);
        return jVarV != null && p0.a(jVarV);
    }

    public static Context k0(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        boolean z = (context instanceof xq1) && ((xq1) context).a == resourceId;
        if (resourceId == 0 || z) {
            return context;
        }
        xq1 xq1Var = new xq1(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, c);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            xq1Var.getTheme().applyStyle(resourceId2, true);
        }
        return xq1Var;
    }

    public static void l() throws GlUtil$GlException {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            z = true;
        }
        if (z) {
            throw new GlUtil$GlException(sb.toString());
        }
    }

    public static void m(String str, boolean z) throws GlUtil$GlException {
        if (!z) {
            throw new GlUtil$GlException(str);
        }
    }

    public static int n(int i2) {
        int i3 = (i2 & (~(i2 >> 31))) - 255;
        return (i3 & (i3 >> 31)) + 255;
    }

    public static void o(String str, String str2) {
        if (str == null) {
            zg0.p(str2.concat(" may not be null"));
            return;
        }
        if (str.length() == 0) {
            zg0.p(str2.concat(" may not be empty"));
            return;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.isWhitespace(str.charAt(i2))) {
                zg0.p(str2.concat(" may not contain blanks"));
                return;
            }
        }
    }

    public static FloatBuffer p(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    public static boolean r(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static Application s() {
        Application application = f4641i;
        if (application != null) {
            return application;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Application application2 = (Application) cls.getMethod("getApplication", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
            f4641i = application2;
            return application2;
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            return null;
        } catch (IllegalArgumentException e4) {
            e4.printStackTrace();
            return null;
        } catch (NoSuchMethodException e5) {
            e5.printStackTrace();
            return null;
        } catch (InvocationTargetException e6) {
            e6.printStackTrace();
            return null;
        }
    }

    public static Context t(hn hnVar) {
        Object objH;
        ArrayList arrayList = hnVar.a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                hn hnVar2 = (hn) it.next();
                if (!(hnVar2 instanceof va8)) {
                    return t(hnVar2);
                }
                va8 va8Var = (va8) hnVar2;
                try {
                    px8 px8Var = Result.Companion;
                    UIManager uIManager = va8Var.f4366i;
                    objH = Result.m806constructorimpl(uIManager != null ? uIManager.resolveView(va8Var.f) : null);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                View view = (View) objH;
                if (view != null) {
                    return view.getContext();
                }
                return null;
            }
        }
        return null;
    }

    public static String u() {
        String string;
        String str = f4640h;
        if (str == null || str.equalsIgnoreCase("")) {
            String strConcat = w().concat("/.deviceId");
            try {
                JSONObject jSONObjectR = R(strConcat);
                if (jSONObjectR == null) {
                    JSONObject jSONObject = new JSONObject();
                    string = UUID.randomUUID().toString().replace("-", "");
                    jSONObject.put("deviceId", string);
                    h0(strConcat, jSONObject);
                } else {
                    string = jSONObjectR.getString("deviceId");
                }
                f4640h = string;
            } catch (JSONException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return f4640h;
    }

    public static com.facebook.internal.j v(Class cls) {
        if (ShareLinkContent.class.isAssignableFrom(cls)) {
            return ShareDialogFeature.SHARE_DIALOG;
        }
        if (SharePhotoContent.class.isAssignableFrom(cls)) {
            return ShareDialogFeature.PHOTOS;
        }
        if (ShareVideoContent.class.isAssignableFrom(cls)) {
            return ShareDialogFeature.VIDEO;
        }
        if (ShareMediaContent.class.isAssignableFrom(cls)) {
            return ShareDialogFeature.MULTIMEDIA;
        }
        if (ShareCameraEffectContent.class.isAssignableFrom(cls)) {
            return CameraEffectFeature.SHARE_CAMERA_EFFECT;
        }
        if (ShareStoryContent.class.isAssignableFrom(cls)) {
            return ShareStoryFeature.SHARE_STORY_ASSET;
        }
        return null;
    }

    public static String w() {
        return s().getApplicationContext().getFilesDir().getPath() + "/.netspeed";
    }

    public static e2b x(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(yk7.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).getVersionedParcel();
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static int y(int i2, int i3, int i4, int i5) {
        int i6 = i2 + i3;
        if (i4 >= i5) {
            zg0.p("MIN > MAX");
            return 0;
        }
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i4;
        if (i8 >= 0) {
            return (i8 % i7) + i4;
        }
        int i9 = (-i8) % i7;
        return i9 == 0 ? i4 : (i7 - i9) + i4;
    }

    public static boolean z(String str) {
        return str == null || str.equalsIgnoreCase("");
    }

    public abstract Bitmap J(Serializable serializable, BitmapFactory.Options options);

    public abstract Rect K();

    public Bitmap q(Serializable serializable) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapJ = J(serializable, options);
        if (!options.inJustDecodeBounds) {
            return bitmapJ;
        }
        Pair pair = new Pair(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        ((Number) pair.component1()).intValue();
        ((Number) pair.component2()).intValue();
        options.inSampleSize = 1;
        options.inJustDecodeBounds = false;
        return J(serializable, options);
    }
}
