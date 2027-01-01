package j$.time.format;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public class s implements e {
    public static volatile Map.Entry c;
    public static volatile Map.Entry d;
    public final j$.time.f a;
    public final String b;

    public s(j$.time.f fVar, String str) {
        this.a = fVar;
        this.b = str;
    }

    public static int b(v vVar, CharSequence charSequence, int i2, int i3, j jVar) {
        String upperCase = charSequence.subSequence(i2, i3).toString().toUpperCase();
        if (i3 >= charSequence.length()) {
            vVar.e(ZoneId.I(upperCase, true));
            return i3;
        }
        if (charSequence.charAt(i3) == '0' || vVar.a(charSequence.charAt(i3), 'Z')) {
            vVar.e(ZoneId.I(upperCase, true));
            return i3;
        }
        v vVar2 = new v(vVar.a);
        vVar2.b = vVar.b;
        vVar2.c = vVar.c;
        int iD = jVar.D(vVar2, charSequence, i3);
        try {
            if (iD >= 0) {
                vVar.e(ZoneId.K(upperCase, ZoneOffset.f0((int) vVar2.d(j$.time.temporal.a.OFFSET_SECONDS).longValue())));
                return iD;
            }
            if (jVar == j.e) {
                return ~i2;
            }
            vVar.e(ZoneId.I(upperCase, true));
            return i3;
        } catch (j$.time.c unused) {
            return ~i2;
        }
    }

    @Override // j$.time.format.e
    public final int D(v vVar, CharSequence charSequence, int i2) {
        int i3;
        int length = charSequence.length();
        if (i2 > length) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == length) {
            return ~i2;
        }
        char cCharAt = charSequence.charAt(i2);
        if (cCharAt == '+' || cCharAt == '-') {
            return b(vVar, charSequence, i2, i2, j.e);
        }
        int i4 = i2 + 2;
        if (length >= i4) {
            char cCharAt2 = charSequence.charAt(i2 + 1);
            if (vVar.a(cCharAt, 'U') && vVar.a(cCharAt2, 'T')) {
                int i5 = i2 + 3;
                return (length < i5 || !vVar.a(charSequence.charAt(i4), 'C')) ? b(vVar, charSequence, i2, i4, j.f) : b(vVar, charSequence, i2, i5, j.f);
            }
            if (vVar.a(cCharAt, 'G') && length >= (i3 = i2 + 3) && vVar.a(cCharAt2, 'M') && vVar.a(charSequence.charAt(i4), 'T')) {
                int i6 = i2 + 4;
                if (length < i6 || !vVar.a(charSequence.charAt(i3), '0')) {
                    return b(vVar, charSequence, i2, i3, j.f);
                }
                vVar.e(ZoneId.I("GMT0", true));
                return i6;
            }
        }
        m mVarA = a(vVar);
        ParsePosition parsePosition = new ParsePosition(i2);
        String strC = mVarA.c(charSequence, parsePosition);
        if (strC != null) {
            vVar.e(ZoneId.I(strC, true));
            return parsePosition.getIndex();
        }
        if (!vVar.a(cCharAt, 'Z')) {
            return ~i2;
        }
        vVar.e(ZoneOffset.UTC);
        return i2 + 1;
    }

    public m a(v vVar) {
        Set<String> set = j$.time.zone.i.d;
        int size = set.size();
        Map.Entry simpleImmutableEntry = vVar.b ? c : d;
        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
            synchronized (this) {
                try {
                    simpleImmutableEntry = vVar.b ? c : d;
                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                        Integer numValueOf = Integer.valueOf(size);
                        m mVar = vVar.b ? new m("", null, null) : new l("", null, null);
                        for (String str : set) {
                            mVar.a(str, str);
                        }
                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(numValueOf, mVar);
                        if (vVar.b) {
                            c = simpleImmutableEntry;
                        } else {
                            d = simpleImmutableEntry;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (m) simpleImmutableEntry.getValue();
    }

    @Override // j$.time.format.e
    public boolean t(y yVar, StringBuilder sb) {
        ZoneId zoneId = (ZoneId) yVar.b(this.a);
        if (zoneId == null) {
            return false;
        }
        sb.append(zoneId.getId());
        return true;
    }

    public final String toString() {
        return this.b;
    }
}
