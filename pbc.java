package defpackage;

import android.app.PendingIntent;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.AccountChangeEvent;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import com.google.android.gms.fido.fido2.api.common.UvmEntries;
import com.google.android.gms.fido.fido2.api.common.zzab;
import com.google.android.gms.fido.fido2.api.common.zzad;
import com.google.android.gms.fido.fido2.api.common.zzag;
import com.google.android.gms.fido.fido2.api.common.zzai;
import com.google.android.gms.fido.fido2.api.common.zzak;
import com.google.android.gms.fido.fido2.api.common.zzaw;
import com.google.android.gms.fido.fido2.api.common.zzf;
import com.google.android.gms.fido.fido2.api.common.zzh;
import com.google.android.gms.fido.fido2.api.common.zzs;
import com.google.android.gms.fido.fido2.api.common.zzu;
import com.google.android.gms.fido.fido2.api.common.zzz;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;
import com.google.android.gms.fido.u2f.api.common.ErrorCode;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.google.android.gms.fido.u2f.api.common.KeyHandle;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.RegisterResponseData;
import com.google.android.gms.fido.u2f.api.common.RegisteredKey;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;
import com.google.android.gms.internal.fido.zzgx;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.location.SleepClassifyEvent;
import com.google.android.gms.location.SleepSegmentEvent;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.zzbj;
import com.google.android.gms.location.zzbo;
import com.google.android.gms.location.zzbq;
import com.google.android.gms.location.zzbx;
import com.google.android.gms.measurement.internal.zzbg;
import com.google.android.gms.measurement.internal.zzbl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pbc implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ pbc(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String strCreateString = "";
        long j = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        boolean z3 = false;
        Bundle bundleCreateBundle = null;
        byte[] bArrCreateByteArray = null;
        KeyHandle keyHandle = null;
        byte[] bArrCreateByteArray2 = null;
        String strCreateString2 = null;
        byte[] bArrCreateByteArray3 = null;
        String strCreateString3 = null;
        ArrayList arrayListCreateTypedList = null;
        ArrayList arrayListCreateTypedList2 = null;
        ArrayList<String> arrayListCreateStringList = null;
        Status status = null;
        ArrayList arrayListCreateTypedList3 = null;
        switch (this.a) {
            case 0:
                int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
                int i8 = 102;
                long j2 = 3600000;
                float f = 0.0f;
                int i9 = Integer.MAX_VALUE;
                long j3 = Long.MAX_VALUE;
                long j4 = 600000;
                boolean z4 = false;
                while (parcel.dataPosition() < iValidateObjectHeader) {
                    int header = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header)) {
                        case 1:
                            i8 = SafeParcelReader.readInt(parcel, header);
                            break;
                        case 2:
                            j2 = SafeParcelReader.readLong(parcel, header);
                            break;
                        case 3:
                            j4 = SafeParcelReader.readLong(parcel, header);
                            break;
                        case 4:
                            z = SafeParcelReader.readBoolean(parcel, header);
                            break;
                        case 5:
                            j3 = SafeParcelReader.readLong(parcel, header);
                            break;
                        case 6:
                            i9 = SafeParcelReader.readInt(parcel, header);
                            break;
                        case 7:
                            f = SafeParcelReader.readFloat(parcel, header);
                            break;
                        case 8:
                            j = SafeParcelReader.readLong(parcel, header);
                            break;
                        case 9:
                            z4 = SafeParcelReader.readBoolean(parcel, header);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
                LocationRequest locationRequest = new LocationRequest();
                locationRequest.a = i8;
                locationRequest.b = j2;
                locationRequest.c = j4;
                locationRequest.d = z;
                locationRequest.e = j3;
                locationRequest.f = i9;
                locationRequest.g = f;
                locationRequest.f994h = j;
                locationRequest.f995i = z4;
                return locationRequest;
            case 1:
                int iValidateObjectHeader2 = SafeParcelReader.validateObjectHeader(parcel);
                List listCreateTypedList = LocationResult.a;
                while (parcel.dataPosition() < iValidateObjectHeader2) {
                    int header2 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header2) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header2);
                    } else {
                        listCreateTypedList = SafeParcelReader.createTypedList(parcel, header2, Location.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader2);
                return new LocationResult(listCreateTypedList);
            case 2:
                int iValidateObjectHeader3 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader3) {
                    int header3 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header3) != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header3);
                    } else {
                        bundleCreateBundle = SafeParcelReader.createBundle(parcel, header3);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader3);
                return new zzbg(bundleCreateBundle);
            case 3:
                int iValidateObjectHeader4 = SafeParcelReader.validateObjectHeader(parcel);
                long j5 = 0;
                String strCreateString4 = null;
                zzbg zzbgVar = null;
                String strCreateString5 = null;
                while (parcel.dataPosition() < iValidateObjectHeader4) {
                    int header4 = SafeParcelReader.readHeader(parcel);
                    int fieldId = SafeParcelReader.getFieldId(header4);
                    if (fieldId == 2) {
                        strCreateString4 = SafeParcelReader.createString(parcel, header4);
                    } else if (fieldId == 3) {
                        zzbgVar = (zzbg) SafeParcelReader.createParcelable(parcel, header4, zzbg.CREATOR);
                    } else if (fieldId == 4) {
                        strCreateString5 = SafeParcelReader.createString(parcel, header4);
                    } else if (fieldId != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header4);
                    } else {
                        j5 = SafeParcelReader.readLong(parcel, header4);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader4);
                return new zzbl(strCreateString4, zzbgVar, strCreateString5, j5);
            case 4:
                int iValidateObjectHeader5 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString6 = "";
                String strCreateString7 = strCreateString6;
                while (parcel.dataPosition() < iValidateObjectHeader5) {
                    int header5 = SafeParcelReader.readHeader(parcel);
                    int fieldId2 = SafeParcelReader.getFieldId(header5);
                    if (fieldId2 == 1) {
                        strCreateString6 = SafeParcelReader.createString(parcel, header5);
                    } else if (fieldId2 == 2) {
                        strCreateString7 = SafeParcelReader.createString(parcel, header5);
                    } else if (fieldId2 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header5);
                    } else {
                        strCreateString = SafeParcelReader.createString(parcel, header5);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader5);
                return new zzbj(strCreateString, strCreateString6, strCreateString7);
            case 5:
                int iValidateObjectHeader6 = SafeParcelReader.validateObjectHeader(parcel);
                boolean z5 = false;
                zzbj zzbjVar = null;
                while (parcel.dataPosition() < iValidateObjectHeader6) {
                    int header6 = SafeParcelReader.readHeader(parcel);
                    int fieldId3 = SafeParcelReader.getFieldId(header6);
                    if (fieldId3 == 1) {
                        arrayListCreateTypedList3 = SafeParcelReader.createTypedList(parcel, header6, LocationRequest.CREATOR);
                    } else if (fieldId3 == 2) {
                        z3 = SafeParcelReader.readBoolean(parcel, header6);
                    } else if (fieldId3 == 3) {
                        z5 = SafeParcelReader.readBoolean(parcel, header6);
                    } else if (fieldId3 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header6);
                    } else {
                        zzbjVar = (zzbj) SafeParcelReader.createParcelable(parcel, header6, zzbj.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader6);
                return new LocationSettingsRequest(arrayListCreateTypedList3, z3, z5, zzbjVar);
            case 6:
                int iValidateObjectHeader7 = SafeParcelReader.validateObjectHeader(parcel);
                LocationSettingsStates locationSettingsStates = null;
                while (parcel.dataPosition() < iValidateObjectHeader7) {
                    int header7 = SafeParcelReader.readHeader(parcel);
                    int fieldId4 = SafeParcelReader.getFieldId(header7);
                    if (fieldId4 == 1) {
                        status = (Status) SafeParcelReader.createParcelable(parcel, header7, Status.CREATOR);
                    } else if (fieldId4 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header7);
                    } else {
                        locationSettingsStates = (LocationSettingsStates) SafeParcelReader.createParcelable(parcel, header7, LocationSettingsStates.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader7);
                return new LocationSettingsResult(status, locationSettingsStates);
            case 7:
                int iValidateObjectHeader8 = SafeParcelReader.validateObjectHeader(parcel);
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                boolean z11 = false;
                while (parcel.dataPosition() < iValidateObjectHeader8) {
                    int header8 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header8)) {
                        case 1:
                            z6 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 2:
                            z7 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 3:
                            z8 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 4:
                            z9 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 5:
                            z10 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        case 6:
                            z11 = SafeParcelReader.readBoolean(parcel, header8);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header8);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader8);
                return new LocationSettingsStates(z6, z7, z8, z9, z10, z11);
            case 8:
                int iValidateObjectHeader9 = SafeParcelReader.validateObjectHeader(parcel);
                long j6 = -1;
                long j7 = -1;
                int i10 = 1;
                int i11 = 1;
                while (parcel.dataPosition() < iValidateObjectHeader9) {
                    int header9 = SafeParcelReader.readHeader(parcel);
                    int fieldId5 = SafeParcelReader.getFieldId(header9);
                    if (fieldId5 == 1) {
                        i10 = SafeParcelReader.readInt(parcel, header9);
                    } else if (fieldId5 == 2) {
                        i11 = SafeParcelReader.readInt(parcel, header9);
                    } else if (fieldId5 == 3) {
                        j6 = SafeParcelReader.readLong(parcel, header9);
                    } else if (fieldId5 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header9);
                    } else {
                        j7 = SafeParcelReader.readLong(parcel, header9);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader9);
                return new zzbo(i10, i11, j6, j7);
            case 9:
                int iValidateObjectHeader10 = SafeParcelReader.validateObjectHeader(parcel);
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iValidateObjectHeader10) {
                    int header10 = SafeParcelReader.readHeader(parcel);
                    int fieldId6 = SafeParcelReader.getFieldId(header10);
                    if (fieldId6 == 1) {
                        arrayListCreateStringList = SafeParcelReader.createStringList(parcel, header10);
                    } else if (fieldId6 == 2) {
                        pendingIntent = (PendingIntent) SafeParcelReader.createParcelable(parcel, header10, PendingIntent.CREATOR);
                    } else if (fieldId6 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header10);
                    } else {
                        strCreateString = SafeParcelReader.createString(parcel, header10);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader10);
                return new zzbq(arrayListCreateStringList, pendingIntent, strCreateString);
            case 10:
                int iValidateObjectHeader11 = SafeParcelReader.validateObjectHeader(parcel);
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                boolean z12 = false;
                int i19 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader11) {
                    int header11 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header11)) {
                        case 1:
                            i12 = SafeParcelReader.readInt(parcel, header11);
                            break;
                        case 2:
                            i13 = SafeParcelReader.readInt(parcel, header11);
                            break;
                        case 3:
                            i14 = SafeParcelReader.readInt(parcel, header11);
                            break;
                        case 4:
                            i15 = SafeParcelReader.readInt(parcel, header11);
                            break;
                        case 5:
                            i16 = SafeParcelReader.readInt(parcel, header11);
                            break;
                        case 6:
                            i17 = SafeParcelReader.readInt(parcel, header11);
                            break;
                        case 7:
                            i18 = SafeParcelReader.readInt(parcel, header11);
                            break;
                        case 8:
                            z12 = SafeParcelReader.readBoolean(parcel, header11);
                            break;
                        case 9:
                            i19 = SafeParcelReader.readInt(parcel, header11);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header11);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader11);
                return new SleepClassifyEvent(i12, i13, i14, i15, i16, i17, i18, z12, i19);
            case 11:
                int iValidateObjectHeader12 = SafeParcelReader.validateObjectHeader(parcel);
                long j8 = 0;
                long j9 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader12) {
                    int header12 = SafeParcelReader.readHeader(parcel);
                    int fieldId7 = SafeParcelReader.getFieldId(header12);
                    if (fieldId7 == 1) {
                        j8 = SafeParcelReader.readLong(parcel, header12);
                    } else if (fieldId7 == 2) {
                        j9 = SafeParcelReader.readLong(parcel, header12);
                    } else if (fieldId7 == 3) {
                        i20 = SafeParcelReader.readInt(parcel, header12);
                    } else if (fieldId7 == 4) {
                        i21 = SafeParcelReader.readInt(parcel, header12);
                    } else if (fieldId7 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header12);
                    } else {
                        i22 = SafeParcelReader.readInt(parcel, header12);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader12);
                return new SleepSegmentEvent(j8, j9, i20, i21, i22);
            case 12:
                int iValidateObjectHeader13 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader13) {
                    int header13 = SafeParcelReader.readHeader(parcel);
                    int fieldId8 = SafeParcelReader.getFieldId(header13);
                    if (fieldId8 == 1) {
                        arrayListCreateTypedList2 = SafeParcelReader.createTypedList(parcel, header13, zzbx.CREATOR);
                    } else if (fieldId8 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header13);
                    } else {
                        i7 = SafeParcelReader.readInt(parcel, header13);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader13);
                return new SleepSegmentRequest(arrayListCreateTypedList2, i7);
            case 13:
                int iValidateObjectHeader14 = SafeParcelReader.validateObjectHeader(parcel);
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                while (parcel.dataPosition() < iValidateObjectHeader14) {
                    int header14 = SafeParcelReader.readHeader(parcel);
                    int fieldId9 = SafeParcelReader.getFieldId(header14);
                    if (fieldId9 == 1) {
                        i6 = SafeParcelReader.readInt(parcel, header14);
                    } else if (fieldId9 == 2) {
                        i23 = SafeParcelReader.readInt(parcel, header14);
                    } else if (fieldId9 == 3) {
                        i24 = SafeParcelReader.readInt(parcel, header14);
                    } else if (fieldId9 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header14);
                    } else {
                        i25 = SafeParcelReader.readInt(parcel, header14);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader14);
                return new zzbx(i6, i23, i24, i25);
            case 14:
                int iValidateObjectHeader15 = SafeParcelReader.validateObjectHeader(parcel);
                UvmEntries uvmEntries = null;
                zzf zzfVar = null;
                AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs = null;
                zzh zzhVar = null;
                String strCreateString8 = null;
                while (parcel.dataPosition() < iValidateObjectHeader15) {
                    int header15 = SafeParcelReader.readHeader(parcel);
                    int fieldId10 = SafeParcelReader.getFieldId(header15);
                    if (fieldId10 == 1) {
                        uvmEntries = (UvmEntries) SafeParcelReader.createParcelable(parcel, header15, UvmEntries.CREATOR);
                    } else if (fieldId10 == 2) {
                        zzfVar = (zzf) SafeParcelReader.createParcelable(parcel, header15, zzf.CREATOR);
                    } else if (fieldId10 == 3) {
                        authenticationExtensionsCredPropsOutputs = (AuthenticationExtensionsCredPropsOutputs) SafeParcelReader.createParcelable(parcel, header15, AuthenticationExtensionsCredPropsOutputs.CREATOR);
                    } else if (fieldId10 == 4) {
                        zzhVar = (zzh) SafeParcelReader.createParcelable(parcel, header15, zzh.CREATOR);
                    } else if (fieldId10 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header15);
                    } else {
                        strCreateString8 = SafeParcelReader.createString(parcel, header15);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader15);
                return new AuthenticationExtensionsClientOutputs(uvmEntries, zzfVar, authenticationExtensionsCredPropsOutputs, zzhVar, strCreateString8);
            case 15:
                return ErrorCode.toErrorCode(parcel.readInt());
            case 16:
                int iValidateObjectHeader16 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader16) {
                    int header16 = SafeParcelReader.readHeader(parcel);
                    int fieldId11 = SafeParcelReader.getFieldId(header16);
                    if (fieldId11 == 1) {
                        i5 = SafeParcelReader.readInt(parcel, header16);
                    } else if (fieldId11 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header16);
                    } else {
                        arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header16, AccountChangeEvent.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader16);
                return new AccountChangeEventsResponse(i5, arrayListCreateTypedList);
            case 17:
                int iValidateObjectHeader17 = SafeParcelReader.validateObjectHeader(parcel);
                FidoAppIdExtension fidoAppIdExtension = null;
                zzs zzsVar = null;
                UserVerificationMethodExtension userVerificationMethodExtension = null;
                zzz zzzVar = null;
                zzab zzabVar = null;
                zzad zzadVar = null;
                zzu zzuVar = null;
                zzag zzagVar = null;
                GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = null;
                zzak zzakVar = null;
                zzaw zzawVar = null;
                zzai zzaiVar = null;
                while (parcel.dataPosition() < iValidateObjectHeader17) {
                    int header17 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header17)) {
                        case 2:
                            fidoAppIdExtension = (FidoAppIdExtension) SafeParcelReader.createParcelable(parcel, header17, FidoAppIdExtension.CREATOR);
                            break;
                        case 3:
                            zzsVar = (zzs) SafeParcelReader.createParcelable(parcel, header17, zzs.CREATOR);
                            break;
                        case 4:
                            userVerificationMethodExtension = (UserVerificationMethodExtension) SafeParcelReader.createParcelable(parcel, header17, UserVerificationMethodExtension.CREATOR);
                            break;
                        case 5:
                            zzzVar = (zzz) SafeParcelReader.createParcelable(parcel, header17, zzz.CREATOR);
                            break;
                        case 6:
                            zzabVar = (zzab) SafeParcelReader.createParcelable(parcel, header17, zzab.CREATOR);
                            break;
                        case 7:
                            zzadVar = (zzad) SafeParcelReader.createParcelable(parcel, header17, zzad.CREATOR);
                            break;
                        case 8:
                            zzuVar = (zzu) SafeParcelReader.createParcelable(parcel, header17, zzu.CREATOR);
                            break;
                        case 9:
                            zzagVar = (zzag) SafeParcelReader.createParcelable(parcel, header17, zzag.CREATOR);
                            break;
                        case 10:
                            googleThirdPartyPaymentExtension = (GoogleThirdPartyPaymentExtension) SafeParcelReader.createParcelable(parcel, header17, GoogleThirdPartyPaymentExtension.CREATOR);
                            break;
                        case 11:
                            zzakVar = (zzak) SafeParcelReader.createParcelable(parcel, header17, zzak.CREATOR);
                            break;
                        case 12:
                            zzawVar = (zzaw) SafeParcelReader.createParcelable(parcel, header17, zzaw.CREATOR);
                            break;
                        case 13:
                            zzaiVar = (zzai) SafeParcelReader.createParcelable(parcel, header17, zzai.CREATOR);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header17);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader17);
                return new AuthenticationExtensions(fidoAppIdExtension, zzsVar, userVerificationMethodExtension, zzzVar, zzabVar, zzadVar, zzuVar, zzagVar, googleThirdPartyPaymentExtension, zzakVar, zzawVar, zzaiVar);
            case 18:
                int iValidateObjectHeader18 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader18) {
                    int header18 = SafeParcelReader.readHeader(parcel);
                    int fieldId12 = SafeParcelReader.getFieldId(header18);
                    if (fieldId12 == 2) {
                        i4 = SafeParcelReader.readInt(parcel, header18);
                    } else if (fieldId12 != 3) {
                        SafeParcelReader.skipUnknownField(parcel, header18);
                    } else {
                        strCreateString3 = SafeParcelReader.createString(parcel, header18);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader18);
                return new ErrorResponseData(i4, strCreateString3);
            case 19:
                int iValidateObjectHeader19 = SafeParcelReader.validateObjectHeader(parcel);
                while (parcel.dataPosition() < iValidateObjectHeader19) {
                    int header19 = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header19) != 1) {
                        SafeParcelReader.skipUnknownField(parcel, header19);
                    } else {
                        z2 = SafeParcelReader.readBoolean(parcel, header19);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader19);
                return new AuthenticationExtensionsCredPropsOutputs(z2);
            case 20:
                int iValidateObjectHeader20 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString9 = null;
                ArrayList arrayListCreateTypedList4 = null;
                while (parcel.dataPosition() < iValidateObjectHeader20) {
                    int header20 = SafeParcelReader.readHeader(parcel);
                    int fieldId13 = SafeParcelReader.getFieldId(header20);
                    if (fieldId13 == 1) {
                        i3 = SafeParcelReader.readInt(parcel, header20);
                    } else if (fieldId13 == 2) {
                        bArrCreateByteArray3 = SafeParcelReader.createByteArray(parcel, header20);
                    } else if (fieldId13 == 3) {
                        strCreateString9 = SafeParcelReader.createString(parcel, header20);
                    } else if (fieldId13 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header20);
                    } else {
                        arrayListCreateTypedList4 = SafeParcelReader.createTypedList(parcel, header20, Transport.CREATOR);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader20);
                return new KeyHandle(i3, strCreateString9, arrayListCreateTypedList4, bArrCreateByteArray3);
            case 21:
                int iValidateObjectHeader21 = SafeParcelReader.validateObjectHeader(parcel);
                byte[] bArrCreateByteArray4 = null;
                byte[] bArrCreateByteArray5 = null;
                while (parcel.dataPosition() < iValidateObjectHeader21) {
                    int header21 = SafeParcelReader.readHeader(parcel);
                    int fieldId14 = SafeParcelReader.getFieldId(header21);
                    if (fieldId14 == 1) {
                        bArrCreateByteArray4 = SafeParcelReader.createByteArray(parcel, header21);
                    } else if (fieldId14 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header21);
                    } else {
                        bArrCreateByteArray5 = SafeParcelReader.createByteArray(parcel, header21);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader21);
                return new zzf(bArrCreateByteArray4 == null ? null : zzgx.zzl(bArrCreateByteArray4, 0, bArrCreateByteArray4.length), bArrCreateByteArray5 != null ? zzgx.zzl(bArrCreateByteArray5, 0, bArrCreateByteArray5.length) : null);
            case 22:
                int iValidateObjectHeader22 = SafeParcelReader.validateObjectHeader(parcel);
                byte[] bArrCreateByteArray6 = null;
                String strCreateString10 = null;
                while (parcel.dataPosition() < iValidateObjectHeader22) {
                    int header22 = SafeParcelReader.readHeader(parcel);
                    int fieldId15 = SafeParcelReader.getFieldId(header22);
                    if (fieldId15 == 1) {
                        i2 = SafeParcelReader.readInt(parcel, header22);
                    } else if (fieldId15 == 2) {
                        strCreateString2 = SafeParcelReader.createString(parcel, header22);
                    } else if (fieldId15 == 3) {
                        bArrCreateByteArray6 = SafeParcelReader.createByteArray(parcel, header22);
                    } else if (fieldId15 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header22);
                    } else {
                        strCreateString10 = SafeParcelReader.createString(parcel, header22);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader22);
                return new RegisterRequest(strCreateString2, strCreateString10, i2, bArrCreateByteArray6);
            case 23:
                int iValidateObjectHeader23 = SafeParcelReader.validateObjectHeader(parcel);
                Integer integerObject = null;
                Double doubleObject = null;
                Uri uri = null;
                ArrayList arrayListCreateTypedList5 = null;
                ArrayList arrayListCreateTypedList6 = null;
                ChannelIdValue channelIdValue = null;
                String strCreateString11 = null;
                while (parcel.dataPosition() < iValidateObjectHeader23) {
                    int header23 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header23)) {
                        case 2:
                            integerObject = SafeParcelReader.readIntegerObject(parcel, header23);
                            break;
                        case 3:
                            doubleObject = SafeParcelReader.readDoubleObject(parcel, header23);
                            break;
                        case 4:
                            uri = (Uri) SafeParcelReader.createParcelable(parcel, header23, Uri.CREATOR);
                            break;
                        case 5:
                            arrayListCreateTypedList5 = SafeParcelReader.createTypedList(parcel, header23, RegisterRequest.CREATOR);
                            break;
                        case 6:
                            arrayListCreateTypedList6 = SafeParcelReader.createTypedList(parcel, header23, RegisteredKey.CREATOR);
                            break;
                        case 7:
                            channelIdValue = (ChannelIdValue) SafeParcelReader.createParcelable(parcel, header23, ChannelIdValue.CREATOR);
                            break;
                        case 8:
                            strCreateString11 = SafeParcelReader.createString(parcel, header23);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header23);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader23);
                return new RegisterRequestParams(integerObject, doubleObject, uri, arrayListCreateTypedList5, arrayListCreateTypedList6, channelIdValue, strCreateString11);
            case 24:
                int iValidateObjectHeader24 = SafeParcelReader.validateObjectHeader(parcel);
                boolean z13 = false;
                byte[] bArrCreateByteArray7 = null;
                while (parcel.dataPosition() < iValidateObjectHeader24) {
                    int header24 = SafeParcelReader.readHeader(parcel);
                    int fieldId16 = SafeParcelReader.getFieldId(header24);
                    if (fieldId16 == 1) {
                        z13 = SafeParcelReader.readBoolean(parcel, header24);
                    } else if (fieldId16 != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header24);
                    } else {
                        bArrCreateByteArray7 = SafeParcelReader.createByteArray(parcel, header24);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader24);
                return new zzh(z13, bArrCreateByteArray7 != null ? zzgx.zzl(bArrCreateByteArray7, 0, bArrCreateByteArray7.length) : null);
            case 25:
                int iValidateObjectHeader25 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString12 = null;
                String strCreateString13 = null;
                while (parcel.dataPosition() < iValidateObjectHeader25) {
                    int header25 = SafeParcelReader.readHeader(parcel);
                    int fieldId17 = SafeParcelReader.getFieldId(header25);
                    if (fieldId17 == 2) {
                        bArrCreateByteArray2 = SafeParcelReader.createByteArray(parcel, header25);
                    } else if (fieldId17 == 3) {
                        strCreateString12 = SafeParcelReader.createString(parcel, header25);
                    } else if (fieldId17 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header25);
                    } else {
                        strCreateString13 = SafeParcelReader.createString(parcel, header25);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader25);
                return new RegisterResponseData(bArrCreateByteArray2, strCreateString12, strCreateString13);
            case 26:
                int iValidateObjectHeader26 = SafeParcelReader.validateObjectHeader(parcel);
                byte[] bArrCreateByteArray8 = null;
                byte[] bArrCreateByteArray9 = null;
                byte[] bArrCreateByteArray10 = null;
                byte[] bArrCreateByteArray11 = null;
                byte[] bArrCreateByteArray12 = null;
                while (parcel.dataPosition() < iValidateObjectHeader26) {
                    int header26 = SafeParcelReader.readHeader(parcel);
                    int fieldId18 = SafeParcelReader.getFieldId(header26);
                    if (fieldId18 == 2) {
                        bArrCreateByteArray8 = SafeParcelReader.createByteArray(parcel, header26);
                    } else if (fieldId18 == 3) {
                        bArrCreateByteArray9 = SafeParcelReader.createByteArray(parcel, header26);
                    } else if (fieldId18 == 4) {
                        bArrCreateByteArray10 = SafeParcelReader.createByteArray(parcel, header26);
                    } else if (fieldId18 == 5) {
                        bArrCreateByteArray11 = SafeParcelReader.createByteArray(parcel, header26);
                    } else if (fieldId18 != 6) {
                        SafeParcelReader.skipUnknownField(parcel, header26);
                    } else {
                        bArrCreateByteArray12 = SafeParcelReader.createByteArray(parcel, header26);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader26);
                return new AuthenticatorAssertionResponse(bArrCreateByteArray8, bArrCreateByteArray9, bArrCreateByteArray10, bArrCreateByteArray11, bArrCreateByteArray12);
            case 27:
                int iValidateObjectHeader27 = SafeParcelReader.validateObjectHeader(parcel);
                String strCreateString14 = null;
                String strCreateString15 = null;
                while (parcel.dataPosition() < iValidateObjectHeader27) {
                    int header27 = SafeParcelReader.readHeader(parcel);
                    int fieldId19 = SafeParcelReader.getFieldId(header27);
                    if (fieldId19 == 2) {
                        keyHandle = (KeyHandle) SafeParcelReader.createParcelable(parcel, header27, KeyHandle.CREATOR);
                    } else if (fieldId19 == 3) {
                        strCreateString14 = SafeParcelReader.createString(parcel, header27);
                    } else if (fieldId19 != 4) {
                        SafeParcelReader.skipUnknownField(parcel, header27);
                    } else {
                        strCreateString15 = SafeParcelReader.createString(parcel, header27);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader27);
                return new RegisteredKey(keyHandle, strCreateString14, strCreateString15);
            case 28:
                int iValidateObjectHeader28 = SafeParcelReader.validateObjectHeader(parcel);
                byte[] bArrCreateByteArray13 = null;
                byte[] bArrCreateByteArray14 = null;
                String[] strArrCreateStringArray = null;
                while (parcel.dataPosition() < iValidateObjectHeader28) {
                    int header28 = SafeParcelReader.readHeader(parcel);
                    int fieldId20 = SafeParcelReader.getFieldId(header28);
                    if (fieldId20 == 2) {
                        bArrCreateByteArray = SafeParcelReader.createByteArray(parcel, header28);
                    } else if (fieldId20 == 3) {
                        bArrCreateByteArray13 = SafeParcelReader.createByteArray(parcel, header28);
                    } else if (fieldId20 == 4) {
                        bArrCreateByteArray14 = SafeParcelReader.createByteArray(parcel, header28);
                    } else if (fieldId20 != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header28);
                    } else {
                        strArrCreateStringArray = SafeParcelReader.createStringArray(parcel, header28);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader28);
                return new AuthenticatorAttestationResponse(bArrCreateByteArray, bArrCreateByteArray13, bArrCreateByteArray14, strArrCreateStringArray);
            default:
                int iValidateObjectHeader29 = SafeParcelReader.validateObjectHeader(parcel);
                Integer integerObject2 = null;
                Double doubleObject2 = null;
                Uri uri2 = null;
                byte[] bArrCreateByteArray15 = null;
                ArrayList arrayListCreateTypedList7 = null;
                ChannelIdValue channelIdValue2 = null;
                String strCreateString16 = null;
                while (parcel.dataPosition() < iValidateObjectHeader29) {
                    int header29 = SafeParcelReader.readHeader(parcel);
                    switch (SafeParcelReader.getFieldId(header29)) {
                        case 2:
                            integerObject2 = SafeParcelReader.readIntegerObject(parcel, header29);
                            break;
                        case 3:
                            doubleObject2 = SafeParcelReader.readDoubleObject(parcel, header29);
                            break;
                        case 4:
                            uri2 = (Uri) SafeParcelReader.createParcelable(parcel, header29, Uri.CREATOR);
                            break;
                        case 5:
                            bArrCreateByteArray15 = SafeParcelReader.createByteArray(parcel, header29);
                            break;
                        case 6:
                            arrayListCreateTypedList7 = SafeParcelReader.createTypedList(parcel, header29, RegisteredKey.CREATOR);
                            break;
                        case 7:
                            channelIdValue2 = (ChannelIdValue) SafeParcelReader.createParcelable(parcel, header29, ChannelIdValue.CREATOR);
                            break;
                        case 8:
                            strCreateString16 = SafeParcelReader.createString(parcel, header29);
                            break;
                        default:
                            SafeParcelReader.skipUnknownField(parcel, header29);
                            break;
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader29);
                return new SignRequestParams(integerObject2, doubleObject2, uri2, bArrCreateByteArray15, arrayListCreateTypedList7, channelIdValue2, strCreateString16);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new LocationRequest[i2];
            case 1:
                return new LocationResult[i2];
            case 2:
                return new zzbg[i2];
            case 3:
                return new zzbl[i2];
            case 4:
                return new zzbj[i2];
            case 5:
                return new LocationSettingsRequest[i2];
            case 6:
                return new LocationSettingsResult[i2];
            case 7:
                return new LocationSettingsStates[i2];
            case 8:
                return new zzbo[i2];
            case 9:
                return new zzbq[i2];
            case 10:
                return new SleepClassifyEvent[i2];
            case 11:
                return new SleepSegmentEvent[i2];
            case 12:
                return new SleepSegmentRequest[i2];
            case 13:
                return new zzbx[i2];
            case 14:
                return new AuthenticationExtensionsClientOutputs[i2];
            case 15:
                return new ErrorCode[i2];
            case 16:
                return new AccountChangeEventsResponse[i2];
            case 17:
                return new AuthenticationExtensions[i2];
            case 18:
                return new ErrorResponseData[i2];
            case 19:
                return new AuthenticationExtensionsCredPropsOutputs[i2];
            case 20:
                return new KeyHandle[i2];
            case 21:
                return new zzf[i2];
            case 22:
                return new RegisterRequest[i2];
            case 23:
                return new RegisterRequestParams[i2];
            case 24:
                return new zzh[i2];
            case 25:
                return new RegisterResponseData[i2];
            case 26:
                return new AuthenticatorAssertionResponse[i2];
            case 27:
                return new RegisteredKey[i2];
            case 28:
                return new AuthenticatorAttestationResponse[i2];
            default:
                return new SignRequestParams[i2];
        }
    }
}
