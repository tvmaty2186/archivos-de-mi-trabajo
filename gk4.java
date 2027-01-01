package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gk4 implements kl7 {
    public final ek4 a;
    public final ak4 b;
    public static final Pattern c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern d = Pattern.compile("VIDEO=\"(.+?)\"");
    public static final Pattern e = Pattern.compile("AUDIO=\"(.+?)\"");
    public static final Pattern f = Pattern.compile("SUBTITLES=\"(.+?)\"");
    public static final Pattern g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f2864h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f2865i = Pattern.compile("CHANNELS=\"(.+?)\"");
    public static final Pattern j = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    public static final Pattern k = Pattern.compile("CODECS=\"(.+?)\"");
    public static final Pattern l = Pattern.compile("SUPPLEMENTAL-CODECS=\"(.+?)\"");
    public static final Pattern m = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern n = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern o = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern p = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern q = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    public static final Pattern r = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern s = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern t = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern u = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern v = a("CAN-SKIP-DATERANGES");
    public static final Pattern w = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern x = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern y = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern z = a("CAN-BLOCK-RELOAD");
    public static final Pattern A = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern B = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern C = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern D = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern E = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern F = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern G = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern H = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern I = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern J = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern K = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern L = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern M = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern N = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern O = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern P = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern Q = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern R = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern S = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern T = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern U = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern V = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern W = a("AUTOSELECT");
    public static final Pattern X = a("DEFAULT");
    public static final Pattern Y = a("FORCED");
    public static final Pattern Z = a("INDEPENDENT");
    public static final Pattern a0 = a("GAP");
    public static final Pattern b0 = a("PRECISE");
    public static final Pattern c0 = Pattern.compile("VALUE=\"(.+?)\"");
    public static final Pattern d0 = Pattern.compile("IMPORT=\"(.+?)\"");
    public static final Pattern e0 = Pattern.compile("[:,]ID=\"(.+?)\"");
    public static final Pattern f0 = Pattern.compile("CLASS=\"(.+?)\"");
    public static final Pattern g0 = Pattern.compile("START-DATE=\"(.+?)\"");
    public static final Pattern h0 = Pattern.compile("CUE=\"(.+?)\"");
    public static final Pattern i0 = Pattern.compile("END-DATE=\"(.+?)\"");
    public static final Pattern j0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    public static final Pattern k0 = a("END-ON-NEXT");
    public static final Pattern l0 = Pattern.compile("X-ASSET-URI=\"(.+?)\"");
    public static final Pattern m0 = Pattern.compile("X-ASSET-LIST=\"(.+?)\"");
    public static final Pattern n0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern o0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    public static final Pattern p0 = Pattern.compile("X-SNAP=\"(.+?)\"");
    public static final Pattern q0 = Pattern.compile("X-RESTRICT=\"(.+?)\"");
    public static final Pattern r0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    public static final Pattern s0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public gk4(ek4 ek4Var, ak4 ak4Var) {
        this.a = ek4Var;
        this.b = ak4Var;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static DrmInitData b(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i2 = 0; i2 < schemeDataArr.length; i2++) {
            schemeDataArr2[i2] = schemeDataArr[i2].copyWithData(null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    public static DrmInitData.SchemeData c(String str, HashMap map, String str2) throws ParserException {
        String strJ = j(str, M, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = N;
        if (zEquals) {
            String strK = k(str, pattern, map);
            return new DrmInitData.SchemeData(hw0.d, MimeTypes.VIDEO_MP4, Base64.decode(strK.substring(strK.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = hw0.d;
            int i2 = jya.a;
            return new DrmInitData.SchemeData(uuid, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strJ)) {
            return null;
        }
        String strK2 = k(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strK2.substring(strK2.indexOf(44)), 0);
        UUID uuid2 = hw0.e;
        return new DrmInitData.SchemeData(uuid2, MimeTypes.VIDEO_MP4, ju1.j(uuid2, null, bArrDecode));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:271:0x07db A[PHI: r25
      0x07db: PHI (r25v29 java.lang.String[]) = (r25v25 java.lang.String[]), (r25v26 java.lang.String[]), (r25v27 java.lang.String[]), (r25v30 java.lang.String[]) binds: [B:281:0x0800, B:277:0x07f3, B:273:0x07e5, B:270:0x07d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:332:0x0908  */
    /* JADX WARN: Code duplicated, block: B:413:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:415:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:418:0x0aee  */
    /* JADX WARN: Multi-variable type inference failed */
    public static ak4 d(ek4 ek4Var, ak4 ak4Var, i93 i93Var, String str) throws IOException {
        TreeMap treeMap;
        vj4 vj4Var;
        ArrayList arrayList;
        int i2;
        String str2;
        ArrayList arrayList2;
        xj4 xj4Var;
        vj4 vj4Var2;
        int i3;
        DrmInitData drmInitData;
        xj4 xj4Var2;
        long j2;
        int i4;
        DrmInitData drmInitDataB;
        xj4 xj4Var3;
        String[] strArr;
        byte b;
        long j3;
        long j4;
        DrmInitData drmInitData2;
        ek4Var = ek4Var;
        ak4Var = ak4Var;
        boolean z2 = ek4Var.c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        zj4 zj4Var = new zj4(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, false, false);
        TreeMap treeMap2 = new TreeMap();
        boolean z3 = z2;
        String strJ = "";
        long j5 = -9223372036854775807L;
        long j6 = 0;
        long j7 = 0;
        long jO = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long jLongValue = 0;
        long j11 = 0;
        long j12 = -1;
        boolean zG = false;
        vj4 vj4Var3 = null;
        int i5 = 0;
        DrmInitData drmInitData3 = null;
        xj4 xj4Var4 = null;
        DrmInitData drmInitData4 = null;
        int i6 = 0;
        String strK = null;
        String strJ2 = null;
        int i7 = 0;
        boolean z4 = false;
        int i8 = 0;
        String str3 = null;
        boolean z5 = false;
        int i9 = 0;
        long j13 = -9223372036854775807L;
        long j14 = -9223372036854775807L;
        boolean z6 = false;
        int i10 = 1;
        while (i93Var.K()) {
            String strN = i93Var.N();
            if (strN.startsWith("#EXT")) {
                arrayList6.add(strN);
            }
            if (strN.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strK2 = k(strN, t, map);
                if ("VOD".equals(strK2)) {
                    i5 = 1;
                } else if ("EVENT".equals(strK2)) {
                    i5 = 2;
                }
            } else if (strN.equals("#EXT-X-I-FRAMES-ONLY")) {
                z5 = true;
            } else {
                if (strN.startsWith("#EXT-X-START")) {
                    double d2 = Double.parseDouble(k(strN, F, Collections.EMPTY_MAP));
                    arrayList6 = arrayList6;
                    arrayList7 = arrayList7;
                    zG = g(strN, b0);
                    j5 = (long) (d2 * 1000000.0d);
                } else {
                    arrayList6 = arrayList6;
                    arrayList7 = arrayList7;
                    if (strN.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double dH = h(strN, u, -9.223372036854776E18d);
                        long j15 = dH == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH * 1000000.0d);
                        boolean zG2 = g(strN, v);
                        double dH2 = h(strN, x, -9.223372036854776E18d);
                        long j16 = dH2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH2 * 1000000.0d);
                        double dH3 = h(strN, y, -9.223372036854776E18d);
                        arrayList6 = arrayList6;
                        arrayList7 = arrayList7;
                        zj4Var = new zj4(j15, j16, dH3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH3 * 1000000.0d), zG2, g(strN, z));
                    } else if (strN.startsWith("#EXT-X-PART-INF")) {
                        j14 = (long) (Double.parseDouble(k(strN, r, Collections.EMPTY_MAP)) * 1000000.0d);
                    } else {
                        boolean zStartsWith = strN.startsWith("#EXT-X-MAP");
                        Pattern pattern = H;
                        zG = zG;
                        Pattern pattern2 = N;
                        if (zStartsWith) {
                            String strK3 = k(strN, pattern2, map);
                            String strJ3 = j(strN, pattern, null, map);
                            if (strJ3 != null) {
                                int i11 = jya.a;
                                String[] strArrSplit = strJ3.split("@", -1);
                                j12 = Long.parseLong(strArrSplit[i7]);
                                if (strArrSplit.length > 1) {
                                    j9 = Long.parseLong(strArrSplit[1]);
                                }
                            }
                            long j17 = j12 == -1 ? 0L : j9;
                            if (strK != null && strJ2 == null) {
                                throw ParserException.createForMalformedManifest("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            String str4 = strK;
                            xj4 xj4Var5 = new xj4(j17, j12, strK3, str4, strJ2);
                            strK = str4;
                            String str5 = strJ2;
                            if (j12 != -1) {
                                j17 += j12;
                            }
                            j9 = j17;
                            arrayList6 = arrayList6;
                            xj4Var4 = xj4Var5;
                            j12 = -1;
                            arrayList7 = arrayList7;
                            zG = zG;
                            strJ2 = str5;
                        } else {
                            zj4Var = zj4Var;
                            strJ2 = strJ2;
                            if (strN.startsWith("#EXT-X-TARGETDURATION")) {
                                j13 = ((long) Integer.parseInt(k(strN, o, Collections.EMPTY_MAP))) * 1000000;
                            } else if (strN.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j8 = Long.parseLong(k(strN, A, Collections.EMPTY_MAP));
                                j7 = j8;
                                arrayList7 = arrayList7;
                                zG = zG;
                                strJ2 = strJ2;
                                zj4Var = zj4Var;
                            } else if (strN.startsWith("#EXT-X-VERSION")) {
                                i10 = Integer.parseInt(k(strN, s, Collections.EMPTY_MAP));
                            } else {
                                if (strN.startsWith("#EXT-X-DEFINE")) {
                                    String strJ4 = j(strN, d0, null, map);
                                    if (strJ4 != null) {
                                        String str6 = (String) ek4Var.l.get(strJ4);
                                        if (str6 != null) {
                                            map.put(strJ4, str6);
                                        }
                                    } else {
                                        map.put(k(strN, S, map), k(strN, c0, map));
                                    }
                                    treeMap = treeMap2;
                                    vj4Var = vj4Var3;
                                    arrayList = arrayList6;
                                    i2 = i7;
                                    str2 = str3;
                                    arrayList2 = arrayList7;
                                    xj4Var = xj4Var4;
                                } else if (strN.startsWith("#EXTINF")) {
                                    jLongValue = new BigDecimal(k(strN, B, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
                                    strJ = j(strN, C, "", map);
                                } else if (strN.startsWith("#EXT-X-SKIP")) {
                                    int i12 = Integer.parseInt(k(strN, w, Collections.EMPTY_MAP));
                                    bxb.m((ak4Var == null || !arrayList3.isEmpty()) ? i7 : 1);
                                    int i13 = jya.a;
                                    long j18 = ak4Var.k;
                                    ImmutableList immutableList = ak4Var.r;
                                    int i14 = (int) (j7 - j18);
                                    int i15 = i12 + i14;
                                    if (i14 < 0 || i15 > immutableList.size()) {
                                        throw new IOException() { // from class: io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistParser$DeltaUpdateException
                                        };
                                    }
                                    long j19 = j10;
                                    while (i14 < i15) {
                                        xj4 xj4Var6 = (xj4) immutableList.get(i14);
                                        ArrayList arrayList8 = arrayList6;
                                        if (j7 != ak4Var.k) {
                                            int i16 = (ak4Var.j - i8) + xj4Var6.d;
                                            ImmutableList immutableList2 = xj4Var6.m;
                                            ArrayList arrayList9 = new ArrayList();
                                            int i17 = i7;
                                            long j20 = j19;
                                            while (i17 < immutableList2.size()) {
                                                vj4 vj4Var4 = (vj4) immutableList2.get(i17);
                                                arrayList9.add(new vj4(vj4Var4.a, vj4Var4.b, vj4Var4.c, i16, j20, vj4Var4.f, vj4Var4.g, vj4Var4.f4637h, vj4Var4.f4638i, vj4Var4.j, vj4Var4.k, vj4Var4.l, vj4Var4.m));
                                                j20 += vj4Var4.c;
                                                i17++;
                                                immutableList2 = immutableList2;
                                                vj4Var3 = vj4Var3;
                                            }
                                            vj4Var2 = vj4Var3;
                                            xj4Var6 = new xj4(xj4Var6.a, xj4Var6.b, xj4Var6.l, xj4Var6.c, i16, j19, xj4Var6.f, xj4Var6.g, xj4Var6.f4637h, xj4Var6.f4638i, xj4Var6.j, xj4Var6.k, arrayList9);
                                        } else {
                                            vj4Var2 = vj4Var3;
                                        }
                                        arrayList3.add(xj4Var6);
                                        long j21 = xj4Var6.c;
                                        String str7 = xj4Var6.f4637h;
                                        j19 += j21;
                                        long j22 = xj4Var6.j;
                                        if (j22 != -1) {
                                            j9 = xj4Var6.f4638i + j22;
                                        }
                                        int i18 = xj4Var6.d;
                                        xj4 xj4Var7 = xj4Var6.b;
                                        DrmInitData drmInitData5 = xj4Var6.f;
                                        String str8 = xj4Var6.g;
                                        if (str7 == null || !str7.equals(Long.toHexString(j8))) {
                                            strJ2 = str7;
                                        }
                                        j8++;
                                        i14++;
                                        i6 = i18;
                                        xj4Var4 = xj4Var7;
                                        strK = str8;
                                        drmInitData3 = drmInitData5;
                                        j6 = j19;
                                        arrayList6 = arrayList8;
                                        vj4Var3 = vj4Var2;
                                        ak4Var = ak4Var;
                                    }
                                    ek4Var = ek4Var;
                                    ak4Var = ak4Var;
                                    arrayList6 = arrayList6;
                                    arrayList7 = arrayList7;
                                    zG = zG;
                                    strJ2 = strJ2;
                                    zj4Var = zj4Var;
                                    j10 = j19;
                                } else {
                                    vj4Var = vj4Var3;
                                    arrayList = arrayList6;
                                    if (strN.startsWith("#EXT-X-KEY")) {
                                        String strK4 = k(strN, K, map);
                                        String strJ5 = j(strN, L, "identity", map);
                                        if ("NONE".equals(strK4)) {
                                            treeMap2.clear();
                                            drmInitData3 = null;
                                            strK = null;
                                            strJ2 = null;
                                        } else {
                                            strJ2 = j(strN, O, null, map);
                                            if (!"identity".equals(strJ5)) {
                                                String str9 = str3;
                                                str3 = str9 == null ? ("SAMPLE-AES-CENC".equals(strK4) || "SAMPLE-AES-CTR".equals(strK4)) ? C.CENC_TYPE_cenc : C.CENC_TYPE_cbcs : str9;
                                                DrmInitData.SchemeData schemeDataC = c(strN, map, strJ5);
                                                if (schemeDataC != null) {
                                                    treeMap2.put(strJ5, schemeDataC);
                                                    drmInitData3 = null;
                                                }
                                                strK = null;
                                            } else if ("AES-128".equals(strK4)) {
                                                strK = k(strN, pattern2, map);
                                                strJ2 = strJ2;
                                            }
                                            strK = null;
                                        }
                                    } else {
                                        str2 = str3;
                                        if (strN.startsWith("#EXT-X-BYTERANGE")) {
                                            String strK5 = k(strN, G, map);
                                            int i19 = jya.a;
                                            String[] strArrSplit2 = strK5.split("@", -1);
                                            j12 = Long.parseLong(strArrSplit2[i7]);
                                            if (strArrSplit2.length > 1) {
                                                j9 = Long.parseLong(strArrSplit2[1]);
                                            }
                                        } else if (strN.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i8 = Integer.parseInt(strN.substring(strN.indexOf(58) + 1));
                                            ek4Var = ek4Var;
                                            ak4Var = ak4Var;
                                            str3 = str2;
                                            arrayList7 = arrayList7;
                                            zG = zG;
                                            strJ2 = strJ2;
                                            zj4Var = zj4Var;
                                            arrayList6 = arrayList;
                                            vj4Var3 = vj4Var;
                                            z4 = true;
                                        } else if (strN.equals("#EXT-X-DISCONTINUITY")) {
                                            i6++;
                                        } else {
                                            if (strN.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (jO == 0) {
                                                    jO = jya.O(jya.R(strN.substring(strN.indexOf(58) + 1))) - j10;
                                                }
                                            } else if (strN.equals("#EXT-X-GAP")) {
                                                ek4Var = ek4Var;
                                                ak4Var = ak4Var;
                                                str3 = str2;
                                                arrayList7 = arrayList7;
                                                zG = zG;
                                                strJ2 = strJ2;
                                                zj4Var = zj4Var;
                                                arrayList6 = arrayList;
                                                vj4Var3 = vj4Var;
                                                i9 = 1;
                                            } else if (strN.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                ek4Var = ek4Var;
                                                ak4Var = ak4Var;
                                                str3 = str2;
                                                arrayList7 = arrayList7;
                                                zG = zG;
                                                strJ2 = strJ2;
                                                zj4Var = zj4Var;
                                                arrayList6 = arrayList;
                                                vj4Var3 = vj4Var;
                                                z3 = true;
                                            } else if (strN.equals("#EXT-X-ENDLIST")) {
                                                ek4Var = ek4Var;
                                                ak4Var = ak4Var;
                                                str3 = str2;
                                                arrayList7 = arrayList7;
                                                zG = zG;
                                                strJ2 = strJ2;
                                                zj4Var = zj4Var;
                                                arrayList6 = arrayList;
                                                vj4Var3 = vj4Var;
                                                z6 = true;
                                            } else if (strN.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long jI = i(strN, D);
                                                Matcher matcher = E.matcher(strN);
                                                if (matcher.find()) {
                                                    String strGroup = matcher.group(1);
                                                    strGroup.getClass();
                                                    i3 = Integer.parseInt(strGroup);
                                                } else {
                                                    i3 = -1;
                                                }
                                                arrayList5.add(new wj4(Uri.parse(e94.J(str, k(strN, pattern2, map))), jI, i3));
                                            } else if (!strN.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                DrmInitData drmInitData6 = drmInitData4;
                                                xj4 xj4Var8 = xj4Var4;
                                                if (strN.startsWith("#EXT-X-PART")) {
                                                    String hexString = strK == null ? null : strJ2 != null ? strJ2 : Long.toHexString(j8);
                                                    String strK6 = k(strN, pattern2, map);
                                                    DrmInitData drmInitDataB2 = drmInitData6;
                                                    long j23 = (long) (Double.parseDouble(k(strN, p, Collections.EMPTY_MAP)) * 1000000.0d);
                                                    boolean zG3 = g(strN, Z) | (z3 && arrayList4.isEmpty());
                                                    boolean zG4 = g(strN, a0);
                                                    String strJ6 = j(strN, pattern, null, map);
                                                    if (strJ6 != null) {
                                                        int i20 = jya.a;
                                                        String[] strArrSplit3 = strJ6.split("@", -1);
                                                        j4 = Long.parseLong(strArrSplit3[0]);
                                                        j3 = j23;
                                                        if (strArrSplit3.length > 1) {
                                                            j11 = Long.parseLong(strArrSplit3[1]);
                                                        }
                                                    } else {
                                                        j3 = j23;
                                                        j4 = -1;
                                                    }
                                                    long j24 = j4 == -1 ? 0L : j11;
                                                    if (drmInitData3 != null || treeMap2.isEmpty()) {
                                                        drmInitData2 = drmInitData3;
                                                    } else {
                                                        DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap2.values().toArray(new DrmInitData.SchemeData[0]);
                                                        DrmInitData drmInitData7 = new DrmInitData(str2, schemeDataArr);
                                                        if (drmInitDataB2 == null) {
                                                            drmInitDataB2 = b(str2, schemeDataArr);
                                                        }
                                                        drmInitData2 = drmInitData7;
                                                    }
                                                    long j25 = j3;
                                                    long j26 = j6;
                                                    String str10 = hexString;
                                                    long j27 = j4;
                                                    arrayList4.add(new vj4(strK6, xj4Var8, j25, i6, j26, drmInitData2, strK, str10, j24, j27, zG4, zG3, false));
                                                    j6 = j26 + j25;
                                                    if (j4 != -1) {
                                                        j24 += j27;
                                                    }
                                                    j11 = j24;
                                                    ek4Var = ek4Var;
                                                    xj4Var4 = xj4Var8;
                                                    drmInitData4 = drmInitDataB2;
                                                    str3 = str2;
                                                    drmInitData3 = drmInitData2;
                                                    arrayList7 = arrayList7;
                                                    zG = zG;
                                                    strJ2 = strJ2;
                                                    zj4Var = zj4Var;
                                                    arrayList6 = arrayList;
                                                    vj4Var3 = vj4Var;
                                                    i7 = 0;
                                                    ak4Var = ak4Var;
                                                } else {
                                                    xj4Var = xj4Var8;
                                                    if (strN.startsWith("#EXT-X-DATERANGE") && j(strN, f0, "", map).equals("com.apple.hls.interstitial")) {
                                                        String strK7 = k(strN, e0, map);
                                                        String strJ7 = j(strN, l0, null, map);
                                                        Uri uri = strJ7 != null ? Uri.parse(strJ7) : null;
                                                        String strJ8 = j(strN, m0, null, map);
                                                        Uri uri2 = strJ8 != null ? Uri.parse(strJ8) : null;
                                                        long jO2 = jya.O(jya.R(k(strN, g0, map)));
                                                        String strJ9 = j(strN, i0, null, map);
                                                        long jO3 = strJ9 != null ? jya.O(jya.R(strJ9)) : -9223372036854775807L;
                                                        ArrayList arrayList10 = new ArrayList();
                                                        String strJ10 = j(strN, h0, null, map);
                                                        if (strJ10 != null) {
                                                            String[] strArrSplit4 = strJ10.split(",", -1);
                                                            int length = strArrSplit4.length;
                                                            int i21 = 0;
                                                            while (i21 < length) {
                                                                int i22 = i21;
                                                                String strTrim = strArrSplit4[i21].trim();
                                                                strTrim.getClass();
                                                                switch (strTrim.hashCode()) {
                                                                    case 79491:
                                                                        strArr = strArrSplit4;
                                                                        if (strTrim.equals("PRE")) {
                                                                            b = 0;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    case 2430593:
                                                                        strArr = strArrSplit4;
                                                                        if (strTrim.equals("ONCE")) {
                                                                            b = 1;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    case 2461856:
                                                                        strArr = strArrSplit4;
                                                                        if (strTrim.equals("POST")) {
                                                                            b = 2;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        strArr = strArrSplit4;
                                                                        b = -1;
                                                                        break;
                                                                }
                                                                switch (b) {
                                                                    case 0:
                                                                    case 1:
                                                                    case 2:
                                                                        arrayList10.add(strTrim);
                                                                        break;
                                                                }
                                                                i21 = i22 + 1;
                                                                strArrSplit4 = strArr;
                                                            }
                                                        }
                                                        drmInitData4 = drmInitData6;
                                                        double dH4 = h(strN, q, -1.0d);
                                                        long j28 = dH4 >= 0.0d ? (long) (dH4 * 1000000.0d) : -9223372036854775807L;
                                                        double dH5 = h(strN, j0, -1.0d);
                                                        long j29 = dH5 >= 0.0d ? (long) (dH5 * 1000000.0d) : -9223372036854775807L;
                                                        boolean zG5 = g(strN, k0);
                                                        double dH6 = h(strN, n0, Double.MIN_VALUE);
                                                        long j30 = dH6 != Double.MIN_VALUE ? (long) (dH6 * 1000000.0d) : -9223372036854775807L;
                                                        double dH7 = h(strN, o0, -1.0d);
                                                        long j31 = dH7 >= 0.0d ? (long) (dH7 * 1000000.0d) : -9223372036854775807L;
                                                        ArrayList arrayList11 = new ArrayList();
                                                        String strJ11 = j(strN, p0, null, map);
                                                        if (strJ11 != null) {
                                                            String[] strArrSplit5 = strJ11.split(",", -1);
                                                            int length2 = strArrSplit5.length;
                                                            int i23 = 0;
                                                            while (i23 < length2) {
                                                                String strTrim2 = strArrSplit5[i23].trim();
                                                                strTrim2.getClass();
                                                                ArrayList arrayList12 = arrayList10;
                                                                if (strTrim2.equals("IN") || strTrim2.equals("OUT")) {
                                                                    arrayList11.add(strTrim2);
                                                                }
                                                                i23++;
                                                                arrayList10 = arrayList12;
                                                            }
                                                        }
                                                        ArrayList arrayList13 = arrayList10;
                                                        ArrayList arrayList14 = new ArrayList();
                                                        String strJ12 = j(strN, q0, null, map);
                                                        if (strJ12 != null) {
                                                            for (String str11 : strJ12.split(",", -1)) {
                                                                String strTrim3 = str11.trim();
                                                                strTrim3.getClass();
                                                                if (strTrim3.equals("JUMP") || strTrim3.equals("SKIP")) {
                                                                    arrayList14.add(strTrim3);
                                                                }
                                                            }
                                                        }
                                                        rv.k(4, "initialCapacity");
                                                        Object[] objArrCopyOf = new Object[4];
                                                        String strSubstring = strN.substring(17);
                                                        Matcher matcher2 = s0.matcher(strSubstring);
                                                        int i24 = 0;
                                                        while (matcher2.find()) {
                                                            String strGroup2 = matcher2.group();
                                                            strGroup2.getClass();
                                                            switch (strGroup2) {
                                                                case "X-SNAP=":
                                                                case "X-PLAYOUT-LIMIT=":
                                                                case "X-ASSET-LIST=":
                                                                case "X-RESTRICT=":
                                                                case "X-RESUME-OFFSET=":
                                                                case "X-ASSET-URI=":
                                                                    matcher2 = matcher2;
                                                                    treeMap2 = treeMap2;
                                                                    break;
                                                                default:
                                                                    String strD = jl5.d(1, 0, strGroup2);
                                                                    String strConcat = strD.concat("=");
                                                                    int length3 = strConcat.length() + strSubstring.indexOf(strConcat);
                                                                    String strSubstring2 = strSubstring.substring(length3, (strSubstring.length() == length3 + 1 ? 1 : 2) + length3);
                                                                    tj4 tj4Var = strSubstring2.startsWith("\"") ? new tj4(strD, k(strSubstring, Pattern.compile(strD.concat("=\"(.+?)\"")), map), 0) : (strSubstring2.equals("0x") || strSubstring2.equals("0X")) ? new tj4(strD, k(strSubstring, Pattern.compile(strD.concat("=(0[xX][A-F0-9]+)")), map), 1) : new tj4(strD, Double.parseDouble(k(strSubstring, Pattern.compile(strD.concat("=([\\d\\.]+)\\b")), Collections.EMPTY_MAP)));
                                                                    int i25 = i24 + 1;
                                                                    int iC = yu4.c(objArrCopyOf.length, i25);
                                                                    if (iC > objArrCopyOf.length) {
                                                                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                                                                    }
                                                                    objArrCopyOf[i24] = tj4Var;
                                                                    i24 = i25;
                                                                    break;
                                                            }
                                                            treeMap2 = treeMap2;
                                                            matcher2 = matcher2;
                                                            arrayList11 = arrayList11;
                                                            arrayList14 = arrayList14;
                                                        }
                                                        ArrayList arrayList15 = arrayList14;
                                                        ArrayList arrayList16 = arrayList11;
                                                        treeMap = treeMap2;
                                                        if ((uri2 != null || uri == null) && (uri2 == null || uri != null)) {
                                                            arrayList2 = arrayList7;
                                                        } else {
                                                            arrayList2 = arrayList7;
                                                            arrayList2.add(new uj4(strK7, uri, uri2, jO2, jO3, j28, j29, arrayList13, zG5, j30, j31, arrayList16, arrayList15, ImmutableList.asImmutableList(objArrCopyOf, i24)));
                                                        }
                                                    } else {
                                                        xj4Var = xj4Var;
                                                        drmInitData4 = drmInitData6;
                                                        treeMap = treeMap2;
                                                        arrayList2 = arrayList7;
                                                        if (!strN.startsWith(SubSlotAdStatusManager.SPLIT_S)) {
                                                            String hexString2 = strK == null ? null : strJ2 != null ? strJ2 : Long.toHexString(j8);
                                                            long j32 = j8 + 1;
                                                            String strL = l(strN, map);
                                                            xj4 xj4Var9 = (xj4) map2.get(strL);
                                                            if (j12 == -1) {
                                                                xj4Var2 = xj4Var9;
                                                                j2 = 0;
                                                            } else {
                                                                if (z5 && xj4Var == null && xj4Var9 == null) {
                                                                    xj4Var9 = new xj4(0L, j9, strL, null, null);
                                                                    map2.put(strL, xj4Var9);
                                                                }
                                                                xj4Var2 = xj4Var9;
                                                                j2 = j9;
                                                            }
                                                            if (drmInitData3 != null || treeMap.isEmpty()) {
                                                                i4 = 0;
                                                            } else {
                                                                i4 = 0;
                                                                DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                                DrmInitData drmInitData8 = new DrmInitData(str2, schemeDataArr2);
                                                                if (drmInitData4 == null) {
                                                                    drmInitDataB = b(str2, schemeDataArr2);
                                                                    drmInitData3 = drmInitData8;
                                                                } else {
                                                                    drmInitData3 = drmInitData8;
                                                                }
                                                                if (xj4Var != null) {
                                                                    xj4Var3 = xj4Var;
                                                                } else {
                                                                    xj4Var3 = xj4Var2;
                                                                }
                                                                DrmInitData drmInitData9 = drmInitData3;
                                                                xj4 xj4Var10 = new xj4(strL, xj4Var3, strJ, jLongValue, i6, j10, drmInitData9, strK, hexString2, j2, j12, i9, arrayList4);
                                                                i6 = i6;
                                                                arrayList3.add(xj4Var10);
                                                                j6 = j10 + jLongValue;
                                                                arrayList4 = new ArrayList();
                                                                if (j12 != -1) {
                                                                    j2 += j12;
                                                                }
                                                                j9 = j2;
                                                                arrayList7 = arrayList2;
                                                                j8 = j32;
                                                                treeMap2 = treeMap;
                                                                drmInitData4 = drmInitDataB;
                                                                i7 = i4;
                                                                i9 = i7;
                                                                strJ = "";
                                                                j10 = j6;
                                                                drmInitData3 = drmInitData9;
                                                                xj4Var4 = xj4Var;
                                                                jLongValue = 0;
                                                                j12 = -1;
                                                                arrayList6 = arrayList;
                                                                vj4Var3 = vj4Var;
                                                            }
                                                            drmInitDataB = drmInitData4;
                                                            if (xj4Var != null) {
                                                                xj4Var3 = xj4Var;
                                                            } else {
                                                                xj4Var3 = xj4Var2;
                                                            }
                                                            DrmInitData drmInitData10 = drmInitData3;
                                                            xj4 xj4Var11 = new xj4(strL, xj4Var3, strJ, jLongValue, i6, j10, drmInitData10, strK, hexString2, j2, j12, i9, arrayList4);
                                                            i6 = i6;
                                                            arrayList3.add(xj4Var11);
                                                            j6 = j10 + jLongValue;
                                                            arrayList4 = new ArrayList();
                                                            if (j12 != -1) {
                                                                j2 += j12;
                                                            }
                                                            j9 = j2;
                                                            arrayList7 = arrayList2;
                                                            j8 = j32;
                                                            treeMap2 = treeMap;
                                                            drmInitData4 = drmInitDataB;
                                                            i7 = i4;
                                                            i9 = i7;
                                                            strJ = "";
                                                            j10 = j6;
                                                            drmInitData3 = drmInitData10;
                                                            xj4Var4 = xj4Var;
                                                            jLongValue = 0;
                                                            j12 = -1;
                                                            arrayList6 = arrayList;
                                                            vj4Var3 = vj4Var;
                                                        }
                                                        str3 = str2;
                                                    }
                                                    i2 = 0;
                                                }
                                            } else if (vj4Var == null && "PART".equals(k(strN, Q, map))) {
                                                DrmInitData drmInitDataB3 = drmInitData4;
                                                xj4 xj4Var12 = xj4Var4;
                                                String strK8 = k(strN, pattern2, map);
                                                long jI2 = i(strN, I);
                                                long jI3 = i(strN, J);
                                                String hexString3 = strK == null ? null : strJ2 != null ? strJ2 : Long.toHexString(j8);
                                                if (drmInitData3 != null || treeMap2.isEmpty()) {
                                                    drmInitData = drmInitData3;
                                                } else {
                                                    DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap2.values().toArray(new DrmInitData.SchemeData[i7]);
                                                    DrmInitData drmInitData11 = new DrmInitData(str2, schemeDataArr3);
                                                    if (drmInitDataB3 == null) {
                                                        drmInitDataB3 = b(str2, schemeDataArr3);
                                                    }
                                                    drmInitData = drmInitData11;
                                                }
                                                if (jI2 == -1 || jI3 != -1) {
                                                    long j33 = j6;
                                                    j6 = j33;
                                                    vj4Var3 = new vj4(strK8, xj4Var12, 0L, i6, j33, drmInitData, strK, hexString3, jI2 != -1 ? jI2 : 0L, jI3, false, false, true);
                                                } else {
                                                    vj4Var3 = vj4Var;
                                                }
                                                ak4Var = ak4Var;
                                                str3 = str2;
                                                xj4Var4 = xj4Var12;
                                                drmInitData3 = drmInitData;
                                                arrayList7 = arrayList7;
                                                zG = zG;
                                                strJ2 = strJ2;
                                                zj4Var = zj4Var;
                                                arrayList6 = arrayList;
                                                i7 = 0;
                                                drmInitData4 = drmInitDataB3;
                                                ek4Var = ek4Var;
                                            }
                                            treeMap = treeMap2;
                                            xj4Var = xj4Var4;
                                            i2 = i7;
                                            arrayList2 = arrayList7;
                                        }
                                        str3 = str2;
                                        strJ2 = strJ2;
                                    }
                                    zj4Var = zj4Var;
                                    arrayList6 = arrayList;
                                    vj4Var3 = vj4Var;
                                }
                                arrayList7 = arrayList2;
                                treeMap2 = treeMap;
                                i7 = i2;
                                j10 = j10;
                                j12 = j12;
                                i9 = i9;
                                xj4Var4 = xj4Var;
                                arrayList6 = arrayList;
                                vj4Var3 = vj4Var;
                                str3 = str2;
                            }
                            arrayList7 = arrayList7;
                            zG = zG;
                            strJ2 = strJ2;
                            zj4Var = zj4Var;
                        }
                    }
                }
                arrayList6 = arrayList6;
                arrayList7 = arrayList7;
            }
        }
        boolean z7 = zG;
        ArrayList arrayList17 = arrayList6;
        ArrayList arrayList18 = arrayList7;
        zj4 zj4Var2 = zj4Var;
        vj4 vj4Var5 = vj4Var3;
        int i26 = i7;
        HashMap map3 = new HashMap();
        for (int i27 = i26; i27 < arrayList5.size(); i27++) {
            wj4 wj4Var = (wj4) arrayList5.get(i27);
            long size = wj4Var.b;
            if (size == -1) {
                size = (j7 + ((long) arrayList3.size())) - (arrayList4.isEmpty() ? 1L : 0L);
            }
            int size2 = wj4Var.c;
            if (size2 == -1 && j14 != C.TIME_UNSET) {
                size2 = (arrayList4.isEmpty() ? ((xj4) l55.E(arrayList3)).m : arrayList4).size() - 1;
            }
            Uri uri3 = wj4Var.a;
            map3.put(uri3, new wj4(uri3, size, size2));
        }
        if (vj4Var5 != null) {
            arrayList4.add(vj4Var5);
        }
        return new ak4(i5, str, arrayList17, j5, z7, jO, z4, i8, j7, i10, j13, j14, z3, z6, jO != 0 ? 1 : i26, drmInitData4, arrayList3, arrayList4, zj4Var2, map3, arrayList18);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x023d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0242  */
    /* JADX WARN: Code duplicated, block: B:106:0x025e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0269  */
    /* JADX WARN: Code duplicated, block: B:110:0x026f  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:163:0x0455  */
    /* JADX WARN: Code duplicated, block: B:252:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:90:0x0203  */
    /* JADX WARN: Code duplicated, block: B:92:0x0209  */
    /* JADX WARN: Code duplicated, block: B:93:0x020f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0219  */
    /* JADX WARN: Code duplicated, block: B:99:0x0232  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r43v5 */
    /* JADX WARN: Type inference failed for: r43v7 */
    public static ek4 f(i93 i93Var, String str) throws IOException {
        ?? r43;
        int i2;
        ArrayList arrayList;
        dk4 dk4Var;
        String strE;
        ArrayList arrayList2;
        int i3;
        String str2;
        dk4 dk4Var2;
        String strE2;
        dk4 dk4Var3;
        int i4;
        int i5;
        String str3;
        String str4;
        String strV;
        String strJ;
        int i6;
        int i7;
        String strJ2;
        float f2;
        Uri uriK;
        Uri uri;
        ArrayList arrayList3;
        String[] strArrZ;
        StringBuilder sb;
        int length;
        int i8;
        String string;
        String str5;
        String str6 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            boolean zK = i93Var.K();
            Pattern pattern = N;
            ArrayList arrayList12 = arrayList8;
            boolean z4 = z2;
            Pattern pattern2 = S;
            boolean z5 = z3;
            if (!zK) {
                ArrayList arrayList13 = arrayList9;
                ArrayList arrayList14 = arrayList5;
                ArrayList arrayList15 = arrayList6;
                ArrayList arrayList16 = arrayList7;
                ArrayList arrayList17 = arrayList11;
                ArrayList arrayList18 = arrayList10;
                ArrayList arrayList19 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i9 = 0;
                HashMap map3 = map;
                while (i9 < arrayList4.size()) {
                    dk4 dk4Var4 = (dk4) arrayList4.get(i9);
                    Uri uri2 = dk4Var4.a;
                    b bVar = dk4Var4.b;
                    if (hashSet.add(uri2)) {
                        bxb.m(bVar.l == null);
                        ArrayList arrayList20 = (ArrayList) map3.get(dk4Var4.a);
                        arrayList20.getClass();
                        uj6 uj6Var = new uj6(new pk4(null, null, arrayList20));
                        mx3 mx3VarA = bVar.a();
                        mx3VarA.k = uj6Var;
                        arrayList19.add(new dk4(dk4Var4.a, new b(mx3VarA), dk4Var4.c, dk4Var4.d, dk4Var4.e, dk4Var4.f));
                    }
                    i9++;
                    map3 = map3;
                }
                int i10 = 0;
                List arrayList21 = null;
                b bVar2 = null;
                while (i10 < arrayList13.size()) {
                    ArrayList arrayList22 = arrayList13;
                    String str7 = (String) arrayList22.get(i10);
                    String strK = k(str7, T, map2);
                    String strK2 = k(str7, pattern2, map2);
                    mx3 mx3Var = new mx3();
                    int i11 = i10;
                    mx3Var.a = js1.i(strK, ":", strK2);
                    mx3Var.b = strK2;
                    mx3Var.l = rk6.p(MimeTypes.APPLICATION_M3U8);
                    boolean zG = g(str7, X);
                    if (g(str7, Y)) {
                        r43 = zG;
                        r43 = (zG ? 1 : 0) | 2;
                    }
                    r43 = zG;
                    mx3Var.e = g(str7, W) ? r43 | 4 : r43;
                    ArrayList arrayList23 = arrayList19;
                    String strJ3 = j(str7, U, null, map2);
                    if (TextUtils.isEmpty(strJ3)) {
                        arrayList13 = arrayList22;
                        i2 = 0;
                    } else {
                        int i12 = jya.a;
                        String[] strArrSplit = strJ3.split(",", -1);
                        i2 = jya.k(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
                        arrayList13 = arrayList22;
                        if (jya.k(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
                            i2 |= 4096;
                        }
                        if (jya.k(strArrSplit, "public.accessibility.describes-music-and-sound")) {
                            i2 |= 1024;
                        }
                        if (jya.k(strArrSplit, "public.easy-to-read")) {
                            i2 |= 8192;
                        }
                    }
                    mx3Var.f = i2;
                    mx3Var.d = j(str7, R, null, map2);
                    String strJ4 = j(str7, pattern, null, map2);
                    Uri uriK2 = strJ4 == null ? null : e94.K(str6, strJ4);
                    uj6 uj6Var2 = new uj6(new pk4(strK, strK2, Collections.EMPTY_LIST));
                    switch (k(str7, P, map2)) {
                        case "SUBTITLES":
                            int i13 = 0;
                            while (true) {
                                if (i13 >= arrayList4.size()) {
                                    dk4Var = null;
                                    break;
                                }
                                dk4Var = (dk4) arrayList4.get(i13);
                                if (strK.equals(dk4Var.e)) {
                                    break;
                                }
                                i13++;
                            }
                            if (dk4Var != null) {
                                String strV2 = jya.v(dk4Var.b.k, 3);
                                mx3Var.j = strV2;
                                strE = rk6.e(strV2);
                            } else {
                                strE = null;
                            }
                            if (strE == null) {
                                strE = MimeTypes.TEXT_VTT;
                            }
                            mx3Var.m = rk6.p(strE);
                            mx3Var.k = uj6Var2;
                            if (uriK2 == null) {
                                arrayList = arrayList16;
                                te6.J0("EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            } else {
                                ck4 ck4Var = new ck4(uriK2, new b(mx3Var), strK2);
                                arrayList = arrayList16;
                                arrayList.add(ck4Var);
                                break;
                            }
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList2 = arrayList15;
                            String strK3 = k(str7, V, map2);
                            if (strK3.startsWith("CC")) {
                                i3 = Integer.parseInt(strK3.substring(2));
                                str2 = MimeTypes.APPLICATION_CEA608;
                            } else {
                                i3 = Integer.parseInt(strK3.substring(7));
                                str2 = MimeTypes.APPLICATION_CEA708;
                            }
                            if (arrayList21 == null) {
                                arrayList21 = new ArrayList();
                            }
                            mx3Var.m = rk6.p(str2);
                            mx3Var.H = i3;
                            arrayList21.add(new b(mx3Var));
                            arrayList15 = arrayList2;
                            arrayList = arrayList16;
                            break;
                        case "AUDIO":
                            int i14 = 0;
                            while (true) {
                                if (i14 >= arrayList4.size()) {
                                    dk4Var2 = null;
                                    break;
                                }
                                dk4Var2 = (dk4) arrayList4.get(i14);
                                int i15 = i14;
                                if (strK.equals(dk4Var2.d)) {
                                    break;
                                }
                                i14 = i15 + 1;
                            }
                            if (dk4Var2 != null) {
                                String strV3 = jya.v(dk4Var2.b.k, 1);
                                mx3Var.j = strV3;
                                strE2 = rk6.e(strV3);
                            } else {
                                strE2 = null;
                            }
                            dk4 dk4Var5 = dk4Var2;
                            String strJ5 = j(str7, f2865i, null, map2);
                            if (strJ5 != null) {
                                int i16 = jya.a;
                                mx3Var.C = Integer.parseInt(strJ5.split("/", 2)[0]);
                                if (MimeTypes.AUDIO_E_AC3.equals(strE2) && strJ5.endsWith("/JOC")) {
                                    mx3Var.j = "ec+3";
                                    strE2 = MimeTypes.AUDIO_E_AC3_JOC;
                                }
                            }
                            mx3Var.m = rk6.p(strE2);
                            if (uriK2 != null) {
                                mx3Var.k = uj6Var2;
                                arrayList15.add(new ck4(uriK2, new b(mx3Var), strK2));
                            } else {
                                arrayList2 = arrayList15;
                                if (dk4Var5 != null) {
                                    arrayList15 = arrayList2;
                                    bVar2 = new b(mx3Var);
                                } else {
                                    arrayList15 = arrayList2;
                                }
                            }
                            arrayList = arrayList16;
                            break;
                        case "VIDEO":
                            int i17 = 0;
                            while (true) {
                                if (i17 >= arrayList4.size()) {
                                    dk4Var3 = null;
                                    break;
                                }
                                dk4Var3 = (dk4) arrayList4.get(i17);
                                if (strK.equals(dk4Var3.c)) {
                                    break;
                                }
                                i17++;
                            }
                            if (dk4Var3 != null) {
                                b bVar3 = dk4Var3.b;
                                String strV4 = jya.v(bVar3.k, 2);
                                mx3Var.j = strV4;
                                mx3Var.m = rk6.p(rk6.e(strV4));
                                mx3Var.t = bVar3.u;
                                mx3Var.u = bVar3.v;
                                mx3Var.v = bVar3.w;
                            }
                            if (uriK2 != null) {
                                mx3Var.k = uj6Var2;
                                arrayList14.add(new ck4(uriK2, new b(mx3Var), strK2));
                            }
                            arrayList = arrayList16;
                            break;
                        default:
                            arrayList = arrayList16;
                            break;
                    }
                    arrayList19 = arrayList23;
                    arrayList16 = arrayList;
                    i10 = i11 + 1;
                    str6 = str;
                }
                ArrayList arrayList24 = arrayList19;
                ArrayList arrayList25 = arrayList16;
                if (z4) {
                    arrayList21 = Collections.EMPTY_LIST;
                }
                return new ek4(str, arrayList17, arrayList24, arrayList14, arrayList15, arrayList25, arrayList12, bVar2, arrayList21, z5, map2, arrayList18);
            }
            String strN = i93Var.N();
            if (strN.startsWith("#EXT")) {
                arrayList11.add(strN);
            }
            boolean zStartsWith = strN.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList26 = arrayList11;
            if (strN.startsWith("#EXT-X-DEFINE")) {
                map2.put(k(strN, pattern2, map2), k(strN, c0, map2));
            } else {
                if (strN.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList9 = arrayList9;
                    arrayList5 = arrayList5;
                    arrayList6 = arrayList6;
                    arrayList7 = arrayList7;
                    arrayList10 = arrayList10;
                    z2 = z4;
                    z3 = true;
                } else if (strN.startsWith("#EXT-X-MEDIA")) {
                    arrayList9.add(strN);
                } else if (strN.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData schemeDataC = c(strN, map2, j(strN, L, "identity", map2));
                    if (schemeDataC != null) {
                        String strK4 = k(strN, K, map2);
                        arrayList10.add(new DrmInitData(("SAMPLE-AES-CENC".equals(strK4) || "SAMPLE-AES-CTR".equals(strK4)) ? C.CENC_TYPE_cenc : C.CENC_TYPE_cbcs, schemeDataC));
                    }
                } else {
                    if (strN.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                        boolean zContains = z4 | strN.contains("CLOSED-CAPTIONS=NONE");
                        int i18 = zStartsWith ? 16384 : 0;
                        z4 = zContains;
                        int i19 = Integer.parseInt(k(strN, f2864h, Collections.EMPTY_MAP));
                        Matcher matcher = c.matcher(strN);
                        if (matcher.find()) {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            i4 = Integer.parseInt(strGroup);
                        } else {
                            i4 = -1;
                        }
                        String strJ6 = j(strN, j, null, map2);
                        String strJ7 = j(strN, k, null, map2);
                        String strJ8 = j(strN, l, null, map2);
                        if (strJ8 != null) {
                            int i20 = jya.a;
                            String[] strArrSplit2 = strJ8.split(",", 2)[0].split("/", -1);
                            str3 = strArrSplit2[0];
                            if (strArrSplit2.length > 1) {
                                str4 = strArrSplit2[1];
                                arrayList9 = arrayList9;
                                i5 = 2;
                            } else {
                                i5 = 2;
                            }
                            strV = jya.v(strJ7, i5);
                            if (rk6.l(strV, str3) && (str3 == null || (strJ6 != null && str4 != null && ((!strJ6.equals("PQ") || str4.equals("db1p")) && ((!strJ6.equals("SDR") || str4.equals("db2g")) && (!strJ6.equals("HLG") || str4.startsWith("db4"))))))) {
                                if (str3 == null) {
                                    str3 = strV;
                                }
                                strArrZ = jya.Z(strJ7);
                                if (strArrZ.length == 0) {
                                    string = null;
                                } else {
                                    sb = new StringBuilder();
                                    length = strArrZ.length;
                                    i8 = 0;
                                    while (i8 < length) {
                                        str5 = strArrZ[i8];
                                        String[] strArr = strArrZ;
                                        int i21 = length;
                                        if (2 == rk6.i(rk6.e(str5))) {
                                            if (sb.length() > 0) {
                                                sb.append(",");
                                            }
                                            sb.append(str5);
                                        }
                                        i8++;
                                        length = i21;
                                        strArrZ = strArr;
                                    }
                                    if (sb.length() > 0) {
                                        string = sb.toString();
                                    } else {
                                        string = null;
                                    }
                                }
                                if (string != null) {
                                    strJ7 = js1.i(str3, ",", string);
                                } else {
                                    strJ7 = str3;
                                }
                            }
                            strJ = j(strN, m, null, map2);
                            if (strJ != null) {
                                String[] strArrSplit3 = strJ.split("x", -1);
                                i7 = Integer.parseInt(strArrSplit3[0]);
                                i6 = Integer.parseInt(strArrSplit3[1]);
                                if (i7 > 0 || i6 <= 0) {
                                    i6 = -1;
                                    i7 = -1;
                                }
                            } else {
                                i6 = -1;
                                i7 = -1;
                            }
                            strJ2 = j(strN, n, null, map2);
                            if (strJ2 != null) {
                                f2 = Float.parseFloat(strJ2);
                            } else {
                                f2 = -1.0f;
                            }
                            String strJ9 = j(strN, d, null, map2);
                            String strJ10 = j(strN, e, null, map2);
                            String strJ11 = j(strN, f, null, map2);
                            String strJ12 = j(strN, g, null, map2);
                            if (zStartsWith) {
                                uriK = e94.K(str6, k(strN, pattern, map2));
                            } else {
                                if (i93Var.K()) {
                                    throw ParserException.createForMalformedManifest("#EXT-X-STREAM-INF must be followed by another line", null);
                                }
                                uriK = e94.K(str6, l(i93Var.N(), map2));
                            }
                            uri = uriK;
                            mx3 mx3Var2 = new mx3();
                            mx3Var2.a = Integer.toString(arrayList4.size());
                            mx3Var2.l = rk6.p(MimeTypes.APPLICATION_M3U8);
                            mx3Var2.j = strJ7;
                            mx3Var2.f3678h = i4;
                            mx3Var2.f3679i = i19;
                            mx3Var2.t = i7;
                            mx3Var2.u = i6;
                            mx3Var2.v = f2;
                            mx3Var2.f = i18;
                            arrayList4.add(new dk4(uri, new b(mx3Var2), strJ9, strJ10, strJ11, strJ12));
                            arrayList3 = (ArrayList) map.get(uri);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                map.put(uri, arrayList3);
                            }
                            arrayList3.add(new ok4(strJ9, i4, i19, strJ10, strJ11, strJ12));
                        } else {
                            i5 = 2;
                            str3 = null;
                        }
                        str4 = null;
                        strV = jya.v(strJ7, i5);
                        if (rk6.l(strV, str3)) {
                            if (str3 == null) {
                                str3 = strV;
                            }
                            strArrZ = jya.Z(strJ7);
                            if (strArrZ.length == 0) {
                                string = null;
                            } else {
                                sb = new StringBuilder();
                                length = strArrZ.length;
                                i8 = 0;
                                while (i8 < length) {
                                    str5 = strArrZ[i8];
                                    String[] strArr2 = strArrZ;
                                    int i22 = length;
                                    if (2 == rk6.i(rk6.e(str5))) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        sb.append(str5);
                                    }
                                    i8++;
                                    length = i22;
                                    strArrZ = strArr2;
                                }
                                if (sb.length() > 0) {
                                    string = sb.toString();
                                } else {
                                    string = null;
                                }
                            }
                            if (string != null) {
                                strJ7 = js1.i(str3, ",", string);
                            } else {
                                strJ7 = str3;
                            }
                        }
                        strJ = j(strN, m, null, map2);
                        if (strJ != null) {
                            String[] strArrSplit4 = strJ.split("x", -1);
                            i7 = Integer.parseInt(strArrSplit4[0]);
                            i6 = Integer.parseInt(strArrSplit4[1]);
                            if (i7 > 0) {
                                i6 = -1;
                                i7 = -1;
                            } else {
                                i6 = -1;
                                i7 = -1;
                            }
                        } else {
                            i6 = -1;
                            i7 = -1;
                        }
                        strJ2 = j(strN, n, null, map2);
                        if (strJ2 != null) {
                            f2 = Float.parseFloat(strJ2);
                        } else {
                            f2 = -1.0f;
                        }
                        String strJ13 = j(strN, d, null, map2);
                        String strJ14 = j(strN, e, null, map2);
                        String strJ15 = j(strN, f, null, map2);
                        String strJ16 = j(strN, g, null, map2);
                        if (zStartsWith) {
                            uriK = e94.K(str6, k(strN, pattern, map2));
                        } else {
                            if (i93Var.K()) {
                                throw ParserException.createForMalformedManifest("#EXT-X-STREAM-INF must be followed by another line", null);
                            }
                            uriK = e94.K(str6, l(i93Var.N(), map2));
                        }
                        uri = uriK;
                        mx3 mx3Var3 = new mx3();
                        mx3Var3.a = Integer.toString(arrayList4.size());
                        mx3Var3.l = rk6.p(MimeTypes.APPLICATION_M3U8);
                        mx3Var3.j = strJ7;
                        mx3Var3.f3678h = i4;
                        mx3Var3.f3679i = i19;
                        mx3Var3.t = i7;
                        mx3Var3.u = i6;
                        mx3Var3.v = f2;
                        mx3Var3.f = i18;
                        arrayList4.add(new dk4(uri, new b(mx3Var3), strJ13, strJ14, strJ15, strJ16));
                        arrayList3 = (ArrayList) map.get(uri);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            map.put(uri, arrayList3);
                        }
                        arrayList3.add(new ok4(strJ13, i4, i19, strJ14, strJ15, strJ16));
                    }
                    z2 = z4;
                    z3 = z5;
                }
                arrayList8 = arrayList12;
                arrayList11 = arrayList26;
                arrayList10 = arrayList10;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayList9 = arrayList9;
            }
            arrayList9 = arrayList9;
            z2 = z4;
            z3 = z5;
            arrayList8 = arrayList12;
            arrayList11 = arrayList26;
            arrayList10 = arrayList10;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
            arrayList5 = arrayList5;
            arrayList9 = arrayList9;
        }
    }

    public static boolean g(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double h(String str, Pattern pattern, double d2) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d2;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static long i(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String j(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : l(str2, map);
    }

    public static String k(String str, Pattern pattern, Map map) throws ParserException {
        String strJ = j(str, pattern, null, map);
        if (strJ != null) {
            return strJ;
        }
        throw ParserException.createForMalformedManifest("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String l(String str, Map map) {
        Matcher matcher = r0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x003f A[Catch: all -> 0x0098, TryCatch #2 {all -> 0x0098, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:45:0x009b, B:47:0x00a3, B:49:0x00ab, B:51:0x00b3, B:53:0x00bb, B:55:0x00c3, B:57:0x00cb, B:59:0x00d3, B:62:0x00dc, B:63:0x00e0, B:71:0x0106, B:72:0x010c, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:84:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[Catch: all -> 0x0098, LOOP:2: B:17:0x003c->B:22:0x0048, LOOP_END, TryCatch #2 {all -> 0x0098, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:45:0x009b, B:47:0x00a3, B:49:0x00ab, B:51:0x00b3, B:53:0x00bb, B:55:0x00c3, B:57:0x00cb, B:59:0x00d3, B:62:0x00dc, B:63:0x00e0, B:71:0x0106, B:72:0x010c, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:84:0x000f }] */
    @Override // defpackage.kl7
    public final Object e(Uri uri, d22 d22Var) throws ParserException {
        int i2;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(d22Var));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            int i3 = bufferedReader.read();
            boolean zM = false;
            if (i3 == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    i3 = bufferedReader.read();
                    while (i3 != -1) {
                        i3 = bufferedReader.read();
                    }
                    i2 = 0;
                    while (true) {
                        if (i2 < 7) {
                            while (i3 != -1) {
                                i3 = bufferedReader.read();
                            }
                            zM = jya.M(i3);
                            break;
                        }
                        if (i3 != "#EXTM3U".charAt(i2)) {
                            break;
                            break;
                        }
                        i3 = bufferedReader.read();
                        i2++;
                    }
                }
            } else {
                while (i3 != -1 && Character.isWhitespace(i3)) {
                    i3 = bufferedReader.read();
                }
                i2 = 0;
                while (true) {
                    if (i2 < 7) {
                        while (i3 != -1 && Character.isWhitespace(i3) && !jya.M(i3)) {
                            i3 = bufferedReader.read();
                        }
                        zM = jya.M(i3);
                        break;
                    }
                    if (i3 != "#EXTM3U".charAt(i2)) {
                        break;
                    }
                    i3 = bufferedReader.read();
                    i2++;
                }
            }
            if (!zM) {
                throw ParserException.createForMalformedManifest("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    int i4 = jya.a;
                    try {
                        bufferedReader.close();
                    } catch (IOException unused) {
                    }
                    throw ParserException.createForMalformedManifest("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        ek4 ek4VarF = f(new i93(arrayDeque, bufferedReader), uri.toString());
                        int i5 = jya.a;
                        try {
                            bufferedReader.close();
                        } catch (IOException unused2) {
                        }
                        return ek4VarF;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    ak4 ak4VarD = d(this.a, this.b, new i93(arrayDeque, bufferedReader), uri.toString());
                    int i6 = jya.a;
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                    return ak4VarD;
                }
            }
        } catch (Throwable th) {
            int i7 = jya.a;
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }
}
