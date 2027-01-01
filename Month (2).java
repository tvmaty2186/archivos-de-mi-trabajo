package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.bya;
import defpackage.zg0;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new m();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    @NonNull
    private final Calendar firstOfMonth;

    @Nullable
    private String longName;

    private Month(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarC = bya.c(calendar);
        this.firstOfMonth = calendarC;
        this.a = calendarC.get(2);
        this.b = calendarC.get(1);
        this.c = calendarC.getMaximum(7);
        this.d = calendarC.getActualMaximum(5);
        this.e = calendarC.getTimeInMillis();
    }

    public static Month a(int i2, int i3) {
        Calendar calendarG = bya.g(null);
        calendarG.set(1, i2);
        calendarG.set(2, i3);
        return new Month(calendarG);
    }

    public static Month d(long j) {
        Calendar calendarG = bya.g(null);
        calendarG.setTimeInMillis(j);
        return new Month(calendarG);
    }

    public static Month e() {
        return new Month(bya.f());
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull Month month) {
        return this.firstOfMonth.compareTo(month.firstOfMonth);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.a == month.a && this.b == month.b;
    }

    public final int f(int i2) {
        int i3 = this.firstOfMonth.get(7);
        if (i2 <= 0) {
            i2 = this.firstOfMonth.getFirstDayOfWeek();
        }
        int i4 = i3 - i2;
        return i4 < 0 ? i4 + this.c : i4;
    }

    public final long g(int i2) {
        Calendar calendarC = bya.c(this.firstOfMonth);
        calendarC.set(5, i2);
        return calendarC.getTimeInMillis();
    }

    public final int h(long j) {
        Calendar calendarC = bya.c(this.firstOfMonth);
        calendarC.setTimeInMillis(j);
        return calendarC.get(5);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)});
    }

    public final String j() {
        if (this.longName == null) {
            this.longName = bya.b("yMMMM", Locale.getDefault()).format(new Date(this.firstOfMonth.getTimeInMillis()));
        }
        return this.longName;
    }

    public final long k() {
        return this.firstOfMonth.getTimeInMillis();
    }

    public final Month l(int i2) {
        Calendar calendarC = bya.c(this.firstOfMonth);
        calendarC.add(2, i2);
        return new Month(calendarC);
    }

    public final int m(Month month) {
        if (this.firstOfMonth instanceof GregorianCalendar) {
            return (month.a - this.a) + ((month.b - this.b) * 12);
        }
        zg0.p("Only Gregorian calendars are supported.");
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i2) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.a);
    }
}
