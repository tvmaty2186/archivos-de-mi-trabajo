package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.databinding.ObservableParcelable;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.share.model.AppGroupCreationContent;
import com.facebook.share.model.CameraEffectArguments;
import com.facebook.share.model.CameraEffectTextures;
import com.facebook.share.model.GameRequestContent;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.rewards.bean.EarnRewardArguments;
import io.bidmachine.media3.exoplayer.offline.DownloadRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ec7 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ ec7(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        int i2 = 0;
        switch (this.a) {
            case 0:
                return new ObservableParcelable(parcel.readParcelable(ec7.class.getClassLoader()));
            case 1:
                parcel.getClass();
                return new ActivityResult(parcel);
            case 2:
                return new ApicFrame(parcel);
            case 3:
                parcel.getClass();
                return new AppGroupCreationContent(parcel);
            case 4:
                String string = parcel.readString();
                string.getClass();
                return new AppInfoTable(parcel.readInt(), string);
            case 5:
                parcel.getClass();
                if (parcel.readInt() != 0) {
                    z = true;
                    z2 = true;
                } else {
                    z = false;
                    z2 = true;
                }
                String string2 = parcel.readString();
                boolean z3 = z2;
                String string3 = parcel.readString();
                int i3 = parcel.readInt();
                boolean z4 = z3;
                String string4 = parcel.readString();
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                int i4 = parcel.readInt();
                boolean z5 = z4;
                int i5 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    z5 = false;
                }
                return new Arguments(z, string2, string3, i3, string4, z4, z4, i4, i5, z5, parcel.readString(), parcel.readInt());
            case 6:
                return new BadgeState$State(parcel);
            case 7:
                return new BinaryFrame(parcel);
            case 8:
                parcel.getClass();
                return new CameraEffectArguments(parcel);
            case 9:
                parcel.getClass();
                return new CameraEffectTextures(parcel);
            case 10:
                return new ChapterFrame(parcel);
            case 11:
                return new ChapterTocFrame(parcel);
            case 12:
                return new CommentFrame(parcel);
            case 13:
                return new ContextChain(parcel);
            case 14:
                return new DateValidatorPointBackward(parcel.readLong(), i2);
            case 15:
                return new DateValidatorPointForward(parcel.readLong(), i2);
            case 16:
                return new DownloadRequest(parcel);
            case 17:
                return new com.google.android.exoplayer2.offline.DownloadRequest(parcel);
            case 18:
                return new DrmInitData(parcel);
            case 19:
                return new io.bidmachine.media3.common.DrmInitData(parcel);
            case 20:
                return new androidx.media3.common.DrmInitData(parcel);
            case 21:
                parcel.getClass();
                return new EarnRewardArguments(parcel.readString());
            case 22:
                return new EventMessage(parcel);
            case 23:
                parcel.getClass();
                return new GameRequestContent(parcel);
            case 24:
                return new GeobFrame(parcel);
            case 25:
                return new IcyHeaders(parcel);
            case 26:
                return new IcyInfo(parcel);
            case 27:
                parcel.getClass();
                return new IntentSenderRequest(parcel);
            case 28:
                return new InternalFrame(parcel);
            default:
                return new MdtaMetadataEntry(i2, parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new ObservableParcelable[i2];
            case 1:
                return new ActivityResult[i2];
            case 2:
                return new ApicFrame[i2];
            case 3:
                return new AppGroupCreationContent[i2];
            case 4:
                return new AppInfoTable[i2];
            case 5:
                return new Arguments[i2];
            case 6:
                return new BadgeState$State[i2];
            case 7:
                return new BinaryFrame[i2];
            case 8:
                return new CameraEffectArguments[i2];
            case 9:
                return new CameraEffectTextures[i2];
            case 10:
                return new ChapterFrame[i2];
            case 11:
                return new ChapterTocFrame[i2];
            case 12:
                return new CommentFrame[i2];
            case 13:
                return new ContextChain[i2];
            case 14:
                return new DateValidatorPointBackward[i2];
            case 15:
                return new DateValidatorPointForward[i2];
            case 16:
                return new DownloadRequest[i2];
            case 17:
                return new com.google.android.exoplayer2.offline.DownloadRequest[i2];
            case 18:
                return new DrmInitData[i2];
            case 19:
                return new io.bidmachine.media3.common.DrmInitData[i2];
            case 20:
                return new androidx.media3.common.DrmInitData[i2];
            case 21:
                return new EarnRewardArguments[i2];
            case 22:
                return new EventMessage[i2];
            case 23:
                return new GameRequestContent[i2];
            case 24:
                return new GeobFrame[i2];
            case 25:
                return new IcyHeaders[i2];
            case 26:
                return new IcyInfo[i2];
            case 27:
                return new IntentSenderRequest[i2];
            case 28:
                return new InternalFrame[i2];
            default:
                return new MdtaMetadataEntry[i2];
        }
    }
}
