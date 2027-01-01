package defpackage;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material.b;
import androidx.compose.runtime.d;
import androidx.fragment.app.Fragment;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.view.ReactViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.h;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.b0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e94 {
    public static final xi7 a = new xi7(16.0f, 8.0f, 16.0f, 8.0f);
    public static final float b = 64.0f;
    public static final float c = 36.0f;
    public static final float d = 1.0f;
    public static final xi7 e = new xi7(8.0f, 8.0f, 8.0f, 8.0f);
    public static final int[] f = {1, 10, 100, 1000, 10000, DefaultOggSeeker.MATCH_BYTE_RANGE, 1000000, 10000000, 100000000, 1000000000};
    public static final ra2 g = new ra2("NO_VALUE");

    public static final int A(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        serialDescriptorArr.getClass();
        int iHashCode = (serialDescriptor.h().hashCode() * 31) + Arrays.hashCode(serialDescriptorArr);
        int iE = serialDescriptor.e();
        int i2 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iE > 0)) {
                break;
            }
            int i3 = iE - 1;
            int i4 = i2 * 31;
            String strH = serialDescriptor.d(serialDescriptor.e() - iE).h();
            if (strH != null) {
                iHashCode2 = strH.hashCode();
            }
            i2 = i4 + iHashCode2;
            iE = i3;
        }
        int iE2 = serialDescriptor.e();
        int iHashCode3 = 1;
        while (true) {
            if (!(iE2 > 0)) {
                return (((iHashCode * 31) + i2) * 31) + iHashCode3;
            }
            int i5 = iE2 - 1;
            int i6 = iHashCode3 * 31;
            c94 kind = serialDescriptor.d(serialDescriptor.e() - iE2).getKind();
            iHashCode3 = i6 + (kind != null ? kind.hashCode() : 0);
            iE2 = i5;
        }
    }

    public static boolean B(int i2, String str) {
        int i3;
        if (i2 < str.length() && (i3 = i2 + 1) >= 3 && i3 <= 8) {
            for (int i4 = 0; i4 <= i2; i4++) {
                char cCharAt = str.charAt(i4);
                if ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= '0' && cCharAt <= '9'))) {
                }
            }
            return true;
        }
        return false;
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(SameMD5.TAG).digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    hexString = MBridgeConstans.ENDCARD_URL_TYPE_PL + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static final void D(ViewGroup viewGroup, MotionEvent motionEvent) {
        h09 h09VarH = l55.H(viewGroup);
        if (h09VarH != null) {
            h09VarH.b(viewGroup, motionEvent);
        }
    }

    public static final void E(ViewGroup viewGroup, MotionEvent motionEvent) {
        motionEvent.getClass();
        h09 h09VarH = l55.H(viewGroup);
        if (h09VarH != null) {
            h09VarH.a(viewGroup, motionEvent);
        }
    }

    public static final void F(on9 on9Var, i0 i0Var, int i2) {
        while (true) {
            int i3 = on9Var.u;
            if (i2 > i3 && i2 < on9Var.t) {
                return;
            }
            if (i3 == 0 && i2 == 0) {
                return;
            }
            on9Var.B();
            int i4 = on9Var.u;
            if (qhc.f(on9Var.p(i4), on9Var.b)) {
                i0Var.j();
            }
            on9Var.i();
        }
    }

    public static final byte[] G(FileInputStream fileInputStream, int i2) {
        int i3;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (byteArrayOutputStream.size() <= i2 && (i3 = fileInputStream.read(bArr, 0, Math.min(8192, (i2 + 1) - byteArrayOutputStream.size()))) >= 0) {
            byteArrayOutputStream.write(bArr, 0, i3);
        }
        int size = byteArrayOutputStream.size();
        if (1 > size || size > i2) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String H(StringBuilder sb, int i2, int i3) {
        int i4;
        int iLastIndexOf;
        if (i2 >= i3) {
            return sb.toString();
        }
        if (sb.charAt(i2) == '/') {
            i2++;
        }
        int i5 = i2;
        int i6 = i5;
        while (i5 <= i3) {
            if (i5 == i3) {
                i4 = i5;
            } else if (sb.charAt(i5) == '/') {
                i4 = i5 + 1;
            } else {
                i5++;
            }
            int i7 = i6 + 1;
            if (i5 == i7 && sb.charAt(i6) == '.') {
                sb.delete(i6, i4);
                i3 -= i4 - i6;
            } else {
                if (i5 == i6 + 2 && sb.charAt(i6) == '.' && sb.charAt(i7) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i6 - 2) + 1;
                    int i8 = iLastIndexOf > i2 ? iLastIndexOf : i2;
                    sb.delete(i8, i4);
                    i3 -= i4 - i8;
                } else {
                    iLastIndexOf = i5 + 1;
                }
                i6 = iLastIndexOf;
            }
            i5 = i6;
        }
        return sb.toString();
    }

    public static String J(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrZ = z(str2);
        if (iArrZ[0] != -1) {
            sb.append(str2);
            H(sb, iArrZ[1], iArrZ[2]);
            return sb.toString();
        }
        int[] iArrZ2 = z(str);
        if (iArrZ[3] == 0) {
            sb.append((CharSequence) str, 0, iArrZ2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrZ[2] == 0) {
            sb.append((CharSequence) str, 0, iArrZ2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i2 = iArrZ[1];
        if (i2 != 0) {
            int i3 = iArrZ2[0] + 1;
            sb.append((CharSequence) str, 0, i3);
            sb.append(str2);
            return H(sb, iArrZ[1] + i3, i3 + iArrZ[2]);
        }
        if (str2.charAt(i2) == '/') {
            sb.append((CharSequence) str, 0, iArrZ2[1]);
            sb.append(str2);
            int i4 = iArrZ2[1];
            return H(sb, i4, iArrZ[2] + i4);
        }
        int i5 = iArrZ2[0] + 2;
        int i6 = iArrZ2[1];
        if (i5 >= i6 || i6 != iArrZ2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrZ2[2] - 1);
            int i7 = iLastIndexOf == -1 ? iArrZ2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i7);
            sb.append(str2);
            return H(sb, iArrZ2[1], i7 + iArrZ[2]);
        }
        sb.append((CharSequence) str, 0, i6);
        sb.append('/');
        sb.append(str2);
        int i8 = iArrZ2[1];
        return H(sb, i8, iArrZ[2] + i8 + 1);
    }

    public static Uri K(String str, String str2) {
        return Uri.parse(J(str, str2));
    }

    public static final void L(View view) {
        view.getClass();
        Boolean bool = (Boolean) view.getTag(R.id.original_focusability);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                L(childAt);
            }
        }
    }

    public static void M(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            gfa.a(view, charSequence);
            return;
        }
        ifa ifaVar = ifa.k;
        if (ifaVar != null && ifaVar.a == view) {
            ifa.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ifa(view, charSequence);
            return;
        }
        ifa ifaVar2 = ifa.l;
        if (ifaVar2 != null && ifaVar2.a == view) {
            ifaVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static final String N(SerialDescriptor serialDescriptor) {
        return CollectionsKt.U(jg8.j(0, serialDescriptor.e()), ", ", serialDescriptor.h() + '(', ")", new rz7(serialDescriptor, 1), 24);
    }

    public static final CancellationException a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static final long b(float f2, float f3) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f3)) & 4294967295L) | (Float.floatToIntBits(f2) << 32);
        int i2 = gs1.b;
        return jFloatToIntBits;
    }

    public static final b0 c(int i2, int i3, BufferOverflow bufferOverflow) {
        if (i2 < 0) {
            gha.i(dv9.h("replay cannot be negative, but was ", i2));
            return null;
        }
        if (i3 < 0) {
            gha.i(dv9.h("extraBufferCapacity cannot be negative, but was ", i3));
            return null;
        }
        if (i2 <= 0 && i3 <= 0 && bufferOverflow != BufferOverflow.SUSPEND) {
            kd4.g(bufferOverflow, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            return null;
        }
        int i4 = i3 + i2;
        if (i4 < 0) {
            i4 = Integer.MAX_VALUE;
        }
        return new b0(i2, i4, bufferOverflow);
    }

    public static /* synthetic */ b0 d(int i2, int i3, BufferOverflow bufferOverflow, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return c(i2, i3, bufferOverflow);
    }

    public static void e(MraidWebView mraidWebView) {
        h controller;
        if (mraidWebView == null || (controller = mraidWebView.getController()) == null) {
            return;
        }
        controller.g("nativeStorage.fireErrorEvent('internal error');");
    }

    public static void f(MraidWebView mraidWebView, String str, String str2, String str3) {
        h controller;
        if (mraidWebView == null || (controller = mraidWebView.getController()) == null) {
            return;
        }
        StringBuilder sbO = dv9.o("nativeStorage.", str, "(\"", str2, "\", \"");
        sbO.append(str3);
        sbO.append("\");");
        controller.g(sbO.toString());
    }

    public static boolean g(MraidWebView mraidWebView, String... strArr) {
        if (mraidWebView == null || mraidWebView.e || mraidWebView.getContext() == null) {
            e(mraidWebView);
            return true;
        }
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                e(mraidWebView);
                return true;
            }
        }
        return false;
    }

    public static final void h(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static void i(View view, ReactViewGroup reactViewGroup, List list, View[] viewArr) {
        int iIndexOf;
        view.getClass();
        list.getClass();
        Object tag = view.getTag(R.id.view_tag_native_id);
        view.setTag(R.id.accessibility_order_parent, reactViewGroup);
        if (CollectionsKt.H(list, tag) && (iIndexOf = list.indexOf(tag)) != -1) {
            viewArr[iIndexOf] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                i(childAt, reactViewGroup, list, viewArr);
            }
        }
    }

    public static void j(int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        int i5;
        int i6;
        int i7;
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int i8 = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            int i10 = iArr2[i9];
            iArr4[i10] = iArr4[i10] + 1;
        }
        iArr5[1] = 0;
        int i11 = 1;
        while (i11 < 15) {
            int i12 = i11 + 1;
            iArr5[i12] = iArr5[i11] + iArr4[i11];
            i11 = i12;
        }
        for (int i13 = 0; i13 < i4; i13++) {
            int i14 = iArr2[i13];
            if (i14 != 0) {
                int i15 = iArr5[i14];
                iArr5[i14] = i15 + 1;
                iArr3[i15] = i13;
            }
        }
        int i16 = 1 << i3;
        if (iArr5[15] == 1) {
            for (int i17 = 0; i17 < i16; i17++) {
                iArr[i2 + i17] = iArr3[0];
            }
            return;
        }
        int i18 = 2;
        int i19 = 2;
        int i20 = 0;
        int i21 = 1;
        while (i21 <= i3) {
            while (iArr4[i21] > 0) {
                int i22 = i2 + i8;
                int i23 = i20 + 1;
                int i24 = (i21 << 16) | iArr3[i20];
                int i25 = i16;
                do {
                    i25 -= i19;
                    iArr[i22 + i25] = i24;
                } while (i25 > 0);
                int i26 = 1 << (i21 - 1);
                while ((i8 & i26) != 0) {
                    i26 >>= 1;
                }
                i8 = (i8 & (i26 - 1)) + i26;
                iArr4[i21] = iArr4[i21] - 1;
                i20 = i23;
            }
            i21++;
            i19 <<= 1;
        }
        int i27 = i16 - 1;
        int i28 = i3 + 1;
        int i29 = -1;
        int i30 = i2;
        while (i28 <= 15) {
            while (iArr4[i28] > 0) {
                int i31 = i8 & i27;
                if (i31 != i29) {
                    int i32 = i30 + i16;
                    int i33 = 1 << (i28 - i3);
                    int i34 = i28;
                    while (i34 < 15) {
                        int i35 = i33 - iArr4[i34];
                        if (i35 <= 0) {
                            break;
                        }
                        i34++;
                        i33 = i35 << 1;
                    }
                    int i36 = i34 - i3;
                    iArr[i2 + i31] = ((i36 + i3) << 16) | ((i32 - i2) - i31);
                    i5 = i31;
                    i7 = i32;
                    i6 = 1 << i36;
                } else {
                    i5 = i29;
                    i6 = i16;
                    i7 = i30;
                }
                int i37 = i7 + (i8 >> i3);
                int i38 = i20 + 1;
                int i39 = ((i28 - i3) << 16) | iArr3[i20];
                int i40 = i6;
                do {
                    i40 -= i18;
                    iArr[i37 + i40] = i39;
                } while (i40 > 0);
                int i41 = 1 << (i28 - 1);
                while ((i8 & i41) != 0) {
                    i41 >>= 1;
                }
                i8 = (i8 & (i41 - 1)) + i41;
                iArr4[i28] = iArr4[i28] - 1;
                i16 = i6;
                i30 = i7;
                i29 = i5;
                i20 = i38;
            }
            i28++;
            i18 <<= 1;
        }
    }

    public static q62 k(long j, long j2, al1 al1Var, int i2, int i3) {
        d dVar = (d) al1Var;
        dVar.O(1870371134);
        if ((i3 & 1) != 0) {
            j = ((de1) dVar.j(b.a)).b();
        }
        long j3 = j;
        if ((i3 & 2) != 0) {
            j2 = b.b(j3, dVar);
        }
        aw9 aw9Var = b.a;
        long jR = in7.r(kd1.a(((de1) dVar.j(aw9Var)).a(), 0.12f), ((de1) dVar.j(aw9Var)).c());
        long jA = ((de1) dVar.j(aw9Var)).a();
        r34.r(dVar);
        q62 q62Var = new q62(j3, j2, jR, kd1.a(jA, 0.38f));
        dVar.p(false);
        return q62Var;
    }

    public static final void l(View view) {
        view.getClass();
        Boolean bool = (Boolean) view.getTag(R.id.original_focusability);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (((View) view.getTag(R.id.accessibility_order_parent)) != null) {
            view.setTag(R.id.accessibility_order_parent, null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                l(childAt);
            }
        }
    }

    public static final int m(long j, long j2) {
        boolean z = ((int) (j & 4294967295L)) != 0;
        if (z != (((int) (4294967295L & j2)) != 0)) {
            return z ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32)));
    }

    public static void o(long j, hl7 hl7Var, dha[] dhaVarArr) {
        int i2;
        int iQ;
        while (true) {
            if (hl7Var.a() <= 1) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (hl7Var.a() == 0) {
                    i2 = -1;
                    break;
                }
                int iQ2 = hl7Var.q();
                i3 += iQ2;
                if (iQ2 != 255) {
                    i2 = i3;
                    break;
                }
            }
            int i4 = 0;
            do {
                if (hl7Var.a() == 0) {
                    i4 = -1;
                    break;
                } else {
                    iQ = hl7Var.q();
                    i4 += iQ;
                }
            } while (iQ == 255);
            int i5 = hl7Var.b + i4;
            if (i4 == -1 || i4 > hl7Var.a()) {
                hw6.u0();
                i5 = hl7Var.c;
            } else if (i2 == 4 && i4 >= 8) {
                int iQ3 = hl7Var.q();
                int iV = hl7Var.v();
                int iD = iV == 49 ? hl7Var.d() : 0;
                int iQ4 = hl7Var.q();
                if (iV == 47) {
                    hl7Var.B(1);
                }
                boolean z = iQ3 == 181 && (iV == 49 || iV == 47) && iQ4 == 3;
                if (iV == 49) {
                    z &= iD == 1195456820;
                }
                if (z) {
                    p(j, hl7Var, dhaVarArr);
                }
            }
            hl7Var.A(i5);
        }
    }

    public static void p(long j, hl7 hl7Var, dha[] dhaVarArr) {
        long j2;
        int iQ = hl7Var.q();
        if ((iQ & 64) != 0) {
            hl7Var.B(1);
            int i2 = (iQ & 31) * 3;
            int i3 = hl7Var.b;
            int length = dhaVarArr.length;
            int i4 = 0;
            while (i4 < length) {
                dha dhaVar = dhaVarArr[i4];
                hl7Var.A(i3);
                dhaVar.d(i2, hl7Var);
                if (j != C.TIME_UNSET) {
                    j2 = j;
                    dhaVar.c(j2, 1, i2, 0, null);
                } else {
                    j2 = j;
                }
                i4++;
                j = j2;
            }
        }
    }

    public static final void q(fm3 fm3Var, ul7 ul7Var) throws IOException {
        try {
            IOException iOException = null;
            for (ul7 ul7Var2 : fm3Var.g(ul7Var)) {
                try {
                    if (fm3Var.h(ul7Var2).c) {
                        q(fm3Var, ul7Var2);
                    }
                    fm3Var.d(ul7Var2);
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static void r(View view, List list) {
        view.getClass();
        if (!CollectionsKt.H(list, view.getTag(R.id.view_tag_native_id))) {
            if (view.getTag(R.id.original_focusability) == null) {
                view.setTag(R.id.original_focusability, Boolean.valueOf(view.isFocusable()));
            }
            view.setFocusable(false);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                r(childAt, list);
            }
        }
    }

    public static final WritableMap s(e53 e53Var) {
        e53Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("top", jr0.S(e53Var.a));
        writableMapCreateMap.putDouble(TtmlNode.RIGHT, jr0.S(e53Var.b));
        writableMapCreateMap.putDouble("bottom", jr0.S(e53Var.c));
        writableMapCreateMap.putDouble(TtmlNode.LEFT, jr0.S(e53Var.d));
        return writableMapCreateMap;
    }

    public static final void t(StringBuilder sb, StringBuilder sb2, int i2) {
        if (i2 < 10) {
            sb.append('0');
        }
        sb2.append(i2);
    }

    public static final gr3 u(rj9 rj9Var, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return ((i2 == 0 || i2 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? rj9Var : new o41(i2, rj9Var, coroutineContext, bufferOverflow);
    }

    public static final xab v(Fragment fragment, Class cls) {
        Fragment parentFragment = fragment.getParentFragment();
        if (parentFragment == null) {
            return null;
        }
        ebb viewModelStore = parentFragment.getViewModelStore();
        bbb defaultViewModelProviderFactory = parentFragment.getDefaultViewModelProviderFactory();
        cw1 defaultViewModelCreationExtras = parentFragment.getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        c81 c81VarA = wq8.a(cls);
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName != null) {
            return pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        }
        zg0.p("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public static final float w(ep5 ep5Var, boolean z, long j) {
        long jC = lu0.c(mm9.d(j), mm9.b(j));
        float fSqrt = ((float) Math.sqrt((vc7.c(jC) * vc7.c(jC)) + (vc7.b(jC) * vc7.b(jC)))) / 2.0f;
        return z ? ep5Var.G(10.0f) + fSqrt : fSqrt;
    }

    public static final int x(int i2) {
        return i2 % 2 == 0 ? 2 : 1;
    }

    public static final int y(View view) {
        view.getClass();
        return x(view.getId());
    }

    public static int[] z(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i2 = iIndexOf5 + 2;
        if (i2 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i2) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public abstract e94 I(String str, Function1 function1);

    public abstract Object n();
}
