package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b32 implements t45, r45 {
    public final int a;

    public b32(int i2) {
        this.a = i2;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.a == 1 ? 4 : 20;
    }

    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        return this.a == 1 ? 4 : 20;
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        AtomicReference atomicReference = j32.a;
        Map map = (Map) atomicReference.get();
        if (map == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            DateTimeZone dateTimeZone = DateTimeZone.UTC;
            linkedHashMap.put("UT", dateTimeZone);
            linkedHashMap.put("UTC", dateTimeZone);
            linkedHashMap.put("GMT", dateTimeZone);
            j32.f("EST", "America/New_York", linkedHashMap);
            j32.f("EDT", "America/New_York", linkedHashMap);
            j32.f("CST", "America/Chicago", linkedHashMap);
            j32.f("CDT", "America/Chicago", linkedHashMap);
            j32.f("MST", "America/Denver", linkedHashMap);
            j32.f("MDT", "America/Denver", linkedHashMap);
            j32.f("PST", "America/Los_Angeles", linkedHashMap);
            j32.f("PDT", "America/Los_Angeles", linkedHashMap);
            Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
            while (true) {
                if (atomicReference.compareAndSet(null, mapUnmodifiableMap)) {
                    map = mapUnmodifiableMap;
                    break;
                }
                if (atomicReference.get() != null) {
                    map = (Map) atomicReference.get();
                    break;
                }
            }
        }
        String str = null;
        for (String str2 : map.keySet()) {
            if (pz.V(str2, charSequence, i2) && (str == null || str2.length() > str.length())) {
                str = str2;
            }
        }
        if (str == null) {
            return ~i2;
        }
        DateTimeZone dateTimeZone2 = (DateTimeZone) map.get(str);
        h32Var.f2908i = null;
        h32Var.d = dateTimeZone2;
        return str.length() + i2;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        long j2 = j - ((long) i2);
        String name = "";
        if (dateTimeZone != null) {
            int i3 = this.a;
            if (i3 == 0) {
                name = dateTimeZone.getName(j2, locale);
            } else if (i3 == 1) {
                name = dateTimeZone.getShortName(j2, locale);
            }
        }
        appendable.append(name);
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) {
    }
}
