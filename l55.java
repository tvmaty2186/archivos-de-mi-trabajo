package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.alibaba.netspeed.network.Channel$ConnectionType;
import com.applovin.shadow.okio.Utf8;
import com.crazymaple.eventtracking.apm.EventResult;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider;
import com.facebook.yoga.YogaMeasureMode;
import com.google.common.collect.f1;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.abc;
import defpackage.ew8;
import defpackage.ki1;
import defpackage.lw3;
import defpackage.xh5;
import defpackage.xj6;
import java.io.File;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.joda.time.DateTimeZone;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l55 implements sr1, ReactNativeFeatureFlagsProvider {
    public static final ye2 b = new ye2(1.0f, 1.0f);
    public static final k53 c = new k53(8);
    public static final xn9 d = new xn9(1);
    public static final yn9 e = new yn9(1);
    public static boolean f = true;
    public static Field g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f3542h;
    public final /* synthetic */ int a;

    public /* synthetic */ l55(int i2) {
        this.a = i2;
    }

    public static Channel$ConnectionType A(int i2, int i3, boolean z) {
        if (!z) {
            return Channel$ConnectionType.CONNECTION_NONE;
        }
        if (i2 == 0) {
            switch (i3) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return Channel$ConnectionType.CONNECTION_2G;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return Channel$ConnectionType.CONNECTION_3G;
                case 13:
                case 18:
                    return Channel$ConnectionType.CONNECTION_4G;
                case 19:
                default:
                    return Channel$ConnectionType.CONNECTION_UNKNOWN_CELLULAR;
                case 20:
                    return Channel$ConnectionType.CONNECTION_5G;
            }
        }
        if (i2 == 1) {
            return Channel$ConnectionType.CONNECTION_WIFI;
        }
        if (i2 == 6) {
            return Channel$ConnectionType.CONNECTION_4G;
        }
        if (i2 == 7) {
            return Channel$ConnectionType.CONNECTION_BLUETOOTH;
        }
        if (i2 != 9) {
            return i2 != 17 ? Channel$ConnectionType.CONNECTION_UNKNOWN : Channel$ConnectionType.CONNECTION_VPN;
        }
        return Channel$ConnectionType.CONNECTION_ETHERNET;
    }

    public static Object B(zu5 zu5Var) {
        Object obj;
        xz8.u(zu5Var.isDone(), "Future was expected to be done: %s", zu5Var);
        boolean z = false;
        while (true) {
            try {
                obj = zu5Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final int C(SerialDescriptor serialDescriptor, fj5 fj5Var, String str) {
        serialDescriptor.getClass();
        fj5Var.getClass();
        str.getClass();
        T(fj5Var, serialDescriptor);
        int iC = serialDescriptor.c(str);
        if (iC != -3 || !fj5Var.a.f3504i) {
            return iC;
        }
        wt9 wt9Var = fj5Var.c;
        r55 r55Var = new r55(2, serialDescriptor, fj5Var);
        wt9Var.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) wt9Var.b;
        Map map = (Map) concurrentHashMap.get(serialDescriptor);
        k53 k53Var = c;
        Object obj = map != null ? map.get(k53Var) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = r55Var.invoke();
            Object concurrentHashMap2 = concurrentHashMap.get(serialDescriptor);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(serialDescriptor, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(k53Var, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int D(SerialDescriptor serialDescriptor, fj5 fj5Var, String str, String str2) {
        serialDescriptor.getClass();
        fj5Var.getClass();
        str.getClass();
        int iC = C(serialDescriptor, fj5Var, str);
        if (iC != -3) {
            return iC;
        }
        throw new SerializationException(serialDescriptor.h() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static Object E(Iterable iterable) {
        Object next;
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return v10.c(1, list);
        }
        gha.e();
        return null;
    }

    public static final int F(float f2, YogaMeasureMode yogaMeasureMode) {
        yogaMeasureMode.getClass();
        int i2 = na6.$EnumSwitchMapping$0[yogaMeasureMode.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec((int) f2, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824);
    }

    public static Object G(AbstractCollection abstractCollection) {
        Iterator it = abstractCollection.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder("expected one element but was: <");
        sb.append(next);
        for (int i2 = 0; i2 < 4 && it.hasNext(); i2++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final h09 H(View view) {
        View view2 = view;
        while (!(view2 instanceof h09)) {
            Object parent = view2.getParent();
            if (parent == null) {
                return null;
            }
            yzb.d(parent instanceof View);
            view2 = (View) parent;
        }
        return (h09) view2;
    }

    public static long I(double d2) {
        xz8.j(N(d2), "not a normal value");
        int exponent = Math.getExponent(d2);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static final Point K(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }

    public static final void L(CoroutineContext coroutineContext, Throwable th) {
        Throwable runtimeException;
        Iterator it = qs1.a.iterator();
        while (it.hasNext()) {
            try {
                ((ps1) it.next()).handleException(coroutineContext, th);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    nd3.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            nd3.a(th, new DiagnosticCoroutineContextException(coroutineContext));
        } catch (Throwable unused2) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean M(fj5 fj5Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        fj5Var.getClass();
        if (fj5Var.a.b) {
            return true;
        }
        List annotations = serialDescriptor.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof xj5) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(double d2) {
        return Math.getExponent(d2) <= 1023;
    }

    public static boolean O(byte b2) {
        return b2 > -65;
    }

    public static final boolean P(c28 c28Var, long j) {
        c28Var.getClass();
        long j2 = c28Var.c;
        float fB = vc7.b(j2);
        float fC = vc7.c(j2);
        return fB < 0.0f || fB > ((float) ((int) (j >> 32))) || fC < 0.0f || fC > ((float) ((int) (j & 4294967295L)));
    }

    public static final boolean Q(c28 c28Var, long j, long j2) {
        c28Var.getClass();
        if (c28Var.f399h != 1) {
            return P(c28Var, j);
        }
        long j3 = c28Var.c;
        float fB = vc7.b(j3);
        float fC = vc7.c(j3);
        return fB < (-mm9.d(j2)) || fB > mm9.d(j2) + ((float) ((int) (j >> 32))) || fC < (-mm9.b(j2)) || fC > mm9.b(j2) + ((float) ((int) (j & 4294967295L)));
    }

    public static ry0 R(final CoroutineContext coroutineContext, final Function2 function2) {
        final CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        coroutineContext.getClass();
        coroutineStart.getClass();
        return l8c.l(new py0() { // from class: androidx.work.b
            @Override // defpackage.py0
            public final Object attachCompleter(androidx.concurrent.futures.b bVar) {
                xj6 xj6Var = xj6.f4567h;
                CoroutineContext coroutineContext2 = coroutineContext;
                lw3 lw3Var = new lw3((xh5) coroutineContext2.get(xj6Var), 16);
                DirectExecutor directExecutor = DirectExecutor.INSTANCE;
                ew8 ew8Var = bVar.c;
                if (ew8Var != null) {
                    ew8Var.addListener(lw3Var, directExecutor);
                }
                return ki1.C(abc.b(coroutineContext2), null, coroutineStart, new ListenableFutureKt$launchFuture$1$2(function2, bVar, null), 1);
            }
        });
    }

    public static String S(Locale locale) {
        return ln4.c(ln4.a(ln4.b(locale)));
    }

    public static final void T(fj5 fj5Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        fj5Var.getClass();
        Intrinsics.b(serialDescriptor.getKind(), pz9.r);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc A[RETURN] */
    public static final KSerializer U(oc2 oc2Var, KType kType, boolean z) {
        KSerializer kSerializerD;
        KSerializer kSerializerI;
        r28 r28Var;
        KClass kClassE = qhc.E(kType);
        boolean zIsMarkedNullable = kType.isMarkedNullable();
        List<KTypeProjection> arguments = kType.getArguments();
        ArrayList arrayList = new ArrayList(dd1.o(arguments, 10));
        for (KTypeProjection kTypeProjection : arguments) {
            kTypeProjection.getClass();
            KType type = kTypeProjection.getType();
            if (type == null) {
                kd4.g(kTypeProjection.getType(), "Star projections in type arguments are not allowed, but had ");
                return null;
            }
            arrayList.add(type);
        }
        if (arrayList.isEmpty()) {
            if (rv.H(kClassE).isInterface()) {
                oc2.h(oc2Var, kClassE);
            }
            lc9 lc9Var = mc9.a;
            if (zIsMarkedNullable) {
                kSerializerD = mc9.b.d(kClassE);
            } else {
                kSerializerD = mc9.a.d(kClassE);
                if (kSerializerD == null) {
                    kSerializerD = null;
                }
            }
        } else {
            oc2Var.getClass();
            lc9 lc9Var2 = mc9.a;
            Object objC = !zIsMarkedNullable ? mc9.c.c(kClassE, arrayList) : mc9.d.c(kClassE, arrayList);
            if (Result.m812isFailureimpl(objC)) {
                objC = null;
            }
            kSerializerD = (KSerializer) objC;
        }
        if (kSerializerD != null) {
            return kSerializerD;
        }
        if (arrayList.isEmpty()) {
            kSerializerI = f94.I(kClassE);
            if (kSerializerI == null) {
                oc2.h(oc2Var, kClassE);
                if (rv.H(kClassE).isInterface()) {
                    r28Var = new r28(kClassE);
                    kSerializerI = r28Var;
                } else {
                    kSerializerI = null;
                }
            }
            if (kSerializerI != null) {
                if (zIsMarkedNullable) {
                    return mq5.E(kSerializerI);
                }
                return kSerializerI;
            }
        } else {
            ArrayList arrayListJ = f94.J(oc2Var, arrayList, z);
            if (arrayListJ != null) {
                KSerializer kSerializerC = f94.C(kClassE, arrayListJ, new nc9(arrayList, 0));
                if (kSerializerC == null) {
                    oc2Var.g(kClassE, arrayListJ);
                    if (rv.H(kClassE).isInterface()) {
                        r28Var = new r28(kClassE);
                        kSerializerI = r28Var;
                    } else {
                        kSerializerI = null;
                    }
                } else {
                    kSerializerI = kSerializerC;
                }
                if (kSerializerI != null) {
                    if (zIsMarkedNullable) {
                        return mq5.E(kSerializerI);
                    }
                    return kSerializerI;
                }
            }
        }
        return null;
    }

    public static void W(List list, k48 k48Var, int i2, int i3) {
        for (int size = list.size() - 1; size > i3; size--) {
            if (k48Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            list.remove(i4);
        }
    }

    public static String X(Channel$ConnectionType channel$ConnectionType) {
        switch (i41.a[channel$ConnectionType.ordinal()]) {
            case 1:
                return "2G";
            case 2:
                return "3G";
            case 3:
                return "4G";
            case 4:
                return "5G";
            case 5:
                return "WIFI";
            case 6:
                return "BLUETOOTH";
            case 7:
                return "ETHERNET";
            case 8:
                return "NONE";
            case 9:
            default:
                return "UNKNOWN";
            case 10:
                return "VPN";
            case 11:
                return "UNKNOWN_CELLULAR";
        }
    }

    public static Object[] Y(Iterable iterable) {
        return (iterable instanceof Collection ? (Collection) iterable : f1.b(iterable.iterator())).toArray();
    }

    public static Object[] Z(Iterable iterable, Object[] objArr) {
        return (iterable instanceof Collection ? (Collection) iterable : f1.b(iterable.iterator())).toArray(objArr);
    }

    public static String a0(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static void k(int i2, int i3) {
        String strH;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strH = te6.H("%s (%s) must not be negative", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    zg0.p(dv9.h("negative size: ", i3));
                    return;
                }
                strH = te6.H("%s (%s) must be less than size (%s)", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strH);
        }
    }

    public static void l(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (!O(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !O(b4) && !O(b5)) {
                int i3 = ((b2 & 7) << 18) | ((b3 & Utf8.REPLACEMENT_BYTE) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE);
                cArr[i2] = (char) ((i3 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                cArr[i2 + 1] = (char) ((i3 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                return;
            }
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public static void m(byte b2, byte b3, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (b2 < -62 || O(b3)) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i2] = (char) (((b2 & 31) << 6) | (b3 & Utf8.REPLACEMENT_BYTE));
    }

    public static void n(byte b2, byte b3, byte b4, char[] cArr, int i2) throws InvalidProtocolBufferException {
        if (O(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || O(b4)))) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i2] = (char) (((b2 & 15) << 12) | ((b3 & Utf8.REPLACEMENT_BYTE) << 6) | (b4 & Utf8.REPLACEMENT_BYTE));
    }

    public static boolean o(Iterable iterable, Collection collection) {
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        iterable.getClass();
        return te6.L(collection, iterable.iterator());
    }

    public static String p(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return sb.toString();
    }

    public static void q(int i2, int i3, int i4) {
        String strX;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strX = x(i2, i4, "start index");
            } else {
                strX = (i3 < 0 || i3 > i4) ? x(i3, i4, "end index") : te6.H("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strX);
        }
    }

    public static double r(double d2, double d3) {
        if (fy2.a(d2)) {
            return d3;
        }
        if (fy2.a(d3) || d2 == d3) {
            return d2;
        }
        return Double.NaN;
    }

    public static final boolean s(c28 c28Var) {
        c28Var.getClass();
        return !c28Var.g && c28Var.d;
    }

    public static final boolean t(c28 c28Var) {
        c28Var.getClass();
        return (c28Var.b() || !c28Var.g || c28Var.d) ? false : true;
    }

    public static final boolean u(c28 c28Var) {
        c28Var.getClass();
        return c28Var.g && !c28Var.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] v(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            jArr[i2] = iArr[i2];
        }
        return jArr;
    }

    public static qy6 w(Context context, String str, List list) {
        context.getClass();
        list.getClass();
        qy6 qy6Var = new qy6(context);
        qy6Var.m = z69.m((Activity) context) ? CollectionsKt.l0(list, 4) : CollectionsKt.l0(list, 3);
        if (str == null) {
            str = "";
        }
        qy6Var.n = str;
        return qy6Var;
    }

    public static String x(int i2, int i3, String str) {
        if (i2 < 0) {
            return te6.H("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return te6.H("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        zg0.p(dv9.h("negative size: ", i3));
        return null;
    }

    public static Set y(ArrayList arrayList, List list, tp tpVar) {
        list.getClass();
        Map mapA = kc4.a(new yr(arrayList));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapA.entrySet()) {
            if (((Number) entry.getValue()).intValue() == 1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : list) {
            String eventId = ((EventResult) obj).getEventId();
            Object arrayList2 = linkedHashMap2.get(eventId);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(eventId, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str = (String) entry2.getKey();
            EventResult eventResult = (EventResult) CollectionsKt.f0((List) entry2.getValue());
            if (!setKeySet.contains(str) || eventResult == null || !tpVar.a(eventResult)) {
                str = null;
            }
            if (str != null) {
                arrayList3.add(str);
            }
        }
        return CollectionsKt.t0(arrayList3);
    }

    public static boolean z(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = z(file2) && z;
        }
        return z;
    }

    public float J(View view) {
        if (f) {
            try {
                return dfb.a(view);
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
        return view.getAlpha();
    }

    public void V(View view, float f2) {
        if (f) {
            try {
                dfb.b(view, f2);
                return;
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
        view.setAlpha(f2);
    }

    public r61 a(Object obj, DateTimeZone dateTimeZone) {
        return ISOChronology.getInstance(dateTimeZone);
    }

    public r61 b(Object obj, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        return r61Var == null ? ISOChronology.getInstance() : r61Var;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cdpInteractionMetricsEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean commonTestFlag() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cxxNativeAnimatedEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cxxNativeAnimatedRemoveJsSync() {
        return false;
    }

    public int[] d(h2 h2Var, Object obj, r61 r61Var) {
        return r61Var.get(h2Var, j(obj, r61Var));
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableEarlyViewCommandExecution() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableFabricCommitInCXXAnimated() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableMountItemReorderingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableOldAndroidAttachmentMetricsWorkarounds() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableTextLayoutManagerCacheAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccessibilityOrder() {
        return this instanceof tj8;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccumulatedUpdatesInRawPropsAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAndroidLinearText() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAndroidTextMeasurementOptimizations() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCppPropsIteratorSetter() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCustomFocusSearchOnClippedElementsAndroid() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDestroyShadowTreeRevisionAsync() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDoubleMeasurementFixAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableEagerMainQueueModulesOnIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableEagerRootViewAttachment() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricLogs() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFontScaleChangesUpdatingLayout() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSTextBaselineOffsetPerLine() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSViewClipToPaddingBox() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImagePrefetchingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImagePrefetchingOnUiThreadAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImmediateUpdateModeForContentOffsetChanges() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImperativeFocus() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableInteropViewManagerClassLookUpOptimizationIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIntersectionObserverByDefault() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableKeyEvents() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnIOS() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMainQueueCoordinatorOnIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableModuleArgumentNSNullConversionIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMutationObserverByDefault() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableNativeCSSParsing() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableNetworkEventReporting() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePreparedTextLayout() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePropsUpdateReconciliationAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableResourceTimingAPI() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableSwiftUIBasedFilters() {
        return this instanceof tj8;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewCulling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecycling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForImage() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForScrollView() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForText() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForView() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewClippingWithoutScrollViewClipping() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewContainerStateExperimental() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewDebugFeatures() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewRenderState() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewWindowFocusDetection() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableWebPerformanceAPIsByDefault() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixMappingOfEventPrioritiesBetweenFabricAndReact() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxAssertSingleHostState() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxEnabledRelease() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxFrameRecordingEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxNetworkInspectionEnabled() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxScreenshotCaptureEnabled() {
        return false;
    }

    public int[] g(h2 h2Var, Object obj, r61 r61Var, r22 r22Var) {
        return d(h2Var, obj, r61Var);
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean hideOffscreenVirtualViewsOnIOS() {
        return false;
    }

    public PeriodType i(Object obj) {
        return PeriodType.standard();
    }

    public long j(Object obj, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        return System.currentTimeMillis();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean overrideBySynchronousMountPropsAtMountingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean perfIssuesEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean perfMonitorV2Enabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double preparedTextCacheSize() {
        return 200.0d;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean preventShadowTreeCommitExhaustion() {
        return this instanceof tj8;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean redBoxV2Android() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean redBoxV2IOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean shouldPressibilityUseW3CPointerEventsForHover() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean shouldTriggerResponderTransferOnScrollAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean skipActivityIdentityAssertionOnHostPause() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean sweepActiveTouchOnChildNativeGesturesAndroid() {
        return true;
    }

    public String toString() {
        switch (this.a) {
            case 4:
                return dv9.l(new StringBuilder("Converter["), f() == null ? "null" : f().getName(), "]");
            default:
                return super.toString();
        }
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean traceTurboModulePromiseRejectionsOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean updateRuntimeShadowNodeReferencesOnCommit() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useAlwaysAvailableJSErrorHandling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useFabricInterop() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNativeEqualsInNativeReadableArrayAndroid() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNativeTransformHelperAndroid() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useOptimizedEventBatchingOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useRawPropsJsiValue() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useShadowNodeStateOnClone() {
        return this instanceof uj8;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useSharedAnimatedBackend() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useTraitHiddenOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double viewCullingOutsetRatio() {
        return 0.0d;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double virtualViewHysteresisRatio() {
        return 0.0d;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double virtualViewPrerenderRatio() {
        return 5.0d;
    }
}
