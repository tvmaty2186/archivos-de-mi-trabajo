package defpackage;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.runtime.l;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import androidx.fragment.app.w;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.apm.SpanResult;
import com.crazymaple.reelshort.common.bean.VipOffButtonInfo;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzpe;
import com.google.android.gms.internal.measurement.zzpl;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.pdf417.encoder.Compaction;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.OtpPhoneLoginConfig;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.login.phone.dialog.CountryRegionDialog;
import com.newleaf.app.android.victor.login.phone.viewmodel.a;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.net.SocketFactory;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.f0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ll4 implements lk6, a28, lx8, qb6, mi2, x35, hwb, sq4, mp9, OnUserEarnedRewardListener, ycc {
    public static final ll4 b = new ll4(1);
    public static final ll4 c = new ll4(2);
    public static ll4 d;
    public static ll4 e;
    public final /* synthetic */ int a;

    public ll4(AndroidComposeView androidComposeView) {
        this.a = 4;
    }

    public static gua C(ds5 ds5Var, String str, String str2, String str3) {
        ds5Var.getClass();
        return new gua(ds5Var, null, str, str2, str3, null);
    }

    public static um0 D(byte[][] bArr, int i2) {
        int i3 = i2 * 2;
        int length = bArr[0].length + i3;
        int length2 = bArr.length + i3;
        um0 um0Var = new um0(length, length2);
        int[] iArr = um0Var.d;
        int length3 = iArr.length;
        for (int i4 = 0; i4 < length3; i4++) {
            iArr[i4] = 0;
        }
        int i5 = (length2 - i2) - 1;
        int i6 = 0;
        while (i6 < bArr.length) {
            byte[] bArr2 = bArr[i6];
            for (int i7 = 0; i7 < bArr[0].length; i7++) {
                if (bArr2[i7] == 1) {
                    um0Var.b(i7 + i2, i5);
                }
            }
            i6++;
            i5--;
        }
        return um0Var;
    }

    public static hua E(ds5 ds5Var, Function0 function0, Function0 function1, Function0 function2) {
        ds5Var.getClass();
        function1.getClass();
        return new hua(ds5Var, function0, function1, function2);
    }

    public static QuickMultiTypeViewHolder2 F(ds5 ds5Var) {
        ds5Var.getClass();
        return new QuickMultiTypeViewHolder2(ds5Var, 0, R.layout.item_layout_line_white10);
    }

    public static byte[] G(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        try {
            inputStream.getClass();
            byte[] bArrJ = bxb.J(inputStream);
            inputStream.close();
            return bArrJ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(inputStream, th);
                throw th2;
            }
        }
    }

    public static jua I(ds5 ds5Var, Integer num, Integer num2, pr9 pr9Var, ReportBean reportBean, int i2, Function1 function1, int i3) {
        int i4;
        boolean z = (i3 & 2) != 0;
        boolean z2 = (i3 & 4) == 0;
        Integer num3 = (i3 & 8) != 0 ? null : num;
        Integer num4 = (i3 & 16) != 0 ? null : num2;
        pr9 pr9Var2 = (i3 & 32) != 0 ? null : pr9Var;
        if ((i3 & 128) != 0) {
            Integer payMode = reportBean != null ? reportBean.getPayMode() : null;
            int i5 = 2;
            if (payMode == null || payMode.intValue() != 1) {
                if (payMode != null && payMode.intValue() == 2) {
                    i5 = 5;
                } else if (payMode != null && payMode.intValue() == 4) {
                    i5 = 4;
                } else if (payMode != null && payMode.intValue() == 5) {
                    i5 = 3;
                }
            }
            i4 = i5;
        } else {
            i4 = i2;
        }
        return new jua(ds5Var, pr9Var2, num4, num3, z2, z, function1, i4, reportBean);
    }

    public static byte[][] J(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int length = (bArr.length - i2) - 1;
            for (int i3 = 0; i3 < bArr[0].length; i3++) {
                bArr2[i3][length] = bArr[i2][i3];
            }
        }
        return bArr2;
    }

    public static void K(w wVar, s8a s8aVar) {
        String string;
        String phone_dial_code;
        int i2 = a.q;
        OtpPhoneLoginConfig otpPhoneLoginConfig = k.k.j;
        ListBuilder listBuilderA = kotlin.collections.a.a();
        listBuilderA.add(new kt1("china", "+86", 11, false));
        String str = null;
        String string2 = (otpPhoneLoginConfig == null || (phone_dial_code = otpPhoneLoginConfig.getPhone_dial_code()) == null) ? null : StringsKt.x0(phone_dial_code).toString();
        if (otpPhoneLoginConfig != null && otpPhoneLoginConfig.getNumberRegex() != null && string2 != null && string2.length() != 0 && !string2.equals("+86")) {
            String country_code = otpPhoneLoginConfig.getCountry_code();
            if (country_code != null && (string = StringsKt.x0(country_code).toString()) != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String upperCase = string.toUpperCase(locale);
                    upperCase.getClass();
                    String displayCountry = new Locale("", upperCase).getDisplayCountry();
                    if (displayCountry != null && !StringsKt.V(displayCountry)) {
                        str = displayCountry;
                    }
                }
            }
            if (str == null) {
                str = string2;
            }
            Integer phone_number_length = otpPhoneLoginConfig.getPhone_number_length();
            listBuilderA.add(new kt1(str, string2, phone_number_length != null ? phone_number_length.intValue() : 0, false));
        }
        List listBuild = listBuilderA.build();
        wVar.getClass();
        listBuild.getClass();
        CountryRegionDialog countryRegionDialog = new CountryRegionDialog();
        countryRegionDialog.f2133i = s8aVar;
        countryRegionDialog.f2132h = listBuild;
        Bundle bundle = new Bundle();
        bundle.putString("selected_code", "+66");
        countryRegionDialog.setArguments(bundle);
        countryRegionDialog.x(wVar);
    }

    public static qua L(ds5 ds5Var) {
        ds5Var.getClass();
        return new qua(ds5Var, 0, R.layout.item_layout_vip_tips_rule);
    }

    public static tua M(ds5 ds5Var, hc hcVar, Function0 function0, boolean z, int i2, Function0 function1, Function0 function2, Function0 function3, Function0 function4, VipOffButtonInfo vipOffButtonInfo, Integer num, String str, int i3) {
        boolean z2 = (i3 & 32) == 0;
        Function0 function5 = (i3 & 256) != 0 ? null : function3;
        VipOffButtonInfo vipOffButtonInfo2 = (i3 & 1024) != 0 ? null : vipOffButtonInfo;
        Integer num2 = (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : num;
        String str2 = (i3 & 4096) != 0 ? null : str;
        ds5Var.getClass();
        hcVar.getClass();
        function1.getClass();
        return new tua(ds5Var, function5, vipOffButtonInfo2, str2, i2, num2, z, z2, function2, function4, function0, hcVar, function1);
    }

    public static QuickMultiTypeViewHolder2 N(ds5 ds5Var, String str, String str2, String str3, String str4, int i2, String str5, String str6, String str7, int i3, int i4, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, int i5) {
        boolean z = (i5 & 128) != 0;
        String str8 = (i5 & 256) != 0 ? null : str6;
        String str9 = (i5 & 512) != 0 ? null : str7;
        int i6 = (i5 & 1024) != 0 ? 0 : i3;
        int i7 = (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i4;
        Function0 function5 = (i5 & 4096) != 0 ? null : function0;
        Function0 function6 = (i5 & 8192) != 0 ? null : function1;
        Function0 function7 = (i5 & 16384) != 0 ? null : function2;
        Function0 function8 = (i5 & 32768) != 0 ? null : function3;
        ds5Var.getClass();
        str3.getClass();
        if (i6 == 1) {
            return new vua(ds5Var, function6, function5, str4, str8, str9, str, str2, str3, i2, str5, z, function8, function4);
        }
        if (i6 == 2) {
            return new xua(ds5Var, function6, function5, str4, str8, str9, str, str2, str3, i2, str5, z, i7, function7, function8, function4);
        }
        if (i6 != 3) {
            return new bva(ds5Var, str2, z, function5, str4, str9, str, str3, i2, str5, function4);
        }
        return new zua(ds5Var, function5, str4, str9, function4, str8);
    }

    public static final void l(nl4 nl4Var) {
        f0 f0Var;
        mp7 mp7Var;
        mp7 mp7Var2;
        f0 f0Var2 = l.u;
        do {
            f0Var = l.u;
            mp7Var = (mp7) f0Var.getValue();
            dp7 dp7VarK = mp7Var.d;
            wt5 wt5Var = (wt5) dp7VarK.get(nl4Var);
            if (wt5Var == null) {
                mp7Var2 = mp7Var;
            } else {
                Object obj = wt5Var.a;
                Object obj2 = wt5Var.b;
                pka pkaVar = dp7VarK.d;
                pka pkaVarV = pkaVar.v(nl4Var != null ? nl4Var.hashCode() : 0, 0, nl4Var);
                if (pkaVar != pkaVarV) {
                    dp7VarK = pkaVarV == null ? dp7.f : new dp7(pkaVarV, dp7VarK.e - 1);
                }
                ll4 ll4Var = b;
                if (obj != ll4Var) {
                    Object obj3 = dp7VarK.get(obj);
                    obj3.getClass();
                    dp7VarK = dp7VarK.k(obj, new wt5(((wt5) obj3).a, obj2));
                }
                if (obj2 != ll4Var) {
                    Object obj4 = dp7VarK.get(obj2);
                    obj4.getClass();
                    dp7VarK = dp7VarK.k(obj2, new wt5(obj, ((wt5) obj4).b));
                }
                Object obj5 = obj != ll4Var ? mp7Var.b : obj2;
                if (obj2 != ll4Var) {
                    obj = mp7Var.c;
                }
                mp7Var2 = new mp7(obj5, obj, dp7VarK);
            }
            if (mp7Var == mp7Var2) {
                return;
            }
        } while (!f0Var.i(mp7Var, mp7Var2));
    }

    public static QuickMultiTypeViewHolder2 x(ds5 ds5Var, String str, String str2, String str3, int i2, boolean z, s47 s47Var, Function0 function0, Function1 function1, Function0 function2) {
        ds5Var.getClass();
        return i2 == 3 ? new dua(ds5Var, function2, s47Var, str3, function0, function1) : new fua(ds5Var, z, function2, s47Var, i2, function0, function1, str3, str, str2);
    }

    @Override // defpackage.sq4
    public xx1 B() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#FFEDD5"), 0.0f), new qx1(Color.parseColor("#F3CB93"), 0.5f), new qx1(Color.parseColor("#F3CB93"), 1.0f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    public CharSequence H(Preference preference) {
        int length;
        switch (this.a) {
            case 9:
                EditTextPreference editTextPreference = (EditTextPreference) preference;
                if (TextUtils.isEmpty(null)) {
                    return editTextPreference.a.getString(R.string.not_set);
                }
                return null;
            default:
                ListPreference listPreference = (ListPreference) preference;
                CharSequence[] charSequenceArr = listPreference.m;
                String str = listPreference.o;
                CharSequence[] charSequenceArr2 = listPreference.n;
                int i2 = -1;
                if (str == null || charSequenceArr2 == null) {
                    length = -1;
                } else {
                    length = charSequenceArr2.length - 1;
                    while (true) {
                        if (length < 0) {
                            length = -1;
                        } else {
                            if (charSequenceArr2[length].equals(str)) {
                                break;
                            }
                            length--;
                        }
                    }
                }
                if (TextUtils.isEmpty((length < 0 || charSequenceArr == null) ? null : charSequenceArr[length])) {
                    return listPreference.a.getString(R.string.not_set);
                }
                String str2 = listPreference.o;
                if (str2 != null && charSequenceArr2 != null) {
                    for (int length2 = charSequenceArr2.length - 1; length2 >= 0; length2--) {
                        if (charSequenceArr2[length2].equals(str2)) {
                            i2 = length2;
                            break;
                        }
                    }
                }
                if (i2 < 0 || charSequenceArr == null) {
                    return null;
                }
                return charSequenceArr[i2];
        }
    }

    @Override // defpackage.lk6
    public void a(SpanResult spanResult, Map map) {
        spanResult.getClass();
    }

    @Override // defpackage.lx8
    public Object b(HttpURLConnection httpURLConnection) {
        switch (this.a) {
            case 5:
                return G(httpURLConnection);
            default:
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                headerFields.getClass();
                return headerFields;
        }
    }

    @Override // defpackage.qb6
    public sb6 g(ob6 ob6Var) {
        int i2 = iya.a;
        if (i2 < 23 || i2 < 31) {
            return new k05(17).g(ob6Var);
        }
        int iF = qk6.f(ob6Var.c.l);
        hw6.h0("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(iya.t(iF)));
        d10 d10Var = new d10(iF, 1);
        d10 d10Var2 = new d10(iF, 3);
        j8c j8cVar = new j8c();
        j8cVar.a = d10Var;
        j8cVar.b = d10Var2;
        return j8cVar.g(ob6Var);
    }

    @Override // defpackage.sq4
    public Drawable i() {
        Drawable drawableH = ji1.h(R.drawable.item_icon_vip_normal_light);
        drawableH.getClass();
        return drawableH;
    }

    @Override // defpackage.sq4
    public int k() {
        return Color.parseColor("#E5401A06");
    }

    @Override // defpackage.sq4
    public ColorDrawable m() {
        return new ColorDrawable(Color.parseColor("#33FFFFFF"));
    }

    @Override // defpackage.mi2
    public void o(String str, String str2, long j, JSONObject jSONObject, Object obj, li2 li2Var) {
        dq7 dq7Var = (dq7) obj;
        if (yk7.z(str) || yk7.z(str2) || yk7.z(dq7Var.b)) {
            Diagnosis.directCallback(dq7Var, -90004, "param null, internal error");
            return;
        }
        String strAddToTaskMap = Diagnosis.addToTaskMap(new ni2(str, jSONObject, dq7Var));
        if (strAddToTaskMap != null) {
            Diagnosis.startPing(strAddToTaskMap, str, j, str2, dq7Var.b, dq7Var.m, dq7Var.d, dq7Var.e, dq7Var.f, dq7Var.g);
            StringBuilder sb = new StringBuilder("start ping ");
            sb.append(dq7Var.b);
            sb.append(", times: ");
            sb.append(dq7Var.d);
            sb.append(", timeout: ");
            sb.append(dq7Var.e);
            sb.append(", interval: ");
            y02.p(dq7Var.f, " by ", str2, " with netId: ", sb);
            sb.append(j);
            Log.c("Diagnosis", sb.toString());
        }
    }

    @Override // defpackage.sq4
    public int r() {
        return Color.parseColor("#B2401A06");
    }

    @Override // defpackage.sq4
    public int y() {
        return Color.parseColor("#401A06");
    }

    /* JADX WARN: Code duplicated, block: B:162:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:205:0x041d A[LOOP:14: B:204:0x041b->B:205:0x041d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x0436  */
    /* JADX WARN: Code duplicated, block: B:209:0x043f  */
    @Override // defpackage.hwb
    public um0 z(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) throws WriterException {
        hwb u43Var;
        CharacterSetECI characterSetECIByName;
        boolean z;
        String str2;
        char c2;
        char c3;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        String str3;
        int i8;
        int i9;
        int i10;
        switch (this.a) {
            case 13:
                switch (xp6.a[barcodeFormat.ordinal()]) {
                    case 1:
                        u43Var = new u43(1);
                        break;
                    case 2:
                        u43Var = new u43(2);
                        break;
                    case 3:
                        u43Var = new u43(0);
                        break;
                    case 4:
                        u43Var = new gb6(23);
                        break;
                    case 5:
                        u43Var = new mf9(15);
                        break;
                    case 6:
                        u43Var = new hq4(1);
                        break;
                    case 7:
                        u43Var = new hq4(2);
                        break;
                    case 8:
                        u43Var = new com.google.zxing.oned.a();
                        break;
                    case 9:
                        u43Var = new hq4(0);
                        break;
                    case 10:
                        u43Var = new ll4(14);
                        break;
                    case 11:
                        u43Var = new tb1();
                        break;
                    case 12:
                        u43Var = new v57(6);
                        break;
                    case 13:
                        u43Var = new v57(4);
                        break;
                    default:
                        zg0.p("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
                        return null;
                }
                return u43Var.z(str, barcodeFormat, enumMap);
            default:
                if (barcodeFormat == BarcodeFormat.PDF_417) {
                    Compaction compactionValueOf = Compaction.AUTO;
                    EncodeHintType encodeHintType = EncodeHintType.PDF417_COMPACT;
                    boolean zBooleanValue = enumMap.containsKey(encodeHintType) ? Boolean.valueOf(enumMap.get(encodeHintType).toString()).booleanValue() : false;
                    EncodeHintType encodeHintType2 = EncodeHintType.PDF417_COMPACTION;
                    if (enumMap.containsKey(encodeHintType2)) {
                        compactionValueOf = Compaction.valueOf(enumMap.get(encodeHintType2).toString());
                    }
                    EncodeHintType encodeHintType3 = EncodeHintType.PDF417_DIMENSIONS;
                    if (enumMap.containsKey(encodeHintType3)) {
                        enumMap.get(encodeHintType3).getClass();
                        j2b.c();
                    } else {
                        EncodeHintType encodeHintType4 = EncodeHintType.MARGIN;
                        int i11 = enumMap.containsKey(encodeHintType4) ? Integer.parseInt(enumMap.get(encodeHintType4).toString()) : 30;
                        EncodeHintType encodeHintType5 = EncodeHintType.ERROR_CORRECTION;
                        int i12 = enumMap.containsKey(encodeHintType5) ? Integer.parseInt(enumMap.get(encodeHintType5).toString()) : 2;
                        EncodeHintType encodeHintType6 = EncodeHintType.CHARACTER_SET;
                        Charset charsetForName = enumMap.containsKey(encodeHintType6) ? Charset.forName(enumMap.get(encodeHintType6).toString()) : null;
                        String str4 = "Error correction level must be between 0 and 8!";
                        if (i12 < 0 || i12 > 8) {
                            zg0.p("Error correction level must be between 0 and 8!");
                        } else {
                            int i13 = 1 << (i12 + 1);
                            Charset charset = si7.e;
                            StringBuilder sb = new StringBuilder(str.length());
                            if (charsetForName == null) {
                                charsetForName = charset;
                            } else if (!charset.equals(charsetForName) && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(charsetForName.name())) != null) {
                                int value = characterSetECIByName.getValue();
                                if (value >= 0 && value < 900) {
                                    sb.append((char) 927);
                                    sb.append((char) value);
                                } else if (value < 810900) {
                                    sb.append((char) 926);
                                    sb.append((char) ((value / DescriptorProtos$Edition.EDITION_LEGACY_VALUE) - 1));
                                    sb.append((char) (value % DescriptorProtos$Edition.EDITION_LEGACY_VALUE));
                                } else {
                                    if (value >= 811800) {
                                        throw new WriterException("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(value)));
                                    }
                                    sb.append((char) 925);
                                    sb.append((char) (810900 - value));
                                }
                            }
                            int length = str.length();
                            int i14 = ri7.a[compactionValueOf.ordinal()];
                            if (i14 == 1) {
                                z = zBooleanValue;
                                str2 = "Error correction level must be between 0 and 8!";
                                si7.c(str, 0, length, sb, 0);
                            } else if (i14 == 2) {
                                z = zBooleanValue;
                                str2 = "Error correction level must be between 0 and 8!";
                                byte[] bytes = str.getBytes(charsetForName);
                                si7.a(bytes, bytes.length, 1, sb);
                            } else if (i14 != 3) {
                                int i15 = 0;
                                int i16 = 0;
                                loop0: while (true) {
                                    int iC = 0;
                                    while (true) {
                                        if (i16 >= length) {
                                            z = zBooleanValue;
                                            str2 = str4;
                                            break loop0;
                                        }
                                        int length2 = str.length();
                                        char c4 = '0';
                                        if (i16 < length2) {
                                            int i17 = i16;
                                            char cCharAt = str.charAt(i16);
                                            int i18 = 0;
                                            while (cCharAt >= '0' && cCharAt <= '9' && i17 < length2) {
                                                i18++;
                                                i17++;
                                                if (i17 < length2) {
                                                    cCharAt = str.charAt(i17);
                                                }
                                            }
                                            i7 = i18;
                                        } else {
                                            i7 = 0;
                                        }
                                        if (i7 >= 13) {
                                            break;
                                        }
                                        int length3 = str.length();
                                        int i19 = i16;
                                        while (true) {
                                            if (i19 < length3) {
                                                str3 = str4;
                                                char cCharAt2 = str.charAt(i19);
                                                z3 = zBooleanValue;
                                                int i20 = 0;
                                                while (i20 < 13 && cCharAt2 >= c4 && cCharAt2 <= '9' && i19 < length3) {
                                                    i20++;
                                                    i19++;
                                                    if (i19 < length3) {
                                                        cCharAt2 = str.charAt(i19);
                                                    }
                                                    c4 = '0';
                                                }
                                                if (i20 >= 13) {
                                                    i8 = (i19 - i16) - i20;
                                                    break;
                                                }
                                                if (i20 <= 0) {
                                                    char cCharAt3 = str.charAt(i19);
                                                    if (cCharAt3 == '\t' || cCharAt3 == '\n' || cCharAt3 == '\r' || (cCharAt3 >= ' ' && cCharAt3 <= '~')) {
                                                        i19++;
                                                    }
                                                }
                                                zBooleanValue = z3;
                                                str4 = str3;
                                                c4 = '0';
                                            } else {
                                                z3 = zBooleanValue;
                                                str3 = str4;
                                            }
                                            i8 = i19 - i16;
                                            break;
                                        }
                                        if (i8 >= 5 || i7 == length) {
                                            if (i15 != 0) {
                                                sb.append((char) 900);
                                                i15 = 0;
                                                i9 = 0;
                                            } else {
                                                i9 = iC;
                                            }
                                            iC = si7.c(str, i16, i8, sb, i9);
                                            i16 += i8;
                                        } else {
                                            CharsetEncoder charsetEncoderNewEncoder = charsetForName.newEncoder();
                                            int length4 = str.length();
                                            int i21 = i16;
                                            while (i21 < length4) {
                                                char cCharAt4 = str.charAt(i21);
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 >= 13 || cCharAt4 < '0') {
                                                        break;
                                                    }
                                                    if (cCharAt4 > '9' || (i10 = i21 + (i22 = i22 + 1)) >= length4) {
                                                        break;
                                                    }
                                                    cCharAt4 = str.charAt(i10);
                                                }
                                                if (i22 >= 13) {
                                                    break;
                                                }
                                                char cCharAt5 = str.charAt(i21);
                                                if (!charsetEncoderNewEncoder.canEncode(cCharAt5)) {
                                                    throw new WriterException("Non-encodable character detected: " + cCharAt5 + " (Unicode: " + ((int) cCharAt5) + ')');
                                                }
                                                i21++;
                                            }
                                            int i23 = i21 - i16;
                                            if (i23 == 0) {
                                                i23 = 1;
                                            }
                                            int i24 = i16 + i23;
                                            byte[] bytes2 = str.substring(i16, i24).getBytes(charsetForName);
                                            if (bytes2.length == 1 && i15 == 0) {
                                                si7.a(bytes2, 1, 0, sb);
                                            } else {
                                                si7.a(bytes2, bytes2.length, i15, sb);
                                                i15 = 1;
                                                iC = 0;
                                            }
                                            i16 = i24;
                                        }
                                        zBooleanValue = z3;
                                        str4 = str3;
                                    }
                                    sb.append((char) 902);
                                    si7.b(i16, i7, str, sb);
                                    i16 += i7;
                                    i15 = 2;
                                }
                            } else {
                                z = zBooleanValue;
                                str2 = "Error correction level must be between 0 and 8!";
                                sb.append((char) 902);
                                si7.b(0, length, str, sb);
                            }
                            String string = sb.toString();
                            int length5 = string.length();
                            float f = 0.0f;
                            int[] iArr = null;
                            for (int i25 = 2; i25 <= 30; i25++) {
                                int i26 = length5 + 1 + i13;
                                int i27 = i26 / i25;
                                int i28 = i27 + 1;
                                if (i25 * i28 < i26 + i25) {
                                    i27 = i28;
                                }
                                if (i27 < 2) {
                                    break;
                                }
                                if (i27 <= 30) {
                                    float f2 = (((i25 * 17) + 69) * 0.357f) / (i27 * 2.0f);
                                    if (iArr == null || Math.abs(f2 - 3.0f) <= Math.abs(f - 3.0f)) {
                                        iArr = new int[]{i25, i27};
                                        f = f2;
                                    }
                                }
                            }
                            if (iArr == null) {
                                int i29 = length5 + 1 + i13;
                                int i30 = i29 / 2;
                                int i31 = i30 + 1;
                                if (2 * i31 < i29 + 2) {
                                    i30 = i31;
                                }
                                if (i30 < 2) {
                                    c2 = 0;
                                    c3 = 1;
                                    iArr = new int[]{2, 2};
                                } else {
                                    c2 = 0;
                                    c3 = 1;
                                }
                            } else {
                                c2 = 0;
                                c3 = 1;
                            }
                            if (iArr == null) {
                                throw new WriterException("Unable to fit message in columns");
                            }
                            int i32 = iArr[c2];
                            int i33 = iArr[c3];
                            int i34 = (i32 * i33) - i13;
                            int i35 = i34 > length5 + 1 ? (i34 - length5) - 1 : 0;
                            if (length5 + i13 + 1 > 929) {
                                throw new WriterException("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                            }
                            int i36 = length5 + i35 + 1;
                            StringBuilder sb2 = new StringBuilder(i36);
                            sb2.append((char) i36);
                            sb2.append(string);
                            for (int i37 = 0; i37 < i35; i37++) {
                                sb2.append((char) 900);
                            }
                            String string2 = sb2.toString();
                            int[][] iArr2 = f6c.e;
                            if (i12 >= 0 && i12 <= 8) {
                                char[] cArr = new char[i13];
                                int length6 = string2.length();
                                for (int i38 = 0; i38 < length6; i38++) {
                                    int i39 = i13 - 1;
                                    int iCharAt = (string2.charAt(i38) + cArr[i39]) % 929;
                                    while (i39 > 0) {
                                        cArr[i39] = (char) ((cArr[i39 - 1] + (929 - ((iArr2[i12][i39] * iCharAt) % 929))) % 929);
                                        i39--;
                                    }
                                    cArr[0] = (char) ((929 - ((iCharAt * iArr2[i12][0]) % 929)) % 929);
                                }
                                StringBuilder sb3 = new StringBuilder(i13);
                                for (int i40 = i13 - 1; i40 >= 0; i40--) {
                                    char c5 = cArr[i40];
                                    if (c5 != 0) {
                                        cArr[i40] = (char) (929 - c5);
                                    }
                                    sb3.append(cArr[i40]);
                                }
                                String string3 = sb3.toString();
                                pc0 pc0Var = new pc0();
                                pc0Var.d = new qc0[i33];
                                for (int i41 = 0; i41 < i33; i41++) {
                                    ((qc0[]) pc0Var.d)[i41] = new qc0(((i32 + 4) * 17) + 1);
                                }
                                pc0Var.c = i32 * 17;
                                pc0Var.b = i33;
                                pc0Var.a = -1;
                                String strConcat = string2.concat(string3);
                                int[][] iArr3 = yzb.k;
                                int i42 = 0;
                                for (int i43 = 0; i43 < i33; i43++) {
                                    int i44 = i43 % 3;
                                    pc0Var.a++;
                                    yzb.n(130728, 17, pc0Var.c());
                                    if (i44 == 0) {
                                        i4 = (i43 / 3) * 30;
                                        i2 = ((i33 - 1) / 3) + i4;
                                        i5 = i32 - 1;
                                    } else {
                                        if (i44 == 1) {
                                            i4 = (i43 / 3) * 30;
                                            int i45 = i33 - 1;
                                            i2 = (i12 * 3) + i4 + (i45 % 3);
                                            i5 = i45 / 3;
                                        } else {
                                            int i46 = (i43 / 3) * 30;
                                            i2 = (i32 - 1) + i46;
                                            i3 = (i12 * 3) + i46 + ((i33 - 1) % 3);
                                        }
                                        yzb.n(iArr3[i44][i2], 17, pc0Var.c());
                                        for (i6 = 0; i6 < i32; i6++) {
                                            yzb.n(iArr3[i44][strConcat.charAt(i42)], 17, pc0Var.c());
                                            i42++;
                                        }
                                        if (z) {
                                            yzb.n(260649, 1, pc0Var.c());
                                        } else {
                                            yzb.n(iArr3[i44][i3], 17, pc0Var.c());
                                            yzb.n(260649, 18, pc0Var.c());
                                        }
                                    }
                                    i3 = i5 + i4;
                                    yzb.n(iArr3[i44][i2], 17, pc0Var.c());
                                    while (i6 < i32) {
                                        yzb.n(iArr3[i44][strConcat.charAt(i42)], 17, pc0Var.c());
                                        i42++;
                                    }
                                    if (z) {
                                        yzb.n(260649, 1, pc0Var.c());
                                    } else {
                                        yzb.n(iArr3[i44][i3], 17, pc0Var.c());
                                        yzb.n(260649, 18, pc0Var.c());
                                    }
                                }
                                byte[][] bArrF = pc0Var.f(1, 4);
                                if (bArrF[0].length < bArrF.length) {
                                    bArrF = J(bArrF);
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                int length7 = 200 / bArrF[0].length;
                                int length8 = 200 / bArrF.length;
                                if (length7 >= length8) {
                                    length7 = length8;
                                }
                                if (length7 <= 1) {
                                    return D(bArrF, i11);
                                }
                                byte[][] bArrF2 = pc0Var.f(length7, length7 << 2);
                                if (z2) {
                                    bArrF2 = J(bArrF2);
                                }
                                return D(bArrF2, i11);
                            }
                            zg0.p(str2);
                        }
                    }
                } else {
                    zg0.p("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
                }
                return null;
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzpe.zzb());
            case 20:
                return Long.valueOf(zznu.zzv());
            case 21:
                return Integer.valueOf((int) zznu.zzl());
            case 22:
                return Integer.valueOf((int) zznu.zzo());
            default:
                return Boolean.valueOf(zzpl.zza());
        }
    }

    public /* synthetic */ ll4(int i2) {
        this.a = i2;
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
    }

    @Override // defpackage.mi2
    public void w(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, ul4 ul4Var, li2 li2Var) {
    }
}
