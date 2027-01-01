package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFc1gSDK extends HashMap<String, Object> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFAdRevenueData = 0;
    private static int areAllFieldsValid = 1;
    private static long getCurrencyIso4217Code;
    private static int getMonetizationNetwork;
    private final Map<String, Object> getMediationNetwork;
    private final Context getRevenue;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class AFa1vSDK {
        public static byte[] getCurrencyIso4217Code(@NonNull byte[] bArr) throws Exception {
            for (int i2 = 0; i2 < bArr.length; i2++) {
                bArr[i2] = (byte) (bArr[i2] ^ ((i2 % 2) + 42));
            }
            return bArr;
        }

        @NonNull
        public static byte[] getRevenue(@NonNull String str) throws Exception {
            return str.getBytes(Charset.defaultCharset());
        }
    }

    static {
        getMonetizationNetwork();
        Process.myPid();
        Color.blue(0);
        ViewConfiguration.getJumpTapTimeout();
        TextUtils.lastIndexOf("", '0');
        AndroidCharacter.getMirror('0');
        View.MeasureSpec.makeMeasureSpec(0, 0);
        TextUtils.lastIndexOf("", '0', 0);
        TextUtils.indexOf("", "", 0, 0);
        ExpandableListView.getPackedPositionChild(0L);
        ViewConfiguration.getFadingEdgeLength();
        ExpandableListView.getPackedPositionType(0L);
        View.resolveSizeAndState(0, 0, 0);
        Process.getElapsedCpuTime();
        ExpandableListView.getPackedPositionForGroup(0);
        ExpandableListView.getPackedPositionType(0L);
        SystemClock.elapsedRealtime();
        Color.rgb(0, 0, 0);
        int i2 = areAllFieldsValid + 81;
        AFAdRevenueData = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 44 / 0;
        }
    }

    public AFc1gSDK(Map<String, Object> map, Context context) {
        this.getMediationNetwork = map;
        this.getRevenue = context;
        put(getCurrencyIso4217Code(), getRevenue());
    }

    private static void a(String str, int i2, Object[] objArr) {
        $11 = ($10 + 21) % 128;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFk1mSDK aFk1mSDK = new AFk1mSDK();
        aFk1mSDK.getMediationNetwork = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        aFk1mSDK.AFAdRevenueData = 0;
        while (true) {
            int i3 = aFk1mSDK.AFAdRevenueData;
            if (i3 >= cArr.length) {
                break;
            }
            int i4 = $10 + 13;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                jArr[i3] = getCurrencyIso4217Code | 6508216601014138719L | (((long) cArr[i3]) / (((long) i3) & ((long) aFk1mSDK.getMediationNetwork)));
            } else {
                jArr[i3] = (getCurrencyIso4217Code ^ 6508216601014138719L) ^ (((long) cArr[i3]) ^ (((long) i3) * ((long) aFk1mSDK.getMediationNetwork)));
                i3++;
            }
            aFk1mSDK.AFAdRevenueData = i3;
        }
        char[] cArr2 = new char[length];
        aFk1mSDK.AFAdRevenueData = 0;
        while (true) {
            int i5 = aFk1mSDK.AFAdRevenueData;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            } else {
                cArr2[i5] = (char) jArr[i5];
                aFk1mSDK.AFAdRevenueData = i5 + 1;
            }
        }
    }

    private static void b(boolean z, String str, int i2, int i3, int i4, Object[] objArr) {
        $11 = ($10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFk1iSDK aFk1iSDK = new AFk1iSDK();
        char[] cArr2 = new char[i4];
        aFk1iSDK.getMediationNetwork = 0;
        while (true) {
            int i5 = aFk1iSDK.getMediationNetwork;
            if (i5 >= i4) {
                break;
            }
            char c = cArr[i5];
            aFk1iSDK.getRevenue = c;
            char c2 = (char) (c + i2);
            cArr2[i5] = c2;
            cArr2[i5] = (char) (c2 - ((int) (((long) getMonetizationNetwork) ^ (-549369680763144884L))));
            aFk1iSDK.getMediationNetwork = i5 + 1;
        }
        if (i3 > 0) {
            aFk1iSDK.getCurrencyIso4217Code = i3;
            char[] cArr3 = new char[i4];
            System.arraycopy(cArr2, 0, cArr3, 0, i4);
            int i6 = aFk1iSDK.getCurrencyIso4217Code;
            System.arraycopy(cArr3, 0, cArr2, i4 - i6, i6);
            int i7 = aFk1iSDK.getCurrencyIso4217Code;
            System.arraycopy(cArr3, i7, cArr2, 0, i4 - i7);
        }
        if (z) {
            int i8 = $10;
            $11 = (i8 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            char[] cArr4 = new char[i4];
            aFk1iSDK.getMediationNetwork = 0;
            $11 = (i8 + 39) % 128;
            while (true) {
                int i9 = aFk1iSDK.getMediationNetwork;
                if (i9 >= i4) {
                    break;
                }
                $10 = ($11 + 107) % 128;
                cArr4[i9] = cArr2[(i4 - i9) - 1];
                aFk1iSDK.getMediationNetwork = i9 + 1;
            }
            $10 = ($11 + 51) % 128;
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    @NonNull
    private String getCurrencyIso4217Code() {
        areAllFieldsValid = (AFAdRevenueData + 19) % 128;
        try {
            String string = Integer.toString(Build.VERSION.SDK_INT);
            Map<String, Object> map = this.getMediationNetwork;
            Object[] objArr = new Object[1];
            a("攄㐠일陸ↀ\uf0a7菒勣\uec09뼿乖ᦔ", TextUtils.indexOf("", "", 0, 0) + 20771, objArr);
            String string2 = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.getMediationNetwork;
            Object[] objArr2 = new Object[1];
            a("攇ꯞ\uf896ॐ帥", 52937 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr2);
            String string3 = map2.get(((String) objArr2[0]).intern()).toString();
            if (string3 == null) {
                Object[] objArr3 = new Object[1];
                b(false, "\u0013\ufff6\u0006\ufff5\u0002\ufff8\u0002\u0003", Drawable.resolveOpacity(0, 0) + 206, 6 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 8, objArr3);
                string3 = ((String) objArr3[0]).intern();
            }
            StringBuilder sb = new StringBuilder(string2);
            sb.reverse();
            StringBuilder revenue = getRevenue(string, string3, sb.toString());
            int length = revenue.length();
            if (length > 4) {
                AFAdRevenueData = (areAllFieldsValid + 5) % 128;
                revenue.delete(4, length);
            } else {
                while (length < 4) {
                    length++;
                    revenue.append('1');
                }
            }
            Object[] objArr4 = new Object[1];
            b(false, "\uffff\u0004\ufffe", 233 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2, objArr4);
            revenue.insert(0, ((String) objArr4[0]).intern());
            return revenue.toString();
        } catch (Exception e) {
            Object[] objArr5 = new Object[1];
            b(true, "\t\uffefￖ\ufffa\u0018\t\u000bￄ\f\u0018\r\u001bￄ\u001d\t\u000fￄ\n\t\u000fￄ\u000b\u0012\r\u0018\u0005\u0016\t\u0012\t\u000bￄ\b\t\u0010\r\u0005\nￄ\u001d", (Process.myTid() >> 22) + Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, (Process.myTid() >> 22) + 8, 40 - KeyEvent.keyCodeFromString(""), objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e);
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            b(false, "\u000e\u0007\u0006ￂ\t\u0007\u0010\u0007\u0014\u0003\u0016\u000b\u0010\tￂ\r\u0007\bￂ\r\u0007\u001bￂ\u0019\u000b\u0016\nￂ\u0007\u001a\u0005\u0007\u0012\u0016\u000b\u0011\u0010ￜￂ\b\u0003\u000b", View.getDefaultSize(0, 0) + 224, (Process.myTid() >> 22) + 39, 41 - TextUtils.indexOf((CharSequence) "", '0'), objArr6);
            sb2.append(((String) objArr6[0]).intern());
            sb2.append(e);
            AFLogger.afRDLog(sb2.toString());
            Object[] objArr7 = new Object[1];
            a("攎⑷\ue7edꄹ悀∏\ued96", (ViewConfiguration.getLongPressTimeout() >> 16) + 16759, objArr7);
            return ((String) objArr7[0]).intern();
        }
    }

    public static void getMonetizationNetwork() {
        getCurrencyIso4217Code = 4660414659682505274L;
        getMonetizationNetwork = -1614924338;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x01c7  */
    private String getRevenue() {
        String string;
        int i2;
        try {
            Map<String, Object> map = this.getMediationNetwork;
            Object[] objArr = new Object[1];
            a("攄㐠일陸ↀ\uf0a7菒勣\uec09뼿乖ᦔ", 20819 - AndroidCharacter.getMirror('0'), objArr);
            String string2 = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.getMediationNetwork;
            Object[] objArr2 = new Object[1];
            b(true, "\b\u000f\ufffb￦\u000e\r\f\u0003\u0000\uffff\u000e\ufffb\uffde\u0002�", Process.getGidForName("") + 233, 9 - Color.argb(0, 0, 0, 0), 15 - View.MeasureSpec.getMode(0), objArr2);
            String string3 = map2.get(((String) objArr2[0]).intern()).toString();
            Object[] objArr3 = new Object[1];
            a("敓۸ꈲ之\ueb87霫", MotionEvent.axisFromString("") + 25524, objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            a("效\u0f70뇈婾쳓", 27238 - Process.getGidForName(""), objArr4);
            String strReplaceAll = strIntern.replaceAll(((String) objArr4[0]).intern(), "");
            StringBuilder sb = new StringBuilder();
            sb.append(string2);
            sb.append(string3);
            sb.append(strReplaceAll);
            string = AFj1cSDK.getMediationNetwork(sb.toString()).substring(0, 16);
        } catch (Exception e) {
            Object[] objArr5 = new Object[1];
            b(true, "\u0017\uffc1\u0007\u0006\f\uffc1\b\u000f\n\u0015\u0002\u0013\u0006\u000f\u0006\b\uffc1\u0005\u0006\r\n\u0002\u0007\uffc1\u0006\u0016\r\u0002\ufff7ￓ\ufff7\u0015\u0006\b\u0006\u0016\r\u0002", Gravity.getAbsoluteGravity(0, 0) + 225, 34 - TextUtils.getCapsMode("", 0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) + 38, objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e);
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            b(true, "\u0002\u0013\u0006\u000f\u0006\b\uffc1\u0005\u0006\r\n\u0002\u0007\uffc1ￛ\u000f\u0010\n\u0015\u0011\u0006\u0004\u0019\u0006\uffc1\t\u0015\n\u0018\uffc1\u0006\u0016\r\u0002\u0017\uffc1\u0007\u0006\f\uffc1\b\u000f\n\u0015", KeyEvent.getDeadChar(0, 0) + 225, 12 - Process.getGidForName(""), Color.red(0) + 44, objArr6);
            sb2.append(((String) objArr6[0]).intern());
            sb2.append(e);
            AFLogger.afRDLog(sb2.toString());
            StringBuilder sb3 = new StringBuilder("");
            Object[] objArr7 = new Object[1];
            b(false, "\u0019\u001d￨￭￬￨\u001c\ufff1￩\u001e￪￨￩\ufff0\u001a\u0019\u001a\u001d", (ViewConfiguration.getEdgeSlop() >> 16) + 202, (ViewConfiguration.getPressedStateDuration() >> 16) + 14, 17 - ImageFormat.getBitsPerPixel(0), objArr7);
            sb3.append(((String) objArr7[0]).intern());
            string = sb3.toString();
        }
        String str = string;
        try {
            Context context = this.getRevenue;
            Object[] objArr8 = new Object[1];
            b(true, "\u001b\u0015\f\u001b\u0015\u0010ￕ\u000b\u0010\u0016\u0019\u000b\u0015\b￫￬￮\ufff5￨\uffef￪\u0006\u0000\ufff9￬\ufffb\ufffb￨￩ￕ\u0015\u0016\u0010\u001b\n\bￕ", 219 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 13, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 36, objArr8);
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter(((String) objArr8[0]).intern()));
            int intExtra = -2700;
            if (intentRegisterReceiver != null) {
                Object[] objArr9 = new Object[1];
                b(false, "\u0006\ufff9\b\ufff9\u0001\u0004\ufff9\u0006\ufff5\b\t", 238 - Color.green(0), '2' - AndroidCharacter.getMirror('0'), 10 - MotionEvent.axisFromString(""), objArr9);
                intExtra = intentRegisterReceiver.getIntExtra(((String) objArr9[0]).intern(), -2700);
            }
            String str2 = this.getRevenue.getApplicationInfo().nativeLibraryDir;
            if (str2 != null) {
                areAllFieldsValid = (AFAdRevenueData + 57) % 128;
                Object[] objArr10 = new Object[1];
                a("攝\uf04a佽", 38167 - TextUtils.indexOf("", ""), objArr10);
                if (str2.contains(((String) objArr10[0]).intern())) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            Context context2 = this.getRevenue;
            Object[] objArr11 = new Object[1];
            a("攖\uf2b7䩥ꈳ㯖鎄", (KeyEvent.getMaxKeyCode() >> 16) + 38839, objArr11);
            int size = ((SensorManager) context2.getSystemService(((String) objArr11[0]).intern())).getSensorList(-1).size();
            StringBuilder sb4 = new StringBuilder();
            Object[] objArr12 = new Object[1];
            a("攇", TextUtils.getOffsetAfter("", 0) + 48947, objArr12);
            sb4.append(((String) objArr12[0]).intern());
            sb4.append(intExtra);
            Object[] objArr13 = new Object[1];
            b(true, "ￗ)", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 208, -TextUtils.indexOf((CharSequence) "", '0', 0, 0), 2 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr13);
            sb4.append(((String) objArr13[0]).intern());
            sb4.append(i2);
            Object[] objArr14 = new Object[1];
            b(false, "ￚ'", Gravity.getAbsoluteGravity(0, 0) + 206, 1 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 2 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr14);
            sb4.append(((String) objArr14[0]).intern());
            sb4.append(size);
            Object[] objArr15 = new Object[1];
            a("敃ந", 28349 - TextUtils.getCapsMode("", 0, 0), objArr15);
            sb4.append(((String) objArr15[0]).intern());
            sb4.append(this.getMediationNetwork.size());
            String string4 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(str);
            byte[] currencyIso4217Code = AFa1vSDK.getCurrencyIso4217Code(AFa1vSDK.getRevenue(string4));
            StringBuilder sb6 = new StringBuilder();
            for (byte b : currencyIso4217Code) {
                areAllFieldsValid = (AFAdRevenueData + 71) % 128;
                String hexString = Integer.toHexString(b);
                if (hexString.length() == 1) {
                    int i3 = areAllFieldsValid + 105;
                    AFAdRevenueData = i3 % 128;
                    if (i3 % 2 != 0) {
                        hexString = MBridgeConstans.ENDCARD_URL_TYPE_PL.concat(hexString);
                        int i4 = 72 / 0;
                    } else {
                        hexString = MBridgeConstans.ENDCARD_URL_TYPE_PL.concat(hexString);
                    }
                }
                sb6.append(hexString);
            }
            sb5.append(sb6.toString());
            String string5 = sb5.toString();
            AFAdRevenueData = (areAllFieldsValid + 35) % 128;
            return string5;
        } catch (Exception e2) {
            Object[] objArr16 = new Object[1];
            a("攂턍ഋ礔땣\ue172嵊襒앸ㅵ淇\ud98fᖋ䆾붼\ue9d4", (ViewConfiguration.getJumpTapTimeout() >> 16) + 46093, objArr16);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr16[0]).intern(), e2);
            StringBuilder sb7 = new StringBuilder();
            Object[] objArr17 = new Object[1];
            b(true, "\u0002\u0013\u0006\u000f\u0006\b\uffc1\u0005\u0006\r\n\u0002\u0007\uffc1ￛ\u000f\u0010\n\u0015\u0011\u0006\u0004\u0019\u0006\uffc1\t\u0015\n\u0018\uffc1\u0006\u0016\r\u0002\u0017\uffc1\u0007\u0006\f\uffc1\b\u000f\n\u0015", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 225, 13 - TextUtils.getCapsMode("", 0, 0), 44 - (KeyEvent.getMaxKeyCode() >> 16), objArr17);
            sb7.append(((String) objArr17[0]).intern());
            sb7.append(e2);
            AFLogger.afRDLog(sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str);
            Object[] objArr18 = new Object[1];
            b(false, "ￜ\u001b\uffdd\uffdd\u000e\u0013\u001f\f\u0018\u0011ￛ\u001cￛ\u001cￜ\u001b", 215 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 10 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr18);
            sb8.append(((String) objArr18[0]).intern());
            return sb8.toString();
        }
    }

    private static StringBuilder getRevenue(@NonNull String... strArr) throws Exception {
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i2 = 0;
        while (i2 < 3) {
            int i3 = AFAdRevenueData + 85;
            areAllFieldsValid = i3 % 128;
            if (i3 % 2 == 0) {
                arrayList.add(Integer.valueOf(strArr[i2].length()));
                i2 += 33;
            } else {
                arrayList.add(Integer.valueOf(strArr[i2].length()));
                i2++;
            }
        }
        Collections.sort(arrayList);
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        StringBuilder sb = new StringBuilder();
        areAllFieldsValid = (AFAdRevenueData + 77) % 128;
        for (int i4 = 0; i4 < iIntValue; i4++) {
            Integer numValueOf = null;
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = AFAdRevenueData + 47;
                areAllFieldsValid = i6 % 128;
                if (i6 % 2 != 0) {
                    int iCharAt = strArr[i5].charAt(i4);
                    if (numValueOf != null) {
                        iCharAt ^= numValueOf.intValue();
                        AFAdRevenueData = (areAllFieldsValid + 29) % 128;
                    }
                    numValueOf = Integer.valueOf(iCharAt);
                } else {
                    strArr[i5].charAt(i4);
                    throw null;
                }
            }
            sb.append(Integer.toHexString(numValueOf.intValue()));
        }
        AFAdRevenueData = (areAllFieldsValid + 79) % 128;
        return sb;
    }
}
