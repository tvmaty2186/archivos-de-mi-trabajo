package defpackage;

import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class y22 extends x22 {
    public final int d;

    public y22(DateTimeFieldType dateTimeFieldType, int i2, boolean z, int i3) {
        super(dateTimeFieldType, i2, z);
        this.d = i3;
    }

    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        return this.b;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) throws IOException {
        DateTimeFieldType dateTimeFieldType = this.a;
        boolean zIsSupported = xm8Var.isSupported(dateTimeFieldType);
        int i2 = this.d;
        if (!zIsSupported) {
            pz.L(appendable, i2);
            return;
        }
        try {
            px3.a(appendable, xm8Var.get(dateTimeFieldType), i2);
        } catch (RuntimeException unused) {
            pz.L(appendable, i2);
        }
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        int i3 = this.d;
        try {
            px3.a(appendable, this.a.getField(r61Var).get(j), i3);
        } catch (RuntimeException unused) {
            pz.L(appendable, i3);
        }
    }
}
