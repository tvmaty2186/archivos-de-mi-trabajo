package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.concurrent.futures.b;
import androidx.core.app.NotificationCompat;
import androidx.datastore.core.a;
import androidx.datastore.preferences.protobuf.a0;
import androidx.fragment.app.Fragment;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.protobuf.InvalidProtocolBufferException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.d;
import kotlin.time.DurationUnit;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rv {
    public static final xs0 a = new xs0();
    public static final a b = new a();
    public static final ra2 c = new ra2("NO_OWNER");
    public static long d;
    public static Method e;
    public static Method f;
    public static Method g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f4077h;

    public static final long A(long j) {
        long j2 = j << 1;
        d33.b.getClass();
        int i2 = g33.a;
        return j2;
    }

    public static final void B(String str) {
        zy5 zy5Var = zy5.a;
        zy5.a.e("reelshort", str);
    }

    public static final void C(String str, String str2) {
        if (str != null) {
            zy5.a.e(str, str2);
        } else {
            zy5 zy5Var = zy5.a;
            zy5.a.e("reelshort", str2);
        }
    }

    public static final void D(String str, String str2) {
        zy5.a.e(str, str2);
    }

    public static void F(int i2, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            gga.b(i2, r0(str));
            return;
        }
        String strR0 = r0(str);
        try {
            if (g == null) {
                g = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            g.invoke(null, Long.valueOf(d), strR0, Integer.valueOf(i2));
        } catch (Exception e2) {
            Q(e2);
        }
    }

    public static final int G(Cursor cursor, String str) {
        String strF;
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    columnNames.getClass();
                    String strConcat = ".".concat(str);
                    String strH = ij6.h('`', ".", str);
                    int length = columnNames.length;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            String str2 = columnNames[i3];
                            int i4 = i2 + 1;
                            if (str2.length() < str.length() + 2 || !(d.o(str2, strConcat, false) || (str2.charAt(0) == '`' && d.o(str2, strH, false)))) {
                                i3++;
                                i2 = i4;
                            } else {
                                columnIndex = i2;
                            }
                        } else {
                            columnIndex = -1;
                        }
                    }
                } else {
                    columnIndex = -1;
                }
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            columnNames2.getClass();
            strF = oz.F(columnNames2, null, null, 63);
        } catch (Exception unused) {
            strF = "unknown";
        }
        zg0.p(do3.j("column '", str, "' does not exist. Available columns: ", strF));
        return 0;
    }

    public static final Class H(KClass kClass) {
        kClass.getClass();
        Class clsA = ((z71) kClass).a();
        clsA.getClass();
        return clsA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class I(KClass kClass) {
        kClass.getClass();
        Class clsA = ((z71) kClass).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static final c81 J(Class cls) {
        cls.getClass();
        return wq8.a(cls);
    }

    public static Object K(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ut0.a(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static Intent L(AppCompatActivity appCompatActivity) {
        Intent parentActivityIntent = appCompatActivity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strN = N(appCompatActivity, appCompatActivity.getComponentName());
            if (strN == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, strN);
            try {
                return N(appCompatActivity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strN + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            zg0.t(e2);
            return null;
        }
    }

    public static Intent M(AppCompatActivity appCompatActivity, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strN = N(appCompatActivity, componentName);
        if (strN == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strN);
        return N(appCompatActivity, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String N(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static SharedPreferences O(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static final View P(Activity activity) {
        if (st1.a.contains(rv.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            st1.a(rv.class, th);
            return null;
        }
    }

    public static void Q(Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            kd4.k(cause);
        }
    }

    public static final void S(String str, String str2) {
        if (str != null) {
            zy5.a.f(str, str2);
        } else {
            zy5 zy5Var = zy5.a;
            zy5.a.f("reelshort", str2);
        }
    }

    public static final boolean U() {
        String str = Build.FINGERPRINT;
        str.getClass();
        if (d.y(str, "generic", false) || d.y(str, "unknown", false)) {
            return true;
        }
        String str2 = Build.MODEL;
        str2.getClass();
        if (StringsKt.M(str2, "google_sdk", false) || StringsKt.M(str2, "Emulator", false) || StringsKt.M(str2, "Android SDK built for x86", false)) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        str3.getClass();
        if (StringsKt.M(str3, "Genymotion", false)) {
            return true;
        }
        String str4 = Build.BRAND;
        str4.getClass();
        if (d.y(str4, "generic", false)) {
            String str5 = Build.DEVICE;
            str5.getClass();
            if (d.y(str5, "generic", false)) {
                return true;
            }
        }
        return "google_sdk".equals(Build.PRODUCT);
    }

    public static boolean V() {
        if (Build.VERSION.SDK_INT >= 29) {
            return gga.c();
        }
        try {
            if (e == null) {
                d = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                e = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) e.invoke(null, Long.valueOf(d))).booleanValue();
        } catch (Exception e2) {
            Q(e2);
            return false;
        }
    }

    public static final xj6 W(xj6 xj6Var, String str, zb9 zb9Var, Function0 function0) {
        xj6Var.getClass();
        zb9Var.getClass();
        mr6 mr6Var = new mr6(xj6.k);
        b bVar = new b();
        bVar.c = new ew8();
        ry0 ry0Var = new ry0(bVar);
        bVar.b = ry0Var;
        bVar.a = js1.class;
        try {
            zb9Var.execute(new vc((Object) xj6Var, (Object) str, function0, (Object) mr6Var, (Object) bVar, 7));
            Unit unit = Unit.a;
            if (unit != null) {
                bVar.a = unit;
            }
        } catch (Exception e2) {
            ry0Var.b.k(e2);
        }
        return new xj6(6);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, w69] */
    public static final void X(FrameLayout frameLayout, Function1 function1) {
        ds5 ds5VarD;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        frameLayout.addOnAttachStateChangeListener(new ud4(ref$ObjectRef, frameLayout, function1, 1));
        if (frameLayout.isAttachedToWindow() && ref$ObjectRef.element == 0 && (ds5VarD = xz8.D(frameLayout)) != null) {
            ref$ObjectRef.element = new w69(ds5VarD, function1);
        }
    }

    public static final void Y(Fragment fragment, Function1 function1) {
        fragment.getClass();
        ds5 viewLifecycleOwner = fragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new w69(viewLifecycleOwner, function1);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x017a A[LOOP:5: B:102:0x0178->B:103:0x017a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0190  */
    /* JADX WARN: Code duplicated, block: B:108:0x019a  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b3 A[LOOP:7: B:112:0x01b1->B:113:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:142:0x023d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0241  */
    /* JADX WARN: Code duplicated, block: B:146:0x0245  */
    /* JADX WARN: Code duplicated, block: B:148:0x0249  */
    /* JADX WARN: Code duplicated, block: B:149:0x024b  */
    /* JADX WARN: Code duplicated, block: B:150:0x024e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0251  */
    /* JADX WARN: Code duplicated, block: B:152:0x0254  */
    /* JADX WARN: Code duplicated, block: B:154:0x0258  */
    /* JADX WARN: Code duplicated, block: B:155:0x025a  */
    /* JADX WARN: Code duplicated, block: B:162:0x026b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x026d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x027b  */
    /* JADX WARN: Code duplicated, block: B:169:0x028e  */
    /* JADX WARN: Code duplicated, block: B:200:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0231 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0173 A[ADDED_TO_REGION, EDGE_INSN: B:226:0x0173->B:101:0x0173 BREAK  A[LOOP:4: B:95:0x0157->B:100:0x0165], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x01ac A[ADDED_TO_REGION, EDGE_INSN: B:231:0x01ac->B:111:0x01ac BREAK  A[LOOP:6: B:105:0x018e->B:110:0x019e], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0130  */
    /* JADX WARN: Code duplicated, block: B:88:0x013a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x0161  */
    public static long Z(String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j;
        int i7;
        int i8;
        int i9;
        long j2;
        char cCharAt;
        DurationUnit durationUnit;
        long jC;
        int i10;
        int iMin;
        int i11;
        int i12;
        int i13;
        int iMin2;
        int i14;
        int i15;
        double d2;
        long jD;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        p06 p06Var;
        int i16;
        char cCharAt6;
        int i17;
        if (str.length() == 0) {
            zg0.p("The string is empty");
            return 0L;
        }
        char cCharAt7 = str.charAt(0);
        int i18 = 1;
        char c2 = '-';
        char c3 = '+';
        if (cCharAt7 != '+') {
            i3 = cCharAt7 != '-' ? 0 : 1;
            i2 = i3;
        } else {
            i2 = 0;
            i3 = 1;
        }
        if (str.length() <= i3) {
            zg0.p("No components");
            return 0L;
        }
        if (str.charAt(i3) != 'P') {
            zg0.p("");
            return 0L;
        }
        int i19 = i3 + 1;
        if (i19 == str.length()) {
            zg0.p("");
            return 0L;
        }
        int i20 = 0;
        DurationUnit durationUnit2 = null;
        long jB = 0;
        long j3 = 0;
        while (i19 < str.length()) {
            char cCharAt8 = str.charAt(i19);
            if (cCharAt8 != 'T') {
                p06 p06Var2 = p06.d;
                n39.q();
                p06 p06Var3 = p06.d;
                if (p06Var3.a) {
                    i4 = i18;
                    char cCharAt9 = str.charAt(i19);
                    if (cCharAt9 == c3) {
                        i5 = i19 + 1;
                        i6 = i4;
                    } else if (cCharAt9 == c2) {
                        i5 = i19 + 1;
                        i6 = -1;
                    }
                    while (i5 < str.length() && str.charAt(i5) == '0') {
                        i5++;
                    }
                    j = 0;
                    while (true) {
                        if (i5 < str.length()) {
                            cCharAt5 = str.charAt(i5);
                            p06Var = p06Var3;
                            if ('0' > cCharAt5 && cCharAt5 < ':') {
                                i16 = cCharAt5 - '0';
                                if (j <= p06Var.b) {
                                    if (j == p06Var.b) {
                                        i17 = i2;
                                        if (i16 > p06Var.c) {
                                            i8 = i17;
                                        }
                                    } else {
                                        i17 = i2;
                                    }
                                    int i21 = i17;
                                    j = (j << 3) + (j << i4) + ((long) i16);
                                    i5++;
                                    p06Var3 = p06Var;
                                    i19 = i19;
                                    i2 = i21;
                                } else {
                                    i8 = i2;
                                }
                                int i22 = i19;
                                while (i5 < str.length() && '0' <= (cCharAt6 = str.charAt(i5)) && cCharAt6 < ':') {
                                    i5++;
                                }
                                if (i5 != str.length()) {
                                    if (i5 != i22 + ((cCharAt8 == '+' || cCharAt8 == '-') ? i4 : 0)) {
                                        p06 p06Var4 = p06.d;
                                        j = 4611686018427387903L;
                                    }
                                }
                                zg0.p("");
                                return 0L;
                            }
                            j2 = j;
                            if (str.charAt(i5) == '.') {
                                i10 = i5 + 1;
                                iMin = Math.min(i5 + 7, str.length());
                                i11 = i10;
                                i12 = 0;
                                while (i11 < iMin) {
                                    cCharAt4 = str.charAt(i11);
                                    if ('0' <= cCharAt4 || cCharAt4 >= ':') {
                                        break;
                                    }
                                    i12 = (cCharAt4 - '0') + (i12 << 3) + (i12 << 1);
                                    i11++;
                                }
                                for (i13 = 0; i13 < 6 - (i11 - i10); i13++) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                iMin2 = Math.min(i11 + 9, str.length());
                                i5 = i11;
                                i14 = 0;
                                while (i5 < iMin2) {
                                    cCharAt3 = str.charAt(i5);
                                    int i23 = iMin2;
                                    if ('0' <= cCharAt3 || cCharAt3 >= ':') {
                                        break;
                                    }
                                    i14 = (cCharAt3 - '0') + (i14 << 3) + (i14 << 1);
                                    i5++;
                                    iMin2 = i23;
                                }
                                for (i15 = 0; i15 < 9 - (i5 - i11); i15++) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                while (i5 < str.length() && '0' <= (cCharAt2 = str.charAt(i5)) && cCharAt2 < ':') {
                                    i5++;
                                }
                                if (i5 != i10 || i5 == str.length() || str.charAt(i5) != 'S') {
                                    zg0.p("");
                                    return 0L;
                                }
                                long j4 = (((long) i12) * C.NANOS_PER_SECOND) + ((long) i14);
                                long j5 = i6;
                                DurationUnit durationUnit3 = DurationUnit.SECONDS;
                                double d3 = j4;
                                switch (h33.$EnumSwitchMapping$0[durationUnit3.ordinal()]) {
                                    case 1:
                                        d2 = 1.0E-12d;
                                        jD = m96.d(d3 * d2);
                                        break;
                                    case 2:
                                        d2 = 1.0E-15d;
                                        jD = m96.d(d3 * d2);
                                        break;
                                    case 3:
                                        d2 = 1.0E-9d;
                                        jD = m96.d(d3 * d2);
                                        break;
                                    case 4:
                                        d2 = 1.0E-6d;
                                        jD = m96.d(d3 * d2);
                                        break;
                                    case 5:
                                        d2 = 6.0E-5d;
                                        jD = m96.d(d3 * d2);
                                        break;
                                    case 6:
                                        d2 = 0.0036d;
                                        jD = m96.d(d3 * d2);
                                        break;
                                    case 7:
                                        d2 = 0.0864d;
                                        jD = m96.d(d3 * d2);
                                        break;
                                    default:
                                        o52.g(durationUnit3, "Unknown unit: ");
                                        jD = 0;
                                        break;
                                }
                                j3 = jD * j5;
                            }
                            cCharAt = str.charAt(i5);
                            if (cCharAt == 'D') {
                                durationUnit = DurationUnit.DAYS;
                            } else if (cCharAt == 'H') {
                                durationUnit = DurationUnit.HOURS;
                            } else if (cCharAt == 'M') {
                                durationUnit = DurationUnit.MINUTES;
                            } else if (cCharAt != 'S') {
                                durationUnit = null;
                            } else {
                                durationUnit = DurationUnit.SECONDS;
                            }
                            if (durationUnit == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i5));
                            }
                            if (durationUnit2 == null && durationUnit2.compareTo(durationUnit) <= 0) {
                                zg0.p("Unexpected order of duration components");
                                return 0L;
                            }
                            if (durationUnit == DurationUnit.DAYS) {
                                if (i20 != 0) {
                                    zg0.p("");
                                    return 0L;
                                }
                                jB = l33.b(j2, durationUnit) * ((long) i6);
                            } else {
                                if (i20 == 0) {
                                    zg0.p("");
                                    return 0L;
                                }
                                jC = c(jB, l33.b(j2, durationUnit) * ((long) i6));
                                if (jC == 9223372036854759646L) {
                                    zg0.p("");
                                    return 0L;
                                }
                                jB = jC;
                            }
                            i19 = i5 + 1;
                            durationUnit2 = durationUnit;
                            i18 = i4;
                            i2 = i8;
                            c2 = '-';
                            c3 = '+';
                        }
                        i7 = i19;
                        i8 = i2;
                        if (i5 == str.length()) {
                            if (cCharAt8 != '+' || cCharAt8 == '-') {
                                i9 = i4;
                            } else {
                                i9 = 0;
                            }
                            if (i5 == i7 + i9) {
                            }
                            j2 = j;
                            if (str.charAt(i5) == '.') {
                                i10 = i5 + 1;
                                iMin = Math.min(i5 + 7, str.length());
                                i11 = i10;
                                i12 = 0;
                                while (i11 < iMin) {
                                    cCharAt4 = str.charAt(i11);
                                    if ('0' <= cCharAt4) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                while (i13 < 6 - (i11 - i10)) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                iMin2 = Math.min(i11 + 9, str.length());
                                i5 = i11;
                                i14 = 0;
                                while (i5 < iMin2) {
                                    cCharAt3 = str.charAt(i5);
                                    int i24 = iMin2;
                                    if ('0' <= cCharAt3) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                while (i15 < 9 - (i5 - i11)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                while (i5 < str.length()) {
                                    i5++;
                                }
                                if (i5 != i10) {
                                }
                                zg0.p("");
                                return 0L;
                            }
                            cCharAt = str.charAt(i5);
                            if (cCharAt == 'D') {
                                durationUnit = DurationUnit.DAYS;
                            } else if (cCharAt == 'H') {
                                durationUnit = DurationUnit.HOURS;
                            } else if (cCharAt == 'M') {
                                durationUnit = DurationUnit.MINUTES;
                            } else if (cCharAt != 'S') {
                                durationUnit = null;
                            } else {
                                durationUnit = DurationUnit.SECONDS;
                            }
                            if (durationUnit == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i5));
                            }
                            if (durationUnit2 == null) {
                            }
                            if (durationUnit == DurationUnit.DAYS) {
                                if (i20 != 0) {
                                    zg0.p("");
                                    return 0L;
                                }
                                jB = l33.b(j2, durationUnit) * ((long) i6);
                            } else {
                                if (i20 == 0) {
                                    zg0.p("");
                                    return 0L;
                                }
                                jC = c(jB, l33.b(j2, durationUnit) * ((long) i6));
                                if (jC == 9223372036854759646L) {
                                    zg0.p("");
                                    return 0L;
                                }
                                jB = jC;
                            }
                            i19 = i5 + 1;
                            durationUnit2 = durationUnit;
                            i18 = i4;
                            i2 = i8;
                            c2 = '-';
                            c3 = '+';
                        }
                        zg0.p("");
                        return 0L;
                    }
                }
                i4 = i18;
                i5 = i19;
                i6 = i4;
                while (i5 < str.length()) {
                    i5++;
                }
                j = 0;
                while (true) {
                    if (i5 < str.length()) {
                        cCharAt5 = str.charAt(i5);
                        p06Var = p06Var3;
                        if ('0' > cCharAt5) {
                        }
                    }
                    i7 = i19;
                    i8 = i2;
                    if (i5 == str.length()) {
                        if (cCharAt8 != '+') {
                            i9 = i4;
                        } else {
                            i9 = i4;
                        }
                        if (i5 == i7 + i9) {
                        }
                        j2 = j;
                        if (str.charAt(i5) == '.') {
                            i10 = i5 + 1;
                            iMin = Math.min(i5 + 7, str.length());
                            i11 = i10;
                            i12 = 0;
                            while (i11 < iMin) {
                                cCharAt4 = str.charAt(i11);
                                if ('0' <= cCharAt4) {
                                    break;
                                    break;
                                }
                                break;
                                break;
                            }
                            while (i13 < 6 - (i11 - i10)) {
                                i12 = (i12 << 1) + (i12 << 3);
                            }
                            iMin2 = Math.min(i11 + 9, str.length());
                            i5 = i11;
                            i14 = 0;
                            while (i5 < iMin2) {
                                cCharAt3 = str.charAt(i5);
                                int i25 = iMin2;
                                if ('0' <= cCharAt3) {
                                    break;
                                    break;
                                }
                                break;
                                break;
                            }
                            while (i15 < 9 - (i5 - i11)) {
                                i14 = (i14 << 1) + (i14 << 3);
                            }
                            while (i5 < str.length()) {
                                i5++;
                            }
                            if (i5 != i10) {
                            }
                            zg0.p("");
                            return 0L;
                        }
                        cCharAt = str.charAt(i5);
                        if (cCharAt == 'D') {
                            durationUnit = DurationUnit.DAYS;
                        } else if (cCharAt == 'H') {
                            durationUnit = DurationUnit.HOURS;
                        } else if (cCharAt == 'M') {
                            durationUnit = DurationUnit.MINUTES;
                        } else if (cCharAt != 'S') {
                            durationUnit = null;
                        } else {
                            durationUnit = DurationUnit.SECONDS;
                        }
                        if (durationUnit == null) {
                            throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i5));
                        }
                        if (durationUnit2 == null) {
                        }
                        if (durationUnit == DurationUnit.DAYS) {
                            if (i20 != 0) {
                                zg0.p("");
                                return 0L;
                            }
                            jB = l33.b(j2, durationUnit) * ((long) i6);
                        } else {
                            if (i20 == 0) {
                                zg0.p("");
                                return 0L;
                            }
                            jC = c(jB, l33.b(j2, durationUnit) * ((long) i6));
                            if (jC == 9223372036854759646L) {
                                zg0.p("");
                                return 0L;
                            }
                            jB = jC;
                        }
                        i19 = i5 + 1;
                        durationUnit2 = durationUnit;
                        i18 = i4;
                        i2 = i8;
                        c2 = '-';
                        c3 = '+';
                    }
                    zg0.p("");
                    return 0L;
                    int i26 = i17;
                    j = (j << 3) + (j << i4) + ((long) i16);
                    i5++;
                    p06Var3 = p06Var;
                    i19 = i19;
                    i2 = i26;
                }
            } else {
                if (i20 != 0 || (i19 = i19 + 1) == str.length()) {
                    zg0.p("");
                    return 0L;
                }
                i20 = i18;
            }
        }
        int i27 = i2;
        long jI = d33.i(q0(jB, DurationUnit.MILLISECONDS), q0(j3, DurationUnit.NANOSECONDS));
        if (i27 == 0) {
            return jI;
        }
        d33.b.getClass();
        return !d33.e(jI, d33.e) ? d33.m(jI) : jI;
    }

    public static kotlinx.coroutines.sync.a a() {
        return new kotlinx.coroutines.sync.a(false);
    }

    public static j2a b() {
        return new j2a(null);
    }

    public static final long c(long j, long j2) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j2 == 4611686018427387903L || j2 == -4611686018427387903L) ? j2 : jg8.e(j + j2, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j2 || j2 >= 4611686018427387903L) && (j2 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    public static int c0(int i2, int i3, int i4, ByteBuffer byteBuffer) {
        byte b2;
        int i5;
        byte b3;
        int i6;
        int i7 = i3;
        if (i2 != 0) {
            if (i7 >= i4) {
                return i2;
            }
            byte b4 = (byte) i2;
            if (b4 < -32) {
                if (b4 < -62) {
                    return -1;
                }
                int i8 = i7 + 1;
                if (byteBuffer.get(i7) > -65) {
                    return -1;
                }
                i7 = i8;
            } else if (b4 < -16) {
                byte b5 = (byte) (~(i2 >> 8));
                if (b5 == 0) {
                    i6 = i7 + 1;
                    b3 = byteBuffer.get(i7);
                    if (i6 >= i4) {
                        return a0.e(b4, b3);
                    }
                } else {
                    b3 = b5;
                    i6 = i7;
                }
                if (b3 > -65) {
                    return -1;
                }
                if (b4 == -32 && b3 < -96) {
                    return -1;
                }
                if (b4 == -19 && b3 >= -96) {
                    return -1;
                }
                i7 = i6 + 1;
                if (byteBuffer.get(i6) > -65) {
                    return -1;
                }
            } else {
                byte b6 = (byte) (~(i2 >> 8));
                if (b6 == 0) {
                    i5 = i7 + 1;
                    b6 = byteBuffer.get(i7);
                    if (i5 >= i4) {
                        return a0.e(b4, b6);
                    }
                    b2 = 0;
                } else {
                    b2 = (byte) (i2 >> 16);
                    i5 = i7;
                }
                if (b2 == 0) {
                    int i9 = i5 + 1;
                    byte b7 = byteBuffer.get(i5);
                    if (i9 >= i4) {
                        return a0.f(b4, b6, b7);
                    }
                    b2 = b7;
                    i5 = i9;
                }
                if (b6 > -65) {
                    return -1;
                }
                if ((((b6 + 112) + (b4 << 28)) >> 30) != 0 || b2 > -65) {
                    return -1;
                }
                i7 = i5 + 1;
                if (byteBuffer.get(i5) > -65) {
                    return -1;
                }
            }
        }
        rv rvVar = a0.a;
        int i10 = i4 - 7;
        int i11 = i7;
        while (i11 < i10 && (byteBuffer.getLong(i11) & (-9187201950435737472L)) == 0) {
            i11 += 8;
        }
        int i12 = (i11 - i7) + i7;
        while (i12 < i4) {
            int i13 = i12 + 1;
            byte b8 = byteBuffer.get(i12);
            if (b8 >= 0) {
                i12 = i13;
            } else if (b8 < -32) {
                if (i13 >= i4) {
                    return b8;
                }
                if (b8 < -62 || byteBuffer.get(i13) > -65) {
                    return -1;
                }
                i12 += 2;
            } else if (b8 < -16) {
                if (i13 >= i4 - 1) {
                    return a0.b(b8, i13, i4 - i13, byteBuffer);
                }
                int i14 = i12 + 2;
                byte b9 = byteBuffer.get(i13);
                if (b9 > -65) {
                    return -1;
                }
                if (b8 == -32 && b9 < -96) {
                    return -1;
                }
                if ((b8 == -19 && b9 >= -96) || byteBuffer.get(i14) > -65) {
                    return -1;
                }
                i12 += 3;
            } else {
                if (i13 >= i4 - 2) {
                    return a0.b(b8, i13, i4 - i13, byteBuffer);
                }
                int i15 = i12 + 2;
                byte b10 = byteBuffer.get(i13);
                if (b10 > -65) {
                    return -1;
                }
                if ((((b10 + 112) + (b8 << 28)) >> 30) != 0) {
                    return -1;
                }
                int i16 = i12 + 3;
                if (byteBuffer.get(i15) > -65) {
                    return -1;
                }
                i12 += 4;
                if (byteBuffer.get(i16) > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    public static final boolean d(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        bArr.getClass();
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5 + i2] != bArr2[i5 + i3]) {
                return false;
            }
        }
        return true;
    }

    public static void e(int i2, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            gga.a(i2, r0(str));
            return;
        }
        String strR0 = r0(str);
        try {
            if (f == null) {
                f = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f.invoke(null, Long.valueOf(d), strR0, Integer.valueOf(i2));
        } catch (Exception e2) {
            Q(e2);
        }
    }

    public static String e0(X509Certificate x509Certificate) {
        x509Certificate.getClass();
        StringBuilder sb = new StringBuilder("sha256/");
        aw0 aw0Var = ByteString.Companion;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        encoded.getClass();
        aw0Var.getClass();
        sb.append(aw0.d(encoded, 0, -1234567890).sha256().base64());
        return sb.toString();
    }

    public static void f(String str) {
        Trace.beginSection(r0(str));
    }

    public static final int h0(int i2) {
        return ((i2 & 255) << 24) | (((-16777216) & i2) >>> 24) | ((16711680 & i2) >>> 8) | ((65280 & i2) << 8);
    }

    public static final long i0(long j) {
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public static void j(Object obj, Object obj2) {
        if (obj == null) {
            j2b.o(y02.m(obj2, "null key in entry: null="));
        } else {
            if (obj2 != null) {
                return;
            }
            x7c.m("null value in entry: ", obj, "=null");
        }
    }

    public static void k(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        zg0.p(do3.e(i2, str, " cannot be negative but was: "));
    }

    public static void l(long j) {
        if (j >= 0) {
            return;
        }
        zg0.p(y02.i(j, "distance cannot be negative but was: "));
    }

    public static void l0(Context context, tr trVar, boolean z) {
        Task taskForException;
        int i2;
        if (PlatformVersion.isAtLeastQ()) {
            SharedPreferences sharedPreferencesO = O(context);
            if (sharedPreferencesO.contains("proxy_retention") && sharedPreferencesO.getBoolean("proxy_retention", false) == z) {
                return;
            }
            n19 n19Var = (n19) trVar.c;
            int i3 = 4;
            if (n19Var.c.a() >= 241100000) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_retention", z);
                vhc vhcVarA = vhc.a(n19Var.b);
                synchronized (vhcVarA) {
                    i2 = vhcVarA.d;
                    vhcVarA.d = i2 + 1;
                }
                taskForException = vhcVarA.b(new nhc(i2, 4, bundle));
            } else {
                taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
            }
            taskForException.addOnSuccessListener(new sx(i3), new xj0(context, z));
        }
    }

    public static final void m(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbR = ij6.r(j, "size=", " offset=");
            sbR.append(j2);
            a23.h(k5c.i(j3, " byteCount=", sbR));
        }
    }

    public static void n(int i2, String str) {
        if (i2 > 0) {
            return;
        }
        zg0.p(do3.e(i2, str, " must be positive but was: "));
    }

    public static void o(boolean z) {
        xz8.s("no calls to next() since the last call to remove()", z);
    }

    public static final long o0(double d2, DurationUnit durationUnit) {
        durationUnit.getClass();
        double dA = j33.a(d2, durationUnit, DurationUnit.NANOSECONDS);
        if (Double.isNaN(dA)) {
            zg0.p("Duration value cannot be NaN.");
            return 0L;
        }
        long jD = m96.d(dA);
        return (-4611686018426999999L > jD || jD >= 4611686018427000000L) ? z(m96.d(j33.a(d2, durationUnit, DurationUnit.MILLISECONDS))) : A(jD);
    }

    public static byte[] p(byte[] bArr) throws IOException {
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[1024];
        while (!deflater.finished()) {
            try {
                byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
            } catch (Throwable th) {
                byteArrayOutputStream.close();
                throw th;
            }
        }
        deflater.end();
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static final long p0(int i2, DurationUnit durationUnit) {
        durationUnit.getClass();
        if (durationUnit.compareTo(DurationUnit.SECONDS) > 0) {
            return q0(i2, durationUnit);
        }
        long j = i2;
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        durationUnit2.getClass();
        return A(durationUnit2.getTimeUnit().convert(j, durationUnit.getTimeUnit()));
    }

    public static byte[] q(String str) throws IOException {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                gZIPOutputStream.finish();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static final long q0(long j, DurationUnit durationUnit) {
        durationUnit.getClass();
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        durationUnit2.getClass();
        long jConvert = durationUnit.getTimeUnit().convert(4611686018426999999L, durationUnit2.getTimeUnit());
        if ((-jConvert) <= j && j <= jConvert) {
            return A(durationUnit2.getTimeUnit().convert(j, durationUnit.getTimeUnit()));
        }
        DurationUnit durationUnit3 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit3) < 0) {
            durationUnit3.getClass();
            return y(jg8.e(durationUnit3.getTimeUnit().convert(j, durationUnit.getTimeUnit()), -4611686018427387903L, 4611686018427387903L));
        }
        long jA = m96.a(j);
        if (j < C.TIME_UNSET) {
            j = -9223372036854775807L;
        }
        return y(l33.b(Math.abs(j), durationUnit) * jA);
    }

    public static final void r(String str, String str2) {
        if (str != null) {
            zy5.a.f(str, str2);
        } else {
            zy5 zy5Var = zy5.a;
            zy5.a.f("reelshort", str2);
        }
    }

    public static String r0(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static EventEnvelope s(String str, String str2, zr zrVar) {
        str.getClass();
        str2.getClass();
        try {
            EventEnvelope from = EventEnvelope.parseFrom(Base64.decode(str, 2));
            String eventId = from.getEventId();
            eventId.getClass();
            if (StringsKt.V(eventId) || !Intrinsics.b(from.getAppId(), str2) || from.getEventTimeUnixMs() <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            new JSONObject(from.getPropertiesJson());
            return from;
        } catch (InvalidProtocolBufferException unused) {
            zrVar.d(NotificationCompat.CATEGORY_EVENT, str);
            return null;
        } catch (IllegalArgumentException unused2) {
            zrVar.d(NotificationCompat.CATEGORY_EVENT, str);
            return null;
        } catch (JSONException unused3) {
            zrVar.d(NotificationCompat.CATEGORY_EVENT, str);
            return null;
        }
    }

    public static void s0(String str, String str2) throws IOException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        byte[] bArr = new byte[1024];
        ZipFile zipFile = new ZipFile(file);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                String str3 = str2 + File.separator + zipEntryNextElement.getName();
                File file3 = new File(str3);
                if (!str3.endsWith("/")) {
                    if (!file3.getParentFile().exists()) {
                        file3.getParentFile().mkdirs();
                    }
                    if (!file3.exists()) {
                        file3.createNewFile();
                    }
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str3 + "/"));
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                        while (true) {
                            try {
                                int i2 = bufferedInputStream.read(bArr, 0, 1024);
                                if (i2 == -1) {
                                    break;
                                } else {
                                    bufferedOutputStream.write(bArr, 0, i2);
                                }
                            } catch (Throwable th) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        bufferedOutputStream.flush();
                        bufferedInputStream.close();
                        bufferedOutputStream.close();
                    } catch (Throwable th3) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } else if (!file3.exists()) {
                    file3.mkdir();
                }
            }
            zipFile.close();
        } catch (Throwable th5) {
            try {
                zipFile.close();
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
            }
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    public static void t0(File file, String str, ZipEntry zipEntry, ZipFile zipFile) throws Throwable {
        boolean zCreateNewFile;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        File file2 = new File(file, str);
        if (zipEntry.isDirectory()) {
            if (file2.exists()) {
                file2.isDirectory();
                return;
            } else {
                file2.mkdirs();
                return;
            }
        }
        if (file2.exists()) {
            zCreateNewFile = file2.isFile();
        } else {
            File parentFile = file2.getParentFile();
            if (parentFile == null || (!parentFile.exists() ? parentFile.mkdirs() : parentFile.isDirectory())) {
                zCreateNewFile = false;
            } else {
                try {
                    zCreateNewFile = file2.createNewFile();
                } catch (IOException e2) {
                    e2.printStackTrace();
                    zCreateNewFile = false;
                }
            }
        }
        if (!zCreateNewFile) {
            return;
        }
        try {
            bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i2 = bufferedInputStream.read(bArr);
                        if (i2 == -1) {
                            bufferedInputStream.close();
                            bufferedOutputStream.close();
                            return;
                        }
                        bufferedOutputStream.write(bArr, 0, i2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
                th = th;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
            bufferedInputStream = null;
        }
    }

    public static String u(ByteBuffer byteBuffer, int i2, int i3) throws androidx.datastore.preferences.protobuf.InvalidProtocolBufferException {
        if ((i2 | i3 | ((byteBuffer.limit() - i2) - i3)) < 0) {
            gha.o("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)});
            return null;
        }
        int i4 = i2 + i3;
        char[] cArr = new char[i3];
        int i5 = 0;
        while (i2 < i4) {
            byte b2 = byteBuffer.get(i2);
            if (b2 < 0) {
                break;
            }
            i2++;
            cArr[i5] = (char) b2;
            i5++;
        }
        int i6 = i5;
        while (i2 < i4) {
            int i7 = i2 + 1;
            byte b3 = byteBuffer.get(i2);
            if (b3 >= 0) {
                int i8 = i6 + 1;
                cArr[i6] = (char) b3;
                int i9 = i7;
                while (i9 < i4) {
                    byte b4 = byteBuffer.get(i9);
                    if (b4 < 0) {
                        break;
                    }
                    i9++;
                    cArr[i8] = (char) b4;
                    i8++;
                }
                i6 = i8;
                i2 = i9;
            } else if (b3 < -32) {
                if (i7 >= i4) {
                    throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8();
                }
                i2 += 2;
                ki1.b(b3, byteBuffer.get(i7), cArr, i6);
                i6++;
            } else if (b3 < -16) {
                if (i7 >= i4 - 1) {
                    throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8();
                }
                int i10 = i2 + 2;
                i2 += 3;
                ki1.c(b3, byteBuffer.get(i7), byteBuffer.get(i10), cArr, i6);
                i6++;
            } else {
                if (i7 >= i4 - 2) {
                    throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8();
                }
                byte b5 = byteBuffer.get(i7);
                int i11 = i2 + 3;
                byte b6 = byteBuffer.get(i2 + 2);
                i2 += 4;
                ki1.a(b3, b5, b6, byteBuffer.get(i11), cArr, i6);
                i6 += 2;
            }
        }
        return new String(cArr, 0, i6);
    }

    public static void u0(File file, File file2) throws IOException {
        if (file != null) {
            ZipFile zipFile = new ZipFile(file);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                try {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    String strReplace = zipEntryNextElement.getName().replace("\\", "/");
                    if (strReplace.contains("../")) {
                        C("ZipUtils", "entryName: " + strReplace + " is dangerous!");
                    } else {
                        t0(file2, strReplace, zipEntryNextElement, zipFile);
                    }
                } catch (Throwable th) {
                    zipFile.close();
                    throw th;
                }
            }
            zipFile.close();
        }
    }

    public static void v0(ZipOutputStream zipOutputStream, File file) throws IOException {
        zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = bufferedInputStream.read(bArr);
                    if (i2 <= 0) {
                        bufferedInputStream.close();
                        zipOutputStream.closeEntry();
                        return;
                    }
                    zipOutputStream.write(bArr, 0, i2);
                    zipOutputStream.closeEntry();
                    throw th;
                }
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            zipOutputStream.closeEntry();
            throw th3;
        }
    }

    public static byte[] w(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.reset();
        inflater.setInput(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        try {
            try {
                byte[] bArr2 = new byte[1024];
                while (!inflater.finished()) {
                    byteArrayOutputStream.write(bArr2, 0, inflater.inflate(bArr2));
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e4) {
            e4.printStackTrace();
        }
        inflater.end();
        return bArr;
    }

    public static String x(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i2 = gZIPInputStream.read(bArr2);
                        if (i2 == -1) {
                            String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                            byteArrayOutputStream.close();
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            return str;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i2);
                        try {
                            gZIPInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                gZIPInputStream.close();
                throw th4;
            }
        } catch (Throwable th5) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
            }
            throw th5;
        }
    }

    public static final long y(long j) {
        long j2 = (j << 1) + 1;
        d33.b.getClass();
        int i2 = g33.a;
        return j2;
    }

    public static final long z(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? y(jg8.e(j, -4611686018427387903L, 4611686018427387903L)) : A(j * 1000000);
    }

    public abstract int E(int i2, int i3, String str, byte[] bArr);

    public abstract void R(int i2);

    public abstract boolean T();

    public int a0(int i2, int i3, int i4, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return byteBuffer.isDirect() ? d0(i2, i3, i4, byteBuffer) : c0(i2, i3, i4, byteBuffer);
        }
        int iArrayOffset = byteBuffer.arrayOffset();
        return b0(i2, i3 + iArrayOffset, iArrayOffset + i4, byteBuffer.array());
    }

    public abstract int b0(int i2, int i3, int i4, byte[] bArr);

    public abstract int d0(int i2, int i3, int i4, ByteBuffer byteBuffer);

    public abstract void f0(v2 v2Var, v2 v2Var2);

    public abstract boolean g(w2 w2Var, r2 r2Var, r2 r2Var2);

    public abstract void g0(v2 v2Var, Thread thread);

    public abstract boolean h(w2 w2Var, Object obj, Object obj2);

    public abstract boolean i(w2 w2Var, v2 v2Var, v2 v2Var2);

    public abstract void k0(boolean z);

    public abstract void m0();

    public abstract void n0(int i2);

    public abstract String t(int i2, int i3, byte[] bArr);

    public abstract String v(ByteBuffer byteBuffer, int i2, int i3);

    public void j0(boolean z) {
    }
}
