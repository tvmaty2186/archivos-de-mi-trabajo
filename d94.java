package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.d;
import androidx.fragment.app.FragmentContainerView;
import com.applovin.shadow.okio.Utf8;
import com.facebook.FacebookException;
import com.facebook.g0;
import com.facebook.internal.g1;
import com.facebook.internal.u0;
import com.facebook.internal.v0;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.share.model.CameraEffectTextures;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.collections.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.CharArrayBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d94 implements hwb {
    public static final byte[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
    public static final float[] b = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static final ii9 c = new ii9(1);
    public static final ds8 d = new ds8(16);
    public static final ii9 e = new ii9(0);
    public static DisplayMetrics f;
    public static DisplayMetrics g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Float f2603h;

    public static void A(int i2, String str, String str2, String str3, String str4) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", "chap_play_scene");
        linkedHashMap.put("_page_name", "player");
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_story_id", str2);
        yz0.t(linkedHashMap, "_chap_id", str3, i2, "_chap_order_id");
        linkedHashMap.put("t_book_id", str4);
        lt8.a.I("m_custom_event", "replay_tips_popup", linkedHashMap);
    }

    public static boolean B(View view, l4 l4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
        if (!accessibilityNodeInfo.isVisibleToUser()) {
            return false;
        }
        if (l4Var.k() || accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isLongClickable() || accessibilityNodeInfo.isFocusable()) {
            return true;
        }
        List listD = l4Var.d();
        listD.getClass();
        List<f4> list = listD;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (f4 f4Var : list) {
            if (Intrinsics.b(f4Var, f4.g) || Intrinsics.b(f4Var, f4.f2737h) || Intrinsics.b(f4Var, f4.e)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean C(int i2, int i3, dw8 dw8Var) {
        if (dw8Var == null) {
            return ((float) ((int) (((float) i2) * 1.3333334f))) >= 2048.0f && ((int) (((float) i3) * 1.3333334f)) >= 2048;
        }
        return ((int) (((float) i2) * 1.3333334f)) >= dw8Var.a && ((int) (((float) i3) * 1.3333334f)) >= dw8Var.b;
    }

    public static final boolean D(o83 o83Var, dw8 dw8Var) {
        if (o83Var == null) {
            return false;
        }
        o83Var.s();
        int i2 = o83Var.c;
        if (i2 == 90 || i2 == 270) {
            o83Var.s();
            int i3 = o83Var.f;
            o83Var.s();
            return C(i3, o83Var.e, dw8Var);
        }
        o83Var.s();
        int i4 = o83Var.e;
        o83Var.s();
        return C(i4, o83Var.f, dw8Var);
    }

    public static boolean E(View view, l4 l4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
        WeakHashMap weakHashMap = d7b.a;
        int importantForAccessibility = view.getImportantForAccessibility();
        if (importantForAccessibility != 4 && (importantForAccessibility != 2 || accessibilityNodeInfo.getChildCount() > 0)) {
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if ((collectionInfo != null ? new j4(collectionInfo) : null) == null) {
                CharSequence charSequenceJ = l4Var.j();
                if (charSequenceJ != null && charSequenceJ.length() != 0) {
                    return true;
                }
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                if (contentDescription != null && contentDescription.length() != 0) {
                    return true;
                }
                CharSequence charSequenceH = l4Var.h();
                if (charSequenceH != null && charSequenceH.length() != 0) {
                    return true;
                }
            }
            CharSequence charSequenceI = l4Var.i();
            if ((charSequenceI != null && charSequenceI.length() != 0) || accessibilityNodeInfo.isCheckable()) {
                return true;
            }
            AccessibilityNodeInfo.RangeInfo rangeInfo = accessibilityNodeInfo.getRangeInfo();
            ab6 ab6Var = rangeInfo != null ? new ab6(rangeInfo, 3) : null;
            if (ab6Var != null) {
                AccessibilityNodeInfo.RangeInfo rangeInfo2 = (AccessibilityNodeInfo.RangeInfo) ab6Var.b;
                float max = rangeInfo2.getMax();
                float min = rangeInfo2.getMin();
                float current = rangeInfo2.getCurrent();
                if (max - min > 0.0f && current >= min && current <= max) {
                    return true;
                }
            }
            if (accessibilityNodeInfo.isCheckable()) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt != null) {
                        l4 l4VarM = l4.m();
                        AccessibilityNodeInfo accessibilityNodeInfo2 = l4VarM.a;
                        WeakHashMap weakHashMap2 = d7b.a;
                        childAt.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo2);
                        if (accessibilityNodeInfo2.isVisibleToUser() && !B(childAt, l4VarM) && E(childAt, l4VarM)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean F(int i2) {
        return i2 >= 200 && i2 < 300;
    }

    public static boolean G(double d2) {
        return !Double.isNaN(d2) && Math.abs(d2) < 1.0E-5d;
    }

    public static final void H(double[] dArr, double[] dArr2, double[] dArr3) {
        dArr.getClass();
        dArr2.getClass();
        double d2 = dArr2[0];
        double d3 = dArr2[1];
        double d4 = dArr2[2];
        double d5 = dArr2[3];
        double d6 = dArr2[4];
        double d7 = dArr2[5];
        double d8 = dArr2[6];
        double d9 = dArr2[7];
        double d10 = dArr2[8];
        double d11 = dArr2[9];
        double d12 = dArr2[10];
        double d13 = dArr2[11];
        double d14 = dArr2[12];
        double d15 = dArr2[13];
        double d16 = dArr2[14];
        double d17 = dArr2[15];
        double d18 = dArr3[0];
        double d19 = dArr3[1];
        double d20 = dArr3[2];
        double d21 = dArr3[3];
        dArr[0] = (d21 * d14) + (d20 * d10) + (d19 * d6) + (d18 * d2);
        dArr[1] = (d21 * d15) + (d20 * d11) + (d19 * d7) + (d18 * d3);
        dArr[2] = (d21 * d16) + (d20 * d12) + (d19 * d8) + (d18 * d4);
        double d22 = d20 * d13;
        double d23 = d21 * d17;
        dArr[3] = d23 + d22 + (d19 * d9) + (d18 * d5);
        double d24 = dArr3[4];
        double d25 = dArr3[5];
        double d26 = dArr3[6];
        double d27 = dArr3[7];
        dArr[4] = (d27 * d14) + (d26 * d10) + (d25 * d6) + (d24 * d2);
        dArr[5] = (d27 * d15) + (d26 * d11) + (d25 * d7) + (d24 * d3);
        dArr[6] = (d27 * d16) + (d26 * d12) + (d25 * d8) + (d24 * d4);
        double d28 = d26 * d13;
        double d29 = d27 * d17;
        dArr[7] = d29 + d28 + (d25 * d9) + (d24 * d5);
        double d30 = dArr3[8];
        double d31 = dArr3[9];
        double d32 = dArr3[10];
        double d33 = dArr3[11];
        dArr[8] = (d33 * d14) + (d32 * d10) + (d31 * d6) + (d30 * d2);
        dArr[9] = (d33 * d15) + (d32 * d11) + (d31 * d7) + (d30 * d3);
        dArr[10] = (d33 * d16) + (d32 * d12) + (d31 * d8) + (d30 * d4);
        double d34 = d32 * d13;
        double d35 = d33 * d17;
        dArr[11] = d35 + d34 + (d31 * d9) + (d30 * d5);
        double d36 = dArr3[12];
        double d37 = dArr3[13];
        double d38 = dArr3[14];
        double d39 = dArr3[15];
        double d40 = d10 * d38;
        double d41 = d14 * d39;
        dArr[12] = d41 + d40 + (d6 * d37) + (d2 * d36);
        double d42 = d11 * d38;
        double d43 = d15 * d39;
        dArr[13] = d43 + d42 + (d7 * d37) + (d3 * d36);
        double d44 = d12 * d38;
        double d45 = d16 * d39;
        dArr[14] = d45 + d44 + (d8 * d37) + (d4 * d36);
        double d46 = d38 * d13;
        double d47 = d39 * d17;
        dArr[15] = d47 + d46 + (d37 * d9) + (d36 * d5);
    }

    public static WindowInsets I(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, FragmentContainerView fragmentContainerView, WindowInsets windowInsets) {
        onApplyWindowInsetsListener.getClass();
        WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(fragmentContainerView, windowInsets);
        windowInsetsOnApplyWindowInsets.getClass();
        return windowInsetsOnApplyWindowInsets;
    }

    public static void J(Map map, ObjectInputStream objectInputStream, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            map.put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static void K(mq6 mq6Var, ObjectInputStream objectInputStream, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            Collection collection = mq6Var.get(objectInputStream.readObject());
            int i4 = objectInputStream.readInt();
            for (int i5 = 0; i5 < i4; i5++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    public static void L(z1 z1Var, ObjectInputStream objectInputStream, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            z1Var.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    public static final void M(double[] dArr) {
        dArr.getClass();
        dArr[14] = 0.0d;
        dArr[13] = 0.0d;
        dArr[12] = 0.0d;
        dArr[11] = 0.0d;
        dArr[9] = 0.0d;
        dArr[8] = 0.0d;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[4] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[15] = 1.0d;
        dArr[10] = 1.0d;
        dArr[5] = 1.0d;
        dArr[0] = 1.0d;
    }

    public static final void N(View view, ComponentActivity componentActivity) {
        view.getClass();
        view.setTag(R.id.report_drawn, componentActivity);
    }

    public static final void O(al1 al1Var, Object obj, Function2 function2) {
        if (((d) al1Var).O || !Intrinsics.b(((d) al1Var).F(), obj)) {
            d dVar = (d) al1Var;
            dVar.V(obj);
            int i2 = 1;
            if (dVar.O) {
                zg7 zg7Var = dVar.N.f3586i;
                wg7 wg7Var = wg7.c;
                int i3 = wg7Var.b;
                zg7Var.i0(wg7Var);
                f94.L(zg7Var, 0, obj);
                function2.getClass();
                xla.e(2, function2);
                f94.L(zg7Var, 1, function2);
                int i4 = zg7Var.o;
                int i5 = wg7Var.a;
                if (i4 == zg7.b0(zg7Var, i5) && zg7Var.p == zg7.b0(zg7Var, i3)) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                int i7 = 0;
                while (i7 < i5) {
                    int i8 = i2;
                    if (((i2 << i7) & zg7Var.o) != 0) {
                        if (i6 > 0) {
                            sb.append(", ");
                        }
                        sb.append(wg7Var.b(i7));
                        i6++;
                    }
                    i7++;
                    i2 = i8;
                }
                int i9 = i2;
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                int i10 = 0;
                for (int i11 = 0; i11 < i3; i11++) {
                    if (((i9 << i11) & zg7Var.p) != 0) {
                        if (i6 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(wg7Var.c(i11));
                        i10++;
                    }
                }
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(wg7Var);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i6);
                sb3.append(" int arguments (");
                yz0.l(i10, string, ") and ", " object arguments (", sb3);
                yz0.s(sb3, string2, ").");
                throw null;
            }
            bl1 bl1Var = dVar.L;
            bl1Var.b();
            zg7 zg7Var2 = bl1Var.b.f403i;
            wg7 wg7Var2 = wg7.c;
            int i12 = wg7Var2.b;
            zg7Var2.i0(wg7Var2);
            f94.L(zg7Var2, 0, obj);
            function2.getClass();
            xla.e(2, function2);
            f94.L(zg7Var2, 1, function2);
            int i13 = zg7Var2.o;
            int i14 = wg7Var2.a;
            if (i13 == zg7.b0(zg7Var2, i14) && zg7Var2.p == zg7.b0(zg7Var2, i12)) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                if ((zg7Var2.o & (1 << i16)) != 0) {
                    if (i15 > 0) {
                        sb4.append(", ");
                    }
                    sb4.append(wg7Var2.b(i16));
                    i15++;
                }
            }
            String string3 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            int i17 = 0;
            int i18 = 0;
            while (i18 < i12) {
                int i19 = i12;
                if ((zg7Var2.p & (1 << i18)) != 0) {
                    if (i15 > 0) {
                        sb5.append(", ");
                    }
                    sb5.append(wg7Var2.c(i18));
                    i17++;
                }
                i18++;
                i12 = i19;
            }
            String string4 = sb5.toString();
            StringBuilder sb6 = new StringBuilder("Error while pushing ");
            sb6.append(wg7Var2);
            sb6.append(". Not all arguments were provided. Missing ");
            sb6.append(i15);
            sb6.append(" int arguments (");
            yz0.l(i17, string3, ") and ", " object arguments (", sb6);
            yz0.s(sb6, string4, ").");
            throw null;
        }
    }

    public static void P(l4 l4Var, ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRole, Context context) {
        context.getClass();
        ReactAccessibilityDelegate$AccessibilityRole.Companion.getClass();
        l4Var.q(wg8.d(reactAccessibilityDelegate$AccessibilityRole));
        switch (xg8.$EnumSwitchMapping$0[reactAccessibilityDelegate$AccessibilityRole.ordinal()]) {
            case 1:
                l4Var.y(context.getString(R.string.link_description));
                break;
            case 2:
                l4Var.y(context.getString(R.string.image_description));
                break;
            case 3:
                l4Var.y(context.getString(R.string.imagebutton_description));
                l4Var.r(true);
                break;
            case 4:
                l4Var.r(true);
                break;
            case 5:
                l4Var.r(true);
                l4Var.p(true);
                break;
            case 6:
                l4Var.y(context.getString(R.string.summary_description));
                break;
            case 7:
                l4Var.v(true);
                break;
            case 8:
                l4Var.y(context.getString(R.string.alert_description));
                break;
            case 9:
                l4Var.y(context.getString(R.string.combobox_description));
                break;
            case 10:
                l4Var.y(context.getString(R.string.menu_description));
                break;
            case 11:
                l4Var.y(context.getString(R.string.menubar_description));
                break;
            case 12:
                l4Var.y(context.getString(R.string.menuitem_description));
                break;
            case 13:
                l4Var.y(context.getString(R.string.progressbar_description));
                break;
            case 14:
                l4Var.y(context.getString(R.string.radiogroup_description));
                break;
            case 15:
                l4Var.y(context.getString(R.string.scrollbar_description));
                break;
            case 16:
                l4Var.y(context.getString(R.string.spinbutton_description));
                break;
            case 17:
                l4Var.y(context.getString(R.string.rn_tab_description));
                break;
            case 18:
                l4Var.y(context.getString(R.string.tablist_description));
                break;
            case 19:
                l4Var.y(context.getString(R.string.timer_description));
                break;
            case 20:
                l4Var.y(context.getString(R.string.toolbar_description));
                break;
        }
    }

    public static void Q(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final void R(int i2, int i3, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        ArrayList arrayList = new ArrayList();
        int i4 = (~i2) & i3;
        for (int i5 = 0; i5 < 32; i5++) {
            if ((i4 & 1) != 0) {
                arrayList.add(serialDescriptor.f(i5));
            }
            i4 >>>= 1;
        }
        throw new MissingFieldException(arrayList, serialDescriptor.h());
    }

    public static final List S(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(arrayList)) : Collections.singletonList(CollectionsKt.P(arrayList));
        }
        return EmptyList.INSTANCE;
    }

    public static final Map T(Map map) {
        int size = map.size();
        if (size == 0) {
            return b.d();
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.O(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static final LinkedHashMap U(Bundle bundle, b73 b73Var) {
        bundle.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            str.getClass();
            String str2 = str;
            if (b73Var == null || !((Boolean) b73Var.invoke(str2)).booleanValue()) {
                Object obj = bundle.get(str2);
                if (obj instanceof Bundle) {
                    linkedHashMap.put(str2, ((Bundle) obj).toString());
                } else {
                    linkedHashMap.put(str2, obj);
                }
            }
        }
        return linkedHashMap;
    }

    public static final double[] V(double[] dArr, double[] dArr2, double d2) {
        dArr.getClass();
        dArr2.getClass();
        return new double[]{(dArr2[0] * d2) + (dArr[0] * 1.0d), (dArr2[1] * d2) + (dArr[1] * 1.0d), (d2 * dArr2[2]) + (1.0d * dArr[2])};
    }

    public static final double W(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        return (dArr[2] * dArr2[2]) + (dArr[1] * dArr2[1]) + (dArr[0] * dArr2[0]);
    }

    public static final double X(double[] dArr) {
        dArr.getClass();
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = (d3 * d3) + (d2 * d2);
        double d5 = dArr[2];
        return Math.sqrt((d5 * d5) + d4);
    }

    public static final double[] Y(double d2, double[] dArr) {
        dArr.getClass();
        if (G(d2)) {
            d2 = X(dArr);
        }
        double d3 = 1.0d / d2;
        return new double[]{dArr[0] * d3, dArr[1] * d3, dArr[2] * d3};
    }

    public static void Z(ShareContent shareContent, ds8 ds8Var) {
        if (shareContent == null) {
            g0.f("Must provide non-null content to share");
            return;
        }
        if (shareContent instanceof ShareLinkContent) {
            ShareLinkContent shareLinkContent = (ShareLinkContent) shareContent;
            shareLinkContent.getClass();
            Uri contentUrl = shareLinkContent.getContentUrl();
            if (contentUrl == null || g1.z(contentUrl)) {
                return;
            }
            g0.f("Content Url must be an http:// or https:// url");
            return;
        }
        if (shareContent instanceof SharePhotoContent) {
            List<SharePhoto> photos = ((SharePhotoContent) shareContent).getPhotos();
            if (photos == null || photos.isEmpty()) {
                g0.f("Must specify at least one Photo in SharePhotoContent.");
                return;
            } else {
                if (photos.size() > 6) {
                    g0.f(String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1)));
                    return;
                }
                Iterator<SharePhoto> it = photos.iterator();
                while (it.hasNext()) {
                    ds8Var.p(it.next());
                }
                return;
            }
        }
        if (shareContent instanceof ShareVideoContent) {
            ds8Var.s((ShareVideoContent) shareContent);
            return;
        }
        if (shareContent instanceof ShareMediaContent) {
            ds8Var.o((ShareMediaContent) shareContent);
            return;
        }
        if (shareContent instanceof ShareCameraEffectContent) {
            if (g1.y(((ShareCameraEffectContent) shareContent).getEffectId())) {
                g0.f("Must specify a non-empty effectId");
            }
        } else if (shareContent instanceof ShareStoryContent) {
            ds8Var.q((ShareStoryContent) shareContent);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v22, types: [int] */
    public static void a(byte[] bArr, int i2, sc0 sc0Var) {
        byte b2;
        if (sc0Var.e) {
            return;
        }
        ?? r2 = 1;
        if (i2 < 0) {
            sc0Var.e = true;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 == 61) {
                sc0Var.e = r2;
                break;
            }
            byte[] bArrB = b(sc0Var);
            if (b3 >= 0 && b3 < 123 && (b2 = a[b3]) >= 0) {
                int i6 = (sc0Var.f + r2) % 8;
                sc0Var.f = i6;
                long j = (sc0Var.a << 5) + ((long) b2);
                sc0Var.a = j;
                if (i6 == 0) {
                    int i7 = sc0Var.c;
                    int i8 = i7 + 1;
                    sc0Var.c = i8;
                    bArrB[i7] = (byte) ((j >> 32) & 255);
                    int i9 = i7 + 2;
                    sc0Var.c = i9;
                    bArrB[i8] = (byte) ((j >> 24) & 255);
                    int i10 = i7 + 3;
                    sc0Var.c = i10;
                    bArrB[i9] = (byte) ((j >> 16) & 255);
                    int i11 = i7 + 4;
                    sc0Var.c = i11;
                    bArrB[i10] = (byte) ((j >> 8) & 255);
                    sc0Var.c = i7 + 5;
                    bArrB[i11] = (byte) (j & 255);
                }
            }
            i3++;
            i4 = i5;
            r2 = r2;
        }
        ?? r17 = r2;
        if (!sc0Var.e || sc0Var.f <= 0) {
            return;
        }
        byte[] bArrB2 = b(sc0Var);
        switch (sc0Var.f) {
            case 1:
            case 2:
                int i12 = sc0Var.c;
                sc0Var.c = i12 + 1;
                bArrB2[i12] = (byte) ((sc0Var.a >> 2) & 255);
                break;
            case 3:
                int i13 = sc0Var.c;
                sc0Var.c = i13 + 1;
                bArrB2[i13] = (byte) ((sc0Var.a >> 7) & 255);
                break;
            case 4:
                long j2 = sc0Var.a;
                long j3 = j2 >> 4;
                sc0Var.a = j3;
                int i14 = sc0Var.c;
                int i15 = i14 + 1;
                sc0Var.c = i15;
                bArrB2[i14] = (byte) ((j2 >> 12) & 255);
                sc0Var.c = i14 + 2;
                bArrB2[i15] = (byte) (j3 & 255);
                break;
            case 5:
                long j4 = sc0Var.a;
                long j5 = j4 >> (r17 == true ? 1L : 0L);
                sc0Var.a = j5;
                int i16 = sc0Var.c;
                int i17 = i16 + 1;
                sc0Var.c = i17;
                bArrB2[i16] = (byte) ((j4 >> 17) & 255);
                int i18 = i16 + 2;
                sc0Var.c = i18;
                bArrB2[i17] = (byte) ((j4 >> 9) & 255);
                sc0Var.c = i16 + 3;
                bArrB2[i18] = (byte) (j5 & 255);
                break;
            case 6:
                long j6 = sc0Var.a;
                long j7 = j6 >> 6;
                sc0Var.a = j7;
                int i19 = sc0Var.c;
                int i20 = i19 + 1;
                sc0Var.c = i20;
                bArrB2[i19] = (byte) ((j6 >> 22) & 255);
                int i21 = i19 + 2;
                sc0Var.c = i21;
                bArrB2[i20] = (byte) ((j6 >> 14) & 255);
                sc0Var.c = i19 + 3;
                bArrB2[i21] = (byte) (j7 & 255);
                break;
            case 7:
                long j8 = sc0Var.a;
                long j9 = j8 >> 3;
                sc0Var.a = j9;
                int i22 = sc0Var.c;
                int i23 = i22 + 1;
                sc0Var.c = i23;
                bArrB2[i22] = (byte) ((j8 >> 27) & 255);
                int i24 = i22 + 2;
                sc0Var.c = i24;
                bArrB2[i23] = (byte) ((j8 >> 19) & 255);
                int i25 = i22 + 3;
                sc0Var.c = i25;
                bArrB2[i24] = (byte) ((j8 >> 11) & 255);
                sc0Var.c = i22 + 4;
                bArrB2[i25] = (byte) (j9 & 255);
                break;
            default:
                cp.h(sc0Var.f, "Impossible modulus ");
                break;
        }
    }

    public static void a0(Map map, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public static byte[] b(sc0 sc0Var) {
        byte[] bArr = sc0Var.b;
        if (bArr == null) {
            sc0Var.b = new byte[Math.max(7, 8192)];
            sc0Var.c = 0;
            sc0Var.d = 0;
        } else {
            int i2 = sc0Var.c;
            int i3 = i2 + 7;
            if (i3 - bArr.length > 0) {
                int length = bArr.length * 2;
                if (length - Integer.MIN_VALUE < i2 - 2147483641) {
                    length = i3;
                }
                int i4 = Integer.MIN_VALUE + length;
                if (i4 >= -9 && i4 != -9) {
                    length = Math.max(i3, 2147483639);
                }
                byte[] bArr2 = new byte[length];
                byte[] bArr3 = sc0Var.b;
                System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
                sc0Var.b = bArr2;
                return bArr2;
            }
        }
        return sc0Var.b;
    }

    public static void b0(w1 w1Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(w1Var.asMap().size());
        for (Map.Entry entry : w1Var.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, Object obj, int i2, int i3) {
        for (Object obj2 : spannableStringBuilder.getSpans(i2, i3, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i2 && spannableStringBuilder.getSpanEnd(obj2) == i3 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i2, i3, 33);
    }

    public static void c0(z1 z1Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(z1Var.entrySet().size());
        for (wq6 wq6Var : z1Var.entrySet()) {
            objectOutputStream.writeObject(wq6Var.getElement());
            objectOutputStream.writeInt(wq6Var.getCount());
        }
    }

    public static int d(boolean[] zArr, int i2, int[] iArr, boolean z) {
        int i3 = 0;
        for (int i4 : iArr) {
            int i5 = 0;
            while (i5 < i4) {
                zArr[i2] = z;
                i5++;
                i2++;
            }
            i3 += i4;
            z = !z;
        }
        return i3;
    }

    public static void e(CharArrayBuffer charArrayBuffer, ProtocolVersion protocolVersion) {
        yk7.G(protocolVersion, "Protocol version");
        charArrayBuffer.ensureCapacity(protocolVersion.getProtocol().length() + 4);
        charArrayBuffer.append(protocolVersion.getProtocol());
        charArrayBuffer.append('/');
        charArrayBuffer.append(Integer.toString(protocolVersion.getMajor()));
        charArrayBuffer.append('.');
        charArrayBuffer.append(Integer.toString(protocolVersion.getMinor()));
    }

    public static float f(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float fB = ij6.b(f2, f7, (((f4 * f7) + ((f3 * f6) + (f2 * f5))) - (f5 * f6)) - (f3 * f4), 0.5f);
        return fB < 0.0f ? -fB : fB;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 A[PHI: r6
      0x0048: PHI (r6v35 int) = (r6v4 int), (r6v20 int), (r6v20 int), (r6v22 int), (r6v31 int), (r6v31 int), (r6v42 int) binds: [B:94:0x016c, B:63:0x00e5, B:65:0x00eb, B:57:0x00cd, B:39:0x0087, B:41:0x008d, B:22:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0066 A[PHI: r6
      0x0066: PHI (r6v32 int) = (r6v5 int), (r6v20 int), (r6v20 int), (r6v23 int), (r6v31 int), (r6v40 int), (r6v41 int) binds: [B:93:0x0164, B:67:0x00ef, B:69:0x00f5, B:56:0x00c6, B:41:0x008d, B:29:0x005e, B:28:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    public static final String g(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = i2;
        if (i7 < 0 || i3 > bArr.length || i7 > i3) {
            StringBuilder sb = new StringBuilder("size=");
            dv9.r(bArr.length, i7, " beginIndex=", " endIndex=", sb);
            l57.l(i3, sb);
            return null;
        }
        char[] cArr = new char[i3 - i7];
        int i8 = 0;
        while (i7 < i3) {
            byte b2 = bArr[i7];
            if (b2 >= 0) {
                int i9 = i8 + 1;
                cArr[i8] = (char) b2;
                i7++;
                while (i7 < i3) {
                    byte b3 = bArr[i7];
                    if (b3 < 0) {
                        break;
                    }
                    i7++;
                    cArr[i9] = (char) b3;
                    i9++;
                }
                Unit unit = Unit.a;
                i8 = i9;
            } else {
                if ((b2 >> 5) == -2) {
                    int i10 = i7 + 1;
                    if (i3 <= i10) {
                        i4 = i8 + 1;
                        cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                    } else {
                        byte b4 = bArr[i10];
                        if ((b4 & 192) == 128) {
                            int i11 = (b2 << 6) ^ (b4 ^ 3968);
                            if (i11 < 128) {
                                i4 = i8 + 1;
                                cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                Unit unit2 = Unit.a;
                            } else {
                                int i12 = i8 + 1;
                                cArr[i8] = (char) i11;
                                Unit unit3 = Unit.a;
                                i4 = i12;
                            }
                            i6 = 2;
                            i7 += i6;
                        } else {
                            i4 = i8 + 1;
                            cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                        }
                    }
                    Unit unit4 = Unit.a;
                    i6 = 1;
                    i7 += i6;
                } else if ((b2 >> 4) == -2) {
                    int i13 = i7 + 2;
                    if (i3 <= i13) {
                        i4 = i8 + 1;
                        cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                        Unit unit5 = Unit.a;
                        int i14 = i7 + 1;
                        if (i3 <= i14 || (bArr[i14] & 192) != 128) {
                            i6 = 1;
                        } else {
                            i6 = 2;
                        }
                    } else {
                        byte b5 = bArr[i7 + 1];
                        if ((b5 & 192) == 128) {
                            byte b6 = bArr[i13];
                            if ((b6 & 192) == 128) {
                                int i15 = (b2 << 12) ^ ((b6 ^ (-123008)) ^ (b5 << 6));
                                if (i15 < 2048) {
                                    i4 = i8 + 1;
                                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                } else {
                                    if (55296 > i15 || i15 >= 57344) {
                                        int i16 = i8 + 1;
                                        cArr[i8] = (char) i15;
                                        Unit unit6 = Unit.a;
                                        i4 = i16;
                                    } else {
                                        i4 = i8 + 1;
                                        cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                    }
                                    i6 = 3;
                                }
                                Unit unit7 = Unit.a;
                                i6 = 3;
                            } else {
                                i4 = i8 + 1;
                                cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                Unit unit8 = Unit.a;
                                i6 = 2;
                            }
                        } else {
                            i4 = i8 + 1;
                            cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                            Unit unit9 = Unit.a;
                            i6 = 1;
                        }
                    }
                    i7 += i6;
                } else if ((b2 >> 3) == -2) {
                    int i17 = i7 + 3;
                    if (i3 <= i17) {
                        i4 = i8 + 1;
                        cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                        Unit unit10 = Unit.a;
                        int i18 = i7 + 1;
                        if (i3 <= i18 || (bArr[i18] & 192) != 128) {
                            i6 = 1;
                        } else {
                            int i19 = i7 + 2;
                            if (i3 <= i19 || (bArr[i19] & 192) != 128) {
                                i6 = 2;
                            } else {
                                i6 = 3;
                            }
                        }
                    } else {
                        byte b7 = bArr[i7 + 1];
                        if ((b7 & 192) == 128) {
                            byte b8 = bArr[i7 + 2];
                            if ((b8 & 192) == 128) {
                                byte b9 = bArr[i17];
                                if ((b9 & 192) == 128) {
                                    int i20 = (b2 << 18) ^ (((b9 ^ 3678080) ^ (b8 << 6)) ^ (b7 << 12));
                                    if (i20 > 1114111) {
                                        i4 = i8 + 1;
                                        cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                    } else {
                                        if ((55296 > i20 || i20 >= 57344) && i20 >= 65536) {
                                            if (i20 != 65533) {
                                                cArr[i8] = (char) ((i20 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                                                i5 = i8 + 2;
                                                cArr[i8 + 1] = (char) ((i20 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                                            } else {
                                                cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                                i5 = i8 + 1;
                                            }
                                            Unit unit11 = Unit.a;
                                            i4 = i5;
                                        } else {
                                            i4 = i8 + 1;
                                            cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                        }
                                        i6 = 4;
                                    }
                                    Unit unit12 = Unit.a;
                                    i6 = 4;
                                } else {
                                    i4 = i8 + 1;
                                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                    Unit unit13 = Unit.a;
                                    i6 = 3;
                                }
                            } else {
                                i4 = i8 + 1;
                                cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                Unit unit14 = Unit.a;
                                i6 = 2;
                            }
                        } else {
                            i4 = i8 + 1;
                            cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                            Unit unit15 = Unit.a;
                            i6 = 1;
                        }
                    }
                    i7 += i6;
                } else {
                    i4 = i8 + 1;
                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                    i7++;
                }
                i8 = i4;
            }
        }
        return kotlin.text.d.k(cArr, 0, i8);
    }

    public static boolean h(double d2, Function1 function1, Function1 function2) {
        return Math.abs(((Number) function1.invoke(Double.valueOf(d2))).doubleValue() - ((Number) function2.invoke(Double.valueOf(d2))).doubleValue()) <= 0.001d;
    }

    public static void i(long j, gl7 gl7Var, cha[] chaVarArr) {
        int i2;
        int iT;
        while (true) {
            if (gl7Var.a() <= 1) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (gl7Var.a() == 0) {
                    i2 = -1;
                    break;
                }
                int iT2 = gl7Var.t();
                i3 += iT2;
                if (iT2 != 255) {
                    i2 = i3;
                    break;
                }
            }
            int i4 = 0;
            do {
                if (gl7Var.a() == 0) {
                    i4 = -1;
                    break;
                } else {
                    iT = gl7Var.t();
                    i4 += iT;
                }
            } while (iT == 255);
            int i5 = gl7Var.b + i4;
            if (i4 == -1 || i4 > gl7Var.a()) {
                te6.J0("Skipping remainder of malformed SEI NAL unit.");
                i5 = gl7Var.c;
            } else if (i2 == 4 && i4 >= 8) {
                int iT3 = gl7Var.t();
                int iZ = gl7Var.z();
                int iG = iZ == 49 ? gl7Var.g() : 0;
                int iT4 = gl7Var.t();
                if (iZ == 47) {
                    gl7Var.G(1);
                }
                boolean z = iT3 == 181 && (iZ == 49 || iZ == 47) && iT4 == 3;
                if (iZ == 49) {
                    z &= iG == 1195456820;
                }
                if (z) {
                    j(j, gl7Var, chaVarArr);
                }
            }
            gl7Var.F(i5);
        }
    }

    public static void j(long j, gl7 gl7Var, cha[] chaVarArr) {
        int iT = gl7Var.t();
        if ((iT & 64) != 0) {
            gl7Var.G(1);
            int i2 = (iT & 31) * 3;
            int i3 = gl7Var.b;
            for (cha chaVar : chaVarArr) {
                gl7Var.F(i3);
                chaVar.a(gl7Var, i2, 0);
                bxb.m(j != C.TIME_UNSET);
                chaVar.c(j, 1, i2, 0, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0231  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2  */
    public static final Bundle k(UUID uuid, ShareContent shareContent, boolean z) {
        Uri localUrl;
        Bitmap bitmap;
        Bundle bundle;
        String strSubstring;
        Uri imageUrl;
        Bitmap bitmap2;
        Uri localUrl2;
        Bitmap bitmap3;
        Bundle bundle2;
        Uri localUrl3;
        uuid.getClass();
        shareContent.getClass();
        if (shareContent instanceof ShareLinkContent) {
            ShareLinkContent shareLinkContent = (ShareLinkContent) shareContent;
            Bundle bundleL = l(shareLinkContent, z);
            g1.G(bundleL, "QUOTE", shareLinkContent.getQuote());
            Uri contentUrl = shareLinkContent.getContentUrl();
            if (contentUrl != null) {
                g1.G(bundleL, "MESSENGER_LINK", contentUrl.toString());
            }
            Uri contentUrl2 = shareLinkContent.getContentUrl();
            if (contentUrl2 != null) {
                g1.G(bundleL, "TARGET_DISPLAY", contentUrl2.toString());
            }
            return bundleL;
        }
        if (shareContent instanceof SharePhotoContent) {
            SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
            Collection collectionA = ti9.a(sharePhotoContent, uuid);
            if (collectionA == null) {
                collectionA = EmptyList.INSTANCE;
            }
            Bundle bundleL2 = l(sharePhotoContent, z);
            bundleL2.putStringArrayList("PHOTOS", new ArrayList<>(collectionA));
            return bundleL2;
        }
        Parcelable parcelable = null;
        str = null;
        String str = null;
        Object obj = null;
        Bundle bundle3 = null;
        strSubstring = null;
        String strSubstring2 = null;
        parcelable = null;
        if (shareContent instanceof ShareVideoContent) {
            ShareVideoContent shareVideoContent = (ShareVideoContent) shareContent;
            ShareVideo video = shareVideoContent.getVideo();
            if (video != null && (localUrl3 = video.getLocalUrl()) != null) {
                u0 u0VarD = v0.d(uuid, localUrl3);
                v0.a(a.b(u0VarD));
                str = u0VarD.d;
            }
            Bundle bundleL3 = l(shareVideoContent, z);
            g1.G(bundleL3, "TITLE", shareVideoContent.getContentTitle());
            g1.G(bundleL3, "DESCRIPTION", shareVideoContent.getContentDescription());
            g1.G(bundleL3, "VIDEO", str);
            return bundleL3;
        }
        if (shareContent instanceof ShareMediaContent) {
            ShareMediaContent shareMediaContent = (ShareMediaContent) shareContent;
            List<ShareMedia<?, ?>> media = shareMediaContent.getMedia();
            if (media != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = media.iterator();
                while (it.hasNext()) {
                    ShareMedia shareMedia = (ShareMedia) it.next();
                    if (shareMedia instanceof SharePhoto) {
                        SharePhoto sharePhoto = (SharePhoto) shareMedia;
                        bitmap3 = sharePhoto.getBitmap();
                        localUrl2 = sharePhoto.getImageUrl();
                    } else if (shareMedia instanceof ShareVideo) {
                        localUrl2 = ((ShareVideo) shareMedia).getLocalUrl();
                        bitmap3 = null;
                    } else {
                        localUrl2 = null;
                        bitmap3 = null;
                    }
                    u0 u0VarC = bitmap3 != null ? v0.c(uuid, bitmap3) : localUrl2 != null ? v0.d(uuid, localUrl2) : null;
                    if (u0VarC == null) {
                        bundle2 = null;
                    } else {
                        arrayList.add(u0VarC);
                        bundle2 = new Bundle();
                        bundle2.putString("type", shareMedia.getMediaType().name());
                        bundle2.putString("uri", u0VarC.d);
                    }
                    if (bundle2 != null) {
                        arrayList2.add(bundle2);
                    }
                }
                v0.a(arrayList);
                obj = arrayList2;
            }
            if (obj == null) {
                obj = EmptyList.INSTANCE;
            }
            Bundle bundleL4 = l(shareMediaContent, z);
            bundleL4.putParcelableArrayList("MEDIA", new ArrayList<>((Collection) obj));
            return bundleL4;
        }
        if (shareContent instanceof ShareCameraEffectContent) {
            ShareCameraEffectContent shareCameraEffectContent = (ShareCameraEffectContent) shareContent;
            CameraEffectTextures textures = shareCameraEffectContent.getTextures();
            if (textures != null) {
                Bundle bundle4 = new Bundle();
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : textures.keySet()) {
                    Uri textureUri = textures.getTextureUri(str2);
                    Bitmap textureBitmap = textures.getTextureBitmap(str2);
                    u0 u0VarC2 = textureBitmap != null ? v0.c(uuid, textureBitmap) : textureUri != null ? v0.d(uuid, textureUri) : null;
                    if (u0VarC2 != null) {
                        arrayList3.add(u0VarC2);
                        bundle4.putString(str2, u0VarC2.d);
                    }
                }
                v0.a(arrayList3);
                bundle3 = bundle4;
            }
            Bundle bundleL5 = l(shareCameraEffectContent, z);
            g1.G(bundleL5, "effect_id", shareCameraEffectContent.getEffectId());
            if (bundle3 != null) {
                bundleL5.putBundle("effect_textures", bundle3);
            }
            try {
                JSONObject jSONObjectA = yy0.a(shareCameraEffectContent.getArguments());
                if (jSONObjectA != null) {
                    g1.G(bundleL5, "effect_arguments", jSONObjectA.toString());
                }
                return bundleL5;
            } catch (JSONException e2) {
                throw new FacebookException("Unable to create a JSON Object from the provided CameraEffectArguments: " + e2.getMessage());
            }
        }
        if (!(shareContent instanceof ShareStoryContent)) {
            return null;
        }
        ShareStoryContent shareStoryContent = (ShareStoryContent) shareContent;
        if (shareStoryContent.getBackgroundAsset() == null) {
            bundle = null;
        } else {
            ShareMedia<?, ?> backgroundAsset = shareStoryContent.getBackgroundAsset();
            if (backgroundAsset instanceof SharePhoto) {
                SharePhoto sharePhoto2 = (SharePhoto) backgroundAsset;
                bitmap = sharePhoto2.getBitmap();
                localUrl = sharePhoto2.getImageUrl();
            } else if (backgroundAsset instanceof ShareVideo) {
                localUrl = ((ShareVideo) backgroundAsset).getLocalUrl();
                bitmap = null;
            } else {
                localUrl = null;
                bitmap = null;
            }
            u0 u0VarC3 = bitmap != null ? v0.c(uuid, bitmap) : localUrl != null ? v0.d(uuid, localUrl) : null;
            if (u0VarC3 == null) {
                bundle = null;
            } else {
                bundle = new Bundle();
                bundle.putString("type", backgroundAsset.getMediaType().name());
                bundle.putString("uri", u0VarC3.d);
                Uri uri = u0VarC3.c;
                if (uri == null) {
                    strSubstring = null;
                } else {
                    String string = uri.toString();
                    string.getClass();
                    int iX = StringsKt.X(string, '.', 0, 6);
                    if (iX == -1) {
                        strSubstring = null;
                    } else {
                        strSubstring = string.substring(iX);
                    }
                }
                if (strSubstring != null) {
                    g1.G(bundle, "extension", strSubstring);
                }
                v0.a(a.b(u0VarC3));
            }
        }
        if (shareStoryContent.getStickerAsset() != null) {
            new ArrayList().add(shareStoryContent.getStickerAsset());
            SharePhoto stickerAsset = shareStoryContent.getStickerAsset();
            if (stickerAsset != null) {
                bitmap2 = stickerAsset.getBitmap();
                imageUrl = stickerAsset.getImageUrl();
            } else {
                imageUrl = null;
                bitmap2 = null;
            }
            u0 u0VarC4 = bitmap2 != null ? v0.c(uuid, bitmap2) : imageUrl != null ? v0.d(uuid, imageUrl) : null;
            if (u0VarC4 != null) {
                Bundle bundle5 = new Bundle();
                bundle5.putString("uri", u0VarC4.d);
                Uri uri2 = u0VarC4.c;
                if (uri2 != null) {
                    String string2 = uri2.toString();
                    string2.getClass();
                    int iX2 = StringsKt.X(string2, '.', 0, 6);
                    if (iX2 != -1) {
                        strSubstring2 = string2.substring(iX2);
                    }
                }
                if (strSubstring2 != null) {
                    g1.G(bundle5, "extension", strSubstring2);
                }
                v0.a(a.b(u0VarC4));
                parcelable = bundle5;
            }
        }
        Bundle bundleL6 = l(shareStoryContent, z);
        if (bundle != null) {
            bundleL6.putParcelable("bg_asset", bundle);
        }
        if (parcelable != null) {
            bundleL6.putParcelable("interactive_asset_uri", parcelable);
        }
        List<String> backgroundColorList = shareStoryContent.getBackgroundColorList();
        if (backgroundColorList != null && !backgroundColorList.isEmpty()) {
            bundleL6.putStringArrayList("top_background_color_list", new ArrayList<>(backgroundColorList));
        }
        g1.G(bundleL6, "content_url", shareStoryContent.getAttributionLink());
        return bundleL6;
    }

    public static Bundle l(ShareContent shareContent, boolean z) {
        Bundle bundle = new Bundle();
        Uri contentUrl = shareContent.getContentUrl();
        if (contentUrl != null) {
            g1.G(bundle, "LINK", contentUrl.toString());
        }
        g1.G(bundle, "PLACE", shareContent.getPlaceId());
        g1.G(bundle, "PAGE", shareContent.getPageId());
        g1.G(bundle, "REF", shareContent.getRef());
        g1.G(bundle, "REF", shareContent.getRef());
        bundle.putBoolean("DATA_FAILURES_FATAL", z);
        List<String> peopleIds = shareContent.getPeopleIds();
        if (peopleIds != null && !peopleIds.isEmpty()) {
            bundle.putStringArrayList("FRIENDS", new ArrayList<>(peopleIds));
        }
        ShareHashtag shareHashtag = shareContent.getShareHashtag();
        g1.G(bundle, "HASHTAG", shareHashtag != null ? shareHashtag.getHashtag() : null);
        return bundle;
    }

    public static float m(float f2, float f3, float f4, float f5) {
        return (f2 * f5) - (f3 * f4);
    }

    public static String n(String str) {
        byte[] bytes = str.getBytes(Charset.forName(C.UTF8_NAME));
        if (bytes == null || bytes.length == 0) {
            return new String(bytes);
        }
        sc0 sc0Var = new sc0();
        a(bytes, bytes.length, sc0Var);
        a(bytes, -1, sc0Var);
        int i2 = sc0Var.c;
        byte[] bArr = new byte[i2];
        if (sc0Var.b != null) {
            int iMin = Math.min(i2 - sc0Var.d, i2);
            System.arraycopy(sc0Var.b, sc0Var.d, bArr, 0, iMin);
            int i3 = sc0Var.d + iMin;
            sc0Var.d = i3;
            if (i3 >= sc0Var.c) {
                sc0Var.b = null;
            }
        }
        return new String(bArr);
    }

    public static final double o(double[] dArr) {
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = dArr[2];
        double d5 = dArr[3];
        double d6 = dArr[4];
        double d7 = dArr[5];
        double d8 = dArr[6];
        double d9 = dArr[7];
        double d10 = dArr[8];
        double d11 = dArr[9];
        double d12 = dArr[10];
        double d13 = dArr[11];
        double d14 = dArr[12];
        double d15 = dArr[13];
        double d16 = dArr[14];
        double d17 = dArr[15];
        double d18 = d5 * d8;
        double d19 = d4 * d9;
        double d20 = d5 * d7;
        double d21 = d3 * d9;
        double dA = ij6.a(d21, d12, d14, (((d18 * d11) * d14) - ((d19 * d11) * d14)) - ((d20 * d12) * d14));
        double d22 = d4 * d7;
        double d23 = d3 * d8;
        double dA2 = ij6.a(d19, d10, d15, (ij6.a(d22, d13, d14, dA) - ((d23 * d13) * d14)) - ((d18 * d10) * d15));
        double d24 = d5 * d6;
        double d25 = d9 * d2;
        double d26 = d4 * d6;
        double d27 = d8 * d2;
        double d28 = d3 * d6;
        double d29 = d2 * d7;
        return ij6.a(d29, d12, d17, (ij6.a(d26, d11, d17, ij6.a(d23, d10, d17, (ij6.a(d28, d13, d16, ij6.a(d25, d11, d16, (ij6.a(d20, d10, d16, ij6.a(d27, d13, d15, (ij6.a(d24, d12, d15, dA2) - ((d25 * d12) * d15)) - ((d26 * d13) * d15))) - ((d21 * d10) * d16)) - ((d24 * d11) * d16))) - ((d29 * d13) * d16)) - ((d22 * d10) * d17))) - ((d27 * d11) * d17)) - ((d28 * d12) * d17));
    }

    public static final WritableNativeMap r(double d2) {
        if (f == null) {
            j2b.h("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
            return null;
        }
        if (g == null) {
            j2b.h("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
            return null;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        DisplayMetrics displayMetrics = f;
        displayMetrics.getClass();
        writableNativeMap.putMap("windowPhysicalPixels", u(d2, displayMetrics));
        DisplayMetrics displayMetrics2 = g;
        displayMetrics2.getClass();
        writableNativeMap.putMap("screenPhysicalPixels", u(d2, displayMetrics2));
        return writableNativeMap;
    }

    public static ph6 s(Class cls, String str) {
        try {
            return new ph6(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e2) {
            zg0.o(e2);
            return null;
        }
    }

    public static File t(Context context) {
        context.getClass();
        File noBackupFilesDir = context.getNoBackupFilesDir();
        noBackupFilesDir.getClass();
        return noBackupFilesDir;
    }

    public static WritableNativeMap u(double d2, DisplayMetrics displayMetrics) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt(TJAdUnitConstants.String.WIDTH, displayMetrics.widthPixels);
        writableNativeMap.putInt(TJAdUnitConstants.String.HEIGHT, displayMetrics.heightPixels);
        writableNativeMap.putDouble("scale", displayMetrics.density);
        writableNativeMap.putDouble("fontScale", d2);
        writableNativeMap.putDouble("densityDpi", displayMetrics.densityDpi);
        return writableNativeMap;
    }

    public static final DisplayMetrics v() {
        DisplayMetrics displayMetrics = g;
        if (displayMetrics != null) {
            return displayMetrics;
        }
        j2b.h("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        return null;
    }

    public static CharSequence w(View view, l4 l4Var) {
        l4 l4Var2;
        CharSequence charSequenceW;
        view.getClass();
        if (l4Var == null) {
            l4Var2 = l4.m();
            try {
                WeakHashMap weakHashMap = d7b.a;
                view.onInitializeAccessibilityNodeInfo(l4Var2.a);
            } catch (NullPointerException unused) {
                l4Var2 = null;
            }
        } else {
            l4Var2 = new l4(AccessibilityNodeInfo.obtain(l4Var.a));
        }
        if (l4Var2 != null) {
            CharSequence contentDescription = l4Var2.a.getContentDescription();
            CharSequence charSequenceJ = l4Var2.j();
            boolean z = charSequenceJ == null || charSequenceJ.length() == 0;
            boolean z2 = view instanceof EditText;
            StringBuilder sb = new StringBuilder();
            if (contentDescription != null && contentDescription.length() != 0 && (!z2 || z)) {
                sb.append(contentDescription);
                return sb;
            }
            if (!z) {
                sb.append(charSequenceJ);
                return sb;
            }
            if (view instanceof ViewGroup) {
                StringBuilder sb2 = new StringBuilder();
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    l4 l4VarM = l4.m();
                    WeakHashMap weakHashMap2 = d7b.a;
                    childAt.onInitializeAccessibilityNodeInfo(l4VarM.a);
                    if (E(childAt, l4VarM) && !B(childAt, l4VarM) && (charSequenceW = w(childAt, null)) != null && charSequenceW.length() != 0) {
                        sb2.append(((Object) charSequenceW) + ", ");
                    }
                }
                int length = sb2.length();
                if (length > 0) {
                    sb2.delete(length - 2, length);
                }
                return sb2.toString();
            }
        }
        return null;
    }

    public static final void x(Context context) {
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        f = displayMetrics;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics2);
        displayMetrics2.scaledDensity = displayMetrics.scaledDensity;
        g = displayMetrics2;
        Float f2 = f2603h;
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            int i2 = (int) (160.0f * fFloatValue);
            DisplayMetrics displayMetrics3 = f;
            if (displayMetrics3 != null) {
                DisplayMetrics displayMetrics4 = new DisplayMetrics();
                displayMetrics4.setTo(displayMetrics3);
                displayMetrics4.density = fFloatValue;
                displayMetrics4.densityDpi = i2;
                displayMetrics4.scaledDensity = fFloatValue;
                f = displayMetrics4;
            }
            DisplayMetrics displayMetrics5 = g;
            if (displayMetrics5 != null) {
                displayMetrics5.density = fFloatValue;
                displayMetrics5.densityDpi = i2;
                displayMetrics5.scaledDensity = fFloatValue;
            }
        }
    }

    public static final void y(Context context) {
        context.getClass();
        if (g != null) {
            return;
        }
        x(context);
    }

    public abstract boolean[] p(String str);

    public int q() {
        return 10;
    }

    @Override // defpackage.hwb
    public um0 z(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        if (str.isEmpty()) {
            zg0.p("Found empty contents");
            return null;
        }
        int iQ = q();
        EncodeHintType encodeHintType = EncodeHintType.MARGIN;
        if (enumMap.containsKey(encodeHintType)) {
            iQ = Integer.parseInt(enumMap.get(encodeHintType).toString());
        }
        boolean[] zArrP = p(str);
        int length = zArrP.length;
        int i2 = iQ + length;
        int iMax = Math.max(200, i2);
        int iMax2 = Math.max(1, 200);
        int i3 = iMax / i2;
        int i4 = (iMax - (length * i3)) / 2;
        um0 um0Var = new um0(iMax, iMax2);
        int i5 = 0;
        while (i5 < length) {
            if (zArrP[i5]) {
                um0Var.c(i4, 0, i3, iMax2);
            }
            i5++;
            i4 += i3;
        }
        return um0Var;
    }
}
