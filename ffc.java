package defpackage;

import android.accounts.Account;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.zzq;
import com.google.android.gms.fido.fido2.api.common.zzs;
import com.google.android.gms.fido.fido2.api.common.zzu;
import com.google.android.gms.fido.u2f.api.common.SignResponseData;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionEvent;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.ActivityTransitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.google.android.gms.measurement.internal.zzog;
import com.google.android.gms.measurement.internal.zzon;
import com.google.android.gms.measurement.internal.zzop;
import com.google.android.gms.measurement.internal.zzor;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzpm;
import com.google.android.play.core.hsdp.protocol.PrewarmRequest;
import com.google.android.play.core.hsdp.protocol.ReportRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ffc implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ ffc(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        String strCreateString = null;
        String strCreateString2 = null;
        ArrayList arrayListCreateTypedList = null;
        ArrayList arrayListCreateTypedList2 = null;
        ArrayList arrayListCreateTypedList3 = null;
        ArrayList<Integer> arrayListCreateIntegerList = null;
        String strCreateString3 = null;
        ArrayList arrayListCreateTypedList4 = null;
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = null;
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = null;
        String strCreateString4 = null;
        byte[] bArrCreateByteArray = null;
        switch (this.a) {
            case 0:
                int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
                long j2 = 0;
                long j3 = 0;
                int i7 = 0;
                ArrayList arrayListCreateTypedList5 = null;
                Bundle bundleCreateBundle = null;
                while (parcel.dataPosition() < iValidateObjectHeader) {
                    int header = SafeParcelReader.readHeader(parcel);
                    int fieldId = SafeParcelReader.getFieldId(header);
                    if (fieldId == 1) {
                        arrayListCreateTypedList5 = SafeParcelReader.createTypedList(parcel, header, DetectedActivity.CREATOR);
                    } else if (fieldId == 2) {
                        j2 = SafeParcelReader.readLong(parcel, header);
                    } else if (fieldId == 3) {
                        j3 = SafeParcelReader.readLong(parcel, header);
                    } else if (fieldId == 4) {
                        i7 = SafeParcelReader.readInt(parcel, header);
                    } else if (fieldId != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header);
                    } else {
                        bundleCreateBundle = SafeParcelReader.createBundle(parcel, header);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
                return new ActivityRecognitionResult(arrayListCreateTypedList5, j2, j3, i7, bundleCreateBundle);
            case 1:
                int iValidateObjectHeader2 = SafeParcelReader.validateObjectHeader(parcel);
                int i8 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader2) {
                    int header2 = SafeParcelReader.readHeader(parcel);
                    int fieldId2 = SafeParcelReader.getFieldId(header2);
                    if (fieldId2 == 2) {
                        i2 = SafeParcelReader.readInt(parcel, header2);
                    } else if (fieldId2 == 3) {
                        strCreateString = SafeParcelReader.createString(parcel, header2);
                    } else if (fieldId2 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header2);
                    } else {
                        i8 = SafeParcelReader.readInt(parcel, header2);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader2);
                return new AuthenticatorErrorResponse(i2, strCreateString, i8);
            case 2:
                int iValidateObjectHeader3 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString5 = null;
                byte[] bArrCreateByteArray2 = null;
                byte[] bArrCreateByteArray3 = null;
                while (parcel.dataPosition() < iValidateObjectHeader3) {
                    int header3 = SafeParcelReader.readHeader(parcel);
                    int fieldId3 = SafeParcelReader.getFieldId(header3);
                    if (fieldId3 == 2) {
                        bArrCreateByteArray = SafeParcelReader.createByteArray(parcel, header3);
                    } else if (fieldId3 == 3) {
                        strCreateString5 = SafeParcelReader.createString(parcel, header3);
                    } else if (fieldId3 == 4) {
                        bArrCreateByteArray2 = SafeParcelReader.createByteArray(parcel, header3);
                    } else if (fieldId3 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header3);
                    } else {
                        bArrCreateByteArray3 = SafeParcelReader.createByteArray(parcel, header3);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader3);
                return new SignResponseData(bArrCreateByteArray, strCreateString5, bArrCreateByteArray2, bArrCreateByteArray3);
            case 3:
                int iValidateObjectHeader4 = SafeParcelReader.validateObjectHeader(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader4) {
                    int header4 = SafeParcelReader.readHeader(parcel);
                    int fieldId4 = SafeParcelReader.getFieldId(header4);
                    if (fieldId4 == 1) {
                        i6 = SafeParcelReader.readInt(parcel, header4);
                    } else if (fieldId4 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header4);
                    } else {
                        i9 = SafeParcelReader.readInt(parcel, header4);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader4);
                return new ActivityTransition(i6, i9);
            case 4:
                int iValidateObjectHeader5 = SafeParcelReader.validateObjectHeader(parcel);
                Boolean booleanObject = null;
                String strCreateString6 = null;
                String strCreateString7 = null;
                while (parcel.dataPosition() < iValidateObjectHeader5) {
                    int header5 = SafeParcelReader.readHeader(parcel);
                    int fieldId5 = SafeParcelReader.getFieldId(header5);
                    if (fieldId5 == 2) {
                        strCreateString4 = SafeParcelReader.createString(parcel, header5);
                    } else if (fieldId5 == 3) {
                        booleanObject = SafeParcelReader.readBooleanObject(parcel, header5);
                    } else if (fieldId5 == 4) {
                        strCreateString6 = SafeParcelReader.createString(parcel, header5);
                    } else if (fieldId5 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header5);
                    } else {
                        strCreateString7 = SafeParcelReader.createString(parcel, header5);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader5);
                return new AuthenticatorSelectionCriteria(strCreateString4, booleanObject, strCreateString6, strCreateString7);
            case 5:
                int iValidateObjectHeader6 = SafeParcelReader.validateObjectHeader(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader6) {
                    int header6 = SafeParcelReader.readHeader(parcel);
                    int fieldId6 = SafeParcelReader.getFieldId(header6);
                    if (fieldId6 == 1) {
                        i5 = SafeParcelReader.readInt(parcel, header6);
                    } else if (fieldId6 == 2) {
                        i10 = SafeParcelReader.readInt(parcel, header6);
                    } else if (fieldId6 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header6);
                    } else {
                        j = SafeParcelReader.readLong(parcel, header6);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader6);
                return new ActivityTransitionEvent(i5, i10, j);
            case 6:
                return new PrewarmRequest(parcel);
            case 7:
                int iValidateObjectHeader7 = SafeParcelReader.validateObjectHeader(parcel);
                int i11 = 0;
                boolean z2 = false;
                boolean z3 = false;
                String strCreateString8 = null;
                Long longObject = null;
                ArrayList<String> arrayListCreateStringList = null;
                String strCreateString9 = null;
                while (parcel.dataPosition() < iValidateObjectHeader7) {
                    int header7 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header7)) {
                        case 1:
                            i11 = SafeParcelReader.readInt(parcel, header7);
                            break;
                        case 2:
                            strCreateString8 = SafeParcelReader.createString(parcel, header7);
                            break;
                        case 3:
                            longObject = SafeParcelReader.readLongObject(parcel, header7);
                            break;
                        case 4:
                            z2 = SafeParcelReader.readBoolean(parcel, header7);
                            break;
                        case 5:
                            z3 = SafeParcelReader.readBoolean(parcel, header7);
                            break;
                        case 6:
                            arrayListCreateStringList = SafeParcelReader.createStringList(parcel, header7);
                            break;
                        case 7:
                            strCreateString9 = SafeParcelReader.createString(parcel, header7);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header7);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader7);
                return new TokenData(i11, strCreateString8, longObject, z2, z3, arrayListCreateStringList, strCreateString9);
            case 8:
                int iValidateObjectHeader8 = SafeParcelReader.validateObjectHeader(parcel);
                Uri uri = null;
                byte[] bArrCreateByteArray4 = null;
                while (parcel.dataPosition() < iValidateObjectHeader8) {
                    int header8 = SafeParcelReader.readHeader(parcel);
                    int fieldId7 = SafeParcelReader.getFieldId(header8);
                    if (fieldId7 == 2) {
                        publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) SafeParcelReader.createParcelable(parcel, header8, PublicKeyCredentialCreationOptions.CREATOR);
                    } else if (fieldId7 == 3) {
                        uri = (Uri) SafeParcelReader.createParcelable(parcel, header8, Uri.CREATOR);
                    } else if (fieldId7 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header8);
                    } else {
                        bArrCreateByteArray4 = SafeParcelReader.createByteArray(parcel, header8);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader8);
                return new BrowserPublicKeyCredentialCreationOptions(publicKeyCredentialCreationOptions, uri, bArrCreateByteArray4);
            case 9:
                int iValidateObjectHeader9 = SafeParcelReader.validateObjectHeader(parcel);
                Uri uri2 = null;
                byte[] bArrCreateByteArray5 = null;
                while (parcel.dataPosition() < iValidateObjectHeader9) {
                    int header9 = SafeParcelReader.readHeader(parcel);
                    int fieldId8 = SafeParcelReader.getFieldId(header9);
                    if (fieldId8 == 2) {
                        publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) SafeParcelReader.createParcelable(parcel, header9, PublicKeyCredentialRequestOptions.CREATOR);
                    } else if (fieldId8 == 3) {
                        uri2 = (Uri) SafeParcelReader.createParcelable(parcel, header9, Uri.CREATOR);
                    } else if (fieldId8 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header9);
                    } else {
                        bArrCreateByteArray5 = SafeParcelReader.createByteArray(parcel, header9);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader9);
                return new BrowserPublicKeyCredentialRequestOptions(publicKeyCredentialRequestOptions, uri2, bArrCreateByteArray5);
            case 10:
                int iValidateObjectHeader10 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString10 = null;
                ArrayList arrayListCreateTypedList6 = null;
                String strCreateString11 = null;
                while (parcel.dataPosition() < iValidateObjectHeader10) {
                    int header10 = SafeParcelReader.readHeader(parcel);
                    int fieldId9 = SafeParcelReader.getFieldId(header10);
                    if (fieldId9 == 1) {
                        arrayListCreateTypedList4 = SafeParcelReader.createTypedList(parcel, header10, ActivityTransition.CREATOR);
                    } else if (fieldId9 == 2) {
                        strCreateString10 = SafeParcelReader.createString(parcel, header10);
                    } else if (fieldId9 == 3) {
                        arrayListCreateTypedList6 = SafeParcelReader.createTypedList(parcel, header10, ClientIdentity.CREATOR);
                    } else if (fieldId9 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header10);
                    } else {
                        strCreateString11 = SafeParcelReader.createString(parcel, header10);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader10);
                return new ActivityTransitionRequest(arrayListCreateTypedList4, strCreateString10, arrayListCreateTypedList6, strCreateString11);
            case 11:
                return new ReportRequest(parcel);
            case 12:
                int iValidateObjectHeader11 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader11) {
                    int header11 = SafeParcelReader.readHeader(parcel);
                    int fieldId10 = SafeParcelReader.getFieldId(header11);
                    if (fieldId10 == 1) {
                        strCreateString3 = SafeParcelReader.createString(parcel, header11);
                    } else if (fieldId10 == 2) {
                        j = SafeParcelReader.readLong(parcel, header11);
                    } else if (fieldId10 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header11);
                    } else {
                        i4 = SafeParcelReader.readInt(parcel, header11);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader11);
                return new zzog(strCreateString3, j, i4);
            case 13:
                int iValidateObjectHeader12 = SafeParcelReader.validateObjectHeader(parcel);
                long j4 = 0;
                long j5 = 0;
                int i12 = 0;
                byte[] bArrCreateByteArray6 = null;
                String strCreateString12 = null;
                Bundle bundleCreateBundle2 = null;
                String strCreateString13 = null;
                while (parcel.dataPosition() < iValidateObjectHeader12) {
                    int header12 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header12)) {
                        case 1:
                            j4 = SafeParcelReader.readLong(parcel, header12);
                            break;
                        case 2:
                            bArrCreateByteArray6 = SafeParcelReader.createByteArray(parcel, header12);
                            break;
                        case 3:
                            strCreateString12 = SafeParcelReader.createString(parcel, header12);
                            break;
                        case 4:
                            bundleCreateBundle2 = SafeParcelReader.createBundle(parcel, header12);
                            break;
                        case 5:
                            i12 = SafeParcelReader.readInt(parcel, header12);
                            break;
                        case 6:
                            j5 = SafeParcelReader.readLong(parcel, header12);
                            break;
                        case 7:
                            strCreateString13 = SafeParcelReader.createString(parcel, header12);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header12);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader12);
                return new zzon(j4, bArrCreateByteArray6, strCreateString12, bundleCreateBundle2, i12, j5, strCreateString13);
            case 14:
                int iValidateObjectHeader13 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader13) {
                    int header13 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header13) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header13);
                    } else {
                        arrayListCreateIntegerList = SafeParcelReader.createIntegerList(parcel, header13);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader13);
                return new zzop(arrayListCreateIntegerList);
            case 15:
                int iValidateObjectHeader14 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader14) {
                    int header14 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header14) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header14);
                    } else {
                        arrayListCreateTypedList3 = SafeParcelReader.createTypedList(parcel, header14, zzon.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader14);
                return new zzor(arrayListCreateTypedList3);
            case 16:
                int iValidateObjectHeader15 = SafeParcelReader.validateObjectHeader(parcel);
                Bundle bundleCreateBundle3 = null;
                while (parcel.dataPosition() < iValidateObjectHeader15) {
                    int header15 = SafeParcelReader.readHeader(parcel);
                    int fieldId11 = SafeParcelReader.getFieldId(header15);
                    if (fieldId11 == 1) {
                        arrayListCreateTypedList2 = SafeParcelReader.createTypedList(parcel, header15, ActivityTransitionEvent.CREATOR);
                    } else if (fieldId11 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header15);
                    } else {
                        bundleCreateBundle3 = SafeParcelReader.createBundle(parcel, header15);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader15);
                return new ActivityTransitionResult(arrayListCreateTypedList2, bundleCreateBundle3);
            case 17:
                int iValidateObjectHeader16 = SafeParcelReader.validateObjectHeader(parcel);
                long j6 = 0;
                int i13 = 0;
                String strCreateString14 = null;
                Long longObject2 = null;
                Float floatObject = null;
                String strCreateString15 = null;
                String strCreateString16 = null;
                Double doubleObject = null;
                while (parcel.dataPosition() < iValidateObjectHeader16) {
                    int header16 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header16)) {
                        case 1:
                            i13 = SafeParcelReader.readInt(parcel, header16);
                            break;
                        case 2:
                            strCreateString14 = SafeParcelReader.createString(parcel, header16);
                            break;
                        case 3:
                            j6 = SafeParcelReader.readLong(parcel, header16);
                            break;
                        case 4:
                            longObject2 = SafeParcelReader.readLongObject(parcel, header16);
                            break;
                        case 5:
                            floatObject = SafeParcelReader.readFloatObject(parcel, header16);
                            break;
                        case 6:
                            strCreateString15 = SafeParcelReader.createString(parcel, header16);
                            break;
                        case 7:
                            strCreateString16 = SafeParcelReader.createString(parcel, header16);
                            break;
                        case 8:
                            doubleObject = SafeParcelReader.readDoubleObject(parcel, header16);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header16);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader16);
                return new zzpm(i13, strCreateString14, j6, longObject2, floatObject, strCreateString15, strCreateString16, doubleObject);
            case 18:
                int iValidateObjectHeader17 = SafeParcelReader.validateObjectHeader(parcel);
                long j7 = 0;
                byte[] bArrCreateByteArray7 = null;
                byte[] bArrCreateByteArray8 = null;
                byte[] bArrCreateByteArray9 = null;
                while (parcel.dataPosition() < iValidateObjectHeader17) {
                    int header17 = SafeParcelReader.readHeader(parcel);
                    int fieldId12 = SafeParcelReader.getFieldId(header17);
                    if (fieldId12 == 1) {
                        j7 = SafeParcelReader.readLong(parcel, header17);
                    } else if (fieldId12 == 2) {
                        bArrCreateByteArray7 = SafeParcelReader.createByteArray(parcel, header17);
                    } else if (fieldId12 == 3) {
                        bArrCreateByteArray8 = SafeParcelReader.createByteArray(parcel, header17);
                    } else if (fieldId12 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header17);
                    } else {
                        bArrCreateByteArray9 = SafeParcelReader.createByteArray(parcel, header17);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader17);
                return new zzq(j7, bArrCreateByteArray7, bArrCreateByteArray8, bArrCreateByteArray9);
            case 19:
                int iValidateObjectHeader18 = SafeParcelReader.validateObjectHeader(parcel);
                int i14 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader18) {
                    int header18 = SafeParcelReader.readHeader(parcel);
                    int fieldId13 = SafeParcelReader.getFieldId(header18);
                    if (fieldId13 == 1) {
                        i3 = SafeParcelReader.readInt(parcel, header18);
                    } else if (fieldId13 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header18);
                    } else {
                        i14 = SafeParcelReader.readInt(parcel, header18);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader18);
                return new DetectedActivity(i3, i14);
            case 20:
                int iValidateObjectHeader19 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString17 = "";
                String strCreateString18 = strCreateString17;
                String strCreateString19 = strCreateString18;
                String strCreateString20 = strCreateString19;
                long j8 = 0;
                long j9 = 0;
                long j10 = 0;
                long j11 = 0;
                long j12 = 0;
                long j13 = 0;
                long j14 = 0;
                long j15 = -2147483648L;
                boolean z4 = false;
                int i15 = 0;
                boolean z5 = false;
                boolean z6 = false;
                int i16 = 0;
                int i17 = 0;
                boolean z7 = true;
                boolean z8 = true;
                int i18 = 100;
                String strCreateString21 = null;
                String strCreateString22 = null;
                String strCreateString23 = null;
                String strCreateString24 = null;
                String strCreateString25 = null;
                String strCreateString26 = null;
                String strCreateString27 = null;
                Boolean booleanObject2 = null;
                ArrayList<String> arrayListCreateStringList2 = null;
                String strCreateString28 = null;
                String strCreateString29 = null;
                String strCreateString30 = null;
                while (parcel.dataPosition() < iValidateObjectHeader19) {
                    int header19 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header19)) {
                        case 2:
                            strCreateString21 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 3:
                            strCreateString22 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 4:
                            strCreateString23 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 5:
                            strCreateString24 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 6:
                            j8 = SafeParcelReader.readLong(parcel, header19);
                            break;
                        case 7:
                            j9 = SafeParcelReader.readLong(parcel, header19);
                            break;
                        case 8:
                            strCreateString25 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 9:
                            z7 = SafeParcelReader.readBoolean(parcel, header19);
                            break;
                        case 10:
                            z4 = SafeParcelReader.readBoolean(parcel, header19);
                            break;
                        case 11:
                            j15 = SafeParcelReader.readLong(parcel, header19);
                            break;
                        case 12:
                            strCreateString26 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 13:
                        case 17:
                        case 20:
                        case 33:
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header19);
                            break;
                        case 14:
                            j10 = SafeParcelReader.readLong(parcel, header19);
                            break;
                        case 15:
                            i15 = SafeParcelReader.readInt(parcel, header19);
                            break;
                        case 16:
                            z8 = SafeParcelReader.readBoolean(parcel, header19);
                            break;
                        case 18:
                            z5 = SafeParcelReader.readBoolean(parcel, header19);
                            break;
                        case 19:
                            strCreateString27 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 21:
                            booleanObject2 = SafeParcelReader.readBooleanObject(parcel, header19);
                            break;
                        case 22:
                            j11 = SafeParcelReader.readLong(parcel, header19);
                            break;
                        case 23:
                            arrayListCreateStringList2 = SafeParcelReader.createStringList(parcel, header19);
                            break;
                        case 24:
                            strCreateString28 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 25:
                            strCreateString17 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 26:
                            strCreateString18 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 27:
                            strCreateString29 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 28:
                            z6 = SafeParcelReader.readBoolean(parcel, header19);
                            break;
                        case 29:
                            j12 = SafeParcelReader.readLong(parcel, header19);
                            break;
                        case 30:
                            i18 = SafeParcelReader.readInt(parcel, header19);
                            break;
                        case 31:
                            strCreateString19 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 32:
                            i16 = SafeParcelReader.readInt(parcel, header19);
                            break;
                        case 34:
                            j13 = SafeParcelReader.readLong(parcel, header19);
                            break;
                        case 35:
                            strCreateString30 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 36:
                            strCreateString20 = SafeParcelReader.createString(parcel, header19);
                            break;
                        case 37:
                            j14 = SafeParcelReader.readLong(parcel, header19);
                            break;
                        case 38:
                            i17 = SafeParcelReader.readInt(parcel, header19);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader19);
                return new zzp(strCreateString21, strCreateString22, strCreateString23, strCreateString24, j8, j9, strCreateString25, z7, z4, j15, strCreateString26, j10, i15, z8, z5, strCreateString27, booleanObject2, j11, arrayListCreateStringList2, strCreateString28, strCreateString17, strCreateString18, strCreateString29, z6, j12, i18, strCreateString19, i16, j13, strCreateString30, strCreateString20, j14, i17);
            case 21:
                int iValidateObjectHeader20 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader20) {
                    int header20 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header20) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header20);
                    } else {
                        arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header20, zzq.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader20);
                return new zzs(arrayListCreateTypedList);
            case 22:
                int iValidateObjectHeader21 = SafeParcelReader.validateObjectHeader(parcel);
                long j16 = 50;
                float f = 0.0f;
                boolean z9 = true;
                long j17 = Long.MAX_VALUE;
                int i19 = Integer.MAX_VALUE;
                while (parcel.dataPosition() < iValidateObjectHeader21) {
                    int header21 = SafeParcelReader.readHeader(parcel);
                    int fieldId14 = SafeParcelReader.getFieldId(header21);
                    if (fieldId14 == 1) {
                        z9 = SafeParcelReader.readBoolean(parcel, header21);
                    } else if (fieldId14 == 2) {
                        j16 = SafeParcelReader.readLong(parcel, header21);
                    } else if (fieldId14 == 3) {
                        f = SafeParcelReader.readFloat(parcel, header21);
                    } else if (fieldId14 == 4) {
                        j17 = SafeParcelReader.readLong(parcel, header21);
                    } else if (fieldId14 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header21);
                    } else {
                        i19 = SafeParcelReader.readInt(parcel, header21);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader21);
                return new com.google.android.gms.location.zzs(z9, j16, f, j17, i19);
            case 23:
                int iValidateObjectHeader22 = SafeParcelReader.validateObjectHeader(parcel);
                int i20 = 0;
                ArrayList<String> arrayListCreateStringList3 = null;
                ArrayList<String> arrayListCreateStringList4 = null;
                ArrayList<String> arrayListCreateStringList5 = null;
                ArrayList<String> arrayListCreateStringList6 = null;
                ArrayList<String> arrayListCreateStringList7 = null;
                while (parcel.dataPosition() < iValidateObjectHeader22) {
                    int header22 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header22)) {
                        case 1:
                            i20 = SafeParcelReader.readInt(parcel, header22);
                            break;
                        case 2:
                            arrayListCreateStringList3 = SafeParcelReader.createStringList(parcel, header22);
                            break;
                        case 3:
                            arrayListCreateStringList4 = SafeParcelReader.createStringList(parcel, header22);
                            break;
                        case 4:
                            arrayListCreateStringList5 = SafeParcelReader.createStringList(parcel, header22);
                            break;
                        case 5:
                            arrayListCreateStringList6 = SafeParcelReader.createStringList(parcel, header22);
                            break;
                        case 6:
                            arrayListCreateStringList7 = SafeParcelReader.createStringList(parcel, header22);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header22);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader22);
                return new com.google.android.gms.auth.api.accounttransfer.zzs(i20, arrayListCreateStringList3, arrayListCreateStringList4, arrayListCreateStringList5, arrayListCreateStringList6, arrayListCreateStringList7);
            case 24:
                int iValidateObjectHeader23 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader23) {
                    int header23 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header23) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header23);
                    } else {
                        z = SafeParcelReader.readBoolean(parcel, header23);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader23);
                return new zzu(z);
            case 25:
                int iValidateObjectHeader24 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader24) {
                    int header24 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header24) != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header24);
                    } else {
                        strCreateString2 = SafeParcelReader.createString(parcel, header24);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader24);
                return new FidoAppIdExtension(strCreateString2);
            case 26:
                int iValidateObjectHeader25 = SafeParcelReader.validateObjectHeader(parcel);
                long j18 = 0;
                boolean z10 = false;
                boolean z11 = false;
                boolean z12 = false;
                String strCreateString31 = null;
                String strCreateString32 = null;
                byte[] bArrCreateByteArray10 = null;
                byte[] bArrCreateByteArray11 = null;
                Account account = null;
                while (parcel.dataPosition() < iValidateObjectHeader25) {
                    int header25 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header25)) {
                        case 1:
                            strCreateString31 = SafeParcelReader.createString(parcel, header25);
                            break;
                        case 2:
                            strCreateString32 = SafeParcelReader.createString(parcel, header25);
                            break;
                        case 3:
                            bArrCreateByteArray10 = SafeParcelReader.createByteArray(parcel, header25);
                            break;
                        case 4:
                            bArrCreateByteArray11 = SafeParcelReader.createByteArray(parcel, header25);
                            break;
                        case 5:
                            z10 = SafeParcelReader.readBoolean(parcel, header25);
                            break;
                        case 6:
                            z11 = SafeParcelReader.readBoolean(parcel, header25);
                            break;
                        case 7:
                            j18 = SafeParcelReader.readLong(parcel, header25);
                            break;
                        case 8:
                            account = (Account) SafeParcelReader.createParcelable(parcel, header25, Account.CREATOR);
                            break;
                        case 9:
                            z12 = SafeParcelReader.readBoolean(parcel, header25);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header25);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader25);
                return new FidoCredentialDetails(strCreateString31, strCreateString32, bArrCreateByteArray10, bArrCreateByteArray11, z10, z11, j18, account, z12);
            default:
                int iValidateObjectHeader26 = SafeParcelReader.validateObjectHeader(parcel);
                long j19 = 0;
                int i21 = 0;
                boolean z13 = false;
                boolean z14 = false;
                while (parcel.dataPosition() < iValidateObjectHeader26) {
                    int header26 = SafeParcelReader.readHeader(parcel);
                    int fieldId15 = SafeParcelReader.getFieldId(header26);
                    if (fieldId15 == 1) {
                        i21 = SafeParcelReader.readInt(parcel, header26);
                    } else if (fieldId15 == 2) {
                        z13 = SafeParcelReader.readBoolean(parcel, header26);
                    } else if (fieldId15 == 3) {
                        j19 = SafeParcelReader.readLong(parcel, header26);
                    } else if (fieldId15 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header26);
                    } else {
                        z14 = SafeParcelReader.readBoolean(parcel, header26);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader26);
                return new DeviceMetaData(i21, z13, z14, j19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new ActivityRecognitionResult[i2];
            case 1:
                return new AuthenticatorErrorResponse[i2];
            case 2:
                return new SignResponseData[i2];
            case 3:
                return new ActivityTransition[i2];
            case 4:
                return new AuthenticatorSelectionCriteria[i2];
            case 5:
                return new ActivityTransitionEvent[i2];
            case 6:
                return new PrewarmRequest[i2];
            case 7:
                return new TokenData[i2];
            case 8:
                return new BrowserPublicKeyCredentialCreationOptions[i2];
            case 9:
                return new BrowserPublicKeyCredentialRequestOptions[i2];
            case 10:
                return new ActivityTransitionRequest[i2];
            case 11:
                return new ReportRequest[i2];
            case 12:
                return new zzog[i2];
            case 13:
                return new zzon[i2];
            case 14:
                return new zzop[i2];
            case 15:
                return new zzor[i2];
            case 16:
                return new ActivityTransitionResult[i2];
            case 17:
                return new zzpm[i2];
            case 18:
                return new zzq[i2];
            case 19:
                return new DetectedActivity[i2];
            case 20:
                return new zzp[i2];
            case 21:
                return new zzs[i2];
            case 22:
                return new com.google.android.gms.location.zzs[i2];
            case 23:
                return new com.google.android.gms.auth.api.accounttransfer.zzs[i2];
            case 24:
                return new zzu[i2];
            case 25:
                return new FidoAppIdExtension[i2];
            case 26:
                return new FidoCredentialDetails[i2];
            default:
                return new DeviceMetaData[i2];
        }
    }
}
