package com.facebook.hermes.intl;

import android.icu.text.DateFormat;
import android.icu.text.NumberingSystem;
import android.icu.text.SimpleDateFormat;
import android.icu.util.Calendar;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.bh7;
import defpackage.e94;
import defpackage.f94;
import defpackage.iw6;
import defpackage.kh5;
import defpackage.lh5;
import defpackage.ox2;
import defpackage.ph6;
import defpackage.te6;
import defpackage.xx5;
import defpackage.yk7;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@ox2
public class DateTimeFormat {
    public final ph6 a;
    public final xx5 b;
    public final xx5 c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IPlatformDateTimeFormatter$HourCycle f902i;
    public final IPlatformDateTimeFormatter$WeekDay j;
    public final IPlatformDateTimeFormatter$Era k;
    public final IPlatformDateTimeFormatter$Year l;
    public final IPlatformDateTimeFormatter$Month m;
    public final IPlatformDateTimeFormatter$Day n;
    public final IPlatformDateTimeFormatter$Hour o;
    public final IPlatformDateTimeFormatter$Minute p;
    public final IPlatformDateTimeFormatter$Second q;
    public final IPlatformDateTimeFormatter$TimeZoneName r;
    public final IPlatformDateTimeFormatter$DateStyle s;
    public final IPlatformDateTimeFormatter$TimeStyle t;
    public final String u;

    /* JADX WARN: Code duplicated, block: B:100:0x0392 A[Catch: ClassCastException -> 0x03a4, TryCatch #1 {ClassCastException -> 0x03a4, blocks: (B:76:0x032e, B:77:0x0344, B:79:0x034a, B:81:0x0352, B:93:0x036f, B:92:0x0368, B:94:0x0372, B:96:0x0380, B:97:0x0383, B:99:0x038f, B:100:0x0392, B:102:0x039e, B:103:0x03a1), top: B:212:0x032e }] */
    /* JADX WARN: Code duplicated, block: B:102:0x039e A[Catch: ClassCastException -> 0x03a4, TryCatch #1 {ClassCastException -> 0x03a4, blocks: (B:76:0x032e, B:77:0x0344, B:79:0x034a, B:81:0x0352, B:93:0x036f, B:92:0x0368, B:94:0x0372, B:96:0x0380, B:97:0x0383, B:99:0x038f, B:100:0x0392, B:102:0x039e, B:103:0x03a1), top: B:212:0x032e }] */
    /* JADX WARN: Code duplicated, block: B:103:0x03a1 A[Catch: ClassCastException -> 0x03a4, TRY_LEAVE, TryCatch #1 {ClassCastException -> 0x03a4, blocks: (B:76:0x032e, B:77:0x0344, B:79:0x034a, B:81:0x0352, B:93:0x036f, B:92:0x0368, B:94:0x0372, B:96:0x0380, B:97:0x0383, B:99:0x038f, B:100:0x0392, B:102:0x039e, B:103:0x03a1), top: B:212:0x032e }] */
    /* JADX WARN: Code duplicated, block: B:108:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:109:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:111:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:113:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:115:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:119:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:121:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:125:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:129:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:130:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:134:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:148:0x0480 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x0482  */
    /* JADX WARN: Code duplicated, block: B:150:0x0496  */
    /* JADX WARN: Code duplicated, block: B:152:0x049a  */
    /* JADX WARN: Code duplicated, block: B:153:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:156:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:158:0x04dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x04de  */
    /* JADX WARN: Code duplicated, block: B:168:0x0500  */
    /* JADX WARN: Code duplicated, block: B:170:0x0504  */
    /* JADX WARN: Code duplicated, block: B:181:0x0529  */
    /* JADX WARN: Code duplicated, block: B:185:0x0535  */
    /* JADX WARN: Code duplicated, block: B:186:0x053e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0550  */
    /* JADX WARN: Code duplicated, block: B:190:0x0571  */
    /* JADX WARN: Code duplicated, block: B:195:0x057e  */
    /* JADX WARN: Code duplicated, block: B:196:0x058c  */
    /* JADX WARN: Code duplicated, block: B:201:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:202:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:205:0x05c5 A[LOOP:4: B:66:0x01e8->B:205:0x05c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x0578 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x05ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b A[LOOP:2: B:28:0x0098->B:30:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0109  */
    /* JADX WARN: Code duplicated, block: B:49:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0163  */
    /* JADX WARN: Code duplicated, block: B:53:0x016b  */
    /* JADX WARN: Code duplicated, block: B:56:0x018e  */
    /* JADX WARN: Code duplicated, block: B:60:0x019e  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:75:0x032c  */
    /* JADX WARN: Code duplicated, block: B:79:0x034a A[Catch: ClassCastException -> 0x03a4, TryCatch #1 {ClassCastException -> 0x03a4, blocks: (B:76:0x032e, B:77:0x0344, B:79:0x034a, B:81:0x0352, B:93:0x036f, B:92:0x0368, B:94:0x0372, B:96:0x0380, B:97:0x0383, B:99:0x038f, B:100:0x0392, B:102:0x039e, B:103:0x03a1), top: B:212:0x032e }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0352 A[Catch: ClassCastException -> 0x03a4, TryCatch #1 {ClassCastException -> 0x03a4, blocks: (B:76:0x032e, B:77:0x0344, B:79:0x034a, B:81:0x0352, B:93:0x036f, B:92:0x0368, B:94:0x0372, B:96:0x0380, B:97:0x0383, B:99:0x038f, B:100:0x0392, B:102:0x039e, B:103:0x03a1), top: B:212:0x032e }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0355  */
    /* JADX WARN: Code duplicated, block: B:83:0x0357 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0358  */
    /* JADX WARN: Code duplicated, block: B:96:0x0380 A[Catch: ClassCastException -> 0x03a4, TryCatch #1 {ClassCastException -> 0x03a4, blocks: (B:76:0x032e, B:77:0x0344, B:79:0x034a, B:81:0x0352, B:93:0x036f, B:92:0x0368, B:94:0x0372, B:96:0x0380, B:97:0x0383, B:99:0x038f, B:100:0x0392, B:102:0x039e, B:103:0x03a1), top: B:212:0x032e }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0383 A[Catch: ClassCastException -> 0x03a4, TryCatch #1 {ClassCastException -> 0x03a4, blocks: (B:76:0x032e, B:77:0x0344, B:79:0x034a, B:81:0x0352, B:93:0x036f, B:92:0x0368, B:94:0x0372, B:96:0x0380, B:97:0x0383, B:99:0x038f, B:100:0x0392, B:102:0x039e, B:103:0x03a1), top: B:212:0x032e }] */
    /* JADX WARN: Code duplicated, block: B:99:0x038f A[Catch: ClassCastException -> 0x03a4, TryCatch #1 {ClassCastException -> 0x03a4, blocks: (B:76:0x032e, B:77:0x0344, B:79:0x034a, B:81:0x0352, B:93:0x036f, B:92:0x0368, B:94:0x0372, B:96:0x0380, B:97:0x0383, B:99:0x038f, B:100:0x0392, B:102:0x039e, B:103:0x03a1), top: B:212:0x032e }] */
    @ox2
    public DateTimeFormat(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        String str;
        Object objG;
        Object objG2;
        Object objG3;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z;
        Object objA;
        Object objA2;
        Object objA3;
        Object objA4;
        String string;
        String[] availableIDs;
        int length;
        int i2;
        String str6;
        int i3;
        String[] strArr;
        String id;
        boolean z2;
        String str7;
        String str8;
        Object objG4;
        IPlatformDateTimeFormatter$HourCycle iPlatformDateTimeFormatter$HourCycle;
        IPlatformDateTimeFormatter$HourCycle iPlatformDateTimeFormatter$HourCycle2;
        int i4;
        String pattern;
        StringBuilder sb;
        boolean z3;
        String string2;
        char cCharAt;
        ph6 ph6Var;
        xx5 xx5Var;
        String str9;
        String str10;
        IPlatformDateTimeFormatter$HourCycle iPlatformDateTimeFormatter$HourCycle3;
        IPlatformDateTimeFormatter$DateStyle iPlatformDateTimeFormatter$DateStyle;
        IPlatformDateTimeFormatter$TimeStyle iPlatformDateTimeFormatter$TimeStyle;
        StringBuilder sb2;
        IPlatformDateTimeFormatter$DateStyle iPlatformDateTimeFormatter$DateStyle2;
        String localizedPattern;
        HashMap mapB;
        int i5;
        char c;
        String str11;
        String string3;
        Calendar calendar;
        String str12;
        String str13;
        String[] strArr2;
        int i6;
        lh5 lh5Var = f94.e;
        this.b = null;
        this.c = null;
        this.u = null;
        ph6 ph6Var2 = new ph6(9, false);
        ph6Var2.b = null;
        this.a = ph6Var2;
        String str14 = DownloadCommon.DOWNLOAD_REPORT_CANCEL;
        String str15 = "nu";
        List listAsList = Arrays.asList(DownloadCommon.DOWNLOAD_REPORT_CANCEL, "nu", "hc");
        if (!(map instanceof HashMap)) {
            throw new JSRangeErrorException("Invalid options object !");
        }
        String[] strArr3 = {"weekday", "year", "month", "day"};
        boolean z4 = true;
        for (int i7 = 0; i7 < 4; i7++) {
            if (!(f94.a(map, strArr3[i7]) instanceof lh5)) {
                z4 = false;
            }
        }
        String[] strArr4 = {"hour", "minute", "second"};
        for (int i8 = 0; i8 < 3; i8++) {
            if (!(f94.a(map, strArr4[i8]) instanceof lh5)) {
                z4 = false;
            }
        }
        if (f94.a(map, "dateStyle") instanceof lh5) {
            str = "dateStyle";
            if (!(f94.a(map, "timeStyle") instanceof lh5)) {
            }
            if (z4) {
                strArr2 = new String[]{"year", "month", "day"};
                for (i6 = 0; i6 < 3; i6++) {
                    ((HashMap) map).put(strArr2[i6], "numeric");
                }
            }
            HashMap map2 = new HashMap();
            OptionHelpers$OptionType optionHelpers$OptionType = OptionHelpers$OptionType.STRING;
            map2.put("localeMatcher", te6.G(map, "localeMatcher", optionHelpers$OptionType, bh7.a, "best fit"));
            objG = te6.G(map, "calendar", optionHelpers$OptionType, lh5Var, lh5Var);
            if (!(objG instanceof lh5)) {
                str13 = (String) objG;
                if (!e94.B(str13.length() - 1, str13)) {
                    throw new JSRangeErrorException("Invalid calendar option !");
                }
            }
            map2.put(DownloadCommon.DOWNLOAD_REPORT_CANCEL, objG);
            objG2 = te6.G(map, "numberingSystem", optionHelpers$OptionType, lh5Var, lh5Var);
            if (!(objG2 instanceof lh5)) {
                str12 = (String) objG2;
                if (!e94.B(str12.length() - 1, str12)) {
                    throw new JSRangeErrorException("Invalid numbering system !");
                }
            }
            map2.put("nu", objG2);
            objG3 = te6.G(map, "hour12", OptionHelpers$OptionType.BOOLEAN, lh5Var, lh5Var);
            str2 = "numeric";
            str3 = "h23";
            str4 = "weekday";
            str5 = "h24";
            z = objG3 instanceof lh5;
            map2.put("hc", z ? te6.G(map, "hourCycle", optionHelpers$OptionType, new String[]{"h11", "h12", "h23", "h24"}, lh5Var) : f94.f);
            HashMap mapS = yk7.S(list, map2, listAsList);
            xx5 xx5Var2 = (xx5) mapS.get("locale");
            this.b = xx5Var2;
            xx5Var2.a();
            this.c = new xx5(xx5Var2.a);
            objA = f94.a(mapS, DownloadCommon.DOWNLOAD_REPORT_CANCEL);
            if (objA instanceof kh5) {
                this.d = true;
                xx5 xx5Var3 = this.b;
                xx5Var3.a();
                String type = DateFormat.getDateInstance(3, xx5Var3.a).getCalendar().getType();
                HashMap map3 = (HashMap) a.d;
                this.e = map3.containsKey(type) ? (String) map3.get(type) : type;
            } else {
                this.d = false;
                this.e = (String) objA;
            }
            objA2 = f94.a(mapS, "nu");
            if (objA2 instanceof kh5) {
                this.f = true;
                xx5 xx5Var4 = this.b;
                xx5Var4.a();
                this.g = NumberingSystem.getInstance(xx5Var4.a).getName();
            } else {
                this.f = false;
                this.g = (String) objA2;
            }
            objA3 = f94.a(mapS, "hc");
            objA4 = f94.a(map, "timeZone");
            if (objA4 instanceof lh5) {
                xx5 xx5Var5 = this.b;
                xx5Var5.a();
                id = Calendar.getInstance(xx5Var5.a).getTimeZone().getID();
            } else {
                string = objA4.toString();
                availableIDs = TimeZone.getAvailableIDs();
                length = availableIDs.length;
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                        throw new JSRangeErrorException("Invalid timezone name!");
                    }
                    str6 = availableIDs[i2];
                    i3 = i2;
                    strArr = availableIDs;
                    if (a(str6).equals(a(string))) {
                        id = str6;
                        break;
                    }
                    str2 = str2;
                    str15 = str15;
                    str5 = str5;
                    i2 = i3 + 1;
                    str3 = str3;
                    availableIDs = strArr;
                    str4 = str4;
                    str14 = str14;
                    z = z;
                }
            }
            this.u = id;
            OptionHelpers$OptionType optionHelpers$OptionType2 = OptionHelpers$OptionType.STRING;
            z2 = z;
            str7 = str15;
            str8 = str14;
            this.j = (IPlatformDateTimeFormatter$WeekDay) te6.A0(IPlatformDateTimeFormatter$WeekDay.class, te6.G(map, str4, optionHelpers$OptionType2, new String[]{"long", "short", "narrow"}, lh5Var));
            this.k = (IPlatformDateTimeFormatter$Era) te6.A0(IPlatformDateTimeFormatter$Era.class, te6.G(map, "era", optionHelpers$OptionType2, new String[]{"long", "short", "narrow"}, lh5Var));
            String str16 = str2;
            String str17 = str5;
            String str18 = str3;
            this.l = (IPlatformDateTimeFormatter$Year) te6.A0(IPlatformDateTimeFormatter$Year.class, te6.G(map, "year", optionHelpers$OptionType2, new String[]{str16, "2-digit"}, lh5Var));
            this.m = (IPlatformDateTimeFormatter$Month) te6.A0(IPlatformDateTimeFormatter$Month.class, te6.G(map, "month", optionHelpers$OptionType2, new String[]{str16, "2-digit", "long", "short", "narrow"}, lh5Var));
            this.n = (IPlatformDateTimeFormatter$Day) te6.A0(IPlatformDateTimeFormatter$Day.class, te6.G(map, "day", optionHelpers$OptionType2, new String[]{str16, "2-digit"}, lh5Var));
            objG4 = te6.G(map, "hour", optionHelpers$OptionType2, new String[]{str16, "2-digit"}, lh5Var);
            this.o = (IPlatformDateTimeFormatter$Hour) te6.A0(IPlatformDateTimeFormatter$Hour.class, objG4);
            this.p = (IPlatformDateTimeFormatter$Minute) te6.A0(IPlatformDateTimeFormatter$Minute.class, te6.G(map, "minute", optionHelpers$OptionType2, new String[]{str16, "2-digit"}, lh5Var));
            this.q = (IPlatformDateTimeFormatter$Second) te6.A0(IPlatformDateTimeFormatter$Second.class, te6.G(map, "second", optionHelpers$OptionType2, new String[]{str16, "2-digit"}, lh5Var));
            this.r = (IPlatformDateTimeFormatter$TimeZoneName) te6.A0(IPlatformDateTimeFormatter$TimeZoneName.class, te6.G(map, "timeZoneName", optionHelpers$OptionType2, new String[]{"long", "longOffset", "longGeneric", "short", "shortOffset", "shortGeneric"}, lh5Var));
            this.s = (IPlatformDateTimeFormatter$DateStyle) te6.A0(IPlatformDateTimeFormatter$DateStyle.class, te6.G(map, str, optionHelpers$OptionType2, new String[]{"full", "long", "medium", "short"}, lh5Var));
            Object objG5 = te6.G(map, "timeStyle", optionHelpers$OptionType2, new String[]{"full", "long", "medium", "short"}, lh5Var);
            this.t = (IPlatformDateTimeFormatter$TimeStyle) te6.A0(IPlatformDateTimeFormatter$TimeStyle.class, objG5);
            if ((objG4 instanceof lh5) || !(objG5 instanceof lh5)) {
                xx5 xx5Var6 = this.b;
                try {
                    xx5Var6.a();
                    pattern = ((SimpleDateFormat) DateFormat.getTimeInstance(0, xx5Var6.a)).toPattern();
                    sb = new StringBuilder();
                    z3 = false;
                    for (i4 = 0; i4 < pattern.length(); i4++) {
                        cCharAt = pattern.charAt(i4);
                        if (cCharAt == '\'') {
                            z3 = !z3;
                        } else if (z3 && ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= 'a' && cCharAt <= 'z'))) {
                            sb.append(pattern.charAt(i4));
                        }
                    }
                    string2 = sb.toString();
                    if (string2.contains(String.valueOf('h'))) {
                        iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H12;
                    } else if (string2.contains(String.valueOf('K'))) {
                        iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H11;
                    } else if (string2.contains(String.valueOf('H'))) {
                        iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H23;
                    } else {
                        iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H24;
                    }
                } catch (ClassCastException unused) {
                    iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H24;
                }
                if (objA3 instanceof kh5) {
                    iPlatformDateTimeFormatter$HourCycle2 = iPlatformDateTimeFormatter$HourCycle;
                } else {
                    iPlatformDateTimeFormatter$HourCycle2 = (IPlatformDateTimeFormatter$HourCycle) te6.A0(IPlatformDateTimeFormatter$HourCycle.class, objA3);
                }
                if (!z2) {
                    if (((Boolean) objG3).booleanValue()) {
                        iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H11;
                        if (iPlatformDateTimeFormatter$HourCycle != iPlatformDateTimeFormatter$HourCycle2 && iPlatformDateTimeFormatter$HourCycle != IPlatformDateTimeFormatter$HourCycle.H23) {
                            iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H12;
                        }
                    } else if (iPlatformDateTimeFormatter$HourCycle != IPlatformDateTimeFormatter$HourCycle.H11 || iPlatformDateTimeFormatter$HourCycle == IPlatformDateTimeFormatter$HourCycle.H23) {
                        iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H23;
                    } else {
                        iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H24;
                    }
                }
                this.f902i = iPlatformDateTimeFormatter$HourCycle2;
            } else {
                this.f902i = IPlatformDateTimeFormatter$HourCycle.UNDEFINED;
            }
            this.f901h = objG3;
            ph6Var = this.a;
            xx5Var = this.b;
            if (this.d) {
                str9 = "";
            } else {
                str9 = this.e;
            }
            str10 = this.f ? "" : this.g;
            IPlatformDateTimeFormatter$WeekDay iPlatformDateTimeFormatter$WeekDay = this.j;
            IPlatformDateTimeFormatter$Era iPlatformDateTimeFormatter$Era = this.k;
            IPlatformDateTimeFormatter$Year iPlatformDateTimeFormatter$Year = this.l;
            IPlatformDateTimeFormatter$Month iPlatformDateTimeFormatter$Month = this.m;
            IPlatformDateTimeFormatter$Day iPlatformDateTimeFormatter$Day = this.n;
            IPlatformDateTimeFormatter$Hour iPlatformDateTimeFormatter$Hour = this.o;
            IPlatformDateTimeFormatter$Minute iPlatformDateTimeFormatter$Minute = this.p;
            IPlatformDateTimeFormatter$Second iPlatformDateTimeFormatter$Second = this.q;
            IPlatformDateTimeFormatter$TimeZoneName iPlatformDateTimeFormatter$TimeZoneName = this.r;
            iPlatformDateTimeFormatter$HourCycle3 = this.f902i;
            String str19 = this.u;
            iPlatformDateTimeFormatter$DateStyle = this.s;
            iPlatformDateTimeFormatter$TimeStyle = this.t;
            sb2 = new StringBuilder();
            iPlatformDateTimeFormatter$DateStyle2 = IPlatformDateTimeFormatter$DateStyle.UNDEFINED;
            if (iPlatformDateTimeFormatter$DateStyle == iPlatformDateTimeFormatter$DateStyle2 || iPlatformDateTimeFormatter$TimeStyle != IPlatformDateTimeFormatter$TimeStyle.UNDEFINED) {
                if (iPlatformDateTimeFormatter$DateStyle == iPlatformDateTimeFormatter$DateStyle2) {
                    int iO = ph6.o(iPlatformDateTimeFormatter$TimeStyle);
                    xx5Var.a();
                    localizedPattern = ((SimpleDateFormat) DateFormat.getTimeInstance(iO, xx5Var.a)).toLocalizedPattern();
                } else if (iPlatformDateTimeFormatter$TimeStyle == IPlatformDateTimeFormatter$TimeStyle.UNDEFINED) {
                    int iN = ph6.n(iPlatformDateTimeFormatter$DateStyle);
                    xx5Var.a();
                    localizedPattern = ((SimpleDateFormat) DateFormat.getDateInstance(iN, xx5Var.a)).toLocalizedPattern();
                } else {
                    int iN2 = ph6.n(iPlatformDateTimeFormatter$DateStyle);
                    int iO2 = ph6.o(iPlatformDateTimeFormatter$TimeStyle);
                    xx5Var.a();
                    localizedPattern = ((SimpleDateFormat) DateFormat.getDateTimeInstance(iN2, iO2, xx5Var.a)).toLocalizedPattern();
                }
                sb2.append(localizedPattern);
                mapB = xx5Var.b();
                if (mapB.containsKey("hc")) {
                    str11 = (String) mapB.get("hc");
                    if (str11 != "h11" || str11 == "h12") {
                        ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
                    } else if (str11 == str18 || str11 == str17) {
                        ph6.h(sb2, new char[]{'h', 'H', 'K'}, 'k');
                    }
                }
                if (iPlatformDateTimeFormatter$HourCycle3 != IPlatformDateTimeFormatter$HourCycle.H11 || iPlatformDateTimeFormatter$HourCycle3 == IPlatformDateTimeFormatter$HourCycle.H12) {
                    i5 = 3;
                    c = 'h';
                    ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
                } else {
                    if (iPlatformDateTimeFormatter$HourCycle3 == IPlatformDateTimeFormatter$HourCycle.H23 || iPlatformDateTimeFormatter$HourCycle3 == IPlatformDateTimeFormatter$HourCycle.H24) {
                        i5 = 3;
                        ph6.h(sb2, new char[]{'h', 'H', 'K'}, 'k');
                    } else {
                        i5 = 3;
                    }
                    c = 'h';
                }
                if (!z2 && !(objG3 instanceof kh5)) {
                    if (((Boolean) objG3).booleanValue()) {
                        char[] cArr = new char[i5];
                        // fill-array-data instruction
                        cArr[0] = 'H';
                        cArr[1] = 'K';
                        cArr[2] = 'k';
                        ph6.h(sb2, cArr, c);
                    } else {
                        char[] cArr2 = new char[i5];
                        // fill-array-data instruction
                        cArr2[0] = 'h';
                        cArr2[1] = 'H';
                        cArr2[2] = 'K';
                        ph6.h(sb2, cArr2, 'k');
                    }
                }
            } else {
                sb2.append(iPlatformDateTimeFormatter$WeekDay.getSkeleonSymbol());
                sb2.append(iPlatformDateTimeFormatter$Era.getSkeleonSymbol());
                sb2.append(iPlatformDateTimeFormatter$Year.getSkeleonSymbol());
                sb2.append(iPlatformDateTimeFormatter$Month.getSkeleonSymbol());
                sb2.append(iPlatformDateTimeFormatter$Day.getSkeleonSymbol());
                if (iPlatformDateTimeFormatter$HourCycle3 == IPlatformDateTimeFormatter$HourCycle.H11 || iPlatformDateTimeFormatter$HourCycle3 == IPlatformDateTimeFormatter$HourCycle.H12) {
                    sb2.append(iPlatformDateTimeFormatter$Hour.getSkeleonSymbol12());
                } else {
                    sb2.append(iPlatformDateTimeFormatter$Hour.getSkeleonSymbol24());
                }
                sb2.append(iPlatformDateTimeFormatter$Minute.getSkeleonSymbol());
                sb2.append(iPlatformDateTimeFormatter$Second.getSkeleonSymbol());
                sb2.append(iPlatformDateTimeFormatter$TimeZoneName.getSkeleonSymbol());
            }
            string3 = sb2.toString();
            if (str9.isEmpty()) {
                calendar = null;
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str9);
                xx5Var.a();
                xx5 xx5Var7 = new xx5(xx5Var.a);
                xx5Var7.c(str8, arrayList);
                xx5Var7.a();
                calendar = Calendar.getInstance(xx5Var7.a);
            }
            if (!str10.isEmpty()) {
                try {
                    if (NumberingSystem.getInstanceByName(str10) != null) {
                        throw new JSRangeErrorException("Invalid numbering system: ".concat(str10));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(str10);
                    xx5Var.c(str7, arrayList2);
                } catch (RuntimeException unused2) {
                    throw new JSRangeErrorException("Invalid numbering system: ".concat(str10));
                }
            }
            if (calendar != null) {
                xx5Var.a();
                ph6Var.b = DateFormat.getPatternInstance(calendar, string3, xx5Var.a);
            } else {
                xx5Var.a();
                ph6Var.b = DateFormat.getPatternInstance(string3, xx5Var.a);
            }
            ((DateFormat) ph6Var.b).setTimeZone(android.icu.util.TimeZone.getTimeZone(str19));
        }
        str = "dateStyle";
        z4 = false;
        if (z4) {
            strArr2 = new String[]{"year", "month", "day"};
            while (i6 < 3) {
                ((HashMap) map).put(strArr2[i6], "numeric");
            }
        }
        HashMap map4 = new HashMap();
        OptionHelpers$OptionType optionHelpers$OptionType3 = OptionHelpers$OptionType.STRING;
        map4.put("localeMatcher", te6.G(map, "localeMatcher", optionHelpers$OptionType3, bh7.a, "best fit"));
        objG = te6.G(map, "calendar", optionHelpers$OptionType3, lh5Var, lh5Var);
        if (!(objG instanceof lh5)) {
            str13 = (String) objG;
            if (!e94.B(str13.length() - 1, str13)) {
                throw new JSRangeErrorException("Invalid calendar option !");
            }
        }
        map4.put(DownloadCommon.DOWNLOAD_REPORT_CANCEL, objG);
        objG2 = te6.G(map, "numberingSystem", optionHelpers$OptionType3, lh5Var, lh5Var);
        if (!(objG2 instanceof lh5)) {
            str12 = (String) objG2;
            if (!e94.B(str12.length() - 1, str12)) {
                throw new JSRangeErrorException("Invalid numbering system !");
            }
        }
        map4.put("nu", objG2);
        objG3 = te6.G(map, "hour12", OptionHelpers$OptionType.BOOLEAN, lh5Var, lh5Var);
        str2 = "numeric";
        str3 = "h23";
        str4 = "weekday";
        str5 = "h24";
        z = objG3 instanceof lh5;
        map4.put("hc", z ? te6.G(map, "hourCycle", optionHelpers$OptionType3, new String[]{"h11", "h12", "h23", "h24"}, lh5Var) : f94.f);
        HashMap mapS2 = yk7.S(list, map4, listAsList);
        xx5 xx5Var8 = (xx5) mapS2.get("locale");
        this.b = xx5Var8;
        xx5Var8.a();
        this.c = new xx5(xx5Var8.a);
        objA = f94.a(mapS2, DownloadCommon.DOWNLOAD_REPORT_CANCEL);
        if (objA instanceof kh5) {
            this.d = false;
            this.e = (String) objA;
        } else {
            this.d = true;
            xx5 xx5Var9 = this.b;
            xx5Var9.a();
            String type2 = DateFormat.getDateInstance(3, xx5Var9.a).getCalendar().getType();
            HashMap map5 = (HashMap) a.d;
            this.e = map5.containsKey(type2) ? (String) map5.get(type2) : type2;
        }
        objA2 = f94.a(mapS2, "nu");
        if (objA2 instanceof kh5) {
            this.f = false;
            this.g = (String) objA2;
        } else {
            this.f = true;
            xx5 xx5Var10 = this.b;
            xx5Var10.a();
            this.g = NumberingSystem.getInstance(xx5Var10.a).getName();
        }
        objA3 = f94.a(mapS2, "hc");
        objA4 = f94.a(map, "timeZone");
        if (objA4 instanceof lh5) {
            xx5 xx5Var11 = this.b;
            xx5Var11.a();
            id = Calendar.getInstance(xx5Var11.a).getTimeZone().getID();
        } else {
            string = objA4.toString();
            availableIDs = TimeZone.getAvailableIDs();
            length = availableIDs.length;
            i2 = 0;
            while (true) {
                if (i2 < length) {
                    throw new JSRangeErrorException("Invalid timezone name!");
                }
                str6 = availableIDs[i2];
                i3 = i2;
                strArr = availableIDs;
                if (a(str6).equals(a(string))) {
                    id = str6;
                    break;
                }
                str2 = str2;
                str15 = str15;
                str5 = str5;
                i2 = i3 + 1;
                str3 = str3;
                availableIDs = strArr;
                str4 = str4;
                str14 = str14;
                z = z;
            }
        }
        this.u = id;
        OptionHelpers$OptionType optionHelpers$OptionType4 = OptionHelpers$OptionType.STRING;
        z2 = z;
        str7 = str15;
        str8 = str14;
        this.j = (IPlatformDateTimeFormatter$WeekDay) te6.A0(IPlatformDateTimeFormatter$WeekDay.class, te6.G(map, str4, optionHelpers$OptionType4, new String[]{"long", "short", "narrow"}, lh5Var));
        this.k = (IPlatformDateTimeFormatter$Era) te6.A0(IPlatformDateTimeFormatter$Era.class, te6.G(map, "era", optionHelpers$OptionType4, new String[]{"long", "short", "narrow"}, lh5Var));
        String str110 = str2;
        String str111 = str5;
        String str112 = str3;
        this.l = (IPlatformDateTimeFormatter$Year) te6.A0(IPlatformDateTimeFormatter$Year.class, te6.G(map, "year", optionHelpers$OptionType4, new String[]{str110, "2-digit"}, lh5Var));
        this.m = (IPlatformDateTimeFormatter$Month) te6.A0(IPlatformDateTimeFormatter$Month.class, te6.G(map, "month", optionHelpers$OptionType4, new String[]{str110, "2-digit", "long", "short", "narrow"}, lh5Var));
        this.n = (IPlatformDateTimeFormatter$Day) te6.A0(IPlatformDateTimeFormatter$Day.class, te6.G(map, "day", optionHelpers$OptionType4, new String[]{str110, "2-digit"}, lh5Var));
        objG4 = te6.G(map, "hour", optionHelpers$OptionType4, new String[]{str110, "2-digit"}, lh5Var);
        this.o = (IPlatformDateTimeFormatter$Hour) te6.A0(IPlatformDateTimeFormatter$Hour.class, objG4);
        this.p = (IPlatformDateTimeFormatter$Minute) te6.A0(IPlatformDateTimeFormatter$Minute.class, te6.G(map, "minute", optionHelpers$OptionType4, new String[]{str110, "2-digit"}, lh5Var));
        this.q = (IPlatformDateTimeFormatter$Second) te6.A0(IPlatformDateTimeFormatter$Second.class, te6.G(map, "second", optionHelpers$OptionType4, new String[]{str110, "2-digit"}, lh5Var));
        this.r = (IPlatformDateTimeFormatter$TimeZoneName) te6.A0(IPlatformDateTimeFormatter$TimeZoneName.class, te6.G(map, "timeZoneName", optionHelpers$OptionType4, new String[]{"long", "longOffset", "longGeneric", "short", "shortOffset", "shortGeneric"}, lh5Var));
        this.s = (IPlatformDateTimeFormatter$DateStyle) te6.A0(IPlatformDateTimeFormatter$DateStyle.class, te6.G(map, str, optionHelpers$OptionType4, new String[]{"full", "long", "medium", "short"}, lh5Var));
        Object objG6 = te6.G(map, "timeStyle", optionHelpers$OptionType4, new String[]{"full", "long", "medium", "short"}, lh5Var);
        this.t = (IPlatformDateTimeFormatter$TimeStyle) te6.A0(IPlatformDateTimeFormatter$TimeStyle.class, objG6);
        if (objG4 instanceof lh5) {
            xx5 xx5Var12 = this.b;
            xx5Var12.a();
            pattern = ((SimpleDateFormat) DateFormat.getTimeInstance(0, xx5Var12.a)).toPattern();
            sb = new StringBuilder();
            z3 = false;
            while (i4 < pattern.length()) {
                cCharAt = pattern.charAt(i4);
                if (cCharAt == '\'') {
                    z3 = !z3;
                } else if (z3) {
                    sb.append(pattern.charAt(i4));
                }
            }
            string2 = sb.toString();
            if (string2.contains(String.valueOf('h'))) {
                iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H12;
            } else if (string2.contains(String.valueOf('K'))) {
                iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H11;
            } else if (string2.contains(String.valueOf('H'))) {
                iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H23;
            } else {
                iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H24;
            }
            if (objA3 instanceof kh5) {
                iPlatformDateTimeFormatter$HourCycle2 = iPlatformDateTimeFormatter$HourCycle;
            } else {
                iPlatformDateTimeFormatter$HourCycle2 = (IPlatformDateTimeFormatter$HourCycle) te6.A0(IPlatformDateTimeFormatter$HourCycle.class, objA3);
            }
            if (!z2) {
                if (((Boolean) objG3).booleanValue()) {
                    iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H11;
                    if (iPlatformDateTimeFormatter$HourCycle != iPlatformDateTimeFormatter$HourCycle2) {
                        iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H12;
                    }
                } else if (iPlatformDateTimeFormatter$HourCycle != IPlatformDateTimeFormatter$HourCycle.H11) {
                    iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H23;
                } else {
                    iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H23;
                }
            }
            this.f902i = iPlatformDateTimeFormatter$HourCycle2;
        } else {
            xx5 xx5Var13 = this.b;
            xx5Var13.a();
            pattern = ((SimpleDateFormat) DateFormat.getTimeInstance(0, xx5Var13.a)).toPattern();
            sb = new StringBuilder();
            z3 = false;
            while (i4 < pattern.length()) {
                cCharAt = pattern.charAt(i4);
                if (cCharAt == '\'') {
                    z3 = !z3;
                } else if (z3) {
                    sb.append(pattern.charAt(i4));
                }
            }
            string2 = sb.toString();
            if (string2.contains(String.valueOf('h'))) {
                iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H12;
            } else if (string2.contains(String.valueOf('K'))) {
                iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H11;
            } else if (string2.contains(String.valueOf('H'))) {
                iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H23;
            } else {
                iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.H24;
            }
            if (objA3 instanceof kh5) {
                iPlatformDateTimeFormatter$HourCycle2 = iPlatformDateTimeFormatter$HourCycle;
            } else {
                iPlatformDateTimeFormatter$HourCycle2 = (IPlatformDateTimeFormatter$HourCycle) te6.A0(IPlatformDateTimeFormatter$HourCycle.class, objA3);
            }
            if (!z2) {
                if (((Boolean) objG3).booleanValue()) {
                    iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H11;
                    if (iPlatformDateTimeFormatter$HourCycle != iPlatformDateTimeFormatter$HourCycle2) {
                        iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H12;
                    }
                } else if (iPlatformDateTimeFormatter$HourCycle != IPlatformDateTimeFormatter$HourCycle.H11) {
                    iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H23;
                } else {
                    iPlatformDateTimeFormatter$HourCycle2 = IPlatformDateTimeFormatter$HourCycle.H23;
                }
            }
            this.f902i = iPlatformDateTimeFormatter$HourCycle2;
        }
        this.f901h = objG3;
        ph6Var = this.a;
        xx5Var = this.b;
        if (this.d) {
            str9 = "";
        } else {
            str9 = this.e;
        }
        if (this.f) {
        }
        IPlatformDateTimeFormatter$WeekDay iPlatformDateTimeFormatter$WeekDay2 = this.j;
        IPlatformDateTimeFormatter$Era iPlatformDateTimeFormatter$Era2 = this.k;
        IPlatformDateTimeFormatter$Year iPlatformDateTimeFormatter$Year2 = this.l;
        IPlatformDateTimeFormatter$Month iPlatformDateTimeFormatter$Month2 = this.m;
        IPlatformDateTimeFormatter$Day iPlatformDateTimeFormatter$Day2 = this.n;
        IPlatformDateTimeFormatter$Hour iPlatformDateTimeFormatter$Hour2 = this.o;
        IPlatformDateTimeFormatter$Minute iPlatformDateTimeFormatter$Minute2 = this.p;
        IPlatformDateTimeFormatter$Second iPlatformDateTimeFormatter$Second2 = this.q;
        IPlatformDateTimeFormatter$TimeZoneName iPlatformDateTimeFormatter$TimeZoneName2 = this.r;
        iPlatformDateTimeFormatter$HourCycle3 = this.f902i;
        String str113 = this.u;
        iPlatformDateTimeFormatter$DateStyle = this.s;
        iPlatformDateTimeFormatter$TimeStyle = this.t;
        sb2 = new StringBuilder();
        iPlatformDateTimeFormatter$DateStyle2 = IPlatformDateTimeFormatter$DateStyle.UNDEFINED;
        if (iPlatformDateTimeFormatter$DateStyle == iPlatformDateTimeFormatter$DateStyle2) {
            if (iPlatformDateTimeFormatter$DateStyle == iPlatformDateTimeFormatter$DateStyle2) {
                int iO3 = ph6.o(iPlatformDateTimeFormatter$TimeStyle);
                xx5Var.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getTimeInstance(iO3, xx5Var.a)).toLocalizedPattern();
            } else if (iPlatformDateTimeFormatter$TimeStyle == IPlatformDateTimeFormatter$TimeStyle.UNDEFINED) {
                int iN3 = ph6.n(iPlatformDateTimeFormatter$DateStyle);
                xx5Var.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getDateInstance(iN3, xx5Var.a)).toLocalizedPattern();
            } else {
                int iN4 = ph6.n(iPlatformDateTimeFormatter$DateStyle);
                int iO4 = ph6.o(iPlatformDateTimeFormatter$TimeStyle);
                xx5Var.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getDateTimeInstance(iN4, iO4, xx5Var.a)).toLocalizedPattern();
            }
            sb2.append(localizedPattern);
            mapB = xx5Var.b();
            if (mapB.containsKey("hc")) {
                str11 = (String) mapB.get("hc");
                if (str11 != "h11") {
                    ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
                } else {
                    ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
                }
            }
            if (iPlatformDateTimeFormatter$HourCycle3 != IPlatformDateTimeFormatter$HourCycle.H11) {
                i5 = 3;
                c = 'h';
                ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
            } else {
                i5 = 3;
                c = 'h';
                ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
            }
            if (!z2) {
                if (((Boolean) objG3).booleanValue()) {
                    char[] cArr3 = new char[i5];
                    // fill-array-data instruction
                    cArr3[0] = 'H';
                    cArr3[1] = 'K';
                    cArr3[2] = 'k';
                    ph6.h(sb2, cArr3, c);
                } else {
                    char[] cArr4 = new char[i5];
                    // fill-array-data instruction
                    cArr4[0] = 'h';
                    cArr4[1] = 'H';
                    cArr4[2] = 'K';
                    ph6.h(sb2, cArr4, 'k');
                }
            }
        } else {
            if (iPlatformDateTimeFormatter$DateStyle == iPlatformDateTimeFormatter$DateStyle2) {
                int iO5 = ph6.o(iPlatformDateTimeFormatter$TimeStyle);
                xx5Var.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getTimeInstance(iO5, xx5Var.a)).toLocalizedPattern();
            } else if (iPlatformDateTimeFormatter$TimeStyle == IPlatformDateTimeFormatter$TimeStyle.UNDEFINED) {
                int iN5 = ph6.n(iPlatformDateTimeFormatter$DateStyle);
                xx5Var.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getDateInstance(iN5, xx5Var.a)).toLocalizedPattern();
            } else {
                int iN6 = ph6.n(iPlatformDateTimeFormatter$DateStyle);
                int iO6 = ph6.o(iPlatformDateTimeFormatter$TimeStyle);
                xx5Var.a();
                localizedPattern = ((SimpleDateFormat) DateFormat.getDateTimeInstance(iN6, iO6, xx5Var.a)).toLocalizedPattern();
            }
            sb2.append(localizedPattern);
            mapB = xx5Var.b();
            if (mapB.containsKey("hc")) {
                str11 = (String) mapB.get("hc");
                if (str11 != "h11") {
                    ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
                } else {
                    ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
                }
            }
            if (iPlatformDateTimeFormatter$HourCycle3 != IPlatformDateTimeFormatter$HourCycle.H11) {
                i5 = 3;
                c = 'h';
                ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
            } else {
                i5 = 3;
                c = 'h';
                ph6.h(sb2, new char[]{'H', 'K', 'k'}, 'h');
            }
            if (!z2) {
                if (((Boolean) objG3).booleanValue()) {
                    char[] cArr5 = new char[i5];
                    // fill-array-data instruction
                    cArr5[0] = 'H';
                    cArr5[1] = 'K';
                    cArr5[2] = 'k';
                    ph6.h(sb2, cArr5, c);
                } else {
                    char[] cArr6 = new char[i5];
                    // fill-array-data instruction
                    cArr6[0] = 'h';
                    cArr6[1] = 'H';
                    cArr6[2] = 'K';
                    ph6.h(sb2, cArr6, 'k');
                }
            }
        }
        string3 = sb2.toString();
        if (str9.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(str9);
            xx5Var.a();
            xx5 xx5Var14 = new xx5(xx5Var.a);
            xx5Var14.c(str8, arrayList3);
            xx5Var14.a();
            calendar = Calendar.getInstance(xx5Var14.a);
        } else {
            calendar = null;
        }
        if (!str10.isEmpty()) {
            if (NumberingSystem.getInstanceByName(str10) != null) {
                throw new JSRangeErrorException("Invalid numbering system: ".concat(str10));
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(str10);
            xx5Var.c(str7, arrayList4);
        }
        if (calendar != null) {
            xx5Var.a();
            ph6Var.b = DateFormat.getPatternInstance(calendar, string3, xx5Var.a);
        } else {
            xx5Var.a();
            ph6Var.b = DateFormat.getPatternInstance(string3, xx5Var.a);
        }
        ((DateFormat) ph6Var.b).setTimeZone(android.icu.util.TimeZone.getTimeZone(str113));
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 'A' || cCharAt > 'Z') {
                sb.append(cCharAt);
            } else {
                sb.append((char) (cCharAt + ' '));
            }
        }
        return sb.toString();
    }

    @ox2
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        String str = (String) te6.G(map, "localeMatcher", OptionHelpers$OptionType.STRING, bh7.a, "best fit");
        String[] strArr = new String[list.size()];
        return str.equals("best fit") ? Arrays.asList(iw6.k((String[]) list.toArray(strArr))) : Arrays.asList(iw6.I((String[]) list.toArray(strArr)));
    }

    @ox2
    public String format(double d) throws JSRangeErrorException {
        return ((DateFormat) this.a.b).format(new Date((long) d));
    }

    @ox2
    public List<Map<String, String>> formatToParts(double d) throws JSRangeErrorException {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator toCharacterIterator = ((DateFormat) this.a.b).formatToCharacterIterator(Double.valueOf(d));
        StringBuilder sb = new StringBuilder();
        for (char cFirst = toCharacterIterator.first(); cFirst != 65535; cFirst = toCharacterIterator.next()) {
            sb.append(cFirst);
            if (toCharacterIterator.getIndex() + 1 == toCharacterIterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = toCharacterIterator.getAttributes().keySet().iterator();
                String str = "literal";
                if (it.hasNext()) {
                    AttributedCharacterIterator.Attribute next = it.next();
                    String string = sb.toString();
                    if (next == DateFormat.Field.DAY_OF_WEEK) {
                        str = "weekday";
                    } else if (next == DateFormat.Field.ERA) {
                        str = "era";
                    } else if (next == DateFormat.Field.YEAR) {
                        try {
                            Double.parseDouble(string);
                            str = "year";
                        } catch (NumberFormatException unused) {
                            str = "yearName";
                        }
                    } else if (next == DateFormat.Field.MONTH) {
                        str = "month";
                    } else if (next == DateFormat.Field.DAY_OF_MONTH) {
                        str = "day";
                    } else if (next == DateFormat.Field.HOUR0 || next == DateFormat.Field.HOUR1 || next == DateFormat.Field.HOUR_OF_DAY0 || next == DateFormat.Field.HOUR_OF_DAY1) {
                        str = "hour";
                    } else if (next == DateFormat.Field.MINUTE) {
                        str = "minute";
                    } else if (next == DateFormat.Field.SECOND) {
                        str = "second";
                    } else if (next == DateFormat.Field.TIME_ZONE) {
                        str = "timeZoneName";
                    } else if (next == DateFormat.Field.AM_PM) {
                        str = "dayPeriod";
                    } else if (next.toString().equals("android.icu.text.DateFormat$Field(related year)")) {
                        str = "relatedYear";
                    }
                }
                String string2 = sb.toString();
                sb.setLength(0);
                HashMap map = new HashMap();
                map.put("type", str);
                map.put("value", string2);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    @ox2
    public Map<String, Object> resolvedOptions() throws JSRangeErrorException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xx5 xx5Var = this.c;
        xx5Var.a();
        linkedHashMap.put("locale", xx5Var.a.toLanguageTag());
        linkedHashMap.put("numberingSystem", this.g);
        linkedHashMap.put("calendar", this.e);
        linkedHashMap.put("timeZone", this.u);
        IPlatformDateTimeFormatter$HourCycle iPlatformDateTimeFormatter$HourCycle = IPlatformDateTimeFormatter$HourCycle.UNDEFINED;
        IPlatformDateTimeFormatter$HourCycle iPlatformDateTimeFormatter$HourCycle2 = this.f902i;
        if (iPlatformDateTimeFormatter$HourCycle2 != iPlatformDateTimeFormatter$HourCycle) {
            linkedHashMap.put("hourCycle", iPlatformDateTimeFormatter$HourCycle2.toString());
            if (iPlatformDateTimeFormatter$HourCycle2 == IPlatformDateTimeFormatter$HourCycle.H11 || iPlatformDateTimeFormatter$HourCycle2 == IPlatformDateTimeFormatter$HourCycle.H12) {
                linkedHashMap.put("hour12", Boolean.TRUE);
            } else {
                linkedHashMap.put("hour12", Boolean.FALSE);
            }
        }
        IPlatformDateTimeFormatter$WeekDay iPlatformDateTimeFormatter$WeekDay = IPlatformDateTimeFormatter$WeekDay.UNDEFINED;
        IPlatformDateTimeFormatter$WeekDay iPlatformDateTimeFormatter$WeekDay2 = this.j;
        if (iPlatformDateTimeFormatter$WeekDay2 != iPlatformDateTimeFormatter$WeekDay) {
            linkedHashMap.put("weekday", iPlatformDateTimeFormatter$WeekDay2.toString());
        }
        IPlatformDateTimeFormatter$Era iPlatformDateTimeFormatter$Era = IPlatformDateTimeFormatter$Era.UNDEFINED;
        IPlatformDateTimeFormatter$Era iPlatformDateTimeFormatter$Era2 = this.k;
        if (iPlatformDateTimeFormatter$Era2 != iPlatformDateTimeFormatter$Era) {
            linkedHashMap.put("era", iPlatformDateTimeFormatter$Era2.toString());
        }
        IPlatformDateTimeFormatter$Year iPlatformDateTimeFormatter$Year = IPlatformDateTimeFormatter$Year.UNDEFINED;
        IPlatformDateTimeFormatter$Year iPlatformDateTimeFormatter$Year2 = this.l;
        if (iPlatformDateTimeFormatter$Year2 != iPlatformDateTimeFormatter$Year) {
            linkedHashMap.put("year", iPlatformDateTimeFormatter$Year2.toString());
        }
        IPlatformDateTimeFormatter$Month iPlatformDateTimeFormatter$Month = IPlatformDateTimeFormatter$Month.UNDEFINED;
        IPlatformDateTimeFormatter$Month iPlatformDateTimeFormatter$Month2 = this.m;
        if (iPlatformDateTimeFormatter$Month2 != iPlatformDateTimeFormatter$Month) {
            linkedHashMap.put("month", iPlatformDateTimeFormatter$Month2.toString());
        }
        IPlatformDateTimeFormatter$Day iPlatformDateTimeFormatter$Day = IPlatformDateTimeFormatter$Day.UNDEFINED;
        IPlatformDateTimeFormatter$Day iPlatformDateTimeFormatter$Day2 = this.n;
        if (iPlatformDateTimeFormatter$Day2 != iPlatformDateTimeFormatter$Day) {
            linkedHashMap.put("day", iPlatformDateTimeFormatter$Day2.toString());
        }
        IPlatformDateTimeFormatter$Hour iPlatformDateTimeFormatter$Hour = IPlatformDateTimeFormatter$Hour.UNDEFINED;
        IPlatformDateTimeFormatter$Hour iPlatformDateTimeFormatter$Hour2 = this.o;
        if (iPlatformDateTimeFormatter$Hour2 != iPlatformDateTimeFormatter$Hour) {
            linkedHashMap.put("hour", iPlatformDateTimeFormatter$Hour2.toString());
        }
        IPlatformDateTimeFormatter$Minute iPlatformDateTimeFormatter$Minute = IPlatformDateTimeFormatter$Minute.UNDEFINED;
        IPlatformDateTimeFormatter$Minute iPlatformDateTimeFormatter$Minute2 = this.p;
        if (iPlatformDateTimeFormatter$Minute2 != iPlatformDateTimeFormatter$Minute) {
            linkedHashMap.put("minute", iPlatformDateTimeFormatter$Minute2.toString());
        }
        IPlatformDateTimeFormatter$Second iPlatformDateTimeFormatter$Second = IPlatformDateTimeFormatter$Second.UNDEFINED;
        IPlatformDateTimeFormatter$Second iPlatformDateTimeFormatter$Second2 = this.q;
        if (iPlatformDateTimeFormatter$Second2 != iPlatformDateTimeFormatter$Second) {
            linkedHashMap.put("second", iPlatformDateTimeFormatter$Second2.toString());
        }
        IPlatformDateTimeFormatter$TimeZoneName iPlatformDateTimeFormatter$TimeZoneName = IPlatformDateTimeFormatter$TimeZoneName.UNDEFINED;
        IPlatformDateTimeFormatter$TimeZoneName iPlatformDateTimeFormatter$TimeZoneName2 = this.r;
        if (iPlatformDateTimeFormatter$TimeZoneName2 != iPlatformDateTimeFormatter$TimeZoneName) {
            linkedHashMap.put("timeZoneName", iPlatformDateTimeFormatter$TimeZoneName2.toString());
        }
        IPlatformDateTimeFormatter$DateStyle iPlatformDateTimeFormatter$DateStyle = IPlatformDateTimeFormatter$DateStyle.UNDEFINED;
        IPlatformDateTimeFormatter$DateStyle iPlatformDateTimeFormatter$DateStyle2 = this.s;
        if (iPlatformDateTimeFormatter$DateStyle2 != iPlatformDateTimeFormatter$DateStyle) {
            linkedHashMap.put("dateStyle", iPlatformDateTimeFormatter$DateStyle2.toString());
        }
        IPlatformDateTimeFormatter$TimeStyle iPlatformDateTimeFormatter$TimeStyle = IPlatformDateTimeFormatter$TimeStyle.UNDEFINED;
        IPlatformDateTimeFormatter$TimeStyle iPlatformDateTimeFormatter$TimeStyle2 = this.t;
        if (iPlatformDateTimeFormatter$TimeStyle2 != iPlatformDateTimeFormatter$TimeStyle) {
            linkedHashMap.put("timeStyle", iPlatformDateTimeFormatter$TimeStyle2.toString());
        }
        return linkedHashMap;
    }
}
