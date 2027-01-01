package androidx.sqlite.driver;

import defpackage.a3a;
import defpackage.ds8;
import defpackage.g29;
import defpackage.l8c;
import defpackage.n29;
import defpackage.s2a;
import defpackage.y2a;
import defpackage.z2a;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g29 {
    public final s2a a;

    public a(s2a s2aVar) {
        s2aVar.getClass();
        this.a = s2aVar;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.g29
    public final n29 O(String str) {
        SupportSQLiteStatement$Companion$TransactionOperation supportSQLiteStatement$Companion$TransactionOperation;
        int i2;
        str.getClass();
        s2a s2aVar = this.a;
        ds8 ds8Var = null;
        if (!s2aVar.isOpen()) {
            l8c.x(21, "connection is closed");
            throw null;
        }
        String upperCase = StringsKt.x0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i3 = -1;
        if (length >= 0) {
            int iS = 0;
            loop0: while (iS < length) {
                char cCharAt = upperCase.charAt(iS);
                if (Intrinsics.c(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iS2 = iS + 1;
                            if (upperCase.charAt(iS2) == '*') {
                                do {
                                    iS2 = StringsKt.S(upperCase, '*', iS2 + 1, 4);
                                    if (iS2 < 0) {
                                        break loop0;
                                    }
                                    i2 = iS2 + 1;
                                    if (i2 >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i2) != '/');
                                iS = iS2 + 2;
                            }
                        }
                        i3 = iS;
                        break;
                    }
                    if (upperCase.charAt(iS + 1) != '-') {
                        i3 = iS;
                        break;
                    }
                    iS = StringsKt.S(upperCase, '\n', iS + 2, 4);
                    if (iS < 0) {
                        break;
                    }
                }
                iS++;
            }
        }
        String strSubstring = (i3 < 0 || i3 > upperCase.length()) ? null : upperCase.substring(i3, Math.min(i3 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new z2a(s2aVar, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    supportSQLiteStatement$Companion$TransactionOperation = null;
                } else if (!StringsKt.M(upperCase, "EXCLUSIVE", false)) {
                    supportSQLiteStatement$Companion$TransactionOperation = !StringsKt.M(upperCase, "IMMEDIATE", false) ? SupportSQLiteStatement$Companion$TransactionOperation.BEGIN_DEFERRED : SupportSQLiteStatement$Companion$TransactionOperation.BEGIN_IMMEDIATE;
                } else {
                    supportSQLiteStatement$Companion$TransactionOperation = SupportSQLiteStatement$Companion$TransactionOperation.BEGIN_EXCLUSIVE;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    supportSQLiteStatement$Companion$TransactionOperation = null;
                } else {
                    supportSQLiteStatement$Companion$TransactionOperation = SupportSQLiteStatement$Companion$TransactionOperation.END;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    supportSQLiteStatement$Companion$TransactionOperation = null;
                } else {
                    supportSQLiteStatement$Companion$TransactionOperation = SupportSQLiteStatement$Companion$TransactionOperation.END;
                }
                break;
            case 81327:
                supportSQLiteStatement$Companion$TransactionOperation = (!strSubstring.equals("ROL") || StringsKt.M(upperCase, " TO ", false)) ? null : SupportSQLiteStatement$Companion$TransactionOperation.ROLLBACK;
                break;
            default:
                supportSQLiteStatement$Companion$TransactionOperation = null;
                break;
        }
        if (supportSQLiteStatement$Companion$TransactionOperation != null) {
            return new c(s2aVar, str, supportSQLiteStatement$Companion$TransactionOperation);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (StringsKt.M(StringsKt.k0(lowerCase, "journal_mode", ""), "=", false)) {
                ds8Var = ds8.g;
            }
        }
        if (ds8Var != null) {
            return new y2a(s2aVar, str, new a3a(s2aVar, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new z2a(s2aVar, str) : new a3a(s2aVar, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // defpackage.g29
    public final boolean u() {
        return this.a.u();
    }
}
