package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.runtime.d;
import androidx.compose.runtime.snapshots.c;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.v;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.StringValue;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.cloudbridge.SettingsAPIFields;
import com.facebook.g;
import com.facebook.internal.t0;
import com.facebook.j0;
import com.facebook.react.views.scroll.ScrollEventType;
import com.google.android.exoplayer2.ParserException;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountNoticeInfo;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReplaceableInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.internal.C;
import io.bidmachine.internal.i;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.protobuf.sdk.Regs;
import io.bidmachine.protobuf.sdk.RestrictionKind;
import io.bidmachine.protobuf.sdk.RestrictionMode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tv {
    public static boolean a;
    public static final int[] b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final int[] d = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};
    public static final int[] e = {1, 5, 9, 13, 17, 25, 33, 41, 49, 65, 81, 97, 113, 145, 177, 209, 241, Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 369, 497, 753, 1265, 2289, 4337, 8433, 16625};
    public static final int[] f = {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 7, 8, 9, 10, 11, 12, 13, 24};
    public static final int[] g = {0, 1, 2, 3, 4, 5, 6, 8, 10, 14, 18, 26, 34, 50, 66, 98, 130, 194, Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE, 578, 1090, 2114, 6210, 22594};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4233h = {0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 12, 14, 24};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f4234i = {2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 14, 18, 22, 30, 38, 54, 70, 102, 134, 198, 326, 582, 1094, 2118};
    public static final int[] j = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 24};
    public static final int[] k = {0, 0, 8, 8, 0, 16, 8, 16, 16};
    public static final int[] l = {0, 8, 0, 8, 16, 0, 16, 8, 16};
    public static final int[] m = {R.attr.stateListAnimator};

    public static int A(int i2, int i3) {
        for (int i4 = 1; i4 <= 2; i4++) {
            int i5 = (i2 + i4) % 3;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2 || (i3 & 2) == 0) {
                    }
                } else if ((i3 & 1) == 0) {
                }
            }
            return i5;
        }
        return i2;
    }

    public static Class B(List list, Type type) {
        if (type instanceof TypeVariable) {
            type = b0(list, (TypeVariable) type);
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) B(list, s(type)), 0).getClass();
        }
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        mq5.k(type == null, "wildcard type is not supported: %s", type);
        return Object.class;
    }

    public static ParameterizedType C(Type type, Class cls) {
        Class cls2;
        if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
            return null;
        }
        while (type != null && type != Object.class) {
            if (type instanceof Class) {
                cls2 = (Class) type;
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class cls3 = (Class) parameterizedType.getRawType();
                if (cls3 == cls) {
                    return parameterizedType;
                }
                if (cls.isInterface()) {
                    Type[] genericInterfaces = cls3.getGenericInterfaces();
                    int length = genericInterfaces.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            Type type2 = genericInterfaces[i2];
                            if (cls.isAssignableFrom(type2 instanceof Class ? (Class) type2 : (Class) ((ParameterizedType) type2).getRawType())) {
                                type = type2;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                cls2 = cls3;
            }
            type = cls2.getGenericSuperclass();
        }
        return null;
    }

    public static IllegalArgumentException D(Class cls, ReflectiveOperationException reflectiveOperationException) {
        StringBuilder sb = new StringBuilder("unable to create new instance of class ");
        sb.append(cls.getName());
        ArrayList arrayList = new ArrayList();
        if (cls.isArray()) {
            arrayList.add("because it is an array");
        } else if (cls.isPrimitive()) {
            arrayList.add("because it is primitive");
        } else if (cls == Void.class) {
            arrayList.add("because it is void");
        } else {
            if (Modifier.isInterface(cls.getModifiers())) {
                arrayList.add("because it is an interface");
            } else if (Modifier.isAbstract(cls.getModifiers())) {
                arrayList.add("because it is abstract");
            }
            if (cls.getEnclosingClass() != null && !Modifier.isStatic(cls.getModifiers())) {
                arrayList.add("because it is not static");
            }
            if (Modifier.isPublic(cls.getModifiers())) {
                try {
                    cls.getConstructor(null);
                } catch (NoSuchMethodException unused) {
                    arrayList.add("because it has no accessible default constructor");
                }
            } else {
                arrayList.add("possibly because it is not public");
            }
        }
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            if (z) {
                sb.append(" and");
            } else {
                z = true;
            }
            sb.append(" ");
            sb.append(str);
        }
        return new IllegalArgumentException(sb.toString(), reflectiveOperationException);
    }

    public static iy4 E(FragmentActivity fragmentActivity) {
        fragmentActivity.getClass();
        iy4 iy4Var = new iy4();
        iy4Var.a = fragmentActivity;
        return iy4Var;
    }

    public static final void F() {
        throw new IllegalStateException("Invalid applier");
    }

    public static boolean G(Type type) {
        if (type instanceof GenericArrayType) {
            return true;
        }
        return (type instanceof Class) && ((Class) type).isArray();
    }

    public static boolean H(Class cls, Class cls2) {
        return cls.isAssignableFrom(cls2) || cls2.isAssignableFrom(cls);
    }

    public static boolean I() {
        return a;
    }

    public static boolean J(Context context, String str) {
        return pq1.checkSelfPermission(context, str) == 0;
    }

    public static Iterable K(Object obj) {
        if (obj instanceof Iterable) {
            return (Iterable) obj;
        }
        Class<?> cls = obj.getClass();
        mq5.k(cls.isArray(), "not an array or Iterable: %s", cls);
        return !cls.getComponentType().isPrimitive() ? Arrays.asList((Object[]) obj) : new l93(obj, 2);
    }

    public static Object L(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e2) {
            throw D(cls, e2);
        } catch (InstantiationException e3) {
            throw D(cls, e3);
        }
    }

    public static Object M(Function0 function0, Function1 function1) {
        wo9 yjaVar;
        if (function1 == null) {
            return function0.invoke();
        }
        wo9 wo9Var = (wo9) c.b.Y();
        if (wo9Var instanceof yja) {
            yja yjaVar2 = (yja) wo9Var;
            if (yjaVar2.t == gf8.r()) {
                Function1 function2 = yjaVar2.r;
                Function1 function3 = yjaVar2.s;
                try {
                    ((yja) wo9Var).r = c.l(function1, function2, true);
                    ((yja) wo9Var).s = function3;
                    return function0.invoke();
                } finally {
                    yjaVar2.r = function2;
                    yjaVar2.s = function3;
                }
            }
        }
        if (wo9Var == null || (wo9Var instanceof xr6)) {
            yjaVar = new yja(wo9Var instanceof xr6 ? (xr6) wo9Var : null, function1, null, true, false);
        } else {
            if (function1 == null) {
                return function0.invoke();
            }
            yjaVar = wo9Var.t(function1);
        }
        try {
            wo9 wo9VarJ = yjaVar.j();
            try {
                Object objInvoke = function0.invoke();
                wo9.p(wo9VarJ);
                yjaVar.c();
                return objInvoke;
            } catch (Throwable th) {
                wo9.p(wo9VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            yjaVar.c();
            throw th2;
        }
    }

    public static g79 N(int i2, int i3, ScrollEventType scrollEventType, float f2, float f3, float f4, float f5, int i4, int i5, int i6, int i7) {
        g79 g79Var = (g79) g79.r.e();
        if (g79Var == null) {
            g79Var = new g79();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        g79Var.b = i2;
        g79Var.c = i3;
        g79Var.d = jUptimeMillis;
        g79Var.a = true;
        g79Var.p = scrollEventType;
        g79Var.f2836h = f2;
        g79Var.f2837i = f3;
        g79Var.j = f4;
        g79Var.k = f5;
        g79Var.l = i4;
        g79Var.m = i5;
        g79Var.n = i6;
        g79Var.o = i7;
        g79Var.q = jUptimeMillis;
        return g79Var;
    }

    public static x O(b31 b31Var, boolean z) throws ParserException {
        int i2;
        int i3;
        int i4 = b31Var.i(5);
        if (i4 == 31) {
            i4 = b31Var.i(6) + 32;
        }
        int i5 = b31Var.i(4);
        int[] iArr = b;
        if (i5 == 15) {
            i2 = b31Var.i(24);
        } else {
            if (i5 >= 13) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            i2 = iArr[i5];
        }
        int i6 = b31Var.i(4);
        String strH = dv9.h("mp4a.40.", i4);
        if (i4 == 5 || i4 == 29) {
            int i7 = b31Var.i(4);
            if (i7 == 15) {
                i3 = b31Var.i(24);
            } else {
                if (i7 >= 13) {
                    throw ParserException.createForMalformedContainer(null, null);
                }
                i3 = iArr[i7];
            }
            i2 = i3;
            int i8 = b31Var.i(5);
            if (i8 == 31) {
                i8 = b31Var.i(6) + 32;
            }
            i4 = i8;
            if (i4 == 22) {
                i6 = b31Var.i(4);
            }
        }
        if (z) {
            if (i4 != 1 && i4 != 2 && i4 != 3 && i4 != 4 && i4 != 6 && i4 != 7 && i4 != 17) {
                switch (i4) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported audio object type: " + i4);
                }
            }
            if (b31Var.h()) {
                hw6.u0();
            }
            if (b31Var.h()) {
                b31Var.t(14);
            }
            boolean zH = b31Var.h();
            if (i6 == 0) {
                cp.g();
                return null;
            }
            if (i4 == 6 || i4 == 20) {
                b31Var.t(3);
            }
            if (zH) {
                if (i4 == 22) {
                    b31Var.t(16);
                }
                if (i4 == 17 || i4 == 19 || i4 == 20 || i4 == 23) {
                    b31Var.t(3);
                }
                b31Var.t(1);
            }
            switch (i4) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i9 = b31Var.i(2);
                    if (i9 == 2 || i9 == 3) {
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported epConfig: " + i9);
                    }
                    break;
            }
        }
        int i10 = c[i6];
        if (i10 != -1) {
            return new x(i2, i10, strH);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static final byte[] P(float f2) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.getClass();
        byte[] bArrArray = byteBufferOrder.putFloat(f2).array();
        bArrArray.getClass();
        return bArrArray;
    }

    public static final byte[] Q(int i2) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.getClass();
        byte[] bArrArray = byteBufferOrder.putInt(i2).array();
        bArrArray.getClass();
        return bArrArray;
    }

    public static final byte[] R(long j2) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(8).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.getClass();
        byte[] bArrArray = byteBufferOrder.putLong(j2).array();
        bArrArray.getClass();
        return bArrArray;
    }

    public static final byte[] S(String str) {
        str.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return bytes;
    }

    public static final byte[] T(Collection collection) {
        String string = h0(collection).toString();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = string.getBytes(charset);
        bytes.getClass();
        return bytes;
    }

    public static byte[] U(int i2, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                j2b.h(dv9.h("Not enough bytes to read: ", i2));
                return null;
            }
            i3 += i4;
        }
        return bArr;
    }

    public static byte[] V(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i4 == i2) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long W(int i2, InputStream inputStream) throws IOException {
        byte[] bArrU = U(i2, inputStream);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (bArrU[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[DONT_INVERT, LOOP:1: B:52:0x0100->B:65:0x0137, LOOP_START, PHI: r0
      0x0100: PHI (r0v7 int) = (r0v5 int), (r0v10 int) binds: [B:51:0x00fe, B:65:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140 A[EDGE_INSN: B:73:0x0140->B:66:0x0140 BREAK  A[LOOP:1: B:52:0x0100->B:65:0x0137]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0140 A[EDGE_INSN: B:73:0x0140->B:66:0x0140 BREAK  A[LOOP:1: B:52:0x0100->B:65:0x0137], SYNTHETIC] */
    public static final fl1 X(al1 al1Var) {
        int[] iArr;
        int i2;
        yo7 yo7Var;
        Object obj;
        Object obj2;
        int i3;
        d dVar = (d) al1Var;
        dVar.K(206, iw6.f, 0, null);
        int i4 = 1;
        if (dVar.O) {
            on9 on9Var = dVar.H;
            int i5 = on9Var.u;
            int iP = on9Var.p(i5);
            int[] iArr2 = on9Var.b;
            int i6 = (iP * 5) + 1;
            int i7 = iArr2[i6];
            if ((i7 & 134217728) == 0) {
                iArr2[i6] = i7 | 134217728;
                if (!qhc.a(iP, iArr2)) {
                    on9Var.I(on9Var.w(i5, on9Var.b));
                }
            }
        }
        Object objZ = dVar.z();
        el1 el1Var = objZ instanceof el1 ? (el1) objZ : null;
        if (el1Var == null) {
            el1Var = new el1(new fl1(dVar, dVar.P, dVar.p, dVar.B, dVar.g.p));
            dVar.W(el1Var);
        }
        fl1 fl1Var = el1Var.a;
        yo7 yo7Var2 = dVar.J;
        if (yo7Var2 == null) {
            int i8 = dVar.F.f3579i;
            kf7 kf7Var = iw6.d;
            if (dVar.O && dVar.I) {
                int iW = dVar.H.u;
                while (true) {
                    if (iW <= 0) {
                        break;
                    }
                    on9 on9Var2 = dVar.H;
                    if (on9Var2.b[on9Var2.p(iW) * 5] == 202) {
                        on9 on9Var3 = dVar.H;
                        int iP2 = on9Var3.p(iW);
                        if (qhc.e(iP2, on9Var3.b)) {
                            Object[] objArr = on9Var3.c;
                            int[] iArr3 = on9Var3.b;
                            int i9 = iP2 * 5;
                            int i10 = iArr3[i9 + 4];
                            switch (iArr3[i9 + 1] >> 30) {
                                case 0:
                                    i3 = 0;
                                    break;
                                case 1:
                                case 2:
                                case 4:
                                    i3 = 1;
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                    i3 = 2;
                                    break;
                                default:
                                    i3 = 3;
                                    break;
                            }
                            obj = objArr[i3 + i10];
                        } else {
                            obj = null;
                        }
                        if (Intrinsics.b(obj, kf7Var)) {
                            on9 on9Var4 = dVar.H;
                            int iP3 = on9Var4.p(iW);
                            if (qhc.d(iP3, on9Var4.b)) {
                                Object[] objArr2 = on9Var4.c;
                                int[] iArr4 = on9Var4.b;
                                int iF = on9Var4.f(iP3, iArr4);
                                switch (iArr4[(iP3 * 5) + 1] >> 29) {
                                    case 0:
                                        i4 = 0;
                                        break;
                                    case 1:
                                    case 2:
                                    case 4:
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                        i4 = 2;
                                        break;
                                    default:
                                        i4 = 3;
                                        break;
                                }
                                obj2 = objArr2[i4 + iF];
                            } else {
                                obj2 = zk1.a;
                            }
                            obj2.getClass();
                            yo7Var2 = (yo7) obj2;
                            dVar.J = yo7Var2;
                        }
                    }
                    on9 on9Var5 = dVar.H;
                    iW = on9Var5.w(iW, on9Var5.b);
                }
                if (dVar.F.c > 0) {
                    while (true) {
                        if (i8 > 0) {
                            break;
                            break;
                        }
                        ln9 ln9Var = dVar.F;
                        iArr = ln9Var.b;
                        i2 = i8 * 5;
                        if (iArr[i2] == 202) {
                        }
                        i8 = dVar.F.b[i2 + 2];
                    }
                    yo7Var2 = dVar.t;
                    dVar.J = yo7Var2;
                } else {
                    yo7Var2 = dVar.t;
                    dVar.J = yo7Var2;
                }
            } else if (dVar.F.c > 0) {
                while (true) {
                    if (i8 > 0) {
                        break;
                    }
                    ln9 ln9Var2 = dVar.F;
                    iArr = ln9Var2.b;
                    i2 = i8 * 5;
                    if (iArr[i2] == 202 || !Intrinsics.b(ln9Var2.j(i8, iArr), kf7Var)) {
                        i8 = dVar.F.b[i2 + 2];
                    } else {
                        zn znVar = dVar.u;
                        if (znVar == null || (yo7Var = (yo7) znVar.a.get(i8)) == null) {
                            ln9 ln9Var3 = dVar.F;
                            Object objB = ln9Var3.b(i8, ln9Var3.b);
                            objB.getClass();
                            yo7Var2 = (yo7) objB;
                        } else {
                            yo7Var2 = yo7Var;
                        }
                        dVar.J = yo7Var2;
                    }
                }
                yo7Var2 = dVar.t;
                dVar.J = yo7Var2;
            } else {
                yo7Var2 = dVar.t;
                dVar.J = yo7Var2;
            }
        }
        fl1Var.f.setValue(yo7Var2);
        dVar.p(false);
        return fl1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, jn5] */
    public static ly8 Y(List list, List list2) {
        T t;
        list.getClass();
        list2.getClass();
        ?? jn5Var = new jn5();
        int i2 = 0;
        for (Object obj : CollectionsKt.l0(list, 128)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = jn5Var;
            Iterator it = id1.A(CollectionsKt.l0((List) obj, 48)).iterator();
            while (true) {
                ListIterator listIterator = (ListIterator) ((ky8) it).b;
                if (listIterator.hasPrevious()) {
                    String str = (String) listIterator.previous();
                    Map map = ((jn5) ref$ObjectRef.element).b;
                    Object obj2 = map.get(str);
                    if (obj2 == null) {
                        t = obj2;
                        jn5 jn5Var2 = new jn5();
                        map.put(str, jn5Var2);
                        t = jn5Var2;
                    }
                    t = obj2;
                    ref$ObjectRef.element = t;
                    jn5 jn5Var3 = (jn5) t;
                    int i4 = jn5Var3.a;
                    Integer num = (Integer) CollectionsKt.R(i2, list2);
                    int iD = 1;
                    if (num != null) {
                        iD = jg8.d(num.intValue(), 1, 128);
                    }
                    jn5Var3.a = i4 + iD;
                }
            }
            i2 = i3;
        }
        ArrayList arrayList = new ArrayList();
        jn5 jn5Var4 = jn5Var;
        while (!jn5Var4.b.isEmpty()) {
            Map.Entry entry = (Map.Entry) CollectionsKt.P(CollectionsKt.i0(jn5Var4.b.entrySet(), new hr(new se7(22), 3)));
            arrayList.add(entry.getKey());
            jn5Var4 = (jn5) entry.getValue();
        }
        return new ly8(arrayList);
    }

    public static TypedValue Z(int i2, Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static final b17 a() {
        b17 b17Var = new b17(2);
        b17Var.c = new Paint(7);
        b17Var.b = 3;
        return b17Var;
    }

    public static boolean a0(Context context, int i2, boolean z) {
        TypedValue typedValueZ = Z(i2, context);
        if (typedValueZ == null || typedValueZ.type != 18) {
            return z;
        }
        return typedValueZ.data != 0;
    }

    public static final void b(Regs.Builder builder, MaskedSignals.Builder builder2, b7c b7cVar) {
        RestrictionMode restrictionMode;
        RestrictionKind restrictionKind;
        StringValue stringValueY;
        StringValue stringValueY2;
        BoolValue boolValueX;
        StringValue stringValueY3;
        BoolValue boolValueX2;
        StringValue stringValueY4;
        BoolValue boolValueX3;
        StringValue stringValueY5;
        StringValue stringValueY6;
        BoolValue boolValueX4;
        BoolValue boolValueX5;
        BoolValue boolValueX6;
        StringValue stringValueY7;
        builder.getClass();
        builder2.getClass();
        b7cVar.getClass();
        n nVar = b7cVar.c;
        nVar.getClass();
        Regs.Pub.Builder builderNewBuilder = Regs.Pub.newBuilder();
        String str = nVar.a;
        if (str != null && (stringValueY7 = jr0.Y(str)) != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setConsentString(stringValueY7);
        }
        Boolean bool = nVar.b;
        if (bool != null && (boolValueX6 = jr0.X(bool.booleanValue())) != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setGdprZone(boolValueX6);
        }
        Boolean bool2 = nVar.c;
        if (bool2 != null && (boolValueX5 = jr0.X(bool2.booleanValue())) != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setGdprConsent(boolValueX5);
        }
        Boolean bool3 = nVar.d;
        if (bool3 != null && (boolValueX4 = jr0.X(bool3.booleanValue())) != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setCoppa(boolValueX4);
        }
        String str2 = nVar.e;
        if (str2 != null && (stringValueY6 = jr0.Y(str2)) != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setCcpa(stringValueY6);
        }
        String str3 = nVar.f;
        if (str3 != null && (stringValueY5 = jr0.Y(str3)) != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setGpp(stringValueY5);
        }
        Boolean bool4 = nVar.f3690h;
        if (bool4 != null && (boolValueX3 = jr0.X(bool4.booleanValue())) != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setNonPersonalized(boolValueX3);
        }
        List list = nVar.g;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    builderNewBuilder.addGppSid(((Number) it.next()).intValue());
                }
            }
        }
        builderNewBuilder.getClass();
        builder.setPub(builderNewBuilder);
        i iVar = b7cVar.d;
        Regs.CMP.Builder builderNewBuilder2 = Regs.CMP.newBuilder();
        String str4 = iVar.a;
        if (str4 != null && (stringValueY4 = jr0.Y(str4)) != null) {
            builderNewBuilder2.getClass();
            builderNewBuilder2.setTcfV1String(stringValueY4);
        }
        Boolean bool5 = iVar.b;
        if (bool5 != null && (boolValueX2 = jr0.X(bool5.booleanValue())) != null) {
            builderNewBuilder2.getClass();
            builderNewBuilder2.setTcfV1Zone(boolValueX2);
        }
        String str5 = iVar.c;
        if (str5 != null && (stringValueY3 = jr0.Y(str5)) != null) {
            builderNewBuilder2.getClass();
            builderNewBuilder2.setTcfV2String(stringValueY3);
        }
        Boolean bool6 = iVar.d;
        if (bool6 != null && (boolValueX = jr0.X(bool6.booleanValue())) != null) {
            builderNewBuilder2.getClass();
            builderNewBuilder2.setTcfV2Zone(boolValueX);
        }
        String str6 = iVar.e;
        if (str6 != null && (stringValueY2 = jr0.Y(str6)) != null) {
            builderNewBuilder2.getClass();
            builderNewBuilder2.setCcpa(stringValueY2);
        }
        String str7 = iVar.f;
        if (str7 != null && (stringValueY = jr0.Y(str7)) != null) {
            builderNewBuilder2.getClass();
            builderNewBuilder2.setGpp(stringValueY);
        }
        List list2 = iVar.g;
        if (list2 != null) {
            if (list2.isEmpty()) {
                list2 = null;
            }
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    builderNewBuilder2.addGppSid(((Number) it2.next()).intValue());
                }
            }
        }
        builderNewBuilder2.getClass();
        builder.setCmp(builderNewBuilder2);
        int i2 = ii3.b[b7cVar.b.ordinal()];
        if (i2 == 1) {
            restrictionMode = RestrictionMode.RESTRICTION_MODE_STRICT;
        } else if (i2 == 2) {
            restrictionMode = RestrictionMode.RESTRICTION_MODE_MODERATE;
        } else {
            if (i2 != 3) {
                l2c.g();
                return;
            }
            restrictionMode = RestrictionMode.RESTRICTION_MODE_OPEN;
        }
        builder.setPersistedMode(restrictionMode);
        builder.setMaskedSignals(builder2);
        List list3 = b7cVar.e;
        List<C> list4 = list3.isEmpty() ? null : list3;
        if (list4 != null) {
            ArrayList arrayList = new ArrayList(dd1.o(list4, 10));
            for (C c2 : list4) {
                c2.getClass();
                int i3 = vz1.a[c2.ordinal()];
                if (i3 == 1) {
                    restrictionKind = RestrictionKind.RESTRICTION_KIND_COPPA;
                } else if (i3 == 2) {
                    restrictionKind = RestrictionKind.RESTRICTION_KIND_NON_PERSONALIZED;
                } else if (i3 == 3) {
                    restrictionKind = RestrictionKind.RESTRICTION_KIND_GDPR_NO_CONSENT;
                } else if (i3 == 4) {
                    restrictionKind = RestrictionKind.RESTRICTION_KIND_CCPA_OPT_OUT;
                } else {
                    if (i3 != 5) {
                        l2c.g();
                        return;
                    }
                    restrictionKind = RestrictionKind.RESTRICTION_KIND_NONE;
                }
                arrayList.add(restrictionKind);
            }
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                builder.addRestrictionKinds((RestrictionKind) obj);
            }
        }
    }

    public static Type b0(List list, TypeVariable typeVariable) {
        Type typeB0;
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            Class cls = (Class) genericDeclaration;
            int size = list.size();
            ParameterizedType parameterizedTypeC = null;
            while (parameterizedTypeC == null) {
                size--;
                if (size < 0) {
                    break;
                }
                parameterizedTypeC = C((Type) list.get(size), cls);
            }
            if (parameterizedTypeC != null) {
                TypeVariable[] typeParameters = cls.getTypeParameters();
                int i2 = 0;
                while (i2 < typeParameters.length && !typeParameters[i2].equals(typeVariable)) {
                    i2++;
                }
                Type type = parameterizedTypeC.getActualTypeArguments()[i2];
                return (!(type instanceof TypeVariable) || (typeB0 = b0(list, (TypeVariable) type)) == null) ? type : typeB0;
            }
        }
        return null;
    }

    public static hw4 c(JSONObject jSONObject, long j2, LinkedHashMap linkedHashMap, long j3) throws JSONException {
        Collection collection;
        Object objH;
        String str;
        int length;
        long j4;
        xp xpVar;
        String str2;
        long jMin;
        xp xpVar2;
        long j5;
        String str3;
        String str4;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("attachment_policy");
        String str5 = "limit_bytes";
        String str6 = HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY;
        if (jSONArrayOptJSONArray == null) {
            collection = EmptyList.INSTANCE;
        } else {
            IntRange intRangeJ = jg8.j(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            e05 it = intRangeJ.iterator();
            while (it.c) {
                int iNextInt = it.nextInt();
                try {
                    px8 px8Var = Result.Companion;
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(iNextInt);
                    JSONArray jSONArray = jSONObject2.getJSONArray("fields");
                    String string = jSONObject2.getString("name");
                    string.getClass();
                    int i2 = jSONObject2.getInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
                    long jE = jg8.e(jSONObject2.getLong("limit_bytes"), 0L, PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED);
                    IntRange intRangeJ2 = jg8.j(0, jSONArray.length());
                    ArrayList arrayList2 = new ArrayList(dd1.o(intRangeJ2, 10));
                    e05 it2 = intRangeJ2.iterator();
                    while (it2.c) {
                        arrayList2.add(jSONArray.getString(it2.nextInt()));
                    }
                    objH = Result.m806constructorimpl(new xp(string, i2, jE, arrayList2));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                xp xpVar3 = (xp) objH;
                if (xpVar3 != null) {
                    arrayList.add(xpVar3);
                }
            }
            collection = arrayList;
        }
        Collection collection2 = collection;
        List list = yp.a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            xp xpVar4 = (xp) obj;
            Collection collection3 = collection;
            if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                Iterator it3 = collection3.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (!Intrinsics.b(((xp) it3.next()).a, xpVar4.a));
            }
            arrayList3.add(obj);
        }
        List listI0 = CollectionsKt.i0(CollectionsKt.b0(arrayList3, collection2), new se7(18));
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = listI0.iterator();
        while (it4.hasNext()) {
            hd1.s(((xp) it4.next()).d, arrayList4);
        }
        ArrayList arrayList5 = new ArrayList();
        int size = arrayList4.size();
        int i3 = 0;
        while (true) {
            str = "logs";
            if (i3 >= size) {
                break;
            }
            Object obj2 = arrayList4.get(i3);
            i3++;
            String str7 = (String) obj2;
            if (!Intrinsics.b(str7, "logs") && !StringsKt.N(str7, '/')) {
                arrayList5.add(obj2);
            }
        }
        List listQ0 = CollectionsKt.q0(CollectionsKt.s0(arrayList5));
        int iB = t76.b(dd1.o(listQ0, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iB);
        for (Object obj3 : listQ0) {
            linkedHashMap2.put(obj3, jSONObject.remove((String) obj3));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(linkedHashMap);
        String str8 = "attachment_budget";
        jSONObject.remove("attachment_budget");
        long j6 = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        if (j2 <= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED) {
            j6 = j2;
        }
        long j7 = j6 - PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        String string2 = jSONObject.toString();
        string2.getClass();
        byte[] bytes = string2.getBytes(Charsets.UTF_8);
        bytes.getClass();
        long length2 = j7 - ((long) bytes.length);
        long j8 = 0;
        if (length2 < 0) {
            length2 = 0;
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        JSONArray jSONArray2 = new JSONArray();
        Iterator it5 = listI0.iterator();
        while (it5.hasNext()) {
            xp xpVar5 = (xp) it5.next();
            String str9 = str;
            long j9 = xpVar5.c;
            Iterator it6 = it5;
            Iterator it7 = xpVar5.d.iterator();
            while (it7.hasNext()) {
                Iterator it8 = it7;
                String str10 = (String) it7.next();
                LinkedHashMap linkedHashMap6 = linkedHashMap4;
                byte[] bArr = (byte[]) linkedHashMap4.remove(str10);
                long j10 = j8;
                Object objRemove = linkedHashMap3.remove(str10);
                String str11 = str9;
                boolean zB = Intrinsics.b(str10, str11);
                if (bArr == null && objRemove == null && !zB) {
                    linkedHashMap3 = linkedHashMap3;
                    str6 = str6;
                    xpVar2 = xpVar5;
                    str2 = str8;
                    j5 = j9;
                    str3 = str5;
                } else {
                    if (zB) {
                        linkedHashMap3 = linkedHashMap3;
                        str5 = str5;
                        str6 = str6;
                        j4 = j3 < 0 ? 0L : j3;
                    } else {
                        if (bArr != null) {
                            length = bArr.length;
                        } else {
                            String string3 = new JSONObject().put(str10, objRemove).toString();
                            string3.getClass();
                            byte[] bytes2 = string3.getBytes(Charsets.UTF_8);
                            bytes2.getClass();
                            length = bytes2.length;
                        }
                        j4 = length;
                    }
                    if (zB) {
                        xpVar = xpVar5;
                        str2 = str8;
                        jMin = Math.min(j4, Math.min(j9, length2));
                    } else {
                        xpVar = xpVar5;
                        str2 = str8;
                        jMin = (j4 > j9 || j4 > length2) ? 0L : j4;
                    }
                    boolean z = jMin > 0 || (j4 == 0 && !zB);
                    if (z) {
                        if (zB) {
                            j10 = jMin;
                        } else if (bArr != null) {
                            linkedHashMap5.put(str10, bArr);
                        } else {
                            jSONObject.put(str10, objRemove);
                        }
                        length2 -= jMin;
                        j9 -= jMin;
                    }
                    long j11 = length2;
                    xpVar2 = xpVar;
                    j5 = j9;
                    str3 = str5;
                    JSONObject jSONObjectPut = new JSONObject().put((StringsKt.N(str10, '/') || zB) ? "file" : "field", str10).put(str6, xpVar2.b).put(str3, xpVar2.c).put("source_bytes", j4).put("included", z).put("allocated_bytes", jMin);
                    if (j4 == 0 && zB) {
                        str4 = "no_host_logs_provided";
                    } else if (z) {
                        str4 = jMin < j4 ? "tail_slice" : CampaignEx.JSON_NATIVE_VIDEO_COMPLETE;
                    } else {
                        str4 = "source_exceeds_budget";
                    }
                    Object objPut = jSONObjectPut.put("reason", str4);
                    jSONArray2.put(objPut);
                    if (str10.equals("system/exit.trace")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("android_exit_evidence");
                        if (jSONObjectOptJSONObject != null) {
                            if (z) {
                                jSONObjectOptJSONObject.put("trace_file", str10);
                            } else {
                                jSONObjectOptJSONObject.put("trace_status", "source_exceeds_budget");
                            }
                        }
                    } else if (str10.equals("system/anr-profile.trace")) {
                        jSONObject.put("profiling_attachment", objPut);
                    }
                    length2 = j11;
                }
                str5 = str3;
                xpVar5 = xpVar2;
                str9 = str11;
                linkedHashMap3 = linkedHashMap3;
                it7 = it8;
                linkedHashMap4 = linkedHashMap6;
                j8 = j10;
                str6 = str6;
                str8 = str2;
                j9 = j5;
            }
            it5 = it6;
            str = str9;
        }
        jSONObject.put(str8, jSONArray2);
        return new hw4(linkedHashMap5, j8, jSONArray2);
    }

    public static TypedValue c0(Context context, int i2, String str) {
        TypedValue typedValueZ = Z(i2, context);
        if (typedValueZ != null) {
            return typedValueZ;
        }
        m53.j("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i2)});
        return null;
    }

    public static void d0(AppBarLayout appBarLayout, float f2) {
        int integer = appBarLayout.getResources().getInteger(com.newleaf.app.android.victor.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j2 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.newleaf.app.android.victor.R.attr.state_liftable, -com.newleaf.app.android.victor.R.attr.state_lifted}, ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(j2));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(appBarLayout, "elevation", f2).setDuration(j2));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(0L));
        appBarLayout.setStateListAnimator(stateListAnimator);
    }

    public static void e0(HashMap map) {
        SharedPreferences sharedPreferences = j0.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
        Object obj = map.get(settingsAPIFields.getRawValue());
        SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
        Object obj2 = map.get(settingsAPIFields2.getRawValue());
        SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
        Object obj3 = map.get(settingsAPIFields3.getRawValue());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(settingsAPIFields.getRawValue(), obj.toString());
        editorEdit.putString(settingsAPIFields2.getRawValue(), obj2.toString());
        editorEdit.putString(settingsAPIFields3.getRawValue(), obj3.toString());
        editorEdit.apply();
        g gVar = t0.d;
        g.p(LoggingBehavior.APP_EVENTS, "tv".toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }

    public static boolean f(Context context) {
        return r87.a(new y87(context).b);
    }

    public static tm0 f0(tm0 tm0Var, int i2) {
        tm0 tm0Var2 = new tm0();
        int i3 = tm0Var.b;
        int i4 = (1 << i2) - 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = 0;
            for (int i7 = 0; i7 < i2; i7++) {
                int i8 = i5 + i7;
                if (i8 >= i3 || tm0Var.d(i8)) {
                    i6 |= 1 << ((i2 - 1) - i7);
                }
            }
            int i9 = i6 & i4;
            if (i9 == i4) {
                tm0Var2.b(i9, i2);
            } else {
                if (i9 == 0) {
                    tm0Var2.b(i6 | 1, i2);
                } else {
                    tm0Var2.b(i6, i2);
                }
                i5 += i2;
            }
            i5--;
            i5 += i2;
        }
        return tm0Var2;
    }

    public static final void g(Fragment fragment, AppCompatTextView appCompatTextView, DeleteAccountNoticeInfo deleteAccountNoticeInfo, Function0 function0) {
        CharSequence desc;
        Long lW0;
        appCompatTextView.getClass();
        appCompatTextView.setMovementMethod(null);
        appCompatTextView.setHighlightColor(0);
        List<DeleteAccountReplaceableInfo> replaceableMap = deleteAccountNoticeInfo != null ? deleteAccountNoticeInfo.getReplaceableMap() : null;
        if (replaceableMap == null) {
            replaceableMap = EmptyList.INSTANCE;
        }
        if (replaceableMap.isEmpty()) {
            desc = deleteAccountNoticeInfo != null ? deleteAccountNoticeInfo.getDesc() : null;
            appCompatTextView.setText(desc != null ? desc : "");
            return;
        }
        int color = pq1.getColor(appCompatTextView.getContext(), com.newleaf.app.android.victor.R.color.texticon_link);
        desc = deleteAccountNoticeInfo != null ? deleteAccountNoticeInfo.getDesc() : null;
        if (desc == null) {
            desc = "";
        }
        for (DeleteAccountReplaceableInfo deleteAccountReplaceableInfo : replaceableMap) {
            String replaceableKey = deleteAccountReplaceableInfo.getReplaceableKey();
            if (replaceableKey == null) {
                replaceableKey = "";
            }
            String replaceableValue = deleteAccountReplaceableInfo.getReplaceableValue();
            if (replaceableValue == null) {
                replaceableValue = "";
            }
            if (deleteAccountReplaceableInfo.getReplaceableType() == 2 && (lW0 = StringsKt.w0(replaceableValue)) != null) {
                String strP = p(lW0.longValue());
                if (strP.length() != 0) {
                    replaceableValue = strP;
                }
            }
            if (replaceableKey.length() > 0) {
                int iT = StringsKt.T(desc.toString(), replaceableKey, 0, false, 6);
                while (iT >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(desc);
                    spannableStringBuilder.replace(iT, replaceableKey.length() + iT, (CharSequence) replaceableValue);
                    int length = replaceableValue.length() + iT;
                    CharSequence charSequenceU = deleteAccountReplaceableInfo.getReplaceableType() != 2 ? w34.U(spannableStringBuilder, new IntRange(iT, length, 1), color, false, new we(function0, 12, fragment, deleteAccountReplaceableInfo)) : spannableStringBuilder;
                    CharSequence charSequence = charSequenceU;
                    iT = StringsKt.T(charSequenceU.toString(), replaceableKey, length, false, 4);
                    desc = charSequence;
                }
            }
        }
        gy1 gy1Var = gy1.b;
        appCompatTextView.setMovementMethod(bh7.t());
        appCompatTextView.setText(desc);
    }

    public static Object g0(Collection collection, Class cls) {
        if (!cls.isPrimitive()) {
            return collection.toArray((Object[]) Array.newInstance((Class<?>) cls, collection.size()));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, collection.size());
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Array.set(objNewInstance, i2, it.next());
            i2++;
        }
        return objNewInstance;
    }

    public static ArrayList h(StackTraceElement[] stackTraceElementArr) {
        ArrayList arrayListB0;
        int i2 = 0;
        if (stackTraceElementArr.length <= 48) {
            arrayListB0 = new ArrayList(stackTraceElementArr.length);
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                arrayListB0.add(stackTraceElement.toString());
            }
        } else {
            List listK = oz.K(24, stackTraceElementArr);
            ArrayList arrayList = new ArrayList(dd1.o(listK, 10));
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                arrayList.add(((StackTraceElement) it.next()).toString());
            }
            ArrayList arrayListC0 = CollectionsKt.c0(arrayList, "<中间栈帧已省略>");
            List listL = oz.L(23, stackTraceElementArr);
            ArrayList arrayList2 = new ArrayList(dd1.o(listL, 10));
            Iterator it2 = listL.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((StackTraceElement) it2.next()).toString());
            }
            arrayListB0 = CollectionsKt.b0(arrayList2, arrayListC0);
        }
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayListB0, 10));
        int size = arrayListB0.size();
        while (i2 < size) {
            Object obj = arrayListB0.get(i2);
            i2++;
            String str = (String) obj;
            str.getClass();
            arrayList3.add(ez9.K(256, str));
        }
        return arrayList3;
    }

    public static final Object h0(Object obj) throws JSONException {
        if (obj == null) {
            Object obj2 = JSONObject.NULL;
            obj2.getClass();
            return obj2;
        }
        if (!(obj instanceof JSONObject ? true : obj instanceof JSONArray)) {
            if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (key instanceof String) {
                        jSONObject.put((String) key, h0(value));
                    }
                }
                return jSONObject;
            }
            if (obj instanceof Iterable) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(h0(it.next()));
                }
                return jSONArray;
            }
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                return h0(objArr.length == 0 ? EmptyList.INSTANCE : new mz(objArr, 0));
            }
            if (obj instanceof Enum) {
                return ((Enum) obj).name();
            }
            if (!(obj instanceof Boolean ? true : obj instanceof Number ? true : obj instanceof String)) {
                Object objWrap = JSONObject.wrap(obj);
                if (objWrap == null) {
                    objWrap = JSONObject.NULL;
                }
                objWrap.getClass();
                return objWrap;
            }
        }
        return obj;
    }

    public static byte[] i(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static i93 i0(Object obj) {
        return new i93(obj.getClass().getSimpleName(), 20);
    }

    public static void j(um0 um0Var, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4 += 2) {
            int i5 = i2 - i4;
            int i6 = i5;
            while (true) {
                int i7 = i2 + i4;
                if (i6 <= i7) {
                    um0Var.b(i6, i5);
                    um0Var.b(i6, i7);
                    um0Var.b(i5, i6);
                    um0Var.b(i7, i6);
                    i6++;
                }
            }
        }
        int i8 = i2 - i3;
        um0Var.b(i8, i8);
        int i9 = i8 + 1;
        um0Var.b(i9, i8);
        um0Var.b(i8, i9);
        int i10 = i2 + i3;
        um0Var.b(i10, i8);
        um0Var.b(i10, i9);
        um0Var.b(i10, i10 - 1);
    }

    public static i93 j0(Object obj) {
        return new i93(obj.getClass().getSimpleName(), 25);
    }

    public static boolean k(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void k0(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static String l(ByteString byteString) {
        StringBuilder sb = new StringBuilder(byteString.size());
        for (int i2 = 0; i2 < byteString.size(); i2++) {
            byte bByteAt = byteString.byteAt(i2);
            if (bByteAt == 34) {
                sb.append("\\\"");
            } else if (bByteAt == 39) {
                sb.append("\\'");
            } else if (bByteAt != 92) {
                switch (bByteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bByteAt < 32 || bByteAt > 126) {
                            sb.append('\\');
                            sb.append((char) (((bByteAt >>> 6) & 3) + 48));
                            sb.append((char) (((bByteAt >>> 3) & 7) + 48));
                            sb.append((char) ((bByteAt & 7) + 48));
                        } else {
                            sb.append((char) bByteAt);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static void l0(ByteArrayOutputStream byteArrayOutputStream, int i2) throws IOException {
        k0(byteArrayOutputStream, i2, 2);
    }

    public static final k5b m(RecyclerView recyclerView, int i2) {
        recyclerView.getClass();
        c0 c0VarFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i2);
        if (c0VarFindViewHolderForLayoutPosition == null) {
            v layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return null;
            }
            c0VarFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(linearLayoutManager.findFirstVisibleItemPosition());
        }
        l5b l5bVar = c0VarFindViewHolderForLayoutPosition instanceof l5b ? (l5b) c0VarFindViewHolderForLayoutPosition : null;
        if (l5bVar != null) {
            return l5bVar.a();
        }
        return null;
    }

    public static Object n(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        j2b.o("Both parameters are null");
        return null;
    }

    public static final boolean o(float f2, float f3) {
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            return Float.isNaN(f2) && Float.isNaN(f3);
        }
        return Math.abs(f3 - f2) < 1.0E-5f;
    }

    public static final String p(long j2) {
        if (j2 <= 0) {
            return "";
        }
        try {
            String str = new SimpleDateFormat("MM/dd/yyyy", Locale.ENGLISH).format(new Date(Math.multiplyExact(j2, 1000L)));
            str.getClass();
            return str;
        } catch (Exception e2) {
            yz0.n(e2, "formatDeleteAccountDate error=", "DeleteAccountTextHelper");
            return "";
        }
    }

    public static tm0 q(tm0 tm0Var, int i2, int i3) {
        g74 g74Var;
        int i4 = tm0Var.b / i3;
        if (i3 == 4) {
            g74Var = g74.j;
        } else if (i3 == 6) {
            g74Var = g74.f2835i;
        } else if (i3 == 8) {
            g74Var = g74.l;
        } else if (i3 == 10) {
            g74Var = g74.f2834h;
        } else {
            if (i3 != 12) {
                zg0.p("Unsupported word size ".concat(String.valueOf(i3)));
                return null;
            }
            g74Var = g74.g;
        }
        ah6 ah6Var = new ah6(g74Var);
        int i5 = i2 / i3;
        int[] iArr = new int[i5];
        int i6 = tm0Var.b / i3;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i3; i9++) {
                i8 |= tm0Var.d((i7 * i3) + i9) ? 1 << ((i3 - i9) - 1) : 0;
            }
            iArr[i7] = i8;
        }
        ah6Var.v(i5 - i4, iArr);
        tm0 tm0Var2 = new tm0();
        tm0Var2.b(0, i2 % i3);
        for (int i10 = 0; i10 < i5; i10++) {
            tm0Var2.b(iArr[i10], i3);
        }
        return tm0Var2;
    }

    public static Type r(Type type, Class cls, int i2) {
        Type typeB0;
        ParameterizedType parameterizedTypeC = C(type, cls);
        if (parameterizedTypeC == null) {
            return null;
        }
        Type type2 = parameterizedTypeC.getActualTypeArguments()[i2];
        return (!(type2 instanceof TypeVariable) || (typeB0 = b0(Arrays.asList(type), (TypeVariable) type2)) == null) ? type2 : typeB0;
    }

    public static Type s(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    public static String t(String str) {
        str.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        return jCurrentTimeMillis + "_" + lastPathSegment;
    }

    public static Rect u(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            return ci2.d(windowManager);
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        Rect rect = new Rect();
        rect.right = point.x;
        rect.bottom = point.y;
        return rect;
    }

    public static File v(Context context) {
        File externalFilesDir = context.getExternalFilesDir("Video");
        return externalFilesDir == null ? new File(js1.i(Environment.getExternalStorageDirectory().getPath(), File.separator, yz0.h("Android/data/", context.getPackageName(), "/files/Video"))) : externalFilesDir;
    }

    public static File w(Application application) {
        File file = new File(do3.i(do3.i(v(application).getPath(), "/imaVideo"), File.separator));
        if (file.exists() && file.isDirectory()) {
            return file;
        }
        file.mkdirs();
        return file;
    }

    public static String x(Context context) {
        context.getClass();
        File file = new File(do3.i(do3.i(v(context).getPath(), "/imaVideoMiddle"), File.separator));
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        String path = file.getPath();
        path.getClass();
        return path;
    }

    public static File y(Context context) {
        context.getClass();
        File file = new File(do3.i(do3.i(v(context).getPath(), "/mapleAd"), File.separator));
        if (file.exists() && file.isDirectory()) {
            return file;
        }
        file.mkdirs();
        return file;
    }

    public static File z(Context context) {
        context.getClass();
        File file = new File(do3.i(do3.i(v(context).getPath(), "/mapleEpisodeAd"), File.separator));
        if (file.exists() && file.isDirectory()) {
            return file;
        }
        file.mkdirs();
        return file;
    }

    public abstract boolean d(jm9 jm9Var);

    public abstract boolean e();
}
