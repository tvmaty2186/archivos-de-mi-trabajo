package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import com.crazymaple.eventtracking.apm.StabilityConfig;
import com.google.firebase.components.DependencyCycleException;
import com.google.gson.Gson;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.util.SBUtil;
import com.newleaf.app.android.victor.util.g;
import com.tapjoy.TJDeviceNetworkKt;
import com.tencent.mmkv.MMKV;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.a;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r32 {
    public static volatile int b = -1;
    public static volatile int c = -1;
    public static volatile boolean d = false;
    public static volatile long e = -1;
    public static volatile String f;
    public static volatile Integer g;
    public static boolean k;
    public static volatile String l;
    public static volatile Boolean m;
    public static final ra2 a = new ra2("RESUME_TOKEN");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final di2 f4006h = new di2();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ra2 f4007i = new ra2("NULL");
    public static final ra2 j = new ra2("UNINITIALIZED");

    public static final void A(Context context) {
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            vy5 vy5VarC = vy5.c();
            String[] strArr = pub.a;
            vy5VarC.getClass();
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(d94.t(context), "androidx.work.workdb");
            String[] strArr2 = pub.a;
            int iB = t76.b(strArr2.length);
            if (iB < 16) {
                iB = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
            for (String str : strArr2) {
                Pair pair = new Pair(new File(v10.e(databasePath2, new StringBuilder(), str)), new File(v10.e(file, new StringBuilder(), str)));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            for (Map.Entry entry : b.l(linkedHashMap, new Pair(databasePath2, file)).entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        vy5 vy5VarC2 = vy5.c();
                        String[] strArr3 = pub.a;
                        file3.toString();
                        vy5VarC2.getClass();
                    }
                    if (file2.renameTo(file3)) {
                        file2.toString();
                        file3.toString();
                    } else {
                        file2.toString();
                        file3.toString();
                    }
                    vy5 vy5VarC3 = vy5.c();
                    String[] strArr4 = pub.a;
                    vy5VarC3.getClass();
                }
            }
        }
    }

    public static jh7 B(ByteString... byteStringArr) {
        int i2 = 0;
        if (byteStringArr.length == 0) {
            return new jh7(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayListO = oz.O(byteStringArr);
        gd1.q(arrayListO);
        ArrayList arrayList = new ArrayList(byteStringArr.length);
        for (ByteString byteString : byteStringArr) {
            arrayList.add(-1);
        }
        Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
        ArrayList arrayListK = cd1.k(Arrays.copyOf(numArr, numArr.length));
        int length = byteStringArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            arrayListK.set(cd1.f(arrayListO, byteStringArr[i3]), Integer.valueOf(i4));
            i3++;
            i4++;
        }
        if (((ByteString) arrayListO.get(0)).size() <= 0) {
            zg0.p("the empty byte string is not a supported option");
            return null;
        }
        int i5 = 0;
        while (i5 < arrayListO.size()) {
            ByteString byteString2 = (ByteString) arrayListO.get(i5);
            int i6 = i5 + 1;
            int i7 = i6;
            while (i7 < arrayListO.size()) {
                ByteString byteString3 = (ByteString) arrayListO.get(i7);
                if (!byteString3.startsWith(byteString2)) {
                    break;
                }
                if (byteString3.size() == byteString2.size()) {
                    kd4.g(byteString3, "duplicate option: ");
                    return null;
                }
                if (((Number) arrayListK.get(i7)).intValue() > ((Number) arrayListK.get(i5)).intValue()) {
                    arrayListO.remove(i7);
                    arrayListK.remove(i7);
                } else {
                    i7++;
                }
            }
            i5 = i6;
        }
        bt0 bt0Var = new bt0();
        d(0L, bt0Var, 0, arrayListO, 0, arrayListO.size(), arrayListK);
        int[] iArr = new int[(int) (bt0Var.b / 4)];
        while (!bt0Var.exhausted()) {
            iArr[i2] = bt0Var.readInt();
            i2++;
        }
        return new jh7((ByteString[]) Arrays.copyOf(byteStringArr, byteStringArr.length), iArr);
    }

    public static final Object C(Object obj) {
        if (!(obj instanceof sj1)) {
            return Result.m806constructorimpl(obj);
        }
        px8 px8Var = Result.Companion;
        return Result.m806constructorimpl(kotlin.b.a(((sj1) obj).a));
    }

    public static String D(String str) {
        if (str != null && str.length() != 0) {
            return str;
        }
        Locale locale = AppConfig.INSTANCE.getApplication().getResources().getConfiguration().getLocales().get(0);
        locale.getClass();
        String language = locale.getLanguage();
        String country = locale.getCountry();
        if (language != null && language.length() != 0 && (StringsKt.M(language, "es", false) || StringsKt.M(language, "pt", false) || StringsKt.M(language, "th", false) || StringsKt.M(language, "in", false) || StringsKt.M(language, DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, false) || StringsKt.M(language, "fr", false) || StringsKt.M(language, "hi", false) || StringsKt.M(language, "tr", false) || StringsKt.M(language, "fil", false) || StringsKt.M(language, "ja", false) || StringsKt.M(language, "ko", false) || StringsKt.M(language, "ru", false) || StringsKt.M(language, "ar", false) || StringsKt.M(language, "pl", false) || StringsKt.M(language, "it", false) || StringsKt.M(language, "ro", false) || StringsKt.M(language, "cs", false) || StringsKt.M(language, "vi", false) || StringsKt.M(language, "bg", false))) {
            return language;
        }
        if (language != null && language.equals("zh") && ((country != null && country.equals("TW")) || ((country != null && country.equals("HK")) || (country != null && country.equals("MO"))))) {
            return language.concat("-TW");
        }
        language.getClass();
        return StringsKt.M(language, "id", false) ? "in" : "en";
    }

    public static void E(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        j36 j36Var = j36.a;
        try {
            px8 px8Var = Result.Companion;
            MMKV mmkvB = j36Var.b("cms_common_mmkv");
            Result.m806constructorimpl(mmkvB != null ? Boolean.valueOf(mmkvB.o("device_level_cpu_hardware", str)) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public static void G(Activity activity) {
        View viewP;
        int iHashCode = activity.hashCode();
        HashMap map = ybb.d;
        HashMap map2 = null;
        if (!st1.a.contains(ybb.class)) {
            try {
                map2 = ybb.d;
            } catch (Throwable th) {
                st1.a(ybb.class, th);
            }
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        Object ybbVar = map2.get(numValueOf);
        if (ybbVar == null) {
            ybbVar = new ybb(activity);
            map2.put(numValueOf, ybbVar);
        }
        ybb ybbVar2 = (ybb) ybbVar;
        Set set = st1.a;
        if (set.contains(ybb.class)) {
            return;
        }
        try {
            if (set.contains(ybbVar2)) {
                return;
            }
            try {
                if (!ybbVar2.c.getAndSet(true) && (viewP = rv.P((Activity) ybbVar2.a.get())) != null) {
                    ViewTreeObserver viewTreeObserver = viewP.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(ybbVar2);
                        ybbVar2.a();
                        return;
                    }
                    return;
                    st1.a(ybb.class, th);
                }
            } catch (Throwable th2) {
                st1.a(ybbVar2, th2);
            }
        } catch (Throwable th3) {
            st1.a(ybb.class, th3);
        }
    }

    public static void H(Activity activity) {
        View viewP;
        int iHashCode = activity.hashCode();
        HashMap map = ybb.d;
        HashMap map2 = null;
        if (!st1.a.contains(ybb.class)) {
            try {
                map2 = ybb.d;
            } catch (Throwable th) {
                st1.a(ybb.class, th);
            }
        }
        ybb ybbVar = (ybb) map2.remove(Integer.valueOf(iHashCode));
        if (ybbVar != null) {
            Set set = st1.a;
            if (set.contains(ybb.class)) {
                return;
            }
            try {
                if (!set.contains(ybbVar)) {
                    try {
                        if (ybbVar.c.getAndSet(false) && (viewP = rv.P((Activity) ybbVar.a.get())) != null) {
                            ViewTreeObserver viewTreeObserver = viewP.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnGlobalLayoutListener(ybbVar);
                            }
                        }
                    } catch (Throwable th2) {
                        st1.a(ybbVar, th2);
                    }
                }
            } catch (Throwable th3) {
                st1.a(ybb.class, th3);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0049 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Context I(Context context, String str) {
        Locale locale;
        context.getClass();
        Configuration configuration = context.getResources().getConfiguration();
        switch (str.hashCode()) {
            case 3365:
                locale = (!str.equals("in") || Build.VERSION.SDK_INT < 35) ? new Locale(str) : new Locale("id");
                break;
            case 101385:
                if (str.equals("fil")) {
                    locale = new Locale("tl");
                }
                break;
            case 115813378:
                if (str.equals("zh-HK")) {
                    locale = Locale.TAIWAN;
                }
                break;
            case 115813537:
                if (str.equals("zh-MO")) {
                    locale = Locale.TAIWAN;
                }
                break;
            case 115813762:
                if (str.equals("zh-TW")) {
                    locale = Locale.TAIWAN;
                }
                break;
            default:
                locale = new Locale(str);
                break;
        }
        configuration.setLocale(locale);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.getClass();
        contextCreateConfigurationContext.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
        l = str;
        mb1.b(new tr(null, null, null, 47, null, str, null));
        return contextCreateConfigurationContext;
    }

    public static final iq J(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.getClass();
        if (!clientAPMConfig.getEnabled()) {
            return new iq();
        }
        StabilityConfig stabilityConfig = clientAPMConfig.getStabilityConfig();
        return new iq(stabilityConfig.getCrashEnabled(), stabilityConfig.getCrashEnabled(), stabilityConfig.getAnrEnabled(), stabilityConfig.getCrashEnabled(), stabilityConfig.getLagMonitorEnabled() || stabilityConfig.getAnrEnabled(), stabilityConfig.getLagMonitorEnabled(), stabilityConfig.hasLagNotifyMs() ? stabilityConfig.getLagNotifyMs() : 250L, stabilityConfig.hasLagReportMs() ? stabilityConfig.getLagReportMs() : 1000L, stabilityConfig.hasFreezeMs() ? stabilityConfig.getFreezeMs() : DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, stabilityConfig.hasSampleIntervalMs() ? stabilityConfig.getSampleIntervalMs() : 50L);
    }

    public static final String K(Continuation continuation) {
        Object objH;
        if (continuation instanceof kw2) {
            return ((kw2) continuation).toString();
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(continuation + '@' + p(continuation));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m809exceptionOrNullimpl(objH) != null) {
            objH = continuation.getClass().getName() + '@' + p(continuation);
        }
        return (String) objH;
    }

    public static a a(int i2, int i3, BufferOverflow bufferOverflow) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if (i2 == -2) {
            if (bufferOverflow != BufferOverflow.SUSPEND) {
                return new ym1(1, bufferOverflow);
            }
            m41.W8.getClass();
            return new a(k41.a());
        }
        if (i2 == -1) {
            if (bufferOverflow == BufferOverflow.SUSPEND) {
                return new ym1(1, BufferOverflow.DROP_OLDEST);
            }
            zg0.p("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i2 == 0) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new a(0) : new ym1(1, bufferOverflow);
        }
        if (i2 != Integer.MAX_VALUE) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new a(i2) : new ym1(i2, bufferOverflow);
        }
        return new a(Integer.MAX_VALUE);
    }

    public static final void b(HashMap map) {
        map.getClass();
        int[] iArrT = t(os6.a.d());
        map.put("_cpu_hertz", String.valueOf(m() / 1024));
        map.put("_device_rom", String.valueOf(((x() / 1024) / 1024) / 1024));
        map.put("_device_ram", gx.d());
        map.put("_device_screen_h", String.valueOf(iArrT[1]));
        map.put("_device_screen_w", String.valueOf(iArrT[0]));
        map.put(TrackingParamKeys.OS_VERSION, Build.VERSION.RELEASE);
    }

    public static void d(long j2, bt0 bt0Var, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j3;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            zg0.p("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((ByteString) arrayList4.get(i9)).size() < i8) {
                zg0.p("Failed requirement.");
                return;
            }
        }
        ByteString byteString = (ByteString) arrayList.get(i3);
        ByteString byteString2 = (ByteString) arrayList4.get(i4 - 1);
        if (i8 == byteString.size()) {
            int iIntValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            ByteString byteString3 = (ByteString) arrayList4.get(i10);
            i5 = i10;
            i6 = iIntValue;
            byteString = byteString3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (byteString.getByte(i8) == byteString2.getByte(i8)) {
            int iMin = Math.min(byteString.size(), byteString2.size());
            int i11 = 0;
            for (int i12 = i8; i12 < iMin && byteString.getByte(i12) == byteString2.getByte(i12); i12++) {
                i11++;
            }
            long j4 = (bt0Var.b / 4) + j2 + 2 + ((long) i11) + 1;
            bt0Var.v0(-i11);
            bt0Var.v0(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                bt0Var.v0(byteString.getByte(i8) & 255);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((ByteString) arrayList4.get(i5)).size()) {
                    bt0Var.v0(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    j2b.h("Check failed.");
                    return;
                }
            }
            bt0 bt0Var2 = new bt0();
            bt0Var.v0(((int) ((bt0Var2.b / 4) + j4)) * (-1));
            d(j4, bt0Var2, i13, arrayList4, i5, i4, arrayList5);
            bt0Var.j(bt0Var2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((ByteString) arrayList4.get(i15 - 1)).getByte(i8) != ((ByteString) arrayList4.get(i15)).getByte(i8)) {
                i14++;
            }
        }
        long j5 = (bt0Var.b / 4) + j2 + 2 + ((long) (i14 * 2));
        bt0Var.v0(i14);
        bt0Var.v0(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int i17 = ((ByteString) arrayList4.get(i16)).getByte(i8);
            if (i16 == i5 || i17 != ((ByteString) arrayList4.get(i16 - 1)).getByte(i8)) {
                bt0Var.v0(i17 & 255);
            }
        }
        bt0 bt0Var3 = new bt0();
        int i18 = i5;
        while (i18 < i4) {
            byte b2 = ((ByteString) arrayList4.get(i18)).getByte(i8);
            int i19 = i18 + 1;
            int i20 = i19;
            while (true) {
                if (i20 >= i4) {
                    i20 = i4;
                    break;
                } else if (b2 != ((ByteString) arrayList4.get(i20)).getByte(i8)) {
                    break;
                } else {
                    i20++;
                }
            }
            if (i19 == i20 && i8 + 1 == ((ByteString) arrayList4.get(i18)).size()) {
                bt0Var.v0(((Number) arrayList5.get(i18)).intValue());
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i20;
            } else {
                bt0Var.v0(((int) ((bt0Var3.b / 4) + j5)) * (-1));
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i20;
                d(j3, bt0Var3, i8 + 1, arrayList, i18, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j5 = j3;
            i18 = i7;
            arrayList5 = arrayList3;
        }
        bt0Var.j(bt0Var3);
    }

    public static final Bundle e(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 == null) {
                bundle.putString(str, null);
            } else if (objComponent2 instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) objComponent2).booleanValue());
            } else if (objComponent2 instanceof Byte) {
                bundle.putByte(str, ((Number) objComponent2).byteValue());
            } else if (objComponent2 instanceof Character) {
                bundle.putChar(str, ((Character) objComponent2).charValue());
            } else if (objComponent2 instanceof Double) {
                bundle.putDouble(str, ((Number) objComponent2).doubleValue());
            } else if (objComponent2 instanceof Float) {
                bundle.putFloat(str, ((Number) objComponent2).floatValue());
            } else if (objComponent2 instanceof Integer) {
                bundle.putInt(str, ((Number) objComponent2).intValue());
            } else if (objComponent2 instanceof Long) {
                bundle.putLong(str, ((Number) objComponent2).longValue());
            } else if (objComponent2 instanceof Short) {
                bundle.putShort(str, ((Number) objComponent2).shortValue());
            } else if (objComponent2 instanceof Bundle) {
                bundle.putBundle(str, (Bundle) objComponent2);
            } else if (objComponent2 instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) objComponent2);
            } else if (objComponent2 instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) objComponent2);
            } else if (objComponent2 instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) objComponent2);
            } else if (objComponent2 instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) objComponent2);
            } else if (objComponent2 instanceof char[]) {
                bundle.putCharArray(str, (char[]) objComponent2);
            } else if (objComponent2 instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) objComponent2);
            } else if (objComponent2 instanceof float[]) {
                bundle.putFloatArray(str, (float[]) objComponent2);
            } else if (objComponent2 instanceof int[]) {
                bundle.putIntArray(str, (int[]) objComponent2);
            } else if (objComponent2 instanceof long[]) {
                bundle.putLongArray(str, (long[]) objComponent2);
            } else if (objComponent2 instanceof short[]) {
                bundle.putShortArray(str, (short[]) objComponent2);
            } else if (objComponent2 instanceof Object[]) {
                Class<?> componentType = objComponent2.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) objComponent2);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) objComponent2);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) objComponent2);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        zg0.j(34, "Illegal value array type ", componentType.getCanonicalName(), " for key \"", str);
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) objComponent2);
                }
            } else if (objComponent2 instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) objComponent2);
            } else if (objComponent2 instanceof IBinder) {
                bundle.putBinder(str, (IBinder) objComponent2);
            } else if (objComponent2 instanceof Size) {
                tt0.a(bundle, str, (Size) objComponent2);
            } else {
                if (!(objComponent2 instanceof SizeF)) {
                    zg0.j(34, "Illegal value type ", objComponent2.getClass().getCanonicalName(), " for key \"", str);
                    return null;
                }
                tt0.b(bundle, str, (SizeF) objComponent2);
            }
        }
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    public static int f() {
        int i2;
        char c2;
        int iC;
        if (d) {
            return b;
        }
        StringBuilder sb = new StringBuilder("device_level_cache_v1_sdk_");
        int i3 = Build.VERSION.SDK_INT;
        sb.append(i3);
        String string = sb.toString();
        int i4 = 2;
        Integer numValueOf = null;
        if (j36.a(string) && (iC = j36.c(string, -1)) >= 0 && iC <= 2) {
            numValueOf = Integer.valueOf(iC);
        }
        if (numValueOf != null) {
            b = numValueOf.intValue();
            d = true;
            return b;
        }
        if (i3 >= 28) {
            Integer num = g;
            if (num != null) {
                i2 = num.intValue();
            } else {
                i2 = z69.i();
                int iF = z69.f();
                for (Display display : ((DisplayManager) AppConfig.INSTANCE.getApplication().getSystemService("display")).getDisplays()) {
                    for (Display.Mode mode : display.getSupportedModes()) {
                        if (mode.getPhysicalHeight() * mode.getPhysicalWidth() > i2 * iF) {
                            i2 = mode.getPhysicalWidth();
                        }
                    }
                }
                g = Integer.valueOf(i2);
            }
            if (i2 <= 720) {
                i4 = 0;
            } else {
                float fY = y() / 1.0737418E9f;
                char c3 = 3;
                if (fY <= 2.0f) {
                    c2 = 0;
                } else if (fY <= 3.56f) {
                    c2 = 1;
                } else if (fY <= 6.0f) {
                    c2 = 2;
                } else {
                    c2 = fY <= 8.0f ? (char) 3 : (char) 4;
                }
                int cpuMaxFreq = SBUtil.getCpuMaxFreq();
                int iM = cpuMaxFreq == -1 ? m() / 1000 : cpuMaxFreq / 1000;
                if (iM <= 1800) {
                    c3 = 0;
                } else if (iM <= 2000) {
                    c3 = 1;
                } else if (iM <= 2500) {
                    c3 = 2;
                }
                int cpuLdCaches = SBUtil.getCpuLdCaches();
                if (c2 == 0 || c2 == 1 || c3 == 0 || (cpuLdCaches != -1 && cpuLdCaches < 32)) {
                    i4 = 0;
                } else if (c2 == 2 && c3 >= 1) {
                    i4 = 1;
                } else if (c2 <= 2) {
                    i4 = -1;
                } else if (c3 <= 1) {
                    i4 = 1;
                }
            }
        } else {
            i4 = 0;
        }
        b = i4;
        d = true;
        if (i4 >= 0) {
            j36.d(i4, "device_level_cache_v1_sdk_" + Build.VERSION.SDK_INT);
        }
        return i4;
    }

    public static void g(Object obj, String str, String str2) {
        if (Log.isLoggable(w(str), 3)) {
            String.format(str2, obj);
        }
    }

    public static void h(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            bk1 bk1Var = (bk1) obj;
            tz1 tz1Var = new tz1(bk1Var);
            for (xd8 xd8Var : bk1Var.b) {
                boolean z = bk1Var.e == 0;
                uz1 uz1Var = new uz1(xd8Var, !z);
                if (!map.containsKey(uz1Var)) {
                    map.put(uz1Var, new HashSet());
                }
                Set set = (Set) map.get(uz1Var);
                if (!set.isEmpty() && z) {
                    my5.i("Multiple components provide ", xd8Var, ".");
                    return;
                }
                set.add(tz1Var);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (tz1 tz1Var2 : (Set) it.next()) {
                for (af2 af2Var : tz1Var2.a.c) {
                    if (af2Var.c == 0) {
                        Set<tz1> set2 = (Set) map.get(new uz1(af2Var.a, af2Var.b == 2));
                        if (set2 != null) {
                            for (tz1 tz1Var3 : set2) {
                                tz1Var2.b.add(tz1Var3);
                                tz1Var3.c.add(tz1Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<tz1> hashSet = new HashSet();
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        for (tz1 tz1Var4 : hashSet) {
            if (tz1Var4.c.isEmpty()) {
                hashSet2.add(tz1Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            tz1 tz1Var5 = (tz1) hashSet2.iterator().next();
            hashSet2.remove(tz1Var5);
            i2++;
            for (tz1 tz1Var6 : tz1Var5.b) {
                tz1Var6.c.remove(tz1Var5);
                if (tz1Var6.c.isEmpty()) {
                    hashSet2.add(tz1Var6);
                }
            }
        }
        if (i2 == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (tz1 tz1Var7 : hashSet) {
            if (!tz1Var7.c.isEmpty() && !tz1Var7.b.isEmpty()) {
                arrayList2.add(tz1Var7.a);
            }
        }
        throw new DependencyCycleException(arrayList2);
    }

    public static void i(Exception exc, String str, String str2) {
        String strW = w(str);
        if (Log.isLoggable(strW, 6)) {
            Log.e(strW, str2, exc);
        }
    }

    public static final Object j(d38 d38Var, String str, ContinuationImpl continuationImpl) {
        Object objC = d38Var.c(str, new s8a(18), continuationImpl);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }

    public static int k(int i2, byte[] bArr) {
        byte b2;
        while (i2 < bArr.length && (b2 = bArr[i2]) != 10) {
            if (Character.isDigit(b2)) {
                int i3 = i2 + 1;
                while (i3 < bArr.length && Character.isDigit(bArr[i3])) {
                    i3++;
                }
                return Integer.parseInt(new String(bArr, 0, i2, i3 - i2));
            }
            i2++;
        }
        return -1;
    }

    public static long l() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static int m() {
        int i2;
        int i3;
        int iC;
        int iK = -1;
        if (c != -1) {
            return c;
        }
        boolean z = false;
        Integer numValueOf = null;
        if (j36.a("device_level_cpu_freq_v2") && (iC = j36.c("device_level_cpu_freq_v2", 0)) > 0) {
            numValueOf = Integer.valueOf(iC);
        }
        if (numValueOf != null && numValueOf.intValue() > 0) {
            c = numValueOf.intValue();
            return c;
        }
        try {
            int cpuCoreNumber = SBUtil.getCpuCoreNumber();
            if (cpuCoreNumber == 1) {
                try {
                    cpuCoreNumber = n("/sys/devices/system/cpu/possible");
                    if (cpuCoreNumber == -1) {
                        cpuCoreNumber = n("/sys/devices/system/cpu/present");
                    }
                    if (cpuCoreNumber == -1) {
                        cpuCoreNumber = new File("/sys/devices/system/cpu/").listFiles(f4006h).length;
                    }
                } catch (NullPointerException | SecurityException unused) {
                    cpuCoreNumber = -1;
                }
            }
            boolean z2 = cpuCoreNumber > 0;
            i2 = -1;
            for (int i4 = 0; i4 < cpuCoreNumber; i4++) {
                try {
                    File file = new File("/sys/devices/system/cpu/cpu" + i4 + "/cpufreq/cpuinfo_max_freq");
                    if (file.exists() && file.canRead()) {
                        byte[] bArr = new byte[128];
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            int i5 = fileInputStream.read(bArr);
                            if (i5 > 0) {
                                int i6 = 0;
                                while (i6 < i5 && Character.isDigit(bArr[i6])) {
                                    i6++;
                                }
                                if (i6 != 0) {
                                    int i7 = Integer.parseInt(new String(bArr, 0, i6));
                                    if (i7 > i2) {
                                        i2 = i7;
                                    }
                                    fileInputStream.close();
                                }
                            }
                        } catch (NumberFormatException unused2) {
                        } catch (Throwable th) {
                            fileInputStream.close();
                            throw th;
                        }
                        fileInputStream.close();
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                } catch (IOException unused3) {
                    iK = i2;
                }
            }
            if (i2 == -1) {
                FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
                try {
                    byte[] bArr2 = new byte[1024];
                    try {
                        int i8 = fileInputStream2.read(bArr2);
                        int i9 = 0;
                        loop2: while (i9 < i8) {
                            byte b2 = bArr2[i9];
                            if (b2 == 10 || i9 == 0) {
                                if (b2 == 10) {
                                    i9++;
                                }
                                for (int i10 = i9; i10 < i8; i10++) {
                                    int i11 = i10 - i9;
                                    if (bArr2[i10] != "cpu MHz".charAt(i11)) {
                                        break;
                                    }
                                    if (i11 == 6) {
                                        iK = k(i10, bArr2);
                                        break loop2;
                                    }
                                }
                            }
                            i9++;
                        }
                    } catch (IOException | NumberFormatException unused4) {
                    }
                    iK *= 1000;
                    if (iK <= i2) {
                        iK = i2;
                    }
                    fileInputStream2.close();
                    i2 = iK;
                } catch (Throwable th2) {
                    fileInputStream2.close();
                    throw th2;
                }
            } else {
                z = z2;
            }
        } catch (IOException unused5) {
        }
        c = i2;
        if (z && c > 0 && (i3 = c) > 0) {
            j36.d(i3, "device_level_cpu_freq_v2");
        }
        return c;
    }

    public static int n(String str) throws Throwable {
        int iIntValue = -1;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                if (line != null && line.matches("0-[\\d]+$")) {
                    iIntValue = Integer.valueOf(line.substring(2)).intValue() + 1;
                }
                try {
                    fileInputStream2.close();
                } catch (IOException unused) {
                }
                return iIntValue;
            } catch (IOException unused2) {
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return -1;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String o() {
        Object objH;
        String strH;
        if (f != null) {
            return f;
        }
        String str = "";
        String str2 = null;
        if (j36.a("device_level_cpu_hardware")) {
            j36 j36Var = j36.a;
            try {
                px8 px8Var = Result.Companion;
                MMKV mmkvB = j36Var.b("cms_common_mmkv");
                if (mmkvB == null || (strH = mmkvB.h("device_level_cpu_hardware", "")) == null) {
                    strH = "";
                }
                objH = Result.m806constructorimpl(strH);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m812isFailureimpl(objH)) {
                objH = "";
            }
            String str3 = (String) objH;
            if (!str3.isEmpty()) {
                str2 = str3;
            }
        }
        f = str2;
        if (f != null && !f.isEmpty()) {
            return f;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    str = line;
                    f = Build.HARDWARE;
                    E(f);
                    return f;
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            if (str.contains("Hardware")) {
                String[] strArrSplit = str.split(":\\s+", 2);
                if (strArrSplit.length > 1) {
                    f = strArrSplit[1];
                    E(f);
                    String str4 = f;
                    bufferedReader.close();
                    return str4;
                }
            }
            bufferedReader.close();
        } catch (IOException unused) {
        }
        f = Build.HARDWARE;
        E(f);
        return f;
    }

    public static final String p(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static dx q(Context context) {
        if (dx.q == null) {
            synchronized (dx.r) {
                try {
                    if (dx.q == null) {
                        dx.q = new dx(context);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        dx dxVar = dx.q;
        dxVar.getClass();
        return dxVar;
    }

    public static Gson r() {
        return qc4.a;
    }

    public static String s() {
        String str = l;
        if (str != null && str.length() != 0) {
            String str2 = l;
            str2.getClass();
            return str2;
        }
        g gVar = g.a;
        String strE = null;
        try {
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            strE = g58Var.e("app_current_language");
            l = strE;
            String strD = D(l);
            mb1.b(new tr(null, null, null, 47, null, strD, null));
            return strD;
        } catch (Exception unused) {
        }
    }

    public static final int[] t(Activity activity) {
        int i2 = z69.i();
        int iF = z69.f();
        if (activity == null) {
            return new int[]{i2, iF};
        }
        try {
            Display[] displays = ((DisplayManager) activity.getSystemService("display")).getDisplays();
            displays.getClass();
            for (Display display : displays) {
                Display.Mode[] supportedModes = display.getSupportedModes();
                supportedModes.getClass();
                for (Display.Mode mode : supportedModes) {
                    if (mode.getPhysicalWidth() * mode.getPhysicalHeight() > i2 * iF) {
                        i2 = mode.getPhysicalWidth();
                        iF = mode.getPhysicalHeight();
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new int[]{i2, iF};
    }

    public static String u() {
        Context applicationContext = AppConfig.INSTANCE.getApplication().getApplicationContext();
        AtomicBoolean atomicBoolean = t07.a;
        applicationContext.getClass();
        Object systemService = t07.a(applicationContext).getSystemService("phone");
        n07 n07VarC = null;
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        String simOperator = telephonyManager != null ? telephonyManager.getSimOperator() : null;
        if (TextUtils.isEmpty(simOperator)) {
            try {
                n07VarC = t07.c(applicationContext);
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception unused) {
            }
            return (n07VarC != null && n07VarC.c && n07VarC.b && n07VarC.d == 1) ? TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI : "unknown";
        }
        if ("46001".equals(simOperator) || "46006".equals(simOperator) || "46009".equals(simOperator)) {
            return AppConstants.OPERATOR_TYPE_CHINA_UNICOM;
        }
        if ("46000".equals(simOperator) || "46002".equals(simOperator) || "46004".equals(simOperator) || "46007".equals(simOperator)) {
            return AppConstants.OPERATOR_TYPE_CHINA_MOBILE;
        }
        return ("46003".equals(simOperator) || "46005".equals(simOperator) || "46011".equals(simOperator)) ? AppConstants.OPERATOR_TYPE_CHINA_TELECOM : "unknown";
    }

    public static int v() {
        try {
            Application application = AppConfig.INSTANCE.getApplication();
            AtomicBoolean atomicBoolean = t07.a;
            application.getClass();
            n07 n07VarC = t07.c(application);
            int i2 = n07VarC.d;
            if (i2 == 0) {
                t07.k();
            }
            if (!n07VarC.c || !n07VarC.b) {
                return -4;
            }
            if (i2 == 1) {
                return 1;
            }
            if (i2 != 0) {
                return i2 + 2000;
            }
            try {
                int i3 = n07VarC.e;
                if (i3 == 20) {
                    return 5;
                }
                switch (i3) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 3;
                    case 13:
                        return 4;
                    default:
                        return -1;
                }
            } catch (Exception unused) {
                Log.e("kiss", "获取网络类型失败");
                return -3;
            }
        } catch (Exception unused2) {
            return 0;
        }
    }

    public static String w(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    public static long x() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static long y() {
        Object objH;
        Long lValueOf;
        if (e >= 0) {
            return e;
        }
        if (j36.a("device_level_total_mem")) {
            j36 j36Var = j36.a;
            try {
                px8 px8Var = Result.Companion;
                MMKV mmkvB = j36Var.b("cms_common_mmkv");
                objH = Result.m806constructorimpl(Long.valueOf(mmkvB != null ? mmkvB.f(0L, "device_level_total_mem") : 0L));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m812isFailureimpl(objH)) {
                objH = 0L;
            }
            long jLongValue = ((Number) objH).longValue();
            if (jLongValue > 0) {
                lValueOf = Long.valueOf(jLongValue);
            } else {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf != null && lValueOf.longValue() > 0) {
            e = lValueOf.longValue();
            return e;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) AppConfig.INSTANCE.getApplication().getSystemService("activity")).getMemoryInfo(memoryInfo);
        e = memoryInfo.totalMem;
        long j2 = e;
        if (j2 > 0) {
            j36 j36Var2 = j36.a;
            try {
                px8 px8Var3 = Result.Companion;
                MMKV mmkvB2 = j36Var2.b("cms_common_mmkv");
                Result.m806constructorimpl(mmkvB2 != null ? Boolean.valueOf(mmkvB2.n(j2, "device_level_total_mem")) : null);
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                js1.u(th2);
            }
        }
        return e;
    }

    public static Boolean z() {
        return Boolean.valueOf(f() == 0);
    }

    public abstract void F(e5a e5aVar, e5a e5aVar2, Window window, View view, boolean z, boolean z2);

    public void c(Window window) {
        window.getClass();
    }
}
