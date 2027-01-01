package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.util.TypedValue;
import android.widget.EdgeEffect;
import androidx.compose.ui.graphics.a;
import androidx.compose.ui.graphics.b;
import androidx.compose.ui.platform.i;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.zzcy;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.facebook.g0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.g;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import com.newleaf.app.android.victor.webReward.PrimaryTabParams;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class jna {
    public static final Class[] a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final byte[] b = {0, 0, 0, 1};
    public static final float[] c = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object d = new Object();
    public static int[] e = new int[10];
    public static final int[] f = {R.attr.colorPrimary};
    public static final int[] g = {R.attr.colorPrimaryVariant};

    public static final boolean A(byte[] bArr, int... iArr) {
        if (bArr.length >= iArr.length) {
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if ((bArr[i2] & 255) == iArr[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    public static final Bundle B(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        zg0.p(yz0.h("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }

    public static final Bundle C(Bundle bundle, String str) {
        return bundle.getBundle(str);
    }

    public static final ArrayList D(Bundle bundle) {
        return bundle.getStringArrayList("classes_to_restore");
    }

    public static final bm6 E(bm6 bm6Var, Function1 function1) {
        bm6Var.getClass();
        function1.getClass();
        return bm6Var.w(new a(function1, i.a));
    }

    public static bm6 F(bm6 bm6Var, zg9 zg9Var, int i2) {
        long j = sia.b;
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            zg9Var = sa2.f4106h;
        }
        zg9 zg9Var2 = zg9Var;
        boolean z = (i2 & 4096) == 0;
        long j2 = qb4.a;
        bm6Var.getClass();
        zg9Var2.getClass();
        return bm6Var.w(new b(j, zg9Var2, z, j2, j2, i.a));
    }

    public static int G(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static final boolean H(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static boolean I() {
        g gVar;
        WeakReference weakReference = g.q;
        if (weakReference == null || (gVar = (g) weakReference.get()) == null || !gVar.isShowing()) {
            return false;
        }
        Context context = gVar.m;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        return activity == null || !activity.isDestroyed();
    }

    public static void J(Context context, String str, String str2, String str3, int i2, String str4, String str5, int i3, int i4, String str6, boolean z, boolean z2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(context, (Class<?>) ComicActivity.class);
        intent.putExtra("book_id", str2);
        intent.putExtra("chapter_id", str3);
        intent.putExtra("play_trace_id", str5);
        intent.putExtra("report_info", str4);
        intent.putExtra("page_from", str);
        intent.putExtra("shelf_id", i2);
        intent.putExtra("hall_data_id", i3);
        intent.putExtra("first_channel_id", i4);
        intent.putExtra("second_channel_id", str6);
        intent.putExtra("fixed_chapter", z);
        intent.putExtra("is_from_deeplink", z2);
        context.startActivity(intent);
    }

    public static long K(long... jArr) {
        xz8.i(jArr.length > 0);
        long j = jArr[0];
        for (int i2 = 1; i2 < jArr.length; i2++) {
            long j2 = jArr[i2];
            if (j2 > j) {
                j = j2;
            }
        }
        return j;
    }

    public static TypedArray L(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        e(context, attributeSet, i2, i3);
        k(context, attributeSet, iArr, i2, i3, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
    }

    public static jw M(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        e(context, attributeSet, i2, i3);
        k(context, attributeSet, iArr, i2, i3, iArr2);
        return new jw(context, context.obtainStyledAttributes(attributeSet, iArr, i2, i3));
    }

    public static float P(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d53.c(edgeEffect, f2, f3);
        }
        c53.a(edgeEffect, f2, f3);
        return f2;
    }

    public static ku6 V(int i2, int i3, byte[] bArr) {
        boolean z;
        boolean z2;
        int i4 = 2;
        b31 b31Var = new b31(i2 + 2, i3, 5, bArr);
        b31Var.t(4);
        int i5 = b31Var.i(3);
        b31Var.s();
        int i6 = b31Var.i(2);
        boolean zH = b31Var.h();
        int i7 = b31Var.i(5);
        int i8 = 0;
        int i9 = 0;
        while (true) {
            z = true;
            if (i8 >= 32) {
                break;
            }
            if (b31Var.h()) {
                i9 |= 1 << i8;
            }
            i8++;
        }
        int i10 = i9;
        int[] iArr = new int[6];
        for (int i11 = 0; i11 < 6; i11++) {
            iArr[i11] = b31Var.i(8);
        }
        int i12 = b31Var.i(8);
        int i13 = 0;
        for (int i14 = 0; i14 < i5; i14++) {
            if (b31Var.h()) {
                i13 += 89;
            }
            if (b31Var.h()) {
                i13 += 8;
            }
        }
        b31Var.t(i13);
        if (i5 > 0) {
            b31Var.t((8 - i5) * 2);
        }
        b31Var.m();
        int iM = b31Var.m();
        if (iM == 3) {
            b31Var.s();
        }
        int iM2 = b31Var.m();
        int iM3 = b31Var.m();
        if (b31Var.h()) {
            int iM4 = b31Var.m();
            int iM5 = b31Var.m();
            int iM6 = b31Var.m();
            int iM7 = b31Var.m();
            if (iM != 1 && iM != 2) {
                i4 = 1;
            }
            int i15 = iM == 1 ? 2 : 1;
            iM2 = do3.a(iM4, iM5, i4, iM2);
            iM3 = do3.a(iM6, iM7, i15, iM3);
        }
        b31Var.m();
        b31Var.m();
        int iM8 = b31Var.m();
        for (int i16 = b31Var.h() ? 0 : i5; i16 <= i5; i16++) {
            b31Var.m();
            b31Var.m();
            b31Var.m();
        }
        b31Var.m();
        b31Var.m();
        b31Var.m();
        b31Var.m();
        b31Var.m();
        b31Var.m();
        if (b31Var.h() && b31Var.h()) {
            int i17 = 0;
            while (true) {
                int i18 = 4;
                if (i17 >= 4) {
                    break;
                }
                int i19 = 0;
                while (i19 < 6) {
                    if (b31Var.h()) {
                        int iMin = Math.min(64, 1 << ((i17 << 1) + i18));
                        if (i17 > 1) {
                            b31Var.n();
                        }
                        for (int i20 = 0; i20 < iMin; i20++) {
                            b31Var.n();
                        }
                    } else {
                        b31Var.m();
                    }
                    i19 += i17 == 3 ? 3 : 1;
                    i18 = 4;
                }
                i17++;
            }
        }
        b31Var.t(2);
        if (b31Var.h()) {
            b31Var.t(8);
            b31Var.m();
            b31Var.m();
            b31Var.s();
        }
        int i21 = 0;
        int[] iArr2 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i22 = -1;
        int i23 = -1;
        for (int iM9 = b31Var.m(); i21 < iM9; iM9 = iM9) {
            if (i21 == 0 || !b31Var.h()) {
                z2 = z;
                int iM10 = b31Var.m();
                int iM11 = b31Var.m();
                int[] iArr3 = new int[iM10];
                for (int i24 = 0; i24 < iM10; i24++) {
                    iArr3[i24] = b31Var.m() + 1;
                    b31Var.s();
                }
                int[] iArr4 = new int[iM11];
                for (int i25 = 0; i25 < iM11; i25++) {
                    iArr4[i25] = b31Var.m() + 1;
                    b31Var.s();
                }
                i22 = iM10;
                i23 = iM11;
                iArrCopyOf = iArr4;
                iArr2 = iArr3;
            } else {
                z2 = z;
                int i26 = i22 + i23;
                int iM12 = (1 - ((b31Var.h() ? 1 : 0) * 2)) * (b31Var.m() + 1);
                int i27 = i26 + 1;
                boolean[] zArr = new boolean[i27];
                for (int i28 = 0; i28 <= i26; i28++) {
                    if (b31Var.h()) {
                        zArr[i28] = z2;
                    } else {
                        zArr[i28] = b31Var.h();
                    }
                }
                int[] iArr5 = new int[i27];
                int[] iArr6 = new int[i27];
                int i29 = 0;
                for (int i30 = i23 - 1; i30 >= 0; i30--) {
                    int i31 = iArrCopyOf[i30] + iM12;
                    if (i31 < 0 && zArr[i22 + i30]) {
                        iArr5[i29] = i31;
                        i29++;
                    }
                }
                if (iM12 < 0 && zArr[i26]) {
                    iArr5[i29] = iM12;
                    i29++;
                }
                int i32 = i29;
                int[] iArr7 = iArr2;
                for (int i33 = 0; i33 < i22; i33++) {
                    int i34 = iArr7[i33] + iM12;
                    if (i34 < 0 && zArr[i33]) {
                        iArr5[i32] = i34;
                        i32++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i32);
                int i35 = 0;
                for (int i36 = i22 - 1; i36 >= 0; i36--) {
                    int i37 = iArr7[i36] + iM12;
                    if (i37 > 0 && zArr[i36]) {
                        iArr6[i35] = i37;
                        i35++;
                    }
                }
                if (iM12 > 0 && zArr[i26]) {
                    iArr6[i35] = iM12;
                    i35++;
                }
                int i38 = i35;
                for (int i39 = 0; i39 < i23; i39++) {
                    int i40 = iArrCopyOf[i39] + iM12;
                    if (i40 > 0 && zArr[i22 + i39]) {
                        iArr6[i38] = i40;
                        i38++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr6, i38);
                i22 = i32;
                i23 = i38;
                iArr2 = iArrCopyOf2;
            }
            i21++;
            z = z2;
            iM8 = iM8;
        }
        int i41 = iM8;
        if (b31Var.h()) {
            for (int i42 = 0; i42 < b31Var.m(); i42++) {
                b31Var.t(i41 + 5);
            }
        }
        b31Var.t(2);
        float f2 = 1.0f;
        if (b31Var.h()) {
            if (b31Var.h()) {
                int i43 = b31Var.i(8);
                if (i43 == 255) {
                    int i44 = b31Var.i(16);
                    int i45 = b31Var.i(16);
                    if (i44 != 0 && i45 != 0) {
                        f2 = i44 / i45;
                    }
                } else if (i43 < 17) {
                    f2 = c[i43];
                } else {
                    hw6.u0();
                }
            }
            if (b31Var.h()) {
                b31Var.s();
            }
            if (b31Var.h()) {
                b31Var.t(4);
                if (b31Var.h()) {
                    b31Var.t(24);
                }
            }
            if (b31Var.h()) {
                b31Var.m();
                b31Var.m();
            }
            b31Var.s();
            if (b31Var.h()) {
                iM3 *= 2;
            }
        }
        return new ku6(i6, zH, i7, i10, iArr, i12, iM2, iM3, f2);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:66:0x010d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0121  */
    /* JADX WARN: Code duplicated, block: B:70:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x012e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0132  */
    /* JADX WARN: Code duplicated, block: B:77:0x0138  */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    /* JADX WARN: Code duplicated, block: B:88:0x0166  */
    /* JADX WARN: Code duplicated, block: B:92:0x0179  */
    /* JADX WARN: Code duplicated, block: B:94:0x017d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0182  */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0127, please report this as an issue */
    public static pu6 W(int i2, int i3, byte[] bArr) {
        int iM;
        boolean zH;
        int i4;
        int iM2;
        boolean z;
        boolean zH2;
        int i5;
        int iA;
        int iA2;
        float f2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        b31 b31Var = new b31(i2 + 1, i3, 5, bArr);
        int i11 = b31Var.i(8);
        int i12 = b31Var.i(8);
        int i13 = b31Var.i(8);
        int iM3 = b31Var.m();
        if (i11 == 100 || i11 == 110 || i11 == 122 || i11 == 244 || i11 == 44 || i11 == 83 || i11 == 86 || i11 == 118 || i11 == 128 || i11 == 138) {
            iM = b31Var.m();
            zH = iM == 3 ? b31Var.h() : false;
            b31Var.m();
            b31Var.m();
            b31Var.s();
            if (b31Var.h()) {
                int i14 = iM != 3 ? 8 : 12;
                int i15 = 0;
                while (i15 < i14) {
                    if (b31Var.h()) {
                        int i16 = i15 < 6 ? 16 : 64;
                        int iN = 8;
                        int i17 = 8;
                        for (int i18 = 0; i18 < i16; i18++) {
                            if (iN != 0) {
                                iN = ((b31Var.n() + i17) + 256) % 256;
                            }
                            if (iN != 0) {
                                i17 = iN;
                            }
                        }
                    }
                    i15++;
                }
            }
        } else {
            iM = 1;
            zH = false;
        }
        int iM4 = b31Var.m() + 4;
        int iM5 = b31Var.m();
        if (iM5 != 0) {
            if (iM5 == 1) {
                boolean zH3 = b31Var.h();
                b31Var.n();
                b31Var.n();
                i4 = 16;
                long jM = b31Var.m();
                b31Var = b31Var;
                for (int i19 = 0; i19 < jM; i19++) {
                    b31Var.m();
                }
                z = zH3;
                iM2 = 0;
            } else {
                i4 = 16;
                iM2 = 0;
            }
            b31Var.m();
            b31Var.s();
            int iM6 = b31Var.m() + 1;
            int iM7 = b31Var.m() + 1;
            zH2 = b31Var.h();
            i5 = 2 - (zH2 ? 1 : 0);
            int i20 = iM7 * i5;
            if (!zH2) {
                b31Var.s();
            }
            b31Var.s();
            iA = iM6 * 16;
            iA2 = i20 * 16;
            if (b31Var.h()) {
                int iM8 = b31Var.m();
                int iM9 = b31Var.m();
                int iM10 = b31Var.m();
                int iM11 = b31Var.m();
                if (iM == 0) {
                    i10 = 1;
                } else {
                    if (iM == 3) {
                        i9 = 1;
                    } else {
                        i9 = 2;
                    }
                    i5 *= iM != 1 ? 1 : 2;
                    i10 = i9;
                }
                int i21 = i5;
                iA = do3.a(iM8, iM9, i10, iA);
                iA2 = do3.a(iM10, iM11, i21, iA2);
            } else {
                i12 = i12;
            }
            int i22 = iA;
            f2 = 1.0f;
            if (b31Var.h() && b31Var.h()) {
                i6 = b31Var.i(8);
                if (i6 == 255) {
                    int i23 = i4;
                    i7 = b31Var.i(i23);
                    i8 = b31Var.i(i23);
                    if (i7 != 0 && i8 != 0) {
                        f2 = i7 / i8;
                    }
                } else if (i6 < 17) {
                    f2 = c[i6];
                } else {
                    hw6.u0();
                }
            }
            return new pu6(i11, i12, i13, iM3, i22, iA2, f2, zH, zH2, iM4, iM5, iM2, z);
        }
        iM2 = b31Var.m() + 4;
        i4 = 16;
        z = false;
        b31Var.m();
        b31Var.s();
        int iM12 = b31Var.m() + 1;
        int iM13 = b31Var.m() + 1;
        zH2 = b31Var.h();
        i5 = 2 - (zH2 ? 1 : 0);
        int i24 = iM13 * i5;
        if (!zH2) {
            b31Var.s();
        }
        b31Var.s();
        iA = iM12 * 16;
        iA2 = i24 * 16;
        if (b31Var.h()) {
            int iM14 = b31Var.m();
            int iM15 = b31Var.m();
            int iM16 = b31Var.m();
            int iM17 = b31Var.m();
            if (iM == 0) {
                i10 = 1;
            } else {
                if (iM == 3) {
                    i9 = 1;
                } else {
                    i9 = 2;
                }
                i5 *= iM != 1 ? 1 : 2;
                i10 = i9;
            }
            int i25 = i5;
            iA = do3.a(iM14, iM15, i10, iA);
            iA2 = do3.a(iM16, iM17, i25, iA2);
        } else {
            i12 = i12;
        }
        int i26 = iA;
        f2 = 1.0f;
        if (b31Var.h()) {
            i6 = b31Var.i(8);
            if (i6 == 255) {
                int i27 = i4;
                i7 = b31Var.i(i27);
                i8 = b31Var.i(i27);
                if (i7 != 0) {
                    f2 = i7 / i8;
                }
            } else if (i6 < 17) {
                f2 = c[i6];
            } else {
                hw6.u0();
            }
        }
        return new pu6(i11, i12, i13, iM3, i26, iA2, f2, zH, zH2, iM4, iM5, iM2, z);
    }

    public static int X(InputStream inputStream, int i2, byte[] bArr) throws IOException {
        inputStream.getClass();
        int i3 = 0;
        if (i2 < 0) {
            l2c.i("len is negative");
            return 0;
        }
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 == -1) {
                break;
            }
            i3 += i4;
        }
        return i3;
    }

    public static long Y(hl7 hl7Var, int i2, int i3) {
        hl7Var.A(i2);
        if (hl7Var.a() < 5) {
            return C.TIME_UNSET;
        }
        int iD = hl7Var.d();
        if ((8388608 & iD) != 0 || ((2096896 & iD) >> 8) != i3 || (iD & 32) == 0 || hl7Var.q() < 7 || hl7Var.a() < 7 || (hl7Var.q() & 16) != 16) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        hl7Var.c(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static void Z(String str, double d2) {
        Bundle bundle = new Bundle();
        bundle.putDouble("value", d2);
        bundle.putString("currency", AppConstants.CURRENCY_TYPE);
        FirebaseAnalytics firebaseAnalyticsB = ap3.b();
        if (firebaseAnalyticsB != null) {
            firebaseAnalyticsB.a.zza(str, bundle);
        }
    }

    public static final long a(float f2, float f3) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f3)) & 4294967295L) | (Float.floatToIntBits(f2) << 32);
        int i2 = f1b.c;
        return jFloatToIntBits;
    }

    public static void a0(AdValue adValue) {
        String str;
        double dC;
        boolean z;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        adValue.getClass();
        int precisionType = adValue.getPrecisionType();
        if (precisionType == 0) {
            str = "UNKNOWN";
        } else if (precisionType == 1) {
            str = "ESTIMATED";
        } else if (precisionType != 2) {
            str = precisionType != 4 ? "Invalid" : "PRECISE";
        } else {
            str = "PUBLISHER_PROVIDED";
        }
        try {
            double valueMicros = adValue.getValueMicros() / 1000000.0d;
            Bundle bundle = new Bundle();
            bundle.putDouble("value", valueMicros);
            bundle.putString("currency", AppConstants.CURRENCY_TYPE);
            bundle.putString("precisionType", str);
            FirebaseAnalytics firebaseAnalyticsB = ap3.b();
            if (firebaseAnalyticsB != null) {
                firebaseAnalyticsB.a.zza("Ad_Impression_Revenue", bundle);
            }
            Lazy lazy = s2b.a;
            try {
                g58 g58VarK = s2b.k();
                String str2 = "admob_ad_Revenue_total_cache_" + xxa.a.A();
                g58VarK.getClass();
                dC = g58VarK.c().c(str2);
            } catch (Exception unused) {
                dC = 0.0d;
            }
            double d2 = dC + valueMicros;
            Lazy lazy2 = s2b.a;
            try {
                z = true;
                try {
                    zBooleanValue = s2b.k().a("admob_ad_revenue_total_0005_" + xxa.a.A(), false).booleanValue();
                } catch (Exception unused2) {
                    zBooleanValue = false;
                }
            } catch (Exception unused3) {
                z = true;
            }
            if (!zBooleanValue && d2 >= 0.005d) {
                Z("Total_Ads_Revenue_0005", d2);
                Lazy lazy3 = s2b.a;
                s2b.A(z);
            }
            Lazy lazy4 = s2b.a;
            try {
                zBooleanValue2 = s2b.k().a("admob_ad_revenue_total_001_" + xxa.a.A(), false).booleanValue();
            } catch (Exception unused4) {
                zBooleanValue2 = false;
            }
            if (!zBooleanValue2 && d2 >= 0.01d) {
                Z("Total_Ads_Revenue_001", d2);
                Lazy lazy5 = s2b.a;
                s2b.B(z);
            }
            if (d2 >= 0.05d) {
                Z("Total_Ads_Revenue_005", d2);
                Lazy lazy6 = s2b.a;
                s2b.A(false);
                s2b.B(false);
                s2b.r(0.0d);
            } else {
                Lazy lazy7 = s2b.a;
                s2b.r(d2);
            }
            rv.r("AdImpressionReportUtils", "reportAdImpressionRevenueWithFirebase:  currentImpressionRevenue = " + valueMicros + " cacheRevenueValue = " + dC + " totalRevenueValue = " + d2 + " ");
        } catch (Exception e2) {
            e2.printStackTrace();
            rv.r("AdImpressionReportUtils", "reportAdImpressionRevenueWithFirebase:  Exception = " + e2 + " ");
        }
    }

    public static final boolean b(Object obj) {
        if (obj instanceof ep9) {
            ep9 ep9Var = (ep9) obj;
            if (ep9Var.getPolicy() == s62.c || ep9Var.getPolicy() == ck6.e || ep9Var.getPolicy() == s57.d) {
                Object value = ep9Var.getValue();
                if (value == null) {
                    return true;
                }
                return b(value);
            }
        } else if (!(obj instanceof x44) || !(obj instanceof Serializable)) {
            for (int i2 = 0; i2 < 7; i2++) {
                if (a[i2].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b0() {
        VersionInfo version = MobileAds.getVersion();
        version.getClass();
        VersionInfo versionInfo = new VersionInfo(1, 2, 0);
        return version.getMajorVersion() > versionInfo.getMajorVersion() || (version.getMajorVersion() == versionInfo.getMajorVersion() && (version.getMinorVersion() > versionInfo.getMinorVersion() || (version.getMinorVersion() == versionInfo.getMinorVersion() && version.getMicroVersion() >= versionInfo.getMicroVersion())));
    }

    public static void c(String str, boolean z) {
        if (z) {
            return;
        }
        zg0.p(str);
    }

    public static void c0(Context context, NoticeDetail noticeDetail) {
        context.getClass();
        noticeDetail.getClass();
        if (noticeDetail.getType() != 4 || noticeDetail.getVer_force() != 1) {
            g gVar = new g(context, noticeDetail);
            HashMap map = nk2.a;
            nk2.a(gVar.f4557h).a(gVar);
            return;
        }
        Activity activity = os6.a.c;
        RstvAuthActivity rstvAuthActivity = null;
        RstvAuthActivity rstvAuthActivity2 = activity instanceof RstvAuthActivity ? (RstvAuthActivity) activity : null;
        if (rstvAuthActivity2 != null && !rstvAuthActivity2.isFinishing() && !rstvAuthActivity2.isDestroyed()) {
            rstvAuthActivity = rstvAuthActivity2;
        }
        if (rstvAuthActivity != null) {
            context = rstvAuthActivity;
        }
        new g(context, noticeDetail).show();
    }

    public static void d(boolean z) {
        if (z) {
            return;
        }
        gx8.c();
    }

    public static final String d0(Object obj) {
        StringBuilder sbM = do3.m(obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName(), '@');
        sbM.append(String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1)));
        return sbM.toString();
    }

    public static void e(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.i0, i2, i3);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                l(context, g, "Theme.MaterialComponents");
            }
        }
        l(context, f, "Theme.AppCompat");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
    
        if (r3.equals("none") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0033, code lost:
    
        if (r3.equals("repeat") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0036, code lost:
    
        return r0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.yzb e0(java.lang.String r3) {
        /*
            b69 r0 = defpackage.b69.u
            b69 r1 = defpackage.b69.w
            if (r3 == 0) goto L4f
            int r2 = r3.hashCode()
            switch(r2) {
                case -1881872635: goto L43;
                case -1364013995: goto L37;
                case -934531685: goto L2d;
                case 3387192: goto L24;
                case 94852023: goto L1a;
                case 951526612: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L4f
        Le:
            java.lang.String r0 = "contain"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L17
            goto L4f
        L17:
            b69 r3 = defpackage.b69.z
            return r3
        L1a:
            java.lang.String r0 = "cover"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L23
            goto L4f
        L23:
            return r1
        L24:
            java.lang.String r2 = "none"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L36
            goto L4f
        L2d:
            java.lang.String r2 = "repeat"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L36
            goto L4f
        L36:
            return r0
        L37:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L40
            goto L4f
        L40:
            b69 r3 = defpackage.b69.x
            return r3
        L43:
            java.lang.String r0 = "stretch"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
            goto L4f
        L4c:
            b69 r3 = defpackage.b69.C
            return r3
        L4f:
            if (r3 == 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid resize mode: '"
            r0.<init>(r2)
            r0.append(r3)
            java.lang.String r3 = "'"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "ReactNative"
            defpackage.xi3.o(r0, r3)
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jna.e0(java.lang.String):yzb");
    }

    public static void f(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            kd4.l();
        }
    }

    public static int f0(byte[] bArr, int i2) {
        int i3;
        synchronized (d) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                while (true) {
                    if (i4 >= i2 - 2) {
                        i4 = i2;
                        break;
                    }
                    try {
                        if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                            break;
                        }
                        i4++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i4 < i2) {
                    int[] iArr = e;
                    if (iArr.length <= i5) {
                        e = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    e[i5] = i4;
                    i4 += 3;
                    i5++;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = e[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i3 - i6);
        }
        return i3;
    }

    public static void g(Bundle bundle) {
        if (bundle != null) {
            try {
                String string = bundle.getString("home_primary_route_message_id");
                if (string != null && string.length() != 0) {
                    Parcelable parcelable = bundle.getParcelable("PrimaryTabParams");
                    LiveEventBus.get(EventBusConfigKt.EVENT_WEB_JUMP_PRIMARY_TAB, PrimaryTabParams.class).post(parcelable instanceof PrimaryTabParams ? (PrimaryTabParams) parcelable : null);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                zy5 zy5Var = zy5.a;
                yz0.D("WebPageRouteManager(), checkRoute exception-->", e2);
            }
        }
    }

    public static void g0(zzjd zzjdVar, BillingResult billingResult, icc iccVar, int i2, int i3) {
        int i4 = zzcy.zza;
        ((y8c) iccVar).b(zzcy.zzb(zzjdVar, i2, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i3);
    }

    public static void h(boolean z) {
        if (z) {
            return;
        }
        g0.e();
    }

    public static void i(Object obj) {
        if (obj != null) {
            return;
        }
        g0.e();
    }

    public static void j(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.h(str);
    }

    public static void k(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.i0, i2, i3);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            int length = iArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i4], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i4++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return;
        }
        zg0.p("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    public static void l(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i2)) {
                typedArrayObtainStyledAttributes.recycle();
                zg0.p(yz0.h("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void m(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static final boolean n(Bundle bundle, String str) {
        return bundle.containsKey(str);
    }

    public static final boolean q(String str, String str2) {
        str.getClass();
        if (Intrinsics.b(str, str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i2 >= str.length()) {
                    if (i3 != 0) {
                        break;
                    }
                    return Intrinsics.b(StringsKt.x0(str.substring(1, str.length() - 1)).toString(), str2);
                }
                char cCharAt = str.charAt(i2);
                int i5 = i4 + 1;
                if (i4 == 0 && cCharAt != '(') {
                    break;
                }
                if (cCharAt == '(') {
                    i3++;
                } else if (cCharAt == ')' && (i3 = i3 - 1) == 0 && i4 != str.length() - 1) {
                    break;
                }
                i2++;
                i4 = i5;
            }
        }
        return false;
    }

    public static int r(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        h(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            m(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            m(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            m(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    m(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    public static Object s(Object obj, Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable unused) {
            Class superclass = cls.getSuperclass();
            if (superclass == null) {
                return null;
            }
            return s(obj, superclass, str);
        }
    }

    public static Object t(Object obj, String[] strArr) {
        if (strArr.length == 0) {
            return null;
        }
        for (String str : strArr) {
            obj = s(obj, obj.getClass(), str);
            if (obj == null) {
                return null;
            }
        }
        return obj;
    }

    public static final String u(Collection collection) {
        collection.getClass();
        return !collection.isEmpty() ? zy9.b(CollectionsKt.U(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static long v(byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9) {
        return ((((long) b3) & 255) << 48) | ((((long) b2) & 255) << 56) | ((((long) b4) & 255) << 40) | ((((long) b5) & 255) << 32) | ((((long) b6) & 255) << 24) | ((((long) b7) & 255) << 16) | ((((long) b8) & 255) << 8) | (((long) b9) & 255);
    }

    public static final long w(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.getClass();
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static float x(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d53.b(edgeEffect);
        }
        return 0.0f;
    }

    public static com.newleaf.app.android.victor.manager.i y() {
        return com.newleaf.app.android.victor.manager.i.e;
    }

    public static final boolean z(byte[] bArr, int... iArr) {
        if (bArr.length >= iArr.length + 8) {
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if ((bArr[8 + i2] & 255) == iArr[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    public void U(List list) {
        list.getClass();
    }

    public Metadata o(zj6 zj6Var) {
        ByteBuffer byteBuffer = zj6Var.d;
        byteBuffer.getClass();
        d(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (zj6Var.e(Integer.MIN_VALUE)) {
            return null;
        }
        return p(zj6Var, byteBuffer);
    }

    public abstract Metadata p(zj6 zj6Var, ByteBuffer byteBuffer);

    public void N() {
    }

    public void O() {
    }

    public void Q(b17 b17Var) {
    }

    public void S(b17 b17Var) {
    }

    public void T(ProductDetails productDetails) {
    }

    public void R(b17 b17Var, List list) {
    }
}
