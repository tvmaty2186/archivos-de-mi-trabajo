package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Xml;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.google.android.flexbox.FlexItem;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.marketing.a;
import com.newleaf.app.android.victor.marketing.bean.PopupBundle;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import io.bidmachine.iab.vast.tags.VastTag;
import io.bidmachine.iab.vast.tags.VastXmlTag;
import io.bidmachine.media3.common.b;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import kotlin.time.DurationUnit;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ofa {
    public static final ci0 a = new ci0();
    public static final byte[] b = {0, 0, 0, 1};
    public static final float[] c = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object d = new Object();
    public static int[] e = new int[10];
    public static final u72 f = new u72(2);
    public static int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f3803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Pair f3804i;

    public static final boolean A(int i2) {
        return i2 == 1080 || i2 == 1440 || i2 == 2160;
    }

    public static void B(Context context, Function1 function1) {
        context.getClass();
        WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
        function1.invoke(webPageConfig);
        Intent intent = new Intent(context, (Class<?>) WebActivity.class);
        intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
        context.startActivity(intent);
    }

    public static void C(WebFragment2 webFragment2, l7a l7aVar) {
        webFragment2.getClass();
        try {
            WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
            l7aVar.invoke(webPageConfig);
            Intent intent = new Intent(webFragment2.requireContext(), (Class<?>) WebActivity.class);
            intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
            webFragment2.startActivityForResult(intent, 768);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final int D(int i2, int i3) {
        if (i3 == 255) {
            return i2;
        }
        if (i3 == 0) {
            return i2 & FlexItem.MAX_SIZE;
        }
        return (i2 & FlexItem.MAX_SIZE) | ((((i2 >>> 24) * (i3 + (i3 >> 7))) >> 8) << 24);
    }

    public static int E(b bVar) {
        if (Objects.equals(bVar.n, "video/avc")) {
            return 1;
        }
        return (Objects.equals(bVar.n, "video/hevc") || rk6.c(bVar.k, "video/hevc") != null) ? 2 : 0;
    }

    public static n3 F(b31 b31Var) {
        b31Var.s();
        return new n3(b31Var.i(6), b31Var.i(6), b31Var.i(3) - 1, 6);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    public static gu6 G(b31 b31Var, boolean z, int i2, gu6 gu6Var) {
        int[] iArr;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean zH;
        int i6;
        int i7;
        int i8;
        int[] iArr2 = new int[6];
        if (!z) {
            if (gu6Var != null) {
                int i9 = gu6Var.a;
                zH = gu6Var.b;
                i6 = gu6Var.c;
                i7 = gu6Var.d;
                iArr2 = gu6Var.e;
                i3 = i9;
            } else {
                iArr = iArr2;
                i3 = 0;
                z2 = false;
                i4 = 0;
                i5 = 0;
            }
            int i10 = b31Var.i(8);
            i8 = 0;
            for (int i11 = 0; i11 < i2; i11++) {
                if (b31Var.h()) {
                    i8 += 88;
                }
                if (b31Var.h()) {
                    i8 += 8;
                }
            }
            b31Var.t(i8);
            if (i2 > 0) {
                b31Var.t((8 - i2) * 2);
            }
            return new gu6(i3, z2, i4, i5, iArr, i10);
        }
        int i12 = b31Var.i(2);
        zH = b31Var.h();
        i6 = b31Var.i(5);
        i7 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            if (b31Var.h()) {
                i7 |= 1 << i13;
            }
        }
        for (int i14 = 0; i14 < 6; i14++) {
            iArr2[i14] = b31Var.i(8);
        }
        i3 = i12;
        iArr = iArr2;
        z2 = zH;
        i4 = i6;
        i5 = i7;
        int i15 = b31Var.i(8);
        i8 = 0;
        while (i11 < i2) {
            if (b31Var.h()) {
                i8 += 88;
            }
            if (b31Var.h()) {
                i8 += 8;
            }
        }
        b31Var.t(i8);
        if (i2 > 0) {
            b31Var.t((8 - i2) * 2);
        }
        return new gu6(i3, z2, i4, i5, iArr, i15);
    }

    public static a0b H(int i2, int i3, byte[] bArr) {
        byte b2;
        int i4 = i2 + 2;
        do {
            i3--;
            b2 = bArr[i3];
            if (b2 != 0) {
                break;
            }
        } while (i3 > i4);
        if (b2 == 0 || i3 <= i4) {
            return null;
        }
        int i5 = 4;
        b31 b31Var = new b31(i4, i3 + 1, 4, bArr);
        while (b31Var.d(16)) {
            int i6 = b31Var.i(8);
            int i7 = 0;
            while (i6 == 255) {
                i7 += 255;
                i6 = b31Var.i(8);
            }
            int i8 = i7 + i6;
            int i9 = b31Var.i(8);
            int i10 = 0;
            while (i9 == 255) {
                i10 += 255;
                i9 = b31Var.i(8);
            }
            int i11 = i10 + i9;
            if (i11 == 0 || !b31Var.d(i11)) {
                return null;
            }
            if (i8 == 176) {
                int iM = b31Var.m();
                boolean zH = b31Var.h();
                int iM2 = zH ? b31Var.m() : 0;
                int iM3 = b31Var.m();
                int iM4 = -1;
                for (int i12 = 0; i12 <= iM3; i12++) {
                    iM4 = b31Var.m();
                    b31Var.m();
                    int i13 = b31Var.i(6);
                    if (i13 == 63) {
                        return null;
                    }
                    b31Var.i(i13 == 0 ? Math.max(0, iM - 30) : Math.max(0, (i13 + iM) - 31));
                    if (zH) {
                        int i14 = b31Var.i(6);
                        if (i14 == 63) {
                            return null;
                        }
                        b31Var.i(i14 == 0 ? Math.max(0, iM2 - 30) : Math.max(0, (i14 + iM2) - 31));
                    }
                    if (b31Var.h()) {
                        b31Var.t(10);
                    }
                }
                return new a0b(iM4, i5);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0283  */
    /* JADX WARN: Code duplicated, block: B:153:0x0298 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x029a  */
    /* JADX WARN: Code duplicated, block: B:155:0x029f  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:161:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:167:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ea A[LOOP:12: B:168:0x02e8->B:169:0x02ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:174:0x0304  */
    /* JADX WARN: Code duplicated, block: B:176:0x030e  */
    /* JADX WARN: Code duplicated, block: B:178:0x031a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x0320  */
    /* JADX WARN: Code duplicated, block: B:182:0x0324  */
    /* JADX WARN: Code duplicated, block: B:183:0x0329  */
    /* JADX WARN: Code duplicated, block: B:186:0x0334  */
    /* JADX WARN: Code duplicated, block: B:189:0x033d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0347  */
    /* JADX WARN: Code duplicated, block: B:192:0x034a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0351  */
    /* JADX WARN: Code duplicated, block: B:196:0x0367  */
    /* JADX WARN: Code duplicated, block: B:197:0x036a  */
    /* JADX WARN: Code duplicated, block: B:198:0x036c  */
    /* JADX WARN: Code duplicated, block: B:203:0x038f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0398  */
    /* JADX WARN: Code duplicated, block: B:209:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:212:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0105  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0111 A[LOOP:0: B:62:0x010f->B:63:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    /* JADX WARN: Code duplicated, block: B:67:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x013d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0142  */
    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    /* JADX WARN: Code duplicated, block: B:74:0x014b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0151  */
    /* JADX WARN: Code duplicated, block: B:78:0x0154  */
    /* JADX WARN: Code duplicated, block: B:80:0x0157  */
    /* JADX WARN: Code duplicated, block: B:82:0x015d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0162  */
    /* JADX WARN: Code duplicated, block: B:86:0x0170  */
    /* JADX WARN: Code duplicated, block: B:89:0x0176 A[LOOP:3: B:88:0x0174->B:89:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0180  */
    /* JADX WARN: Code duplicated, block: B:97:0x0193  */
    /* JADX WARN: Multi-variable type inference failed */
    public static ju6 I(byte[] bArr, int i2, int i3, ve9 ve9Var) {
        int i4;
        int iA;
        int i5;
        int iM;
        int iM2;
        int i6;
        int i7;
        int i8;
        int iM3;
        int iMax;
        int iM4;
        int[] iArr;
        int[] iArrCopyOf;
        int i9;
        int i10;
        int i11;
        float f2;
        int i12;
        int i13;
        int i14;
        int i15;
        int iF;
        int iG;
        int i16;
        hu6 hu6Var;
        int i17;
        int i18;
        int i19;
        int iM5;
        int i20;
        int iM6;
        int iM7;
        int[] iArr2;
        int i21;
        int[] iArr3;
        int i22;
        int i23;
        int i24;
        boolean zH;
        int i25;
        int i26;
        int i27;
        int iMin;
        int i28;
        int i29;
        int i30;
        ee6 ee6Var;
        int i31 = 4;
        n3 n3VarF = F(new b31(i2, i3, 4, bArr));
        int i32 = 2;
        b31 b31Var = new b31(i2 + 2, i3, 4, bArr);
        b31Var.t(4);
        int i33 = b31Var.i(3);
        int i34 = n3VarF.c;
        boolean z = i34 != 0 && i33 == 7;
        if (ve9Var != null) {
            ImmutableList immutableList = (ImmutableList) ve9Var.b;
            if (immutableList.isEmpty()) {
                i4 = 0;
            } else {
                i4 = ((fu6) immutableList.get(Math.min(i34, immutableList.size() - 1))).a;
            }
        } else {
            i4 = 0;
        }
        gu6 gu6VarG = null;
        if (!z) {
            b31Var.s();
            gu6VarG = G(b31Var, true, i33, null);
        } else if (ve9Var != null) {
            hu6 hu6Var2 = (hu6) ve9Var.c;
            int[] iArr4 = hu6Var2.b;
            ImmutableList immutableList2 = hu6Var2.a;
            int i35 = iArr4[i4];
            if (immutableList2.size() > i35) {
                gu6VarG = (gu6) immutableList2.get(i35);
            }
        }
        b31Var.m();
        if (z) {
            int i36 = b31Var.h() ? b31Var.i(8) : -1;
            if (ve9Var != null && (ee6Var = (ee6) ve9Var.d) != null) {
                ImmutableList immutableList3 = (ImmutableList) ee6Var.b;
                if (i36 == -1) {
                    i36 = ((int[]) ee6Var.c)[i4];
                }
                if (i36 != -1 && immutableList3.size() > i36) {
                    iu6 iu6Var = (iu6) immutableList3.get(i36);
                    int i37 = iu6Var.a;
                    i5 = iu6Var.d;
                    iA = iu6Var.e;
                    iM = iu6Var.b;
                    iM2 = iu6Var.c;
                }
                iM3 = b31Var.m();
                if (z) {
                    iMax = -1;
                } else {
                    if (b31Var.h()) {
                        i30 = 0;
                    } else {
                        i30 = i33;
                    }
                    iMax = -1;
                    while (i30 <= i33) {
                        b31Var.m();
                        iMax = Math.max(b31Var.m(), iMax);
                        b31Var.m();
                        i30++;
                    }
                }
                b31Var.m();
                b31Var.m();
                b31Var.m();
                b31Var.m();
                b31Var.m();
                b31Var.m();
                if (b31Var.h()) {
                    if (z) {
                        zH = b31Var.h();
                    } else {
                        zH = false;
                    }
                    i25 = 6;
                    if (zH) {
                        b31Var.t(6);
                    } else if (b31Var.h()) {
                        i26 = 0;
                        while (i26 < i31) {
                            i27 = 0;
                            while (i27 < i25) {
                                if (b31Var.h()) {
                                    iMin = Math.min(64, 1 << ((i26 << 1) + 4));
                                    if (i26 > 1) {
                                        b31Var.n();
                                    }
                                    for (i28 = 0; i28 < iMin; i28++) {
                                        b31Var.n();
                                    }
                                } else {
                                    b31Var.m();
                                }
                                if (i26 == 3) {
                                    i29 = 3;
                                } else {
                                    i29 = 1;
                                }
                                i27 += i29;
                                i25 = 6;
                            }
                            i26++;
                            i31 = 4;
                            i25 = 6;
                        }
                    }
                }
                b31Var.t(2);
                if (b31Var.h()) {
                    b31Var.t(8);
                    b31Var.m();
                    b31Var.m();
                    b31Var.s();
                }
                iM4 = b31Var.m();
                iArr = new int[0];
                iArrCopyOf = new int[0];
                i9 = 0;
                i10 = -1;
                i11 = -1;
                while (i9 < iM4) {
                    if (i9 == 0 && b31Var.h()) {
                        int i38 = i11 + i10;
                        int iM8 = (1 - ((b31Var.h() ? 1 : 0) * 2)) * (b31Var.m() + 1);
                        int i39 = i38 + 1;
                        boolean[] zArr = new boolean[i39];
                        for (int i40 = 0; i40 <= i38; i40++) {
                            if (b31Var.h()) {
                                zArr[i40] = true;
                            } else {
                                zArr[i40] = b31Var.h();
                            }
                        }
                        int[] iArr5 = new int[i39];
                        int[] iArr6 = new int[i39];
                        int i41 = 0;
                        for (int i42 = i10 - 1; i42 >= 0; i42--) {
                            int i43 = iArrCopyOf[i42] + iM8;
                            if (i43 < 0 && zArr[i11 + i42]) {
                                iArr5[i41] = i43;
                                i41++;
                            }
                        }
                        if (iM8 < 0 && zArr[i38]) {
                            iArr5[i41] = iM8;
                            i41++;
                        }
                        int i44 = i41;
                        for (int i45 = 0; i45 < i11; i45++) {
                            int i46 = iArr[i45] + iM8;
                            if (i46 < 0 && zArr[i45]) {
                                iArr5[i44] = i46;
                                i44++;
                            }
                        }
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i44);
                        int i47 = 0;
                        for (int i48 = i11 - 1; i48 >= 0; i48--) {
                            int i49 = iArr[i48] + iM8;
                            if (i49 > 0 && zArr[i48]) {
                                iArr6[i47] = i49;
                                i47++;
                            }
                        }
                        if (iM8 > 0 && zArr[i38]) {
                            iArr6[i47] = iM8;
                            i47++;
                        }
                        int i50 = i47;
                        for (int i51 = 0; i51 < i10; i51++) {
                            int i52 = iArrCopyOf[i51] + iM8;
                            if (i52 > 0 && zArr[i11 + i51]) {
                                iArr6[i50] = i52;
                                i50++;
                            }
                        }
                        iArrCopyOf = Arrays.copyOf(iArr6, i50);
                        i11 = i44;
                        iArr = iArrCopyOf2;
                        i10 = i50;
                    } else {
                        iM6 = b31Var.m();
                        iM7 = b31Var.m();
                        iArr2 = new int[iM6];
                        for (i21 = 0; i21 < iM6; i21++) {
                            if (i21 > 0) {
                                i24 = iArr2[i21 - 1];
                            } else {
                                i24 = 0;
                            }
                            iArr2[i21] = i24 - (b31Var.m() + 1);
                            b31Var.s();
                        }
                        iArr3 = new int[iM7];
                        for (i22 = 0; i22 < iM7; i22++) {
                            if (i22 > 0) {
                                i23 = iArr3[i22 - 1];
                            } else {
                                i23 = 0;
                            }
                            iArr3[i22] = b31Var.m() + 1 + i23;
                            b31Var.s();
                        }
                        i11 = iM6;
                        i10 = iM7;
                        iArr = iArr2;
                        iArrCopyOf = iArr3;
                    }
                    i9++;
                    i4 = i4;
                    iM4 = iM4;
                    iMax = iMax;
                }
                int i53 = i4;
                int i54 = iMax;
                if (b31Var.h()) {
                    iM5 = b31Var.m();
                    for (i20 = 0; i20 < iM5; i20++) {
                        b31Var.t(iM3 + 5);
                    }
                }
                b31Var.t(2);
                f2 = 1.0f;
                if (b31Var.h()) {
                    if (b31Var.h()) {
                        i17 = b31Var.i(8);
                        if (i17 == 255) {
                            i18 = b31Var.i(16);
                            i19 = b31Var.i(16);
                            if (i18 != 0 && i19 != 0) {
                                f2 = i18 / i19;
                            }
                        } else if (i17 < 17) {
                            f2 = c[i17];
                        } else {
                            ij6.t(i17, "Unexpected aspect_ratio_idc value: ");
                        }
                    }
                    if (b31Var.h()) {
                        b31Var.s();
                    }
                    if (b31Var.h()) {
                        b31Var.t(3);
                        if (b31Var.h()) {
                            i16 = 1;
                        } else {
                            i16 = 2;
                        }
                        if (b31Var.h()) {
                            int i55 = b31Var.i(8);
                            int i56 = b31Var.i(8);
                            b31Var.t(8);
                            iF = pd1.f(i55);
                            iG = pd1.g(i56);
                        } else {
                            iF = -1;
                            iG = -1;
                        }
                    } else if (ve9Var != null || (hu6Var = (hu6) ve9Var.e) == null) {
                        iF = -1;
                        iG = -1;
                        i16 = -1;
                    } else {
                        ImmutableList immutableList4 = hu6Var.a;
                        int i57 = hu6Var.b[i53];
                        if (immutableList4.size() > i57) {
                            lu6 lu6Var = (lu6) immutableList4.get(i57);
                            int i58 = lu6Var.a;
                            int i59 = lu6Var.b;
                            iG = lu6Var.c;
                            iF = i58;
                            i16 = i59;
                        } else {
                            iF = -1;
                            iG = -1;
                            i16 = -1;
                        }
                    }
                    if (b31Var.h()) {
                        b31Var.m();
                        b31Var.m();
                    }
                    b31Var.s();
                    if (b31Var.h()) {
                        iA *= 2;
                    }
                    i13 = iF;
                    i15 = iG;
                    i14 = i16;
                    i12 = iA;
                } else {
                    i12 = iA;
                    i13 = -1;
                    i14 = -1;
                    i15 = -1;
                }
                return new ju6(i33, gu6VarG, i8, i7, i6, i12, f2, i54, i13, i14, i15);
            }
            i8 = 0;
            i7 = 0;
            i6 = 0;
            iA = 0;
            iM3 = b31Var.m();
            if (z) {
                if (b31Var.h()) {
                    i30 = 0;
                } else {
                    i30 = i33;
                }
                iMax = -1;
                while (i30 <= i33) {
                    b31Var.m();
                    iMax = Math.max(b31Var.m(), iMax);
                    b31Var.m();
                    i30++;
                }
            } else {
                iMax = -1;
            }
            b31Var.m();
            b31Var.m();
            b31Var.m();
            b31Var.m();
            b31Var.m();
            b31Var.m();
            if (b31Var.h()) {
                if (z) {
                    zH = b31Var.h();
                } else {
                    zH = false;
                }
                i25 = 6;
                if (zH) {
                    b31Var.t(6);
                } else if (b31Var.h()) {
                    i26 = 0;
                    while (i26 < i31) {
                        i27 = 0;
                        while (i27 < i25) {
                            if (b31Var.h()) {
                                b31Var.m();
                            } else {
                                iMin = Math.min(64, 1 << ((i26 << 1) + 4));
                                if (i26 > 1) {
                                    b31Var.n();
                                }
                                while (i28 < iMin) {
                                    b31Var.n();
                                }
                            }
                            if (i26 == 3) {
                                i29 = 3;
                            } else {
                                i29 = 1;
                            }
                            i27 += i29;
                            i25 = 6;
                        }
                        i26++;
                        i31 = 4;
                        i25 = 6;
                    }
                }
            }
            b31Var.t(2);
            if (b31Var.h()) {
                b31Var.t(8);
                b31Var.m();
                b31Var.m();
                b31Var.s();
            }
            iM4 = b31Var.m();
            iArr = new int[0];
            iArrCopyOf = new int[0];
            i9 = 0;
            i10 = -1;
            i11 = -1;
            while (i9 < iM4) {
                if (i9 == 0) {
                    iM6 = b31Var.m();
                    iM7 = b31Var.m();
                    iArr2 = new int[iM6];
                    while (i21 < iM6) {
                        if (i21 > 0) {
                            i24 = iArr2[i21 - 1];
                        } else {
                            i24 = 0;
                        }
                        iArr2[i21] = i24 - (b31Var.m() + 1);
                        b31Var.s();
                    }
                    iArr3 = new int[iM7];
                    while (i22 < iM7) {
                        if (i22 > 0) {
                            i23 = iArr3[i22 - 1];
                        } else {
                            i23 = 0;
                        }
                        iArr3[i22] = b31Var.m() + 1 + i23;
                        b31Var.s();
                    }
                    i11 = iM6;
                    i10 = iM7;
                    iArr = iArr2;
                    iArrCopyOf = iArr3;
                } else {
                    iM6 = b31Var.m();
                    iM7 = b31Var.m();
                    iArr2 = new int[iM6];
                    while (i21 < iM6) {
                        if (i21 > 0) {
                            i24 = iArr2[i21 - 1];
                        } else {
                            i24 = 0;
                        }
                        iArr2[i21] = i24 - (b31Var.m() + 1);
                        b31Var.s();
                    }
                    iArr3 = new int[iM7];
                    while (i22 < iM7) {
                        if (i22 > 0) {
                            i23 = iArr3[i22 - 1];
                        } else {
                            i23 = 0;
                        }
                        iArr3[i22] = b31Var.m() + 1 + i23;
                        b31Var.s();
                    }
                    i11 = iM6;
                    i10 = iM7;
                    iArr = iArr2;
                    iArrCopyOf = iArr3;
                }
                i9++;
                i4 = i4;
                iM4 = iM4;
                iMax = iMax;
            }
            int i510 = i4;
            int i511 = iMax;
            if (b31Var.h()) {
                iM5 = b31Var.m();
                while (i20 < iM5) {
                    b31Var.t(iM3 + 5);
                }
            }
            b31Var.t(2);
            f2 = 1.0f;
            if (b31Var.h()) {
                if (b31Var.h()) {
                    i17 = b31Var.i(8);
                    if (i17 == 255) {
                        i18 = b31Var.i(16);
                        i19 = b31Var.i(16);
                        if (i18 != 0) {
                            f2 = i18 / i19;
                        }
                    } else if (i17 < 17) {
                        f2 = c[i17];
                    } else {
                        ij6.t(i17, "Unexpected aspect_ratio_idc value: ");
                    }
                }
                if (b31Var.h()) {
                    b31Var.s();
                }
                if (b31Var.h()) {
                    b31Var.t(3);
                    if (b31Var.h()) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                    if (b31Var.h()) {
                        int i512 = b31Var.i(8);
                        int i513 = b31Var.i(8);
                        b31Var.t(8);
                        iF = pd1.f(i512);
                        iG = pd1.g(i513);
                    } else {
                        iF = -1;
                        iG = -1;
                    }
                } else if (ve9Var != null) {
                    iF = -1;
                    iG = -1;
                    i16 = -1;
                } else {
                    iF = -1;
                    iG = -1;
                    i16 = -1;
                }
                if (b31Var.h()) {
                    b31Var.m();
                    b31Var.m();
                }
                b31Var.s();
                if (b31Var.h()) {
                    iA *= 2;
                }
                i13 = iF;
                i15 = iG;
                i14 = i16;
                i12 = iA;
            } else {
                i12 = iA;
                i13 = -1;
                i14 = -1;
                i15 = -1;
            }
            return new ju6(i33, gu6VarG, i8, i7, i6, i12, f2, i511, i13, i14, i15);
        }
        int iM9 = b31Var.m();
        if (iM9 == 3) {
            b31Var.s();
        }
        int iM10 = b31Var.m();
        int iM11 = b31Var.m();
        if (b31Var.h()) {
            int iM12 = b31Var.m();
            int iM13 = b31Var.m();
            int iM14 = b31Var.m();
            int iM15 = b31Var.m();
            if (iM9 != 1 && iM9 != 2) {
                i32 = 1;
            }
            int iA2 = do3.a(iM12, iM13, i32, iM10);
            iA = do3.a(iM14, iM15, iM9 == 1 ? 2 : 1, iM11);
            i5 = iA2;
        } else {
            iA = iM11;
            i5 = iM10;
        }
        iM = b31Var.m();
        iM2 = b31Var.m();
        i8 = iM;
        i7 = iM2;
        i6 = i5;
        iM3 = b31Var.m();
        if (z) {
            if (b31Var.h()) {
                i30 = 0;
            } else {
                i30 = i33;
            }
            iMax = -1;
            while (i30 <= i33) {
                b31Var.m();
                iMax = Math.max(b31Var.m(), iMax);
                b31Var.m();
                i30++;
            }
        } else {
            iMax = -1;
        }
        b31Var.m();
        b31Var.m();
        b31Var.m();
        b31Var.m();
        b31Var.m();
        b31Var.m();
        if (b31Var.h()) {
            if (z) {
                zH = b31Var.h();
            } else {
                zH = false;
            }
            i25 = 6;
            if (zH) {
                b31Var.t(6);
            } else if (b31Var.h()) {
                i26 = 0;
                while (i26 < i31) {
                    i27 = 0;
                    while (i27 < i25) {
                        if (b31Var.h()) {
                            b31Var.m();
                        } else {
                            iMin = Math.min(64, 1 << ((i26 << 1) + 4));
                            if (i26 > 1) {
                                b31Var.n();
                            }
                            while (i28 < iMin) {
                                b31Var.n();
                            }
                        }
                        if (i26 == 3) {
                            i29 = 3;
                        } else {
                            i29 = 1;
                        }
                        i27 += i29;
                        i25 = 6;
                    }
                    i26++;
                    i31 = 4;
                    i25 = 6;
                }
            }
        }
        b31Var.t(2);
        if (b31Var.h()) {
            b31Var.t(8);
            b31Var.m();
            b31Var.m();
            b31Var.s();
        }
        iM4 = b31Var.m();
        iArr = new int[0];
        iArrCopyOf = new int[0];
        i9 = 0;
        i10 = -1;
        i11 = -1;
        while (i9 < iM4) {
            if (i9 == 0) {
                iM6 = b31Var.m();
                iM7 = b31Var.m();
                iArr2 = new int[iM6];
                while (i21 < iM6) {
                    if (i21 > 0) {
                        i24 = iArr2[i21 - 1];
                    } else {
                        i24 = 0;
                    }
                    iArr2[i21] = i24 - (b31Var.m() + 1);
                    b31Var.s();
                }
                iArr3 = new int[iM7];
                while (i22 < iM7) {
                    if (i22 > 0) {
                        i23 = iArr3[i22 - 1];
                    } else {
                        i23 = 0;
                    }
                    iArr3[i22] = b31Var.m() + 1 + i23;
                    b31Var.s();
                }
                i11 = iM6;
                i10 = iM7;
                iArr = iArr2;
                iArrCopyOf = iArr3;
            } else {
                iM6 = b31Var.m();
                iM7 = b31Var.m();
                iArr2 = new int[iM6];
                while (i21 < iM6) {
                    if (i21 > 0) {
                        i24 = iArr2[i21 - 1];
                    } else {
                        i24 = 0;
                    }
                    iArr2[i21] = i24 - (b31Var.m() + 1);
                    b31Var.s();
                }
                iArr3 = new int[iM7];
                while (i22 < iM7) {
                    if (i22 > 0) {
                        i23 = iArr3[i22 - 1];
                    } else {
                        i23 = 0;
                    }
                    iArr3[i22] = b31Var.m() + 1 + i23;
                    b31Var.s();
                }
                i11 = iM6;
                i10 = iM7;
                iArr = iArr2;
                iArrCopyOf = iArr3;
            }
            i9++;
            i4 = i4;
            iM4 = iM4;
            iMax = iMax;
        }
        int i514 = i4;
        int i515 = iMax;
        if (b31Var.h()) {
            iM5 = b31Var.m();
            while (i20 < iM5) {
                b31Var.t(iM3 + 5);
            }
        }
        b31Var.t(2);
        f2 = 1.0f;
        if (b31Var.h()) {
            if (b31Var.h()) {
                i17 = b31Var.i(8);
                if (i17 == 255) {
                    i18 = b31Var.i(16);
                    i19 = b31Var.i(16);
                    if (i18 != 0) {
                        f2 = i18 / i19;
                    }
                } else if (i17 < 17) {
                    f2 = c[i17];
                } else {
                    ij6.t(i17, "Unexpected aspect_ratio_idc value: ");
                }
            }
            if (b31Var.h()) {
                b31Var.s();
            }
            if (b31Var.h()) {
                b31Var.t(3);
                if (b31Var.h()) {
                    i16 = 1;
                } else {
                    i16 = 2;
                }
                if (b31Var.h()) {
                    int i516 = b31Var.i(8);
                    int i517 = b31Var.i(8);
                    b31Var.t(8);
                    iF = pd1.f(i516);
                    iG = pd1.g(i517);
                } else {
                    iF = -1;
                    iG = -1;
                }
            } else if (ve9Var != null) {
                iF = -1;
                iG = -1;
                i16 = -1;
            } else {
                iF = -1;
                iG = -1;
                i16 = -1;
            }
            if (b31Var.h()) {
                b31Var.m();
                b31Var.m();
            }
            b31Var.s();
            if (b31Var.h()) {
                iA *= 2;
            }
            i13 = iF;
            i15 = iG;
            i14 = i16;
            i12 = iA;
        } else {
            i12 = iA;
            i13 = -1;
            i14 = -1;
            i15 = -1;
        }
        return new ju6(i33, gu6VarG, i8, i7, i6, i12, f2, i515, i13, i14, i15);
    }

    /* JADX WARN: Code duplicated, block: B:472:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    /* JADX WARN: Code duplicated, block: B:65:0x0128  */
    /* JADX WARN: Code duplicated, block: B:67:0x012e  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    /* JADX WARN: Code duplicated, block: B:74:0x014b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0153  */
    /* JADX WARN: Multi-variable type inference failed */
    public static ve9 J(int i2, int i3, byte[] bArr) {
        int[] iArr;
        hu6 hu6Var;
        int i4;
        int i5;
        int i6;
        ImmutableList immutableList;
        boolean[][] zArr;
        int i7;
        boolean[][] zArr2;
        int[] iArr2;
        int[] iArr3;
        int i8;
        boolean zH;
        int i9;
        int i10;
        int i11;
        boolean zH2;
        boolean zH3;
        int iM;
        int i12;
        int i13;
        int i14;
        boolean z;
        boolean z2;
        b31 b31Var = new b31(i2, i3, 4, bArr);
        F(b31Var);
        b31Var.t(4);
        boolean zH4 = b31Var.h();
        boolean zH5 = b31Var.h();
        int i15 = b31Var.i(6);
        int i16 = i15 + 1;
        int i17 = b31Var.i(3);
        b31Var.t(17);
        gu6 gu6VarG = G(b31Var, true, i17, null);
        for (int i18 = b31Var.h() ? 0 : i17; i18 <= i17; i18++) {
            b31Var.m();
            b31Var.m();
            b31Var.m();
        }
        int i19 = b31Var.i(6);
        int iM2 = b31Var.m() + 1;
        int i20 = 6;
        hu6 hu6Var2 = new hu6(ImmutableList.of(gu6VarG), new int[1], 0);
        boolean z3 = i16 >= 2 && iM2 >= 2;
        boolean z4 = zH4 && zH5;
        int i21 = i19 + 1;
        boolean z5 = i21 >= i16;
        if (!z3 || !z4 || !z5) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, iM2, i21);
        int i22 = 1;
        int[] iArr5 = new int[iM2];
        int[] iArr6 = new int[iM2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i23 = 1; i23 < iM2; i23++) {
            int i24 = 0;
            for (int i25 = 0; i25 <= i19; i25++) {
                if (b31Var.h()) {
                    iArr4[i23][i24] = i25;
                    iArr6[i23] = i25;
                    i24++;
                }
                iArr5[i23] = i24;
            }
        }
        if (b31Var.h()) {
            b31Var.t(64);
            if (b31Var.h()) {
                b31Var.m();
            }
            int iM3 = b31Var.m();
            int i26 = 0;
            while (i26 < iM3) {
                b31Var.m();
                if (i26 == 0 || b31Var.h()) {
                    boolean zH6 = b31Var.h();
                    boolean zH7 = b31Var.h();
                    z2 = zH6;
                    z = zH7;
                    if (zH6 || zH7) {
                        zH = b31Var.h();
                        if (zH) {
                            b31Var.t(19);
                        }
                        b31Var.t(8);
                        if (zH) {
                            b31Var.t(4);
                        }
                        b31Var.t(15);
                        i10 = zH6;
                        i9 = zH7;
                    }
                    i11 = 0;
                    while (i11 <= i17) {
                        zH2 = b31Var.h();
                        if (!zH2) {
                            zH2 = b31Var.h();
                        }
                        if (zH2) {
                            b31Var.m();
                            zH3 = false;
                        } else {
                            zH3 = b31Var.h();
                        }
                        if (zH3) {
                            iM = 0;
                        } else {
                            iM = b31Var.m();
                        }
                        int[][] iArr7 = iArr4;
                        i12 = i10 + i9;
                        int[] iArr8 = iArr6;
                        i13 = 0;
                        while (i13 < i12) {
                            int i27 = i12;
                            for (i14 = 0; i14 <= iM; i14++) {
                                b31Var.m();
                                b31Var.m();
                                if (zH) {
                                    b31Var.m();
                                    b31Var.m();
                                }
                                b31Var.s();
                            }
                            i13++;
                            i12 = i27;
                        }
                        i11++;
                        i26 = i26;
                        iArr4 = iArr7;
                        iArr6 = iArr8;
                    }
                    i26++;
                } else {
                    z2 = false;
                    z = false;
                }
                zH = false;
                i10 = z2;
                i9 = z;
                i11 = 0;
                while (i11 <= i17) {
                    zH2 = b31Var.h();
                    if (!zH2) {
                        zH2 = b31Var.h();
                    }
                    if (zH2) {
                        b31Var.m();
                        zH3 = false;
                    } else {
                        zH3 = b31Var.h();
                    }
                    if (zH3) {
                        iM = b31Var.m();
                    } else {
                        iM = 0;
                    }
                    int[][] iArr9 = iArr4;
                    i12 = i10 + i9;
                    int[] iArr10 = iArr6;
                    i13 = 0;
                    while (i13 < i12) {
                        int i28 = i12;
                        while (i14 <= iM) {
                            b31Var.m();
                            b31Var.m();
                            if (zH) {
                                b31Var.m();
                                b31Var.m();
                            }
                            b31Var.s();
                        }
                        i13++;
                        i12 = i28;
                    }
                    i11++;
                    i26 = i26;
                    iArr4 = iArr9;
                    iArr6 = iArr10;
                }
                i26++;
            }
        }
        int[][] iArr11 = iArr4;
        int[] iArr12 = iArr6;
        if (!b31Var.h()) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        int i29 = b31Var.e;
        if (i29 > 0) {
            b31Var.t(8 - i29);
        }
        gu6 gu6VarG2 = G(b31Var, false, i17, gu6VarG);
        boolean zH8 = b31Var.h();
        boolean[] zArr3 = new boolean[16];
        int i30 = 0;
        for (int i31 = 0; i31 < 16; i31++) {
            boolean zH9 = b31Var.h();
            zArr3[i31] = zH9;
            if (zH9) {
                i30++;
            }
        }
        if (i30 == 0 || !zArr3[1]) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        int[] iArr13 = new int[i30];
        for (int i32 = 0; i32 < i30 - (zH8 ? 1 : 0); i32++) {
            iArr13[i32] = b31Var.i(3);
        }
        int[] iArr14 = new int[i30 + 1];
        if (zH8) {
            int i33 = 1;
            while (i33 < i30) {
                int[] iArr15 = iArr14;
                for (int i34 = 0; i34 < i33; i34++) {
                    iArr15[i33] = iArr13[i34] + 1 + iArr15[i33];
                }
                i33++;
                iArr14 = iArr15;
            }
            iArr = iArr14;
            iArr[i30] = 6;
        } else {
            iArr = iArr14;
        }
        int[][] iArr16 = (int[][]) Array.newInstance((Class<?>) cls, i16, i30);
        int[] iArr17 = new int[i16];
        iArr17[0] = 0;
        boolean zH10 = b31Var.h();
        int i35 = 1;
        while (i35 < i16) {
            if (zH10) {
                i8 = i35;
                iArr17[i8] = b31Var.i(i20);
            } else {
                i8 = i35;
                iArr17[i8] = i8;
            }
            if (zH8) {
                int i36 = 0;
                while (i36 < i30) {
                    int i37 = i36 + 1;
                    iArr16[i8][i36] = (iArr17[i8] & ((1 << iArr[i37]) - 1)) >> iArr[i36];
                    i36 = i37;
                }
            } else {
                int i38 = 0;
                while (i38 < i30) {
                    int i39 = i38;
                    iArr16[i8][i39] = b31Var.i(iArr13[i38] + 1);
                    i38 = i39 + 1;
                }
            }
            i35 = i8 + 1;
            i20 = 6;
        }
        int[] iArr18 = new int[i21];
        int i40 = 1;
        int i41 = 0;
        while (i41 < i16) {
            iArr18[iArr17[i41]] = -1;
            int[] iArr19 = iArr18;
            int i42 = 0;
            int i43 = 0;
            while (i42 < 16) {
                if (zArr3[i42]) {
                    if (i42 == i22) {
                        iArr19[iArr17[i41]] = iArr16[i41][i43];
                    }
                    i43++;
                }
                i42++;
                i22 = 1;
            }
            if (i41 > 0) {
                int i44 = 0;
                while (true) {
                    if (i44 >= i41) {
                        i40++;
                        break;
                    }
                    int i45 = i44;
                    if (iArr19[iArr17[i41]] == iArr19[iArr17[i44]]) {
                        break;
                    }
                    i44 = i45 + 1;
                }
            }
            i41++;
            iArr18 = iArr19;
            i22 = 1;
        }
        int[] iArr20 = iArr18;
        int i46 = b31Var.i(4);
        if (i40 < 2 || i46 == 0) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        int[] iArr21 = new int[i40];
        for (int i47 = 0; i47 < i40; i47++) {
            iArr21[i47] = b31Var.i(i46);
        }
        int[] iArr22 = new int[i21];
        for (int i48 = 0; i48 < i16; i48++) {
            iArr22[Math.min(iArr17[i48], i19)] = i48;
        }
        ev4 ev4VarBuilder = ImmutableList.builder();
        int i49 = 0;
        while (i49 <= i19) {
            int[] iArr23 = iArr22;
            int i50 = i40;
            int iMin = Math.min(iArr20[i49], i50 - 1);
            ev4VarBuilder.d(new fu6(iArr23[i49], iMin >= 0 ? iArr21[iMin] : -1));
            i49++;
            iArr22 = iArr23;
            iArr17 = iArr17;
            i40 = i50;
        }
        int[] iArr24 = iArr17;
        ImmutableList immutableListH = ev4VarBuilder.b();
        if (((fu6) immutableListH.get(0)).b == -1) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        int i51 = 1;
        while (true) {
            if (i51 > i19) {
                i51 = -1;
                break;
            }
            if (((fu6) immutableListH.get(i51)).b != -1) {
                break;
            }
            i51++;
        }
        if (i51 == -1) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i16, i16);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i16, i16);
        for (int i52 = 1; i52 < i16; i52++) {
            for (int i53 = 0; i53 < i52; i53++) {
                boolean[] zArr6 = zArr4[i52];
                boolean[] zArr7 = zArr5[i52];
                boolean zH11 = b31Var.h();
                zArr7[i53] = zH11;
                zArr6[i53] = zH11;
            }
        }
        for (int i54 = 1; i54 < i16; i54++) {
            int i55 = 0;
            while (i55 < i15) {
                boolean[][] zArr8 = zArr4;
                for (int i56 = 0; i56 < i54; i56++) {
                    boolean[] zArr9 = zArr5[i54];
                    if (zArr9[i56] && zArr5[i56][i55]) {
                        zArr9[i55] = true;
                        break;
                    }
                }
                i55++;
                zArr4 = zArr8;
            }
        }
        boolean[][] zArr10 = zArr4;
        int[] iArr25 = new int[i21];
        for (int i57 = 0; i57 < i16; i57++) {
            int i58 = 0;
            for (int i59 = 0; i59 < i57; i59++) {
                i58 += zArr10[i57][i59] ? 1 : 0;
            }
            iArr25[iArr24[i57]] = i58;
        }
        int i60 = 0;
        for (int i61 = 0; i61 < i16; i61++) {
            if (iArr25[iArr24[i61]] == 0) {
                i60++;
            }
        }
        if (i60 > 1) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        int[] iArr26 = new int[i16];
        int[] iArr27 = new int[iM2];
        if (b31Var.h()) {
            int i62 = 0;
            while (i62 < i16) {
                int i63 = i62;
                iArr26[i63] = b31Var.i(3);
                i62 = i63 + 1;
            }
        } else {
            Arrays.fill(iArr26, 0, i16, i17);
        }
        int i64 = 0;
        while (i64 < iM2) {
            int i65 = i64;
            boolean[][] zArr11 = zArr5;
            int[] iArr28 = iArr26;
            int iMax = 0;
            for (int i66 = 0; i66 < iArr5[i65]; i66++) {
                iMax = Math.max(iMax, iArr28[((fu6) immutableListH.get(iArr11[i65][i66])).a]);
            }
            iArr27[i65] = iMax + 1;
            i64 = i65 + 1;
            zArr5 = zArr11;
            iArr26 = iArr28;
        }
        boolean[][] zArr12 = zArr5;
        if (b31Var.h()) {
            int i67 = 0;
            while (i67 < i15) {
                int i68 = i67 + 1;
                int i69 = i68;
                while (i69 < i16) {
                    if (zArr10[i69][i67]) {
                        b31Var.t(3);
                    }
                    i69++;
                    i15 = i15;
                }
                i67 = i68;
            }
        }
        b31Var.s();
        int iM4 = b31Var.m() + 1;
        ev4 ev4VarBuilder2 = ImmutableList.builder();
        ev4VarBuilder2.d(gu6VarG);
        if (iM4 > 1) {
            ev4VarBuilder2.d(gu6VarG2);
            for (int i70 = 2; i70 < iM4; i70++) {
                gu6VarG2 = G(b31Var, b31Var.h(), i17, gu6VarG2);
                ev4VarBuilder2.d(gu6VarG2);
            }
        }
        ImmutableList immutableListH2 = ev4VarBuilder2.b();
        int iM5 = b31Var.m() + iM2;
        if (iM5 > iM2) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        int i71 = b31Var.i(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iM5, i21);
        int[] iArr29 = new int[iM5];
        int i72 = 0;
        int[] iArr30 = new int[iM5];
        int i73 = 0;
        while (i73 < iM2) {
            iArr29[i73] = i72;
            iArr30[i73] = iArr12[i73];
            if (i71 == 0) {
                i7 = i73;
                zArr2 = zArr13;
                iArr2 = iArr29;
                iArr3 = iArr27;
                Arrays.fill(zArr13[i7], i72, iArr5[i7], true);
                iArr2[i7] = iArr5[i7];
            } else {
                i7 = i73;
                zArr2 = zArr13;
                iArr2 = iArr29;
                iArr3 = iArr27;
                if (i71 == 1) {
                    int i74 = iArr12[i7];
                    for (int i75 = 0; i75 < iArr5[i7]; i75++) {
                        zArr2[i7][i75] = iArr11[i7][i75] == i74;
                    }
                    iArr2[i7] = 1;
                } else {
                    i72 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i73 = i7 + 1;
                zArr13 = zArr2;
                iArr29 = iArr2;
                iArr27 = iArr3;
            }
            i72 = 0;
            i73 = i7 + 1;
            zArr13 = zArr2;
            iArr29 = iArr2;
            iArr27 = iArr3;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr31 = iArr29;
        int[] iArr32 = iArr27;
        int[] iArr33 = new int[i21];
        int i76 = 2;
        int[] iArr34 = new int[2];
        iArr34[1] = i21;
        iArr34[i72] = iM5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr34);
        int i77 = 1;
        int i78 = 0;
        while (i77 < iM5) {
            if (i71 == i76) {
                for (int i79 = 0; i79 < iArr5[i77]; i79++) {
                    zArr14[i77][i79] = b31Var.h();
                    int i80 = iArr31[i77];
                    boolean z6 = zArr14[i77][i79];
                    iArr31[i77] = i80 + (z6 ? 1 : 0);
                    if (z6) {
                        iArr30[i77] = iArr11[i77][i79];
                    }
                }
            }
            if (i78 == 0 && iArr11[i77][0] == 0 && zArr14[i77][0]) {
                for (int i81 = 1; i81 < iArr5[i77]; i81++) {
                    if (iArr11[i77][i81] == i51 && zArr14[i77][i51]) {
                        i78 = i77;
                    }
                }
            }
            int i82 = 0;
            while (i82 < iArr5[i77]) {
                if (iM4 > 1) {
                    zArr15[i77][i82] = zArr14[i77][i82];
                    immutableList = immutableListH2;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iC = cy2.c(iM4);
                    if (!zArr[i77][i82]) {
                        int i83 = ((fu6) immutableListH.get(iArr11[i77][i82])).a;
                        int i84 = 0;
                        while (i84 < i82) {
                            int i85 = i84;
                            if (zArr12[i83][((fu6) immutableListH.get(iArr11[i77][i85])).a]) {
                                zArr[i77][i82] = true;
                                break;
                            }
                            i84 = i85 + 1;
                        }
                    }
                    if (zArr[i77][i82]) {
                        if (i78 <= 0 || i77 != i78) {
                            b31Var.t(iC);
                        } else {
                            iArr33[i82] = b31Var.i(iC);
                        }
                    }
                } else {
                    immutableList = immutableListH2;
                    zArr = zArr15;
                }
                i82++;
                immutableListH2 = immutableList;
                zArr15 = zArr;
            }
            ImmutableList immutableList2 = immutableListH2;
            boolean[][] zArr16 = zArr15;
            if (iArr31[i77] == 1 && iArr25[iArr30[i77]] > 0) {
                b31Var.s();
            }
            i77++;
            immutableListH2 = immutableList2;
            zArr15 = zArr16;
            i76 = 2;
        }
        ImmutableList immutableList3 = immutableListH2;
        boolean[][] zArr17 = zArr15;
        if (i78 == 0) {
            return new ve9((ImmutableList) null, hu6Var2, (ee6) null, (hu6) null);
        }
        int iM6 = b31Var.m();
        int i86 = iM6 + 1;
        ev4 ev4VarBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(i86);
        int[] iArr35 = new int[i16];
        int i87 = 0;
        while (i87 < i86) {
            int i88 = b31Var.i(16);
            int i89 = b31Var.i(16);
            if (b31Var.h()) {
                i4 = b31Var.i(2);
                if (i4 == 3) {
                    b31Var.s();
                }
                i5 = b31Var.i(4);
                i6 = b31Var.i(4);
            } else {
                i4 = 0;
                i5 = 0;
                i6 = 0;
            }
            if (b31Var.h()) {
                int iM7 = b31Var.m();
                int iM8 = b31Var.m();
                int iM9 = b31Var.m();
                int iM10 = b31Var.m();
                i88 = do3.a(iM7, iM8, (i4 == 1 || i4 == 2) ? 2 : 1, i88);
                i89 = do3.a(iM9, iM10, i4 == 1 ? 2 : 1, i89);
            }
            ev4VarBuilderWithExpectedSize.d(new iu6(i4, i5, i6, i88, i89));
            i87++;
            immutableList3 = immutableList3;
            immutableListH = immutableListH;
            iArr33 = iArr33;
        }
        ImmutableList immutableList4 = immutableListH;
        int[] iArr36 = iArr33;
        ImmutableList immutableList5 = immutableList3;
        if (i86 <= 1 || !b31Var.h()) {
            for (int i90 = 1; i90 < i16; i90++) {
                iArr35[i90] = Math.min(i90, iM6);
            }
        } else {
            double d2 = i86;
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iC2 = cy2.c(d2);
            for (int i91 = 1; i91 < i16; i91++) {
                iArr35[i91] = b31Var.i(iC2);
            }
        }
        ee6 ee6Var = new ee6(ev4VarBuilderWithExpectedSize.b(), iArr35);
        b31Var.t(2);
        for (int i92 = 1; i92 < i16; i92++) {
            if (iArr25[iArr24[i92]] == 0) {
                b31Var.s();
            }
        }
        for (int i93 = 1; i93 < iM5; i93++) {
            boolean zH12 = b31Var.h();
            int i94 = 0;
            while (i94 < iArr32[i93]) {
                if ((i94 <= 0 || !zH12) ? i94 == 0 : b31Var.h()) {
                    for (int i95 = 0; i95 < iArr5[i93]; i95++) {
                        if (zArr17[i93][i95]) {
                            b31Var.m();
                        }
                    }
                    b31Var.m();
                    b31Var.m();
                }
                i94++;
            }
        }
        int iM11 = b31Var.m() + 2;
        if (b31Var.h()) {
            b31Var.t(iM11);
        } else {
            for (int i96 = 1; i96 < i16; i96++) {
                for (int i97 = 0; i97 < i96; i97++) {
                    if (zArr10[i96][i97]) {
                        b31Var.t(iM11);
                    }
                }
            }
        }
        int iM12 = b31Var.m();
        for (int i98 = 1; i98 <= iM12; i98++) {
            b31Var.t(8);
        }
        if (b31Var.h()) {
            int i99 = b31Var.e;
            if (i99 > 0) {
                b31Var.t(8 - i99);
            }
            if (!b31Var.h() ? b31Var.h() : true) {
                b31Var.s();
            }
            boolean zH13 = b31Var.h();
            boolean zH14 = b31Var.h();
            if (zH13 || zH14) {
                for (int i100 = 0; i100 < iM2; i100++) {
                    for (int i101 = 0; i101 < iArr32[i100]; i101++) {
                        boolean zH15 = zH13 ? b31Var.h() : false;
                        boolean zH16 = zH14 ? b31Var.h() : false;
                        if (zH15) {
                            b31Var.t(32);
                        }
                        if (zH16) {
                            b31Var.t(18);
                        }
                    }
                }
            }
            boolean zH17 = b31Var.h();
            int i102 = zH17 ? b31Var.i(4) + 1 : i16;
            ev4 ev4VarBuilderWithExpectedSize2 = ImmutableList.builderWithExpectedSize(i102);
            int[] iArr37 = new int[i16];
            for (int i103 = 0; i103 < i102; i103++) {
                b31Var.t(3);
                int i104 = b31Var.h() ? 1 : 2;
                int iF = pd1.f(b31Var.i(8));
                int iG = pd1.g(b31Var.i(8));
                b31Var.t(8);
                ev4VarBuilderWithExpectedSize2.d(new lu6(iF, i104, iG));
            }
            if (zH17 && i102 > 1) {
                for (int i105 = 0; i105 < i16; i105++) {
                    iArr37[i105] = b31Var.i(4);
                }
            }
            hu6Var = new hu6(ev4VarBuilderWithExpectedSize2.b(), iArr37, 1);
        } else {
            hu6Var = null;
        }
        return new ve9(immutableList4, new hu6(immutableList5, iArr36, 0), ee6Var, hu6Var);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0199  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:106:0x01af  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:127:0x0208  */
    /* JADX WARN: Code duplicated, block: B:130:0x0213  */
    /* JADX WARN: Code duplicated, block: B:133:0x021c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0223  */
    /* JADX WARN: Code duplicated, block: B:139:0x022f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0253  */
    /* JADX WARN: Code duplicated, block: B:61:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0135  */
    /* JADX WARN: Code duplicated, block: B:67:0x013a  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0143  */
    /* JADX WARN: Code duplicated, block: B:73:0x0148  */
    /* JADX WARN: Code duplicated, block: B:74:0x014b  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0189  */
    /* JADX WARN: Code duplicated, block: B:98:0x018f  */
    public static ou6 K(int i2, int i3, byte[] bArr) {
        int iM;
        int iM2;
        int i4;
        boolean z;
        int i5;
        int iM3;
        boolean z2;
        boolean zH;
        int i6;
        int iA;
        int iA2;
        int i7;
        int iM4;
        int iF;
        float f2;
        int i8;
        int i9;
        float f3;
        int i10;
        int iG;
        boolean zH2;
        boolean zH3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        b31 b31Var = new b31(i2 + 1, i3, 4, bArr);
        int i17 = b31Var.i(8);
        int i18 = b31Var.i(8);
        int i19 = b31Var.i(8);
        int iM5 = b31Var.m();
        if (i17 == 100 || i17 == 110 || i17 == 122 || i17 == 244 || i17 == 44 || i17 == 83 || i17 == 86 || i17 == 118 || i17 == 128 || i17 == 138) {
            iM = b31Var.m();
            boolean zH4 = iM == 3 ? b31Var.h() : false;
            int iM6 = b31Var.m();
            iM2 = b31Var.m();
            b31Var.s();
            if (b31Var.h()) {
                int i20 = iM != 3 ? 8 : 12;
                i4 = 16;
                int i21 = 0;
                while (i21 < i20) {
                    if (b31Var.h()) {
                        int i22 = i21 < 6 ? 16 : 64;
                        int iN = 8;
                        int i23 = 8;
                        for (int i24 = 0; i24 < i22; i24++) {
                            if (iN != 0) {
                                iN = ((b31Var.n() + i23) + 256) % 256;
                            }
                            if (iN != 0) {
                                i23 = iN;
                            }
                        }
                    }
                    i21++;
                }
            } else {
                i4 = 16;
            }
            z = zH4;
            i5 = iM6;
        } else {
            iM = 1;
            i4 = 16;
            i5 = 0;
            z = false;
            iM2 = 0;
        }
        int iM7 = b31Var.m() + 4;
        int iM8 = b31Var.m();
        if (iM8 != 0) {
            if (iM8 == 1) {
                boolean zH5 = b31Var.h();
                b31Var.n();
                b31Var.n();
                long jM = b31Var.m();
                z2 = zH5;
                for (int i25 = 0; i25 < jM; i25++) {
                    b31Var.m();
                }
                iM3 = 0;
            } else {
                iM3 = 0;
            }
            b31Var.m();
            b31Var.s();
            int iM9 = b31Var.m() + 1;
            int iM10 = b31Var.m() + 1;
            zH = b31Var.h();
            i6 = 2 - (zH ? 1 : 0);
            int i26 = iM10 * i6;
            if (!zH) {
                b31Var.s();
            }
            b31Var.s();
            iA = iM9 * 16;
            iA2 = i26 * 16;
            if (b31Var.h()) {
                int iM11 = b31Var.m();
                int iM12 = b31Var.m();
                int iM13 = b31Var.m();
                int iM14 = b31Var.m();
                if (iM == 0) {
                    i7 = 1;
                    i16 = 1;
                } else {
                    if (iM == 3) {
                        i14 = 1;
                    } else {
                        i14 = 2;
                    }
                    i7 = 1;
                    if (iM == 1) {
                        i15 = 2;
                    } else {
                        i15 = 1;
                    }
                    i6 *= i15;
                    i16 = i14;
                }
                iA = do3.a(iM11, iM12, i16, iA);
                iA2 = do3.a(iM13, iM14, i6, iA2);
            } else {
                i19 = i19;
                i7 = 1;
            }
            iM4 = ((i17 != 44 || i17 == 86 || i17 == 100 || i17 == 110 || i17 == 122 || i17 == 244) && (i18 & 16) != 0) ? 0 : i4;
            iF = -1;
            f2 = 1.0f;
            if (b31Var.h()) {
                if (b31Var.h()) {
                    i11 = b31Var.i(8);
                    if (i11 == 255) {
                        int i27 = i4;
                        i12 = b31Var.i(i27);
                        i13 = b31Var.i(i27);
                        if (i12 != 0 && i13 != 0) {
                            f2 = i12 / i13;
                        }
                    } else if (i11 < 17) {
                        f2 = c[i11];
                    } else {
                        ij6.t(i11, "Unexpected aspect_ratio_idc value: ");
                    }
                }
                if (b31Var.h()) {
                    b31Var.s();
                }
                if (b31Var.h()) {
                    b31Var.t(3);
                    if (b31Var.h()) {
                        i10 = i7;
                    } else {
                        i10 = 2;
                    }
                    if (b31Var.h()) {
                        int i28 = b31Var.i(8);
                        int i29 = b31Var.i(8);
                        b31Var.t(8);
                        iF = pd1.f(i28);
                        iG = pd1.g(i29);
                    } else {
                        iG = -1;
                    }
                } else {
                    i10 = -1;
                    iG = -1;
                }
                if (b31Var.h()) {
                    b31Var.m();
                    b31Var.m();
                }
                if (b31Var.h()) {
                    b31Var.t(65);
                }
                zH2 = b31Var.h();
                if (zH2) {
                    W(b31Var);
                }
                zH3 = b31Var.h();
                if (zH3) {
                    W(b31Var);
                }
                if (zH2 || zH3) {
                    b31Var.s();
                }
                b31Var.s();
                if (b31Var.h()) {
                    b31Var.s();
                    b31Var.m();
                    b31Var.m();
                    b31Var.m();
                    b31Var.m();
                    iM4 = b31Var.m();
                    b31Var.m();
                }
                i9 = i10;
                i8 = iF;
                f3 = f2;
                iF = iG;
            } else {
                i8 = -1;
                i9 = -1;
                f3 = 1.0f;
            }
            return new ou6(i17, i18, i19, iM5, iA, iA2, f3, i5, iM2, z, zH, iM7, iM8, iM3, z2, i8, i9, iF, iM4);
        }
        iM3 = b31Var.m() + 4;
        z2 = false;
        b31Var.m();
        b31Var.s();
        int iM15 = b31Var.m() + 1;
        int iM16 = b31Var.m() + 1;
        zH = b31Var.h();
        i6 = 2 - (zH ? 1 : 0);
        int i210 = iM16 * i6;
        if (!zH) {
            b31Var.s();
        }
        b31Var.s();
        iA = iM15 * 16;
        iA2 = i210 * 16;
        if (b31Var.h()) {
            int iM17 = b31Var.m();
            int iM18 = b31Var.m();
            int iM19 = b31Var.m();
            int iM110 = b31Var.m();
            if (iM == 0) {
                i7 = 1;
                i16 = 1;
            } else {
                if (iM == 3) {
                    i14 = 1;
                } else {
                    i14 = 2;
                }
                i7 = 1;
                if (iM == 1) {
                    i15 = 2;
                } else {
                    i15 = 1;
                }
                i6 *= i15;
                i16 = i14;
            }
            iA = do3.a(iM17, iM18, i16, iA);
            iA2 = do3.a(iM19, iM110, i6, iA2);
        } else {
            i19 = i19;
            i7 = 1;
        }
        if (i17 != 44) {
        }
        iF = -1;
        f2 = 1.0f;
        if (b31Var.h()) {
            if (b31Var.h()) {
                i11 = b31Var.i(8);
                if (i11 == 255) {
                    int i211 = i4;
                    i12 = b31Var.i(i211);
                    i13 = b31Var.i(i211);
                    if (i12 != 0) {
                        f2 = i12 / i13;
                    }
                } else if (i11 < 17) {
                    f2 = c[i11];
                } else {
                    ij6.t(i11, "Unexpected aspect_ratio_idc value: ");
                }
            }
            if (b31Var.h()) {
                b31Var.s();
            }
            if (b31Var.h()) {
                b31Var.t(3);
                if (b31Var.h()) {
                    i10 = i7;
                } else {
                    i10 = 2;
                }
                if (b31Var.h()) {
                    int i212 = b31Var.i(8);
                    int i213 = b31Var.i(8);
                    b31Var.t(8);
                    iF = pd1.f(i212);
                    iG = pd1.g(i213);
                } else {
                    iG = -1;
                }
            } else {
                i10 = -1;
                iG = -1;
            }
            if (b31Var.h()) {
                b31Var.m();
                b31Var.m();
            }
            if (b31Var.h()) {
                b31Var.t(65);
            }
            zH2 = b31Var.h();
            if (zH2) {
                W(b31Var);
            }
            zH3 = b31Var.h();
            if (zH3) {
                W(b31Var);
            }
            if (zH2) {
                b31Var.s();
            } else {
                b31Var.s();
            }
            b31Var.s();
            if (b31Var.h()) {
                b31Var.s();
                b31Var.m();
                b31Var.m();
                b31Var.m();
                b31Var.m();
                iM4 = b31Var.m();
                b31Var.m();
            }
            i9 = i10;
            i8 = iF;
            f3 = f2;
            iF = iG;
        } else {
            i8 = -1;
            i9 = -1;
            f3 = 1.0f;
        }
        return new ou6(i17, i18, i19, iM5, iA, iA2, f3, i5, iM2, z, zH, iM7, iM8, iM3, z2, i8, i9, iF, iM4);
    }

    public static VastTag L(InputStream inputStream) throws Exception {
        if (inputStream == null) {
            throw new Exception();
        }
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParserNewPullParser.setInput(inputStream, null);
        int next = xmlPullParserNewPullParser.next();
        if (next == 1) {
            throw new Exception();
        }
        while (next != 3 && next != 1) {
            if (xmlPullParserNewPullParser.getEventType() != 2) {
                next = xmlPullParserNewPullParser.next();
            } else {
                if (VastXmlTag.a(xmlPullParserNewPullParser.getName(), "VAST")) {
                    return new VastTag(xmlPullParserNewPullParser);
                }
                next = xmlPullParserNewPullParser.next();
            }
        }
        return null;
    }

    public static VastTag M(String str) throws Exception {
        ByteArrayInputStream byteArrayInputStream;
        if (TextUtils.isEmpty(str)) {
            throw new Exception();
        }
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(str.getBytes(Charset.defaultCharset().name()));
                try {
                    VastTag vastTagL = L(byteArrayInputStream);
                    try {
                        byteArrayInputStream.close();
                        return vastTagL;
                    } catch (Exception e2) {
                        uza.c("VastXmlParser", e2);
                        return vastTagL;
                    }
                } catch (Exception e3) {
                    e = e3;
                    byteArrayInputStream2 = byteArrayInputStream;
                    uza.c("VastXmlParser", e);
                    throw new Exception();
                } catch (Throwable th) {
                    th = th;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception e4) {
                            uza.c("VastXmlParser", e4);
                        }
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = byteArrayInputStream2;
        }
    }

    public static z6a N(String str, g29 g29Var) {
        long j;
        Map mapBuild;
        Set set;
        g29Var.getClass();
        n29 n29VarO = g29Var.O("PRAGMA table_info(`" + str + "`)");
        try {
            long j2 = 0;
            if (n29VarO.N()) {
                int iK = ki1.k(n29VarO, "name");
                int iK2 = ki1.k(n29VarO, "type");
                int iK3 = ki1.k(n29VarO, "notnull");
                int iK4 = ki1.k(n29VarO, "pk");
                int iK5 = ki1.k(n29VarO, "dflt_value");
                MapBuilder mapBuilder = new MapBuilder();
                while (true) {
                    String strT0 = n29VarO.t0(iK);
                    j = j2;
                    mapBuilder.put(strT0, new w6a((int) n29VarO.getLong(iK4), strT0, n29VarO.t0(iK2), n29VarO.isNull(iK5) ? null : n29VarO.t0(iK5), n29VarO.getLong(iK3) != j2, 2));
                    if (!n29VarO.N()) {
                        break;
                    }
                    j2 = j;
                }
                mapBuild = mapBuilder.build();
                abc.t(n29VarO, null);
            } else {
                mapBuild = kotlin.collections.b.d();
                abc.t(n29VarO, null);
                j = 0;
            }
            n29 n29VarO2 = g29Var.O("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iK6 = ki1.k(n29VarO2, "id");
                int iK7 = ki1.k(n29VarO2, "seq");
                int iK8 = ki1.k(n29VarO2, "table");
                int iK9 = ki1.k(n29VarO2, "on_delete");
                int iK10 = ki1.k(n29VarO2, "on_update");
                List listJ = f6c.J(n29VarO2);
                n29VarO2.reset();
                SetBuilder setBuilder = new SetBuilder();
                while (n29VarO2.N()) {
                    if (n29VarO2.getLong(iK7) == j) {
                        int i2 = (int) n29VarO2.getLong(iK6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i3 = iK6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listJ) {
                            int i4 = iK7;
                            List list = listJ;
                            if (((fx3) obj).a == i2) {
                                arrayList3.add(obj);
                            }
                            iK7 = i4;
                            listJ = list;
                        }
                        int i5 = iK7;
                        List list2 = listJ;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList3.get(i6);
                            i6++;
                            fx3 fx3Var = (fx3) obj2;
                            arrayList.add(fx3Var.c);
                            arrayList2.add(fx3Var.d);
                            arrayList3 = arrayList3;
                        }
                        setBuilder.add(new x6a(n29VarO2.t0(iK8), n29VarO2.t0(iK9), n29VarO2.t0(iK10), arrayList, arrayList2));
                        iK6 = i3;
                        iK7 = i5;
                        listJ = list2;
                    }
                }
                Set setBuild = setBuilder.build();
                abc.t(n29VarO2, null);
                n29 n29VarO3 = g29Var.O("PRAGMA index_list(`" + str + "`)");
                try {
                    int iK11 = ki1.k(n29VarO3, "name");
                    int iK12 = ki1.k(n29VarO3, "origin");
                    int iK13 = ki1.k(n29VarO3, "unique");
                    if (iK11 == -1 || iK12 == -1 || iK13 == -1) {
                        abc.t(n29VarO3, null);
                        set = null;
                    } else {
                        SetBuilder setBuilder2 = new SetBuilder();
                        while (true) {
                            if (!n29VarO3.N()) {
                                Set setBuild2 = setBuilder2.build();
                                abc.t(n29VarO3, null);
                                set = setBuild2;
                                break;
                            }
                            if ("c".equals(n29VarO3.t0(iK12))) {
                                y6a y6aVarK = f6c.K(n29VarO3.getLong(iK13) == 1, n29VarO3.t0(iK11), g29Var);
                                if (y6aVarK == null) {
                                    abc.t(n29VarO3, null);
                                    set = null;
                                    break;
                                }
                                setBuilder2.add(y6aVarK);
                            }
                        }
                    }
                    return new z6a(str, mapBuild, setBuild, set);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        abc.t(n29VarO3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    abc.t(n29VarO2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                abc.t(n29VarO, th5);
                throw th6;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e A[PHI: r1
      0x003e: PHI (r1v10 java.lang.Double) = (r1v5 java.lang.Double), (r1v12 java.lang.Double) binds: [B:33:0x0061, B:21:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x004b A[Catch: Exception -> 0x0050, TRY_LEAVE, TryCatch #0 {Exception -> 0x0050, blocks: (B:23:0x0043, B:25:0x004b), top: B:46:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:46:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final tg O(ResponseInfo responseInfo) {
        Bundle responseExtras;
        Double dH;
        String string;
        double dDoubleValue;
        String string2;
        String string3 = null;
        if (responseInfo != null) {
            try {
                responseExtras = responseInfo.getResponseExtras();
            } catch (Exception unused) {
                responseExtras = null;
            }
        } else {
            responseExtras = null;
        }
        if (responseExtras == null) {
            return new tg(null, null, null);
        }
        try {
            responseExtras.isEmpty();
        } catch (Exception unused2) {
        }
        try {
            dH = Double.valueOf(responseExtras.getDouble("ad_value", Double.NaN));
        } catch (Exception unused3) {
            dH = null;
        }
        if (dH != null) {
            double dDoubleValue2 = dH.doubleValue();
            if (Math.abs(dDoubleValue2) > Double.MAX_VALUE || dDoubleValue2 == 0.0d) {
                dH = null;
            }
            if (dH == null) {
                try {
                    string = responseExtras.getString("ad_value_string");
                    if (string != null) {
                        dH = c.h(string);
                    } else {
                        dH = null;
                    }
                } catch (Exception unused4) {
                }
                if (dH != null || Math.abs(dH.doubleValue()) > Double.MAX_VALUE) {
                    dH = null;
                }
                dDoubleValue = dH != null ? dH.doubleValue() : 0.0d;
            }
        } else {
            string = responseExtras.getString("ad_value_string");
            if (string != null) {
                dH = c.h(string);
            } else {
                dH = null;
            }
            if (dH != null) {
                dH = null;
            } else {
                dH = null;
            }
            if (dH != null) {
            }
        }
        Double dValueOf = Double.valueOf(dDoubleValue);
        try {
            string2 = responseExtras.getString("ad_value_currency");
        } catch (Exception unused5) {
            string2 = null;
        }
        try {
            string3 = responseExtras.getString("ad_value_precision");
        } catch (Exception unused6) {
        }
        return new tg(dValueOf, string2, string3);
    }

    public static long P(gl7 gl7Var, int i2, int i3) {
        gl7Var.F(i2);
        if (gl7Var.a() < 5) {
            return C.TIME_UNSET;
        }
        int iG = gl7Var.g();
        if ((8388608 & iG) != 0 || ((2096896 & iG) >> 8) != i3 || (iG & 32) == 0 || gl7Var.t() < 7 || gl7Var.a() < 7 || (gl7Var.t() & 16) != 16) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        gl7Var.e(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x012e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0130  */
    /* JADX WARN: Code duplicated, block: B:69:0x016c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x016d  */
    public static final long R(long j, long j2, DurationUnit durationUnit) {
        long j3;
        long j4;
        long jK;
        durationUnit.getClass();
        long jK2 = d33.k(j2, durationUnit);
        long jY = 0;
        if (((j - 1) | 1) == Long.MAX_VALUE) {
            if (!d33.h(j2) || (j ^ jK2) >= 0) {
                return j;
            }
            zg0.p("Summing infinities of different signs");
            return 0L;
        }
        if (((jK2 - 1) | 1) != Long.MAX_VALUE) {
            long j5 = j + jK2;
            if (((jK2 ^ j5) & (j ^ j5)) < 0) {
                return j < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            return j5;
        }
        long j6 = d33.d;
        long j7 = d33.c;
        int i2 = ((int) j2) & 1;
        if (i2 != 0) {
            if (d33.h(j2)) {
                j3 = 1;
                int iSignum = Integer.signum(2);
                if (d33.h(j2)) {
                    if (iSignum == 0) {
                        zg0.p("Multiplying infinite duration by zero yields an undefined result.");
                        return 0L;
                    }
                    jY = iSignum > 0 ? j2 : d33.m(j2);
                } else if (iSignum != 0) {
                    long j8 = j2 >> 1;
                    j4 = Long.MAX_VALUE;
                    long j9 = iSignum;
                    long j10 = j8 * j9;
                    if (i2 == 0) {
                        if (-2147483647L <= j8 && j8 < 2147483648L) {
                            jY = rv.A(j10);
                        } else if (j10 / j9 == j8) {
                            jY = (-4611686018426999999L > j10 || j10 >= 4611686018427000000L) ? rv.y(j10 / 1000000) : rv.A(j10);
                        } else {
                            long j11 = j8 / 1000000;
                            long j12 = j11 * j9;
                            long j13 = (((j8 - (j11 * 1000000)) * j9) / 1000000) + j12;
                            if (j12 / j9 != j11 || (j13 ^ j12) < 0) {
                                if (Integer.signum(iSignum) * Long.signum(j8) > 0) {
                                    jY = j7;
                                } else {
                                    jY = j6;
                                }
                            } else {
                                jY = rv.y(jg8.f(j13, new u06(-4611686018427387903L, 4611686018427387903L)));
                            }
                        }
                    } else if (j10 / j9 == j8) {
                        jY = rv.y(jg8.f(j10, new u06(-4611686018427387903L, 4611686018427387903L)));
                    } else {
                        if (Integer.signum(iSignum) * Long.signum(j8) > 0) {
                            jY = j7;
                        } else {
                            jY = j6;
                        }
                    }
                }
            } else {
                j3 = 1;
                j4 = Long.MAX_VALUE;
                long j14 = j2 >> 1;
                long j15 = j14 / 2;
                if (-4611686018426L > j15 || j15 >= 4611686018427L) {
                    jY = rv.y(j15);
                } else {
                    jY = rv.A((j15 * 1000000) + (((j14 - (j15 * 2)) * 1000000) / 2));
                }
            }
            jK = d33.k(jY, durationUnit);
            if (((jK - j3) | j3) == j4) {
                return jK;
            }
            return R(R(j, jY, durationUnit), d33.i(j2, d33.m(jY)), durationUnit);
        }
        jY = rv.A((j2 >> 1) / 2);
        j3 = 1;
        j4 = Long.MAX_VALUE;
        jK = d33.k(jY, durationUnit);
        if (((jK - j3) | j3) == j4) {
            return jK;
        }
        return R(R(j, jY, durationUnit), d33.i(j2, d33.m(jY)), durationUnit);
    }

    public static final long S(long j, long j2, DurationUnit durationUnit) {
        long j3 = j - j2;
        if (((j3 ^ j) & (~(j3 ^ j2))) >= 0) {
            return rv.q0(j3, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return d33.m(y(j3));
        }
        durationUnit2.getClass();
        long jConvert = durationUnit.getTimeUnit().convert(1L, durationUnit2.getTimeUnit());
        long j4 = (j / jConvert) - (j2 / jConvert);
        long j5 = (j % jConvert) - (j2 % jConvert);
        c33 c33Var = d33.b;
        return d33.i(rv.q0(j4, durationUnit2), rv.q0(j5, durationUnit));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void T(Drawable drawable, Drawable.Callback callback, pia piaVar) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        oia oiaVar = drawable instanceof oia ? (oia) drawable : null;
        if (oiaVar != null) {
            oiaVar.n(piaVar);
        }
    }

    public static final void U(Drawable drawable, bd4 bd4Var) {
        if (drawable == null || bd4Var == null) {
            return;
        }
        int i2 = bd4Var.c;
        if (i2 != -1) {
            drawable.setAlpha(i2);
        }
        if (bd4Var.b) {
            drawable.setColorFilter((ColorFilter) bd4Var.f);
        }
        int i3 = bd4Var.d;
        if (i3 != -1) {
            drawable.setDither(i3 != 0);
        }
        int i4 = bd4Var.e;
        if (i4 != -1) {
            drawable.setFilterBitmap(i4 != 0);
        }
    }

    public static void V(int i2, wj1 wj1Var, AppCompatActivity appCompatActivity, ReportBean reportBean, EnterStoreBookData enterStoreBookData, Function0 function0, Function0 function1, Function2 function2) {
        reportBean.getClass();
        HashMap map = a86.a;
        PopupBundle popupBundleH = a.h();
        if (popupBundleH != null) {
            String config_id = popupBundleH.getConfig_id();
            if (config_id == null) {
                config_id = "";
            }
            synchronized (fu0.a) {
                try {
                    if (config_id.length() != 0) {
                        Pair pairE = fu0.e();
                        String str = (String) pairE.component1();
                        HashMap map2 = (HashMap) pairE.component2();
                        if (!Intrinsics.b(str, config_id)) {
                            map2 = new HashMap();
                        }
                        Integer numValueOf = Integer.valueOf(i2);
                        Integer num = (Integer) map2.get(Integer.valueOf(i2));
                        map2.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                        fu0.k(config_id, map2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a86.c(new uka(appCompatActivity, wj1Var != null ? wj1Var.b : 108, null, null, wj1Var != null, false, null, wj1Var != null ? (cy7) wj1Var.c : null, Integer.valueOf(i2), reportBean, null, enterStoreBookData, false, wj1Var != null ? (Function0) wj1Var.d : null, function0, null, null, function2, 207052), new ih1(7, function1));
    }

    public static void W(b31 b31Var) {
        int iM = b31Var.m() + 1;
        b31Var.t(8);
        for (int i2 = 0; i2 < iM; i2++) {
            b31Var.m();
            b31Var.m();
            b31Var.s();
        }
        b31Var.t(20);
    }

    public static void X(int i2, di0 di0Var, lo1 lo1Var, boolean z) {
        float f2 = lo1Var.f0;
        tn1 tn1Var = lo1Var.J;
        int iD = tn1Var.f.d();
        tn1 tn1Var2 = lo1Var.L;
        int iD2 = tn1Var2.f.d();
        int iE = tn1Var.e() + iD;
        int iE2 = iD2 - tn1Var2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iU = lo1Var.u();
        int i3 = (iD2 - iD) - iU;
        if (iD > iD2) {
            i3 = (iD - iD2) - iU;
        }
        int i4 = ((int) (i3 > 0 ? (f2 * i3) + 0.5f : f2 * i3)) + iD;
        int i5 = i4 + iU;
        if (iD > iD2) {
            i5 = i4 - iU;
        }
        lo1Var.Q(i4, i5);
        x(i2 + 1, di0Var, lo1Var, z);
    }

    public static void Y(int i2, lo1 lo1Var, di0 di0Var, lo1 lo1Var2, boolean z) {
        float f2 = lo1Var2.f0;
        tn1 tn1Var = lo1Var2.J;
        int iE = tn1Var.e() + tn1Var.f.d();
        tn1 tn1Var2 = lo1Var2.L;
        int iD = tn1Var2.f.d() - tn1Var2.e();
        if (iD >= iE) {
            int iU = lo1Var2.u();
            if (lo1Var2.i0 != 8) {
                int i3 = lo1Var2.r;
                if (i3 == 2) {
                    iU = (int) (lo1Var2.f0 * 0.5f * (lo1Var instanceof mo1 ? lo1Var.u() : lo1Var.V.u()));
                } else if (i3 == 0) {
                    iU = iD - iE;
                }
                iU = Math.max(lo1Var2.u, iU);
                int i4 = lo1Var2.v;
                if (i4 > 0) {
                    iU = Math.min(i4, iU);
                }
            }
            int i5 = iE + ((int) ((f2 * ((iD - iE) - iU)) + 0.5f));
            lo1Var2.Q(i5, iU + i5);
            x(i2 + 1, di0Var, lo1Var2, z);
        }
    }

    public static void Z(int i2, di0 di0Var, lo1 lo1Var) {
        float f2 = lo1Var.g0;
        tn1 tn1Var = lo1Var.K;
        int iD = tn1Var.f.d();
        tn1 tn1Var2 = lo1Var.M;
        int iD2 = tn1Var2.f.d();
        int iE = tn1Var.e() + iD;
        int iE2 = iD2 - tn1Var2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iO = lo1Var.o();
        int i3 = (iD2 - iD) - iO;
        if (iD > iD2) {
            i3 = (iD - iD2) - iO;
        }
        int i4 = (int) (i3 > 0 ? (f2 * i3) + 0.5f : f2 * i3);
        int i5 = iD + i4;
        int i6 = i5 + iO;
        if (iD > iD2) {
            i5 = iD - i4;
            i6 = i5 - iO;
        }
        lo1Var.R(i5, i6);
        g0(i2 + 1, di0Var, lo1Var);
    }

    public static float a(int i2) {
        return x20.X(Integer.valueOf(Color.alpha(i2)), 255.0f, 0.0f);
    }

    public static void a0(int i2, lo1 lo1Var, di0 di0Var, lo1 lo1Var2) {
        float f2 = lo1Var2.g0;
        tn1 tn1Var = lo1Var2.K;
        int iE = tn1Var.e() + tn1Var.f.d();
        tn1 tn1Var2 = lo1Var2.M;
        int iD = tn1Var2.f.d() - tn1Var2.e();
        if (iD >= iE) {
            int iO = lo1Var2.o();
            if (lo1Var2.i0 != 8) {
                int i3 = lo1Var2.s;
                if (i3 == 2) {
                    iO = (int) (f2 * 0.5f * (lo1Var instanceof mo1 ? lo1Var.o() : lo1Var.V.o()));
                } else if (i3 == 0) {
                    iO = iD - iE;
                }
                iO = Math.max(lo1Var2.x, iO);
                int i4 = lo1Var2.y;
                if (i4 > 0) {
                    iO = Math.min(i4, iO);
                }
            }
            int i5 = iE + ((int) ((f2 * ((iD - iE) - iO)) + 0.5f));
            lo1Var2.R(i5, iO + i5);
            g0(i2 + 1, di0Var, lo1Var2);
        }
    }

    public static boolean b(lo1 lo1Var) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviourArr[1];
        lo1 lo1Var2 = lo1Var.V;
        mo1 mo1Var = lo1Var2 != null ? (mo1) lo1Var2 : null;
        if (mo1Var != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = mo1Var.U[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (mo1Var != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = mo1Var.U[1];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour9 || lo1Var.E() || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && lo1Var.r == 0 && lo1Var.Y == 0.0f && lo1Var.x(0)) || (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 && lo1Var.r == 1 && lo1Var.y(0, lo1Var.u()));
        boolean z2 = constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour9 || lo1Var.F() || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && lo1Var.s == 0 && lo1Var.Y == 0.0f && lo1Var.x(1)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && lo1Var.s == 1 && lo1Var.y(1, lo1Var.o()));
        return (lo1Var.Y > 0.0f && (z || z2)) || (z && z2);
    }

    public static byte[] b0(tv0 tv0Var) throws IOException {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i2 = 0;
        while (i2 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i2);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i3 = 0;
            while (i3 < iMin2) {
                int i4 = tv0Var.read(bArr, i3, iMin2 - i3);
                if (i4 == -1) {
                    return d(i2, arrayDeque);
                }
                i3 += i4;
                i2 += i4;
            }
            long j = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            if (j > 2147483647L) {
                iMin = Integer.MAX_VALUE;
            } else {
                iMin = j < -2147483648L ? Integer.MIN_VALUE : (int) j;
            }
        }
        if (tv0Var.read() == -1) {
            return d(2147483639, arrayDeque);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static void c(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static final int c0(float f2) {
        return (int) ((f2 * 255.0f) + 0.5f);
    }

    public static byte[] d(int i2, ArrayDeque arrayDeque) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i2) {
            return bArr;
        }
        int length = i2 - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i2 - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static String d0(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (c2 >= 'A' && c2 <= 'Z') {
                        charArray[i2] = (char) (c2 ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    public static final void e(Drawable drawable, Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    public static String e0(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i2] = (char) (c2 ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    public static e59 f(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            return new e59();
        }
        ClassLoader classLoader = e59.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        MapBuilder mapBuilder = new MapBuilder(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            mapBuilder.put(str, bundle.get(str));
        }
        return new e59(mapBuilder.build());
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    public static void g0(int i2, di0 di0Var, lo1 lo1Var) {
        boolean z;
        tn1 tn1Var;
        tn1 tn1Var2;
        float f2;
        tn1 tn1Var3;
        tn1 tn1Var4;
        if (lo1Var.n) {
            return;
        }
        if (!(lo1Var instanceof mo1) && lo1Var.D() && b(lo1Var)) {
            mo1.D0(lo1Var, di0Var, new ci0());
        }
        tn1 tn1VarK = lo1Var.k(ConstraintAnchor$Type.TOP);
        tn1 tn1VarK2 = lo1Var.k(ConstraintAnchor$Type.BOTTOM);
        int iD = tn1VarK.d();
        int iD2 = tn1VarK2.d();
        HashSet<tn1> hashSet = tn1VarK.a;
        char c2 = 1;
        if (hashSet != null && tn1VarK.c) {
            for (tn1 tn1Var5 : hashSet) {
                lo1 lo1Var2 = tn1Var5.d;
                int i3 = i2 + 1;
                boolean zB = b(lo1Var2);
                tn1 tn1Var6 = lo1Var2.K;
                tn1 tn1Var7 = lo1Var2.M;
                if (lo1Var2.D() && zB) {
                    f2 = 0.0f;
                    mo1.D0(lo1Var2, di0Var, new ci0());
                } else {
                    f2 = 0.0f;
                }
                char c3 = ((tn1Var5 == tn1Var6 && (tn1Var4 = tn1Var7.f) != null && tn1Var4.c) || (tn1Var5 == tn1Var7 && (tn1Var3 = tn1Var6.f) != null && tn1Var3.c)) ? c2 : (char) 0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = lo1Var2.U[c2];
                char c4 = c2;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || zB) {
                    if (!lo1Var2.D()) {
                        if (tn1Var5 == tn1Var6 && tn1Var7.f == null) {
                            int iE = tn1Var6.e() + iD;
                            lo1Var2.R(iE, lo1Var2.o() + iE);
                            g0(i3, di0Var, lo1Var2);
                        } else if (tn1Var5 == tn1Var7 && tn1Var6.f == null) {
                            int iE2 = iD - tn1Var7.e();
                            lo1Var2.R(iE2 - lo1Var2.o(), iE2);
                            g0(i3, di0Var, lo1Var2);
                        } else if (c3 != 0 && !lo1Var2.C()) {
                            Z(i3, di0Var, lo1Var2);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && lo1Var2.y >= 0 && lo1Var2.x >= 0 && ((lo1Var2.i0 == 8 || (lo1Var2.s == 0 && lo1Var2.Y == f2)) && !lo1Var2.C() && !lo1Var2.G && c3 != 0 && !lo1Var2.C())) {
                    a0(i3, lo1Var, di0Var, lo1Var2);
                }
                c2 = c4;
            }
        }
        ?? r17 = c2;
        if (lo1Var instanceof tc4) {
            return;
        }
        HashSet<tn1> hashSet2 = tn1VarK2.a;
        if (hashSet2 != null && tn1VarK2.c) {
            for (tn1 tn1Var8 : hashSet2) {
                lo1 lo1Var3 = tn1Var8.d;
                int i4 = i2 + 1;
                boolean zB2 = b(lo1Var3);
                tn1 tn1Var9 = lo1Var3.K;
                tn1 tn1Var10 = lo1Var3.M;
                if (lo1Var3.D() && zB2) {
                    mo1.D0(lo1Var3, di0Var, new ci0());
                }
                ?? r11 = ((tn1Var8 == tn1Var9 && (tn1Var2 = tn1Var10.f) != null && tn1Var2.c) || (tn1Var8 == tn1Var10 && (tn1Var = tn1Var9.f) != null && tn1Var.c)) ? r17 == true ? 1 : 0 : 0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = lo1Var3.U[r17 == true ? 1 : 0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || zB2) {
                    if (!lo1Var3.D()) {
                        if (tn1Var8 == tn1Var9 && tn1Var10.f == null) {
                            int iE3 = tn1Var9.e() + iD2;
                            lo1Var3.R(iE3, lo1Var3.o() + iE3);
                            g0(i4, di0Var, lo1Var3);
                        } else if (tn1Var8 == tn1Var10 && tn1Var9.f == null) {
                            int iE4 = iD2 - tn1Var10.e();
                            lo1Var3.R(iE4 - lo1Var3.o(), iE4);
                            g0(i4, di0Var, lo1Var3);
                        } else if (r11 != 0 && !lo1Var3.C()) {
                            Z(i4, di0Var, lo1Var3);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && lo1Var3.y >= 0 && lo1Var3.x >= 0 && (lo1Var3.i0 == 8 || (lo1Var3.s == 0 && lo1Var3.Y == 0.0f))) {
                    if (!lo1Var3.C() && !lo1Var3.G && r11 != 0 && !lo1Var3.C()) {
                        a0(i4, lo1Var, di0Var, lo1Var3);
                    }
                }
            }
        }
        tn1 tn1VarK3 = lo1Var.k(ConstraintAnchor$Type.BASELINE);
        if (tn1VarK3.a != null && tn1VarK3.c) {
            int iD3 = tn1VarK3.d();
            for (tn1 tn1Var11 : tn1VarK3.a) {
                lo1 lo1Var4 = tn1Var11.d;
                int i5 = i2 + 1;
                boolean zB3 = b(lo1Var4);
                tn1 tn1Var12 = lo1Var4.N;
                if (lo1Var4.D() && zB3) {
                    mo1.D0(lo1Var4, di0Var, new ci0());
                }
                if (lo1Var4.U[r17 == true ? 1 : 0] != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || zB3) {
                    if (!lo1Var4.D()) {
                        if (tn1Var11 == tn1Var12) {
                            int iE5 = tn1Var11.e() + iD3;
                            if (lo1Var4.E) {
                                int i6 = iE5 - lo1Var4.c0;
                                int i7 = lo1Var4.X + i6;
                                lo1Var4.b0 = i6;
                                lo1Var4.K.l(i6);
                                lo1Var4.M.l(i7);
                                tn1Var12.l(iE5);
                                z = r17 == true ? 1 : 0;
                                lo1Var4.l = z;
                            } else {
                                z = r17 == true ? 1 : 0;
                            }
                            g0(i5, di0Var, lo1Var4);
                        }
                        r17 = z;
                    }
                }
                z = r17 == true ? 1 : 0;
                r17 = z;
            }
        }
        lo1Var.n = r17;
    }

    public static HashSet h0(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static final boolean i(File file) {
        Boolean boolValueOf;
        File[] fileArrListFiles;
        if (file == null || !k(file)) {
            return true;
        }
        try {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    i(file2);
                }
            }
            boolValueOf = Boolean.valueOf(file.delete());
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return Intrinsics.b(boolValueOf, Boolean.TRUE);
    }

    public static void i0(odc odcVar, SQLiteDatabase sQLiteDatabase) {
        pdc pdcVar = odcVar.j;
        File file = new File(zzcf.zza().zza(sQLiteDatabase.getPath()));
        if (!file.setReadable(false, false)) {
            pdcVar.a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            pdcVar.a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            pdcVar.a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        pdcVar.a("Failed to turn on database write permission for owner");
    }

    public static boolean j(String str, String str2) {
        char c2;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                char cCharAt2 = str2.charAt(i2);
                if (cCharAt == cCharAt2 || ((c2 = (char) ((cCharAt | ' ') - 97)) < 26 && c2 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static void j0(odc odcVar, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) {
        boolean zMoveToFirst;
        pdc pdcVar = odcVar.j;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
            } catch (SQLiteException e2) {
                pdcVar.c("Error querying for table", str, e2);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                zMoveToFirst = false;
            }
            if (!zMoveToFirst) {
                sQLiteDatabase.execSQL(str2);
            }
            try {
                HashSet hashSetH0 = h0(sQLiteDatabase, str);
                for (String str4 : str3.split(",")) {
                    if (!hashSetH0.remove(str4)) {
                        throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                    }
                }
                if (strArr != null) {
                    for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                        if (!hashSetH0.remove(strArr[i2])) {
                            sQLiteDatabase.execSQL(strArr[i2 + 1]);
                        }
                    }
                }
                if (hashSetH0.isEmpty()) {
                    return;
                }
                pdcVar.c("Table has extra columns. table, columns", str, TextUtils.join(", ", hashSetH0));
            } catch (SQLiteException e3) {
                odcVar.g.b("Failed to verify columns on table that was just created", str);
                throw e3;
            }
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    public static final boolean k(File file) {
        Boolean boolValueOf;
        file.getClass();
        try {
            boolValueOf = Boolean.valueOf(file.exists());
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return Intrinsics.b(boolValueOf, Boolean.TRUE);
    }

    public static int l(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        bxb.m(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            c(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            c(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            c(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    c(zArr);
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

    public static void m(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 33) {
        }
        bundle.getBoolean("androidx.browser.customtabs.PrefetchOptions.KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN");
    }

    public static ra4 n(Activity activity, GoogleSignInOptions googleSignInOptions) {
        return new ra4(activity, t30.a, (GoogleSignInOptions) Preconditions.checkNotNull(googleSignInOptions), new ApiExceptionMapper());
    }

    public static String o(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z = false;
        String str = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = ((eha) obj).a.g.n;
            if (rk6.o(str2)) {
                return MimeTypes.VIDEO_MP4;
            }
            if (rk6.k(str2)) {
                z = true;
            } else if (rk6.m(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z) {
            return MimeTypes.AUDIO_MP4;
        }
        return str != null ? str : MimeTypes.APPLICATION_MP4;
    }

    public static xj7 p(Long l, Long l2) {
        if (l == null && l2 == null) {
            return new xj7(null, null);
        }
        if (l == null) {
            return new xj7(null, q(l2.longValue()));
        }
        if (l2 == null) {
            return new xj7(q(l.longValue()), null);
        }
        Calendar calendarF = bya.f();
        Calendar calendarG = bya.g(null);
        calendarG.setTimeInMillis(l.longValue());
        Calendar calendarG2 = bya.g(null);
        calendarG2.setTimeInMillis(l2.longValue());
        if (calendarG.get(1) == calendarG2.get(1)) {
            return calendarG.get(1) == calendarF.get(1) ? new xj7(t(l.longValue(), Locale.getDefault()), t(l2.longValue(), Locale.getDefault())) : new xj7(t(l.longValue(), Locale.getDefault()), v(l2.longValue(), Locale.getDefault()));
        }
        return new xj7(v(l.longValue(), Locale.getDefault()), v(l2.longValue(), Locale.getDefault()));
    }

    public static String q(long j) {
        Calendar calendarF = bya.f();
        Calendar calendarG = bya.g(null);
        calendarG.setTimeInMillis(j);
        return calendarF.get(1) == calendarG.get(1) ? t(j, Locale.getDefault()) : v(j, Locale.getDefault());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String r(List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = (byte[]) list.get(i2);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                ev4 ev4VarBuilder = ImmutableList.builder();
                int i3 = 0;
                while (i3 < bArr.length) {
                    int iL = l(bArr, i3, bArr.length, zArr);
                    if (iL != bArr.length) {
                        ev4VarBuilder.d(Integer.valueOf(iL));
                    }
                    i3 = iL + 3;
                }
                ImmutableList immutableListH = ev4VarBuilder.b();
                for (int i4 = 0; i4 < immutableListH.size(); i4++) {
                    if (((Integer) immutableListH.get(i4)).intValue() + 3 < length) {
                        b31 b31Var = new b31(((Integer) immutableListH.get(i4)).intValue() + 3, length, 4, bArr);
                        n3 n3VarF = F(b31Var);
                        if (n3VarF.b == 33 && n3VarF.c == 0) {
                            b31Var.t(4);
                            int i5 = b31Var.i(3);
                            b31Var.s();
                            gu6 gu6VarG = G(b31Var, true, i5, null);
                            return wb1.a(gu6VarG.a, gu6VarG.b, gu6VarG.c, gu6VarG.d, gu6VarG.e, gu6VarG.f);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static com.newleaf.app.android.victor.notice.a s() {
        return (com.newleaf.app.android.victor.notice.a) com.newleaf.app.android.victor.notice.a.d.getValue();
    }

    public static String t(long j, Locale locale) {
        return bya.b("MMMd", locale).format(new Date(j));
    }

    public static Task u(Intent intent) {
        ua4 ua4Var;
        GoogleSignInAccount googleSignInAccount;
        Logger logger = g9c.a;
        if (intent == null) {
            ua4Var = new ua4(null, Status.RESULT_INTERNAL_ERROR);
        } else {
            Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status == null) {
                    status = Status.RESULT_INTERNAL_ERROR;
                }
                ua4Var = new ua4(null, status);
            } else {
                ua4Var = new ua4(googleSignInAccount2, Status.RESULT_SUCCESS);
            }
        }
        Status status2 = ua4Var.a;
        return (!status2.isSuccess() || (googleSignInAccount = ua4Var.b) == null) ? Tasks.forException(ApiExceptionUtil.fromStatus(status2)) : Tasks.forResult(googleSignInAccount);
    }

    public static String v(long j, Locale locale) {
        return bya.b("yMMMd", locale).format(new Date(j));
    }

    public static final boolean w() {
        return xxa.a.p0() || k.k.q();
    }

    public static void x(int i2, di0 di0Var, lo1 lo1Var, boolean z) {
        tn1 tn1Var;
        tn1 tn1Var2;
        char c2;
        tn1 tn1Var3;
        tn1 tn1Var4;
        if (lo1Var.m) {
            return;
        }
        if (!(lo1Var instanceof mo1) && lo1Var.D() && b(lo1Var)) {
            mo1.D0(lo1Var, di0Var, new ci0());
        }
        tn1 tn1VarK = lo1Var.k(ConstraintAnchor$Type.LEFT);
        tn1 tn1VarK2 = lo1Var.k(ConstraintAnchor$Type.RIGHT);
        int iD = tn1VarK.d();
        int iD2 = tn1VarK2.d();
        HashSet<tn1> hashSet = tn1VarK.a;
        if (hashSet != null && tn1VarK.c) {
            for (tn1 tn1Var5 : hashSet) {
                lo1 lo1Var2 = tn1Var5.d;
                int i3 = i2 + 1;
                boolean zB = b(lo1Var2);
                tn1 tn1Var6 = lo1Var2.J;
                tn1 tn1Var7 = lo1Var2.L;
                if (lo1Var2.D() && zB) {
                    c2 = 0;
                    mo1.D0(lo1Var2, di0Var, new ci0());
                } else {
                    c2 = 0;
                }
                char c3 = ((tn1Var5 == tn1Var6 && (tn1Var4 = tn1Var7.f) != null && tn1Var4.c) || (tn1Var5 == tn1Var7 && (tn1Var3 = tn1Var6.f) != null && tn1Var3.c)) ? (char) 1 : c2;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = lo1Var2.U[c2];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || zB) {
                    if (!lo1Var2.D()) {
                        if (tn1Var5 == tn1Var6 && tn1Var7.f == null) {
                            int iE = tn1Var6.e() + iD;
                            lo1Var2.Q(iE, lo1Var2.u() + iE);
                            x(i3, di0Var, lo1Var2, z);
                        } else if (tn1Var5 == tn1Var7 && tn1Var6.f == null) {
                            int iE2 = iD - tn1Var7.e();
                            lo1Var2.Q(iE2 - lo1Var2.u(), iE2);
                            x(i3, di0Var, lo1Var2, z);
                        } else if (c3 != 0 && !lo1Var2.B()) {
                            X(i3, di0Var, lo1Var2, z);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && lo1Var2.v >= 0 && lo1Var2.u >= 0 && (lo1Var2.i0 == 8 || (lo1Var2.r == 0 && lo1Var2.Y == 0.0f))) {
                    if (!lo1Var2.B() && !lo1Var2.G && c3 != 0 && !lo1Var2.B()) {
                        Y(i3, lo1Var, di0Var, lo1Var2, z);
                    }
                }
            }
        }
        if (lo1Var instanceof tc4) {
            return;
        }
        HashSet<tn1> hashSet2 = tn1VarK2.a;
        if (hashSet2 != null && tn1VarK2.c) {
            for (tn1 tn1Var8 : hashSet2) {
                lo1 lo1Var3 = tn1Var8.d;
                int i4 = i2 + 1;
                boolean zB2 = b(lo1Var3);
                tn1 tn1Var9 = lo1Var3.J;
                tn1 tn1Var10 = lo1Var3.L;
                if (lo1Var3.D() && zB2) {
                    mo1.D0(lo1Var3, di0Var, new ci0());
                }
                boolean z2 = (tn1Var8 == tn1Var9 && (tn1Var2 = tn1Var10.f) != null && tn1Var2.c) || (tn1Var8 == tn1Var10 && (tn1Var = tn1Var9.f) != null && tn1Var.c);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = lo1Var3.U[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || zB2) {
                    if (!lo1Var3.D()) {
                        if (tn1Var8 == tn1Var9 && tn1Var10.f == null) {
                            int iE3 = tn1Var9.e() + iD2;
                            lo1Var3.Q(iE3, lo1Var3.u() + iE3);
                            x(i4, di0Var, lo1Var3, z);
                        } else if (tn1Var8 == tn1Var10 && tn1Var9.f == null) {
                            int iE4 = iD2 - tn1Var10.e();
                            lo1Var3.Q(iE4 - lo1Var3.u(), iE4);
                            x(i4, di0Var, lo1Var3, z);
                        } else if (z2 && !lo1Var3.B()) {
                            X(i4, di0Var, lo1Var3, z);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && lo1Var3.v >= 0 && lo1Var3.u >= 0) {
                    if (lo1Var3.i0 == 8 || (lo1Var3.r == 0 && lo1Var3.Y == 0.0f)) {
                        if (!lo1Var3.B() && !lo1Var3.G && z2 && !lo1Var3.B()) {
                            Y(i4, lo1Var, di0Var, lo1Var3, z);
                        }
                    }
                }
            }
        }
        lo1Var.m = true;
    }

    public static final long y(long j) {
        if (j < 0) {
            d33.b.getClass();
            return d33.d;
        }
        d33.b.getClass();
        return d33.c;
    }

    public static boolean z(byte[] bArr, int i2, b bVar) {
        int i3;
        if (Objects.equals(bVar.n, "video/avc")) {
            byte b2 = bArr[4];
            if (((b2 & 96) >> 5) == 0 && ((i3 = b2 & 31) == 1 || i3 == 9 || i3 == 14)) {
                return false;
            }
        } else if (Objects.equals(bVar.n, "video/hevc")) {
            n3 n3VarF = F(new b31(4, i2 + 4, 4, bArr));
            int i4 = n3VarF.b;
            if (i4 == 35) {
                return false;
            }
            if (i4 <= 14 && i4 % 2 == 0 && n3VarF.d == bVar.C - 1) {
                return false;
            }
        }
        return true;
    }

    public abstract void Q();

    public uj6 g(yj6 yj6Var) {
        ByteBuffer byteBuffer = yj6Var.e;
        byteBuffer.getClass();
        bxb.h(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return h(yj6Var, byteBuffer);
    }

    public abstract uj6 h(yj6 yj6Var, ByteBuffer byteBuffer);
}
