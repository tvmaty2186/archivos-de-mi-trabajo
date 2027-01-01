package defpackage;

import android.media.MediaDescription;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableByte;
import androidx.databinding.ObservableChar;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableLong;
import androidx.databinding.ObservableShort;
import androidx.versionedparcelable.ParcelImpl;
import coil.memory.MemoryCache$Key;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.material.internal.ParcelableSparseBooleanArray;
import com.google.android.material.internal.ParcelableSparseIntArray;
import com.newleaf.app.android.victor.webReward.PrimaryTabParams;
import com.tencent.mmkv.ParcelableMMKV;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ya6 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ ya6(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i2 = 0;
        switch (this.a) {
            case 0:
                return new MediaBrowserCompat$MediaItem(parcel);
            case 1:
                return MediaDescriptionCompat.fromMediaDescription(MediaDescription.CREATOR.createFromParcel(parcel));
            case 2:
                return new MediaMetadataCompat(parcel);
            case 3:
                return new MediaSessionCompat$QueueItem(parcel);
            case 4:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null, null);
            case 5:
                String string = parcel.readString();
                string.getClass();
                int i3 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
                while (i2 < i3) {
                    String string2 = parcel.readString();
                    string2.getClass();
                    String string3 = parcel.readString();
                    string3.getClass();
                    linkedHashMap.put(string2, string3);
                    i2++;
                }
                return new MemoryCache$Key(string, linkedHashMap);
            case 6:
                return new Metadata(parcel);
            case 7:
                return new androidx.media3.common.Metadata(parcel);
            case 8:
                return new MlltFrame(parcel);
            case 9:
                return new MotionPhotoMetadata(i2, parcel);
            case 10:
                return new ObservableBoolean(parcel.readInt() == 1);
            case 11:
                return new ObservableByte(parcel.readByte());
            case 12:
                return new ObservableChar((char) parcel.readInt());
            case 13:
                return new ObservableDouble(parcel.readDouble());
            case 14:
                return new ObservableFloat(parcel.readFloat());
            case 15:
                return new ObservableInt(parcel.readInt());
            case 16:
                return new ObservableLong(parcel.readLong());
            case 17:
                return new ObservableShort((short) parcel.readInt());
            case 18:
                return new ParcelImpl(parcel);
            case 19:
                String string4 = parcel.readString();
                Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) creator.createFromParcel(parcel);
                ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) creator.createFromParcel(parcel);
                String string5 = parcel.readString();
                if (parcelFileDescriptor == null || parcelFileDescriptor2 == null) {
                    return null;
                }
                return new ParcelableMMKV(parcelFileDescriptor.detachFd(), parcelFileDescriptor2.detachFd(), 0, string4, string5);
            case 20:
                return new ParcelableSnapshotMutableDoubleState(parcel.readDouble());
            case 21:
                return new ParcelableSnapshotMutableFloatState(parcel.readFloat());
            case 22:
                return new ParcelableSnapshotMutableIntState(parcel.readInt());
            case 23:
                return new ParcelableSnapshotMutableLongState(parcel.readLong());
            case 24:
                int i4 = parcel.readInt();
                ParcelableSparseBooleanArray parcelableSparseBooleanArray = new ParcelableSparseBooleanArray(i4);
                int[] iArr = new int[i4];
                boolean[] zArr = new boolean[i4];
                parcel.readIntArray(iArr);
                parcel.readBooleanArray(zArr);
                for (int i5 = 0; i5 < i4; i5++) {
                    parcelableSparseBooleanArray.put(iArr[i5], zArr[i5]);
                }
                return parcelableSparseBooleanArray;
            case 25:
                int i6 = parcel.readInt();
                ParcelableSparseIntArray parcelableSparseIntArray = new ParcelableSparseIntArray(i6);
                int[] iArr2 = new int[i6];
                int[] iArr3 = new int[i6];
                parcel.readIntArray(iArr2);
                parcel.readIntArray(iArr3);
                for (int i7 = 0; i7 < i6; i7++) {
                    parcelableSparseIntArray.put(iArr2[i7], iArr3[i7]);
                }
                return parcelableSparseIntArray;
            case 26:
                return new ParcelableVolumeInfo(parcel);
            case 27:
                return new PictureFrame(parcel);
            case 28:
                return new PlaybackStateCompat(parcel);
            default:
                parcel.getClass();
                return new PrimaryTabParams(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new MediaBrowserCompat$MediaItem[i2];
            case 1:
                return new MediaDescriptionCompat[i2];
            case 2:
                return new MediaMetadataCompat[i2];
            case 3:
                return new MediaSessionCompat$QueueItem[i2];
            case 4:
                return new MediaSessionCompat$Token[i2];
            case 5:
                return new MemoryCache$Key[i2];
            case 6:
                return new Metadata[i2];
            case 7:
                return new androidx.media3.common.Metadata[i2];
            case 8:
                return new MlltFrame[i2];
            case 9:
                return new MotionPhotoMetadata[i2];
            case 10:
                return new ObservableBoolean[i2];
            case 11:
                return new ObservableByte[i2];
            case 12:
                return new ObservableChar[i2];
            case 13:
                return new ObservableDouble[i2];
            case 14:
                return new ObservableFloat[i2];
            case 15:
                return new ObservableInt[i2];
            case 16:
                return new ObservableLong[i2];
            case 17:
                return new ObservableShort[i2];
            case 18:
                return new ParcelImpl[i2];
            case 19:
                return new ParcelableMMKV[i2];
            case 20:
                return new ParcelableSnapshotMutableDoubleState[i2];
            case 21:
                return new ParcelableSnapshotMutableFloatState[i2];
            case 22:
                return new ParcelableSnapshotMutableIntState[i2];
            case 23:
                return new ParcelableSnapshotMutableLongState[i2];
            case 24:
                return new ParcelableSparseBooleanArray[i2];
            case 25:
                return new ParcelableSparseIntArray[i2];
            case 26:
                return new ParcelableVolumeInfo[i2];
            case 27:
                return new PictureFrame[i2];
            case 28:
                return new PlaybackStateCompat[i2];
            default:
                return new PrimaryTabParams[i2];
        }
    }
}
