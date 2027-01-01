package defpackage;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.IllegalInstantException;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class h32 {
    public final r61 a;
    public final Locale b;
    public final int c;
    public DateTimeZone d;
    public Integer e;
    public f32[] f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g32 f2908i;

    public h32(r61 r61Var, Locale locale) {
        AtomicReference atomicReference = j32.a;
        r61Var = r61Var == null ? ISOChronology.getInstance() : r61Var;
        DateTimeZone zone = r61Var.getZone();
        this.a = r61Var.withUTC();
        this.b = locale == null ? Locale.getDefault() : locale;
        this.c = 2000;
        this.d = zone;
        this.f = new f32[8];
    }

    public static int a(f33 f33Var, f33 f33Var2) {
        if (f33Var == null || !f33Var.isSupported()) {
            return (f33Var2 == null || !f33Var2.isSupported()) ? 0 : -1;
        }
        if (f33Var2 == null || !f33Var2.isSupported()) {
            return 1;
        }
        return -f33Var.compareTo(f33Var2);
    }

    public final long b(CharSequence charSequence) {
        f32[] f32VarArr = this.f;
        int i2 = this.g;
        if (this.f2907h) {
            f32VarArr = (f32[]) f32VarArr.clone();
            this.f = f32VarArr;
            this.f2907h = false;
        }
        if (i2 > 10) {
            Arrays.sort(f32VarArr, 0, i2);
        } else {
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = i3; i4 > 0; i4--) {
                    int i5 = i4 - 1;
                    f32 f32Var = f32VarArr[i5];
                    f32 f32Var2 = f32VarArr[i4];
                    f32Var.getClass();
                    q22 q22Var = f32Var2.a;
                    int iA = a(f32Var.a.getRangeDurationField(), q22Var.getRangeDurationField());
                    if (iA == 0) {
                        iA = a(f32Var.a.getDurationField(), q22Var.getDurationField());
                    }
                    if (iA <= 0) {
                        break;
                    }
                    f32 f32Var3 = f32VarArr[i4];
                    f32VarArr[i4] = f32VarArr[i5];
                    f32VarArr[i5] = f32Var3;
                }
            }
        }
        if (i2 > 0) {
            DurationFieldType durationFieldTypeMonths = DurationFieldType.months();
            r61 r61Var = this.a;
            f33 field = durationFieldTypeMonths.getField(r61Var);
            f33 field2 = DurationFieldType.days().getField(r61Var);
            f33 durationField = f32VarArr[0].a.getDurationField();
            if (a(durationField, field) >= 0 && a(durationField, field2) <= 0) {
                DateTimeFieldType dateTimeFieldTypeYear = DateTimeFieldType.year();
                f32 f32VarC = c();
                f32VarC.a = dateTimeFieldTypeYear.getField(r61Var);
                f32VarC.b = this.c;
                f32VarC.c = null;
                f32VarC.d = null;
                return b(charSequence);
            }
        }
        long extended = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            try {
                f32 f32Var4 = f32VarArr[i6];
                String str = f32Var4.c;
                q22 q22Var2 = f32Var4.a;
                extended = f32Var4.a.roundFloor(str == null ? q22Var2.setExtended(extended, f32Var4.b) : q22Var2.set(extended, str, f32Var4.d));
            } catch (IllegalFieldValueException e) {
                if (charSequence != null) {
                    e.prependMessage("Cannot parse \"" + ((Object) charSequence) + '\"');
                }
                throw e;
            }
        }
        int i7 = 0;
        while (i7 < i2) {
            if (!f32VarArr[i7].a.isLenient()) {
                f32 f32Var5 = f32VarArr[i7];
                boolean z = i7 == i2 + (-1);
                String str2 = f32Var5.c;
                q22 q22Var3 = f32Var5.a;
                extended = str2 == null ? q22Var3.setExtended(extended, f32Var5.b) : q22Var3.set(extended, str2, f32Var5.d);
                if (z) {
                    extended = f32Var5.a.roundFloor(extended);
                }
            }
            i7++;
        }
        Integer num = this.e;
        if (num != null) {
            return extended - ((long) num.intValue());
        }
        DateTimeZone dateTimeZone = this.d;
        if (dateTimeZone != null) {
            int offsetFromLocal = dateTimeZone.getOffsetFromLocal(extended);
            extended -= (long) offsetFromLocal;
            if (offsetFromLocal != this.d.getOffset(extended)) {
                String str3 = "Illegal instant due to time zone offset transition (" + this.d + ')';
                if (charSequence != null) {
                    str3 = "Cannot parse \"" + ((Object) charSequence) + "\": " + str3;
                }
                throw new IllegalInstantException(str3);
            }
        }
        return extended;
    }

    public final f32 c() {
        f32[] f32VarArr = this.f;
        int i2 = this.g;
        if (i2 == f32VarArr.length || this.f2907h) {
            f32[] f32VarArr2 = new f32[i2 == f32VarArr.length ? i2 * 2 : f32VarArr.length];
            System.arraycopy(f32VarArr, 0, f32VarArr2, 0, i2);
            this.f = f32VarArr2;
            this.f2907h = false;
            f32VarArr = f32VarArr2;
        }
        this.f2908i = null;
        f32 f32Var = f32VarArr[i2];
        if (f32Var == null) {
            f32Var = new f32();
            f32VarArr[i2] = f32Var;
        }
        this.g = i2 + 1;
        return f32Var;
    }

    public final void d(Object obj) {
        if (obj instanceof g32) {
            g32 g32Var = (g32) obj;
            if (this != g32Var.e) {
                return;
            }
            this.d = g32Var.a;
            this.e = g32Var.b;
            this.f = g32Var.c;
            int i2 = g32Var.d;
            if (i2 < this.g) {
                this.f2907h = true;
            }
            this.g = i2;
            this.f2908i = g32Var;
        }
    }
}
