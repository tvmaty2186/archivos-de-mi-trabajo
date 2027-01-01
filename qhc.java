package defpackage;

import android.R;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.platform.i;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.common.catalogmanager.b;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.gms.common.internal.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.m0;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.marketing.a;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.al1;
import defpackage.bm6;
import defpackage.ptb;
import defpackage.zk1;
import io.bidmachine.rendering.model.ScriptConfig$Type;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.Inflater;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.d;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class qhc {
    public static eac a;
    public static final ww1 b = new ww1(0.2f);
    public static final SerialDescriptor[] c = new SerialDescriptor[0];
    public static final byte[] d = new byte[1024];
    public static final int[] e = new int[1024];
    public static boolean f;
    public static boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static WeakReference f3968h;

    public qhc() {
        new ConcurrentHashMap();
    }

    public static final int A(pv3 pv3Var, int i2) {
        pv3Var.getClass();
        pv3 pv3Var2 = pv3.b;
        pv3Var2.getClass();
        boolean z = Intrinsics.c(pv3Var.a, pv3Var2.a) >= 0;
        boolean z2 = i2 == 1;
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    public static final int B(Context context) {
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorHighlight});
        typedArrayObtainStyledAttributes.getClass();
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public static Set C() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static ImmutableMap D(Collection collection) {
        m0 m0Var = new m0(collection.size());
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            m0Var.f(it.next(), Integer.valueOf(i2));
            i2++;
        }
        return m0Var.a(true);
    }

    public static final KClass E(KType kType) {
        KClassifier classifier = kType.getClassifier();
        if (classifier instanceof KClass) {
            return (KClass) classifier;
        }
        if (!(classifier instanceof KTypeParameter)) {
            ho3.g(classifier, "Only KClass supported as classifier, got ");
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + classifier + " from generic non-reified function. Such functionality cannot be supported because " + classifier + " is erased, either specify serializer explicitly or make calling function inline with reified " + classifier + '.');
    }

    public static String F(vm4 vm4Var) {
        vm4Var.getClass();
        aw0 aw0Var = ByteString.Companion;
        String str = vm4Var.f4393i;
        aw0Var.getClass();
        return aw0.c(str).md5().hex();
    }

    public static Object G(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    public static int H(int i2, int i3, int i4) {
        return (i2 & (~i4)) | (i3 & i4);
    }

    public static final qb8 I(Function0 function0) {
        function0.getClass();
        return new qb8(function0);
    }

    public static int J(int i2) {
        return (i2 + 1) * (i2 < 32 ? 4 : 2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    public static ArrayList K(gl7 gl7Var) {
        char c2;
        ArrayList arrayList;
        boolean z;
        Object ia8Var;
        gl7 gl7Var2 = gl7Var;
        ArrayList arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (gl7Var2.t() == 0) {
            char c3 = 7;
            gl7Var2.G(7);
            int iG = gl7Var2.g();
            boolean z2 = true;
            if (iG == 1684433976) {
                gl7 gl7Var3 = new gl7();
                Inflater inflater = new Inflater(true);
                try {
                    if (!jya.I(gl7Var2, gl7Var3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    gl7Var2 = gl7Var3;
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            } else if (iG == 1918990112) {
            }
            ArrayList arrayList3 = new ArrayList();
            int i2 = gl7Var2.b;
            int i3 = gl7Var2.c;
            while (i2 < i3) {
                int iG2 = gl7Var2.g() + i2;
                if (iG2 > i2 && iG2 <= i3) {
                    if (gl7Var2.g() == 1835365224) {
                        int iG3 = gl7Var2.g();
                        if (iG3 <= 10000) {
                            float[] fArr = new float[iG3];
                            for (int i4 = 0; i4 < iG3; i4++) {
                                fArr[i4] = Float.intBitsToFloat(gl7Var2.g());
                            }
                            int iG4 = gl7Var2.g();
                            if (iG4 <= 32000) {
                                double dLog = Math.log(2.0d);
                                c2 = c3;
                                ArrayList arrayList4 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iG3) * 2.0d) / dLog);
                                z = z2;
                                byte[] bArr = gl7Var2.a;
                                b31 b31Var = new b31(bArr, bArr.length, 2, (byte) 0);
                                b31Var.q(gl7Var2.b * 8);
                                float[] fArr2 = new float[iG4 * 5];
                                int i5 = 5;
                                int[] iArr = new int[5];
                                ArrayList arrayList5 = arrayList4;
                                int i6 = 0;
                                int i7 = 0;
                                while (true) {
                                    if (i6 >= iG4) {
                                        b31Var.q((b31Var.g() + 7) & (-8));
                                        int i8 = 32;
                                        int i9 = b31Var.i(32);
                                        ka8[] ka8VarArr = new ka8[i9];
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= i9) {
                                                ia8Var = new ia8(ka8VarArr);
                                                arrayList = arrayList5;
                                                break;
                                            }
                                            int i11 = b31Var.i(8);
                                            int i12 = b31Var.i(8);
                                            int i13 = b31Var.i(i8);
                                            if (i13 <= 128000) {
                                                b31 b31Var2 = b31Var;
                                                int iCeil2 = (int) Math.ceil(Math.log(((double) iG4) * 2.0d) / dLog);
                                                float[] fArr3 = new float[i13 * 3];
                                                float[] fArr4 = new float[i13 * 2];
                                                int i14 = 0;
                                                int i15 = 0;
                                                while (true) {
                                                    if (i14 < i13) {
                                                        int i16 = b31Var2.i(iCeil2);
                                                        int i17 = iCeil2;
                                                        int i18 = ((i16 >> 1) ^ (-(i16 & 1))) + i15;
                                                        if (i18 >= 0 && i18 < iG4) {
                                                            int i19 = i14 * 3;
                                                            int i20 = i18 * 5;
                                                            fArr3[i19] = fArr2[i20];
                                                            fArr3[i19 + 1] = fArr2[i20 + 1];
                                                            fArr3[i19 + 2] = fArr2[i20 + 2];
                                                            int i21 = i14 * 2;
                                                            fArr4[i21] = fArr2[i20 + 3];
                                                            fArr4[i21 + 1] = fArr2[i20 + 4];
                                                            i14++;
                                                            i15 = i18;
                                                            iCeil2 = i17;
                                                        }
                                                    } else {
                                                        ka8VarArr[i10] = new ka8(fArr3, i11, fArr4, i12, 0);
                                                        i10++;
                                                        b31Var = b31Var2;
                                                        i8 = 32;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        int i22 = 0;
                                        while (true) {
                                            if (i22 < i5) {
                                                int i23 = iArr[i22];
                                                int i24 = b31Var.i(iCeil);
                                                int i25 = ((i24 >> 1) ^ (-(i24 & 1))) + i23;
                                                if (i25 < iG3 && i25 >= 0) {
                                                    fArr2[i7] = fArr[i25];
                                                    iArr[i22] = i25;
                                                    i22++;
                                                    i7++;
                                                    i5 = 5;
                                                }
                                            } else {
                                                i6++;
                                                i5 = 5;
                                            }
                                        }
                                    }
                                    ia8Var = arrayList5;
                                    arrayList = arrayList5;
                                    break;
                                }
                            } else {
                                c2 = c3;
                                ArrayList arrayList6 = arrayList2;
                                arrayList = arrayList6;
                                z = z2;
                                ia8Var = arrayList6;
                            }
                        } else {
                            c2 = c3;
                            ArrayList arrayList7 = arrayList2;
                            arrayList = arrayList7;
                            z = z2;
                            ia8Var = arrayList7;
                        }
                        if (ia8Var == null) {
                            return arrayList;
                        }
                        arrayList3.add(ia8Var);
                    } else {
                        c2 = c3;
                        arrayList = arrayList2;
                        z = z2;
                    }
                    gl7Var2.F(iG2);
                    i2 = iG2;
                    c3 = c2;
                    z2 = z;
                    arrayList2 = arrayList;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }

    public static Metadata L(ei3 ei3Var, boolean z) {
        kd4 kd4Var = z ? null : qr4.f3988i;
        hl7 hl7Var = new hl7(10);
        Metadata metadataH0 = null;
        int i2 = 0;
        while (true) {
            try {
                ei3Var.peekFully(hl7Var.a, 0, 10);
                hl7Var.A(0);
                if (hl7Var.s() != 4801587) {
                    break;
                }
                hl7Var.B(3);
                int iP = hl7Var.p();
                int i3 = iP + 10;
                if (metadataH0 == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(hl7Var.a, 0, bArr, 0, 10);
                    ei3Var.peekFully(bArr, 10, iP);
                    metadataH0 = new qr4(kd4Var).h0(i3, bArr);
                } else {
                    ei3Var.advancePeekPosition(iP);
                }
                i2 += i3;
            } catch (EOFException unused) {
            }
        }
        ei3Var.resetPeekPosition();
        ei3Var.advancePeekPosition(i2);
        if (metadataH0 == null || metadataH0.length() == 0) {
            return null;
        }
        return metadataH0;
    }

    public static int M(in8 in8Var) throws IOException {
        try {
            bt0 bt0Var = in8Var.b;
            in8Var.require(1L);
            long j = 0;
            while (true) {
                long j2 = j + 1;
                if (!in8Var.request(j2)) {
                    break;
                }
                byte bR = bt0Var.r(j);
                if ((bR >= 48 && bR <= 57) || (j == 0 && bR == 45)) {
                    j = j2;
                }
                if (j != 0) {
                    break;
                }
                String string = Integer.toString(bR, CharsKt.checkRadix(CharsKt.checkRadix(16)));
                string.getClass();
                throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
            }
            long decimalLong = bt0Var.readDecimalLong();
            String utf8LineStrict = in8Var.readUtf8LineStrict(Long.MAX_VALUE);
            if (decimalLong >= 0 && decimalLong <= 2147483647L && utf8LineStrict.length() <= 0) {
                return (int) decimalLong;
            }
            throw new IOException("expected an int but was \"" + decimalLong + utf8LineStrict + '\"');
        } catch (NumberFormatException e2) {
            ho3.h(e2.getMessage());
            return 0;
        }
    }

    public static j72 N(hl7 hl7Var) {
        hl7Var.B(1);
        int iS = hl7Var.s();
        long j = ((long) hl7Var.b) + ((long) iS);
        int i2 = iS / 18;
        long[] jArrCopyOf = new long[i2];
        long[] jArrCopyOf2 = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            long jK = hl7Var.k();
            if (jK == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                break;
            }
            jArrCopyOf[i3] = jK;
            jArrCopyOf2[i3] = hl7Var.k();
            hl7Var.B(2);
        }
        hl7Var.B((int) (j - ((long) hl7Var.b)));
        return new j72(15, jArrCopyOf, jArrCopyOf2);
    }

    public static int O(Object obj, Object obj2, int i2, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iW = l8c.w(obj);
        int i3 = iW & i2;
        int iW2 = W(i3, obj3);
        if (iW2 == 0) {
            return -1;
        }
        int i4 = ~i2;
        int i5 = iW & i4;
        int i6 = -1;
        while (true) {
            int i7 = iW2 - 1;
            int i8 = iArr[i7];
            if ((i8 & i4) == i5 && hya.y(obj, objArr[i7]) && (objArr2 == null || hya.y(obj2, objArr2[i7]))) {
                int i9 = i8 & i2;
                if (i6 == -1) {
                    X(i3, i9, obj3);
                    return i7;
                }
                iArr[i6] = H(iArr[i6], i9, i2);
                return i7;
            }
            int i10 = i8 & i2;
            if (i10 == 0) {
                return -1;
            }
            i6 = i7;
            iW2 = i10;
        }
    }

    public static boolean P(Object obj, Map map) {
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static Object Q(Object obj, Map map) {
        map.getClass();
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static final int R(ArrayList arrayList, int i2, int i3) {
        int size = arrayList.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            int i6 = ((ek) arrayList.get(i5)).a;
            if (i6 < 0) {
                i6 += i3;
            }
            int iC = Intrinsics.c(i6, i2);
            if (iC < 0) {
                i4 = i5 + 1;
            } else {
                if (iC <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static final void S(KClass kClass) {
        String simpleName = kClass.getSimpleName();
        if (simpleName == null) {
            simpleName = "<local class name not available>";
        }
        throw new SerializationException(yz0.h("Serializer for class '", simpleName, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    public static void T(ImageView imageView, ColorStateList colorStateList) {
        nu4.c(imageView, colorStateList);
    }

    public static void U(ImageView imageView, PorterDuff.Mode mode) {
        nu4.d(imageView, mode);
    }

    public static void V(ds5 ds5Var, w wVar, String str, String str2, CatalogOpenType catalogOpenType) {
        ds5Var.getClass();
        wVar.getClass();
        str.getClass();
        b bVarE = d11.e(str);
        ArrayList arrayList = bVarE.e;
        if (!arrayList.contains(ds5Var)) {
            arrayList.add(ds5Var);
            ds5Var.getLifecycle().a(bVarE);
        }
        rv.S(bVarE.c, "NovelCatalogManagerImpl addObserver mLifecycles size=" + arrayList.size());
        NovelCatalogDialog novelCatalogDialog = new NovelCatalogDialog();
        Bundle bundleC = yz0.c("book_id", str, "chapter_id", str2);
        bundleC.putInt("entry_type", catalogOpenType != null ? catalogOpenType.getValue() : CatalogOpenType.DETAIL.getValue());
        novelCatalogDialog.setArguments(bundleC);
        novelCatalogDialog.show(wVar, "NovelCatalogDialog");
    }

    public static int W(int i2, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i2] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i2] & 65535 : ((int[]) obj)[i2];
    }

    public static void X(int i2, int i3, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i2] = (byte) i3;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i2] = (short) i3;
        } else {
            ((int[]) obj)[i2] = i3;
        }
    }

    public static int Y(int i2) {
        return Math.max(4, l8c.c(i2 + 1, 1.0d));
    }

    public static String Z(Map map) {
        int size = map.size();
        rv.k(size, TJAdUnitConstants.String.SIZE);
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public static final boolean a(int i2, int[] iArr) {
        return (iArr[(i2 * 5) + 1] & 67108864) != 0;
    }

    public static void a0() {
        WeakReference weakReference;
        dq2 dq2Var;
        if (f || !g || (weakReference = f3968h) == null || (dq2Var = (dq2) weakReference.get()) == null) {
            return;
        }
        FragmentActivity activity = dq2Var.a.getActivity();
        if ((activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null) == null || a.h() == null) {
            return;
        }
        f = true;
        v(dq2Var, true);
    }

    public static final int b(int i2, int[] iArr) {
        return iArr[(i2 * 5) + 4];
    }

    public static final List c(List list, ScriptConfig$Type... scriptConfig$TypeArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (oz.u(scriptConfig$TypeArr, ((a79) obj).c)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.i0(arrayList, new hr(new c79(0), 6));
    }

    public static final boolean d(int i2, int[] iArr) {
        return (iArr[(i2 * 5) + 1] & 268435456) != 0;
    }

    public static Set d0(zh4 zh4Var) {
        int size = zh4Var.size();
        TreeSet treeSet = null;
        for (int i2 = 0; i2 < size; i2++) {
            if ("Vary".equalsIgnoreCase(zh4Var.e(i2))) {
                String strL = zh4Var.l(i2);
                if (treeSet == null) {
                    d.r(py9.a);
                    treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                }
                Iterator it = StringsKt.d0(strL, new char[]{','}, 6).iterator();
                while (it.hasNext()) {
                    treeSet.add(StringsKt.x0((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? EmptySet.INSTANCE : treeSet;
    }

    public static final boolean e(int i2, int[] iArr) {
        return (iArr[(i2 * 5) + 1] & 536870912) != 0;
    }

    public static String e0(String str, String[] strArr, String[] strArr2) {
        Preconditions.checkNotNull(strArr);
        Preconditions.checkNotNull(strArr2);
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            String str2 = strArr[i2];
            if ((str == null && str2 == null) ? true : str == null ? false : str.equals(str2)) {
                return strArr2[i2];
            }
        }
        return null;
    }

    public static final boolean f(int i2, int[] iArr) {
        return (iArr[(i2 * 5) + 1] & 1073741824) != 0;
    }

    public static synchronized ohc f0(Context context, Intent intent) {
        try {
            if (a == null) {
                eac eacVar = new eac(context.getApplicationContext(), intent);
                eacVar.d = new x9c(eacVar);
                eacVar.b.e.add(eacVar);
                a = eacVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static final int g(ArrayList arrayList, int i2, int i3) {
        int iR = R(arrayList, i2, i3);
        return iR >= 0 ? iR : -(iR + 1);
    }

    public static final int h(int i2, int[] iArr) {
        return iArr[(i2 * 5) + 1] & 67108863;
    }

    public static final int i(int i2, int[] iArr) {
        return iArr[(i2 * 5) + 2];
    }

    public static final int j(int i2, int[] iArr) {
        int i3 = i2 * 5;
        int i4 = iArr[i3 + 4];
        int i5 = 1;
        switch (iArr[i3 + 1] >> 28) {
            case 0:
                i5 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i5 = 2;
                break;
            default:
                i5 = 3;
                break;
        }
        return i5 + i4;
    }

    public static final void k(int i2, int i3, int[] iArr) {
        iw6.U(i3 >= 0);
        iArr[(i2 * 5) + 3] = i3;
    }

    public static final void l(int i2, int i3, int[] iArr) {
        iw6.U(i3 >= 0 && i3 < 67108863);
        int i4 = (i2 * 5) + 1;
        iArr[i4] = i3 | (iArr[i4] & (-67108864));
    }

    public static final Set m(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor instanceof vx0) {
            return ((vx0) serialDescriptor).a();
        }
        HashSet hashSet = new HashSet(serialDescriptor.e());
        int iE = serialDescriptor.e();
        for (int i2 = 0; i2 < iE; i2++) {
            hashSet.add(serialDescriptor.f(i2));
        }
        return hashSet;
    }

    public static int n(int i2) {
        if (i2 < 3) {
            rv.k(i2, "expectedSize");
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) Math.ceil(((double) i2) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static void o(Activity activity) {
        if (activity == null) {
            return;
        }
        View rootView = activity.getWindow().getDecorView().getRootView();
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) rootView.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(rootView.getWindowToken(), 2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final SerialDescriptor[] p(List list) {
        SerialDescriptor[] serialDescriptorArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? c : serialDescriptorArr;
    }

    public static kr8 q(com.bumptech.glide.a aVar, List list, kd7 kd7Var) {
        iw8 av0Var;
        iw8 xm0Var;
        Class cls;
        mn0 mn0Var = aVar.a;
        a36 a36Var = aVar.d;
        h94 h94Var = aVar.c;
        Context applicationContext = h94Var.getApplicationContext();
        ab6 ab6Var = h94Var.f2923h;
        kr8 kr8Var = new kr8();
        s82 s82Var = new s82();
        wt9 wt9Var = kr8Var.g;
        synchronized (wt9Var) {
            ((ArrayList) wt9Var.b).add(s82Var);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            ke3 ke3Var = new ke3();
            wt9 wt9Var2 = kr8Var.g;
            synchronized (wt9Var2) {
                ((ArrayList) wt9Var2.b).add(ke3Var);
            }
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = kr8Var.e();
        dv0 dv0Var = new dv0(applicationContext, arrayListE, mn0Var, a36Var);
        iw8 bVar = new com.bumptech.glide.load.resource.bitmap.b(mn0Var, new s57(17));
        wz2 wz2Var = new wz2(kr8Var.e(), resources.getDisplayMetrics(), mn0Var, a36Var);
        if (i2 < 28 || !((Map) ab6Var.b).containsKey(c94.class)) {
            av0Var = new av0(wz2Var, 0);
            xm0Var = new xm0(2, wz2Var, a36Var);
        } else {
            xm0Var = new bv0(1);
            av0Var = new bv0(0);
        }
        if (i2 >= 28) {
            kr8Var.d("Animation", InputStream.class, Drawable.class, new pn(new qn(arrayListE, a36Var), 1));
            kr8Var.d("Animation", ByteBuffer.class, Drawable.class, new pn(new qn(arrayListE, a36Var), 0));
        }
        iw8 kw8Var = new kw8(applicationContext);
        rl6 pw8Var = new pw8(resources, 2);
        rl6 pw8Var2 = new pw8(resources, 3);
        rl6 pw8Var3 = new pw8(resources, 1);
        rl6 pw8Var4 = new pw8(resources, 0);
        mw8 ym0Var = new ym0(a36Var);
        ww8 m10Var = new m10(2);
        ww8 k05Var = new k05(11);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        kr8Var.a(ByteBuffer.class, new k53(5));
        kr8Var.a(InputStream.class, new si5(a36Var, 21));
        kr8Var.d("Bitmap", ByteBuffer.class, Bitmap.class, av0Var);
        kr8Var.d("Bitmap", InputStream.class, Bitmap.class, xm0Var);
        String str = Build.FINGERPRINT;
        if ("robolectric".equals(str)) {
            cls = ParcelFileDescriptor.class;
        } else {
            cls = ParcelFileDescriptor.class;
            kr8Var.d("Bitmap", cls, Bitmap.class, new av0(wz2Var, 1));
        }
        kr8Var.d("Bitmap", cls, Bitmap.class, bVar);
        kr8Var.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.b(mn0Var, new ql4(17)));
        rl6 rl6Var = yra.b;
        kr8Var.c(Bitmap.class, Bitmap.class, rl6Var);
        kr8Var.d("Bitmap", Bitmap.class, Bitmap.class, new gl3(1));
        kr8Var.b(Bitmap.class, ym0Var);
        kr8Var.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new xm0(resources, av0Var));
        kr8Var.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new xm0(resources, xm0Var));
        kr8Var.d("BitmapDrawable", cls, BitmapDrawable.class, new xm0(resources, bVar));
        kr8Var.b(BitmapDrawable.class, new pz(mn0Var, ym0Var));
        kr8Var.d("Animation", InputStream.class, q84.class, new cy9(arrayListE, dv0Var, a36Var));
        kr8Var.d("Animation", ByteBuffer.class, q84.class, dv0Var);
        kr8Var.b(q84.class, new yy5(11));
        kr8Var.c(au9.class, au9.class, rl6Var);
        kr8Var.d("Bitmap", au9.class, Bitmap.class, new av0(mn0Var, 2));
        kr8Var.d("legacy_append", Uri.class, Drawable.class, kw8Var);
        kr8Var.d("legacy_append", Uri.class, Bitmap.class, new xm0(1, kw8Var, mn0Var));
        kr8Var.h(new ev0(0));
        kr8Var.c(File.class, ByteBuffer.class, new yra(3));
        int i3 = 10;
        kr8Var.c(File.class, InputStream.class, new ul3(new ol4(i3)));
        kr8Var.d("legacy_append", File.class, File.class, new gl3(0));
        kr8Var.c(File.class, cls, new ul3(new nl4(i3)));
        kr8Var.c(File.class, File.class, rl6Var);
        kr8Var.h(new ry4(a36Var));
        if (!"robolectric".equals(str)) {
            kr8Var.h(new ev0(2));
        }
        Class cls2 = Integer.TYPE;
        kr8Var.c(cls2, InputStream.class, pw8Var);
        kr8Var.c(cls2, cls, pw8Var3);
        kr8Var.c(Integer.class, InputStream.class, pw8Var);
        kr8Var.c(Integer.class, cls, pw8Var3);
        kr8Var.c(Integer.class, Uri.class, pw8Var2);
        kr8Var.c(cls2, AssetFileDescriptor.class, pw8Var4);
        kr8Var.c(Integer.class, AssetFileDescriptor.class, pw8Var4);
        kr8Var.c(cls2, Uri.class, pw8Var2);
        kr8Var.c(String.class, InputStream.class, new pd7(1));
        kr8Var.c(Uri.class, InputStream.class, new pd7(1));
        kr8Var.c(String.class, InputStream.class, new yra(6));
        kr8Var.c(String.class, cls, new yra(5));
        kr8Var.c(String.class, AssetFileDescriptor.class, new yra(4));
        int i4 = 1;
        kr8Var.c(Uri.class, InputStream.class, new e00(applicationContext.getAssets(), i4));
        kr8Var.c(Uri.class, AssetFileDescriptor.class, new e00(applicationContext.getAssets(), 0));
        kr8Var.c(Uri.class, InputStream.class, new zf6(applicationContext, i4));
        kr8Var.c(Uri.class, InputStream.class, new zf6(applicationContext, 2));
        if (i2 >= 29) {
            kr8Var.c(Uri.class, InputStream.class, new td8(applicationContext, InputStream.class));
            kr8Var.c(Uri.class, cls, new td8(applicationContext, cls));
        }
        kr8Var.c(Uri.class, InputStream.class, new owa(contentResolver, 2));
        kr8Var.c(Uri.class, cls, new owa(contentResolver, 1));
        kr8Var.c(Uri.class, AssetFileDescriptor.class, new owa(contentResolver, 0));
        kr8Var.c(Uri.class, InputStream.class, new yra(8));
        kr8Var.c(URL.class, InputStream.class, new yra(7));
        kr8Var.c(Uri.class, File.class, new zf6(applicationContext, 0));
        int i5 = 2;
        kr8Var.c(r94.class, InputStream.class, new pd7(2));
        kr8Var.c(byte[].class, ByteBuffer.class, new yra(1));
        kr8Var.c(byte[].class, InputStream.class, new yra(i5));
        kr8Var.c(Uri.class, Uri.class, rl6Var);
        kr8Var.c(Drawable.class, Drawable.class, rl6Var);
        kr8Var.d("legacy_append", Drawable.class, Drawable.class, new gl3(i5));
        kr8Var.i(Bitmap.class, BitmapDrawable.class, new opb(resources, 10));
        kr8Var.i(Bitmap.class, byte[].class, m10Var);
        kr8Var.i(Drawable.class, byte[].class, new mna(mn0Var, 28, m10Var, k05Var));
        kr8Var.i(q84.class, byte[].class, k05Var);
        iw8 bVar2 = new com.bumptech.glide.load.resource.bitmap.b(mn0Var, new p57(17));
        kr8Var.d("legacy_append", ByteBuffer.class, Bitmap.class, bVar2);
        kr8Var.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new xm0(resources, bVar2));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
            try {
                okHttpGlideModule.a(applicationContext, aVar, kr8Var);
            } catch (AbstractMethodError e2) {
                l2c.q("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(okHttpGlideModule.getClass().getName()), e2);
                return null;
            }
        }
        if (kd7Var != null) {
            kd7Var.z(applicationContext, aVar, kr8Var);
        }
        return kr8Var;
    }

    public static Object u(int i2) {
        if (i2 < 2 || i2 > 1073741824 || Integer.highestOneBit(i2) != i2) {
            zg0.p(dv9.h("must be power of 2 between 2^1 and 2^30: ", i2));
            return null;
        }
        if (i2 <= 256) {
            return new byte[i2];
        }
        return i2 <= 65536 ? new short[i2] : new int[i2];
    }

    public static void v(dq2 dq2Var, boolean z) {
        FragmentActivity activity = dq2Var.a.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null) {
            return;
        }
        DiscoverFirstChannelFragment discoverFirstChannelFragment = dq2Var.a;
        a86.c(new uka(appCompatActivity, 101, discoverFirstChannelFragment, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.DISCOVER}, z, false, null, null, null, (ReportBean) discoverFirstChannelFragment.r.getValue(), null, null, k.k.q(), null, null, new nd4(dq2Var, 1), new ya(dq2Var, 12), null, 318368), new b73(17));
    }

    public static final bm6 w(bm6 bm6Var) {
        bm6Var.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$displayCutoutPadding$$inlined$windowInsetsPadding$1
            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(359872873);
                WeakHashMap weakHashMap = ptb.v;
                ptb ptbVarC = p.c(dVar);
                dVar.O(1157296644);
                boolean zE = dVar.e(ptbVarC);
                Object objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new g(ptbVarC.b);
                    dVar.V(objF);
                }
                dVar.p(false);
                g gVar = (g) objF;
                dVar.p(false);
                return gVar;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }

    public static String x(y9a y9aVar) {
        StringBuilder sb = new StringBuilder(y9aVar.size());
        for (int i2 = 0; i2 < y9aVar.size(); i2++) {
            byte bS = y9aVar.S(i2);
            if (bS == 34) {
                sb.append("\\\"");
            } else if (bS == 39) {
                sb.append("\\'");
            } else if (bS != 92) {
                switch (bS) {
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
                        if (bS < 32 || bS > 126) {
                            sb.append('\\');
                            sb.append((char) (((bS >>> 6) & 3) + 48));
                            sb.append((char) (((bS >>> 3) & 7) + 48));
                            sb.append((char) ((bS & 7) + 48));
                        } else {
                            sb.append((char) bS);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static qv3 y(qv3[] qv3VarArr, int i2) {
        int i3 = (i2 & 1) == 0 ? 400 : Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
        boolean z = (i2 & 2) != 0;
        qv3 qv3Var = null;
        int i4 = Integer.MAX_VALUE;
        for (qv3 qv3Var2 : qv3VarArr) {
            int iAbs = (Math.abs(qv3Var2.c - i3) * 2) + (qv3Var2.d == z ? 0 : 1);
            if (qv3Var == null || i4 > iAbs) {
                qv3Var = qv3Var2;
                i4 = iAbs;
            }
        }
        return qv3Var;
    }

    public static View z(int i2, View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewFindViewById = viewGroup.getChildAt(i3).findViewById(i2);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public abstract void b0(int i2);

    public abstract void c0(ArrayList arrayList);

    public abstract Typeface r(Context context, iv3 iv3Var, Resources resources, int i2);

    public abstract Typeface s(Context context, qv3[] qv3VarArr, int i2);

    public Typeface t(Context context, Resources resources, int i2, String str, int i3) {
        File fileH = hya.H(context);
        if (fileH == null) {
            return null;
        }
        try {
            if (hya.v(fileH, resources, i2)) {
                return Typeface.createFromFile(fileH.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileH.delete();
        }
    }
}
