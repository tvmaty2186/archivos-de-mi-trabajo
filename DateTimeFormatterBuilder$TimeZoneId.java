package org.joda.time.format;

import defpackage.h32;
import defpackage.js1;
import defpackage.pz;
import defpackage.r45;
import defpackage.r61;
import defpackage.t45;
import defpackage.xm8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class DateTimeFormatterBuilder$TimeZoneId implements t45, r45 {
    public static final DateTimeFormatterBuilder$TimeZoneId INSTANCE;
    static final int MAX_LENGTH;
    static final int MAX_PREFIX_LENGTH;
    public static final HashMap a;
    public static final ArrayList b;
    public static final /* synthetic */ DateTimeFormatterBuilder$TimeZoneId[] c;

    static {
        DateTimeFormatterBuilder$TimeZoneId dateTimeFormatterBuilder$TimeZoneId = new DateTimeFormatterBuilder$TimeZoneId("INSTANCE", 0);
        INSTANCE = dateTimeFormatterBuilder$TimeZoneId;
        c = new DateTimeFormatterBuilder$TimeZoneId[]{dateTimeFormatterBuilder$TimeZoneId};
        b = new ArrayList();
        ArrayList arrayList = new ArrayList(DateTimeZone.getAvailableIDs());
        Collections.sort(arrayList);
        a = new HashMap();
        int size = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            int iIndexOf = str.indexOf(47);
            if (iIndexOf >= 0) {
                iIndexOf = iIndexOf < str.length() ? iIndexOf + 1 : iIndexOf;
                iMax2 = Math.max(iMax2, iIndexOf);
                String strSubstring = str.substring(0, iIndexOf + 1);
                String strSubstring2 = str.substring(iIndexOf);
                HashMap map = a;
                if (!map.containsKey(strSubstring)) {
                    map.put(strSubstring, new ArrayList());
                }
                ((List) map.get(strSubstring)).add(strSubstring2);
            } else {
                b.add(str);
            }
            iMax = Math.max(iMax, str.length());
        }
        MAX_LENGTH = iMax;
        MAX_PREFIX_LENGTH = iMax2;
    }

    public static DateTimeFormatterBuilder$TimeZoneId valueOf(String str) {
        return (DateTimeFormatterBuilder$TimeZoneId) Enum.valueOf(DateTimeFormatterBuilder$TimeZoneId.class, str);
    }

    public static DateTimeFormatterBuilder$TimeZoneId[] values() {
        return (DateTimeFormatterBuilder$TimeZoneId[]) c.clone();
    }

    @Override // defpackage.r45
    public int estimateParsedLength() {
        return MAX_LENGTH;
    }

    @Override // defpackage.t45
    public int estimatePrintedLength() {
        return MAX_LENGTH;
    }

    @Override // defpackage.r45
    public int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        List list;
        String string;
        int length;
        String string2;
        int length2 = charSequence.length();
        int iMin = Math.min(length2, MAX_PREFIX_LENGTH + i2);
        int i3 = i2;
        while (true) {
            if (i3 >= iMin) {
                list = b;
                string = "";
                length = i2;
                break;
            }
            if (charSequence.charAt(i3) == '/') {
                int i4 = i3 + 1;
                string = charSequence.subSequence(i2, i4).toString();
                length = string.length() + i2;
                if (i3 < length2 - 1) {
                    StringBuilder sbN = js1.n(string);
                    sbN.append(charSequence.charAt(i4));
                    string2 = sbN.toString();
                } else {
                    string2 = string;
                }
                list = (List) a.get(string2);
                if (list != null) {
                    break;
                }
                return ~i2;
            }
            i3++;
        }
        String str = null;
        for (int i5 = 0; i5 < list.size(); i5++) {
            String str2 = (String) list.get(i5);
            if (pz.V(str2, charSequence, length) && (str == null || str2.length() > str.length())) {
                str = str2;
            }
        }
        if (str == null) {
            return ~i2;
        }
        DateTimeZone dateTimeZoneForID = DateTimeZone.forID(string.concat(str));
        h32Var.f2908i = null;
        h32Var.d = dateTimeZoneForID;
        return str.length() + length;
    }

    @Override // defpackage.t45
    public void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        appendable.append(dateTimeZone != null ? dateTimeZone.getID() : "");
    }

    @Override // defpackage.t45
    public void printTo(Appendable appendable, xm8 xm8Var, Locale locale) throws IOException {
    }
}
