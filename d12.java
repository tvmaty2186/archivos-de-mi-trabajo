package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.compose.ui.focus.d;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.facebook.AccessToken;
import com.facebook.g;
import com.facebook.internal.g1;
import com.facebook.j0;
import com.facebook.n0;
import com.facebook.q0;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.google.common.collect.z1;
import com.google.common.io.BaseEncoding$DecodingException;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d12 {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, VttCssStyle.STYLE_HAS_SHADOW_WIDTH};
    public static final Object b = new Object();
    public static final rj8 c = new rj8();
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static Method e;
    public static Method f;
    public static boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static jd7 f2584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Field f2585i;
    public static boolean j;
    public static Class k;
    public static boolean l;
    public static Field m;
    public static boolean n;
    public static Field o;
    public static boolean p;

    public static String A(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            if (xmlPullParser.getAttributeName(i2).equals(str)) {
                return xmlPullParser.getAttributeValue(i2);
            }
        }
        return null;
    }

    public static final File B() {
        File file = new File(j0.a().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final int C(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        AdvUnlockEntity advUnlock = bookChapterEntity.getAdvUnlock();
        if (advUnlock == null || advUnlock.getAdv_chapters() <= 0) {
            return 0;
        }
        if (advUnlock.getAdv_unlimited()) {
            return 2;
        }
        if (advUnlock.getAdv_used_times() < advUnlock.getAdv_limit_times()) {
            return 1;
        }
        return advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times() ? 3 : 0;
    }

    public static final int D(BaseEpisodeEntity baseEpisodeEntity) {
        baseEpisodeEntity.getClass();
        AdvUnlockEntity advUnlock = baseEpisodeEntity.getAdvUnlock();
        if (advUnlock == null || advUnlock.getAdv_chapters() <= 0) {
            return 0;
        }
        if (advUnlock.getAdv_unlimited()) {
            return 2;
        }
        if (advUnlock.getAdv_used_times() < advUnlock.getAdv_limit_times()) {
            return 1;
        }
        return advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times() ? 3 : 0;
    }

    public static final int E(aa9 aa9Var, byte b2, int i2, int i3) {
        if (i2 < 0 || i2 >= aa9Var.b()) {
            gha.i(String.valueOf(i2));
            return 0;
        }
        if (i2 > i3 || i3 > aa9Var.b()) {
            gha.i(String.valueOf(i3));
            return 0;
        }
        int i4 = aa9Var.b;
        byte[] bArr = aa9Var.a;
        while (i2 < i3) {
            if (bArr[i4 + i2] == b2) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static boolean F(CharSequence charSequence) {
        if (charSequence == null) {
            return true;
        }
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (!Character.isWhitespace(charSequence.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean G(d dVar) {
        e eVar;
        dVar.getClass();
        f fVar = dVar.l;
        return fVar != null && (eVar = fVar.e) != null && eVar.t && eVar.q();
    }

    public static final boolean H(aa9 aa9Var) {
        aa9Var.getClass();
        return aa9Var.b() == 0;
    }

    public static boolean I(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static final boolean J(StackTraceElement stackTraceElement) {
        stackTraceElement.getClass();
        String className = stackTraceElement.getClassName();
        className.getClass();
        if (kotlin.text.d.y(className, "com.facebook", false)) {
            return true;
        }
        String className2 = stackTraceElement.getClassName();
        className2.getClass();
        return kotlin.text.d.y(className2, "com.meta", false);
    }

    public static final boolean K(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                stackTraceElement.getClass();
                if (J(stackTraceElement)) {
                    String className = stackTraceElement.getClassName();
                    className.getClass();
                    if (!kotlin.text.d.y(className, "com.facebook.appevents.codeless", false)) {
                        String className2 = stackTraceElement.getClassName();
                        className2.getClass();
                        if (!kotlin.text.d.y(className2, "com.facebook.appevents.suggestedevents", false)) {
                            return true;
                        }
                    }
                    String methodName = stackTraceElement.getMethodName();
                    methodName.getClass();
                    if (kotlin.text.d.y(methodName, "onClick", false)) {
                        continue;
                    } else {
                        String methodName2 = stackTraceElement.getMethodName();
                        methodName2.getClass();
                        if (kotlin.text.d.y(methodName2, "onItemClick", false)) {
                            continue;
                        } else {
                            String methodName3 = stackTraceElement.getMethodName();
                            methodName3.getClass();
                            if (!kotlin.text.d.y(methodName3, "onTouch", false)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean L(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static Object[] M(int i2, Object[] objArr) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i2);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static n3 N(b31 b31Var) {
        int i2;
        int i3;
        int i4 = b31Var.i(16);
        int i5 = b31Var.i(16);
        if (i5 == 65535) {
            i5 = b31Var.i(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i6 = i5 + i2;
        if (i4 == 44097) {
            i6 += 2;
        }
        if (b31Var.i(2) == 3) {
            do {
                b31Var.i(2);
            } while (b31Var.h());
        }
        int i7 = b31Var.i(10);
        if (b31Var.h() && b31Var.i(3) > 0) {
            b31Var.t(2);
        }
        int i8 = b31Var.h() ? 48000 : 44100;
        int i9 = b31Var.i(4);
        int[] iArr = a;
        int i10 = 1;
        if (i8 == 44100 && i9 == 13) {
            i3 = iArr[i9];
        } else if (i8 != 48000 || i9 >= 14) {
            i3 = 0;
        } else {
            int i11 = iArr[i9];
            int i12 = i7 % 5;
            if (i12 == 1) {
                if (i9 != 3 || i9 == 8) {
                    i3 = i11 + 1;
                } else {
                    i3 = i11;
                }
            } else if (i12 != 2) {
                if (i12 == 3) {
                    if (i9 != 3) {
                    }
                    i3 = i11 + 1;
                } else if (i12 == 4 && (i9 == 3 || i9 == 8 || i9 == 11)) {
                    i3 = i11 + 1;
                } else {
                    i3 = i11;
                }
            } else if (i9 == 8 || i9 == 11) {
                i3 = i11 + 1;
            } else {
                i3 = i11;
            }
        }
        return new n3(i8, i6, i3, i10);
    }

    public static du4 O(byte[] bArr) {
        hl7 hl7Var = new hl7(bArr);
        if (hl7Var.c >= 32) {
            hl7Var.A(0);
            if (hl7Var.d() == hl7Var.a() + 4 && hl7Var.d() == 1886614376) {
                int iF = p10.f(hl7Var.d());
                if (iF > 1) {
                    hw6.u0();
                    return null;
                }
                UUID uuid = new UUID(hl7Var.k(), hl7Var.k());
                if (iF == 1) {
                    hl7Var.B(hl7Var.t() * 16);
                }
                int iT = hl7Var.t();
                if (iT == hl7Var.a()) {
                    hl7Var.c(new byte[iT], 0, iT);
                    du4 du4Var = new du4();
                    du4Var.a = uuid;
                    return du4Var;
                }
            }
        }
        return null;
    }

    public static final JSONObject P(String str) {
        File fileB = B();
        if (fileB != null && str != null) {
            try {
                return new JSONObject(g1.I(new FileInputStream(new File(fileB, str))));
            } catch (Exception unused) {
                r(str);
            }
        }
        return null;
    }

    public static final void Q(String str, JSONArray jSONArray, n0 n0Var) {
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, jSONArray.toString());
            JSONObject jSONObjectO = g1.o();
            if (jSONObjectO != null) {
                Iterator<String> itKeys = jSONObjectO.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectO.get(next));
                }
            }
            String str2 = q0.j;
            g.t(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{j0.b()}, 1)), jSONObject, n0Var).d();
        } catch (JSONException unused) {
        }
    }

    public static zs9 R(int i2, Object obj) {
        float f2 = (i2 & 2) != 0 ? 1500.0f : 400.0f;
        if ((i2 & 4) != 0) {
            obj = null;
        }
        return new zs9(obj, f2);
    }

    public static qla S(int i2, b53 b53Var, int i3) {
        if ((i3 & 1) != 0) {
            i2 = 300;
        }
        if ((i3 & 4) != 0) {
            b53Var = qhc.b;
        }
        return new qla(i2, b53Var);
    }

    public static final void T(String str, String str2) {
        File fileB = B();
        if (fileB == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileB, str));
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public static final long a(float f2, boolean z) {
        return ((z ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f2)) << 32);
    }

    public static final es6 b(d dVar) {
        dVar.getClass();
        es6 es6Var = dVar.d;
        int i2 = es6Var.c;
        if (i2 > 0) {
            Object[] objArr = es6Var.a;
            int i3 = 0;
            int i4 = 0;
            while (!((d) objArr[i4]).e.isDeactivated()) {
                i4++;
                if (i4 >= i2) {
                }
            }
            es6 es6Var2 = new es6(new d[16]);
            int i5 = es6Var.c;
            if (i5 > 0) {
                Object[] objArr2 = es6Var.a;
                do {
                    d dVar2 = (d) objArr2[i3];
                    if (dVar2.e.isDeactivated()) {
                        es6Var2.c(es6Var2.c, b(dVar2));
                    } else {
                        es6Var2.b(dVar2);
                    }
                    i3++;
                } while (i3 < i5);
            }
            return es6Var2;
        }
        return es6Var;
    }

    public static void d(String str) {
        LegacyArchitectureLogLevel.WARNING.getClass();
    }

    public static int e(int i2) {
        if (i2 < 8191) {
            return 13;
        }
        if (i2 < 32767) {
            return 15;
        }
        if (i2 < 65535) {
            return 16;
        }
        if (i2 < 262143) {
            return 18;
        }
        zg0.p(ij6.k(i2, "Can't represent a size of ", " in Constraints"));
        return 0;
    }

    public static q0 f(String str, AccessToken accessToken, String str2) {
        String str3;
        if (str == null) {
            return null;
        }
        String str4 = q0.j;
        int i2 = 1;
        q0 q0VarT = g.t(accessToken, String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1)), null, null);
        Bundle bundle = q0VarT.d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("tree", str);
        Context contextA = j0.a();
        try {
            str3 = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0).versionName;
            str3.getClass();
        } catch (PackageManager.NameNotFoundException unused) {
            str3 = "";
        }
        bundle.putString("app_version", str3);
        bundle.putString("platform", "android");
        bundle.putString("request_type", "app_indexing");
        bundle.putString("device_session_id", hc1.a());
        q0VarT.d = bundle;
        q0VarT.j(new sv(i2));
        return q0VarT;
    }

    public static final void g(long j2, long j3, long j4) {
        if (j3 < 0 || j4 > j2) {
            StringBuilder sbR = ij6.r(j3, "startIndex (", ") and endIndex (");
            sbR.append(j4);
            l2c.i(do3.l(sbR, j2, ") are not within the range [0..size(", "))"));
        } else {
            if (j3 <= j4) {
                return;
            }
            zg0.p(js1.j(ij6.r(j3, "startIndex (", ") > endIndex ("), j4, ')'));
        }
    }

    public static void h(int i2, int i3, String str, boolean z) {
        if (!z) {
            throw new ArithmeticException(js1.k(v10.l(i2, "overflow: ", str, "(", ", "), ")", i3));
        }
    }

    public static void i(boolean z, String str, long j2, long j3) {
        if (z) {
            return;
        }
        StringBuilder sb = new StringBuilder("overflow: ");
        sb.append(str);
        sb.append("(");
        sb.append(j2);
        throw new ArithmeticException(do3.l(sb, j3, ", ", ")"));
    }

    public static void j(long j2, String str) {
        if (j2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j2 + ") must be >= 0");
    }

    public static final void k(long j2, long j3) {
        if (0 > j2 || j2 < j3 || j3 < 0) {
            zg0.p(jl5.g(j2, "))", ij6.r(j3, "offset (0) and byteCount (", ") are not within the range [0..size(")));
        }
    }

    public static void l(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static Object[] m(int i2, int i3, Object[] objArr, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i2, i3, objArr2.getClass());
    }

    public static final jd7 n(Context context) {
        context.getClass();
        id7 id7Var = new id7();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        id7Var.a(0L, timeUnit);
        id7Var.d(0L, timeUnit);
        id7Var.f(0L, timeUnit);
        id7Var.j = new lh8();
        id7Var.k = new kx0(new File(context.getCacheDir(), "http-cache"), 10485760L);
        return new jd7(id7Var);
    }

    public static long o(int i2, int i3, int i4, int i5) {
        int i6 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iE = e(i6);
        int i7 = i3 == Integer.MAX_VALUE ? i2 : i3;
        int iE2 = e(i7);
        long j2 = 0;
        if (iE + iE2 > 31) {
            zg0.p(ij6.j(i7, i6, "Can't represent a width of ", " and height of ", " in Constraints"));
            return 0L;
        }
        if (iE2 == 13) {
            j2 = 3;
        } else if (iE2 == 18) {
            j2 = 1;
        } else if (iE2 == 15) {
            j2 = 2;
        } else if (iE2 != 16) {
            j2b.h("Should only have the provided constants.");
            return 0L;
        }
        int i8 = i3 == Integer.MAX_VALUE ? 0 : i3 + 1;
        int i9 = i5 != Integer.MAX_VALUE ? i5 + 1 : 0;
        int i10 = po1.b[(int) j2];
        return (((long) i8) << 33) | (((long) i2) << 2) | j2 | (((long) i4) << i10) | (((long) i9) << (i10 + 31));
    }

    public static byte[] q(String str) {
        if (str == null) {
            return null;
        }
        try {
            return ce0.c.a(str);
        } catch (IllegalArgumentException e2) {
            if (e2.getCause() instanceof BaseEncoding$DecodingException) {
                return ce0.d.a(str.trim());
            }
            throw e2;
        }
    }

    public static final void r(String str) {
        File fileB = B();
        if (fileB == null || str == null) {
            return;
        }
        new File(fileB, str).delete();
    }

    public static void s(Canvas canvas, boolean z) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            if (z) {
                g01.b(canvas);
                return;
            } else {
                g01.a(canvas);
                return;
            }
        }
        if (i2 == 28) {
            j2b.h("This method doesn't work on Pie!");
            return;
        }
        if (!g) {
            try {
                Method declaredMethod = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                e = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                f = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            g = true;
        }
        if (z) {
            try {
                Method method2 = e;
                if (method2 != null) {
                    method2.invoke(canvas, null);
                }
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e2) {
                kd4.k(e2.getCause());
                return;
            }
        }
        if (z || (method = f) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static String t(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        be0 be0Var = ce0.d;
        if (be0Var.b != null) {
            be0Var = new be0(be0Var.a, (Character) null);
        }
        int length = bArr.length;
        xz8.q(0, length, bArr.length);
        zd0 zd0Var = be0Var.a;
        int i2 = zd0Var.e;
        int i3 = zd0Var.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(sa2.q(length, i3) * i2);
        try {
            be0Var.d(sb, bArr, length);
            return sb.toString();
        } catch (IOException e2) {
            zg0.o(e2);
            return null;
        }
    }

    public static final d u(d dVar) {
        dVar.getClass();
        switch (iu3.$EnumSwitchMapping$1[dVar.e.ordinal()]) {
            case 1:
            case 2:
                return dVar;
            case 3:
            case 4:
                d dVar2 = dVar.f;
                if (dVar2 != null) {
                    return u(dVar2);
                }
                return null;
            default:
                l2c.g();
            case 5:
            case 6:
                return null;
        }
    }

    public static final d v(d dVar) {
        dVar.getClass();
        d dVar2 = dVar.c;
        if (dVar2 == null) {
            return null;
        }
        switch (iu3.$EnumSwitchMapping$1[dVar.e.ordinal()]) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
                return v(dVar2);
            case 3:
                return dVar;
            default:
                l2c.g();
                return null;
        }
    }

    public static long w(int i2, int i3) {
        if (i2 >= 0 && i3 >= 0) {
            return o(i2, i2, i3, i3);
        }
        gha.i(ij6.j(i2, i3, "width(", ") and height(", ") must be >= 0"));
        return 0L;
    }

    public static void x(Resources resources) {
        Object obj;
        Object obj2;
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        if (!p) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                o = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e2);
            }
            p = true;
        }
        Field field = o;
        if (field == null) {
            return;
        }
        LongSparseArray longSparseArray = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e3) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e3);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!j) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f2585i = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e4) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e4);
            }
            j = true;
        }
        Field field2 = f2585i;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e5) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e5);
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 != null) {
            if (!l) {
                try {
                    k = Class.forName("android.content.res.ThemedResourceCache");
                } catch (ClassNotFoundException e6) {
                    Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e6);
                }
                l = true;
            }
            Class cls = k;
            if (cls == null) {
                return;
            }
            if (!n) {
                try {
                    Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                    m = declaredField3;
                    declaredField3.setAccessible(true);
                } catch (NoSuchFieldException e7) {
                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e7);
                }
                n = true;
            }
            Field field3 = m;
            if (field3 == null) {
                return;
            }
            try {
                longSparseArray = (LongSparseArray) field3.get(obj2);
            } catch (IllegalAccessException e8) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e8);
            }
            if (longSparseArray != null) {
                longSparseArray.clear();
            }
        }
    }

    public static final bp8 y(d dVar) {
        dVar.getClass();
        f fVar = dVar.l;
        return fVar != null ? lu0.y(fVar).b0(fVar, false) : bp8.e;
    }

    public static void z(int i2, hl7 hl7Var) {
        hl7Var.x(7);
        byte[] bArr = hl7Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i2 >> 16) & 255);
        bArr[5] = (byte) ((i2 >> 8) & 255);
        bArr[6] = (byte) (i2 & 255);
    }

    public z1 c() {
        rv.k(2, "expectedValuesPerKey");
        return new z1(this);
    }

    public abstract Map p();
}
