package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import com.google.android.gms.auth.AccountChangeEvent;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.auth.api.identity.SignInPassword;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.location.places.PlaceReport;
import com.google.android.gms.signin.internal.zaa;
import com.google.android.gms.signin.internal.zag;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import com.google.firebase.Timestamp;
import io.bidmachine.iab.vast.processor.VastAd;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wca implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ wca(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i2 = 0;
        Bundle bundleCreateBundle = null;
        String strCreateString = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        PendingIntent pendingIntent = null;
        SignInPassword signInPassword = null;
        PendingIntent pendingIntent2 = null;
        PendingIntent pendingIntent3 = null;
        GoogleSignInAccount googleSignInAccount = null;
        ConnectionResult connectionResult = null;
        zat zatVar = null;
        ArrayList<String> arrayListCreateStringList = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), 0);
            case 1:
                parcel.getClass();
                return new Timestamp(parcel.readLong(), parcel.readInt());
            case 2:
                return new UrlLinkFrame(parcel);
            case 3:
                return new VastAd(parcel);
            case 4:
                return new VorbisComment(parcel);
            case 5:
                return new com.google.android.exoplayer2.metadata.flac.VorbisComment(parcel);
            case 6:
                return new WrappedParcelable(parcel);
            case 7:
                int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
                int i3 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader) {
                    int header = SafeParcelReader.readHeader(parcel);
                    int fieldId = SafeParcelReader.getFieldId(header);
                    if (fieldId == 1) {
                        i2 = SafeParcelReader.readInt(parcel, header);
                    } else if (fieldId == 2) {
                        i3 = SafeParcelReader.readInt(parcel, header);
                    } else if (fieldId != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header);
                    } else {
                        bundleCreateBundle = SafeParcelReader.createBundle(parcel, header);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
                return new GoogleSignInOptionsExtensionParcelable(i2, i3, bundleCreateBundle);
            case 8:
                int iValidateObjectHeader2 = SafeParcelReader.validateObjectHeader(parcel);
                int i4 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader2) {
                    int header2 = SafeParcelReader.readHeader(parcel);
                    int fieldId2 = SafeParcelReader.getFieldId(header2);
                    if (fieldId2 == 1) {
                        i2 = SafeParcelReader.readInt(parcel, header2);
                    } else if (fieldId2 == 2) {
                        i4 = SafeParcelReader.readInt(parcel, header2);
                    } else if (fieldId2 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header2);
                    } else {
                        intent = (Intent) SafeParcelReader.createParcelable(parcel, header2, Intent.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader2);
                return new zaa(i2, i4, intent);
            case 9:
                int iValidateObjectHeader3 = SafeParcelReader.validateObjectHeader(parcel);
                long j = 0;
                int i5 = 0;
                String strCreateString4 = null;
                String strCreateString5 = null;
                String strCreateString6 = null;
                String strCreateString7 = null;
                Uri uri = null;
                String strCreateString8 = null;
                String strCreateString9 = null;
                ArrayList arrayListCreateTypedList = null;
                String strCreateString10 = null;
                String strCreateString11 = null;
                while (parcel.dataPosition() < iValidateObjectHeader3) {
                    int header3 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header3)) {
                        case 1:
                            i5 = SafeParcelReader.readInt(parcel, header3);
                            break;
                        case 2:
                            strCreateString4 = SafeParcelReader.createString(parcel, header3);
                            break;
                        case 3:
                            strCreateString5 = SafeParcelReader.createString(parcel, header3);
                            break;
                        case 4:
                            strCreateString6 = SafeParcelReader.createString(parcel, header3);
                            break;
                        case 5:
                            strCreateString7 = SafeParcelReader.createString(parcel, header3);
                            break;
                        case 6:
                            uri = (Uri) SafeParcelReader.createParcelable(parcel, header3, Uri.CREATOR);
                            break;
                        case 7:
                            strCreateString8 = SafeParcelReader.createString(parcel, header3);
                            break;
                        case 8:
                            j = SafeParcelReader.readLong(parcel, header3);
                            break;
                        case 9:
                            strCreateString9 = SafeParcelReader.createString(parcel, header3);
                            break;
                        case 10:
                            arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header3, Scope.CREATOR);
                            break;
                        case 11:
                            strCreateString10 = SafeParcelReader.createString(parcel, header3);
                            break;
                        case 12:
                            strCreateString11 = SafeParcelReader.createString(parcel, header3);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header3);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader3);
                return new GoogleSignInAccount(i5, strCreateString4, strCreateString5, strCreateString6, strCreateString7, uri, strCreateString8, j, strCreateString9, arrayListCreateTypedList, strCreateString10, strCreateString11);
            case 10:
                int iValidateObjectHeader4 = SafeParcelReader.validateObjectHeader(parcel);
                int i6 = 0;
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                ArrayList arrayListCreateTypedList2 = null;
                Account account = null;
                String strCreateString12 = null;
                String strCreateString13 = null;
                ArrayList arrayListCreateTypedList3 = null;
                String strCreateString14 = null;
                while (parcel.dataPosition() < iValidateObjectHeader4) {
                    int header4 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header4)) {
                        case 1:
                            i6 = SafeParcelReader.readInt(parcel, header4);
                            break;
                        case 2:
                            arrayListCreateTypedList2 = SafeParcelReader.createTypedList(parcel, header4, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) SafeParcelReader.createParcelable(parcel, header4, Account.CREATOR);
                            break;
                        case 4:
                            z = SafeParcelReader.readBoolean(parcel, header4);
                            break;
                        case 5:
                            z2 = SafeParcelReader.readBoolean(parcel, header4);
                            break;
                        case 6:
                            z3 = SafeParcelReader.readBoolean(parcel, header4);
                            break;
                        case 7:
                            strCreateString12 = SafeParcelReader.createString(parcel, header4);
                            break;
                        case 8:
                            strCreateString13 = SafeParcelReader.createString(parcel, header4);
                            break;
                        case 9:
                            arrayListCreateTypedList3 = SafeParcelReader.createTypedList(parcel, header4, GoogleSignInOptionsExtensionParcelable.CREATOR);
                            break;
                        case 10:
                            strCreateString14 = SafeParcelReader.createString(parcel, header4);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header4);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader4);
                return new GoogleSignInOptions(i6, arrayListCreateTypedList2, account, z, z2, z3, strCreateString12, strCreateString13, arrayListCreateTypedList3, strCreateString14);
            case 11:
                int iValidateObjectHeader5 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString15 = null;
                while (parcel.dataPosition() < iValidateObjectHeader5) {
                    int header5 = SafeParcelReader.readHeader(parcel);
                    int fieldId3 = SafeParcelReader.getFieldId(header5);
                    if (fieldId3 == 1) {
                        arrayListCreateStringList = SafeParcelReader.createStringList(parcel, header5);
                    } else if (fieldId3 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header5);
                    } else {
                        strCreateString15 = SafeParcelReader.createString(parcel, header5);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader5);
                return new zag(arrayListCreateStringList, strCreateString15);
            case 12:
                int iValidateObjectHeader6 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader6) {
                    int header6 = SafeParcelReader.readHeader(parcel);
                    int fieldId4 = SafeParcelReader.getFieldId(header6);
                    if (fieldId4 == 1) {
                        i2 = SafeParcelReader.readInt(parcel, header6);
                    } else if (fieldId4 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header6);
                    } else {
                        zatVar = (zat) SafeParcelReader.createParcelable(parcel, header6, zat.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader6);
                return new zai(i2, zatVar);
            case 13:
                int iValidateObjectHeader7 = SafeParcelReader.validateObjectHeader(parcel);
                zav zavVar = null;
                while (parcel.dataPosition() < iValidateObjectHeader7) {
                    int header7 = SafeParcelReader.readHeader(parcel);
                    int fieldId5 = SafeParcelReader.getFieldId(header7);
                    if (fieldId5 == 1) {
                        i2 = SafeParcelReader.readInt(parcel, header7);
                    } else if (fieldId5 == 2) {
                        connectionResult = (ConnectionResult) SafeParcelReader.createParcelable(parcel, header7, ConnectionResult.CREATOR);
                    } else if (fieldId5 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header7);
                    } else {
                        zavVar = (zav) SafeParcelReader.createParcelable(parcel, header7, zav.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader7);
                return new zak(i2, connectionResult, zavVar);
            case 14:
                int iValidateObjectHeader8 = SafeParcelReader.validateObjectHeader(parcel);
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayListCreateTypedList4 = null;
                String strCreateString16 = null;
                Account account2 = null;
                String strCreateString17 = null;
                String strCreateString18 = null;
                Bundle bundleCreateBundle2 = null;
                while (parcel.dataPosition() < iValidateObjectHeader8) {
                    int header8 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header8)) {
                        case 1:
                            arrayListCreateTypedList4 = SafeParcelReader.createTypedList(parcel, header8, Scope.CREATOR);
                            break;
                        case 2:
                            strCreateString16 = SafeParcelReader.createString(parcel, header8);
                            break;
                        case 3:
                            z4 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 4:
                            z5 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 5:
                            account2 = (Account) SafeParcelReader.createParcelable(parcel, header8, Account.CREATOR);
                            break;
                        case 6:
                            strCreateString17 = SafeParcelReader.createString(parcel, header8);
                            break;
                        case 7:
                            strCreateString18 = SafeParcelReader.createString(parcel, header8);
                            break;
                        case 8:
                            z6 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 9:
                            bundleCreateBundle2 = SafeParcelReader.createBundle(parcel, header8);
                            break;
                        case 10:
                            z7 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header8);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader8);
                return new AuthorizationRequest(arrayListCreateTypedList4, strCreateString16, z4, z5, account2, strCreateString17, strCreateString18, z6, bundleCreateBundle2, z7);
            case 15:
                int iValidateObjectHeader9 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString19 = null;
                String strCreateString20 = null;
                String strCreateString21 = null;
                ArrayList<String> arrayListCreateStringList2 = null;
                GoogleSignInAccount googleSignInAccount2 = null;
                PendingIntent pendingIntent4 = null;
                while (parcel.dataPosition() < iValidateObjectHeader9) {
                    int header9 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header9)) {
                        case 1:
                            strCreateString19 = SafeParcelReader.createString(parcel, header9);
                            break;
                        case 2:
                            strCreateString20 = SafeParcelReader.createString(parcel, header9);
                            break;
                        case 3:
                            strCreateString21 = SafeParcelReader.createString(parcel, header9);
                            break;
                        case 4:
                            arrayListCreateStringList2 = SafeParcelReader.createStringList(parcel, header9);
                            break;
                        case 5:
                            googleSignInAccount2 = (GoogleSignInAccount) SafeParcelReader.createParcelable(parcel, header9, GoogleSignInAccount.CREATOR);
                            break;
                        case 6:
                            pendingIntent4 = (PendingIntent) SafeParcelReader.createParcelable(parcel, header9, PendingIntent.CREATOR);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header9);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader9);
                return new AuthorizationResult(strCreateString19, strCreateString20, strCreateString21, arrayListCreateStringList2, googleSignInAccount2, pendingIntent4);
            case 16:
                int iValidateObjectHeader10 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString22 = "";
                String strCreateString23 = "";
                while (parcel.dataPosition() < iValidateObjectHeader10) {
                    int header10 = SafeParcelReader.readHeader(parcel);
                    int fieldId6 = SafeParcelReader.getFieldId(header10);
                    if (fieldId6 == 4) {
                        strCreateString22 = SafeParcelReader.createString(parcel, header10);
                    } else if (fieldId6 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.createParcelable(parcel, header10, GoogleSignInAccount.CREATOR);
                    } else if (fieldId6 != 8) {
                        SafeParcelReader.skipUnknownField(parcel, header10);
                    } else {
                        strCreateString23 = SafeParcelReader.createString(parcel, header10);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader10);
                return new SignInAccount(strCreateString22, googleSignInAccount, strCreateString23);
            case 17:
                int iValidateObjectHeader11 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader11) {
                    int header11 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header11) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header11);
                    } else {
                        pendingIntent3 = (PendingIntent) SafeParcelReader.createParcelable(parcel, header11, PendingIntent.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader11);
                return new BeginSignInResult(pendingIntent3);
            case 18:
                int iValidateObjectHeader12 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader12) {
                    int header12 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header12) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header12);
                    } else {
                        i2 = SafeParcelReader.readInt(parcel, header12);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader12);
                return new GetPhoneNumberHintIntentRequest(i2);
            case 19:
                int iValidateObjectHeader13 = SafeParcelReader.validateObjectHeader(parcel);
                int i7 = 0;
                boolean z8 = false;
                String strCreateString24 = null;
                String strCreateString25 = null;
                String strCreateString26 = null;
                String strCreateString27 = null;
                while (parcel.dataPosition() < iValidateObjectHeader13) {
                    int header13 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header13)) {
                        case 1:
                            strCreateString24 = SafeParcelReader.createString(parcel, header13);
                            break;
                        case 2:
                            strCreateString25 = SafeParcelReader.createString(parcel, header13);
                            break;
                        case 3:
                            strCreateString26 = SafeParcelReader.createString(parcel, header13);
                            break;
                        case 4:
                            strCreateString27 = SafeParcelReader.createString(parcel, header13);
                            break;
                        case 5:
                            z8 = SafeParcelReader.readBoolean(parcel, header13);
                            break;
                        case 6:
                            i7 = SafeParcelReader.readInt(parcel, header13);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header13);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader13);
                return new GetSignInIntentRequest(strCreateString24, strCreateString25, strCreateString26, i7, z8, strCreateString27);
            case 20:
                int iValidateObjectHeader14 = SafeParcelReader.validateObjectHeader(parcel);
                int i8 = 0;
                PendingIntent pendingIntent5 = null;
                String strCreateString28 = null;
                String strCreateString29 = null;
                ArrayList<String> arrayListCreateStringList3 = null;
                String strCreateString30 = null;
                while (parcel.dataPosition() < iValidateObjectHeader14) {
                    int header14 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header14)) {
                        case 1:
                            pendingIntent5 = (PendingIntent) SafeParcelReader.createParcelable(parcel, header14, PendingIntent.CREATOR);
                            break;
                        case 2:
                            strCreateString28 = SafeParcelReader.createString(parcel, header14);
                            break;
                        case 3:
                            strCreateString29 = SafeParcelReader.createString(parcel, header14);
                            break;
                        case 4:
                            arrayListCreateStringList3 = SafeParcelReader.createStringList(parcel, header14);
                            break;
                        case 5:
                            strCreateString30 = SafeParcelReader.createString(parcel, header14);
                            break;
                        case 6:
                            i8 = SafeParcelReader.readInt(parcel, header14);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header14);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader14);
                return new SaveAccountLinkingTokenRequest(pendingIntent5, strCreateString28, strCreateString29, arrayListCreateStringList3, strCreateString30, i8);
            case 21:
                int iValidateObjectHeader15 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader15) {
                    int header15 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header15) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header15);
                    } else {
                        pendingIntent2 = (PendingIntent) SafeParcelReader.createParcelable(parcel, header15, PendingIntent.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader15);
                return new SaveAccountLinkingTokenResult(pendingIntent2);
            case 22:
                int iValidateObjectHeader16 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString31 = null;
                while (parcel.dataPosition() < iValidateObjectHeader16) {
                    int header16 = SafeParcelReader.readHeader(parcel);
                    int fieldId7 = SafeParcelReader.getFieldId(header16);
                    if (fieldId7 == 1) {
                        signInPassword = (SignInPassword) SafeParcelReader.createParcelable(parcel, header16, SignInPassword.CREATOR);
                    } else if (fieldId7 == 2) {
                        strCreateString31 = SafeParcelReader.createString(parcel, header16);
                    } else if (fieldId7 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header16);
                    } else {
                        i2 = SafeParcelReader.readInt(parcel, header16);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader16);
                return new SavePasswordRequest(signInPassword, strCreateString31, i2);
            case 23:
                int iValidateObjectHeader17 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader17) {
                    int header17 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header17) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header17);
                    } else {
                        pendingIntent = (PendingIntent) SafeParcelReader.createParcelable(parcel, header17, PendingIntent.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader17);
                return new SavePasswordResult(pendingIntent);
            case 24:
                int iValidateObjectHeader18 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString32 = null;
                String strCreateString33 = null;
                String strCreateString34 = null;
                String strCreateString35 = null;
                Uri uri2 = null;
                String strCreateString36 = null;
                String strCreateString37 = null;
                String strCreateString38 = null;
                PublicKeyCredential publicKeyCredential = null;
                while (parcel.dataPosition() < iValidateObjectHeader18) {
                    int header18 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header18)) {
                        case 1:
                            strCreateString32 = SafeParcelReader.createString(parcel, header18);
                            break;
                        case 2:
                            strCreateString33 = SafeParcelReader.createString(parcel, header18);
                            break;
                        case 3:
                            strCreateString34 = SafeParcelReader.createString(parcel, header18);
                            break;
                        case 4:
                            strCreateString35 = SafeParcelReader.createString(parcel, header18);
                            break;
                        case 5:
                            uri2 = (Uri) SafeParcelReader.createParcelable(parcel, header18, Uri.CREATOR);
                            break;
                        case 6:
                            strCreateString36 = SafeParcelReader.createString(parcel, header18);
                            break;
                        case 7:
                            strCreateString37 = SafeParcelReader.createString(parcel, header18);
                            break;
                        case 8:
                            strCreateString38 = SafeParcelReader.createString(parcel, header18);
                            break;
                        case 9:
                            publicKeyCredential = (PublicKeyCredential) SafeParcelReader.createParcelable(parcel, header18, PublicKeyCredential.CREATOR);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header18);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader18);
                return new SignInCredential(strCreateString32, strCreateString33, strCreateString34, strCreateString35, uri2, strCreateString36, strCreateString37, strCreateString38, publicKeyCredential);
            case 25:
                int iValidateObjectHeader19 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString39 = null;
                while (parcel.dataPosition() < iValidateObjectHeader19) {
                    int header19 = SafeParcelReader.readHeader(parcel);
                    int fieldId8 = SafeParcelReader.getFieldId(header19);
                    if (fieldId8 == 1) {
                        strCreateString3 = SafeParcelReader.createString(parcel, header19);
                    } else if (fieldId8 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header19);
                    } else {
                        strCreateString39 = SafeParcelReader.createString(parcel, header19);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader19);
                return new SignInPassword(strCreateString3, strCreateString39);
            case 26:
                int iValidateObjectHeader20 = SafeParcelReader.validateObjectHeader(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iValidateObjectHeader20) {
                    int header20 = SafeParcelReader.readHeader(parcel);
                    int fieldId9 = SafeParcelReader.getFieldId(header20);
                    if (fieldId9 == 2) {
                        strCreateString2 = SafeParcelReader.createString(parcel, header20);
                    } else if (fieldId9 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header20);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) SafeParcelReader.createParcelable(parcel, header20, GoogleSignInOptions.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader20);
                return new SignInConfiguration(strCreateString2, googleSignInOptions);
            case 27:
                int iValidateObjectHeader21 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString40 = null;
                String strCreateString41 = null;
                while (parcel.dataPosition() < iValidateObjectHeader21) {
                    int header21 = SafeParcelReader.readHeader(parcel);
                    int fieldId10 = SafeParcelReader.getFieldId(header21);
                    if (fieldId10 == 1) {
                        i2 = SafeParcelReader.readInt(parcel, header21);
                    } else if (fieldId10 == 2) {
                        strCreateString = SafeParcelReader.createString(parcel, header21);
                    } else if (fieldId10 == 3) {
                        strCreateString40 = SafeParcelReader.createString(parcel, header21);
                    } else if (fieldId10 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header21);
                    } else {
                        strCreateString41 = SafeParcelReader.createString(parcel, header21);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader21);
                return new PlaceReport(i2, strCreateString, strCreateString40, strCreateString41);
            case 28:
                int iValidateObjectHeader22 = SafeParcelReader.validateObjectHeader(parcel);
                long j2 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                String strCreateString42 = null;
                String strCreateString43 = null;
                while (parcel.dataPosition() < iValidateObjectHeader22) {
                    int header22 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header22)) {
                        case 1:
                            i9 = SafeParcelReader.readInt(parcel, header22);
                            break;
                        case 2:
                            j2 = SafeParcelReader.readLong(parcel, header22);
                            break;
                        case 3:
                            strCreateString42 = SafeParcelReader.createString(parcel, header22);
                            break;
                        case 4:
                            i10 = SafeParcelReader.readInt(parcel, header22);
                            break;
                        case 5:
                            i11 = SafeParcelReader.readInt(parcel, header22);
                            break;
                        case 6:
                            strCreateString43 = SafeParcelReader.createString(parcel, header22);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header22);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader22);
                return new AccountChangeEvent(i9, i10, i11, j2, strCreateString42, strCreateString43);
            default:
                int iValidateObjectHeader23 = SafeParcelReader.validateObjectHeader(parcel);
                long j3 = 0;
                int i12 = 0;
                int i13 = 0;
                String strCreateString44 = null;
                byte[] bArrCreateByteArray = null;
                Bundle bundleCreateBundle3 = null;
                while (parcel.dataPosition() < iValidateObjectHeader23) {
                    int header23 = SafeParcelReader.readHeader(parcel);
                    int fieldId11 = SafeParcelReader.getFieldId(header23);
                    if (fieldId11 == 1) {
                        strCreateString44 = SafeParcelReader.createString(parcel, header23);
                    } else if (fieldId11 == 2) {
                        i13 = SafeParcelReader.readInt(parcel, header23);
                    } else if (fieldId11 == 3) {
                        j3 = SafeParcelReader.readLong(parcel, header23);
                    } else if (fieldId11 == 4) {
                        bArrCreateByteArray = SafeParcelReader.createByteArray(parcel, header23);
                    } else if (fieldId11 == 5) {
                        bundleCreateBundle3 = SafeParcelReader.createBundle(parcel, header23);
                    } else if (fieldId11 != 1000) {
                        SafeParcelReader.skipUnknownField(parcel, header23);
                    } else {
                        i12 = SafeParcelReader.readInt(parcel, header23);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader23);
                return new ProxyRequest(i12, strCreateString44, i13, j3, bArrCreateByteArray, bundleCreateBundle3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new TimeSignalCommand[i2];
            case 1:
                return new Timestamp[i2];
            case 2:
                return new UrlLinkFrame[i2];
            case 3:
                return new VastAd[i2];
            case 4:
                return new VorbisComment[i2];
            case 5:
                return new com.google.android.exoplayer2.metadata.flac.VorbisComment[i2];
            case 6:
                return new WrappedParcelable[i2];
            case 7:
                return new GoogleSignInOptionsExtensionParcelable[i2];
            case 8:
                return new zaa[i2];
            case 9:
                return new GoogleSignInAccount[i2];
            case 10:
                return new GoogleSignInOptions[i2];
            case 11:
                return new zag[i2];
            case 12:
                return new zai[i2];
            case 13:
                return new zak[i2];
            case 14:
                return new AuthorizationRequest[i2];
            case 15:
                return new AuthorizationResult[i2];
            case 16:
                return new SignInAccount[i2];
            case 17:
                return new BeginSignInResult[i2];
            case 18:
                return new GetPhoneNumberHintIntentRequest[i2];
            case 19:
                return new GetSignInIntentRequest[i2];
            case 20:
                return new SaveAccountLinkingTokenRequest[i2];
            case 21:
                return new SaveAccountLinkingTokenResult[i2];
            case 22:
                return new SavePasswordRequest[i2];
            case 23:
                return new SavePasswordResult[i2];
            case 24:
                return new SignInCredential[i2];
            case 25:
                return new SignInPassword[i2];
            case 26:
                return new SignInConfiguration[i2];
            case 27:
                return new PlaceReport[i2];
            case 28:
                return new AccountChangeEvent[i2];
            default:
                return new ProxyRequest[i2];
        }
    }
}
