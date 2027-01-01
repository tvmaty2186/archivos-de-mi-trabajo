package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class t22 implements t45, r45 {
    public final t45[] a;
    public final r45[] b;
    public final int c;
    public final int d;

    public t22(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            Object obj = arrayList.get(i2);
            if (obj instanceof t22) {
                t45[] t45VarArr = ((t22) obj).a;
                if (t45VarArr != null) {
                    for (t45 t45Var : t45VarArr) {
                        arrayList2.add(t45Var);
                    }
                }
            } else {
                arrayList2.add(obj);
            }
            Object obj2 = arrayList.get(i2 + 1);
            if (obj2 instanceof t22) {
                r45[] r45VarArr = ((t22) obj2).b;
                if (r45VarArr != null) {
                    for (r45 r45Var : r45VarArr) {
                        arrayList3.add(r45Var);
                    }
                }
            } else {
                arrayList3.add(obj2);
            }
        }
        if (arrayList2.contains(null) || arrayList2.isEmpty()) {
            this.a = null;
            this.c = 0;
        } else {
            int size2 = arrayList2.size();
            this.a = new t45[size2];
            int iEstimatePrintedLength = 0;
            for (int i3 = 0; i3 < size2; i3++) {
                t45 t45Var2 = (t45) arrayList2.get(i3);
                iEstimatePrintedLength += t45Var2.estimatePrintedLength();
                this.a[i3] = t45Var2;
            }
            this.c = iEstimatePrintedLength;
        }
        if (arrayList3.contains(null) || arrayList3.isEmpty()) {
            this.b = null;
            this.d = 0;
            return;
        }
        int size3 = arrayList3.size();
        this.b = new r45[size3];
        int iEstimateParsedLength = 0;
        for (int i4 = 0; i4 < size3; i4++) {
            r45 r45Var2 = (r45) arrayList3.get(i4);
            iEstimateParsedLength += r45Var2.estimateParsedLength();
            this.b[i4] = r45Var2;
        }
        this.d = iEstimateParsedLength;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.d;
    }

    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        return this.c;
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        r45[] r45VarArr = this.b;
        if (r45VarArr == null) {
            cp.g();
            return 0;
        }
        int length = r45VarArr.length;
        for (int i3 = 0; i3 < length && i2 >= 0; i3++) {
            i2 = r45VarArr[i3].parseInto(h32Var, charSequence, i2);
        }
        return i2;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) {
        t45[] t45VarArr = this.a;
        if (t45VarArr == null) {
            cp.g();
            return;
        }
        Locale locale2 = locale == null ? Locale.getDefault() : locale;
        for (t45 t45Var : t45VarArr) {
            t45Var.printTo(appendable, j, r61Var, i2, dateTimeZone, locale2);
        }
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) {
        t45[] t45VarArr = this.a;
        if (t45VarArr != null) {
            if (locale == null) {
                locale = Locale.getDefault();
            }
            for (t45 t45Var : t45VarArr) {
                t45Var.printTo(appendable, xm8Var, locale);
            }
            return;
        }
        cp.g();
    }
}
