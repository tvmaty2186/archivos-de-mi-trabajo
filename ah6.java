package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import coil.memory.MemoryCache$Key;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.api.splash.SplashAdCallback;
import com.facebook.g0;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManager;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AgeRestrictedTreatment;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.settings.a;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.ad.i;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.tapjoy.TJSetUserIDListener;
import io.bidmachine.DataRestrictionsImpl;
import io.bidmachine.InitializationParams;
import io.bidmachine.TargetingInfoImpl;
import io.bidmachine.TargetingParams;
import io.bidmachine.TrackEventType;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.s;
import io.bidmachine.t;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ah6 implements SDKInitStatusListener, TJSetUserIDListener, gi7, co4, nl0, ae8, kz9, SplashAdCallback, SuccessContinuation, l1a, y89, iab, ud7, z1a, gs4, zzb, yz6, InitializationParams {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public ah6(int i2) {
        this.a = i2;
        switch (i2) {
            case 12:
                this.b = new LinkedHashMap();
                this.c = new LinkedHashMap();
                break;
            case 14:
                this.b = new e62(1000L);
                this.c = ju1.a0(10, new k05(16));
                break;
            case 17:
                this.b = new ArrayList();
                this.c = new ua1(this);
                break;
            case 18:
                break;
            case 24:
                this.b = new gl7();
                this.c = new crb();
                break;
            default:
                this.b = new AtomicReference();
                this.c = new uy(0);
                break;
        }
    }

    public void A(gi7 gi7Var) {
        uk4 uk4Var = (uk4) this.c;
        uk4Var.g.k(uk4Var, gi7Var.f(), 0);
    }

    @Override // defpackage.co4
    public void C() {
        if (D()) {
            rp4.a((PlayerContainerView2) this.b, "PlayerContainerView2.middleIma.pauseContentForAdPlayback", 2);
        }
    }

    public boolean D() {
        PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.b;
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            return false;
        }
        ExitRecommendV3Dialog exitRecommendV3Dialog = playerContainerView2.g;
        if (exitRecommendV3Dialog != null && exitRecommendV3Dialog.d) {
            return false;
        }
        ExitRecommendDialog exitRecommendDialog = playerContainerView2.f2247h;
        return (exitRecommendDialog == null || !exitRecommendDialog.d) && !playerContainerView2.isUserPause;
    }

    @Override // defpackage.i1c
    public Object a() {
        return new n1c(((xz1) this.b).a, (s6c) ((xzb) this.c).a(), new s57(18));
    }

    @Override // defpackage.kz9
    public void b(int i2) {
        pn8 pn8Var = (pn8) this.c;
        if (i2 >= 40) {
            pn8Var.evictAll();
        } else {
            if (10 > i2 || i2 >= 20) {
                return;
            }
            pn8Var.trimToSize(pn8Var.size() / 2);
        }
    }

    @Override // defpackage.nl0
    public void c() {
        gl7 gl7Var = (gl7) this.c;
        byte[] bArr = jya.c;
        gl7Var.getClass();
        gl7Var.D(bArr, bArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    @Override // defpackage.nl0
    public ml0 d(di3 di3Var, long j) {
        int iH;
        long position = di3Var.getPosition();
        int iMin = (int) Math.min(Const.REPORT_TIME_INTERVAL, di3Var.getLength() - position);
        gl7 gl7Var = (gl7) this.c;
        gl7Var.C(iMin);
        di3Var.peekFully(gl7Var.a, 0, iMin);
        int i2 = -1;
        int i3 = -1;
        long j2 = -9223372036854775807L;
        while (gl7Var.a() >= 4) {
            if (op3.H(gl7Var.b, gl7Var.a) != 442) {
                gl7Var.G(1);
            } else {
                gl7Var.G(4);
                long jC = wb8.c(gl7Var);
                if (jC != C.TIME_UNSET) {
                    long jB = ((sda) this.b).b(jC);
                    if (jB > j) {
                        return j2 == C.TIME_UNSET ? new ml0(-1, jB, position) : new ml0(0, C.TIME_UNSET, position + ((long) i3));
                    }
                    j2 = jB;
                    long j3 = 100000 + j2;
                    i3 = gl7Var.b;
                    if (j3 > j) {
                        return new ml0(0, C.TIME_UNSET, position + ((long) i3));
                    }
                }
                int i4 = gl7Var.c;
                if (gl7Var.a() >= 10) {
                    gl7Var.G(9);
                    int iT = gl7Var.t() & 7;
                    if (gl7Var.a() >= iT) {
                        gl7Var.G(iT);
                        if (gl7Var.a() >= 4) {
                            if (op3.H(gl7Var.b, gl7Var.a) != 443) {
                                while (gl7Var.a() >= 4) {
                                    iH = op3.H(gl7Var.b, gl7Var.a);
                                    if (iH == 442) {
                                        break;
                                    }
                                    break;
                                }
                            }
                            gl7Var.G(4);
                            int iZ = gl7Var.z();
                            if (gl7Var.a() < iZ) {
                                gl7Var.F(i4);
                            } else {
                                gl7Var.G(iZ);
                                while (gl7Var.a() >= 4) {
                                    iH = op3.H(gl7Var.b, gl7Var.a);
                                    if (iH == 442 || iH == 441 || (iH >>> 8) != 1) {
                                        break;
                                    }
                                    gl7Var.G(4);
                                    if (gl7Var.a() < 2) {
                                        gl7Var.F(i4);
                                        break;
                                    }
                                    gl7Var.F(Math.min(gl7Var.c, gl7Var.b + gl7Var.z()));
                                }
                            }
                        } else {
                            gl7Var.F(i4);
                        }
                    } else {
                        gl7Var.F(i4);
                    }
                } else {
                    gl7Var.F(i4);
                }
                i2 = gl7Var.b;
            }
        }
        return j2 != C.TIME_UNSET ? new ml0(-2, j2, position + ((long) i2)) : ml0.d;
    }

    @Override // defpackage.iab
    /* JADX INFO: renamed from: e */
    public void r(View view, String str, ReadableArray readableArray) {
        view.getClass();
        str.getClass();
        readableArray.getClass();
    }

    @Override // defpackage.gi7
    public int f() {
        return 0;
    }

    @Override // defpackage.gi7
    public boolean g() {
        return false;
    }

    @Override // defpackage.l1a
    public List getCues(long j) {
        bx1 bx1Var;
        int iE = iya.e((long[]) this.c, j, false);
        return (iE == -1 || (bx1Var = ((bx1[]) this.b)[iE]) == bx1.r) ? Collections.EMPTY_LIST : Collections.singletonList(bx1Var);
    }

    @Override // io.bidmachine.GeneralParams
    public s12 getDataRestrictions() {
        return (DataRestrictionsImpl) this.c;
    }

    @Override // defpackage.l1a
    public long getEventTime(int i2) {
        long[] jArr = (long[]) this.c;
        jna.d(i2 >= 0);
        jna.d(i2 < jArr.length);
        return jArr[i2];
    }

    @Override // defpackage.l1a
    public int getEventTimeCount() {
        return ((long[]) this.c).length;
    }

    @Override // defpackage.l1a
    public int getNextEventTimeIndex(long j) {
        long[] jArr = (long[]) this.c;
        int iB = iya.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // io.bidmachine.GeneralParams
    public u7a getTargetingInfo() {
        return (TargetingInfoImpl) this.b;
    }

    @Override // defpackage.kz9
    public void h(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        int iO = x20.o(bitmap);
        pn8 pn8Var = (pn8) this.c;
        if (iO <= pn8Var.maxSize()) {
            pn8Var.put(memoryCache$Key, new on8(bitmap, map, iO));
        } else {
            pn8Var.remove(memoryCache$Key);
            ((m10) this.b).x(memoryCache$Key, bitmap, map, iO);
        }
    }

    @Override // defpackage.y89
    public void i(gl7 gl7Var) {
        bla blaVar = (bla) this.c;
        SparseArray sparseArray = blaVar.f364h;
        b31 b31Var = (b31) this.b;
        if (gl7Var.t() == 0 && (gl7Var.t() & 128) != 0) {
            gl7Var.G(6);
            int iA = gl7Var.a() / 4;
            for (int i2 = 0; i2 < iA; i2++) {
                gl7Var.e(b31Var.d, 0, 4);
                b31Var.q(0);
                int i3 = b31Var.i(16);
                b31Var.t(3);
                if (i3 == 0) {
                    b31Var.t(13);
                } else {
                    int i4 = b31Var.i(13);
                    if (sparseArray.get(i4) == null) {
                        sparseArray.put(i4, new a99(new rha(blaVar, i4)));
                        blaVar.n++;
                    }
                }
            }
            if (blaVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // io.bidmachine.GeneralParams
    public boolean isTestMode() {
        return t.c().w;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0232  */
    /* JADX WARN: Code duplicated, block: B:129:0x0253  */
    /* JADX WARN: Code duplicated, block: B:130:0x025e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0267  */
    /* JADX WARN: Code duplicated, block: B:133:0x0271  */
    /* JADX WARN: Code duplicated, block: B:135:0x0279  */
    /* JADX WARN: Code duplicated, block: B:137:0x0281  */
    /* JADX WARN: Code duplicated, block: B:138:0x0285  */
    /* JADX WARN: Code duplicated, block: B:140:0x028d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0294  */
    /* JADX WARN: Code duplicated, block: B:143:0x029c  */
    /* JADX WARN: Code duplicated, block: B:149:0x02af  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:163:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:168:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:170:0x0302  */
    /* JADX WARN: Code duplicated, block: B:172:0x030a  */
    /* JADX WARN: Code duplicated, block: B:174:0x031a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0332  */
    /* JADX WARN: Code duplicated, block: B:178:0x0343  */
    /* JADX WARN: Code duplicated, block: B:181:0x034c  */
    /* JADX WARN: Code duplicated, block: B:182:0x034e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0357  */
    /* JADX WARN: Code duplicated, block: B:186:0x0359  */
    /* JADX WARN: Code duplicated, block: B:189:0x0362  */
    /* JADX WARN: Code duplicated, block: B:193:0x036a  */
    /* JADX WARN: Code duplicated, block: B:194:0x036f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0374  */
    /* JADX WARN: Code duplicated, block: B:197:0x0387  */
    /* JADX WARN: Code duplicated, block: B:238:0x0366 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x031a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v16 */
    @Override // defpackage.z1a
    public void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        int i4;
        grb grbVarD;
        String strTrim;
        int i5;
        String string;
        int i6;
        Matcher matcher;
        String strGroup;
        byte b;
        boolean z;
        ah6 ah6Var = this;
        gl7 gl7Var = (gl7) ah6Var.b;
        gl7Var.D(bArr, i2 + i3);
        gl7Var.F(i2);
        ArrayList arrayList = new ArrayList();
        try {
            trb.d(gl7Var);
            while (!TextUtils.isEmpty(gl7Var.h(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z2 = false;
                int i7 = -1;
                int i8 = 0;
                byte b2 = -1;
                while (true) {
                    i4 = 1;
                    if (b2 != -1) {
                        break;
                    }
                    i8 = gl7Var.b;
                    String strH = gl7Var.h(StandardCharsets.UTF_8);
                    if (strH == null) {
                        b2 = 0;
                    } else if ("STYLE".equals(strH)) {
                        b2 = 2;
                    } else {
                        b2 = strH.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                gl7Var.F(i8);
                if (b2 == 0) {
                    w34.X(new vrb(arrayList2, 0), y1aVar, xo1Var);
                    return;
                }
                if (b2 == 1) {
                    while (!TextUtils.isEmpty(gl7Var.h(StandardCharsets.UTF_8))) {
                    }
                } else {
                    String str = null;
                    if (b2 == 2) {
                        if (!arrayList2.isEmpty()) {
                            zg0.p("A style block was found after the first cue.");
                            return;
                        }
                        gl7Var.h(StandardCharsets.UTF_8);
                        crb crbVar = (crb) ah6Var.c;
                        gl7 gl7Var2 = crbVar.a;
                        StringBuilder sb = crbVar.b;
                        sb.setLength(0);
                        int i9 = gl7Var.b;
                        while (!TextUtils.isEmpty(gl7Var.h(StandardCharsets.UTF_8))) {
                        }
                        gl7Var2.D(gl7Var.a, gl7Var.b);
                        gl7Var2.F(i9);
                        ArrayList arrayList3 = new ArrayList();
                        while (true) {
                            crb.c(gl7Var2);
                            if (gl7Var2.a() >= 5 && "::cue".equals(gl7Var2.r(5, StandardCharsets.UTF_8))) {
                                int i10 = gl7Var2.b;
                                String strB = crb.b(gl7Var2, sb);
                                if (strB == null) {
                                    strTrim = str;
                                } else if ("{".equals(strB)) {
                                    gl7Var2.F(i10);
                                    strTrim = "";
                                } else {
                                    if ("(".equals(strB)) {
                                        int i11 = gl7Var2.b;
                                        int i12 = gl7Var2.c;
                                        int i13 = z2 ? 1 : 0;
                                        while (i11 < i12 && i13 == 0) {
                                            int i14 = i11 + 1;
                                            i13 = ((char) gl7Var2.a[i11]) == ')' ? i4 : z2 ? 1 : 0;
                                            i11 = i14;
                                        }
                                        strTrim = gl7Var2.r((i11 - 1) - gl7Var2.b, StandardCharsets.UTF_8).trim();
                                    } else {
                                        strTrim = str;
                                    }
                                    if (!")".equals(crb.b(gl7Var2, sb))) {
                                        strTrim = str;
                                    }
                                }
                            } else {
                                strTrim = str;
                            }
                            if (strTrim == null || !"{".equals(crb.b(gl7Var2, sb))) {
                                break;
                            }
                            erb erbVar = new erb();
                            erbVar.a = "";
                            erbVar.b = "";
                            erbVar.c = Collections.EMPTY_SET;
                            erbVar.d = "";
                            erbVar.e = str;
                            erbVar.g = z2;
                            erbVar.f2714i = z2;
                            erbVar.j = i7;
                            erbVar.k = i7;
                            erbVar.l = i7;
                            erbVar.m = i7;
                            erbVar.n = i7;
                            erbVar.p = i7;
                            erbVar.q = z2;
                            if (!"".equals(strTrim)) {
                                int iIndexOf = strTrim.indexOf(91);
                                if (iIndexOf != i7) {
                                    Matcher matcher2 = crb.c.matcher(strTrim.substring(iIndexOf));
                                    if (matcher2.matches()) {
                                        String strGroup2 = matcher2.group(i4);
                                        strGroup2.getClass();
                                        erbVar.d = strGroup2;
                                    }
                                    strTrim = strTrim.substring(z2 ? 1 : 0, iIndexOf);
                                }
                                int i15 = jya.a;
                                String[] strArrSplit = strTrim.split("\\.", i7);
                                String str2 = strArrSplit[z2 ? 1 : 0];
                                int iIndexOf2 = str2.indexOf(35);
                                if (iIndexOf2 != i7) {
                                    erbVar.b = str2.substring(z2 ? 1 : 0, iIndexOf2);
                                    erbVar.a = str2.substring(iIndexOf2 + 1);
                                } else {
                                    erbVar.b = str2;
                                }
                                if (strArrSplit.length > i4) {
                                    int length = strArrSplit.length;
                                    bxb.h(length <= strArrSplit.length ? i4 : z2 ? 1 : 0);
                                    erbVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i4, length)));
                                }
                            }
                            ?? r7 = z2 ? 1 : 0;
                            String strB2 = null;
                            while (r7 == 0) {
                                int i16 = gl7Var2.b;
                                strB2 = crb.b(gl7Var2, sb);
                                ?? r14 = (strB2 == null || "}".equals(strB2)) ? i4 : z2;
                                if (r14 == 0) {
                                    gl7Var2.F(i16);
                                    crb.c(gl7Var2);
                                    String strA = crb.a(gl7Var2, sb);
                                    if (!"".equals(strA) && ":".equals(crb.b(gl7Var2, sb))) {
                                        crb.c(gl7Var2);
                                        StringBuilder sb2 = new StringBuilder();
                                        boolean z3 = false;
                                        while (true) {
                                            if (z3) {
                                                string = sb2.toString();
                                                break;
                                            }
                                            int i17 = gl7Var2.b;
                                            boolean z4 = z3;
                                            String strB3 = crb.b(gl7Var2, sb);
                                            if (strB3 == null) {
                                                string = null;
                                                break;
                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                gl7Var2.F(i17);
                                                z3 = true;
                                            } else {
                                                sb2.append(strB3);
                                                z3 = z4;
                                            }
                                        }
                                        if (string == null || "".equals(string)) {
                                            i5 = 1;
                                        } else {
                                            int i18 = gl7Var2.b;
                                            String strB4 = crb.b(gl7Var2, sb);
                                            if (";".equals(strB4)) {
                                                if (TtmlNode.ATTR_TTS_COLOR.equals(strA)) {
                                                    i6 = 1;
                                                    erbVar.f = ud1.a(string, true);
                                                    erbVar.g = true;
                                                } else {
                                                    i6 = 1;
                                                    if ("background-color".equals(strA)) {
                                                        erbVar.f2713h = ud1.a(string, true);
                                                        erbVar.f2714i = true;
                                                    } else if ("ruby-position".equals(strA)) {
                                                        if ("text-combine-upright".equals(strA)) {
                                                            if ("all".equals(string)) {
                                                                z = true;
                                                            } else {
                                                                z = true;
                                                            }
                                                            erbVar.q = z;
                                                        } else if ("text-decoration".equals(strA)) {
                                                            if (TtmlNode.UNDERLINE.equals(string)) {
                                                                i6 = 1;
                                                                erbVar.k = 1;
                                                            }
                                                        } else if ("font-family".equals(strA)) {
                                                            erbVar.e = ofa.d0(string);
                                                        } else if ("font-weight".equals(strA)) {
                                                            i6 = 1;
                                                            if ("font-style".equals(strA)) {
                                                                if (TtmlNode.ITALIC.equals(string)) {
                                                                    erbVar.m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = crb.d.matcher(ofa.d0(string));
                                                                if (matcher.matches()) {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case 37:
                                                                            if (!strGroup.equals("%")) {
                                                                                b = 0;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    g0.e();
                                                                                    return;
                                                                            }
                                                                            String strGroup3 = matcher.group(i5);
                                                                            strGroup3.getClass();
                                                                            erbVar.o = Float.parseFloat(strGroup3);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b = 1;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    g0.e();
                                                                                    return;
                                                                            }
                                                                            String strGroup4 = matcher.group(i5);
                                                                            strGroup4.getClass();
                                                                            erbVar.o = Float.parseFloat(strGroup4);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b = 2;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    g0.e();
                                                                                    return;
                                                                            }
                                                                            String strGroup5 = matcher.group(i5);
                                                                            strGroup5.getClass();
                                                                            erbVar.o = Float.parseFloat(strGroup5);
                                                                            break;
                                                                    }
                                                                    b = -1;
                                                                    switch (b) {
                                                                        case 0:
                                                                            i5 = 1;
                                                                            erbVar.n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i5 = 1;
                                                                            erbVar.n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i5 = 1;
                                                                            erbVar.n = 1;
                                                                            break;
                                                                        default:
                                                                            g0.e();
                                                                            return;
                                                                    }
                                                                    String strGroup6 = matcher.group(i5);
                                                                    strGroup6.getClass();
                                                                    erbVar.o = Float.parseFloat(strGroup6);
                                                                } else {
                                                                    te6.J0("Invalid font-size: '" + string + "'.");
                                                                }
                                                            }
                                                        } else if (TtmlNode.BOLD.equals(string)) {
                                                            i6 = 1;
                                                            erbVar.l = 1;
                                                        }
                                                        i5 = 1;
                                                    } else if ("over".equals(string)) {
                                                        erbVar.p = 1;
                                                    } else if ("under".equals(string)) {
                                                        erbVar.p = 2;
                                                        i5 = 1;
                                                    } else {
                                                        i5 = 1;
                                                    }
                                                }
                                                i5 = i6;
                                            } else if ("}".equals(strB4)) {
                                                gl7Var2.F(i18);
                                                if (TtmlNode.ATTR_TTS_COLOR.equals(strA)) {
                                                    i6 = 1;
                                                    erbVar.f = ud1.a(string, true);
                                                    erbVar.g = true;
                                                } else {
                                                    i6 = 1;
                                                    if ("background-color".equals(strA)) {
                                                        erbVar.f2713h = ud1.a(string, true);
                                                        erbVar.f2714i = true;
                                                    } else if ("ruby-position".equals(strA)) {
                                                        if ("text-combine-upright".equals(strA)) {
                                                            if ("all".equals(string) || string.startsWith("digits")) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            erbVar.q = z;
                                                        } else if ("text-decoration".equals(strA)) {
                                                            if (TtmlNode.UNDERLINE.equals(string)) {
                                                                i6 = 1;
                                                                erbVar.k = 1;
                                                            }
                                                        } else if ("font-family".equals(strA)) {
                                                            erbVar.e = ofa.d0(string);
                                                        } else if ("font-weight".equals(strA)) {
                                                            i6 = 1;
                                                            if ("font-style".equals(strA)) {
                                                                if (TtmlNode.ITALIC.equals(string)) {
                                                                    erbVar.m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = crb.d.matcher(ofa.d0(string));
                                                                if (matcher.matches()) {
                                                                    te6.J0("Invalid font-size: '" + string + "'.");
                                                                } else {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case 37:
                                                                            if (!strGroup.equals("%")) {
                                                                                b = 0;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    g0.e();
                                                                                    return;
                                                                            }
                                                                            String strGroup7 = matcher.group(i5);
                                                                            strGroup7.getClass();
                                                                            erbVar.o = Float.parseFloat(strGroup7);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b = 1;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    g0.e();
                                                                                    return;
                                                                            }
                                                                            String strGroup8 = matcher.group(i5);
                                                                            strGroup8.getClass();
                                                                            erbVar.o = Float.parseFloat(strGroup8);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b = 2;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i5 = 1;
                                                                                    erbVar.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    g0.e();
                                                                                    return;
                                                                            }
                                                                            String strGroup9 = matcher.group(i5);
                                                                            strGroup9.getClass();
                                                                            erbVar.o = Float.parseFloat(strGroup9);
                                                                            break;
                                                                    }
                                                                    b = -1;
                                                                    switch (b) {
                                                                        case 0:
                                                                            i5 = 1;
                                                                            erbVar.n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i5 = 1;
                                                                            erbVar.n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i5 = 1;
                                                                            erbVar.n = 1;
                                                                            break;
                                                                        default:
                                                                            g0.e();
                                                                            return;
                                                                    }
                                                                    String strGroup10 = matcher.group(i5);
                                                                    strGroup10.getClass();
                                                                    erbVar.o = Float.parseFloat(strGroup10);
                                                                }
                                                            }
                                                        } else if (TtmlNode.BOLD.equals(string)) {
                                                            i6 = 1;
                                                            erbVar.l = 1;
                                                        }
                                                        i5 = 1;
                                                    } else if ("over".equals(string)) {
                                                        erbVar.p = 1;
                                                    } else if ("under".equals(string)) {
                                                        erbVar.p = 2;
                                                        i5 = 1;
                                                    } else {
                                                        i5 = 1;
                                                    }
                                                }
                                                i5 = i6;
                                            } else {
                                                i5 = 1;
                                            }
                                        }
                                    } else {
                                        i5 = i4;
                                    }
                                } else {
                                    i5 = i4;
                                }
                                i4 = i5;
                                r7 = r14;
                                z2 = false;
                            }
                            int i19 = i4;
                            if ("}".equals(strB2)) {
                                arrayList3.add(erbVar);
                            }
                            i4 = i19;
                            z2 = false;
                            i7 = -1;
                            str = null;
                        }
                        arrayList.addAll(arrayList3);
                    } else if (b2 == 3) {
                        Pattern pattern = prb.a;
                        Charset charset = StandardCharsets.UTF_8;
                        String strH2 = gl7Var.h(charset);
                        if (strH2 == null) {
                            grbVarD = null;
                        } else {
                            Pattern pattern2 = prb.a;
                            Matcher matcher3 = pattern2.matcher(strH2);
                            if (matcher3.matches()) {
                                grbVarD = prb.d(null, matcher3, gl7Var, arrayList);
                            } else {
                                grbVarD = null;
                                String strH3 = gl7Var.h(charset);
                                if (strH3 != null) {
                                    Matcher matcher4 = pattern2.matcher(strH3);
                                    if (matcher4.matches()) {
                                        grbVarD = prb.d(strH2.trim(), matcher4, gl7Var, arrayList);
                                    }
                                }
                            }
                        }
                        if (grbVarD != null) {
                            arrayList2.add(grbVarD);
                        }
                    }
                    ah6Var = this;
                }
            }
        } catch (ParserException e) {
            zg0.t(e);
        }
    }

    @Override // defpackage.gi7
    public boolean l(MotionEvent motionEvent) {
        uk4 uk4Var = (uk4) this.c;
        ii7 ii7Var = uk4Var.d;
        hi7 hi7Var = uk4Var.a;
        ee6 ee6Var = uk4Var.b;
        RecyclerView recyclerView = (RecyclerView) ee6Var.b;
        tk4 tk4Var = (tk4) this.b;
        if (!tk4Var.a(recyclerView, motionEvent) || ((!((bq8) ee6Var.c).n() || !tk4Var.c) && (!((bq8) ee6Var.c).e() || tk4Var.c))) {
            return false;
        }
        hi7Var.a = motionEvent.getPointerId(0);
        hi7Var.b = tk4Var.a;
        hi7Var.c = tk4Var.c;
        gi7 gi7Var = uk4Var.f;
        uk4Var.f = ii7Var;
        uk4 uk4Var2 = ii7Var.e;
        ii7Var.d = uk4Var2.a.c ? 1 : 2;
        uk4Var2.g.k(uk4Var2, gi7Var.f(), ii7Var.d);
        ii7Var.l(motionEvent);
        return true;
    }

    @Override // defpackage.iab
    public void n(View view, String str, Object obj) {
        Object[] objArr;
        view.getClass();
        str.getClass();
        kab kabVar = (kab) this.c;
        ViewManager viewManager = (ViewManager) this.b;
        kabVar.getClass();
        vab vabVar = (vab) kabVar.a.get(str);
        if (vabVar != null) {
            String str2 = vabVar.a;
            Integer num = vabVar.d;
            try {
                if (num == null) {
                    objArr = (Object[]) vab.e.get();
                    objArr[0] = view;
                    objArr[1] = vabVar.a(view.getContext(), obj);
                } else {
                    Object[] objArr2 = (Object[]) vab.f.get();
                    objArr2[0] = view;
                    objArr2[1] = num;
                    objArr2[2] = vabVar.a(view.getContext(), obj);
                    objArr = objArr2;
                }
                vabVar.c.invoke(viewManager, objArr);
                Arrays.fill(objArr, (Object) null);
            } catch (Throwable th) {
                xi3.e(ViewManager.class, "Error while updating prop " + str2, th);
                StringBuilder sbO = js1.o("Error while updating property '", str2, "' of a view managed by: ");
                sbO.append(viewManager.getName());
                throw new JSApplicationIllegalArgumentException(sbO.toString(), th);
            }
        }
    }

    @Override // defpackage.yz6
    public void o(Object obj) {
        eb0 eb0VarC = (eb0) obj;
        if (eb0VarC == null) {
            eb0VarC = eb0.c("Failed to track URL");
        }
        s.e((List) this.b, (sga) this.c, TrackEventType.Error.getActionValue(), eb0VarC);
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onClick() {
        SplashAd splashAd = (SplashAd) this.c;
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            String adUnitId = splashAd.getAdUnitId();
            AdFromChannel adFromChannel = c.a;
            ucVar.d(adUnitId, splashAd.getAdChannel(), AdFormat.APP_OPEN_AD);
        }
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onClose() {
        AdFromChannel adFromChannel = c.a;
        c.c = false;
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            ucVar.h(((SplashAd) this.c).getAdUnitId(), ((SplashAd) this.c).getAdChannel(), AdFormat.APP_OPEN_AD);
        }
        ((SplashAd) this.c).destroy();
    }

    @Override // com.mbridge.msdk.out.SDKInitStatusListener
    public void onInitFail(String str) {
        AdError adErrorT = bxb.t(105, str);
        ((InitializationCompleteCallback) this.c).onInitializationFailed(adErrorT.getMessage());
        String str2 = MintegralMediationAdapter.TAG;
        adErrorT.toString();
    }

    @Override // com.mbridge.msdk.out.SDKInitStatusListener
    public void onInitSuccess() {
        Context context = (Context) this.b;
        MBridgeSDKImpl mBridgeSDKImpl = MintegralMediationAdapter.d;
        int i2 = yzb.r;
        int tagForChildDirectedTreatment = MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment();
        int tagForUnderAgeOfConsent = MobileAds.getRequestConfiguration().getTagForUnderAgeOfConsent();
        boolean z = jna.b0() && MobileAds.getRequestConfiguration().getAgeRestrictedTreatment() == AgeRestrictedTreatment.CHILD;
        if (tagForChildDirectedTreatment == 1 || tagForUnderAgeOfConsent == 1 || z) {
            mBridgeSDKImpl.setCoppaStatus(context, true);
        } else if (tagForChildDirectedTreatment == 0 || tagForUnderAgeOfConsent == 0) {
            mBridgeSDKImpl.setCoppaStatus(context, false);
        }
        ((InitializationCompleteCallback) this.c).onInitializationSucceeded();
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public void onSetUserIDFailure(String str) {
        rv.C("OfferWallManager", "user change setUserId error");
        ((i) this.c).b(false);
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public void onSetUserIDSuccess() {
        SparseArray sparseArray = rc7.a;
        rc7.c = xxa.a.A();
        ((r55) this.b).invoke();
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onShowFail(com.cms.ad.sdk.api.AdError adError) {
        adError.getClass();
        AdFromChannel adFromChannel = c.a;
        c.c = false;
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            uc.n(ucVar, new AdError(adError.getCode(), adError.getMessage(), ""), ((SplashAd) this.c).getAdUnitId(), AdFormat.APP_OPEN_AD, 4);
        }
        ((SplashAd) this.c).destroy();
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onShowSuccess() {
        AdFromChannel adFromChannel = c.a;
        c.c = true;
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            ucVar.u(((SplashAd) this.c).getAdUnitId(), ((SplashAd) this.c).getAdChannel(), AdFormat.APP_OPEN_AD);
        }
    }

    @Override // defpackage.yz6
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }

    @Override // defpackage.gs4
    public za1 p(o83 o83Var, int i2, qv4 qv4Var, es4 es4Var) {
        o83Var.getClass();
        es4Var.getClass();
        try {
            String str = o83Var.k;
            if (str == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            int iZ = z(str);
            Resources resources = (Resources) this.b;
            ThreadLocal threadLocal = cx8.a;
            Drawable drawableA = xw8.a(resources, iZ, null);
            if (drawableA == null) {
                return null;
            }
            w62 w62Var = new w62();
            w62Var.d = drawableA;
            return w62Var;
        } catch (Throwable th) {
            xi3.g("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }

    @Override // defpackage.z1a
    public int q() {
        return 1;
    }

    @Override // defpackage.kz9
    public pg6 s(MemoryCache$Key memoryCache$Key) {
        on8 on8Var = (on8) ((pn8) this.c).get(memoryCache$Key);
        if (on8Var != null) {
            return new pg6(on8Var.a, on8Var.b);
        }
        return null;
    }

    @Override // defpackage.co4
    public void t() {
        ((Ref$BooleanRef) this.c).element = false;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) throws Throwable {
        Throwable th;
        FileWriter fileWriter;
        switch (this.a) {
            case 15:
                a aVar = (a) this.c;
                JSONObject jSONObject = (JSONObject) ((com.google.firebase.crashlytics.internal.concurrency.a) this.b).c.a.submit(new ht0(this, 4)).get();
                FileWriter fileWriter2 = null;
                if (jSONObject != null) {
                    ng9 ng9VarL = aVar.c.l(jSONObject);
                    zr zrVar = aVar.e;
                    long j = ng9VarL.c;
                    zrVar.getClass();
                    try {
                        jSONObject.put("expires_at", j);
                        fileWriter = new FileWriter(zrVar.a);
                        try {
                            try {
                                fileWriter.write(jSONObject.toString());
                                fileWriter.flush();
                            } catch (Exception e) {
                                e = e;
                                Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileWriter2 = fileWriter;
                            ki1.i(fileWriter2, "Failed to close settings writer.");
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileWriter = null;
                    } catch (Throwable th3) {
                        th = th3;
                        ki1.i(fileWriter2, "Failed to close settings writer.");
                        throw th;
                    }
                    ki1.i(fileWriter, "Failed to close settings writer.");
                    jSONObject.toString();
                    String str = aVar.b.f;
                    SharedPreferences.Editor editorEdit = aVar.a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    editorEdit.putString("existing_instance_identifier", str);
                    editorEdit.apply();
                    aVar.f1094h.set(ng9VarL);
                    ((TaskCompletionSource) aVar.f1095i.get()).trySetResult(ng9VarL);
                    break;
                }
                return Tasks.forResult(null);
            default:
                return Tasks.forResult(new q1c(((a0c) this.b).b, ((j3c) this.c).a, ((Long) obj).longValue()));
        }
    }

    public String toString() {
        switch (this.a) {
            case 7:
                String string = "[ ";
                if (((tp9) this.b) != null) {
                    for (int i2 = 0; i2 < 9; i2++) {
                        StringBuilder sbN = js1.n(string);
                        sbN.append(((tp9) this.b).f4223h[i2]);
                        sbN.append(" ");
                        string = sbN.toString();
                    }
                }
                StringBuilder sbS = ij6.s(string, "] ");
                sbS.append((tp9) this.b);
                return sbS.toString();
            default:
                return super.toString();
        }
    }

    public void u(ValueAnimator valueAnimator) {
        ol4 ol4Var = new ol4(16);
        valueAnimator.addListener((ua1) this.c);
        ((ArrayList) this.b).add(ol4Var);
    }

    public void v(int i2, int[] iArr) {
        h74 h74Var;
        h74 h74Var2;
        h74 h74Var3;
        g74 g74Var = (g74) this.b;
        if (i2 == 0) {
            zg0.p("No error correction bytes");
            return;
        }
        int length = iArr.length - i2;
        if (length <= 0) {
            zg0.p("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int i3 = 1;
        int i4 = 0;
        if (i2 >= arrayList.size()) {
            h74 h74Var4 = (h74) yz0.e(1, arrayList);
            int size = arrayList.size();
            while (size <= i2) {
                int[] iArr2 = {i3, g74Var.a[(size - 1) + g74Var.f]};
                if (iArr2[i4] == 0) {
                    int i5 = i3;
                    while (i5 < 2 && iArr2[i5] == 0) {
                        i5++;
                    }
                    if (i5 == 2) {
                        iArr2 = new int[]{i4};
                    } else {
                        int i6 = 2 - i5;
                        int[] iArr3 = new int[i6];
                        System.arraycopy(iArr2, i5, iArr3, i4, i6);
                        iArr2 = iArr3;
                    }
                }
                g74 g74Var2 = h74Var4.a;
                if (!g74Var2.equals(g74Var)) {
                    zg0.p("GenericGFPolys do not have same GenericGF field");
                    return;
                }
                int[] iArr4 = h74Var4.b;
                if (iArr4[i4] == 0 || iArr2[i4] == 0) {
                    h74Var4 = g74Var2.c;
                } else {
                    int length2 = iArr4.length;
                    int length3 = iArr2.length;
                    int[] iArr5 = new int[(length2 + length3) - i3];
                    int i7 = i4;
                    while (i7 < length2) {
                        int i8 = iArr4[i7];
                        while (i4 < length3) {
                            int i9 = i7 + i4;
                            iArr5[i9] = iArr5[i9] ^ g74Var2.a(i8, iArr2[i4]);
                            i4++;
                            iArr4 = iArr4;
                        }
                        i7++;
                        i4 = 0;
                    }
                    h74Var4 = new h74(g74Var2, iArr5);
                }
                arrayList.add(h74Var4);
                size++;
                i3 = 1;
                i4 = 0;
            }
        }
        h74 h74Var5 = (h74) arrayList.get(i2);
        int[] iArr6 = new int[length];
        System.arraycopy(iArr, 0, iArr6, 0, length);
        if (length == 0) {
            gx8.c();
            return;
        }
        if (length > 1 && iArr6[0] == 0) {
            int i10 = 1;
            while (i10 < length && iArr6[i10] == 0) {
                i10++;
            }
            if (i10 == length) {
                iArr6 = new int[]{0};
            } else {
                int i11 = length - i10;
                int[] iArr7 = new int[i11];
                System.arraycopy(iArr6, i10, iArr7, 0, i11);
                iArr6 = iArr7;
            }
        }
        if (i2 < 0) {
            gx8.c();
            return;
        }
        int length4 = iArr6.length;
        int[] iArr8 = new int[length4 + i2];
        for (int i12 = 0; i12 < length4; i12++) {
            iArr8[i12] = g74Var.a(iArr6[i12], 1);
        }
        h74 h74Var6 = new h74(g74Var, iArr8);
        g74 g74Var3 = h74Var5.a;
        int[] iArr9 = h74Var5.b;
        boolean zEquals = g74Var.equals(g74Var3);
        h74 h74Var7 = g74Var.c;
        if (!zEquals) {
            zg0.p("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (iArr9[0] == 0) {
            zg0.p("Divide by 0");
            return;
        }
        int i13 = iArr9[(iArr9.length - 1) - h74Var5.b()];
        if (i13 == 0) {
            throw new ArithmeticException();
        }
        int i14 = g74Var.a[(g74Var.d - g74Var.b[i13]) - 1];
        h74 h74VarA = h74Var7;
        while (true) {
            int[] iArr10 = h74Var6.b;
            if (h74Var6.b() < h74Var5.b() || iArr10[0] == 0) {
                break;
            }
            int iB = h74Var6.b() - h74Var5.b();
            int iA = g74Var.a(iArr10[(iArr10.length - 1) - h74Var6.b()], i14);
            g74 g74Var4 = h74Var5.a;
            if (iB < 0) {
                gx8.c();
                return;
            }
            if (iA == 0) {
                h74Var2 = g74Var4.c;
                h74Var = h74Var5;
            } else {
                int length5 = iArr9.length;
                int[] iArr11 = new int[length5 + iB];
                int i15 = 0;
                while (i15 < length5) {
                    iArr11[i15] = g74Var4.a(iArr9[i15], iA);
                    i15++;
                    h74Var5 = h74Var5;
                }
                h74Var = h74Var5;
                h74Var2 = new h74(g74Var4, iArr11);
            }
            if (iB < 0) {
                gx8.c();
                return;
            }
            if (iA == 0) {
                h74Var3 = h74Var7;
            } else {
                int[] iArr12 = new int[iB + 1];
                iArr12[0] = iA;
                h74Var3 = new h74(g74Var, iArr12);
            }
            h74VarA = h74VarA.a(h74Var3);
            h74Var6 = h74Var6.a(h74Var2);
            h74Var5 = h74Var;
        }
        int[] iArr13 = new h74[]{h74VarA, h74Var6}[1].b;
        int length6 = i2 - iArr13.length;
        for (int i16 = 0; i16 < length6; i16++) {
            iArr[length + i16] = 0;
        }
        System.arraycopy(iArr13, 0, iArr, length + length6, iArr13.length);
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        afb afbVar = (afb) this.b;
        cw5 cw5Var = (cw5) this.c;
        cw5 cw5Var2 = new cw5();
        cw5Var2.a = cw5Var.a;
        cw5Var2.b = cw5Var.b;
        cw5Var2.c = cw5Var.c;
        cw5Var2.d = cw5Var.d;
        return afbVar.r(view, ktbVar, cw5Var2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    @Override // defpackage.co4
    public void x(float f, boolean z) {
        EpisodeEntity episodeEntity;
        ExitRecommendV3Dialog exitRecommendV3Dialog;
        ExitRecommendDialog exitRecommendDialog;
        boolean z2;
        PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.b;
        View imaPlayLayout = playerContainerView2.getImaPlayLayout();
        if (imaPlayLayout != null) {
            imaPlayLayout.setVisibility(8);
        }
        com.newleaf.app.android.victor.player.statistics.c cVar = playerContainerView2.b;
        if (cVar != null) {
            cVar.d();
        }
        playerContainerView2.getMBinding().d.post(new zv7(playerContainerView2, 7));
        if (playerContainerView2.R.isPlaying() || playerContainerView2.isUserPause) {
            return;
        }
        Context context = playerContainerView2.getContext();
        context.getClass();
        if (((CommonActivity) context).x) {
            episodeEntity = playerContainerView2.getMViewModel().F;
            if (episodeEntity != null) {
                if (f == -1.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rp4.c(playerContainerView2, false, "iaa", !z2, 1);
                return;
            }
            if (f == -1.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            rp4.c(playerContainerView2, false, "iaa", !z2, 1);
            return;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            episodeEntity = playerContainerView2.getMViewModel().F;
            if ((episodeEntity != null || episodeEntity.getIs_lock() != 1) && (((exitRecommendV3Dialog = playerContainerView2.g) == null || !exitRecommendV3Dialog.d) && ((exitRecommendDialog = playerContainerView2.f2247h) == null || !exitRecommendDialog.d))) {
                if (f == -1.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rp4.c(playerContainerView2, false, "iaa", !z2, 1);
                return;
            }
        }
        rv.C("PlayCommon", "resumeContent: no resume or locked returned");
    }

    public String y(ll5 ll5Var) {
        String str;
        synchronized (((e62) this.b)) {
            str = (String) ((e62) this.b).b(ll5Var);
        }
        if (str == null) {
            d49 d49Var = (d49) ((i93) this.c).e();
            try {
                ll5Var.updateDiskCacheKey(d49Var.a);
                byte[] bArrDigest = d49Var.a.digest();
                char[] cArr = hya.b;
                synchronized (cArr) {
                    for (int i2 = 0; i2 < bArrDigest.length; i2++) {
                        byte b = bArrDigest[i2];
                        int i3 = i2 * 2;
                        char[] cArr2 = hya.a;
                        cArr[i3] = cArr2[(b & 255) >>> 4];
                        cArr[i3 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
                ((i93) this.c).d(d49Var);
            } catch (Throwable th) {
                ((i93) this.c).d(d49Var);
                throw th;
            }
        }
        synchronized (((e62) this.b)) {
            ((e62) this.b).e(ll5Var, str);
        }
        return str;
    }

    public int z(String str) {
        Integer intOrNull;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            Uri uri = Uri.parse(str);
            uri.getClass();
            if (!"res".equals(qwa.b(uri)) && !"android.resource".equals(qwa.b(uri))) {
                o52.g(uri, "Unsupported uri ");
                return 0;
            }
            List<String> pathSegments = uri.getPathSegments();
            pathSegments.getClass();
            String str2 = (String) CollectionsKt.W(pathSegments);
            if (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) {
                gx8.g(uri.getPath(), "Unable to read resource ID from ");
                return 0;
            }
            concurrentHashMap.put(str, intOrNull);
            obj = intOrNull;
        }
        return ((Number) obj).intValue();
    }

    @Override // defpackage.ae8
    public void a(c38 c38Var, int i2) throws IOException {
        int[] iArr = (int[]) this.c;
        try {
            c38Var.read((byte[]) this.b, iArr[0], i2);
            iArr[0] = iArr[0] + i2;
        } finally {
            c38Var.close();
        }
    }

    public ah6(xz1 xz1Var, xzb xzbVar, a4a a4aVar) {
        this.a = 27;
        this.b = xz1Var;
        this.c = xzbVar;
    }

    public /* synthetic */ ah6(Object obj, int i2, Object obj2, boolean z) {
        this.a = i2;
        this.c = obj;
        this.b = obj2;
    }

    public ah6(TargetingParams targetingParams, DataRestrictionsImpl dataRestrictionsImpl) {
        this.a = 29;
        this.b = new TargetingInfoImpl(targetingParams);
        this.c = dataRestrictionsImpl;
    }

    public /* synthetic */ ah6(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public ah6(Resources resources) {
        this.a = 25;
        resources.getClass();
        this.b = resources;
        this.c = new ConcurrentHashMap();
    }

    public ah6(vg6 vg6Var, m10 m10Var) {
        this.a = 0;
        m10Var.getClass();
        this.b = vg6Var;
        this.c = m10Var;
    }

    public ah6(g74 g74Var) {
        this.a = 11;
        this.b = g74Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new h74(g74Var, new int[]{1}));
    }

    public ah6(v68 v68Var) {
        this.a = 7;
        this.c = v68Var;
    }

    public ah6(int i2, m10 m10Var) {
        this.a = 10;
        this.b = m10Var;
        this.c = new pn8(i2, this);
    }

    public ah6(Function1 function1, Function1 function2) {
        this.a = 21;
        function1.getClass();
        function2.getClass();
        this.b = function1;
        this.c = function2;
    }

    public ah6(sda sdaVar) {
        this.a = 8;
        this.b = sdaVar;
        this.c = new gl7();
    }

    public ah6(uk4 uk4Var) {
        this.a = 5;
        this.c = uk4Var;
        this.b = uk4Var.a();
    }

    public ah6(ViewManager viewManager) {
        this.a = 22;
        this.b = viewManager;
        HashMap map = lab.a;
        this.c = lab.c(viewManager.getClass());
    }

    @Override // defpackage.y89
    public void k(sda sdaVar, fi3 fi3Var, fla flaVar) {
    }

    public ah6(bla blaVar) {
        this.a = 20;
        this.c = blaVar;
        this.b = new b31(new byte[4], 4, 2, (byte) 0);
    }
}
