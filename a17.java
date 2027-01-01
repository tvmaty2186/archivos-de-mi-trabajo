package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.explorestack.protobuf.openrtb.LossReason;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a17 implements sb6 {
    public static a17 f;
    public boolean a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public a17(Context context, int i2) {
        String strE0;
        int[] iArr;
        TelephonyManager telephonyManager;
        int i3 = 21;
        switch (i2) {
            case 2:
                this.c = context == null ? null : context.getApplicationContext();
                int i4 = iya.a;
                if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                    strE0 = ofa.e0(Locale.getDefault().getCountry());
                } else {
                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                    if (TextUtils.isEmpty(networkCountryIso)) {
                        strE0 = ofa.e0(Locale.getDefault().getCountry());
                    } else {
                        strE0 = ofa.e0(networkCountryIso);
                    }
                }
                ImmutableList immutableList = n62.n;
                strE0.getClass();
                switch (strE0.hashCode()) {
                    case 2083:
                        i3 = !strE0.equals("AD") ? -1 : 0;
                        break;
                    case 2084:
                        i3 = !strE0.equals("AE") ? -1 : 1;
                        break;
                    case 2085:
                        i3 = !strE0.equals("AF") ? -1 : 2;
                        break;
                    case 2086:
                        i3 = !strE0.equals("AG") ? -1 : 3;
                        break;
                    case 2088:
                        i3 = !strE0.equals("AI") ? -1 : 4;
                        break;
                    case 2091:
                        i3 = !strE0.equals("AL") ? -1 : 5;
                        break;
                    case 2092:
                        i3 = !strE0.equals("AM") ? -1 : 6;
                        break;
                    case 2094:
                        i3 = !strE0.equals("AO") ? -1 : 7;
                        break;
                    case 2096:
                        i3 = !strE0.equals("AQ") ? -1 : 8;
                        break;
                    case 2097:
                        i3 = !strE0.equals("AR") ? -1 : 9;
                        break;
                    case 2098:
                        i3 = !strE0.equals("AS") ? -1 : 10;
                        break;
                    case 2099:
                        i3 = !strE0.equals("AT") ? -1 : 11;
                        break;
                    case 2100:
                        i3 = !strE0.equals("AU") ? -1 : 12;
                        break;
                    case ERROR_REASON_ANALYTICS_MONITOR_BAD_CONTENT_VALUE:
                        i3 = !strE0.equals("AW") ? -1 : 13;
                        break;
                    case 2103:
                        i3 = !strE0.equals("AX") ? -1 : 14;
                        break;
                    case 2105:
                        i3 = !strE0.equals("AZ") ? -1 : 15;
                        break;
                    case 2111:
                        i3 = !strE0.equals("BA") ? -1 : 16;
                        break;
                    case 2112:
                        i3 = !strE0.equals("BB") ? -1 : 17;
                        break;
                    case 2114:
                        i3 = !strE0.equals("BD") ? -1 : 18;
                        break;
                    case 2115:
                        i3 = !strE0.equals("BE") ? -1 : 19;
                        break;
                    case 2116:
                        i3 = !strE0.equals("BF") ? -1 : 20;
                        break;
                    case 2117:
                        if (!strE0.equals("BG")) {
                            i3 = -1;
                        }
                        break;
                    case 2118:
                        i3 = !strE0.equals("BH") ? -1 : 22;
                        break;
                    case 2119:
                        i3 = !strE0.equals("BI") ? -1 : 23;
                        break;
                    case 2120:
                        i3 = !strE0.equals("BJ") ? -1 : 24;
                        break;
                    case 2122:
                        i3 = !strE0.equals("BL") ? -1 : 25;
                        break;
                    case 2123:
                        i3 = !strE0.equals("BM") ? -1 : 26;
                        break;
                    case 2124:
                        i3 = !strE0.equals("BN") ? -1 : 27;
                        break;
                    case 2125:
                        i3 = !strE0.equals("BO") ? -1 : 28;
                        break;
                    case 2127:
                        i3 = !strE0.equals("BQ") ? -1 : 29;
                        break;
                    case 2129:
                        i3 = !strE0.equals("BS") ? -1 : 30;
                        break;
                    case 2130:
                        i3 = !strE0.equals("BT") ? -1 : 31;
                        break;
                    case 2133:
                        i3 = !strE0.equals("BW") ? -1 : 32;
                        break;
                    case 2135:
                        i3 = !strE0.equals("BY") ? -1 : 33;
                        break;
                    case 2136:
                        i3 = !strE0.equals("BZ") ? -1 : 34;
                        break;
                    case 2142:
                        i3 = !strE0.equals("CA") ? -1 : 35;
                        break;
                    case 2145:
                        i3 = !strE0.equals("CD") ? -1 : 36;
                        break;
                    case 2147:
                        i3 = !strE0.equals("CF") ? -1 : 37;
                        break;
                    case 2148:
                        i3 = !strE0.equals("CG") ? -1 : 38;
                        break;
                    case 2149:
                        i3 = !strE0.equals("CH") ? -1 : 39;
                        break;
                    case 2150:
                        i3 = !strE0.equals("CI") ? -1 : 40;
                        break;
                    case 2152:
                        i3 = !strE0.equals("CK") ? -1 : 41;
                        break;
                    case 2153:
                        i3 = !strE0.equals("CL") ? -1 : 42;
                        break;
                    case 2154:
                        i3 = !strE0.equals("CM") ? -1 : 43;
                        break;
                    case 2155:
                        i3 = !strE0.equals("CN") ? -1 : 44;
                        break;
                    case 2156:
                        i3 = !strE0.equals("CO") ? -1 : 45;
                        break;
                    case 2159:
                        i3 = !strE0.equals("CR") ? -1 : 46;
                        break;
                    case 2162:
                        i3 = !strE0.equals("CU") ? -1 : 47;
                        break;
                    case 2163:
                        i3 = !strE0.equals("CV") ? -1 : 48;
                        break;
                    case 2164:
                        i3 = !strE0.equals("CW") ? -1 : 49;
                        break;
                    case 2165:
                        i3 = !strE0.equals("CX") ? -1 : 50;
                        break;
                    case 2166:
                        i3 = !strE0.equals("CY") ? -1 : 51;
                        break;
                    case 2167:
                        i3 = !strE0.equals("CZ") ? -1 : 52;
                        break;
                    case 2177:
                        i3 = !strE0.equals("DE") ? -1 : 53;
                        break;
                    case 2182:
                        i3 = !strE0.equals("DJ") ? -1 : 54;
                        break;
                    case 2183:
                        i3 = !strE0.equals("DK") ? -1 : 55;
                        break;
                    case 2185:
                        i3 = !strE0.equals("DM") ? -1 : 56;
                        break;
                    case 2187:
                        i3 = !strE0.equals("DO") ? -1 : 57;
                        break;
                    case 2198:
                        i3 = !strE0.equals("DZ") ? -1 : 58;
                        break;
                    case 2206:
                        i3 = !strE0.equals("EC") ? -1 : 59;
                        break;
                    case 2208:
                        i3 = !strE0.equals("EE") ? -1 : 60;
                        break;
                    case 2210:
                        i3 = !strE0.equals("EG") ? -1 : 61;
                        break;
                    case 2221:
                        i3 = !strE0.equals("ER") ? -1 : 62;
                        break;
                    case 2222:
                        i3 = !strE0.equals("ES") ? -1 : 63;
                        break;
                    case 2223:
                        i3 = !strE0.equals("ET") ? -1 : 64;
                        break;
                    case 2243:
                        i3 = !strE0.equals("FI") ? -1 : 65;
                        break;
                    case 2244:
                        i3 = !strE0.equals("FJ") ? -1 : 66;
                        break;
                    case 2245:
                        i3 = !strE0.equals("FK") ? -1 : 67;
                        break;
                    case 2247:
                        i3 = !strE0.equals("FM") ? -1 : 68;
                        break;
                    case 2249:
                        i3 = !strE0.equals("FO") ? -1 : 69;
                        break;
                    case 2252:
                        i3 = !strE0.equals("FR") ? -1 : 70;
                        break;
                    case 2266:
                        i3 = !strE0.equals("GA") ? -1 : 71;
                        break;
                    case 2267:
                        i3 = !strE0.equals("GB") ? -1 : 72;
                        break;
                    case 2269:
                        i3 = !strE0.equals("GD") ? -1 : 73;
                        break;
                    case 2270:
                        i3 = !strE0.equals("GE") ? -1 : 74;
                        break;
                    case 2271:
                        i3 = !strE0.equals("GF") ? -1 : 75;
                        break;
                    case 2272:
                        i3 = !strE0.equals("GG") ? -1 : 76;
                        break;
                    case 2273:
                        i3 = !strE0.equals("GH") ? -1 : 77;
                        break;
                    case 2274:
                        i3 = !strE0.equals("GI") ? -1 : 78;
                        break;
                    case 2277:
                        i3 = !strE0.equals("GL") ? -1 : 79;
                        break;
                    case 2278:
                        i3 = !strE0.equals("GM") ? -1 : 80;
                        break;
                    case 2279:
                        i3 = !strE0.equals("GN") ? -1 : 81;
                        break;
                    case 2281:
                        i3 = !strE0.equals("GP") ? -1 : 82;
                        break;
                    case 2282:
                        i3 = !strE0.equals("GQ") ? -1 : 83;
                        break;
                    case 2283:
                        i3 = !strE0.equals("GR") ? -1 : 84;
                        break;
                    case 2285:
                        i3 = !strE0.equals("GT") ? -1 : 85;
                        break;
                    case 2286:
                        i3 = !strE0.equals("GU") ? -1 : 86;
                        break;
                    case 2288:
                        i3 = !strE0.equals("GW") ? -1 : 87;
                        break;
                    case 2290:
                        i3 = !strE0.equals("GY") ? -1 : 88;
                        break;
                    case 2307:
                        i3 = !strE0.equals("HK") ? -1 : 89;
                        break;
                    case 2314:
                        i3 = !strE0.equals("HR") ? -1 : 90;
                        break;
                    case 2316:
                        i3 = !strE0.equals("HT") ? -1 : 91;
                        break;
                    case 2317:
                        i3 = !strE0.equals("HU") ? -1 : 92;
                        break;
                    case 2331:
                        i3 = !strE0.equals("ID") ? -1 : 93;
                        break;
                    case 2332:
                        i3 = !strE0.equals("IE") ? -1 : 94;
                        break;
                    case 2339:
                        i3 = !strE0.equals("IL") ? -1 : 95;
                        break;
                    case 2340:
                        i3 = !strE0.equals("IM") ? -1 : 96;
                        break;
                    case 2341:
                        i3 = !strE0.equals("IN") ? -1 : 97;
                        break;
                    case 2342:
                        i3 = !strE0.equals("IO") ? -1 : 98;
                        break;
                    case 2344:
                        i3 = !strE0.equals("IQ") ? -1 : 99;
                        break;
                    case 2345:
                        i3 = !strE0.equals("IR") ? -1 : 100;
                        break;
                    case 2346:
                        i3 = !strE0.equals("IS") ? -1 : 101;
                        break;
                    case 2347:
                        i3 = !strE0.equals("IT") ? -1 : 102;
                        break;
                    case 2363:
                        i3 = !strE0.equals("JE") ? -1 : 103;
                        break;
                    case 2371:
                        i3 = !strE0.equals("JM") ? -1 : 104;
                        break;
                    case 2373:
                        i3 = !strE0.equals("JO") ? -1 : 105;
                        break;
                    case 2374:
                        i3 = !strE0.equals("JP") ? -1 : 106;
                        break;
                    case 2394:
                        i3 = !strE0.equals("KE") ? -1 : 107;
                        break;
                    case 2396:
                        i3 = !strE0.equals("KG") ? -1 : 108;
                        break;
                    case 2397:
                        i3 = !strE0.equals("KH") ? -1 : 109;
                        break;
                    case 2398:
                        i3 = !strE0.equals("KI") ? -1 : 110;
                        break;
                    case 2402:
                        i3 = !strE0.equals("KM") ? -1 : 111;
                        break;
                    case 2403:
                        i3 = !strE0.equals("KN") ? -1 : 112;
                        break;
                    case 2405:
                        i3 = !strE0.equals("KP") ? -1 : 113;
                        break;
                    case 2407:
                        i3 = !strE0.equals("KR") ? -1 : 114;
                        break;
                    case 2412:
                        i3 = !strE0.equals("KW") ? -1 : 115;
                        break;
                    case 2414:
                        i3 = !strE0.equals("KY") ? -1 : Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE;
                        break;
                    case 2415:
                        i3 = !strE0.equals("KZ") ? -1 : Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
                        break;
                    case 2421:
                        i3 = !strE0.equals("LA") ? -1 : Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE;
                        break;
                    case 2422:
                        i3 = !strE0.equals("LB") ? -1 : Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
                        break;
                    case 2423:
                        i3 = !strE0.equals("LC") ? -1 : 120;
                        break;
                    case 2429:
                        i3 = !strE0.equals("LI") ? -1 : Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
                        break;
                    case 2431:
                        i3 = !strE0.equals("LK") ? -1 : Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE;
                        break;
                    case 2438:
                        i3 = !strE0.equals("LR") ? -1 : Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                        break;
                    case 2439:
                        i3 = !strE0.equals("LS") ? -1 : Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE;
                        break;
                    case 2440:
                        i3 = !strE0.equals("LT") ? -1 : Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                        break;
                    case 2441:
                        i3 = !strE0.equals("LU") ? -1 : 126;
                        break;
                    case 2442:
                        i3 = !strE0.equals("LV") ? -1 : 127;
                        break;
                    case 2445:
                        i3 = !strE0.equals("LY") ? -1 : 128;
                        break;
                    case 2452:
                        i3 = !strE0.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_MA) ? -1 : 129;
                        break;
                    case 2454:
                        i3 = !strE0.equals("MC") ? -1 : 130;
                        break;
                    case 2455:
                        i3 = !strE0.equals("MD") ? -1 : Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE;
                        break;
                    case 2456:
                        i3 = !strE0.equals("ME") ? -1 : Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE;
                        break;
                    case 2457:
                        i3 = !strE0.equals("MF") ? -1 : Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE;
                        break;
                    case 2458:
                        i3 = !strE0.equals("MG") ? -1 : 134;
                        break;
                    case 2459:
                        i3 = !strE0.equals("MH") ? -1 : 135;
                        break;
                    case 2462:
                        i3 = !strE0.equals("MK") ? -1 : 136;
                        break;
                    case 2463:
                        i3 = !strE0.equals("ML") ? -1 : Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE;
                        break;
                    case 2464:
                        i3 = !strE0.equals("MM") ? -1 : 138;
                        break;
                    case 2465:
                        i3 = !strE0.equals("MN") ? -1 : 139;
                        break;
                    case 2466:
                        i3 = !strE0.equals("MO") ? -1 : 140;
                        break;
                    case 2467:
                        i3 = !strE0.equals("MP") ? -1 : 141;
                        break;
                    case 2468:
                        i3 = !strE0.equals("MQ") ? -1 : 142;
                        break;
                    case 2469:
                        i3 = !strE0.equals("MR") ? -1 : 143;
                        break;
                    case 2470:
                        i3 = !strE0.equals("MS") ? -1 : 144;
                        break;
                    case 2471:
                        i3 = !strE0.equals("MT") ? -1 : 145;
                        break;
                    case 2472:
                        i3 = !strE0.equals("MU") ? -1 : 146;
                        break;
                    case 2473:
                        i3 = !strE0.equals("MV") ? -1 : 147;
                        break;
                    case 2474:
                        i3 = !strE0.equals("MW") ? -1 : 148;
                        break;
                    case 2475:
                        i3 = !strE0.equals("MX") ? -1 : 149;
                        break;
                    case 2476:
                        i3 = !strE0.equals("MY") ? -1 : 150;
                        break;
                    case 2477:
                        i3 = !strE0.equals("MZ") ? -1 : 151;
                        break;
                    case 2483:
                        i3 = !strE0.equals("NA") ? -1 : 152;
                        break;
                    case 2485:
                        i3 = !strE0.equals("NC") ? -1 : AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA;
                        break;
                    case 2487:
                        i3 = !strE0.equals("NE") ? -1 : 154;
                        break;
                    case 2489:
                        i3 = !strE0.equals("NG") ? -1 : 155;
                        break;
                    case 2491:
                        i3 = !strE0.equals("NI") ? -1 : 156;
                        break;
                    case 2494:
                        i3 = !strE0.equals("NL") ? -1 : 157;
                        break;
                    case 2497:
                        i3 = !strE0.equals("NO") ? -1 : 158;
                        break;
                    case 2498:
                        i3 = !strE0.equals("NP") ? -1 : 159;
                        break;
                    case 2500:
                        i3 = !strE0.equals("NR") ? -1 : 160;
                        break;
                    case 2503:
                        i3 = !strE0.equals("NU") ? -1 : 161;
                        break;
                    case 2508:
                        i3 = !strE0.equals("NZ") ? -1 : 162;
                        break;
                    case 2526:
                        i3 = !strE0.equals("OM") ? -1 : 163;
                        break;
                    case 2545:
                        i3 = !strE0.equals("PA") ? -1 : 164;
                        break;
                    case 2549:
                        i3 = !strE0.equals("PE") ? -1 : 165;
                        break;
                    case 2550:
                        i3 = !strE0.equals("PF") ? -1 : 166;
                        break;
                    case 2551:
                        i3 = !strE0.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_PG) ? -1 : 167;
                        break;
                    case 2552:
                        i3 = !strE0.equals("PH") ? -1 : 168;
                        break;
                    case 2555:
                        i3 = !strE0.equals("PK") ? -1 : 169;
                        break;
                    case 2556:
                        i3 = !strE0.equals("PL") ? -1 : 170;
                        break;
                    case 2557:
                        i3 = !strE0.equals("PM") ? -1 : 171;
                        break;
                    case 2562:
                        i3 = !strE0.equals("PR") ? -1 : 172;
                        break;
                    case 2563:
                        i3 = !strE0.equals("PS") ? -1 : TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173;
                        break;
                    case 2564:
                        i3 = !strE0.equals("PT") ? -1 : 174;
                        break;
                    case 2567:
                        i3 = !strE0.equals("PW") ? -1 : 175;
                        break;
                    case 2576:
                        i3 = !strE0.equals("QA") ? -1 : 176;
                        break;
                    case 2611:
                        i3 = !strE0.equals("RE") ? -1 : 177;
                        break;
                    case 2621:
                        i3 = !strE0.equals("RO") ? -1 : 178;
                        break;
                    case 2625:
                        i3 = !strE0.equals("RS") ? -1 : 179;
                        break;
                    case 2627:
                        i3 = !strE0.equals("RU") ? -1 : 180;
                        break;
                    case 2629:
                        i3 = !strE0.equals("RW") ? -1 : 181;
                        break;
                    case 2638:
                        i3 = !strE0.equals("SA") ? -1 : 182;
                        break;
                    case 2639:
                        i3 = !strE0.equals("SB") ? -1 : 183;
                        break;
                    case 2640:
                        i3 = !strE0.equals("SC") ? -1 : 184;
                        break;
                    case 2641:
                        i3 = !strE0.equals("SD") ? -1 : 185;
                        break;
                    case 2642:
                        i3 = !strE0.equals("SE") ? -1 : 186;
                        break;
                    case 2644:
                        i3 = !strE0.equals("SG") ? -1 : 187;
                        break;
                    case 2645:
                        i3 = !strE0.equals("SH") ? -1 : 188;
                        break;
                    case 2646:
                        i3 = !strE0.equals("SI") ? -1 : PsExtractor.PRIVATE_STREAM_1;
                        break;
                    case 2648:
                        i3 = !strE0.equals("SK") ? -1 : 190;
                        break;
                    case 2649:
                        i3 = !strE0.equals("SL") ? -1 : 191;
                        break;
                    case 2650:
                        i3 = !strE0.equals("SM") ? -1 : 192;
                        break;
                    case 2651:
                        i3 = !strE0.equals("SN") ? -1 : 193;
                        break;
                    case 2652:
                        i3 = !strE0.equals("SO") ? -1 : 194;
                        break;
                    case 2655:
                        i3 = !strE0.equals("SR") ? -1 : 195;
                        break;
                    case 2656:
                        i3 = !strE0.equals("SS") ? -1 : 196;
                        break;
                    case 2657:
                        i3 = !strE0.equals("ST") ? -1 : 197;
                        break;
                    case 2659:
                        i3 = !strE0.equals("SV") ? -1 : 198;
                        break;
                    case 2661:
                        i3 = !strE0.equals("SX") ? -1 : 199;
                        break;
                    case 2662:
                        i3 = !strE0.equals("SY") ? -1 : 200;
                        break;
                    case 2663:
                        i3 = !strE0.equals("SZ") ? -1 : 201;
                        break;
                    case 2671:
                        i3 = !strE0.equals("TC") ? -1 : 202;
                        break;
                    case 2672:
                        i3 = !strE0.equals("TD") ? -1 : 203;
                        break;
                    case 2675:
                        i3 = !strE0.equals("TG") ? -1 : 204;
                        break;
                    case 2676:
                        i3 = !strE0.equals("TH") ? -1 : 205;
                        break;
                    case 2678:
                        i3 = !strE0.equals("TJ") ? -1 : 206;
                        break;
                    case 2679:
                        i3 = !strE0.equals("TK") ? -1 : 207;
                        break;
                    case 2680:
                        i3 = !strE0.equals("TL") ? -1 : 208;
                        break;
                    case 2681:
                        i3 = !strE0.equals("TM") ? -1 : 209;
                        break;
                    case 2682:
                        i3 = !strE0.equals("TN") ? -1 : 210;
                        break;
                    case 2683:
                        i3 = !strE0.equals("TO") ? -1 : LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE;
                        break;
                    case 2686:
                        i3 = !strE0.equals("TR") ? -1 : 212;
                        break;
                    case 2688:
                        i3 = !strE0.equals("TT") ? -1 : Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE;
                        break;
                    case 2690:
                        i3 = !strE0.equals("TV") ? -1 : Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE;
                        break;
                    case 2691:
                        i3 = !strE0.equals("TW") ? -1 : 215;
                        break;
                    case 2694:
                        i3 = !strE0.equals("TZ") ? -1 : 216;
                        break;
                    case 2700:
                        i3 = !strE0.equals("UA") ? -1 : 217;
                        break;
                    case 2706:
                        i3 = !strE0.equals("UG") ? -1 : 218;
                        break;
                    case 2718:
                        i3 = !strE0.equals("US") ? -1 : Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE;
                        break;
                    case 2724:
                        i3 = !strE0.equals("UY") ? -1 : Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE;
                        break;
                    case 2725:
                        i3 = !strE0.equals("UZ") ? -1 : Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE;
                        break;
                    case 2731:
                        i3 = !strE0.equals("VA") ? -1 : Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE;
                        break;
                    case 2733:
                        i3 = !strE0.equals("VC") ? -1 : Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE;
                        break;
                    case 2735:
                        i3 = !strE0.equals("VE") ? -1 : 224;
                        break;
                    case 2737:
                        i3 = !strE0.equals("VG") ? -1 : 225;
                        break;
                    case 2739:
                        i3 = !strE0.equals("VI") ? -1 : Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE;
                        break;
                    case 2744:
                        i3 = !strE0.equals("VN") ? -1 : Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE;
                        break;
                    case 2751:
                        i3 = !strE0.equals("VU") ? -1 : 228;
                        break;
                    case 2767:
                        i3 = !strE0.equals("WF") ? -1 : 229;
                        break;
                    case 2780:
                        i3 = !strE0.equals("WS") ? -1 : 230;
                        break;
                    case 2803:
                        i3 = !strE0.equals("XK") ? -1 : 231;
                        break;
                    case 2828:
                        i3 = !strE0.equals("YE") ? -1 : 232;
                        break;
                    case 2843:
                        i3 = !strE0.equals("YT") ? -1 : 233;
                        break;
                    case 2855:
                        i3 = !strE0.equals("ZA") ? -1 : 234;
                        break;
                    case 2867:
                        i3 = !strE0.equals("ZM") ? -1 : 235;
                        break;
                    case 2877:
                        i3 = !strE0.equals("ZW") ? -1 : 236;
                        break;
                    default:
                        i3 = -1;
                        break;
                }
                switch (i3) {
                    case 0:
                    case 26:
                    case 29:
                    case 73:
                    case 79:
                    case 112:
                    case GZIP_ENCODE_ERROR_VALUE:
                    case 120:
                    case STALE_CACHED_RESPONSE_VALUE:
                        iArr = new int[]{1, 2, 0, 0, 2, 2};
                        break;
                    case 1:
                        iArr = new int[]{1, 4, 4, 4, 4, 0};
                        break;
                    case 2:
                    case 80:
                        iArr = new int[]{4, 3, 3, 4, 2, 2};
                        break;
                    case 3:
                        iArr = new int[]{2, 4, 1, 2, 2, 2};
                        break;
                    case 4:
                        iArr = new int[]{0, 2, 0, 3, 2, 2};
                        break;
                    case 5:
                    case 231:
                        iArr = new int[]{1, 1, 1, 1, 2, 2};
                        break;
                    case 6:
                        iArr = new int[]{2, 3, 2, 3, 2, 2};
                        break;
                    case 7:
                        iArr = new int[]{4, 4, 3, 2, 2, 2};
                        break;
                    case 8:
                    case 62:
                    case 188:
                        iArr = new int[]{4, 2, 2, 2, 2, 2};
                        break;
                    case 9:
                    case 108:
                    case 210:
                    case AD_RESPONSE_RETRY_AFTER_VALUE:
                        iArr = new int[]{2, 1, 1, 1, 2, 2};
                        break;
                    case 10:
                        iArr = new int[]{2, 2, 3, 3, 2, 2};
                        break;
                    case 11:
                        iArr = new int[]{1, 0, 1, 1, 0, 0};
                        break;
                    case 12:
                        iArr = new int[]{0, 1, 1, 1, 2, 0};
                        break;
                    case 13:
                        iArr = new int[]{1, 3, 4, 4, 2, 2};
                        break;
                    case 14:
                    case TPAT_ERROR_VALUE:
                    case 144:
                    case 171:
                    case 192:
                        iArr = new int[]{0, 2, 2, 2, 2, 2};
                        break;
                    case 15:
                    case BANNER_SIZE_NEGOTIATED_VALUE:
                    case 128:
                    case 169:
                    case 194:
                    case LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE:
                        iArr = new int[]{3, 2, 3, 3, 2, 2};
                        break;
                    case 16:
                        iArr = new int[]{1, 2, 1, 1, 2, 2};
                        break;
                    case 17:
                    case 56:
                    case 69:
                    case 78:
                        iArr = new int[]{0, 2, 0, 0, 2, 2};
                        break;
                    case 18:
                        iArr = new int[]{2, 1, 3, 3, 2, 2};
                        break;
                    case 19:
                        iArr = new int[]{0, 1, 4, 4, 3, 2};
                        break;
                    case 20:
                        iArr = new int[]{4, 3, 4, 3, 2, 2};
                        break;
                    case 21:
                    case 145:
                    case 190:
                        iArr = new int[]{0, 0, 0, 0, 1, 2};
                        break;
                    case 22:
                        iArr = new int[]{1, 2, 1, 3, 4, 2};
                        break;
                    case 23:
                    case 91:
                    case 111:
                    case 134:
                    case 154:
                    case 185:
                    case 203:
                    case 224:
                    case 232:
                        iArr = new int[]{4, 4, 4, 4, 2, 2};
                        break;
                    case 24:
                        iArr = new int[]{4, 4, 3, 3, 2, 2};
                        break;
                    case 25:
                    case 50:
                    case INVALID_WATERFALL_PLACEMENT_ID_VALUE:
                        iArr = new int[]{1, 2, 2, 2, 2, 2};
                        break;
                    case 27:
                    case 49:
                        iArr = new int[]{2, 2, 0, 0, 2, 2};
                        break;
                    case 28:
                        iArr = new int[]{1, 2, 3, 2, 2, 2};
                        break;
                    case 30:
                        iArr = new int[]{4, 4, 2, 2, 2, 2};
                        break;
                    case 31:
                        iArr = new int[]{3, 1, 3, 2, 2, 2};
                        break;
                    case 32:
                        iArr = new int[]{3, 2, 1, 0, 2, 2};
                        break;
                    case 33:
                        iArr = new int[]{0, 1, 2, 3, 2, 2};
                        break;
                    case 34:
                        iArr = new int[]{2, 4, 2, 1, 2, 2};
                        break;
                    case 35:
                        iArr = new int[]{0, 2, 2, 2, 3, 2};
                        break;
                    case 36:
                        iArr = new int[]{4, 2, 3, 2, 2, 2};
                        break;
                    case 37:
                    case 110:
                        iArr = new int[]{4, 2, 4, 2, 2, 2};
                        break;
                    case 38:
                    case 61:
                    case 87:
                        iArr = new int[]{3, 4, 3, 3, 2, 2};
                        break;
                    case 39:
                        iArr = new int[]{0, 0, 0, 1, 0, 2};
                        break;
                    case 40:
                    case 58:
                    case INVALID_RI_ENDPOINT_VALUE:
                        iArr = new int[]{3, 4, 4, 4, 2, 2};
                        break;
                    case 41:
                    case 166:
                        iArr = new int[]{2, 2, 2, 1, 2, 2};
                        break;
                    case 42:
                    case 95:
                        iArr = new int[]{1, 2, 2, 2, 3, 2};
                        break;
                    case 43:
                        iArr = new int[]{3, 3, 3, 3, 2, 2};
                        break;
                    case 44:
                        iArr = new int[]{2, 0, 1, 1, 3, 2};
                        break;
                    case 45:
                        iArr = new int[]{2, 3, 4, 3, 2, 2};
                        break;
                    case 46:
                        iArr = new int[]{2, 3, 4, 4, 2, 2};
                        break;
                    case 47:
                    case 54:
                    case 200:
                    case 206:
                    case 208:
                        iArr = new int[]{4, 3, 4, 4, 2, 2};
                        break;
                    case 48:
                        iArr = new int[]{2, 1, 0, 0, 2, 2};
                        break;
                    case 51:
                    case 115:
                        iArr = new int[]{1, 0, 0, 0, 0, 2};
                        break;
                    case 52:
                    case 158:
                        iArr = new int[]{0, 0, 2, 0, 1, 2};
                        break;
                    case 53:
                        iArr = new int[]{0, 1, 2, 2, 2, 3};
                        break;
                    case 55:
                        iArr = new int[]{0, 0, 3, 2, 0, 2};
                        break;
                    case 57:
                        iArr = new int[]{3, 4, 4, 4, 4, 2};
                        break;
                    case 59:
                        iArr = new int[]{2, 3, 2, 1, 2, 2};
                        break;
                    case 60:
                    case 101:
                    case 127:
                    case 174:
                    case 186:
                    case 215:
                        iArr = new int[]{0, 0, 0, 0, 0, 2};
                        break;
                    case 63:
                    case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                        iArr = new int[]{0, 1, 1, 1, 2, 2};
                        break;
                    case 64:
                        iArr = new int[]{4, 3, 3, 1, 2, 2};
                        break;
                    case 65:
                        iArr = new int[]{0, 0, 0, 3, 0, 2};
                        break;
                    case 66:
                        iArr = new int[]{3, 1, 2, 2, 2, 2};
                        break;
                    case 67:
                    case 107:
                    case 113:
                        iArr = new int[]{3, 2, 2, 2, 2, 2};
                        break;
                    case 68:
                        iArr = new int[]{4, 2, 4, 1, 2, 2};
                        break;
                    case 70:
                        iArr = new int[]{1, 2, 3, 1, 0, 2};
                        break;
                    case 71:
                    case 204:
                        iArr = new int[]{3, 4, 1, 0, 2, 2};
                        break;
                    case 72:
                        iArr = new int[]{0, 0, 1, 1, 1, 1};
                        break;
                    case 74:
                        iArr = new int[]{1, 1, 1, 2, 2, 2};
                        break;
                    case DNS_OVER_HTTP_FLOW_VALUE:
                    case PRIVACY_ICON_FALLBACK_ERROR_VALUE:
                        iArr = new int[]{0, 2, 0, 1, 2, 2};
                        break;
                    case 77:
                    case 152:
                    case 228:
                        iArr = new int[]{3, 3, 3, 2, 2, 2};
                        break;
                    case 81:
                        iArr = new int[]{4, 3, 4, 2, 2, 2};
                        break;
                    case 82:
                    case 142:
                        iArr = new int[]{2, 1, 2, 3, 2, 2};
                        break;
                    case 83:
                        iArr = new int[]{4, 2, 1, 4, 2, 2};
                        break;
                    case 84:
                    case 90:
                    case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
                        iArr = new int[]{1, 0, 0, 0, 1, 2};
                        break;
                    case 85:
                        iArr = new int[]{2, 3, 2, 2, 2, 2};
                        break;
                    case 86:
                    case 165:
                        iArr = new int[]{1, 2, 4, 4, 4, 2};
                        break;
                    case PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED /* 88 */:
                        iArr = new int[]{3, 2, 2, 1, 2, 2};
                        break;
                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                        iArr = new int[]{0, 1, 2, 3, 2, 0};
                        break;
                    case 92:
                        iArr = new int[]{0, 0, 0, 1, 3, 2};
                        break;
                    case 93:
                        iArr = new int[]{3, 1, 2, 2, 3, 2};
                        break;
                    case 96:
                    case 217:
                        iArr = new int[]{0, 2, 1, 1, 2, 2};
                        break;
                    case 97:
                        iArr = new int[]{1, 1, 3, 2, 3, 3};
                        break;
                    case 98:
                    case 135:
                    case INVALID_GZIP_BID_PAYLOAD_VALUE:
                    case 229:
                        iArr = new int[]{4, 2, 2, 4, 2, 2};
                        break;
                    case 99:
                        iArr = new int[]{3, 2, 2, 3, 2, 2};
                        break;
                    case 100:
                        iArr = new int[]{3, 0, 1, 1, 4, 1};
                        break;
                    case 102:
                        iArr = new int[]{0, 0, 0, 1, 1, 2};
                        break;
                    case 103:
                    case 233:
                        iArr = new int[]{4, 2, 2, 3, 2, 2};
                        break;
                    case 104:
                        iArr = new int[]{2, 4, 3, 2, 2, 2};
                        break;
                    case 105:
                        iArr = new int[]{2, 1, 1, 2, 2, 2};
                        break;
                    case 106:
                        iArr = new int[]{0, 1, 1, 2, 2, 4};
                        break;
                    case 109:
                        iArr = new int[]{2, 1, 4, 2, 2, 2};
                        break;
                    case 114:
                        iArr = new int[]{0, 1, 1, 3, 4, 4};
                        break;
                    case ASSET_FAILED_STATUS_CODE_VALUE:
                        iArr = new int[]{2, 1, 2, 2, 2, 2};
                        break;
                    case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                        iArr = new int[]{1, 2, 1, 3, 2, 2};
                        break;
                    case JSON_ENCODE_ERROR_VALUE:
                        iArr = new int[]{3, 3, 2, 4, 2, 2};
                        break;
                    case INVALID_ADS_ENDPOINT_VALUE:
                        iArr = new int[]{3, 1, 3, 3, 4, 2};
                        break;
                    case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                        iArr = new int[]{3, 3, 2, 2, 2, 2};
                        break;
                    case INVALID_METRICS_ENDPOINT_VALUE:
                        iArr = new int[]{0, 0, 0, 0, 2, 2};
                        break;
                    case 126:
                        iArr = new int[]{1, 0, 3, 2, 1, 4};
                        break;
                    case 129:
                        iArr = new int[]{3, 3, 1, 1, 2, 2};
                        break;
                    case 130:
                        iArr = new int[]{0, 2, 2, 0, 2, 2};
                        break;
                    case MRAID_JS_WRITE_FAILED_VALUE:
                    case 179:
                        iArr = new int[]{1, 0, 0, 0, 2, 2};
                        break;
                    case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                        iArr = new int[]{2, 0, 0, 1, 2, 2};
                        break;
                    case OMSDK_JS_WRITE_FAILED_VALUE:
                    case 177:
                        iArr = new int[]{1, 2, 1, 2, 2, 2};
                        break;
                    case 136:
                        iArr = new int[]{1, 0, 0, 1, 3, 2};
                        break;
                    case TPAT_RETRY_FAILED_VALUE:
                    case 167:
                        iArr = new int[]{4, 3, 3, 2, 2, 2};
                        break;
                    case 138:
                        iArr = new int[]{2, 4, 2, 3, 2, 2};
                        break;
                    case 139:
                        iArr = new int[]{2, 0, 1, 2, 2, 2};
                        break;
                    case 140:
                    case 141:
                        iArr = new int[]{0, 2, 4, 4, 2, 2};
                        break;
                    case 143:
                    case 236:
                        iArr = new int[]{4, 2, 4, 4, 2, 2};
                        break;
                    case 146:
                        iArr = new int[]{3, 1, 1, 2, 2, 2};
                        break;
                    case 147:
                        iArr = new int[]{3, 4, 1, 4, 2, 2};
                        break;
                    case 148:
                        iArr = new int[]{4, 2, 3, 3, 2, 2};
                        break;
                    case 149:
                        iArr = new int[]{2, 4, 3, 4, 2, 2};
                        break;
                    case 150:
                        iArr = new int[]{1, 0, 3, 1, 3, 2};
                        break;
                    case 151:
                        iArr = new int[]{3, 1, 2, 1, 2, 2};
                        break;
                    case AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA /* 153 */:
                        iArr = new int[]{3, 3, 4, 4, 2, 2};
                        break;
                    case 155:
                        iArr = new int[]{3, 4, 2, 1, 2, 2};
                        break;
                    case 156:
                    case 164:
                    case 198:
                        iArr = new int[]{2, 3, 3, 3, 2, 2};
                        break;
                    case 157:
                        iArr = new int[]{0, 2, 2, 3, 0, 3};
                        break;
                    case 159:
                        iArr = new int[]{2, 2, 4, 3, 2, 2};
                        break;
                    case 160:
                    case 161:
                        iArr = new int[]{4, 2, 2, 1, 2, 2};
                        break;
                    case 162:
                    case 170:
                        iArr = new int[]{1, 1, 2, 2, 4, 2};
                        break;
                    case 163:
                        iArr = new int[]{2, 3, 1, 3, 4, 2};
                        break;
                    case 168:
                        iArr = new int[]{2, 1, 3, 3, 3, 0};
                        break;
                    case 172:
                        iArr = new int[]{2, 0, 2, 1, 2, 1};
                        break;
                    case TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173 /* 173 */:
                        iArr = new int[]{3, 4, 1, 2, 2, 2};
                        break;
                    case 175:
                        iArr = new int[]{2, 2, 4, 1, 2, 2};
                        break;
                    case 176:
                        iArr = new int[]{2, 4, 4, 4, 4, 2};
                        break;
                    case 178:
                        iArr = new int[]{0, 0, 1, 2, 1, 2};
                        break;
                    case 180:
                        iArr = new int[]{1, 0, 0, 0, 4, 3};
                        break;
                    case 181:
                        iArr = new int[]{3, 4, 2, 0, 2, 2};
                        break;
                    case 182:
                        iArr = new int[]{3, 1, 1, 1, 2, 2};
                        break;
                    case 183:
                        iArr = new int[]{4, 2, 4, 3, 2, 2};
                        break;
                    case 184:
                    case 209:
                        iArr = new int[]{4, 2, 1, 1, 2, 2};
                        break;
                    case 187:
                        iArr = new int[]{1, 1, 2, 2, 2, 1};
                        break;
                    case 191:
                    case 218:
                        iArr = new int[]{3, 3, 4, 3, 2, 2};
                        break;
                    case 193:
                        iArr = new int[]{4, 4, 4, 3, 2, 2};
                        break;
                    case 195:
                        iArr = new int[]{2, 4, 3, 0, 2, 2};
                        break;
                    case 196:
                        iArr = new int[]{4, 3, 2, 3, 2, 2};
                        break;
                    case 197:
                        iArr = new int[]{2, 2, 1, 2, 2, 2};
                        break;
                    case 199:
                    case 202:
                        iArr = new int[]{1, 2, 1, 0, 2, 2};
                        break;
                    case 201:
                        iArr = new int[]{3, 3, 3, 4, 2, 2};
                        break;
                    case 205:
                        iArr = new int[]{0, 2, 2, 3, 3, 4};
                        break;
                    case 207:
                        iArr = new int[]{2, 2, 2, 4, 2, 2};
                        break;
                    case 212:
                        iArr = new int[]{1, 1, 0, 0, 2, 2};
                        break;
                    case INVALID_ADUNIT_BID_PAYLOAD_VALUE:
                        iArr = new int[]{1, 4, 1, 3, 2, 2};
                        break;
                    case 216:
                        iArr = new int[]{3, 4, 3, 2, 2, 2};
                        break;
                    case MRAID_JS_COPY_FAILED_VALUE:
                        iArr = new int[]{1, 0, 2, 2, 3, 1};
                        break;
                    case AD_LOAD_FAIL_RETRY_AFTER_VALUE:
                        iArr = new int[]{2, 2, 3, 4, 2, 2};
                        break;
                    case 225:
                        iArr = new int[]{2, 2, 1, 1, 2, 2};
                        break;
                    case INVALID_CSB_DATA_VALUE:
                        iArr = new int[]{0, 3, 3, 4, 2, 2};
                        break;
                    case 230:
                        iArr = new int[]{3, 1, 3, 1, 2, 2};
                        break;
                    case 234:
                        iArr = new int[]{3, 2, 2, 1, 1, 2};
                        break;
                    case 235:
                        iArr = new int[]{3, 3, 4, 2, 2, 2};
                        break;
                    default:
                        iArr = new int[]{2, 2, 2, 2, 2, 2};
                        break;
                }
                HashMap map = new HashMap(8);
                map.put(0, 1000000L);
                ImmutableList immutableList2 = n62.n;
                map.put(2, (Long) immutableList2.get(iArr[0]));
                map.put(3, (Long) n62.o.get(iArr[1]));
                map.put(4, (Long) n62.p.get(iArr[2]));
                map.put(5, (Long) n62.q.get(iArr[3]));
                map.put(10, (Long) n62.r.get(iArr[4]));
                map.put(9, (Long) n62.s.get(iArr[5]));
                map.put(7, (Long) immutableList2.get(iArr[0]));
                this.d = map;
                this.b = 2000;
                this.e = g5a.a;
                this.a = true;
                break;
            default:
                Executor executorW = lb0.w();
                this.c = executorW;
                this.d = new CopyOnWriteArrayList();
                this.e = new Object();
                this.b = 0;
                executorW.execute(new oi5(i3, this, context));
                break;
        }
    }

    public static void a(a17 a17Var, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        k10 k10Var = (k10) a17Var.d;
        MediaCodec mediaCodec = (MediaCodec) a17Var.c;
        HandlerThread handlerThread = k10Var.b;
        jna.h(k10Var.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(k10Var, handler);
        k10Var.c = handler;
        iw6.i("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, 0);
        iw6.t();
        i10 i10Var = (i10) a17Var.e;
        HandlerThread handlerThread2 = i10Var.b;
        if (!i10Var.f) {
            handlerThread2.start();
            i10Var.c = new ai(i10Var, handlerThread2.getLooper(), 2);
            i10Var.f = true;
        }
        iw6.i("startCodec");
        mediaCodec.start();
        iw6.t();
        a17Var.b = 1;
    }

    public static String i(int i2, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i2 == 1) {
            sb.append("Audio");
        } else if (i2 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i2);
            sb.append(")");
        }
        return sb.toString();
    }

    public static synchronized a17 j(Context context) {
        try {
            if (f == null) {
                f = new a17(context, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    @Override // defpackage.sb6
    public void A(int i2, boolean z) {
        ((MediaCodec) this.c).releaseOutputBuffer(i2, z);
    }

    @Override // defpackage.sb6
    public void C(int i2, vw1 vw1Var, long j) {
        i10 i10Var = (i10) this.e;
        RuntimeException runtimeException = (RuntimeException) i10Var.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        g10 g10VarB = i10.b();
        g10VarB.a = i2;
        g10VarB.b = 0;
        g10VarB.d = j;
        g10VarB.e = 0;
        MediaCodec.CryptoInfo cryptoInfo = g10VarB.c;
        cryptoInfo.numSubSamples = vw1Var.f;
        int[] iArr = vw1Var.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = vw1Var.e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = vw1Var.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = vw1Var.a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = vw1Var.c;
        if (iya.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(vw1Var.g, vw1Var.f4425h));
        }
        i10Var.c.obtainMessage(1, g10VarB).sendToTarget();
    }

    @Override // defpackage.sb6
    public void D(rc6 rc6Var, Handler handler) {
        ((MediaCodec) this.c).setOnFrameRenderedListener(new c10(this, rc6Var, 0), handler);
    }

    @Override // defpackage.sb6
    public void b(Bundle bundle) {
        ((MediaCodec) this.c).setParameters(bundle);
    }

    @Override // defpackage.sb6
    public void c(int i2, long j) {
        ((MediaCodec) this.c).releaseOutputBuffer(i2, j);
    }

    @Override // defpackage.sb6
    public int d(MediaCodec.BufferInfo bufferInfo) {
        k10 k10Var = (k10) this.d;
        synchronized (k10Var.a) {
            try {
                boolean z = true;
                if (k10Var.k > 0 || k10Var.l) {
                    return -1;
                }
                IllegalStateException illegalStateException = k10Var.m;
                if (illegalStateException != null) {
                    k10Var.m = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = k10Var.j;
                if (codecException != null) {
                    k10Var.j = null;
                    throw codecException;
                }
                t10 t10Var = k10Var.e;
                if (t10Var.d != 0) {
                    z = false;
                }
                if (z) {
                    return -1;
                }
                int iC = t10Var.c();
                if (iC >= 0) {
                    jna.i(k10Var.f3451h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) k10Var.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iC == -2) {
                    k10Var.f3451h = (MediaFormat) k10Var.g.remove();
                }
                return iC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sb6
    public void e(int i2, int i3, long j, int i4) {
        i10 i10Var = (i10) this.e;
        RuntimeException runtimeException = (RuntimeException) i10Var.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        g10 g10VarB = i10.b();
        g10VarB.a = i2;
        g10VarB.b = i3;
        g10VarB.d = j;
        g10VarB.e = i4;
        ai aiVar = i10Var.c;
        int i5 = iya.a;
        aiVar.obtainMessage(0, g10VarB).sendToTarget();
    }

    @Override // defpackage.sb6
    public MediaFormat f() {
        MediaFormat mediaFormat;
        k10 k10Var = (k10) this.d;
        synchronized (k10Var.a) {
            try {
                mediaFormat = k10Var.f3451h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.sb6
    public void flush() {
        ((i10) this.e).a();
        ((MediaCodec) this.c).flush();
        k10 k10Var = (k10) this.d;
        synchronized (k10Var.a) {
            k10Var.k++;
            Handler handler = k10Var.c;
            int i2 = iya.a;
            handler.post(new z4(k10Var, 17));
        }
        ((MediaCodec) this.c).start();
    }

    @Override // defpackage.sb6
    public ByteBuffer g(int i2) {
        return ((MediaCodec) this.c).getInputBuffer(i2);
    }

    @Override // defpackage.sb6
    public void h(Surface surface) {
        ((MediaCodec) this.c).setOutputSurface(surface);
    }

    public int k() {
        int i2;
        synchronized (this.e) {
            i2 = this.b;
        }
        return i2;
    }

    @Override // defpackage.sb6
    public int l() {
        k10 k10Var = (k10) this.d;
        synchronized (k10Var.a) {
            try {
                boolean z = true;
                int iC = -1;
                if (k10Var.k > 0 || k10Var.l) {
                    return -1;
                }
                IllegalStateException illegalStateException = k10Var.m;
                if (illegalStateException != null) {
                    k10Var.m = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = k10Var.j;
                if (codecException != null) {
                    k10Var.j = null;
                    throw codecException;
                }
                t10 t10Var = k10Var.d;
                if (t10Var.d != 0) {
                    z = false;
                }
                if (!z) {
                    iC = t10Var.c();
                }
                return iC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sb6
    public ByteBuffer m(int i2) {
        return ((MediaCodec) this.c).getOutputBuffer(i2);
    }

    public void n(int i2) {
        CopyOnWriteArrayList<z07> copyOnWriteArrayList = (CopyOnWriteArrayList) this.d;
        for (z07 z07Var : copyOnWriteArrayList) {
            if (z07Var.a.get() == null) {
                copyOnWriteArrayList.remove(z07Var);
            }
        }
        synchronized (this.e) {
            try {
                if (this.a && this.b == i2) {
                    return;
                }
                this.a = true;
                this.b = i2;
                for (z07 z07Var2 : (CopyOnWriteArrayList) this.d) {
                    z07Var2.b.execute(new zo6(z07Var2, 11));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sb6
    public void release() {
        try {
            if (this.b == 1) {
                i10 i10Var = (i10) this.e;
                if (i10Var.f) {
                    i10Var.a();
                    i10Var.b.quit();
                }
                i10Var.f = false;
                k10 k10Var = (k10) this.d;
                synchronized (k10Var.a) {
                    k10Var.l = true;
                    k10Var.b.quit();
                    k10Var.a();
                }
            }
            this.b = 2;
            if (this.a) {
                return;
            }
            ((MediaCodec) this.c).release();
            this.a = true;
        } catch (Throwable th) {
            if (!this.a) {
                ((MediaCodec) this.c).release();
                this.a = true;
            }
            throw th;
        }
    }

    @Override // defpackage.sb6
    public void setVideoScalingMode(int i2) {
        ((MediaCodec) this.c).setVideoScalingMode(i2);
    }

    public a17(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2) {
        this.c = mediaCodec;
        this.d = new k10(handlerThread);
        this.e = new i10(mediaCodec, handlerThread2);
        this.b = 0;
    }
}
