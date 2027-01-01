package defpackage;

import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class z22 implements t45, r45 {
    public final String a;

    public z22(String str) {
        this.a = str;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.a.length();
    }

    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        return this.a.length();
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        String str = this.a;
        return pz.W(str, charSequence, i2) ? str.length() + i2 : ~i2;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) {
        ((StringBuilder) appendable).append((CharSequence) this.a);
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        appendable.append(this.a);
    }
}
