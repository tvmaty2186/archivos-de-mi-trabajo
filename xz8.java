package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.facebook.g0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.SBUtil;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;
import okhttp3.internal.Util;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class xz8 {
    public static final Object[] a = new Object[0];
    public static final ra2 b = new ra2("UNDEFINED");
    public static final ra2 c = new ra2("REUSABLE_CLAIMED");
    public static final jh5 d = new jh5();

    public static String A(String str) {
        str.getClass();
        String strK = ez9.K(256, str);
        ArrayList arrayList = new ArrayList(strK.length());
        for (int i2 = 0; i2 < strK.length(); i2++) {
            char cCharAt = strK.charAt(i2);
            if (Character.isISOControl(cCharAt)) {
                cCharAt = '_';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return CollectionsKt.U(arrayList, "", null, null, null, 62);
    }

    public static final ns1 B(Executor executor) {
        ns1 ns1Var;
        nw2 nw2Var = executor instanceof nw2 ? (nw2) executor : null;
        return (nw2Var == null || (ns1Var = nw2Var.a) == null) ? new ae3(executor) : ns1Var;
    }

    public static bk1 C(String str, m53 m53Var) {
        ak1 ak1VarB = bk1.b(f90.class);
        ak1VarB.e = 1;
        ak1VarB.a(af2.b(Context.class));
        ak1VarB.f = new j(28, str, m53Var);
        return ak1VarB.b();
    }

    public static final ds5 D(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            ds5 ds5Var = tag instanceof ds5 ? (ds5) tag : null;
            if (ds5Var != null) {
                return ds5Var;
            }
            Object objQ = c94.q(view);
            view = objQ instanceof View ? (View) objQ : null;
        }
        return null;
    }

    public static cg6 E(String str) {
        str.getClass();
        Matcher matcher = cg6.e.matcher(str);
        if (!matcher.lookingAt()) {
            gha.i(ij6.h('\"', "No subtype found for: \"", str));
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        Locale locale = Locale.US;
        String strJ = yz0.j(locale, strGroup, locale);
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        String lowerCase = strGroup2.toLowerCase(locale);
        lowerCase.getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = cg6.f.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (d.y(strGroup4, "'", false) && d.o(strGroup4, "'", false) && strGroup4.length() > 2) {
                    strGroup4 = jl5.d(1, 1, strGroup4);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new cg6(str, strJ, lowerCase, (String[]) arrayList.toArray(new String[0]));
    }

    public static final int F(yy yyVar, Object obj, int i2) {
        int i3 = yyVar.c;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iJ = abc.j(i3, i2, yyVar.a);
            if (iJ < 0 || Intrinsics.b(obj, yyVar.b[iJ])) {
                return iJ;
            }
            int i4 = iJ + 1;
            while (i4 < i3 && yyVar.a[i4] == i2) {
                if (Intrinsics.b(obj, yyVar.b[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iJ - 1; i5 >= 0 && yyVar.a[i5] == i2; i5--) {
                if (Intrinsics.b(obj, yyVar.b[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            cp.m();
            return 0;
        }
    }

    public static void G(String str) {
        String str2;
        String strQ0 = StringsKt.q0('.', str, str);
        switch (strQ0.hashCode()) {
            case -1897184643:
                str2 = "startup";
                break;
            case -1741312354:
                str2 = "collection";
                break;
            case -1354792126:
                strQ0.equals("config");
                return;
            case -934521548:
                str2 = "report";
                break;
            case -907689876:
                str2 = "screen";
                break;
            case 106898:
                str2 = "lag";
                break;
            case 3143036:
                str2 = "file";
                break;
            case 3213448:
                str2 = HttpHost.DEFAULT_SCHEME_NAME;
                break;
            case 96891546:
                str2 = NotificationCompat.CATEGORY_EVENT;
                break;
            case 382967383:
                str2 = "evidence";
                break;
            case 1052964649:
                str2 = NotificationCompat.CATEGORY_TRANSPORT;
                break;
            case 1975570407:
                str2 = "sampling";
                break;
            case 1984987798:
                str2 = "session";
                break;
            default:
                return;
        }
        strQ0.equals(str2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x006b A[EDGE_INSN: B:100:0x006b->B:22:0x006b BREAK  A[LOOP:2: B:16:0x004d->B:20:0x005e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e A[LOOP:2: B:16:0x004d->B:20:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:52:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x0112  */
    /* JADX WARN: Code duplicated, block: B:56:0x011b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0136  */
    /* JADX WARN: Code duplicated, block: B:63:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0144  */
    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    /* JADX WARN: Code duplicated, block: B:72:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    /* JADX WARN: Code duplicated, block: B:77:0x0181  */
    /* JADX WARN: Code duplicated, block: B:78:0x0189  */
    /* JADX WARN: Code duplicated, block: B:80:0x0191  */
    /* JADX WARN: Code duplicated, block: B:99:0x0065 A[SYNTHETIC] */
    public static lx0 H(zh4 zh4Var) {
        int i2;
        int length;
        boolean z;
        int length2;
        int i3;
        String string;
        String string2;
        zh4 zh4Var2 = zh4Var;
        zh4Var2.getClass();
        int size = zh4Var2.size();
        boolean z2 = true;
        boolean z3 = true;
        int i4 = 0;
        String str = null;
        boolean z4 = false;
        boolean z5 = false;
        int nonNegativeInt = -1;
        int nonNegativeInt2 = -1;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int nonNegativeInt3 = -1;
        int nonNegativeInt4 = -1;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (i4 < size) {
            String strE = zh4Var2.e(i4);
            String strL = zh4Var2.l(i4);
            if (d.q(strE, HttpHeaders.CACHE_CONTROL, z2)) {
                if (str == null) {
                    str = strL;
                }
                i2 = 0;
                while (i2 < strL.length()) {
                    length = strL.length();
                    z = z2;
                    length2 = i2;
                    while (true) {
                        if (length2 < length) {
                            i3 = size;
                            length2 = strL.length();
                            break;
                        }
                        i3 = size;
                        if (StringsKt.N("=,;", strL.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i3;
                    }
                    string = StringsKt.x0(strL.substring(i2, length2)).toString();
                    if (length2 != strL.length() || strL.charAt(length2) == ',' || strL.charAt(length2) == ';') {
                        i2 = length2 + 1;
                        string2 = null;
                    } else {
                        int iIndexOfNonWhitespace = Util.indexOfNonWhitespace(strL, length2 + 1);
                        if (iIndexOfNonWhitespace >= strL.length() || strL.charAt(iIndexOfNonWhitespace) != '\"') {
                            int length3 = strL.length();
                            int length4 = iIndexOfNonWhitespace;
                            while (true) {
                                if (length4 >= length3) {
                                    length4 = strL.length();
                                    break;
                                }
                                int i5 = length3;
                                if (StringsKt.N(",;", strL.charAt(length4))) {
                                    break;
                                }
                                length4++;
                                length3 = i5;
                            }
                            string2 = StringsKt.x0(strL.substring(iIndexOfNonWhitespace, length4)).toString();
                            i2 = length4;
                        } else {
                            int i6 = iIndexOfNonWhitespace + 1;
                            int iS = StringsKt.S(strL, '\"', i6, 4);
                            string2 = strL.substring(i6, iS);
                            i2 = iS + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = z;
                        z4 = z2;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z2 = z;
                        z5 = z2;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z2 = z;
                            z6 = z2;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z2 = z;
                            z7 = z2;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z2 = z;
                            z8 = z2;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            nonNegativeInt3 = Util.toNonNegativeInt(string2, Integer.MAX_VALUE);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z2 = z;
                            z9 = z2;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z2 = z;
                            z10 = z2;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z2 = z;
                            z11 = z2;
                        }
                        z2 = z;
                    }
                    size = i3;
                }
                i4++;
                zh4Var2 = zh4Var;
                z2 = z2;
                size = size;
            } else {
                if (d.q(strE, "Pragma", z2)) {
                }
                i4++;
                zh4Var2 = zh4Var;
                z2 = z2;
                size = size;
            }
            z3 = false;
            i2 = 0;
            while (i2 < strL.length()) {
                length = strL.length();
                z = z2;
                length2 = i2;
                while (true) {
                    if (length2 < length) {
                        i3 = size;
                        length2 = strL.length();
                        break;
                    }
                    i3 = size;
                    if (StringsKt.N("=,;", strL.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i3;
                }
                string = StringsKt.x0(strL.substring(i2, length2)).toString();
                if (length2 != strL.length()) {
                    i2 = length2 + 1;
                    string2 = null;
                } else {
                    i2 = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    z2 = z;
                    z4 = z2;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    z2 = z;
                    z5 = z2;
                } else {
                    if ("max-age".equalsIgnoreCase(string)) {
                        nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z2 = z;
                        z6 = z2;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z2 = z;
                        z7 = z2;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z2 = z;
                        z8 = z2;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        nonNegativeInt3 = Util.toNonNegativeInt(string2, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z2 = z;
                        z9 = z2;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z2 = z;
                        z10 = z2;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z2 = z;
                        z11 = z2;
                    }
                    z2 = z;
                }
                size = i3;
            }
            i4++;
            zh4Var2 = zh4Var;
            z2 = z2;
            size = size;
        }
        return new lx0(z4, z5, nonNegativeInt, nonNegativeInt2, z6, z7, z8, nonNegativeInt3, nonNegativeInt4, z9, z10, z11, !z3 ? null : str);
    }

    public static cg6 I(String str) {
        str.getClass();
        try {
            return E(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static final void J(Object obj, Continuation continuation) throws DispatchException {
        if (!(continuation instanceof kw2)) {
            continuation.resumeWith(obj);
            return;
        }
        kw2 kw2Var = (kw2) continuation;
        ns1 ns1Var = kw2Var.d;
        Continuation continuation2 = kw2Var.e;
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj);
        Object sj1Var = thM809exceptionOrNullimpl == null ? obj : new sj1(thM809exceptionOrNullimpl);
        if (L(ns1Var, continuation2.getContext())) {
            kw2Var.f = sj1Var;
            kw2Var.c = 1;
            K(ns1Var, continuation2.getContext(), kw2Var);
            return;
        }
        pc3 pc3VarA = xba.a();
        if (pc3VarA.b >= 4294967296L) {
            kw2Var.f = sj1Var;
            kw2Var.c = 1;
            pc3VarA.u0(kw2Var);
            return;
        }
        pc3VarA.v0(true);
        try {
            xh5 xh5Var = (xh5) continuation2.getContext().get(xj6.f4567h);
            if (xh5Var == null || xh5Var.isActive()) {
                Object obj2 = kw2Var.g;
                CoroutineContext context = continuation2.getContext();
                Object objC = tba.c(context, obj2);
                kra kraVarC = objC != tba.a ? ks1.c(continuation2, context, objC) : null;
                try {
                    continuation2.resumeWith(obj);
                    Unit unit = Unit.a;
                    if (kraVarC == null || kraVarC.A0()) {
                        tba.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (kraVarC == null || kraVarC.A0()) {
                        tba.a(context, objC);
                    }
                    throw th;
                }
            } else {
                kw2Var.resumeWith(Result.m806constructorimpl(b.a(xh5Var.Z())));
            }
            while (pc3VarA.A0()) {
            }
        } catch (Throwable th2) {
            try {
                kw2Var.h(th2);
            } finally {
                pc3VarA.n0(true);
            }
        }
    }

    public static final void K(ns1 ns1Var, CoroutineContext coroutineContext, Runnable runnable) throws DispatchException {
        try {
            ns1Var.d(coroutineContext, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, ns1Var, coroutineContext);
        }
    }

    public static final boolean L(ns1 ns1Var, CoroutineContext coroutineContext) throws DispatchException {
        try {
            return ns1Var.s(coroutineContext);
        } catch (Throwable th) {
            throw new DispatchException(th, ns1Var, coroutineContext);
        }
    }

    public static final void M(View view, ds5 ds5Var) {
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, ds5Var);
    }

    public static final Object N(u69 u69Var, boolean z, u69 u69Var2, Function2 function2) {
        Object sj1Var;
        try {
            if (function2 instanceof BaseContinuationImpl) {
                xla.e(2, function2);
                sj1Var = function2.invoke(u69Var2, u69Var);
            } else {
                sj1Var = IntrinsicsKt__IntrinsicsJvmKt.wrapWithContinuationImpl(function2, u69Var2, u69Var);
            }
        } catch (DispatchException e) {
            u69Var.e0(new sj1(e.getCause()));
            throw e.getCause();
        } catch (Throwable th) {
            sj1Var = new sj1(th);
        }
        if (sj1Var == m55.getCOROUTINE_SUSPENDED()) {
            return m55.getCOROUTINE_SUSPENDED();
        }
        Object objF0 = u69Var.f0(sj1Var);
        if (objF0 == ki1.e) {
            return m55.getCOROUTINE_SUSPENDED();
        }
        u69Var.z0();
        if (!(objF0 instanceof sj1)) {
            return ki1.R(objF0);
        }
        if (!z) {
            Throwable th2 = ((sj1) objF0).a;
            if ((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).coroutine == u69Var) {
                if (sj1Var instanceof sj1) {
                    throw ((sj1) sj1Var).a;
                }
                return sj1Var;
            }
        }
        throw ((sj1) objF0).a;
    }

    public static final long O(long j, long j2, long j3, String str) {
        String property;
        int i2 = v5a.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lW0 = StringsKt.w0(property);
        if (lW0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lW0.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        StringBuilder sb = new StringBuilder("System property '");
        sb.append(str);
        sb.append("' should be in range ");
        sb.append(j2);
        ij6.y(sb, j3, "..", ", but is '");
        sb.append(jLongValue);
        sb.append('\'');
        throw new IllegalStateException(sb.toString().toString());
    }

    public static int P(int i2, int i3, String str) {
        return (int) O(i2, 1L, (i3 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    public static final Object[] Q(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        kd4.p();
                        return null;
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i3);
            }
            i2 = i3;
        }
    }

    public static final Object[] R(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i3 = i2 + 1;
                    objArrCopyOf[i2] = it.next();
                    if (i3 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                kd4.p();
                                return null;
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i3);
                        }
                        objArr[i3] = null;
                        return objArr;
                    }
                    i2 = i3;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final ExecutorService a(boolean z) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new vm1(z));
        executorServiceNewFixedThreadPool.getClass();
        return executorServiceNewFixedThreadPool;
    }

    public static final void b(yy yyVar, int i2) {
        yyVar.a = new int[i2];
        yyVar.b = new Object[i2];
    }

    public static final Executor c(ns1 ns1Var) {
        Executor executorN0;
        zd3 zd3Var = ns1Var instanceof zd3 ? (zd3) ns1Var : null;
        return (zd3Var == null || (executorN0 = zd3Var.n0()) == null) ? new nw2(ns1Var) : executorN0;
    }

    public static String d(int i2, int i3, String str) {
        if (i2 < 0) {
            return yk7.B("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return yk7.B("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        zg0.p(dv9.h("negative size: ", i3));
        return null;
    }

    public static final void e(m41 m41Var, Throwable th) {
        CancellationException cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationExceptionA == null) {
            cancellationExceptionA = e94.a("Channel was consumed, consumer had failed", th);
        }
        m41Var.h(cancellationExceptionA);
    }

    public static void f(int i2, int i3, String str, boolean z) {
        if (z) {
            return;
        }
        zg0.p(yk7.B(str, Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public static void g(int i2, String str, boolean z) {
        if (z) {
            return;
        }
        zg0.p(yk7.B(str, Integer.valueOf(i2)));
    }

    public static void h(long j, String str, boolean z) {
        if (z) {
            return;
        }
        zg0.p(yk7.B(str, Long.valueOf(j)));
    }

    public static void i(boolean z) {
        if (z) {
            return;
        }
        gx8.c();
    }

    public static void j(boolean z, Object obj) {
        if (z) {
            return;
        }
        l57.n(obj);
    }

    public static void k(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        zg0.p(yk7.B(str, obj));
    }

    public static void l(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        zg0.p(yk7.B(str, obj, obj2));
    }

    public static void m(int i2, int i3) {
        String strB;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strB = yk7.B("%s (%s) must not be negative", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    zg0.p(dv9.h("negative size: ", i3));
                    return;
                }
                strB = yk7.B("%s (%s) must be less than size (%s)", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static void n(int i2, Object[] objArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                j2b.o(dv9.h("at index ", i3));
                return;
            }
        }
    }

    public static void o(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(str);
    }

    public static void p(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            l2c.i(d(i2, i3, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX));
        }
    }

    public static void q(int i2, int i3, int i4) {
        String strD;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strD = d(i2, i4, "start index");
            } else {
                strD = (i3 < 0 || i3 > i4) ? d(i3, i4, "end index") : yk7.B("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strD);
        }
    }

    public static void r(int i2, String str, boolean z) {
        if (z) {
            return;
        }
        j2b.h(yk7.B(str, Integer.valueOf(i2)));
    }

    public static void s(String str, boolean z) {
        if (z) {
            return;
        }
        j2b.h(str);
    }

    public static void t(boolean z) {
        if (z) {
            return;
        }
        g0.e();
    }

    public static void u(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        j2b.h(yk7.B(str, obj));
    }

    public static bk1 v(String str, String str2) {
        f90 f90Var = new f90(str, str2);
        ak1 ak1VarB = bk1.b(f90.class);
        ak1VarB.e = 1;
        ak1VarB.f = new zj1(f90Var, 0);
        return ak1VarB.b();
    }

    public static Handler w(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return jp.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            kd4.k(cause);
            return null;
        }
    }

    public static final File x(Context context, String str) {
        context.getClass();
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    public static final sz8 y(Context context, Class cls, String str) {
        context.getClass();
        if (str == null || StringsKt.V(str)) {
            zg0.p("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        if (!Intrinsics.b(str, ":memory:")) {
            return new sz8(context, cls, str);
        }
        zg0.p("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        return null;
    }

    public static String z(int i2, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String strDecryptStr = SBUtil.decryptStr(str, i2);
            if (TextUtils.isEmpty(strDecryptStr)) {
                rv.C("decryptChapterContent", "original is empty");
                return "";
            }
            byte[] bArrW = rv.w(SBUtil.base64Decode(strDecryptStr));
            bArrW.getClass();
            Charset charsetForName = Charset.forName("utf-8");
            charsetForName.getClass();
            return new String(bArrW, charsetForName);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
