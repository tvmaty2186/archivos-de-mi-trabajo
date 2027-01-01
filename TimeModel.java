package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.ca6;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new e();
    public static final String NUMBER_FORMAT = "%d";
    public static final String ZERO_LEADING_NUMBER_FORMAT = "%02d";
    public final int a;
    public int b;
    public int c;
    public int d;
    public int e;
    private final ca6 hourInputValidator;
    private final ca6 minuteInputValidator;

    public TimeModel(int i2, int i3, int i4, int i5) {
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.a = i5;
        this.e = getPeriod(i2);
        this.minuteInputValidator = new ca6(59);
        this.hourInputValidator = new ca6(i5 == 1 ? 23 : 12);
    }

    @Nullable
    public static String formatText(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int getPeriod(int i2) {
        return i2 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.b == timeModel.b && this.c == timeModel.c && this.a == timeModel.a && this.d == timeModel.d;
    }

    public int getHourContentDescriptionResId() {
        return this.a == 1 ? R.string.material_hour_24h_suffix : R.string.material_hour_suffix;
    }

    public int getHourForDisplay() {
        int i2 = this.b;
        if (this.a == 1) {
            return i2 % 24;
        }
        if (i2 % 12 == 0) {
            return 12;
        }
        return this.e == 1 ? i2 - 12 : i2;
    }

    public ca6 getHourInputValidator() {
        return this.hourInputValidator;
    }

    public ca6 getMinuteInputValidator() {
        return this.minuteInputValidator;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public void setHour(int i2) {
        if (this.a == 1) {
            this.b = i2;
        } else {
            this.b = (i2 % 12) + (this.e != 1 ? 0 : 12);
        }
    }

    public void setHourOfDay(int i2) {
        this.e = getPeriod(i2);
        this.b = i2;
    }

    public void setMinute(int i2) {
        this.c = i2 % 60;
    }

    public void setPeriod(int i2) {
        if (i2 != this.e) {
            this.e = i2;
            int i3 = this.b;
            if (i3 < 12 && i2 == 1) {
                this.b = i3 + 12;
            } else {
                if (i3 < 12 || i2 != 0) {
                    return;
                }
                this.b = i3 - 12;
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.a);
    }

    @Nullable
    public static String formatText(Resources resources, CharSequence charSequence) {
        return formatText(resources, charSequence, ZERO_LEADING_NUMBER_FORMAT);
    }

    public TimeModel(int i2) {
        this(0, 0, 10, i2);
    }

    public TimeModel() {
        this(0);
    }
}
