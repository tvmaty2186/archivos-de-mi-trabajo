package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.zzd;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import com.google.android.gms.fido.fido2.api.common.UserVerificationRequirement;
import com.google.android.gms.fido.fido2.api.common.UvmEntries;
import com.google.android.gms.fido.fido2.api.common.UvmEntry;
import com.google.android.gms.fido.fido2.api.common.zzab;
import com.google.android.gms.fido.fido2.api.common.zzad;
import com.google.android.gms.fido.fido2.api.common.zzag;
import com.google.android.gms.fido.fido2.api.common.zzai;
import com.google.android.gms.fido.fido2.api.common.zzak;
import com.google.android.gms.fido.fido2.api.common.zzaw;
import com.google.android.gms.fido.fido2.api.common.zzbc;
import com.google.android.gms.fido.fido2.api.common.zzz;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;
import com.google.android.gms.internal.fido.zzgx;
import com.google.android.gms.internal.location.zzbe;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.zzbo;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzap;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzpm;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t9c implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ t9c(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i2 = 1000;
        long j = 0;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z3 = false;
        boolean z4 = false;
        Intent intent = null;
        zzbo[] zzboVarArr = null;
        ArrayList arrayListCreateTypedList = null;
        String strCreateString = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        String strCreateString4 = null;
        byte[] bArrCreateByteArray = null;
        ArrayList arrayListCreateTypedList2 = null;
        String strCreateString5 = null;
        String strCreateString6 = null;
        String strCreateString7 = null;
        Bundle bundleCreateBundle = null;
        byte[][] bArrCreateByteArrayArray = null;
        String strCreateString8 = null;
        switch (this.a) {
            case 0:
                int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader) {
                    int header = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header);
                    } else {
                        intent = (Intent) SafeParcelReader.createParcelable(parcel, header, Intent.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
                return new CloudMessage(intent);
            case 1:
                int iValidateObjectHeader2 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader2) {
                    int header2 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header2) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header2);
                    } else {
                        z = SafeParcelReader.readBoolean(parcel, header2);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader2);
                return new zzz(z);
            case 2:
                int iValidateObjectHeader3 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader3) {
                    int header3 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header3) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header3);
                    } else {
                        j = SafeParcelReader.readLong(parcel, header3);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader3);
                return new zzab(j);
            case 3:
                int iValidateObjectHeader4 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader4) {
                    int header4 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header4) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header4);
                    } else {
                        z4 = SafeParcelReader.readBoolean(parcel, header4);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader4);
                return new zzad(z4);
            case 4:
                int iValidateObjectHeader5 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader5) {
                    int header5 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header5) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header5);
                    } else {
                        z3 = SafeParcelReader.readBoolean(parcel, header5);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader5);
                return new GoogleThirdPartyPaymentExtension(z3);
            case 5:
                int iValidateObjectHeader6 = SafeParcelReader.validateObjectHeader(parcel);
                long j2 = 0;
                long j3 = 0;
                int i7 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader6) {
                    int header6 = SafeParcelReader.readHeader(parcel);
                    int fieldId = SafeParcelReader.getFieldId(header6);
                    if (fieldId == 1) {
                        j2 = SafeParcelReader.readLong(parcel, header6);
                    } else if (fieldId == 2) {
                        i7 = SafeParcelReader.readInt(parcel, header6);
                    } else if (fieldId != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header6);
                    } else {
                        j3 = SafeParcelReader.readLong(parcel, header6);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader6);
                return new zzae(j2, i7, j3);
            case 6:
                int iValidateObjectHeader7 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader7) {
                    int header7 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header7) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header7);
                    } else {
                        strCreateString8 = SafeParcelReader.createString(parcel, header7);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader7);
                return new zzag(strCreateString8);
            case 7:
                int iValidateObjectHeader8 = SafeParcelReader.validateObjectHeader(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                boolean z5 = false;
                String strCreateString9 = null;
                String strCreateString10 = null;
                zzpm zzpmVar = null;
                String strCreateString11 = null;
                zzbl zzblVar = null;
                zzbl zzblVar2 = null;
                zzbl zzblVar3 = null;
                while (parcel.dataPosition() < iValidateObjectHeader8) {
                    int header8 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header8)) {
                        case 2:
                            strCreateString9 = SafeParcelReader.createString(parcel, header8);
                            break;
                        case 3:
                            strCreateString10 = SafeParcelReader.createString(parcel, header8);
                            break;
                        case 4:
                            zzpmVar = (zzpm) SafeParcelReader.createParcelable(parcel, header8, zzpm.CREATOR);
                            break;
                        case 5:
                            j4 = SafeParcelReader.readLong(parcel, header8);
                            break;
                        case 6:
                            z5 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 7:
                            strCreateString11 = SafeParcelReader.createString(parcel, header8);
                            break;
                        case 8:
                            zzblVar = (zzbl) SafeParcelReader.createParcelable(parcel, header8, zzbl.CREATOR);
                            break;
                        case 9:
                            j5 = SafeParcelReader.readLong(parcel, header8);
                            break;
                        case 10:
                            zzblVar2 = (zzbl) SafeParcelReader.createParcelable(parcel, header8, zzbl.CREATOR);
                            break;
                        case 11:
                            j6 = SafeParcelReader.readLong(parcel, header8);
                            break;
                        case 12:
                            zzblVar3 = (zzbl) SafeParcelReader.createParcelable(parcel, header8, zzbl.CREATOR);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header8);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader8);
                return new com.google.android.gms.measurement.internal.zzag(strCreateString9, strCreateString10, zzpmVar, j4, z5, strCreateString11, zzblVar, j5, zzblVar2, j6, zzblVar3);
            case 8:
                int iValidateObjectHeader9 = SafeParcelReader.validateObjectHeader(parcel);
                int i8 = 0;
                byte[] bArrCreateByteArray2 = null;
                byte[] bArrCreateByteArray3 = null;
                byte[] bArrCreateByteArray4 = null;
                while (parcel.dataPosition() < iValidateObjectHeader9) {
                    int header9 = SafeParcelReader.readHeader(parcel);
                    int fieldId2 = SafeParcelReader.getFieldId(header9);
                    if (fieldId2 == 1) {
                        bArrCreateByteArray2 = SafeParcelReader.createByteArray(parcel, header9);
                    } else if (fieldId2 == 2) {
                        bArrCreateByteArray3 = SafeParcelReader.createByteArray(parcel, header9);
                    } else if (fieldId2 == 3) {
                        bArrCreateByteArray4 = SafeParcelReader.createByteArray(parcel, header9);
                    } else if (fieldId2 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header9);
                    } else {
                        i8 = SafeParcelReader.readInt(parcel, header9);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader9);
                return new zzai(bArrCreateByteArray2 == null ? null : zzgx.zzl(bArrCreateByteArray2, 0, bArrCreateByteArray2.length), bArrCreateByteArray3 == null ? null : zzgx.zzl(bArrCreateByteArray3, 0, bArrCreateByteArray3.length), bArrCreateByteArray4 != null ? zzgx.zzl(bArrCreateByteArray4, 0, bArrCreateByteArray4.length) : null, i8);
            case 9:
                int iValidateObjectHeader10 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader10) {
                    int header10 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header10) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header10);
                    } else {
                        bArrCreateByteArrayArray = SafeParcelReader.createByteArrayArray(parcel, header10);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader10);
                return new zzak(bArrCreateByteArrayArray);
            case 10:
                int iValidateObjectHeader11 = SafeParcelReader.validateObjectHeader(parcel);
                PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = null;
                PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = null;
                byte[] bArrCreateByteArray5 = null;
                ArrayList arrayListCreateTypedList3 = null;
                Double doubleObject = null;
                ArrayList arrayListCreateTypedList4 = null;
                AuthenticatorSelectionCriteria authenticatorSelectionCriteria = null;
                Integer integerObject = null;
                TokenBinding tokenBinding = null;
                String strCreateString12 = null;
                AuthenticationExtensions authenticationExtensions = null;
                String strCreateString13 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < iValidateObjectHeader11) {
                    int header11 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header11)) {
                        case 2:
                            publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) SafeParcelReader.createParcelable(parcel, header11, PublicKeyCredentialRpEntity.CREATOR);
                            break;
                        case 3:
                            publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) SafeParcelReader.createParcelable(parcel, header11, PublicKeyCredentialUserEntity.CREATOR);
                            break;
                        case 4:
                            bArrCreateByteArray5 = SafeParcelReader.createByteArray(parcel, header11);
                            break;
                        case 5:
                            arrayListCreateTypedList3 = SafeParcelReader.createTypedList(parcel, header11, PublicKeyCredentialParameters.CREATOR);
                            break;
                        case 6:
                            doubleObject = SafeParcelReader.readDoubleObject(parcel, header11);
                            break;
                        case 7:
                            arrayListCreateTypedList4 = SafeParcelReader.createTypedList(parcel, header11, PublicKeyCredentialDescriptor.CREATOR);
                            break;
                        case 8:
                            authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) SafeParcelReader.createParcelable(parcel, header11, AuthenticatorSelectionCriteria.CREATOR);
                            break;
                        case 9:
                            integerObject = SafeParcelReader.readIntegerObject(parcel, header11);
                            break;
                        case 10:
                            tokenBinding = (TokenBinding) SafeParcelReader.createParcelable(parcel, header11, TokenBinding.CREATOR);
                            break;
                        case 11:
                            strCreateString12 = SafeParcelReader.createString(parcel, header11);
                            break;
                        case 12:
                            authenticationExtensions = (AuthenticationExtensions) SafeParcelReader.createParcelable(parcel, header11, AuthenticationExtensions.CREATOR);
                            break;
                        case 13:
                            strCreateString13 = SafeParcelReader.createString(parcel, header11);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) SafeParcelReader.createParcelable(parcel, header11, ResultReceiver.CREATOR);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header11);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader11);
                return new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArrCreateByteArray5, arrayListCreateTypedList3, doubleObject, arrayListCreateTypedList4, authenticatorSelectionCriteria, integerObject, tokenBinding, strCreateString12, authenticationExtensions, strCreateString13, resultReceiver);
            case 11:
                int iValidateObjectHeader12 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader12) {
                    int header12 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header12) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header12);
                    } else {
                        bundleCreateBundle = SafeParcelReader.createBundle(parcel, header12);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader12);
                return new zzap(bundleCreateBundle);
            case 12:
                int iValidateObjectHeader13 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString14 = null;
                String strCreateString15 = null;
                byte[] bArrCreateByteArray6 = null;
                AuthenticatorAttestationResponse authenticatorAttestationResponse = null;
                AuthenticatorAssertionResponse authenticatorAssertionResponse = null;
                AuthenticatorErrorResponse authenticatorErrorResponse = null;
                AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = null;
                String strCreateString16 = null;
                String strCreateString17 = null;
                while (parcel.dataPosition() < iValidateObjectHeader13) {
                    int header13 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header13)) {
                        case 1:
                            strCreateString14 = SafeParcelReader.createString(parcel, header13);
                            break;
                        case 2:
                            strCreateString15 = SafeParcelReader.createString(parcel, header13);
                            break;
                        case 3:
                            bArrCreateByteArray6 = SafeParcelReader.createByteArray(parcel, header13);
                            break;
                        case 4:
                            authenticatorAttestationResponse = (AuthenticatorAttestationResponse) SafeParcelReader.createParcelable(parcel, header13, AuthenticatorAttestationResponse.CREATOR);
                            break;
                        case 5:
                            authenticatorAssertionResponse = (AuthenticatorAssertionResponse) SafeParcelReader.createParcelable(parcel, header13, AuthenticatorAssertionResponse.CREATOR);
                            break;
                        case 6:
                            authenticatorErrorResponse = (AuthenticatorErrorResponse) SafeParcelReader.createParcelable(parcel, header13, AuthenticatorErrorResponse.CREATOR);
                            break;
                        case 7:
                            authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) SafeParcelReader.createParcelable(parcel, header13, AuthenticationExtensionsClientOutputs.CREATOR);
                            break;
                        case 8:
                            strCreateString16 = SafeParcelReader.createString(parcel, header13);
                            break;
                        case 9:
                            strCreateString17 = SafeParcelReader.createString(parcel, header13);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header13);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader13);
                return new PublicKeyCredential(strCreateString14, strCreateString15, bArrCreateByteArray6, authenticatorAttestationResponse, authenticatorAssertionResponse, authenticatorErrorResponse, authenticationExtensionsClientOutputs, strCreateString16, strCreateString17);
            case 13:
                int iValidateObjectHeader14 = SafeParcelReader.validateObjectHeader(parcel);
                byte[] bArrCreateByteArray7 = null;
                ArrayList arrayListCreateTypedList5 = null;
                while (parcel.dataPosition() < iValidateObjectHeader14) {
                    int header14 = SafeParcelReader.readHeader(parcel);
                    int fieldId3 = SafeParcelReader.getFieldId(header14);
                    if (fieldId3 == 2) {
                        strCreateString7 = SafeParcelReader.createString(parcel, header14);
                    } else if (fieldId3 == 3) {
                        bArrCreateByteArray7 = SafeParcelReader.createByteArray(parcel, header14);
                    } else if (fieldId3 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header14);
                    } else {
                        arrayListCreateTypedList5 = SafeParcelReader.createTypedList(parcel, header14, Transport.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader14);
                return new PublicKeyCredentialDescriptor(strCreateString7, bArrCreateByteArray7, arrayListCreateTypedList5);
            case 14:
                int iValidateObjectHeader15 = SafeParcelReader.validateObjectHeader(parcel);
                Integer integerObject2 = null;
                while (parcel.dataPosition() < iValidateObjectHeader15) {
                    int header15 = SafeParcelReader.readHeader(parcel);
                    int fieldId4 = SafeParcelReader.getFieldId(header15);
                    if (fieldId4 == 2) {
                        strCreateString6 = SafeParcelReader.createString(parcel, header15);
                    } else if (fieldId4 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header15);
                    } else {
                        integerObject2 = SafeParcelReader.readIntegerObject(parcel, header15);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader15);
                return new PublicKeyCredentialParameters(strCreateString6, integerObject2.intValue());
            case 15:
                int iValidateObjectHeader16 = SafeParcelReader.validateObjectHeader(parcel);
                byte[] bArrCreateByteArray8 = null;
                Double doubleObject2 = null;
                String strCreateString18 = null;
                ArrayList arrayListCreateTypedList6 = null;
                Integer integerObject3 = null;
                TokenBinding tokenBinding2 = null;
                String strCreateString19 = null;
                AuthenticationExtensions authenticationExtensions2 = null;
                Long longObject = null;
                String strCreateString20 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < iValidateObjectHeader16) {
                    int header16 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header16)) {
                        case 2:
                            bArrCreateByteArray8 = SafeParcelReader.createByteArray(parcel, header16);
                            break;
                        case 3:
                            doubleObject2 = SafeParcelReader.readDoubleObject(parcel, header16);
                            break;
                        case 4:
                            strCreateString18 = SafeParcelReader.createString(parcel, header16);
                            break;
                        case 5:
                            arrayListCreateTypedList6 = SafeParcelReader.createTypedList(parcel, header16, PublicKeyCredentialDescriptor.CREATOR);
                            break;
                        case 6:
                            integerObject3 = SafeParcelReader.readIntegerObject(parcel, header16);
                            break;
                        case 7:
                            tokenBinding2 = (TokenBinding) SafeParcelReader.createParcelable(parcel, header16, TokenBinding.CREATOR);
                            break;
                        case 8:
                            strCreateString19 = SafeParcelReader.createString(parcel, header16);
                            break;
                        case 9:
                            authenticationExtensions2 = (AuthenticationExtensions) SafeParcelReader.createParcelable(parcel, header16, AuthenticationExtensions.CREATOR);
                            break;
                        case 10:
                            longObject = SafeParcelReader.readLongObject(parcel, header16);
                            break;
                        case 11:
                            strCreateString20 = SafeParcelReader.createString(parcel, header16);
                            break;
                        case 12:
                            resultReceiver2 = (ResultReceiver) SafeParcelReader.createParcelable(parcel, header16, ResultReceiver.CREATOR);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header16);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader16);
                return new PublicKeyCredentialRequestOptions(bArrCreateByteArray8, doubleObject2, strCreateString18, arrayListCreateTypedList6, integerObject3, tokenBinding2, strCreateString19, authenticationExtensions2, longObject, strCreateString20, resultReceiver2);
            case 16:
                int iValidateObjectHeader17 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString21 = null;
                String strCreateString22 = null;
                while (parcel.dataPosition() < iValidateObjectHeader17) {
                    int header17 = SafeParcelReader.readHeader(parcel);
                    int fieldId5 = SafeParcelReader.getFieldId(header17);
                    if (fieldId5 == 2) {
                        strCreateString5 = SafeParcelReader.createString(parcel, header17);
                    } else if (fieldId5 == 3) {
                        strCreateString21 = SafeParcelReader.createString(parcel, header17);
                    } else if (fieldId5 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header17);
                    } else {
                        strCreateString22 = SafeParcelReader.createString(parcel, header17);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader17);
                return new PublicKeyCredentialRpEntity(strCreateString5, strCreateString21, strCreateString22);
            case 17:
                int iValidateObjectHeader18 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString23 = "";
                String strCreateString24 = null;
                while (parcel.dataPosition() < iValidateObjectHeader18) {
                    int header18 = SafeParcelReader.readHeader(parcel);
                    int fieldId6 = SafeParcelReader.getFieldId(header18);
                    if (fieldId6 == 1) {
                        arrayListCreateTypedList2 = SafeParcelReader.createTypedList(parcel, header18, zzbe.CREATOR);
                    } else if (fieldId6 == 2) {
                        i6 = SafeParcelReader.readInt(parcel, header18);
                    } else if (fieldId6 == 3) {
                        strCreateString23 = SafeParcelReader.createString(parcel, header18);
                    } else if (fieldId6 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header18);
                    } else {
                        strCreateString24 = SafeParcelReader.createString(parcel, header18);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader18);
                return new GeofencingRequest(arrayListCreateTypedList2, i6, strCreateString23, strCreateString24);
            case 18:
                int iValidateObjectHeader19 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString25 = null;
                String strCreateString26 = null;
                String strCreateString27 = null;
                while (parcel.dataPosition() < iValidateObjectHeader19) {
                    int header19 = SafeParcelReader.readHeader(parcel);
                    int fieldId7 = SafeParcelReader.getFieldId(header19);
                    if (fieldId7 == 2) {
                        bArrCreateByteArray = SafeParcelReader.createByteArray(parcel, header19);
                    } else if (fieldId7 == 3) {
                        strCreateString25 = SafeParcelReader.createString(parcel, header19);
                    } else if (fieldId7 == 4) {
                        strCreateString26 = SafeParcelReader.createString(parcel, header19);
                    } else if (fieldId7 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header19);
                    } else {
                        strCreateString27 = SafeParcelReader.createString(parcel, header19);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader19);
                return new PublicKeyCredentialUserEntity(bArrCreateByteArray, strCreateString25, strCreateString26, strCreateString27);
            case 19:
                int iValidateObjectHeader20 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader20) {
                    int header20 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header20) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header20);
                    } else {
                        strCreateString4 = SafeParcelReader.createString(parcel, header20);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader20);
                return new zzaw(strCreateString4);
            case 20:
                int iValidateObjectHeader21 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString28 = null;
                while (parcel.dataPosition() < iValidateObjectHeader21) {
                    int header21 = SafeParcelReader.readHeader(parcel);
                    int fieldId8 = SafeParcelReader.getFieldId(header21);
                    if (fieldId8 == 2) {
                        strCreateString3 = SafeParcelReader.createString(parcel, header21);
                    } else if (fieldId8 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header21);
                    } else {
                        strCreateString28 = SafeParcelReader.createString(parcel, header21);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader21);
                return new TokenBinding(strCreateString3, strCreateString28);
            case 21:
                int iValidateObjectHeader22 = SafeParcelReader.validateObjectHeader(parcel);
                int i9 = 0;
                Account account = null;
                while (parcel.dataPosition() < iValidateObjectHeader22) {
                    int header22 = SafeParcelReader.readHeader(parcel);
                    int fieldId9 = SafeParcelReader.getFieldId(header22);
                    if (fieldId9 == 1) {
                        i5 = SafeParcelReader.readInt(parcel, header22);
                    } else if (fieldId9 == 2) {
                        i9 = SafeParcelReader.readInt(parcel, header22);
                    } else if (fieldId9 == 3) {
                        strCreateString2 = SafeParcelReader.createString(parcel, header22);
                    } else if (fieldId9 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header22);
                    } else {
                        account = (Account) SafeParcelReader.createParcelable(parcel, header22, Account.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader22);
                return new AccountChangeEventsRequest(i5, i9, strCreateString2, account);
            case 22:
                int iValidateObjectHeader23 = SafeParcelReader.validateObjectHeader(parcel);
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                PendingIntent pendingIntent = null;
                Bundle bundleCreateBundle2 = null;
                byte[] bArrCreateByteArray9 = null;
                while (parcel.dataPosition() < iValidateObjectHeader23) {
                    int header23 = SafeParcelReader.readHeader(parcel);
                    int fieldId10 = SafeParcelReader.getFieldId(header23);
                    if (fieldId10 == 1) {
                        i11 = SafeParcelReader.readInt(parcel, header23);
                    } else if (fieldId10 == 2) {
                        pendingIntent = (PendingIntent) SafeParcelReader.createParcelable(parcel, header23, PendingIntent.CREATOR);
                    } else if (fieldId10 == 3) {
                        i12 = SafeParcelReader.readInt(parcel, header23);
                    } else if (fieldId10 == 4) {
                        bundleCreateBundle2 = SafeParcelReader.createBundle(parcel, header23);
                    } else if (fieldId10 == 5) {
                        bArrCreateByteArray9 = SafeParcelReader.createByteArray(parcel, header23);
                    } else if (fieldId10 != 1000) {
                        SafeParcelReader.skipUnknownField(parcel, header23);
                    } else {
                        i10 = SafeParcelReader.readInt(parcel, header23);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader23);
                return new ProxyResponse(i10, i11, pendingIntent, i12, bundleCreateBundle2, bArrCreateByteArray9);
            case 23:
                return new zzd(parcel.readStrongBinder());
            case 24:
                int iValidateObjectHeader24 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString29 = null;
                while (parcel.dataPosition() < iValidateObjectHeader24) {
                    int header24 = SafeParcelReader.readHeader(parcel);
                    int fieldId11 = SafeParcelReader.getFieldId(header24);
                    if (fieldId11 == 2) {
                        i4 = SafeParcelReader.readInt(parcel, header24);
                    } else if (fieldId11 == 3) {
                        strCreateString = SafeParcelReader.createString(parcel, header24);
                    } else if (fieldId11 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header24);
                    } else {
                        strCreateString29 = SafeParcelReader.createString(parcel, header24);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader24);
                return new ChannelIdValue(i4, strCreateString, strCreateString29);
            case 25:
                int iValidateObjectHeader25 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader25) {
                    int header25 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header25) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header25);
                    } else {
                        z2 = SafeParcelReader.readBoolean(parcel, header25);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader25);
                return new UserVerificationMethodExtension(z2);
            case 26:
                try {
                    return UserVerificationRequirement.fromString(parcel.readString());
                } catch (zzbc e) {
                    kd4.k(e);
                    return null;
                }
            case 27:
                int iValidateObjectHeader26 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader26) {
                    int header26 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header26) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header26);
                    } else {
                        arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header26, UvmEntry.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader26);
                return new UvmEntries(arrayListCreateTypedList);
            case 28:
                int iValidateObjectHeader27 = SafeParcelReader.validateObjectHeader(parcel);
                int i13 = 1;
                int i14 = 1;
                while (parcel.dataPosition() < iValidateObjectHeader27) {
                    int header27 = SafeParcelReader.readHeader(parcel);
                    int fieldId12 = SafeParcelReader.getFieldId(header27);
                    if (fieldId12 == 1) {
                        i13 = SafeParcelReader.readInt(parcel, header27);
                    } else if (fieldId12 == 2) {
                        i14 = SafeParcelReader.readInt(parcel, header27);
                    } else if (fieldId12 == 3) {
                        j = SafeParcelReader.readLong(parcel, header27);
                    } else if (fieldId12 == 4) {
                        i2 = SafeParcelReader.readInt(parcel, header27);
                    } else if (fieldId12 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header27);
                    } else {
                        zzboVarArr = (zzbo[]) SafeParcelReader.createTypedArray(parcel, header27, zzbo.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader27);
                LocationAvailability locationAvailability = new LocationAvailability();
                locationAvailability.d = i2;
                locationAvailability.a = i13;
                locationAvailability.b = i14;
                locationAvailability.c = j;
                locationAvailability.e = zzboVarArr;
                return locationAvailability;
            default:
                int iValidateObjectHeader28 = SafeParcelReader.validateObjectHeader(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader28) {
                    int header28 = SafeParcelReader.readHeader(parcel);
                    int fieldId13 = SafeParcelReader.getFieldId(header28);
                    if (fieldId13 == 1) {
                        i3 = SafeParcelReader.readInt(parcel, header28);
                    } else if (fieldId13 == 2) {
                        s = SafeParcelReader.readShort(parcel, header28);
                    } else if (fieldId13 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header28);
                    } else {
                        s2 = SafeParcelReader.readShort(parcel, header28);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader28);
                return new UvmEntry(i3, s, s2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new CloudMessage[i2];
            case 1:
                return new zzz[i2];
            case 2:
                return new zzab[i2];
            case 3:
                return new zzad[i2];
            case 4:
                return new GoogleThirdPartyPaymentExtension[i2];
            case 5:
                return new zzae[i2];
            case 6:
                return new zzag[i2];
            case 7:
                return new com.google.android.gms.measurement.internal.zzag[i2];
            case 8:
                return new zzai[i2];
            case 9:
                return new zzak[i2];
            case 10:
                return new PublicKeyCredentialCreationOptions[i2];
            case 11:
                return new zzap[i2];
            case 12:
                return new PublicKeyCredential[i2];
            case 13:
                return new PublicKeyCredentialDescriptor[i2];
            case 14:
                return new PublicKeyCredentialParameters[i2];
            case 15:
                return new PublicKeyCredentialRequestOptions[i2];
            case 16:
                return new PublicKeyCredentialRpEntity[i2];
            case 17:
                return new GeofencingRequest[i2];
            case 18:
                return new PublicKeyCredentialUserEntity[i2];
            case 19:
                return new zzaw[i2];
            case 20:
                return new TokenBinding[i2];
            case 21:
                return new AccountChangeEventsRequest[i2];
            case 22:
                return new ProxyResponse[i2];
            case 23:
                return new zzd[i2];
            case 24:
                return new ChannelIdValue[i2];
            case 25:
                return new UserVerificationMethodExtension[i2];
            case 26:
                return new UserVerificationRequirement[i2];
            case 27:
                return new UvmEntries[i2];
            case 28:
                return new LocationAvailability[i2];
            default:
                return new UvmEntry[i2];
        }
    }
}
