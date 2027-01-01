package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.a78;
import defpackage.ae6;
import defpackage.hl7;
import defpackage.ls9;
import defpackage.ox3;
import defpackage.tda;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new a78(22);
    public final boolean autoReturn;
    public final int availNum;
    public final int availsExpected;
    public final long breakDurationUs;
    public final List<ls9> componentSpliceList;
    public final boolean outOfNetworkIndicator;
    public final boolean programSpliceFlag;
    public final long programSplicePlaybackPositionUs;
    public final long programSplicePts;
    public final boolean spliceEventCancelIndicator;
    public final long spliceEventId;
    public final boolean spliceImmediateFlag;
    public final int uniqueProgramId;

    private SpliceInsertCommand(Parcel parcel) {
        this.spliceEventId = parcel.readLong();
        this.spliceEventCancelIndicator = parcel.readByte() == 1;
        this.outOfNetworkIndicator = parcel.readByte() == 1;
        this.programSpliceFlag = parcel.readByte() == 1;
        this.spliceImmediateFlag = parcel.readByte() == 1;
        this.programSplicePts = parcel.readLong();
        this.programSplicePlaybackPositionUs = parcel.readLong();
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new ls9(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.componentSpliceList = Collections.unmodifiableList(arrayList);
        this.autoReturn = parcel.readByte() == 1;
        this.breakDurationUs = parcel.readLong();
        this.uniqueProgramId = parcel.readInt();
        this.availNum = parcel.readInt();
        this.availsExpected = parcel.readInt();
    }

    public static SpliceInsertCommand a(hl7 hl7Var, long j, tda tdaVar) {
        List list;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        long j3;
        int i2;
        int i3;
        int iQ;
        boolean z4;
        boolean z5;
        long jR;
        long jR2 = hl7Var.r();
        boolean z6 = (hl7Var.q() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        if (z6) {
            list = list2;
            j2 = C.TIME_UNSET;
            z = false;
            z2 = false;
            z3 = false;
            j3 = C.TIME_UNSET;
            i2 = 0;
            i3 = 0;
            iQ = 0;
            z4 = false;
        } else {
            int iQ2 = hl7Var.q();
            boolean z7 = (iQ2 & 128) != 0;
            boolean z8 = (iQ2 & 64) != 0;
            boolean z9 = (iQ2 & 32) != 0;
            boolean z10 = (iQ2 & 16) != 0;
            long jC = (!z8 || z10) ? C.TIME_UNSET : TimeSignalCommand.c(j, hl7Var);
            if (!z8) {
                int iQ3 = hl7Var.q();
                ArrayList arrayList = new ArrayList(iQ3);
                for (int i4 = 0; i4 < iQ3; i4++) {
                    int iQ4 = hl7Var.q();
                    long jC2 = !z10 ? TimeSignalCommand.c(j, hl7Var) : C.TIME_UNSET;
                    arrayList.add(new ls9(iQ4, jC2, tdaVar.b(jC2)));
                }
                list2 = arrayList;
            }
            if (z9) {
                long jQ = hl7Var.q();
                boolean z11 = (128 & jQ) != 0;
                jR = ((((jQ & 1) << 32) | hl7Var.r()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
                jR = C.TIME_UNSET;
            }
            int iV = hl7Var.v();
            int iQ5 = hl7Var.q();
            i2 = iV;
            z = z10;
            z3 = z5;
            z2 = z7;
            long j4 = jC;
            iQ = hl7Var.q();
            i3 = iQ5;
            j2 = j4;
            list = list2;
            z4 = z8;
            j3 = jR;
        }
        return new SpliceInsertCommand(jR2, z6, z2, z4, z, j2, tdaVar.b(j2), list, z3, j3, i2, i3, iQ);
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
        parcel.writeLong(this.spliceEventId);
        parcel.writeByte(this.spliceEventCancelIndicator ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.outOfNetworkIndicator ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.programSpliceFlag ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.spliceImmediateFlag ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.programSplicePts);
        parcel.writeLong(this.programSplicePlaybackPositionUs);
        int size = this.componentSpliceList.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            ls9 ls9Var = this.componentSpliceList.get(i3);
            parcel.writeInt(ls9Var.a);
            parcel.writeLong(ls9Var.b);
            parcel.writeLong(ls9Var.c);
        }
        parcel.writeByte(this.autoReturn ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.breakDurationUs);
        parcel.writeInt(this.uniqueProgramId);
        parcel.writeInt(this.availNum);
        parcel.writeInt(this.availsExpected);
    }

    private SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<ls9> list, boolean z5, long j4, int i2, int i3, int i4) {
        this.spliceEventId = j;
        this.spliceEventCancelIndicator = z;
        this.outOfNetworkIndicator = z2;
        this.programSpliceFlag = z3;
        this.spliceImmediateFlag = z4;
        this.programSplicePts = j2;
        this.programSplicePlaybackPositionUs = j3;
        this.componentSpliceList = Collections.unmodifiableList(list);
        this.autoReturn = z5;
        this.breakDurationUs = j4;
        this.uniqueProgramId = i2;
        this.availNum = i3;
        this.availsExpected = i4;
    }

    public /* synthetic */ SpliceInsertCommand(int i2, Parcel parcel) {
        this(parcel);
    }
}
