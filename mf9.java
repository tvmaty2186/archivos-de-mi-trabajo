package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.i;
import androidx.fragment.app.w;
import com.android.billingclient.api.DeveloperProvidedBillingDetails;
import com.android.billingclient.api.DeveloperProvidedBillingListener;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import com.facebook.appevents.h;
import com.facebook.appevents.k;
import com.facebook.g;
import com.facebook.internal.t0;
import com.facebook.j0;
import com.facebook.y0;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzob;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.internal.measurement.zzpl;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.ToastDialog;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import io.bidmachine.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import io.bidmachine.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class mf9 implements jz5, xp1, x35, gi3, DeveloperProvidedBillingListener, gp5, hwb, zzb, ycc {
    public static final mf9 b = new mf9(0);
    public static final long[] c = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};
    public static final mf9 d = new mf9(1);
    public static final mf9 e = new mf9(2);
    public static final mf9 f = new mf9(3);
    public final /* synthetic */ int a;

    public mf9() {
        this.a = 5;
        new LinkedHashSet(20);
    }

    public static dw5 d(cw5 cw5Var, m10 m10Var) {
        IOException iOException = (IOException) m10Var.c;
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException)) {
            return null;
        }
        int i2 = ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode;
        if (i2 != 403 && i2 != 404 && i2 != 410 && i2 != 416 && i2 != 500 && i2 != 503) {
            return null;
        }
        if (cw5Var.a(1)) {
            return new dw5(1, 300000L);
        }
        if (cw5Var.a(2)) {
            return new dw5(2, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        }
        return null;
    }

    public static int e(int i2) {
        if (i2 == 20) {
            return 63750;
        }
        if (i2 == 30) {
            return 2250000;
        }
        switch (i2) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i2) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        gx8.c();
                        return 0;
                }
        }
    }

    public static long j(m10 m10Var) {
        IOException iOException = (IOException) m10Var.c;
        return ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? C.TIME_UNSET : Math.min((m10Var.b - 1) * 1000, 5000);
    }

    public static void k(Context context, String str, String str2, String str3, int i2, String str4, String str5, int i3, int i4, String str6, boolean z, boolean z2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(context, (Class<?>) NovelActivity.class);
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

    public static void m(Context context, String str, Function1 function1, int i2) {
        int i3 = EarnRewardsActivity.H;
        boolean z = (i2 & 4) == 0;
        int i4 = (i2 & 8) != 0 ? 0 : 1;
        if ((i2 & 16) != 0) {
            function1 = null;
        }
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) EarnRewardsActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("fromPlayerFloating", z);
        intent.putExtra("select_tab_index", i4);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (function1 != null) {
            function1.invoke(intent);
        }
        context.startActivity(intent);
    }

    public static void p(Activity activity, String str, int i2) {
        int i3 = EarnRewardsActivity.H;
        boolean z = (i2 & 4) == 0;
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) EarnRewardsActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("fromPlayerFloating", z);
        intent.putExtra("select_tab_index", 0);
        activity.startActivityForResult(intent, 0);
    }

    public static final void q(Context context, String str, String str2) {
        Set set = st1.a;
        if (set.contains(mf9.class)) {
            return;
        }
        try {
            context.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", "Unclassified");
            k kVar = new k(str, str2);
            j0 j0Var = j0.a;
            if (y0.c()) {
                kVar.d(bundle, "fb_mobile_activate_app");
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = k.c;
            if (g.i() == AppEventsLogger$FlushBehavior.EXPLICIT_ONLY || set.contains(kVar)) {
                return;
            }
            try {
                h.c(FlushReason.EXPLICIT);
            } catch (Throwable th) {
                st1.a(kVar, th);
            }
        } catch (Throwable th2) {
            st1.a(mf9.class, th2);
        }
    }

    public static final void s(String str, jf9 jf9Var, String str2) {
        Long l;
        Set set = st1.a;
        if (set.contains(mf9.class) || jf9Var == null) {
            return;
        }
        try {
            Long l2 = jf9Var.e;
            if (l2 == null) {
                l2 = 0L;
            }
            long jLongValue = l2.longValue();
            mf9 mf9Var = b;
            if (jLongValue < 0) {
                mf9Var.r();
                jLongValue = 0;
            }
            Long l3 = jf9Var.a;
            long jLongValue2 = (l3 == null || (l = jf9Var.b) == null) ? 0L : l.longValue() - l3.longValue();
            if (jLongValue2 < 0) {
                mf9Var.r();
                jLongValue2 = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", jf9Var.d);
            Locale locale = Locale.ROOT;
            int i2 = 0;
            if (!set.contains(mf9.class)) {
                int i3 = 0;
                while (true) {
                    try {
                        long[] jArr = c;
                        if (i3 >= 19 || jArr[i3] >= jLongValue) {
                            break;
                        } else {
                            i3++;
                        }
                    } catch (Throwable th) {
                        st1.a(mf9.class, th);
                    }
                }
                i2 = i3;
            }
            bundle.putString("fb_mobile_time_between_sessions", String.format(locale, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1)));
            hq9 hq9Var = jf9Var.f;
            bundle.putString("fb_mobile_launch_source", hq9Var != null ? hq9Var.toString() : "Unclassified");
            Long l4 = jf9Var.b;
            bundle.putLong("_logTime", (l4 != null ? l4.longValue() : 0L) / 1000);
            k kVar = new k(str, str2);
            double d2 = jLongValue2 / 1000.0d;
            j0 j0Var = j0.a;
            if (!y0.c() || st1.a.contains(kVar)) {
                return;
            }
            try {
                k.f(kVar, "fb_mobile_deactivate_app", Double.valueOf(d2), bundle, false, j8.b());
            } catch (Throwable th2) {
                st1.a(kVar, th2);
            }
        } catch (Throwable th3) {
            st1.a(mf9.class, th3);
        }
    }

    public static void t(w wVar, String str, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        long j = (i3 & 16) != 0 ? 3300L : 3000L;
        boolean z = (i3 & 32) == 0;
        int i4 = (i3 & 64) == 0 ? R.layout.toast_novel_vip_expired : 0;
        wVar.getClass();
        str.getClass();
        try {
            if (!wVar.N() && !wVar.J) {
                ToastDialog toastDialog = new ToastDialog();
                Bundle bundle = new Bundle();
                bundle.putInt("key_toast_icon", i2);
                bundle.putString("key_toast_msg", str);
                bundle.putInt("key_toast_margin_bottom", -1);
                bundle.putLong("key_toast_duration", j);
                bundle.putBoolean("key_toast_centered", z);
                bundle.putInt("key_toast_layout", i4);
                toastDialog.setArguments(bundle);
                toastDialog.show(wVar, "ToastDialog");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // defpackage.i1c
    public /* synthetic */ Object a() {
        return new s6c("StandardIntegrity");
    }

    @Override // defpackage.gp5
    public int b() {
        return 2;
    }

    @Override // defpackage.gp5
    public void c(e eVar, long j, lj4 lj4Var, boolean z, boolean z2) {
        lj4Var.getClass();
        i iVar = eVar.C;
        iVar.f.W(f.A, iVar.f.N(j), lj4Var, true, z2);
    }

    @Override // defpackage.gi3
    public void endTracks() {
        throw new UnsupportedOperationException();
    }

    public int f(int i2) {
        return i2 == 7 ? 6 : 3;
    }

    @Override // defpackage.xp1
    public long g(long j, long j2) {
        float fMin = Math.min(mm9.d(j2) / mm9.d(j), mm9.b(j2) / mm9.b(j));
        return bxb.a(fMin, fMin);
    }

    @Override // defpackage.gi3
    public void h(n99 n99Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gp5
    public void i(fp5 fp5Var) {
        ((ua9) fp5Var).getClass();
    }

    @Override // defpackage.gp5
    public Object l(fp5 fp5Var) {
        ua9 ua9Var = (ua9) fp5Var;
        ua9Var.getClass();
        return ua9Var;
    }

    @Override // defpackage.gp5
    public boolean n(e eVar) {
        ta9 ta9VarC;
        eVar.getClass();
        ua9 ua9VarC = sa2.C(eVar);
        boolean z = false;
        if (ua9VarC != null && (ta9VarC = ua9VarC.c()) != null && ta9VarC.c) {
            z = true;
        }
        return !z;
    }

    @Override // com.android.billingclient.api.DeveloperProvidedBillingListener
    public void onUserSelectedDeveloperBilling(DeveloperProvidedBillingDetails developerProvidedBillingDetails) {
        developerProvidedBillingDetails.getClass();
        opb.e().g("developerProvideBilling", new b17(0, null, developerProvidedBillingDetails.getLinkUri()));
    }

    public void r() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            g gVar = t0.d;
            g.o(LoggingBehavior.APP_EVENTS, "mf9", "Clock skew detected");
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // defpackage.gi3
    /* JADX INFO: renamed from: track */
    public dha mo564track(int i2, int i3) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:396:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad A[EDGE_INSN: B:52:0x00ad->B:56:0x00b7 BREAK  A[LOOP:0: B:37:0x008a->B:49:0x00a5]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2 A[EDGE_INSN: B:54:0x00b2->B:56:0x00b7 BREAK  A[LOOP:0: B:37:0x008a->B:49:0x00a5]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5 A[EDGE_INSN: B:55:0x00b5->B:56:0x00b7 BREAK  A[LOOP:0: B:37:0x008a->B:49:0x00a5]] */
    @Override // defpackage.hwb
    public um0 z(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) throws WriterException {
        Mode mode;
        int i2;
        int i3;
        n1b n1bVarA;
        int i4;
        char c2;
        int i5;
        CharacterSetECI characterSetECIByName;
        int i6;
        boolean z;
        boolean z2;
        char cCharAt;
        int i7;
        int[] iArr = lb0.c;
        if (str.isEmpty()) {
            zg0.p("Found empty contents");
            return null;
        }
        if (barcodeFormat != BarcodeFormat.QR_CODE) {
            zg0.p("Can only encode QR_CODE, but got ".concat(String.valueOf(barcodeFormat)));
            return null;
        }
        ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
        EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
        if (enumMap.containsKey(encodeHintType)) {
            errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(enumMap.get(encodeHintType).toString());
        }
        EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
        int i8 = enumMap.containsKey(encodeHintType2) ? Integer.parseInt(enumMap.get(encodeHintType2).toString()) : 4;
        EncodeHintType encodeHintType3 = EncodeHintType.CHARACTER_SET;
        boolean zContainsKey = enumMap.containsKey(encodeHintType3);
        String string = zContainsKey ? enumMap.get(encodeHintType3).toString() : "ISO-8859-1";
        if (!"Shift_JIS".equals(string)) {
            i6 = 0;
            z = false;
            z2 = false;
            while (true) {
                if (i6 >= str.length()) {
                    if (!z) {
                        if (!z2) {
                            mode = Mode.BYTE;
                            break;
                        }
                        mode = Mode.NUMERIC;
                        break;
                    }
                    mode = Mode.ALPHANUMERIC;
                    break;
                }
                cCharAt = str.charAt(i6);
                if (cCharAt >= '0') {
                    if (cCharAt < '`') {
                        i7 = iArr[cCharAt];
                    } else {
                        i7 = -1;
                    }
                    if (i7 == -1) {
                        mode = Mode.BYTE;
                        break;
                    }
                    z = true;
                } else {
                    if (cCharAt < '`') {
                        i7 = iArr[cCharAt];
                    } else {
                        i7 = -1;
                    }
                    if (i7 == -1) {
                        mode = Mode.BYTE;
                        break;
                    }
                    z = true;
                }
                i6++;
            }
        } else {
            try {
                byte[] bytes = str.getBytes("Shift_JIS");
                int length = bytes.length;
                if (length % 2 != 0) {
                    i6 = 0;
                    z = false;
                    z2 = false;
                    while (true) {
                        if (i6 >= str.length()) {
                            if (!z) {
                                if (!z2) {
                                    mode = Mode.BYTE;
                                    break;
                                }
                                mode = Mode.NUMERIC;
                                break;
                            }
                            mode = Mode.ALPHANUMERIC;
                            break;
                        }
                        cCharAt = str.charAt(i6);
                        if (cCharAt >= '0' || cCharAt > '9') {
                            if (cCharAt < '`') {
                                i7 = iArr[cCharAt];
                            } else {
                                i7 = -1;
                            }
                            if (i7 == -1) {
                                mode = Mode.BYTE;
                                break;
                            }
                            z = true;
                        } else {
                            z2 = true;
                        }
                        i6++;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            mode = Mode.KANJI;
                        } else {
                            int i10 = bytes[i9] & 255;
                            if ((i10 < 129 || i10 > 159) && (i10 < 224 || i10 > 235)) {
                                i6 = 0;
                                z = false;
                                z2 = false;
                                while (true) {
                                    if (i6 >= str.length()) {
                                        if (!z) {
                                            if (!z2) {
                                                mode = Mode.BYTE;
                                                break;
                                            }
                                            mode = Mode.NUMERIC;
                                            break;
                                        }
                                        mode = Mode.ALPHANUMERIC;
                                        break;
                                    }
                                    cCharAt = str.charAt(i6);
                                    if (cCharAt >= '0') {
                                        if (cCharAt < '`') {
                                            i7 = iArr[cCharAt];
                                        } else {
                                            i7 = -1;
                                        }
                                        if (i7 == -1) {
                                            mode = Mode.BYTE;
                                            break;
                                        }
                                        z = true;
                                    } else {
                                        if (cCharAt < '`') {
                                            i7 = iArr[cCharAt];
                                        } else {
                                            i7 = -1;
                                        }
                                        if (i7 == -1) {
                                            mode = Mode.BYTE;
                                            break;
                                        }
                                        z = true;
                                    }
                                    i6++;
                                }
                            } else {
                                i9 += 2;
                            }
                        }
                    }
                }
            } catch (UnsupportedEncodingException unused) {
            }
        }
        tm0 tm0Var = new tm0();
        int i11 = 8;
        if (mode == Mode.BYTE && zContainsKey && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(string)) != null) {
            tm0Var.b(Mode.ECI.getBits(), 4);
            tm0Var.b(characterSetECIByName.getValue(), 8);
        }
        EncodeHintType encodeHintType4 = EncodeHintType.GS1_FORMAT;
        if (enumMap.containsKey(encodeHintType4) && Boolean.valueOf(enumMap.get(encodeHintType4).toString()).booleanValue()) {
            i2 = 4;
            tm0Var.b(Mode.FNC1_FIRST_POSITION.getBits(), 4);
        } else {
            i2 = 4;
        }
        tm0Var.b(mode.getBits(), i2);
        tm0 tm0Var2 = new tm0();
        int i12 = r83.a[mode.ordinal()];
        char c3 = 2;
        int i13 = 10;
        if (i12 == 1) {
            int length2 = str.length();
            int i14 = 0;
            while (i14 < length2) {
                int iCharAt = str.charAt(i14) - '0';
                int i15 = i14 + 2;
                if (i15 < length2) {
                    tm0Var2.b(((str.charAt(i14 + 1) - '0') * 10) + (iCharAt * 100) + (str.charAt(i15) - '0'), i13);
                    i14 += 3;
                } else {
                    i14++;
                    if (i14 < length2) {
                        tm0Var2.b((iCharAt * 10) + (str.charAt(i14) - '0'), 7);
                        i14 = i15;
                    } else {
                        tm0Var2.b(iCharAt, 4);
                    }
                }
                i13 = 10;
            }
        } else if (i12 == 2) {
            int length3 = str.length();
            int i16 = 0;
            while (i16 < length3) {
                char cCharAt2 = str.charAt(i16);
                int i17 = cCharAt2 < '`' ? iArr[cCharAt2] : -1;
                if (i17 == -1) {
                    throw new WriterException();
                }
                int i18 = i16 + 1;
                if (i18 < length3) {
                    char cCharAt3 = str.charAt(i18);
                    int i19 = cCharAt3 < '`' ? iArr[cCharAt3] : -1;
                    if (i19 == -1) {
                        throw new WriterException();
                    }
                    tm0Var2.b((i17 * 45) + i19, 11);
                    i16 += 2;
                } else {
                    tm0Var2.b(i17, 6);
                    i16 = i18;
                }
            }
        } else if (i12 == 3) {
            try {
                for (byte b2 : str.getBytes(string)) {
                    tm0Var2.b(b2, 8);
                }
            } catch (UnsupportedEncodingException e2) {
                throw new WriterException(e2);
            }
        } else {
            if (i12 != 4) {
                throw new WriterException("Invalid mode: ".concat(String.valueOf(mode)));
            }
            try {
                byte[] bytes2 = str.getBytes("Shift_JIS");
                int length4 = bytes2.length;
                for (int i20 = 0; i20 < length4; i20 += 2) {
                    int i21 = ((bytes2[i20] & 255) << 8) | (bytes2[i20 + 1] & 255);
                    int i22 = 33088;
                    if (i21 >= 33088 && i21 <= 40956) {
                        i5 = i21 - i22;
                    } else if (i21 < 57408 || i21 > 60351) {
                        i5 = -1;
                    } else {
                        i22 = 49472;
                        i5 = i21 - i22;
                    }
                    if (i5 == -1) {
                        throw new WriterException("Invalid byte sequence");
                    }
                    tm0Var2.b(((i5 >> 8) * 192) + (i5 & 255), 13);
                }
            } catch (UnsupportedEncodingException e3) {
                throw new WriterException(e3);
            }
        }
        EncodeHintType encodeHintType5 = EncodeHintType.QR_VERSION;
        if (enumMap.containsKey(encodeHintType5)) {
            n1bVarA = n1b.a(Integer.parseInt(enumMap.get(encodeHintType5).toString()));
            int characterCountBits = mode.getCharacterCountBits(n1bVarA) + tm0Var.b + tm0Var2.b;
            int i23 = n1bVarA.c;
            m10 m10Var = n1bVarA.b[errorCorrectionLevelValueOf.ordinal()];
            int i24 = m10Var.b;
            int i25 = 0;
            for (vz vzVar : (vz[]) m10Var.c) {
                i25 += vzVar.b;
            }
            if (i23 - (i25 * i24) < (characterCountBits + 7) / 8) {
                throw new WriterException("Data too big for requested version");
            }
            i3 = 8;
        } else {
            int characterCountBits2 = mode.getCharacterCountBits(n1b.a(1)) + tm0Var.b + tm0Var2.b;
            int i26 = 1;
            while (true) {
                if (i26 > 40) {
                    throw new WriterException("Data too big");
                }
                n1b n1bVarA2 = n1b.a(i26);
                int i27 = n1bVarA2.c;
                m10 m10Var2 = n1bVarA2.b[errorCorrectionLevelValueOf.ordinal()];
                int i28 = m10Var2.b;
                char c4 = c3;
                i3 = i11;
                int i29 = 0;
                for (vz vzVar2 : (vz[]) m10Var2.c) {
                    i29 += vzVar2.b;
                }
                if (i27 - (i29 * i28) >= (characterCountBits2 + 7) / 8) {
                    int characterCountBits3 = mode.getCharacterCountBits(n1bVarA2) + tm0Var.b + tm0Var2.b;
                    int i30 = 1;
                    while (true) {
                        if (i30 > 40) {
                            throw new WriterException("Data too big");
                        }
                        n1b n1bVarA3 = n1b.a(i30);
                        int i31 = n1bVarA3.c;
                        m10 m10Var3 = n1bVarA3.b[errorCorrectionLevelValueOf.ordinal()];
                        int i32 = m10Var3.b;
                        int i33 = 0;
                        for (vz vzVar3 : (vz[]) m10Var3.c) {
                            i33 += vzVar3.b;
                        }
                        if (i31 - (i33 * i32) >= (characterCountBits3 + 7) / 8) {
                            n1bVarA = n1bVarA3;
                            break;
                        }
                        i30++;
                        i3 = 8;
                    }
                } else {
                    i26++;
                    c3 = c4;
                    i11 = 8;
                }
            }
        }
        int i34 = n1bVarA.c;
        tm0 tm0Var3 = new tm0();
        int i35 = tm0Var.b;
        tm0Var3.c(i35);
        for (int i36 = 0; i36 < i35; i36++) {
            tm0Var3.a(tm0Var.d(i36));
        }
        int iE = mode == Mode.BYTE ? tm0Var2.e() : str.length();
        int characterCountBits4 = mode.getCharacterCountBits(n1bVarA);
        int i37 = 1 << characterCountBits4;
        if (iE >= i37) {
            throw new WriterException(iE + " is bigger than " + (i37 - 1));
        }
        tm0Var3.b(iE, characterCountBits4);
        int i38 = tm0Var2.b;
        tm0Var3.c(tm0Var3.b + i38);
        for (int i39 = 0; i39 < i38; i39++) {
            tm0Var3.a(tm0Var2.d(i39));
        }
        m10 m10Var4 = n1bVarA.b[errorCorrectionLevelValueOf.ordinal()];
        int i40 = m10Var4.b;
        vz[] vzVarArr = (vz[]) m10Var4.c;
        int i41 = 0;
        for (vz vzVar4 : vzVarArr) {
            i41 += vzVar4.b;
        }
        int i42 = i34 - (i41 * i40);
        int i43 = i42 << 3;
        if (tm0Var3.b > i43) {
            throw new WriterException(v10.d(tm0Var3.b, i43, " > ", new StringBuilder("data bits cannot fit in the QR Code")));
        }
        for (int i44 = 0; i44 < 4 && tm0Var3.b < i43; i44++) {
            tm0Var3.a(false);
        }
        boolean z3 = false;
        int i45 = tm0Var3.b & 7;
        if (i45 > 0) {
            for (int i46 = i3; i45 < i46; i46 = 8) {
                tm0Var3.a(z3);
                i45++;
                z3 = false;
            }
        }
        int iE2 = i42 - tm0Var3.e();
        for (int i47 = 0; i47 < iE2; i47++) {
            tm0Var3.b((i47 & 1) == 0 ? 236 : 17, 8);
        }
        if (tm0Var3.b != i43) {
            throw new WriterException("Bits size does not equal capacity");
        }
        int i48 = 0;
        for (vz vzVar5 : vzVarArr) {
            i48 += vzVar5.b;
        }
        if (tm0Var3.e() != i42) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i48);
        int i49 = 0;
        int i50 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i49 < i48) {
            int[] iArr2 = new int[1];
            int[] iArr3 = new int[1];
            if (i49 >= i48) {
                throw new WriterException("Block ID too large");
            }
            int i51 = i34 % i48;
            int i52 = i48 - i51;
            int i53 = i34 / i48;
            int i54 = i42 / i48;
            int i55 = i54 + 1;
            int i56 = i8;
            int i57 = i53 - i54;
            int i58 = (i53 + 1) - i55;
            if (i57 != i58) {
                throw new WriterException("EC bytes mismatch");
            }
            if (i48 != i52 + i51) {
                throw new WriterException("RS blocks mismatch");
            }
            if (i34 != ((i55 + i58) * i51) + ((i54 + i57) * i52)) {
                throw new WriterException("Total bytes mismatch");
            }
            if (i49 < i52) {
                c2 = 0;
                iArr2[0] = i54;
                iArr3[0] = i57;
            } else {
                c2 = 0;
                iArr2[0] = i55;
                iArr3[0] = i58;
            }
            int i59 = iArr2[c2];
            byte[] bArr = new byte[i59];
            int i60 = i50 << 3;
            int i61 = 0;
            while (i61 < i59) {
                int i62 = i49;
                int i63 = i48;
                int i64 = i61;
                int i65 = i60;
                int i66 = 0;
                for (int i67 = 0; i67 < 8; i67++) {
                    if (tm0Var3.d(i65)) {
                        i66 |= 1 << (7 - i67);
                    }
                    i65++;
                }
                bArr[i64] = (byte) i66;
                i61 = i64 + 1;
                i60 = i65;
                i49 = i62;
                i48 = i63;
            }
            int i68 = i49;
            int i69 = i48;
            int i70 = iArr3[0];
            int[] iArr4 = new int[i59 + i70];
            for (int i71 = 0; i71 < i59; i71++) {
                iArr4[i71] = bArr[i71] & 255;
            }
            new ah6(g74.k).v(i70, iArr4);
            byte[] bArr2 = new byte[i70];
            for (int i72 = 0; i72 < i70; i72++) {
                bArr2[i72] = (byte) iArr4[i59 + i72];
            }
            arrayList.add(new do0(bArr, bArr2));
            iMax = Math.max(iMax, i59);
            iMax2 = Math.max(iMax2, i70);
            i50 += iArr2[0];
            i49 = i68 + 1;
            i48 = i69;
            i8 = i56;
        }
        int i73 = i8;
        if (i42 != i50) {
            throw new WriterException("Data bytes does not match offset");
        }
        tm0 tm0Var4 = new tm0();
        for (int i74 = 0; i74 < iMax; i74++) {
            int size = arrayList.size();
            int i75 = 0;
            while (i75 < size) {
                Object obj = arrayList.get(i75);
                i75++;
                byte[] bArr3 = ((do0) obj).a;
                if (i74 < bArr3.length) {
                    tm0Var4.b(bArr3[i74], 8);
                }
            }
        }
        for (int i76 = 0; i76 < iMax2; i76++) {
            int size2 = arrayList.size();
            int i77 = 0;
            while (i77 < size2) {
                Object obj2 = arrayList.get(i77);
                i77++;
                byte[] bArr4 = ((do0) obj2).b;
                if (i76 < bArr4.length) {
                    tm0Var4.b(bArr4[i76], 8);
                }
            }
        }
        if (i34 != tm0Var4.e()) {
            StringBuilder sbM = js1.m(i34, "Interleaving error: ", " and ");
            sbM.append(tm0Var4.e());
            sbM.append(" differ.");
            throw new WriterException(sbM.toString());
        }
        int i78 = (n1bVarA.a * 4) + 17;
        ad7 ad7Var = new ad7(i78, i78);
        int i79 = ad7Var.c;
        int i80 = ad7Var.b;
        int i81 = Integer.MAX_VALUE;
        int i82 = 0;
        int i83 = -1;
        while (i82 < 8) {
            in7.k(tm0Var4, errorCorrectionLevelValueOf, n1bVarA, i82, ad7Var);
            int i84 = hya.i(ad7Var, false) + hya.i(ad7Var, true);
            byte[][] bArr5 = (byte[][]) ad7Var.d;
            int i85 = 0;
            int i86 = 0;
            while (i85 < i79 - 1) {
                byte[] bArr6 = bArr5[i85];
                int i87 = i86;
                int i88 = 0;
                while (i88 < i80 - 1) {
                    byte b3 = bArr6[i88];
                    int i89 = i88 + 1;
                    int i90 = i85;
                    if (b3 == bArr6[i89]) {
                        byte[] bArr7 = bArr5[i90 + 1];
                        if (b3 == bArr7[i88] && b3 == bArr7[i89]) {
                            i87++;
                        }
                    }
                    i88 = i89;
                    i85 = i90;
                }
                i85++;
                i86 = i87;
            }
            int i91 = (i86 * 3) + i84;
            int i92 = 0;
            int i93 = 0;
            while (i92 < i79) {
                int i94 = i93;
                int i95 = 0;
                while (i95 < i80) {
                    byte[] bArr8 = bArr5[i92];
                    int i96 = i95 + 6;
                    int i97 = i82;
                    if (i96 < i80) {
                        i4 = i91;
                        byte b4 = 1;
                        if (bArr8[i95] == 1 && bArr8[i95 + 1] == 0 && bArr8[i95 + 2] == 1 && bArr8[i95 + 3] == 1 && bArr8[i95 + 4] == 1 && bArr8[i95 + 5] == 0 && bArr8[i96] == 1) {
                            int iMax3 = Math.max(i95 - 4, 0);
                            int iMin = Math.min(i95, bArr8.length);
                            while (true) {
                                if (iMax3 < iMin) {
                                    int i98 = iMax3;
                                    if (bArr8[i98] == b4) {
                                        int iMax4 = Math.max(i95 + 7, 0);
                                        int iMin2 = Math.min(i95 + 11, bArr8.length);
                                        while (true) {
                                            if (iMax4 < iMin2) {
                                                int i99 = iMax4;
                                                if (bArr8[iMax4] == 1) {
                                                    break;
                                                }
                                                iMax4 = i99 + 1;
                                            }
                                        }
                                    } else {
                                        iMax3 = i98 + 1;
                                        b4 = 1;
                                    }
                                }
                                i94++;
                                break;
                            }
                        }
                    } else {
                        i4 = i91;
                    }
                    int i100 = i92 + 6;
                    if (i100 < i79) {
                        byte b5 = 1;
                        if (bArr5[i92][i95] == 1 && bArr5[i92 + 1][i95] == 0 && bArr5[i92 + 2][i95] == 1 && bArr5[i92 + 3][i95] == 1 && bArr5[i92 + 4][i95] == 1 && bArr5[i92 + 5][i95] == 0 && bArr5[i100][i95] == 1) {
                            int iMax5 = Math.max(i92 - 4, 0);
                            int iMin3 = Math.min(i92, bArr5.length);
                            while (true) {
                                if (iMax5 < iMin3) {
                                    if (bArr5[iMax5][i95] == b5) {
                                        int iMax6 = Math.max(i92 + 7, 0);
                                        int iMin4 = Math.min(i92 + 11, bArr5.length);
                                        while (true) {
                                            if (iMax6 < iMin4) {
                                                if (bArr5[iMax6][i95] == 1) {
                                                    break;
                                                }
                                                iMax6++;
                                            }
                                        }
                                    } else {
                                        iMax5++;
                                        b5 = 1;
                                    }
                                }
                                i94++;
                                break;
                            }
                        }
                    }
                    i95++;
                    i91 = i4;
                    i82 = i97;
                }
                i92++;
                i93 = i94;
            }
            int i101 = i82;
            int i102 = (i93 * 40) + i91;
            int i103 = 0;
            for (int i104 = 0; i104 < i79; i104++) {
                byte[] bArr9 = bArr5[i104];
                for (int i105 = 0; i105 < i80; i105++) {
                    if (bArr9[i105] == 1) {
                        i103++;
                    }
                }
            }
            int i106 = i79 * i80;
            int iAbs = (((Math.abs((i103 << 1) - i106) * 10) / i106) * 10) + i102;
            if (iAbs < i81) {
                i81 = iAbs;
                i83 = i101;
            }
            i82 = i101 + 1;
        }
        in7.k(tm0Var4, errorCorrectionLevelValueOf, n1bVarA, i83, ad7Var);
        int i107 = i73 << 1;
        int i108 = i80 + i107;
        int i109 = i107 + i79;
        int iMax7 = Math.max(200, i108);
        int iMax8 = Math.max(200, i109);
        int iMin5 = Math.min(iMax7 / i108, iMax8 / i109);
        int i110 = (iMax7 - (i80 * iMin5)) / 2;
        int i111 = (iMax8 - (i79 * iMin5)) / 2;
        um0 um0Var = new um0(iMax7, iMax8);
        int i112 = 0;
        while (i112 < i79) {
            int i113 = i110;
            int i114 = 0;
            while (i114 < i80) {
                if (ad7Var.b(i114, i112) == 1) {
                    um0Var.c(i113, i111, iMin5, iMin5);
                }
                i114++;
                i113 += iMin5;
            }
            i112++;
            i111 += iMin5;
        }
        return um0Var;
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzoy.zzb());
            case 20:
                return Boolean.valueOf(zzob.zza());
            case 21:
                return Long.valueOf(zzot.zzb());
            case 22:
                return Integer.valueOf((int) zznu.zzag());
            default:
                return Boolean.valueOf(zzpl.zzf());
        }
    }

    public /* synthetic */ mf9(int i2) {
        this.a = i2;
    }
}
