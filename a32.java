package defpackage;

import com.applovin.shadow.okio.Utf8;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableDateTime;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a32 implements t45, r45 {
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public final DateTimeFieldType a;
    public final boolean b;

    public a32(DateTimeFieldType dateTimeFieldType, boolean z) {
        this.a = dateTimeFieldType;
        this.b = z;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return estimatePrintedLength();
    }

    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        return this.b ? 6 : 20;
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        int iIntValue;
        Map map;
        Locale locale = h32Var.b;
        ConcurrentHashMap concurrentHashMap = c;
        Map concurrentHashMap2 = (Map) concurrentHashMap.get(locale);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap.put(locale, concurrentHashMap2);
        }
        DateTimeFieldType dateTimeFieldType = this.a;
        Object[] objArr = (Object[]) concurrentHashMap2.get(dateTimeFieldType);
        if (objArr == null) {
            ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap(32);
            MutableDateTime.Property property = new MutableDateTime(0L, DateTimeZone.UTC).property(dateTimeFieldType);
            int minimumValueOverall = property.getMinimumValueOverall();
            int maximumValueOverall = property.getMaximumValueOverall();
            if (maximumValueOverall - minimumValueOverall > 32) {
                return ~i2;
            }
            iIntValue = property.getMaximumTextLength(locale);
            while (minimumValueOverall <= maximumValueOverall) {
                property.set(minimumValueOverall);
                String asShortText = property.getAsShortText(locale);
                Boolean bool = Boolean.TRUE;
                concurrentHashMap3.put(asShortText, bool);
                concurrentHashMap3.put(property.getAsShortText(locale).toLowerCase(locale), bool);
                concurrentHashMap3.put(property.getAsShortText(locale).toUpperCase(locale), bool);
                concurrentHashMap3.put(property.getAsText(locale), bool);
                concurrentHashMap3.put(property.getAsText(locale).toLowerCase(locale), bool);
                concurrentHashMap3.put(property.getAsText(locale).toUpperCase(locale), bool);
                minimumValueOverall++;
            }
            if ("en".equals(locale.getLanguage()) && dateTimeFieldType == DateTimeFieldType.era()) {
                Boolean bool2 = Boolean.TRUE;
                concurrentHashMap3.put("BCE", bool2);
                concurrentHashMap3.put("bce", bool2);
                concurrentHashMap3.put("CE", bool2);
                concurrentHashMap3.put("ce", bool2);
                iIntValue = 3;
            }
            concurrentHashMap2.put(dateTimeFieldType, new Object[]{concurrentHashMap3, Integer.valueOf(iIntValue)});
            map = concurrentHashMap3;
        } else {
            Map map2 = (Map) objArr[0];
            iIntValue = ((Integer) objArr[1]).intValue();
            map = map2;
        }
        for (int iMin = Math.min(charSequence.length(), iIntValue + i2); iMin > i2; iMin--) {
            String string = charSequence.subSequence(i2, iMin).toString();
            if (map.containsKey(string)) {
                f32 f32VarC = h32Var.c();
                f32VarC.a = dateTimeFieldType.getField(h32Var.a);
                f32VarC.b = 0;
                f32VarC.c = string;
                f32VarC.d = locale;
                return iMin;
            }
        }
        return ~i2;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) {
        String asShortText;
        try {
            DateTimeFieldType dateTimeFieldType = this.a;
            if (xm8Var.isSupported(dateTimeFieldType)) {
                q22 field = dateTimeFieldType.getField(xm8Var.getChronology());
                asShortText = this.b ? field.getAsShortText(xm8Var, locale) : field.getAsText(xm8Var, locale);
            } else {
                asShortText = "�";
            }
            ((StringBuilder) appendable).append((CharSequence) asShortText);
        } catch (RuntimeException unused) {
            ((StringBuilder) appendable).append(Utf8.REPLACEMENT_CHARACTER);
        }
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        String asText;
        try {
            q22 field = this.a.getField(r61Var);
            if (this.b) {
                asText = field.getAsShortText(j, locale);
            } else {
                asText = field.getAsText(j, locale);
            }
            appendable.append(asText);
        } catch (RuntimeException unused) {
            appendable.append(Utf8.REPLACEMENT_CHARACTER);
        }
    }
}
