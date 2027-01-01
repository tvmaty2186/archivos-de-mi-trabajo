package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import defpackage.ae6;
import defpackage.iya;
import defpackage.ox3;
import defpackage.wca;
import defpackage.y02;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new wca(5);
    public final String key;
    public final String value;

    public VorbisComment(Parcel parcel) {
        String string = parcel.readString();
        int i2 = iya.a;
        this.key = string;
        this.value = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.key.equals(vorbisComment.key) && this.value.equals(vorbisComment.value)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ ox3 getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    public int hashCode() {
        return this.value.hashCode() + y02.d(527, 31, this.key);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void populateMediaMetadata(ae6 ae6Var) {
        String str = this.key;
        str.getClass();
        switch (str) {
            case "ALBUM":
                ae6Var.c = this.value;
                break;
            case "TITLE":
                ae6Var.a = this.value;
                break;
            case "DESCRIPTION":
                ae6Var.g = this.value;
                break;
            case "ALBUMARTIST":
                ae6Var.d = this.value;
                break;
            case "ARTIST":
                ae6Var.b = this.value;
                break;
        }
    }

    public String toString() {
        return "VC: " + this.key + "=" + this.value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.key);
        parcel.writeString(this.value);
    }

    public VorbisComment(String str, String str2) {
        this.key = str;
        this.value = str2;
    }
}
