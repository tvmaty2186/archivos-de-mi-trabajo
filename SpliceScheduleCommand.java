package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.a78;
import defpackage.ae6;
import defpackage.hl7;
import defpackage.os9;
import defpackage.ox3;
import defpackage.ps9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a78(24);
    public final List<ps9> events;

    private SpliceScheduleCommand(Parcel parcel) {
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new ps9(parcel));
        }
        this.events = Collections.unmodifiableList(arrayList);
    }

    public static SpliceScheduleCommand a(hl7 hl7Var) {
        int i2;
        int i3;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        long j2;
        int i4;
        int iQ;
        int iQ2;
        long jR;
        boolean z4;
        int iQ3 = hl7Var.q();
        ArrayList arrayList2 = new ArrayList(iQ3);
        int i5 = 0;
        while (i5 < iQ3) {
            long jR2 = hl7Var.r();
            boolean z5 = true;
            if ((hl7Var.q() & 128) == 0) {
                z5 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            if (z5) {
                i2 = iQ3;
                i3 = i5;
                arrayList = arrayList3;
                z = false;
                z2 = false;
                j = C.TIME_UNSET;
                z3 = false;
                j2 = C.TIME_UNSET;
                i4 = 0;
                iQ = 0;
                iQ2 = 0;
            } else {
                int iQ4 = hl7Var.q();
                boolean z6 = (iQ4 & 128) != 0;
                boolean z7 = (iQ4 & 64) != 0;
                boolean z8 = (iQ4 & 32) != 0;
                long jR3 = z7 ? hl7Var.r() : C.TIME_UNSET;
                if (!z7) {
                    int iQ5 = hl7Var.q();
                    ArrayList arrayList4 = new ArrayList(iQ5);
                    int i6 = 0;
                    while (i6 < iQ5) {
                        arrayList4.add(new os9(hl7Var.q(), hl7Var.r()));
                        i6++;
                        i5 = i5;
                        iQ3 = iQ3;
                    }
                    arrayList3 = arrayList4;
                }
                i2 = iQ3;
                i3 = i5;
                if (z8) {
                    long jQ = hl7Var.q();
                    z4 = (128 & jQ) != 0;
                    jR = ((((jQ & 1) << 32) | hl7Var.r()) * 1000) / 90;
                } else {
                    jR = C.TIME_UNSET;
                    z4 = false;
                }
                int iV = hl7Var.v();
                arrayList = arrayList3;
                z = z6;
                j = jR3;
                j2 = jR;
                iQ = hl7Var.q();
                iQ2 = hl7Var.q();
                z2 = z7;
                z3 = z4;
                i4 = iV;
            }
            arrayList2.add(new ps9(jR2, z5, z, z2, arrayList, j, z3, j2, i4, iQ, iQ2));
            i5 = i3 + 1;
            iQ3 = i2;
        }
        return new SpliceScheduleCommand(arrayList2);
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand, com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand, com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ ox3 getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand, com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* bridge */ /* synthetic */ void populateMediaMetadata(ae6 ae6Var) {
        super.populateMediaMetadata(ae6Var);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int size = this.events.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            ps9 ps9Var = this.events.get(i3);
            parcel.writeLong(ps9Var.a);
            parcel.writeByte(ps9Var.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(ps9Var.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(ps9Var.d ? (byte) 1 : (byte) 0);
            List list = ps9Var.f;
            int size2 = list.size();
            parcel.writeInt(size2);
            for (int i4 = 0; i4 < size2; i4++) {
                os9 os9Var = (os9) list.get(i4);
                parcel.writeInt(os9Var.a);
                parcel.writeLong(os9Var.b);
            }
            parcel.writeLong(ps9Var.e);
            parcel.writeByte(ps9Var.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(ps9Var.f3908h);
            parcel.writeInt(ps9Var.f3909i);
            parcel.writeInt(ps9Var.j);
            parcel.writeInt(ps9Var.k);
        }
    }

    private SpliceScheduleCommand(List<ps9> list) {
        this.events = Collections.unmodifiableList(list);
    }

    public /* synthetic */ SpliceScheduleCommand(int i2, Parcel parcel) {
        this(parcel);
    }
}
