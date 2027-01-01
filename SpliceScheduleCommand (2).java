package com.facebook.ads.androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1153Mk;
import com.facebook.ads.redexgen.X.C1503aL;
import com.facebook.ads.redexgen.X.C1505aN;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C1503aL();
    public final List<C1505aN> A00;

    public SpliceScheduleCommand(Parcel parcel) {
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(C1505aN.A00(parcel));
        }
        this.A00 = Collections.unmodifiableList(arrayList);
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, C1503aL c1503aL) {
        this(parcel);
    }

    public SpliceScheduleCommand(List<C1505aN> list) {
        this.A00 = Collections.unmodifiableList(list);
    }

    public static SpliceScheduleCommand A00(C1153Mk c1153Mk) {
        int iA0I = c1153Mk.A0I();
        ArrayList arrayList = new ArrayList(iA0I);
        for (int i2 = 0; i2 < iA0I; i2++) {
            arrayList.add(C1505aN.A02(c1153Mk));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int size = this.A00.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            this.A00.get(i3).A04(parcel);
        }
    }
}
