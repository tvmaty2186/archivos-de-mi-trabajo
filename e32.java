package defpackage;

import com.applovin.shadow.okio.Utf8;
import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class e32 extends x22 {
    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        return this.b;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) throws IOException {
        DateTimeFieldType dateTimeFieldType = this.a;
        if (!xm8Var.isSupported(dateTimeFieldType)) {
            ((StringBuilder) appendable).append(Utf8.REPLACEMENT_CHARACTER);
            return;
        }
        try {
            px3.b(appendable, xm8Var.get(dateTimeFieldType));
        } catch (RuntimeException unused) {
            ((StringBuilder) appendable).append(Utf8.REPLACEMENT_CHARACTER);
        }
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        try {
            px3.b(appendable, this.a.getField(r61Var).get(j));
        } catch (RuntimeException unused) {
            appendable.append(Utf8.REPLACEMENT_CHARACTER);
        }
    }
}
