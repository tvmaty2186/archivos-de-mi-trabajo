package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.graphics.colorspace.b;
import androidx.fragment.app.w;
import androidx.work.a;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationAdConfiguration;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.rendering.model.SideType;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.math.RoundingMode;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.ClassDiscriminatorMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mq5 {
    public static int c = 1;
    public static final int[] d = {0, 0, 0, 0, 0, 4096, 9216, 21504, 35840, 44032, 53248, 63488, 74752, 87040, 93696, 100864, 104704, 106752, 108928, 113536, 115968, 118528, 119872, 121280, 122016};
    public static final int[] e = {0, 0, 0, 0, 10, 10, 11, 11, 10, 10, 10, 10, 10, 9, 9, 8, 7, 7, 8, 7, 7, 6, 6, 5, 5};
    public static final String[] f = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    public static final int[] g = {44100, 48000, 32000};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f3665h = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3666i = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] j = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] k = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] l = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final StringBuilder m = new StringBuilder();
    public static volatile boolean n = true;
    public static boolean o = false;
    public final /* synthetic */ int a;
    public final SideSheetBehavior b;

    public /* synthetic */ mq5(SideSheetBehavior sideSheetBehavior, int i2) {
        this.a = i2;
        this.b = sideSheetBehavior;
    }

    public static String A(int i2) {
        return h0(((long) i2) * 1000);
    }

    public static int B(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = g[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? f3665h[i5 - 1] : f3666i[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? j[i5 - 1] : k[i5 - 1];
        } else {
            i7 = l[i5 - 1];
        }
        if (i3 == 3) {
            return v10.b(i7, 144, i8, i9);
        }
        return v10.b(i4 == 1 ? 72 : 144, i7, i8, i9);
    }

    public static final synchronized int D() {
        int i2;
        i2 = c;
        c = i2 + 10;
        return i2;
    }

    public static final KSerializer E(KSerializer kSerializer) {
        kSerializer.getClass();
        return kSerializer.getDescriptor().b() ? kSerializer : new bb7(kSerializer);
    }

    public static String G(String str) {
        try {
            return Currency.getInstance(str).getSymbol();
        } catch (Exception unused) {
            return "$";
        }
    }

    public static final int I(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final int J(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static int K(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        return lastPathSegment.endsWith(".avi") ? 16 : -1;
    }

    public static final float[] L(float[] fArr) {
        fArr.getClass();
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = ((f4 * f9) - (f3 * f10)) / f14;
        fArr2[4] = ((f10 * f2) - (f4 * f8)) / f14;
        fArr2[5] = ((f8 * f3) - (f9 * f2)) / f14;
        fArr2[6] = ((f3 * f7) - (f4 * f6)) / f14;
        fArr2[7] = ((f4 * f5) - (f7 * f2)) / f14;
        fArr2[8] = ((f2 * f6) - (f3 * f5)) / f14;
        return fArr2;
    }

    public static final f1 M(Object[] objArr) {
        objArr.getClass();
        return new f1(objArr);
    }

    public static void N(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) RedeemCodeActivity.class);
        intent.putExtra("_pre_page_name", "deeplink");
        intent.putExtra("cdKey", str);
        activity.startActivity(intent);
    }

    public static final float[] O(float[] fArr, float[] fArr2) {
        fArr.getClass();
        fArr2.getClass();
        float f2 = fArr[0];
        float f3 = fArr2[0];
        float f4 = fArr[3];
        float f5 = fArr2[1];
        float f6 = fArr[6];
        float f7 = fArr2[2];
        float f8 = (f6 * f7) + (f4 * f5) + (f2 * f3);
        float f9 = fArr[1];
        float f10 = fArr[4];
        float f11 = fArr[7];
        float f12 = (f11 * f7) + (f10 * f5) + (f9 * f3);
        float f13 = fArr[2];
        float f14 = fArr[5];
        float f15 = fArr[8];
        float f16 = (f7 * f15) + (f5 * f14) + (f3 * f13);
        float f17 = fArr2[3];
        float f18 = fArr2[4];
        float f19 = fArr2[5];
        float f20 = (f6 * f19) + (f4 * f18) + (f2 * f17);
        float f21 = (f11 * f19) + (f10 * f18) + (f9 * f17);
        float f22 = (f19 * f15) + (f18 * f14) + (f17 * f13);
        float f23 = fArr2[6];
        float f24 = fArr2[7];
        float f25 = (f4 * f24) + (f2 * f23);
        float f26 = fArr2[8];
        return new float[]{f8, f12, f16, f20, f21, f22, (f6 * f26) + f25, (f11 * f26) + (f10 * f24) + (f9 * f23), (f15 * f26) + (f14 * f24) + (f13 * f23)};
    }

    public static final void P(float[] fArr, float[] fArr2) {
        fArr.getClass();
        fArr2.getClass();
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
    }

    public static int Q(int i2) {
        int i3;
        int i4;
        if ((i2 & (-2097152)) == -2097152 && (i3 = (i2 >>> 19) & 3) != 1 && (i4 = (i2 >>> 17) & 3) != 0) {
            int i5 = (i2 >>> 12) & 15;
            int i6 = (i2 >>> 10) & 3;
            if (i5 != 0 && i5 != 15 && i6 != 3) {
                if (i4 == 1) {
                    return i3 == 3 ? 1152 : 576;
                }
                if (i4 == 2) {
                    return 1152;
                }
                if (i4 == 3) {
                    return 384;
                }
                gx8.c();
                return 0;
            }
        }
        return -1;
    }

    public static String R(long j2) {
        if (j2 <= 0) {
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        if (j2 < 1000) {
            return String.valueOf(j2);
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.0", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        decimalFormat.setRoundingMode(RoundingMode.CEILING);
        if (j2 >= 1000000000000000L) {
            return decimalFormat.format(j2 / 1.0E15d) + "P";
        }
        if (j2 >= 1000000000000L) {
            return decimalFormat.format(j2 / 1.0E12d) + RequestConfiguration.MAX_AD_CONTENT_RATING_T;
        }
        if (j2 >= C.NANOS_PER_SECOND) {
            return decimalFormat.format(j2 / 1.0E9d) + "B";
        }
        if (j2 >= 1000000) {
            return decimalFormat.format(j2 / 1000000.0d) + "M";
        }
        return decimalFormat.format(j2 / 1000.0d) + "K";
    }

    public static bk6 S(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            ho3.h("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    bk6 bk6Var = new bk6();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bk6Var.d = byteBufferDuplicate;
                    bk6Var.a = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bk6Var.b = i7;
                    bk6Var.c = ((ByteBuffer) bk6Var.d).getShort(i7);
                    return bk6Var;
                }
            }
        }
        ho3.h("Cannot read metadata.");
        return null;
    }

    public static long T(long j2, long j3) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2);
        if (iNumberOfLeadingZeros > 65) {
            return j2 * j3;
        }
        long j4 = ((j2 ^ j3) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j3 == Long.MIN_VALUE) & (j2 < 0)))) {
            long j5 = j2 * j3;
            if (j2 == 0 || j5 / j2 == j3) {
                return j5;
            }
        }
        return j4;
    }

    public static final void U(py9 py9Var) {
        py9Var.getClass();
        uy9 uy9Var = uy9.a;
    }

    public static void V(PAGRequest pAGRequest, String str, MediationAdConfiguration mediationAdConfiguration) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String watermark = mediationAdConfiguration.getWatermark();
        if (TextUtils.isEmpty(watermark)) {
            return;
        }
        Map<String, Object> extraInfo = pAGRequest.getExtraInfo();
        if (extraInfo == null) {
            extraInfo = new HashMap<>();
        }
        extraInfo.put("admob_watermark", watermark);
        pAGRequest.setExtraInfo(extraInfo);
    }

    public static SameCastDialog W(w wVar, String str, String str2, String str3, String str4, List list, sp4 sp4Var, int i2, String str5, Function0 function0) {
        wVar.getClass();
        str.getClass();
        SameCastDialog sameCastDialog = new SameCastDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("actors", (Serializable) list);
        bundle.putString("_pre_page_name", str);
        bundle.putString("curPageName", str3);
        bundle.putString("_scene_name", str2);
        bundle.putString("currentActorId", str4);
        bundle.putInt("enterType", i2);
        bundle.putSerializable("playletEntity", sp4Var instanceof Serializable ? (Serializable) sp4Var : null);
        bundle.putString("report_info", str5);
        sameCastDialog.setArguments(bundle);
        sameCastDialog.f2015h = function0;
        sameCastDialog.show(wVar, "SameCastDialog");
        return sameCastDialog;
    }

    public static void X(TestDialogActivity testDialogActivity) {
        testDialogActivity.getClass();
        new o17(testDialogActivity, 100).show();
    }

    public static dw5 Y(int i2, di3 di3Var, gl7 gl7Var) throws ParserException {
        dw5 dw5VarB = dw5.b(di3Var, gl7Var);
        while (true) {
            int i3 = dw5VarB.a;
            if (i3 == i2) {
                return dw5VarB;
            }
            ij6.t(i3, "Ignoring unknown WAV chunk: ");
            long j2 = dw5VarB.b;
            long j3 = 8 + j2;
            if (j2 % 2 != 0) {
                j3 = 9 + j2;
            }
            if (j3 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + i3);
            }
            di3Var.skipFully((int) j3);
            dw5VarB = dw5.b(di3Var, gl7Var);
        }
    }

    public static final o5a Z(tub tubVar, int i2) {
        return new o5a(tubVar.a, tubVar.b, i2);
    }

    public static yj5 a(Function1 function1) {
        ej5 ej5Var = fj5.d;
        ej5Var.getClass();
        function1.getClass();
        ij5 ij5Var = new ij5();
        kj5 kj5Var = ej5Var.a;
        ij5Var.a = kj5Var.a;
        ij5Var.b = kj5Var.f;
        ij5Var.c = kj5Var.b;
        ij5Var.d = kj5Var.c;
        ij5Var.e = kj5Var.e;
        String str = kj5Var.g;
        ij5Var.f = str;
        ij5Var.g = kj5Var.f3503h;
        ij5Var.f3025h = kj5Var.j;
        ij5Var.f3026i = kj5Var.f3504i;
        ij5Var.j = kj5Var.d;
        ij5Var.k = ej5Var.b;
        function1.invoke(ij5Var);
        if (ij5Var.e) {
            if (!Intrinsics.b(str, "    ")) {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        gha.i("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str));
                        return null;
                    }
                }
            }
        } else if (!Intrinsics.b(str, "    ")) {
            zg0.p("Indent should not be specified when default printing mode is used");
            return null;
        }
        boolean z = ij5Var.a;
        boolean z2 = ij5Var.c;
        boolean z3 = ij5Var.d;
        boolean z4 = ij5Var.j;
        boolean z5 = ij5Var.e;
        boolean z6 = ij5Var.b;
        String str2 = ij5Var.f;
        String str3 = ij5Var.g;
        boolean z7 = ij5Var.f3026i;
        ClassDiscriminatorMode classDiscriminatorMode = ij5Var.f3025h;
        kj5 kj5Var2 = new kj5(z, z2, z3, z4, z5, z6, str2, str3, z7, classDiscriminatorMode);
        oc2 oc2Var = ij5Var.k;
        oc2Var.getClass();
        yj5 yj5Var = new yj5(kj5Var2, oc2Var);
        if (oc2Var == oc9.a) {
            return yj5Var;
        }
        boolean z8 = classDiscriminatorMode != ClassDiscriminatorMode.NONE;
        Iterator it = ((Map) oc2Var.b).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getValue() == null) {
                l2c.g();
                return null;
            }
            j2b.c();
            return null;
        }
        for (Map.Entry entry2 : ((Map) oc2Var.c).entrySet()) {
            KClass kClass = (KClass) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                KClass kClass2 = (KClass) entry3.getKey();
                KSerializer kSerializer = (KSerializer) entry3.getValue();
                kClass.getClass();
                kClass2.getClass();
                kSerializer.getClass();
                SerialDescriptor descriptor = kSerializer.getDescriptor();
                c94 kind = descriptor.getKind();
                if ((kind instanceof p28) || Intrinsics.b(kind, bc9.r)) {
                    kd4.i("Serializer for ", kClass2.getSimpleName(), " can't be registered as a subclass for polymorphic serialization because its kind ", kind, " is not concrete. To work with multiple hierarchies, register it as a base class.");
                    return null;
                }
                if (z8 && (Intrinsics.b(kind, pz9.s) || Intrinsics.b(kind, pz9.t) || (kind instanceof l68) || (kind instanceof cc9))) {
                    kd4.i("Serializer for ", kClass2.getSimpleName(), " of kind ", kind, " cannot be serialized polymorphically with class discriminator.");
                    return null;
                }
                if (z8) {
                    int iE = descriptor.e();
                    for (int i3 = 0; i3 < iE; i3++) {
                        String strF = descriptor.f(i3);
                        if (Intrinsics.b(strF, str3)) {
                            ho3.i("Polymorphic serializer for ", kClass2, " has property '", strF, "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                            return null;
                        }
                    }
                }
            }
        }
        for (Map.Entry entry4 : ((Map) oc2Var.d).entrySet()) {
            KClass kClass3 = (KClass) entry4.getKey();
            Function1 function2 = (Function1) entry4.getValue();
            kClass3.getClass();
            function2.getClass();
            xla.e(1, function2);
        }
        for (Map.Entry entry5 : ((Map) oc2Var.f).entrySet()) {
            KClass kClass4 = (KClass) entry5.getKey();
            Function1 function3 = (Function1) entry5.getValue();
            kClass4.getClass();
            function3.getClass();
            xla.e(1, function3);
        }
        return yj5Var;
    }

    public static String a0(long j2) {
        String strI;
        String string;
        long j3 = j2 / 3600;
        long j4 = (j2 - (j3 * 3600)) / 60;
        long j5 = (j2 - (3600 * j3)) - (60 * j4);
        if (j3 < 10) {
            StringBuilder sb = new StringBuilder(MBridgeConstans.ENDCARD_URL_TYPE_PL);
            if (j3 < 0) {
                j3 = 0;
            }
            sb.append(j3);
            strI = sb.toString();
        } else {
            strI = y02.i(j3, "");
        }
        if (j4 < 10) {
            StringBuilder sbS = ij6.s(strI, " : 0");
            if (j4 < 0) {
                j4 = 0;
            }
            sbS.append(j4);
            string = sbS.toString();
        } else {
            string = strI + " : " + j4;
        }
        if (j5 < 10) {
            StringBuilder sbS2 = ij6.s(string, " : 0");
            if (j5 < 0) {
                j5 = 0;
            }
            sbS2.append(j5);
            return sbS2.toString();
        }
        return string + " : " + j5;
    }

    public static void b(Object obj, String str, boolean z, Object... objArr) {
        if (o) {
            if (objArr.length != 0) {
                try {
                    str = String.format(str, objArr);
                } catch (Throwable unused) {
                }
            }
            if (obj != null) {
                String string = obj.toString();
                if (!TextUtils.isEmpty(string)) {
                    str = do3.j("[", string, "] ", str);
                }
            }
            if (z) {
                Log.e("AdaptiveRendering", str);
            }
        }
    }

    public static String b0(long j2) {
        String strI;
        long j3 = j2 / 60;
        long j4 = j2 - (60 * j3);
        if (j3 < 10) {
            StringBuilder sb = new StringBuilder(MBridgeConstans.ENDCARD_URL_TYPE_PL);
            if (j3 < 0) {
                j3 = 0;
            }
            sb.append(j3);
            strI = sb.toString();
        } else {
            strI = y02.i(j3, "");
        }
        if (j4 < 10) {
            StringBuilder sbS = ij6.s(strI, ":0");
            if (j4 < 0) {
                j4 = 0;
            }
            sbS.append(j4);
            return sbS.toString();
        }
        return strI + ":" + j4;
    }

    public static final Object[] c(Object[] objArr, int i2, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        lz.i(objArr, 0, objArr2, i2, 6);
        lz.g(objArr, i2 + 2, objArr2, i2, objArr.length);
        objArr2[i2] = obj;
        objArr2[i2 + 1] = obj2;
        return objArr2;
    }

    public static String c0(long j2) {
        StringBuilder sb = m;
        sb.delete(0, sb.length());
        long j3 = j2 / 86400;
        long j4 = j2 - (86400 * j3);
        long j5 = j4 / 3600;
        long j6 = (j4 - (3600 * j5)) / 60;
        if (j3 > 0) {
            if (j3 == 1) {
                sb.append(j3);
                sb.append(" ");
                sb.append(ji1.o(R.string.day));
                return sb.toString();
            }
            sb.append(j3);
            sb.append(" ");
            sb.append(ji1.o(R.string.days_text));
            return sb.toString();
        }
        if (j5 > 0) {
            if (j5 == 1) {
                sb.append(j5);
                sb.append(" ");
                sb.append(ji1.o(R.string.hour));
                return sb.toString();
            }
            sb.append(j5);
            sb.append(" ");
            sb.append(ji1.o(R.string.hours));
            return sb.toString();
        }
        if (j6 <= 0) {
            return "";
        }
        if (j6 == 1) {
            sb.append(j6);
            sb.append(" ");
            sb.append(ji1.o(R.string.minute));
            return sb.toString();
        }
        sb.append(j6);
        sb.append(" ");
        sb.append(ji1.o(R.string.minutes));
        return sb.toString();
    }

    public static final Object[] d(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        lz.i(objArr, 0, objArr2, i2, 6);
        lz.g(objArr, i2, objArr2, i2 + 2, objArr.length);
        return objArr2;
    }

    public static String d0(long j2) {
        return new SimpleDateFormat("MMM.dd.yyyy").format(new Date(j2));
    }

    public static final Object[] e(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        lz.i(objArr, 0, objArr2, i2, 6);
        lz.g(objArr, i2, objArr2, i2 + 1, objArr.length);
        return objArr2;
    }

    public static String e0(long j2) {
        return new SimpleDateFormat("yyyy.MM.dd").format(new Date(j2));
    }

    public static String f(long j2) {
        String strI;
        String string;
        long j3 = j2 / 3600;
        long j4 = (j2 - (j3 * 3600)) / 60;
        long j5 = (j2 - (3600 * j3)) - (60 * j4);
        if (j3 < 10) {
            StringBuilder sb = new StringBuilder(MBridgeConstans.ENDCARD_URL_TYPE_PL);
            if (j3 < 0) {
                j3 = 0;
            }
            sb.append(j3);
            strI = sb.toString();
        } else {
            strI = y02.i(j3, "");
        }
        if (j4 < 10) {
            StringBuilder sbS = ij6.s(strI, ":0");
            if (j4 < 0) {
                j4 = 0;
            }
            sbS.append(j4);
            string = sbS.toString();
        } else {
            string = strI + ":" + j4;
        }
        if (j5 < 10) {
            StringBuilder sbS2 = ij6.s(string, ":0");
            if (j5 < 0) {
                j5 = 0;
            }
            sbS2.append(j5);
            return sbS2.toString();
        }
        return string + ":" + j5;
    }

    public static String f0(long j2) {
        return new SimpleDateFormat("yyyy.MM.dd", Locale.ENGLISH).format(new Date(j2));
    }

    public static xd1 g(xd1 xd1Var) {
        xrb xrbVar = c94.e;
        ab6 ab6Var = ab6.c;
        xd1Var.getClass();
        if (gf8.t(xd1Var.b, 12884901888L)) {
            b bVar = (b) xd1Var;
            xrb xrbVar2 = bVar.d;
            if (!p(xrbVar2, xrbVar)) {
                return new b(bVar.a, bVar.f133h, xrbVar, O(o((float[]) ab6Var.b, xrbVar2.a(), xrbVar.a()), bVar.f134i), bVar.k, bVar.m, bVar.e, bVar.f, bVar.g, -1);
            }
        }
        return xd1Var;
    }

    public static String g0(long j2, String str) {
        Date date = new Date(j2);
        if (str.isEmpty()) {
            str = "yyyy-MM-dd_HH:mm:ss";
        }
        return new SimpleDateFormat(str, Locale.getDefault()).format(date);
    }

    public static void h(Throwable th) {
        if (o && (th instanceof UnknownHostException)) {
            th.printStackTrace();
        }
    }

    public static String h0(long j2) {
        return new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH).format(new Date(j2));
    }

    public static final int i(long j2, long j3) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                Instant instantOfEpochMilli = Instant.ofEpochMilli(j2);
                Instant instantOfEpochMilli2 = Instant.ofEpochMilli(j3);
                return (int) Math.abs(ChronoUnit.DAYS.between(instantOfEpochMilli.atZone(zoneIdSystemDefault).n(), instantOfEpochMilli2.atZone(zoneIdSystemDefault).n()));
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j2);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j3);
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            return (int) Math.abs((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String i0(long j2, String str) {
        return new SimpleDateFormat(str, Locale.ENGLISH).format(new Date(j2));
    }

    public static final void j(List list, Long l2) {
        try {
            long jLongValue = l2 != null ? l2.longValue() : System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VipSkuDetail vipSkuDetail = (VipSkuDetail) it.next();
                if (vipSkuDetail.getDiscount_off() > 0) {
                    vipSkuDetail.setCountDownUpdateTime(jLongValue);
                }
            }
        } catch (Exception e2) {
            yz0.p("checkAndRecordGetDiscountTime error:", e2);
        }
    }

    public static String j0(long j2) {
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date(j2));
    }

    public static void k(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        zg0.p(yk7.B(str, objArr));
    }

    public static byte[] k0(a aVar) {
        aVar.getClass();
        HashMap map = aVar.a;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    l0(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(dataOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e2) {
            vy5.c().b(m22.a, "Error in Data#toByteArray: ", e2);
            return new byte[0];
        }
    }

    public static boolean l(di3 di3Var) {
        gl7 gl7Var = new gl7(8);
        int i2 = dw5.b(di3Var, gl7Var).a;
        if (i2 != 1380533830 && i2 != 1380333108) {
            return false;
        }
        di3Var.peekFully(gl7Var.a, 0, 4);
        gl7Var.F(0);
        int iG = gl7Var.g();
        if (iG == 1463899717) {
            return true;
        }
        te6.b0("WavHeaderReader", "Unsupported form type: " + iG);
        return false;
    }

    public static final void l0(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
        int i2;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                l2c.h(wq8.a(obj.getClass()).getSimpleName(), "Unsupported value type ");
                return;
            }
            Object[] objArr = (Object[]) obj;
            c81 c81VarA = wq8.a(objArr.getClass());
            if (c81VarA.equals(wq8.a(Boolean[].class))) {
                i2 = 8;
            } else if (c81VarA.equals(wq8.a(Byte[].class))) {
                i2 = 9;
            } else if (c81VarA.equals(wq8.a(Integer[].class))) {
                i2 = 10;
            } else if (c81VarA.equals(wq8.a(Long[].class))) {
                i2 = 11;
            } else if (c81VarA.equals(wq8.a(Float[].class))) {
                i2 = 12;
            } else if (c81VarA.equals(wq8.a(Double[].class))) {
                i2 = 13;
            } else {
                if (!c81VarA.equals(wq8.a(String[].class))) {
                    l2c.h(wq8.a(objArr.getClass()).getQualifiedName(), "Unsupported value type ");
                    return;
                }
                i2 = 14;
            }
            dataOutputStream.writeByte(i2);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i2 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i2 == 9) {
                    Byte b = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b != null ? b.byteValue() : (byte) 0);
                } else if (i2 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i2 == 11) {
                    Long l2 = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l2 != null ? l2.longValue() : 0L);
                } else if (i2 == 12) {
                    Float f2 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f2 != null ? f2.floatValue() : 0.0f);
                } else if (i2 == 13) {
                    Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d2 != null ? d2.doubleValue() : 0.0d);
                } else if (i2 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }

    public static long m(long j2, long j3) {
        long j4 = j2 + j3;
        d12.i(((j2 ^ j3) < 0) | ((j2 ^ j4) >= 0), "checkedAdd", j2, j3);
        return j4;
    }

    public static final SideType m0(Rendering.Phase.ViewComponent.Layout.Constraint.Anchor anchor) {
        if (anchor == null) {
            return null;
        }
        switch (wf.$EnumSwitchMapping$3[anchor.ordinal()]) {
            case 1:
                return SideType.Left;
            case 2:
                return SideType.Right;
            case 3:
                return SideType.Top;
            case 4:
                return SideType.Bottom;
            case 5:
                return SideType.CenterX;
            case 6:
                return SideType.CenterY;
            default:
                az5.e(new rf(anchor, 1));
                return null;
        }
    }

    public static long n(long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(-65L) + Long.numberOfLeadingZeros(64L) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2);
        if (iNumberOfLeadingZeros > 65) {
            return j2 * 64;
        }
        d12.i(iNumberOfLeadingZeros >= 64, "checkedMultiply", j2, 64L);
        long j3 = j2 * 64;
        d12.i(j2 == 0 || j3 / j2 == 64, "checkedMultiply", j2, 64L);
        return j3;
    }

    public static final float[] o(float[] fArr, float[] fArr2, float[] fArr3) {
        fArr.getClass();
        P(fArr, fArr2);
        P(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrL = L(fArr);
        fArr.getClass();
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return O(fArrL, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    public static final boolean p(xrb xrbVar, xrb xrbVar2) {
        xrbVar.getClass();
        xrbVar2.getClass();
        if (xrbVar == xrbVar2) {
            return true;
        }
        return Math.abs(xrbVar.a - xrbVar2.a) < 0.001f && Math.abs(xrbVar.b - xrbVar2.b) < 0.001f;
    }

    public static mna q(xd1 xd1Var, xd1 xd1Var2, int i2) {
        if ((i2 & 1) != 0) {
            xd1Var2 = androidx.compose.ui.graphics.colorspace.a.c;
        }
        xd1Var.getClass();
        xd1Var2.getClass();
        if (xd1Var == xd1Var2) {
            return new nn1(xd1Var, xd1Var, 1);
        }
        return (gf8.t(xd1Var.b, 12884901888L) && gf8.t(xd1Var2.b, 12884901888L)) ? new on1((b) xd1Var, (b) xd1Var2) : new mna(xd1Var, xd1Var2, 0);
    }

    public static String r(long j2) {
        if (j2 < 0) {
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        if (j2 < 1000) {
            return String.valueOf(j2);
        }
        if (j2 < 1000000) {
            if (j2 % 1000 != 0) {
                return String.format(Locale.ENGLISH, "%.1f", Double.valueOf((j2 * 1.0d) / 1000.0d)).concat(CampaignEx.JSON_KEY_AD_K);
            }
            return jl5.g(j2 / 1000, ".0k", new StringBuilder());
        }
        if (j2 >= C.NANOS_PER_SECOND) {
            return "999.9m";
        }
        if (j2 % 1000000 != 0) {
            return String.format(Locale.ENGLISH, "%.1f", Double.valueOf((j2 * 1.0d) / 1000000.0d)).concat("m");
        }
        return jl5.g(j2 / 1000000, ".0m", new StringBuilder());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long s(long j2, long j3, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j4 = j2 / j3;
        long j5 = j2 - (j3 * j4);
        if (j5 == 0) {
            return j4;
        }
        int i2 = ((int) ((j2 ^ j3) >> 63)) | 1;
        switch (o06.a[roundingMode.ordinal()]) {
            case 1:
                d12.l(j5 == 0);
                return j4;
            case 2:
                return j4;
            case 3:
                if (i2 >= 0) {
                    return j4;
                }
                return j4 + ((long) i2);
            case 4:
                return j4 + ((long) i2);
            case 5:
                if (i2 <= 0) {
                    return j4;
                }
                return j4 + ((long) i2);
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j5);
                long jAbs2 = jAbs - (Math.abs(j3) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j4) == 0)) {
                        return j4;
                    }
                } else if (jAbs2 <= 0) {
                    return j4;
                }
                return j4 + ((long) i2);
            default:
                l2c.o();
                return 0L;
        }
    }

    public static String t(int i2) {
        if (i2 == 1) {
            return "topError";
        }
        if (i2 == 2) {
            return "topLoad";
        }
        if (i2 == 3) {
            return "topLoadEnd";
        }
        if (i2 == 4) {
            return "topLoadStart";
        }
        if (i2 == 5) {
            return "topProgress";
        }
        gx8.e(i2, "Invalid image event: ");
        return null;
    }

    public static final String u(String str) {
        str.getClass();
        return "\u202a" + str + "\u202c";
    }

    public static final void v(DataInputStream dataInputStream) throws IOException {
        short s = dataInputStream.readShort();
        if (s != -21521) {
            zg0.u(dv9.h("Magic number doesn't match: ", s));
            return;
        }
        short s2 = dataInputStream.readShort();
        if (s2 == 1) {
            return;
        }
        zg0.u(dv9.h("Unsupported version number: ", s2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    public static final Serializable w(DataInputStream dataInputStream, byte b) throws IOException {
        if (b == 0) {
            return null;
        }
        if (b == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b == 7) {
            return dataInputStream.readUTF();
        }
        int i2 = 0;
        if (b == 8) {
            int i3 = dataInputStream.readInt();
            ?? r0 = new Boolean[i3];
            while (i2 < i3) {
                r0[i2] = Boolean.valueOf(dataInputStream.readBoolean());
                i2++;
            }
            return r0;
        }
        if (b == 9) {
            int i4 = dataInputStream.readInt();
            ?? r1 = new Byte[i4];
            while (i2 < i4) {
                r1[i2] = Byte.valueOf(dataInputStream.readByte());
                i2++;
            }
            return r1;
        }
        if (b == 10) {
            int i5 = dataInputStream.readInt();
            ?? r2 = new Integer[i5];
            while (i2 < i5) {
                r2[i2] = Integer.valueOf(dataInputStream.readInt());
                i2++;
            }
            return r2;
        }
        if (b == 11) {
            int i6 = dataInputStream.readInt();
            ?? r3 = new Long[i6];
            while (i2 < i6) {
                r3[i2] = Long.valueOf(dataInputStream.readLong());
                i2++;
            }
            return r3;
        }
        if (b == 12) {
            int i7 = dataInputStream.readInt();
            ?? r4 = new Float[i7];
            while (i2 < i7) {
                r4[i2] = Float.valueOf(dataInputStream.readFloat());
                i2++;
            }
            return r4;
        }
        if (b == 13) {
            int i8 = dataInputStream.readInt();
            ?? r5 = new Double[i8];
            while (i2 < i8) {
                r5[i2] = Double.valueOf(dataInputStream.readDouble());
                i2++;
            }
            return r5;
        }
        if (b != 14) {
            j2b.h(dv9.h("Unsupported type ", b));
            return null;
        }
        int i9 = dataInputStream.readInt();
        ?? r6 = new String[i9];
        while (i2 < i9) {
            String utf = dataInputStream.readUTF();
            if (Intrinsics.b(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                utf = null;
            }
            r6[i2] = utf;
            i2++;
        }
        return r6;
    }

    public static long x(long j2, long j3) {
        d12.j(j2, "a");
        d12.j(j3, "b");
        if (j2 == 0) {
            return j3;
        }
        if (j3 == 0) {
            return j2;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
        long jNumberOfTrailingZeros = j2 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j3);
        long j4 = j3 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j4) {
            long j5 = jNumberOfTrailingZeros - j4;
            long j6 = (j5 >> 63) & j5;
            long j7 = (j5 - j6) - j6;
            j4 += j6;
            jNumberOfTrailingZeros = j7 >> Long.numberOfTrailingZeros(j7);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static Drawable y(Context context, Context context2, int i2, Resources.Theme theme) {
        Context context3;
        try {
            if (n) {
                if (theme != null) {
                    xq1 xq1Var = new xq1(context2);
                    xq1Var.b = theme;
                    context3 = xq1Var;
                } else {
                    context3 = context2;
                }
                return jx6.p(context3, i2);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e2) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e2;
            }
            return pq1.getDrawable(context2, i2);
        } catch (NoClassDefFoundError unused2) {
            n = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = cx8.a;
        return xw8.a(resources, i2, theme);
    }

    public final int C() {
        int i2 = this.a;
        SideSheetBehavior sideSheetBehavior = this.b;
        switch (i2) {
            case 0:
                return (-sideSheetBehavior.l) - sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }

    public final int F(View view) {
        int i2 = this.a;
        SideSheetBehavior sideSheetBehavior = this.b;
        switch (i2) {
            case 0:
                return view.getRight() + sideSheetBehavior.o;
            default:
                return view.getLeft() - sideSheetBehavior.o;
        }
    }

    public final int H() {
        switch (this.a) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    public final void n0(ViewGroup.MarginLayoutParams marginLayoutParams, int i2) {
        switch (this.a) {
            case 0:
                marginLayoutParams.leftMargin = i2;
                break;
            default:
                marginLayoutParams.rightMargin = i2;
                break;
        }
    }

    public final int z() {
        int i2 = this.a;
        SideSheetBehavior sideSheetBehavior = this.b;
        switch (i2) {
            case 0:
                return Math.max(0, sideSheetBehavior.n + sideSheetBehavior.o);
            default:
                return Math.max(0, (sideSheetBehavior.m - sideSheetBehavior.l) - sideSheetBehavior.o);
        }
    }
}
