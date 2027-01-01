package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialDomException;
import androidx.credentials.exceptions.publickeycredential.GetPublicKeyCredentialDomException;
import androidx.credentials.internal.FrameworkClassParsingException;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$Role;
import com.facebook.react.uimanager.events.PointerEventHelper$EVENT;
import com.facebook.react.views.text.TextTransform;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.react.views.text.internal.span.ReactBackgroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactForegroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactStrikethroughSpan;
import com.facebook.react.views.text.internal.span.ReactUnderlineSpan;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaUnit;
import com.facebook.yoga.YogaValue;
import com.facebook.yoga.e;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.d;
import kotlinx.serialization.KSerializer;
import okio.SegmentedByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f94 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final lh5 e = new lh5();
    public static final kh5 f = new kh5();
    public static final xn9 g = new xn9(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final yn9 f2747h = new yn9(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static c44 f2748i;
    public static ju4 j;
    public static WeakReference k;

    public static boolean A(Context context) {
        context.getClass();
        return (context.getApplicationInfo().flags & 4194304) != 0 && (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_forceRTL", false) || d.q(System.getProperty("FORCE_RTL_FOR_TESTING", TJAdUnitConstants.String.FALSE), "true", true) || (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_allowRTL", true) && TextUtils.getLayoutDirectionFromLocale(Locale.getAvailableLocales()[0]) == 1));
    }

    public static float B(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final KSerializer C(KClass kClass, ArrayList arrayList, Function0 function0) {
        KSerializer lyVar;
        KSerializer vq8Var;
        KSerializer ykaVar;
        kClass.getClass();
        if (kClass.equals(wq8.a(Collection.class)) || kClass.equals(wq8.a(List.class)) || kClass.equals(wq8.a(List.class)) || kClass.equals(wq8.a(ArrayList.class))) {
            lyVar = new ly((KSerializer) arrayList.get(0), 0);
        } else if (kClass.equals(wq8.a(HashSet.class))) {
            lyVar = new ly((KSerializer) arrayList.get(0), 1);
        } else if (kClass.equals(wq8.a(Set.class)) || kClass.equals(wq8.a(Set.class)) || kClass.equals(wq8.a(LinkedHashSet.class))) {
            lyVar = new ly((KSerializer) arrayList.get(0), 2);
        } else if (kClass.equals(wq8.a(HashMap.class))) {
            lyVar = new ih4((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), 0);
        } else if (kClass.equals(wq8.a(Map.class)) || kClass.equals(wq8.a(Map.class)) || kClass.equals(wq8.a(LinkedHashMap.class))) {
            lyVar = new ih4((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), 1);
        } else {
            if (kClass.equals(wq8.a(Map.Entry.class))) {
                KSerializer kSerializer = (KSerializer) arrayList.get(0);
                KSerializer kSerializer2 = (KSerializer) arrayList.get(1);
                kSerializer.getClass();
                kSerializer2.getClass();
                vq8Var = new y56(kSerializer, kSerializer2, 0);
            } else {
                if (kClass.equals(wq8.a(Pair.class))) {
                    KSerializer kSerializer3 = (KSerializer) arrayList.get(0);
                    KSerializer kSerializer4 = (KSerializer) arrayList.get(1);
                    kSerializer3.getClass();
                    kSerializer4.getClass();
                    ykaVar = new y56(kSerializer3, kSerializer4, 1);
                } else if (kClass.equals(wq8.a(Triple.class))) {
                    KSerializer kSerializer5 = (KSerializer) arrayList.get(0);
                    KSerializer kSerializer6 = (KSerializer) arrayList.get(1);
                    KSerializer kSerializer7 = (KSerializer) arrayList.get(2);
                    kSerializer5.getClass();
                    kSerializer6.getClass();
                    kSerializer7.getClass();
                    ykaVar = new yka(kSerializer5, kSerializer6, kSerializer7);
                } else if (rv.H(kClass).isArray()) {
                    Object objInvoke = function0.invoke();
                    objInvoke.getClass();
                    KSerializer kSerializer8 = (KSerializer) arrayList.get(0);
                    kSerializer8.getClass();
                    vq8Var = new vq8((KClass) objInvoke, kSerializer8);
                } else {
                    lyVar = null;
                }
                lyVar = ykaVar;
            }
            lyVar = vq8Var;
        }
        if (lyVar != null) {
            return lyVar;
        }
        KSerializer[] kSerializerArr = (KSerializer[]) arrayList.toArray(new KSerializer[0]);
        return r34.m(kClass, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }

    public static PorterDuff.Mode D(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static final Uri E(String str) {
        Uri uri;
        str.getClass();
        Uri uri2 = Uri.parse(str);
        uri2.getClass();
        String scheme = uri2.getScheme();
        if ((scheme == null || scheme.length() == 0) && !d.y(str, "/", false)) {
            try {
                uri = Uri.parse(in7.t0(str));
            } catch (Throwable unused) {
                uri = null;
            }
            if (uri != null) {
                String scheme2 = uri.getScheme();
                if (scheme2 == null || scheme2.length() <= 0) {
                    String string = uri.toString();
                    string.getClass();
                    if (d.y(string, "/", false)) {
                    }
                }
                return uri;
            }
        }
        return uri2;
    }

    public static void F(File file, ArrayList arrayList) {
        String str;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cw0 cw0Var = (cw0) obj;
            InputStream inputStreamB = null;
            try {
                inputStreamB = cw0Var.b();
                if (inputStreamB != null) {
                    switch (cw0Var.a) {
                        case 0:
                            str = cw0Var.c;
                            break;
                        default:
                            str = cw0Var.c;
                            break;
                    }
                    t(new File(file, str), inputStreamB);
                }
            } catch (IOException unused) {
            } finally {
                ki1.j(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public static final int G(SegmentedByteString segmentedByteString, int i2) {
        int i3;
        int[] directory$okio = segmentedByteString.getDirectory();
        int i4 = i2 + 1;
        int length = segmentedByteString.getSegments().length;
        directory$okio.getClass();
        int i5 = length - 1;
        int i6 = 0;
        while (i6 <= i5) {
            i3 = (i6 + i5) >>> 1;
            int i7 = directory$okio[i3];
            if (i7 < i4) {
                i6 = i3 + 1;
            } else {
                if (i7 <= i4) {
                    if (i3 >= 0) {
                        return i3;
                    }
                    return ~i3;
                }
                i5 = i3 - 1;
            }
        }
        i3 = (-i6) - 1;
        if (i3 >= 0) {
            return i3;
        }
        return ~i3;
    }

    public static final KSerializer H(oc2 oc2Var, KType kType) {
        oc2Var.getClass();
        kType.getClass();
        KSerializer kSerializerU = l55.U(oc2Var, kType, true);
        if (kSerializerU != null) {
            return kSerializerU;
        }
        qhc.S(qhc.E(kType));
        throw null;
    }

    public static final KSerializer I(KClass kClass) {
        kClass.getClass();
        KSerializer kSerializerM = r34.m(kClass, new KSerializer[0]);
        return kSerializerM == null ? (KSerializer) s68.a.get(kClass) : kSerializerM;
    }

    public static final ArrayList J(oc2 oc2Var, List list, boolean z) {
        oc2Var.getClass();
        list.getClass();
        if (z) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(H(oc2Var, (KType) it.next()));
            }
            return arrayList;
        }
        List<KType> list3 = list;
        ArrayList arrayList2 = new ArrayList(dd1.o(list3, 10));
        for (KType kType : list3) {
            kType.getClass();
            KSerializer kSerializerU = l55.U(oc2Var, kType, false);
            if (kSerializerU == null) {
                return null;
            }
            arrayList2.add(kSerializerU);
        }
        return arrayList2;
    }

    public static final void K(zg7 zg7Var, int i2, int i3) {
        int i4 = 1 << i2;
        int i5 = zg7Var.o;
        if ((i5 & i4) != 0) {
            n39.K("Already pushed argument ".concat(zg7Var.g0().b(i2)));
            throw null;
        }
        zg7Var.o = i4 | i5;
        zg7Var.k[(zg7Var.l - zg7Var.g0().a) + i2] = i3;
    }

    public static final void L(zg7 zg7Var, int i2, Object obj) {
        int i3 = 1 << i2;
        int i4 = zg7Var.p;
        if ((i4 & i3) != 0) {
            n39.K("Already pushed argument ".concat(zg7Var.g0().c(i2)));
            throw null;
        }
        zg7Var.p = i3 | i4;
        zg7Var.m[(zg7Var.n - zg7Var.g0().b) + i2] = obj;
    }

    public static float M() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static Object a(Object obj, String str) {
        HashMap map = (HashMap) obj;
        if (!map.containsKey(str)) {
            return e;
        }
        Object obj2 = map.get(str);
        return obj2 == null ? f : obj2;
    }

    public static final Intent b(Context context, Class cls) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.addFlags(268435456);
        intent.addFlags(8388608);
        return intent;
    }

    public static final Exception c(ux2 ux2Var, String str, Exception exc) throws FrameworkClassParsingException {
        if (exc instanceof CreatePublicKeyCredentialDomException) {
            return new CreatePublicKeyCredentialDomException(ux2Var, str);
        }
        if (exc instanceof GetPublicKeyCredentialDomException) {
            return new GetPublicKeyCredentialDomException(ux2Var, str);
        }
        throw new FrameworkClassParsingException();
    }

    public static final void d(Uri.Builder builder, Uri uri, Collection collection) {
        builder.getClass();
        collection.getClass();
        for (String str : uri.getQueryParameterNames()) {
            if (!collection.contains(str)) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builder.appendQueryParameter(str, it.next());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:189:0x0297  */
    /* JADX WARN: Code duplicated, block: B:206:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:208:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:210:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:212:0x030f  */
    /* JADX WARN: Code duplicated, block: B:234:0x037c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0398  */
    /* JADX WARN: Code duplicated, block: B:238:0x039d  */
    /* JADX WARN: Code duplicated, block: B:242:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:252:0x042e  */
    /* JADX WARN: Code duplicated, block: B:322:0x0537  */
    /* JADX WARN: Code duplicated, block: B:339:0x057b  */
    /* JADX WARN: Code duplicated, block: B:410:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:413:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:414:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:417:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:418:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:420:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:422:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:425:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:427:0x06d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:437:0x06f1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x0117  */
    public static void e(mo1 mo1Var, et5 et5Var, ArrayList arrayList, int i2) {
        int i3;
        o31[] o31VarArr;
        int i4;
        int i5;
        tn1[] tn1VarArr;
        float f2;
        boolean z;
        boolean z2;
        boolean z3;
        int i6;
        lo1 lo1Var;
        et5 et5Var2;
        lo1 lo1Var2;
        tp9 tp9Var;
        tn1 tn1Var;
        tp9 tp9Var2;
        int i7;
        tn1[] tn1VarArr2;
        tn1 tn1Var2;
        tn1 tn1Var3;
        tp9 tp9Var3;
        tp9 tp9Var4;
        lo1 lo1Var3;
        int i8;
        tn1[] tn1VarArr3;
        int i9;
        tn1 tn1Var4;
        tn1 tn1Var5;
        tp9 tp9Var5;
        tn1 tn1Var6;
        tp9 tp9Var6;
        int size;
        ArrayList arrayList2;
        float f3;
        float f4;
        int i10;
        tp9 tp9Var7;
        tp9 tp9Var8;
        tp9 tp9Var9;
        tp9 tp9Var10;
        wy wyVarL;
        float f5;
        tn1 tn1Var7;
        lo1 lo1Var4;
        int i11;
        int i12;
        int i13;
        lo1 lo1Var5;
        float f6;
        mo1 mo1Var2 = mo1Var;
        if (i2 == 0) {
            i3 = mo1Var2.D0;
            o31VarArr = mo1Var2.G0;
            i4 = 0;
        } else {
            i3 = mo1Var2.E0;
            o31VarArr = mo1Var2.F0;
            i4 = 2;
        }
        int i14 = i3;
        o31[] o31VarArr2 = o31VarArr;
        int i15 = 0;
        while (i15 < i14) {
            o31 o31Var = o31VarArr2[i15];
            boolean z4 = o31Var.q;
            lo1 lo1Var6 = o31Var.a;
            tn1[] tn1VarArr4 = lo1Var6.R;
            int i16 = 8;
            if (z4) {
                i5 = i15;
                tn1VarArr = tn1VarArr4;
                f2 = 0.0f;
            } else {
                int i17 = o31Var.l;
                int i18 = i17 * 2;
                lo1 lo1Var7 = lo1Var6;
                lo1 lo1Var8 = lo1Var7;
                boolean z5 = false;
                f2 = 0.0f;
                while (!z5) {
                    o31Var.f3777i++;
                    lo1[] lo1VarArr = lo1Var7.p0;
                    tn1[] tn1VarArr5 = lo1Var7.R;
                    lo1VarArr[i17] = null;
                    lo1Var7.o0[i17] = null;
                    if (lo1Var7.i0 != i16) {
                        lo1Var7.n(i17);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        tn1VarArr5[i18].e();
                        int i19 = i18 + 1;
                        tn1VarArr5[i19].e();
                        tn1VarArr5[i18].e();
                        tn1VarArr5[i19].e();
                        if (o31Var.b == null) {
                            o31Var.b = lo1Var7;
                        }
                        o31Var.d = lo1Var7;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = lo1Var7.U[i17];
                        if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                            i12 = i15;
                            int i20 = lo1Var7.t[i17];
                            i13 = i17;
                            if (i20 == 0 || i20 == 3 || i20 == 2) {
                                o31Var.j++;
                                float f7 = lo1Var7.n0[i13];
                                if (f7 > 0.0f) {
                                    f6 = f7;
                                    o31Var.k += f6;
                                } else {
                                    f6 = f7;
                                }
                                if (lo1Var7.i0 != 8 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour && (i20 == 0 || i20 == 3)) {
                                    if (f6 < 0.0f) {
                                        o31Var.n = true;
                                    } else {
                                        o31Var.o = true;
                                    }
                                    if (o31Var.f3776h == null) {
                                        o31Var.f3776h = new ArrayList();
                                    }
                                    o31Var.f3776h.add(lo1Var7);
                                }
                                if (o31Var.f == null) {
                                    o31Var.f = lo1Var7;
                                }
                                lo1 lo1Var9 = o31Var.g;
                                if (lo1Var9 != null) {
                                    lo1Var9.o0[i13] = lo1Var7;
                                }
                                o31Var.g = lo1Var7;
                            }
                            if (i13 == 0) {
                                if (lo1Var7.r == 0 && lo1Var7.u == 0) {
                                    int i21 = lo1Var7.v;
                                }
                            } else if (lo1Var7.s == 0 && lo1Var7.x == 0) {
                                int i22 = lo1Var7.y;
                            }
                        } else {
                            i12 = i15;
                            i13 = i17;
                            tn1VarArr4 = tn1VarArr4;
                        }
                    } else {
                        i12 = i15;
                        i13 = i17;
                        tn1VarArr4 = tn1VarArr4;
                    }
                    if (lo1Var8 != lo1Var7) {
                        lo1Var8.p0[i13] = lo1Var7;
                    }
                    tn1 tn1Var8 = tn1VarArr5[i18 + 1].f;
                    if (tn1Var8 != null) {
                        lo1Var5 = tn1Var8.d;
                        tn1 tn1Var9 = lo1Var5.R[i18].f;
                        if (tn1Var9 == null || tn1Var9.d != lo1Var7) {
                            lo1Var5 = null;
                        }
                    } else {
                        lo1Var5 = null;
                    }
                    if (lo1Var5 == null) {
                        lo1Var5 = lo1Var7;
                        z5 = true;
                    }
                    lo1Var8 = lo1Var7;
                    i17 = i13;
                    tn1VarArr4 = tn1VarArr4;
                    i16 = 8;
                    lo1Var7 = lo1Var5;
                    i15 = i12;
                }
                i5 = i15;
                int i23 = i17;
                tn1VarArr = tn1VarArr4;
                lo1 lo1Var10 = o31Var.b;
                if (lo1Var10 != null) {
                    lo1Var10.R[i18].e();
                }
                lo1 lo1Var11 = o31Var.d;
                if (lo1Var11 != null) {
                    lo1Var11.R[i18 + 1].e();
                }
                o31Var.c = lo1Var7;
                if (i23 == 0 && o31Var.m) {
                    o31Var.e = lo1Var7;
                } else {
                    o31Var.e = lo1Var6;
                }
                o31Var.p = o31Var.o && o31Var.n;
            }
            o31Var.q = true;
            if (arrayList == null || arrayList.contains(lo1Var6)) {
                lo1 lo1Var12 = o31Var.c;
                lo1 lo1Var13 = o31Var.b;
                lo1 lo1Var14 = o31Var.d;
                lo1 lo1Var15 = o31Var.e;
                float f8 = o31Var.k;
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = mo1Var2.U;
                tn1[] tn1VarArr6 = mo1Var2.R;
                boolean z6 = constraintWidget$DimensionBehaviourArr[i2] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (i2 == 0) {
                    int i24 = lo1Var15.l0;
                    boolean z7 = i24 == 0;
                    z = i24 == 1;
                    z2 = i24 == 2;
                    z3 = z7;
                } else {
                    int i25 = lo1Var15.m0;
                    boolean z8 = i25 == 0;
                    z = i25 == 1;
                    z2 = i25 == 2;
                    z3 = z8;
                }
                boolean z9 = false;
                while (!z9) {
                    tn1[] tn1VarArr7 = lo1Var6.R;
                    tn1 tn1Var10 = tn1VarArr7[i4];
                    int i26 = z2 ? 1 : 4;
                    int iE = tn1Var10.e();
                    tn1[] tn1VarArr8 = tn1VarArr6;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = lo1Var6.U[i2];
                    boolean z10 = z2;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z11 = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && lo1Var6.t[i2] == 0;
                    tn1 tn1Var11 = tn1Var10.f;
                    if (tn1Var11 != null && lo1Var6 != lo1Var6) {
                        iE = tn1Var11.e() + iE;
                    }
                    int i27 = iE;
                    if (z10 && lo1Var6 != lo1Var6 && lo1Var6 != lo1Var13) {
                        i26 = 8;
                    }
                    lo1 lo1Var16 = lo1Var6;
                    tn1 tn1Var12 = tn1Var10.f;
                    if (tn1Var12 != null) {
                        tp9 tp9Var11 = tn1Var10.f4215i;
                        tp9 tp9Var12 = tn1Var12.f4215i;
                        if (lo1Var6 == lo1Var13) {
                            et5Var.f(tp9Var11, tp9Var12, i27, 6);
                        } else {
                            et5Var.f(tp9Var11, tp9Var12, i27, 8);
                        }
                        if (z11 && !z10) {
                            i26 = 5;
                        }
                        et5Var.e(tn1Var10.f4215i, tn1Var10.f.f4215i, i27, (lo1Var6 == lo1Var13 && z10 && lo1Var6.T[i2]) ? 5 : i26);
                    } else {
                        i14 = i14;
                    }
                    if (z6) {
                        if (lo1Var6.i0 == 8 || lo1Var6.U[i2] != constraintWidget$DimensionBehaviour4) {
                            i11 = 0;
                        } else {
                            i11 = 0;
                            et5Var.f(tn1VarArr7[i4 + 1].f4215i, tn1VarArr7[i4].f4215i, 0, 5);
                        }
                        et5Var.f(tn1VarArr7[i4].f4215i, tn1VarArr8[i4].f4215i, i11, 8);
                    }
                    tn1 tn1Var13 = tn1VarArr7[i4 + 1].f;
                    if (tn1Var13 != null) {
                        lo1Var4 = tn1Var13.d;
                        tn1 tn1Var14 = lo1Var4.R[i4].f;
                        if (tn1Var14 == null || tn1Var14.d != lo1Var6) {
                            lo1Var4 = null;
                        }
                    } else {
                        lo1Var4 = null;
                    }
                    if (lo1Var4 != null) {
                        lo1Var6 = lo1Var4;
                    } else {
                        z9 = true;
                    }
                    lo1Var6 = lo1Var16;
                    tn1VarArr6 = tn1VarArr8;
                    z2 = z10;
                    i14 = i14;
                }
                tn1[] tn1VarArr9 = tn1VarArr6;
                boolean z12 = z2;
                i6 = i14;
                if (lo1Var14 != null) {
                    int i28 = i4 + 1;
                    if (lo1Var12.R[i28].f != null) {
                        tn1 tn1Var15 = lo1Var14.R[i28];
                        if (lo1Var14.U[i2] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && lo1Var14.t[i2] == 0 && !z12) {
                            tn1 tn1Var16 = tn1Var15.f;
                            if (tn1Var16.d == mo1Var2) {
                                et5Var.e(tn1Var15.f4215i, tn1Var16.f4215i, -tn1Var15.e(), 5);
                            } else if (z12) {
                                tn1Var7 = tn1Var15.f;
                                if (tn1Var7.d == mo1Var2) {
                                    et5Var.e(tn1Var15.f4215i, tn1Var7.f4215i, -tn1Var15.e(), 4);
                                }
                            }
                        } else if (z12) {
                            tn1Var7 = tn1Var15.f;
                            if (tn1Var7.d == mo1Var2) {
                                et5Var.e(tn1Var15.f4215i, tn1Var7.f4215i, -tn1Var15.e(), 4);
                            }
                        }
                        et5Var.g(tn1Var15.f4215i, lo1Var12.R[i28].f.f4215i, -tn1Var15.e(), 6);
                    }
                }
                if (z6) {
                    int i29 = i4 + 1;
                    tp9 tp9Var13 = tn1VarArr9[i29].f4215i;
                    tn1 tn1Var17 = lo1Var12.R[i29];
                    et5Var.f(tp9Var13, tn1Var17.f4215i, tn1Var17.e(), 8);
                }
                ArrayList arrayList3 = o31Var.f3776h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (o31Var.n && !o31Var.p) {
                        f8 = o31Var.j;
                    }
                    lo1 lo1Var17 = null;
                    float f9 = f2;
                    int i30 = 0;
                    while (i30 < size) {
                        lo1 lo1Var18 = (lo1) arrayList3.get(i30);
                        float[] fArr = lo1Var18.n0;
                        tn1[] tn1VarArr10 = lo1Var18.R;
                        float f10 = fArr[i2];
                        if (f10 >= f2) {
                            arrayList2 = arrayList3;
                            if (f10 == f2) {
                                et5Var.e(tn1VarArr10[i4 + 1].f4215i, tn1VarArr10[i4].f4215i, 0, 8);
                                size = size;
                                f4 = f2;
                                f9 = f9;
                                i10 = i30;
                            } else {
                                float f11 = f9;
                                if (lo1Var17 != null) {
                                    tn1[] tn1VarArr11 = lo1Var17.R;
                                    tp9Var7 = tn1VarArr11[i4].f4215i;
                                    int i31 = i4 + 1;
                                    tp9Var8 = tn1VarArr11[i31].f4215i;
                                    tp9Var9 = tn1VarArr10[i4].f4215i;
                                    tp9Var10 = tn1VarArr10[i31].f4215i;
                                    wyVarL = et5Var.l();
                                    f5 = f2;
                                    wyVarL.b = f5;
                                    f4 = f5;
                                    if (f8 != f5 || f11 == f10) {
                                        i10 = i30;
                                        f3 = f10;
                                        wyVarL.d.g(tp9Var7, 1.0f);
                                        wyVarL.d.g(tp9Var8, -1.0f);
                                        wyVarL.d.g(tp9Var10, 1.0f);
                                        wyVarL.d.g(tp9Var9, -1.0f);
                                    } else {
                                        ky kyVar = wyVarL.d;
                                        if (f11 == f4) {
                                            i10 = i30;
                                            kyVar.g(tp9Var7, 1.0f);
                                            wyVarL.d.g(tp9Var8, -1.0f);
                                            f3 = f10;
                                        } else {
                                            i10 = i30;
                                            f3 = f10;
                                            if (f10 == f2) {
                                                kyVar.g(tp9Var9, 1.0f);
                                                wyVarL.d.g(tp9Var10, -1.0f);
                                            } else {
                                                float f12 = (f11 / f8) / (f3 / f8);
                                                kyVar.g(tp9Var7, 1.0f);
                                                wyVarL.d.g(tp9Var8, -1.0f);
                                                wyVarL.d.g(tp9Var10, f12);
                                                wyVarL.d.g(tp9Var9, -f12);
                                            }
                                        }
                                    }
                                    et5Var.c(wyVarL);
                                } else {
                                    f3 = f10;
                                    f4 = f2;
                                    i10 = i30;
                                }
                                lo1Var17 = lo1Var18;
                                f9 = f3;
                            }
                        } else {
                            if (o31Var.p) {
                                arrayList2 = arrayList3;
                                et5Var.e(tn1VarArr10[i4 + 1].f4215i, tn1VarArr10[i4].f4215i, 0, 4);
                            } else {
                                f10 = 1.0f;
                                arrayList2 = arrayList3;
                                if (f10 == f2) {
                                    et5Var.e(tn1VarArr10[i4 + 1].f4215i, tn1VarArr10[i4].f4215i, 0, 8);
                                } else {
                                    float f13 = f9;
                                    if (lo1Var17 != null) {
                                        tn1[] tn1VarArr12 = lo1Var17.R;
                                        tp9Var7 = tn1VarArr12[i4].f4215i;
                                        int i32 = i4 + 1;
                                        tp9Var8 = tn1VarArr12[i32].f4215i;
                                        tp9Var9 = tn1VarArr10[i4].f4215i;
                                        tp9Var10 = tn1VarArr10[i32].f4215i;
                                        wyVarL = et5Var.l();
                                        f5 = f2;
                                        wyVarL.b = f5;
                                        f4 = f5;
                                        if (f8 != f5) {
                                            i10 = i30;
                                            f3 = f10;
                                            wyVarL.d.g(tp9Var7, 1.0f);
                                            wyVarL.d.g(tp9Var8, -1.0f);
                                            wyVarL.d.g(tp9Var10, 1.0f);
                                            wyVarL.d.g(tp9Var9, -1.0f);
                                        } else {
                                            i10 = i30;
                                            f3 = f10;
                                            wyVarL.d.g(tp9Var7, 1.0f);
                                            wyVarL.d.g(tp9Var8, -1.0f);
                                            wyVarL.d.g(tp9Var10, 1.0f);
                                            wyVarL.d.g(tp9Var9, -1.0f);
                                        }
                                        et5Var.c(wyVarL);
                                    } else {
                                        f3 = f10;
                                        f4 = f2;
                                        i10 = i30;
                                    }
                                    lo1Var17 = lo1Var18;
                                    f9 = f3;
                                }
                            }
                            size = size;
                            f4 = f2;
                            f9 = f9;
                            i10 = i30;
                        }
                        i30 = i10 + 1;
                        arrayList3 = arrayList2;
                        size = size;
                        f2 = f4;
                    }
                }
                if (lo1Var13 == null || !(lo1Var13 == lo1Var14 || z12)) {
                    lo1Var = lo1Var14;
                    if (z3 && lo1Var13 != null) {
                        int i33 = o31Var.j;
                        boolean z13 = i33 > 0 && o31Var.f3777i == i33;
                        lo1 lo1Var19 = lo1Var13;
                        lo1 lo1Var20 = lo1Var19;
                        while (true) {
                            tn1[] tn1VarArr13 = lo1Var20.R;
                            if (lo1Var19 == null) {
                                break;
                            }
                            tn1[] tn1VarArr14 = lo1Var19.R;
                            lo1 lo1Var21 = lo1Var19.p0[i2];
                            while (true) {
                                if (lo1Var21 == null) {
                                    i7 = 8;
                                    break;
                                }
                                i7 = 8;
                                if (lo1Var21.i0 != 8) {
                                    break;
                                } else {
                                    lo1Var21 = lo1Var21.p0[i2];
                                }
                            }
                            if (lo1Var21 != null || lo1Var19 == lo1Var) {
                                tn1 tn1Var18 = tn1VarArr14[i4];
                                tp9 tp9Var14 = tn1Var18.f4215i;
                                tn1 tn1Var19 = tn1Var18.f;
                                tp9 tp9Var15 = tn1Var19 != null ? tn1Var19.f4215i : null;
                                if (lo1Var20 != lo1Var19) {
                                    tp9Var15 = tn1VarArr13[i4 + 1].f4215i;
                                } else if (lo1Var19 == lo1Var13) {
                                    tn1 tn1Var20 = tn1VarArr[i4].f;
                                    tp9Var15 = tn1Var20 != null ? tn1Var20.f4215i : null;
                                }
                                int iE2 = tn1Var18.e();
                                int i34 = i4 + 1;
                                int iE3 = tn1VarArr14[i34].e();
                                if (lo1Var21 != null) {
                                    tn1Var2 = lo1Var21.R[i4];
                                    tn1VarArr2 = tn1VarArr13;
                                    tp9Var4 = tn1Var2.f4215i;
                                } else {
                                    tn1VarArr2 = tn1VarArr13;
                                    tn1Var2 = lo1Var12.R[i34].f;
                                    if (tn1Var2 != null) {
                                        tp9Var4 = tn1Var2.f4215i;
                                    } else {
                                        tn1Var3 = tn1Var2;
                                        tp9Var3 = null;
                                    }
                                    tp9 tp9Var16 = tn1VarArr14[i34].f4215i;
                                    if (tn1Var3 != null) {
                                        iE3 += tn1Var3.e();
                                    }
                                    int iE4 = tn1VarArr2[i34].e() + iE2;
                                    if (tp9Var14 != null || tp9Var15 == null || tp9Var3 == null || tp9Var16 == null) {
                                        lo1Var3 = lo1Var21;
                                        i8 = 8;
                                    } else {
                                        if (lo1Var19 == lo1Var13) {
                                            iE4 = lo1Var13.R[i4].e();
                                        }
                                        int i35 = iE4;
                                        if (lo1Var19 == lo1Var) {
                                            iE3 = lo1Var.R[i34].e();
                                        }
                                        lo1Var3 = lo1Var21;
                                        i8 = 8;
                                        et5Var.b(tp9Var14, tp9Var15, i35, 0.5f, tp9Var3, tp9Var16, iE3, z13 ? 8 : 5);
                                    }
                                }
                                tn1 tn1Var21 = tn1Var2;
                                tp9Var3 = tp9Var4;
                                tn1Var3 = tn1Var21;
                                tp9 tp9Var17 = tn1VarArr14[i34].f4215i;
                                if (tn1Var3 != null) {
                                    iE3 += tn1Var3.e();
                                }
                                int iE5 = tn1VarArr2[i34].e() + iE2;
                                if (tp9Var14 != null) {
                                    lo1Var3 = lo1Var21;
                                    i8 = 8;
                                } else {
                                    lo1Var3 = lo1Var21;
                                    i8 = 8;
                                }
                            } else {
                                lo1Var3 = lo1Var21;
                                i8 = i7;
                            }
                            if (lo1Var19.i0 != i8) {
                                lo1Var20 = lo1Var19;
                            }
                            lo1Var19 = lo1Var3;
                            lo1Var20 = lo1Var20;
                        }
                    } else {
                        int i36 = 8;
                        if (z && lo1Var13 != null) {
                            int i37 = o31Var.j;
                            boolean z14 = i37 > 0 && o31Var.f3777i == i37;
                            lo1 lo1Var22 = lo1Var13;
                            lo1 lo1Var23 = lo1Var22;
                            while (true) {
                                tn1[] tn1VarArr15 = lo1Var22.R;
                                if (lo1Var23 == null) {
                                    break;
                                }
                                tn1[] tn1VarArr16 = lo1Var23.R;
                                lo1 lo1Var24 = lo1Var23.p0[i2];
                                while (lo1Var24 != null && lo1Var24.i0 == i36) {
                                    lo1Var24 = lo1Var24.p0[i2];
                                }
                                if (lo1Var23 == lo1Var13 || lo1Var23 == lo1Var || lo1Var24 == null) {
                                    lo1Var2 = lo1Var22;
                                } else {
                                    if (lo1Var24 == lo1Var) {
                                        lo1Var24 = null;
                                    }
                                    tn1 tn1Var22 = tn1VarArr16[i4];
                                    tp9 tp9Var18 = tn1Var22.f4215i;
                                    int i38 = i4 + 1;
                                    tp9 tp9Var19 = tn1VarArr15[i38].f4215i;
                                    int iE6 = tn1Var22.e();
                                    int iE7 = tn1VarArr16[i38].e();
                                    if (lo1Var24 != null) {
                                        tn1Var = lo1Var24.R[i4];
                                        tp9Var = tn1Var.f4215i;
                                        lo1Var2 = lo1Var22;
                                        tn1 tn1Var23 = tn1Var.f;
                                        tp9Var2 = tn1Var23 != null ? tn1Var23.f4215i : null;
                                    } else {
                                        lo1Var2 = lo1Var22;
                                        tn1 tn1Var24 = lo1Var.R[i4];
                                        tp9Var = tn1Var24 != null ? tn1Var24.f4215i : null;
                                        tp9 tp9Var20 = tn1VarArr16[i38].f4215i;
                                        tn1Var = tn1Var24;
                                        tp9Var2 = tp9Var20;
                                    }
                                    if (tn1Var != null) {
                                        iE7 += tn1Var.e();
                                    }
                                    int iE8 = tn1VarArr15[i38].e() + iE6;
                                    int i39 = z14 ? 8 : 4;
                                    if (tp9Var18 != null && tp9Var19 != null && tp9Var != null && tp9Var2 != null) {
                                        et5Var.b(tp9Var18, tp9Var19, iE8, 0.5f, tp9Var, tp9Var2, iE7, i39);
                                    }
                                    lo1Var24 = lo1Var24;
                                }
                                i36 = 8;
                                if (lo1Var23.i0 != 8) {
                                    lo1Var2 = lo1Var23;
                                }
                                lo1Var23 = lo1Var24;
                                lo1Var22 = lo1Var2;
                            }
                            et5Var2 = et5Var;
                            tn1 tn1Var25 = lo1Var13.R[i4];
                            tn1 tn1Var26 = tn1VarArr[i4].f;
                            int i40 = i4 + 1;
                            tn1 tn1Var27 = lo1Var.R[i40];
                            tn1 tn1Var28 = lo1Var12.R[i40].f;
                            if (tn1Var26 != null) {
                                if (lo1Var13 != lo1Var) {
                                    et5Var2.e(tn1Var25.f4215i, tn1Var26.f4215i, tn1Var25.e(), 5);
                                } else if (tn1Var28 != null) {
                                    et5Var2.b(tn1Var25.f4215i, tn1Var26.f4215i, tn1Var25.e(), 0.5f, tn1Var27.f4215i, tn1Var28.f4215i, tn1Var27.e(), 5);
                                }
                            }
                            if (tn1Var28 != null && lo1Var13 != lo1Var) {
                                et5Var2.e(tn1Var27.f4215i, tn1Var28.f4215i, -tn1Var27.e(), 5);
                            }
                        }
                        if ((z3 || z) && lo1Var13 != null && lo1Var13 != lo1Var) {
                            tn1VarArr3 = lo1Var13.R;
                            tn1 tn1Var29 = tn1VarArr3[i4];
                            if (lo1Var == null) {
                                lo1Var = lo1Var13;
                            }
                            tn1[] tn1VarArr17 = lo1Var.R;
                            i9 = i4 + 1;
                            tn1Var4 = tn1VarArr17[i9];
                            tn1Var5 = tn1Var29.f;
                            if (tn1Var5 != null) {
                                tp9Var5 = tn1Var5.f4215i;
                            } else {
                                tp9Var5 = null;
                            }
                            tn1Var6 = tn1Var4.f;
                            if (tn1Var6 != null) {
                                tp9Var6 = tn1Var6.f4215i;
                            } else {
                                tp9Var6 = null;
                            }
                            if (lo1Var12 != lo1Var) {
                                tn1 tn1Var30 = lo1Var12.R[i9].f;
                                tp9Var6 = tn1Var30 != null ? tn1Var30.f4215i : null;
                            }
                            if (lo1Var13 == lo1Var) {
                                tn1Var4 = tn1VarArr3[i9];
                            }
                            if (tp9Var5 == null && tp9Var6 != null) {
                                et5Var2.b(tn1Var29.f4215i, tp9Var5, tn1Var29.e(), 0.5f, tp9Var6, tn1Var4.f4215i, tn1VarArr17[i9].e(), 5);
                            }
                        }
                    }
                } else {
                    tn1 tn1Var31 = tn1VarArr[i4];
                    int i41 = i4 + 1;
                    tn1 tn1Var32 = lo1Var12.R[i41];
                    tn1 tn1Var33 = tn1Var31.f;
                    tp9 tp9Var21 = tn1Var33 != null ? tn1Var33.f4215i : null;
                    tn1 tn1Var34 = tn1Var32.f;
                    tp9 tp9Var22 = tn1Var34 != null ? tn1Var34.f4215i : null;
                    tn1 tn1Var35 = lo1Var13.R[i4];
                    if (lo1Var14 != null) {
                        tn1Var32 = lo1Var14.R[i41];
                    }
                    if (tp9Var21 == null || tp9Var22 == null) {
                        lo1Var = lo1Var14;
                    } else {
                        float f14 = i2 == 0 ? lo1Var15.f0 : lo1Var15.g0;
                        int iE9 = tn1Var35.e();
                        int iE10 = tn1Var32.e();
                        tp9 tp9Var23 = tn1Var35.f4215i;
                        tp9 tp9Var24 = tn1Var32.f4215i;
                        tp9 tp9Var25 = tp9Var21;
                        lo1Var = lo1Var14;
                        et5Var.b(tp9Var23, tp9Var25, iE9, f14, tp9Var22, tp9Var24, iE10, 7);
                    }
                }
                et5Var2 = et5Var;
                if (z3) {
                    tn1VarArr3 = lo1Var13.R;
                    tn1 tn1Var210 = tn1VarArr3[i4];
                    if (lo1Var == null) {
                        lo1Var = lo1Var13;
                    }
                    tn1[] tn1VarArr18 = lo1Var.R;
                    i9 = i4 + 1;
                    tn1Var4 = tn1VarArr18[i9];
                    tn1Var5 = tn1Var210.f;
                    if (tn1Var5 != null) {
                        tp9Var5 = tn1Var5.f4215i;
                    } else {
                        tp9Var5 = null;
                    }
                    tn1Var6 = tn1Var4.f;
                    if (tn1Var6 != null) {
                        tp9Var6 = tn1Var6.f4215i;
                    } else {
                        tp9Var6 = null;
                    }
                    if (lo1Var12 != lo1Var) {
                        tn1 tn1Var36 = lo1Var12.R[i9].f;
                        tp9Var6 = tn1Var36 != null ? tn1Var36.f4215i : null;
                    }
                    if (lo1Var13 == lo1Var) {
                        tn1Var4 = tn1VarArr3[i9];
                    }
                    if (tp9Var5 == null) {
                    }
                } else {
                    tn1VarArr3 = lo1Var13.R;
                    tn1 tn1Var211 = tn1VarArr3[i4];
                    if (lo1Var == null) {
                        lo1Var = lo1Var13;
                    }
                    tn1[] tn1VarArr19 = lo1Var.R;
                    i9 = i4 + 1;
                    tn1Var4 = tn1VarArr19[i9];
                    tn1Var5 = tn1Var211.f;
                    if (tn1Var5 != null) {
                        tp9Var5 = tn1Var5.f4215i;
                    } else {
                        tp9Var5 = null;
                    }
                    tn1Var6 = tn1Var4.f;
                    if (tn1Var6 != null) {
                        tp9Var6 = tn1Var6.f4215i;
                    } else {
                        tp9Var6 = null;
                    }
                    if (lo1Var12 != lo1Var) {
                        tn1 tn1Var37 = lo1Var12.R[i9].f;
                        tp9Var6 = tn1Var37 != null ? tn1Var37.f4215i : null;
                    }
                    if (lo1Var13 == lo1Var) {
                        tn1Var4 = tn1VarArr3[i9];
                    }
                    if (tp9Var5 == null) {
                    }
                }
            } else {
                i6 = i14;
            }
            i15 = i5 + 1;
            mo1Var2 = mo1Var;
            i14 = i6;
        }
    }

    public static final void f(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        if (mode == 0 || mode2 == 0) {
            j2b.h("A catalyst view must have an explicit width and height given to it. This should normally happen as part of the standard catalyst UI framework.");
        }
    }

    public static void g(ch8 ch8Var, SpannableStringBuilder spannableStringBuilder, ArrayList arrayList, f9a f9aVar, boolean z, Map map, int i2) {
        f9a f9aVar2;
        float fE;
        f9a f9aVar3 = ch8Var.A;
        if (f9aVar != null) {
            f9aVar3.getClass();
            f9a f9aVar4 = new f9a();
            f9aVar4.a = f9aVar.a;
            f9aVar4.b = !Float.isNaN(f9aVar3.b) ? f9aVar3.b : f9aVar.b;
            f9aVar4.c = !Float.isNaN(f9aVar3.c) ? f9aVar3.c : f9aVar.c;
            f9aVar4.d = !Float.isNaN(f9aVar3.d) ? f9aVar3.d : f9aVar.d;
            f9aVar4.e(!Float.isNaN(f9aVar3.g) ? f9aVar3.g : f9aVar.g);
            f9aVar4.e = !Float.isNaN(f9aVar3.e) ? f9aVar3.e : f9aVar.e;
            TextTransform textTransform = f9aVar3.f;
            if (textTransform == TextTransform.UNSET) {
                textTransform = f9aVar.f;
            }
            f9aVar4.f = textTransform;
            f9aVar2 = f9aVar4;
        } else {
            f9aVar2 = f9aVar3;
        }
        int iK = ch8Var.k();
        int i3 = 0;
        while (i3 < iK) {
            zk8 zk8VarJ = ch8Var.j(i3);
            zk8VarJ.getClass();
            e eVar = zk8VarJ.u;
            if (zk8VarJ instanceof ch8) {
                g((ch8) zk8VarJ, spannableStringBuilder, arrayList, f9aVar2, z, map, spannableStringBuilder.length());
            } else if (zk8VarJ instanceof s34) {
                spannableStringBuilder.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                int length = spannableStringBuilder.length() - 1;
                int length2 = spannableStringBuilder.length();
                s34 s34Var = (s34) zk8VarJ;
                qba qbaVar = s34Var.d;
                yzb.f(qbaVar);
                Resources resources = qbaVar.getResources();
                int iCeil = (int) Math.ceil(s34Var.D);
                int iCeil2 = (int) Math.ceil(s34Var.F);
                resources.getClass();
                arrayList.add(new wf9(length, length2, new t34(resources, iCeil2, iCeil, s34Var.G, s34Var.B, s34Var.C, s34Var.z, s34Var.A, s34Var.E)));
            } else {
                if (!z) {
                    throw new IllegalViewOperationException(ij6.m(zk8VarJ.getClass(), "Unexpected view type nested under a <Text> or <TextInput> node: "));
                }
                int i4 = zk8VarJ.a;
                long jJni_YGNodeStyleGetWidthJNI = YogaNative.jni_YGNodeStyleGetWidthJNI(eVar.f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) jJni_YGNodeStyleGetWidthJNI);
                YogaUnit yogaUnitFromInt = YogaUnit.fromInt((int) (jJni_YGNodeStyleGetWidthJNI >> 32));
                yogaUnitFromInt.getClass();
                new YogaValue(fIntBitsToFloat, yogaUnitFromInt);
                long jJni_YGNodeStyleGetHeightJNI = YogaNative.jni_YGNodeStyleGetHeightJNI(eVar.f);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) jJni_YGNodeStyleGetHeightJNI);
                YogaUnit yogaUnitFromInt2 = YogaUnit.fromInt((int) (jJni_YGNodeStyleGetHeightJNI >> 32));
                yogaUnitFromInt2.getClass();
                new YogaValue(fIntBitsToFloat2, yogaUnitFromInt2);
                YogaUnit yogaUnit = YogaUnit.POINT;
                if (yogaUnitFromInt == yogaUnit && yogaUnitFromInt2 == yogaUnit) {
                    fE = fIntBitsToFloat;
                } else {
                    zk8VarJ.h(Float.NaN, Float.NaN);
                    fE = eVar.e();
                    fIntBitsToFloat2 = eVar.b();
                }
                spannableStringBuilder.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                arrayList.add(new wf9(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new daa(i4, (int) fE, (int) fIntBitsToFloat2)));
                if (map == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                map.put(Integer.valueOf(i4), zk8VarJ);
            }
            zk8VarJ.f = false;
            if (zk8VarJ.p() && eVar != null) {
                eVar.j();
            }
            i3++;
            iK = iK;
            f9aVar2 = f9aVar2;
        }
        f9a f9aVar5 = f9aVar2;
        int length3 = spannableStringBuilder.length();
        if (length3 >= i2) {
            if (ch8Var.B) {
                arrayList.add(new wf9(i2, length3, new ReactForegroundColorSpan(ch8Var.C)));
            }
            if (ch8Var.D) {
                arrayList.add(new wf9(i2, length3, new ReactBackgroundColorSpan(ch8Var.E)));
            }
            ReactAccessibilityDelegate$Role reactAccessibilityDelegate$Role = ch8Var.G;
            if (reactAccessibilityDelegate$Role == null ? ch8Var.F == ReactAccessibilityDelegate$AccessibilityRole.LINK : reactAccessibilityDelegate$Role == ReactAccessibilityDelegate$Role.LINK) {
                arrayList.add(new wf9(i2, length3, new gh8(ch8Var.a)));
            }
            float fB = f9aVar5.b();
            if (!Float.isNaN(fB) && (f9aVar == null || f9aVar.b() != fB)) {
                arrayList.add(new wf9(i2, length3, new ey1(fB)));
            }
            int iA = f9aVar5.a();
            if (f9aVar == null || f9aVar.a() != iA) {
                arrayList.add(new wf9(i2, length3, new ReactAbsoluteSizeSpan(iA)));
            }
            if (ch8Var.L != -1 || ch8Var.M != -1 || ch8Var.N != null) {
                int i5 = ch8Var.L;
                int i6 = ch8Var.M;
                String str = ch8Var.O;
                String str2 = ch8Var.N;
                qba qbaVar2 = ch8Var.d;
                yzb.f(qbaVar2);
                AssetManager assets = qbaVar2.getAssets();
                assets.getClass();
                arrayList.add(new wf9(i2, length3, new my1(i5, i6, str, str2, assets)));
            }
            if (ch8Var.W) {
                arrayList.add(new wf9(i2, length3, new ReactUnderlineSpan()));
            }
            if (ch8Var.X) {
                arrayList.add(new wf9(i2, length3, new ReactStrikethroughSpan()));
            }
            if ((ch8Var.S != 0.0f || ch8Var.T != 0.0f || ch8Var.U != 0.0f) && Color.alpha(ch8Var.V) != 0) {
                arrayList.add(new wf9(i2, length3, new yg9(ch8Var.V, ch8Var.S, ch8Var.T, ch8Var.U)));
            }
            float fC = f9aVar5.c();
            if (!Float.isNaN(fC) && (f9aVar == null || f9aVar.c() != fC)) {
                arrayList.add(new wf9(i2, length3, new fy1(fC)));
            }
            arrayList.add(new wf9(i2, length3, new fl8(ch8Var.a)));
        }
    }

    public static Rect h(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i4 = i2 - iArr2[0];
        int i5 = i3 - iArr2[1];
        return new Rect(i4, i5, view2.getWidth() + i4, view2.getHeight() + i5);
    }

    public static int i(int i2) {
        if (i2 == 20) {
            return 5;
        }
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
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
            case 17:
                return 3;
            case 13:
                return 4;
            default:
                return 0;
        }
    }

    public static final void j(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            l2c.i(jl5.e(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void k(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            l2c.i(jl5.e(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void l(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            l57.l(i4, jl5.m(i2, i3, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            zg0.p(jl5.e(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static s00 m(Handler handler) {
        return new s00(handler, 1);
    }

    public static final String n(String str) {
        str.getClass();
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }

    public static void o(View view, afb afbVar) {
        WeakHashMap weakHashMap = d7b.a;
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        cw5 cw5Var = new cw5();
        cw5Var.a = paddingStart;
        cw5Var.b = paddingTop;
        cw5Var.c = paddingEnd;
        cw5Var.d = paddingBottom;
        r6b.u(view, new ah6(23, afbVar, cw5Var));
        if (view.isAttachedToWindow()) {
            p6b.c(view);
        } else {
            view.addOnAttachStateChangeListener(new u7b(1));
        }
    }

    public static float p(int i2, Context context) {
        return TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public static ViewGroup q(View view) {
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static final ju4 s() {
        ju4 ju4Var = j;
        if (ju4Var != null) {
            return ju4Var;
        }
        iu4 iu4Var = new iu4("Filled.Star", 24.0f, 24.0f, 24.0f, 24.0f, kd1.f3479i, 5, false);
        EmptyList emptyList = a1b.a;
        rp9 rp9Var = new rp9(kd1.b);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new im7(12.0f, 17.27f));
        arrayList.add(new hm7(18.18f, 21.0f));
        arrayList.add(new pm7(-1.64f, -7.03f));
        arrayList.add(new hm7(22.0f, 9.24f));
        arrayList.add(new pm7(-7.19f, -0.61f));
        arrayList.add(new hm7(12.0f, 2.0f));
        arrayList.add(new hm7(9.19f, 8.63f));
        arrayList.add(new hm7(2.0f, 9.24f));
        arrayList.add(new pm7(5.46f, 4.73f));
        arrayList.add(new hm7(5.82f, 21.0f));
        arrayList.add(em7.c);
        iu4Var.b();
        ((hu4) yz0.e(1, iu4Var.f3327i)).j.add(new c1b("", arrayList, 0, rp9Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
        ju4 ju4VarA = iu4Var.a();
        j = ju4VarA;
        return ju4VarA;
    }

    public static void t(File file, InputStream inputStream) throws Throwable {
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i2 = inputStream.read(bArr);
                    if (i2 <= 0) {
                        gZIPOutputStream2.finish();
                        ki1.j(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i2);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    ki1.j(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void u(View view, boolean z) {
        otb otbVarH;
        if (z && (otbVarH = d7b.h(view)) != null) {
            otbVarH.a.R(8);
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) pq1.getSystemService(view.getContext(), InputMethodManager.class);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static int v(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return ce1.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static final boolean w(float[] fArr, float[] fArr2) {
        fArr.getClass();
        fArr2.getClass();
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
        if (f30 == 0.0f) {
            return false;
        }
        float f31 = 1.0f / f30;
        fArr2[0] = ((f9 * f27) + ((f7 * f29) - (f8 * f28))) * f31;
        fArr2[1] = ij6.b(f5, f27, (f4 * f28) + ((-f3) * f29), f31);
        fArr2[2] = ((f17 * f21) + ((f15 * f23) - (f16 * f22))) * f31;
        fArr2[3] = ij6.b(f13, f21, (f12 * f22) + ((-f11) * f23), f31);
        float f32 = -f6;
        fArr2[4] = ij6.b(f9, f25, (f8 * f26) + (f32 * f29), f31);
        fArr2[5] = ((f5 * f25) + ((f29 * f2) - (f4 * f26))) * f31;
        float f33 = -f14;
        fArr2[6] = ij6.b(f17, f19, (f16 * f20) + (f33 * f23), f31);
        fArr2[7] = ((f13 * f19) + ((f10 * f23) - (f12 * f20))) * f31;
        fArr2[8] = ((f9 * f24) + ((f6 * f28) - (f7 * f26))) * f31;
        fArr2[9] = ij6.b(f5, f24, (f26 * f3) + ((-f2) * f28), f31);
        fArr2[10] = ((f17 * f18) + ((f14 * f22) - (f15 * f20))) * f31;
        fArr2[11] = ij6.b(f13, f18, (f20 * f11) + ((-f10) * f22), f31);
        fArr2[12] = ij6.b(f8, f24, (f7 * f25) + (f32 * f27), f31);
        fArr2[13] = ((f4 * f24) + ((f2 * f27) - (f3 * f25))) * f31;
        fArr2[14] = ij6.b(f16, f18, (f15 * f19) + (f33 * f21), f31);
        fArr2[15] = ((f12 * f18) + ((f10 * f21) - (f11 * f19))) * f31;
        return true;
    }

    public static boolean x(String str) {
        if (str == null) {
            return false;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1780335505) {
            return str.equals("topPointerLeave");
        }
        if (iHashCode != -1065042973) {
            return iHashCode == 1343400710 && str.equals("topPointerOut");
        }
        return str.equals("topPointerUp");
    }

    public static boolean y(View view) {
        WeakHashMap weakHashMap = d7b.a;
        return view.getLayoutDirection() == 1;
    }

    public static final boolean z(View view, PointerEventHelper$EVENT pointerEventHelper$EVENT) {
        pointerEventHelper$EVENT.getClass();
        if (view == null) {
            return true;
        }
        switch (w18.$EnumSwitchMapping$0[pointerEventHelper$EVENT.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                Object tag = view.getTag(com.newleaf.app.android.victor.R.id.pointer_events);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                return (num == null || (num.intValue() & (1 << pointerEventHelper$EVENT.ordinal())) == 0) ? false : true;
        }
    }

    public abstract void r(th9 th9Var, float f2, float f3);
}
