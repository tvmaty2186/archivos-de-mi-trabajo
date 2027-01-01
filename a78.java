package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.os.ResultReceiver;
import com.facebook.share.internal.ShareFeedContent;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.ShareMessengerURLActionButton;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.material.datepicker.RangeDateSelector;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.firebase.messaging.RemoteMessage;
import com.newleaf.app.android.victor.player.bean.TagBean;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import io.bidmachine.media3.exoplayer.scheduler.Requirements;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a78 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ a78(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i2 = 0;
        switch (this.a) {
            case 0:
                return new PrivFrame(parcel);
            case 1:
                return new PrivateCommand(i2, parcel);
            case 2:
                RangeDateSelector rangeDateSelector = new RangeDateSelector();
                rangeDateSelector.selectedStartItem = (Long) parcel.readValue(Long.class.getClassLoader());
                rangeDateSelector.selectedEndItem = (Long) parcel.readValue(Long.class.getClassLoader());
                return rangeDateSelector;
            case 3:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 4:
                int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
                Bundle bundleCreateBundle = null;
                while (parcel.dataPosition() < iValidateObjectHeader) {
                    int header = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header) != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header);
                    } else {
                        bundleCreateBundle = SafeParcelReader.createBundle(parcel, header);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
                return new RemoteMessage(bundleCreateBundle);
            case 5:
                return new Requirements(parcel.readInt());
            case 6:
                return new com.google.android.exoplayer2.scheduler.Requirements(parcel.readInt());
            case 7:
                return new ResultReceiver(parcel);
            case 8:
                parcel.getClass();
                return new ShareCameraEffectContent(parcel);
            case 9:
                parcel.getClass();
                return new ShareFeedContent(parcel);
            case 10:
                parcel.getClass();
                return new ShareHashtag(parcel);
            case 11:
                parcel.getClass();
                return new ShareLinkContent(parcel);
            case 12:
                parcel.getClass();
                return new ShareMediaContent(parcel);
            case 13:
                parcel.getClass();
                return new ShareMessengerURLActionButton(parcel);
            case 14:
                parcel.getClass();
                return new SharePhoto(parcel);
            case 15:
                parcel.getClass();
                return new SharePhotoContent(parcel);
            case 16:
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                int i3 = parcel.readInt();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean z = false;
                String string9 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new ShareReportParams(string, string2, string3, string4, i3, string5, string6, string7, string8, string9, z, parcel.readString());
            case 17:
                parcel.getClass();
                return new ShareStoryContent(parcel);
            case 18:
                parcel.getClass();
                return new ShareVideo(parcel);
            case 19:
                parcel.getClass();
                return new ShareVideoContent(parcel);
            case 20:
                SingleDateSelector singleDateSelector = new SingleDateSelector();
                singleDateSelector.selectedItem = (Long) parcel.readValue(Long.class.getClassLoader());
                return singleDateSelector;
            case 21:
                return new SmtaMetadataEntry(i2, parcel);
            case 22:
                return new SpliceInsertCommand(i2, parcel);
            case 23:
                return new SpliceNullCommand();
            case 24:
                return new SpliceScheduleCommand(i2, parcel);
            case 25:
                return new StreamKey(parcel);
            case 26:
                return new io.bidmachine.media3.common.StreamKey(parcel);
            case 27:
                return new androidx.media3.common.StreamKey(parcel);
            case 28:
                parcel.getClass();
                return new TagBean(parcel.readString(), parcel.readInt() != 0);
            default:
                return new TextInformationFrame(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new PrivFrame[i2];
            case 1:
                return new PrivateCommand[i2];
            case 2:
                return new RangeDateSelector[i2];
            case 3:
                return new RatingCompat[i2];
            case 4:
                return new RemoteMessage[i2];
            case 5:
                return new Requirements[i2];
            case 6:
                return new com.google.android.exoplayer2.scheduler.Requirements[i2];
            case 7:
                return new ResultReceiver[i2];
            case 8:
                return new ShareCameraEffectContent[i2];
            case 9:
                return new ShareFeedContent[i2];
            case 10:
                return new ShareHashtag[i2];
            case 11:
                return new ShareLinkContent[i2];
            case 12:
                return new ShareMediaContent[i2];
            case 13:
                return new ShareMessengerURLActionButton[i2];
            case 14:
                return new SharePhoto[i2];
            case 15:
                return new SharePhotoContent[i2];
            case 16:
                return new ShareReportParams[i2];
            case 17:
                return new ShareStoryContent[i2];
            case 18:
                return new ShareVideo[i2];
            case 19:
                return new ShareVideoContent[i2];
            case 20:
                return new SingleDateSelector[i2];
            case 21:
                return new SmtaMetadataEntry[i2];
            case 22:
                return new SpliceInsertCommand[i2];
            case 23:
                return new SpliceNullCommand[i2];
            case 24:
                return new SpliceScheduleCommand[i2];
            case 25:
                return new StreamKey[i2];
            case 26:
                return new io.bidmachine.media3.common.StreamKey[i2];
            case 27:
                return new androidx.media3.common.StreamKey[i2];
            case 28:
                return new TagBean[i2];
            default:
                return new TextInformationFrame[i2];
        }
    }
}
