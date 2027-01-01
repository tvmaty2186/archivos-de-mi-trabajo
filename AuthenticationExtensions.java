package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.dv9;
import defpackage.pbc;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "AuthenticationExtensionsCreator")
@SafeParcelable.Reserved({1})
public class AuthenticationExtensions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new pbc(17);

    @Nullable
    @SafeParcelable.Field(getter = "getFidoAppIdExtension", id = 2)
    private final FidoAppIdExtension zza;

    @Nullable
    @SafeParcelable.Field(getter = "getCableAuthenticationExtension", id = 3)
    private final zzs zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getUserVerificationMethodExtension", id = 4)
    private final UserVerificationMethodExtension zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleMultiAssertionExtension", id = 5)
    private final zzz zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleSessionIdExtension", id = 6)
    private final zzab zze;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleSilentVerificationExtension", id = 7)
    private final zzad zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getDevicePublicKeyExtension", id = 8)
    private final zzu zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleTunnelServerIdExtension", id = 9)
    private final zzag zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleThirdPartyPaymentExtension", id = 10)
    private final GoogleThirdPartyPaymentExtension zzi;

    @Nullable
    @SafeParcelable.Field(getter = "getPrfExtension", id = 11)
    private final zzak zzj;

    @Nullable
    @SafeParcelable.Field(getter = "getSimpleTransactionAuthorizationExtension", id = 12)
    private final zzaw zzk;

    @Nullable
    @SafeParcelable.Field(getter = "getHmacSecretExtension", id = 13)
    private final zzai zzl;

    public AuthenticationExtensions(FidoAppIdExtension fidoAppIdExtension, zzs zzsVar, UserVerificationMethodExtension userVerificationMethodExtension, zzz zzzVar, zzab zzabVar, zzad zzadVar, zzu zzuVar, zzag zzagVar, GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, zzak zzakVar, zzaw zzawVar, zzai zzaiVar) {
        this.zza = fidoAppIdExtension;
        this.zzc = userVerificationMethodExtension;
        this.zzb = zzsVar;
        this.zzd = zzzVar;
        this.zze = zzabVar;
        this.zzf = zzadVar;
        this.zzg = zzuVar;
        this.zzh = zzagVar;
        this.zzi = googleThirdPartyPaymentExtension;
        this.zzj = zzakVar;
        this.zzk = zzawVar;
        this.zzl = zzaiVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[LOOP:0: B:24:0x0071->B:26:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x010d  */
    /* JADX WARN: Code duplicated, block: B:44:0x011e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x0138  */
    /* JADX WARN: Code duplicated, block: B:51:0x0141  */
    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    /* JADX WARN: Code duplicated, block: B:55:0x015b  */
    /* JADX WARN: Code duplicated, block: B:56:0x016c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0175  */
    @NonNull
    public static AuthenticationExtensions zza(@NonNull JSONObject jSONObject) throws JSONException {
        zzak zzakVar;
        zzak zzakVarZza;
        zzs zzsVar;
        UserVerificationMethodExtension userVerificationMethodExtension;
        zzz zzzVar;
        zzab zzabVar;
        zzad zzadVar;
        zzu zzuVar;
        zzag zzagVar;
        GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension;
        JSONArray jSONArray;
        ArrayList arrayList;
        FidoAppIdExtension fidoAppIdExtension = jSONObject.has("fidoAppIdExtension") ? new FidoAppIdExtension(jSONObject.getJSONObject("fidoAppIdExtension").getString(AppsFlyerProperties.APP_ID)) : null;
        if (jSONObject.has(AppsFlyerProperties.APP_ID)) {
            fidoAppIdExtension = new FidoAppIdExtension(jSONObject.getString(AppsFlyerProperties.APP_ID));
        }
        FidoAppIdExtension fidoAppIdExtension2 = fidoAppIdExtension;
        if (!jSONObject.has("prf")) {
            if (jSONObject.has("prfAlreadyHashed")) {
                zzakVarZza = zzak.zza(jSONObject.getJSONObject("prfAlreadyHashed"), true);
            } else {
                zzakVar = null;
            }
            if (jSONObject.has("cableAuthenticationExtension")) {
                jSONArray = jSONObject.getJSONArray("cableAuthenticationExtension");
                arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    arrayList.add(new zzq(jSONObject2.getLong("version"), Base64.decode(jSONObject2.getString("clientEid"), 11), Base64.decode(jSONObject2.getString("authenticatorEid"), 11), Base64.decode(jSONObject2.getString("sessionPreKey"), 11)));
                }
                zzsVar = new zzs(arrayList);
            } else {
                zzsVar = null;
            }
            if (jSONObject.has("userVerificationMethodExtension")) {
                userVerificationMethodExtension = new UserVerificationMethodExtension(jSONObject.getJSONObject("userVerificationMethodExtension").getBoolean("uvm"));
            } else {
                userVerificationMethodExtension = null;
            }
            if (jSONObject.has("google_multiAssertionExtension")) {
                zzzVar = new zzz(jSONObject.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion"));
            } else {
                zzzVar = null;
            }
            if (jSONObject.has("google_sessionIdExtension")) {
                zzabVar = new zzab(jSONObject.getJSONObject("google_sessionIdExtension").getInt("sessionId"));
            } else {
                zzabVar = null;
            }
            if (jSONObject.has("google_silentVerificationExtension")) {
                zzadVar = new zzad(jSONObject.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification"));
            } else {
                zzadVar = null;
            }
            if (jSONObject.has("devicePublicKeyExtension")) {
                zzuVar = new zzu(jSONObject.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey"));
            } else {
                zzuVar = null;
            }
            if (jSONObject.has("google_tunnelServerIdExtension")) {
                zzagVar = new zzag(jSONObject.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId"));
            } else {
                zzagVar = null;
            }
            if (jSONObject.has("google_thirdPartyPaymentExtension")) {
                googleThirdPartyPaymentExtension = new GoogleThirdPartyPaymentExtension(jSONObject.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment"));
            } else {
                googleThirdPartyPaymentExtension = null;
            }
            return new AuthenticationExtensions(fidoAppIdExtension2, zzsVar, userVerificationMethodExtension, zzzVar, zzabVar, zzadVar, zzuVar, zzagVar, googleThirdPartyPaymentExtension, zzakVar, jSONObject.has("txAuthSimple") ? new zzaw(jSONObject.getString("txAuthSimple")) : null, null);
        }
        if (jSONObject.has("prfAlreadyHashed")) {
            throw new JSONException("both prf and prfAlreadyHashed extensions found");
        }
        zzakVarZza = zzak.zza(jSONObject.getJSONObject("prf"), false);
        zzakVar = zzakVarZza;
        if (jSONObject.has("cableAuthenticationExtension")) {
            jSONArray = jSONObject.getJSONArray("cableAuthenticationExtension");
            arrayList = new ArrayList();
            while (i2 < jSONArray.length()) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                arrayList.add(new zzq(jSONObject3.getLong("version"), Base64.decode(jSONObject3.getString("clientEid"), 11), Base64.decode(jSONObject3.getString("authenticatorEid"), 11), Base64.decode(jSONObject3.getString("sessionPreKey"), 11)));
            }
            zzsVar = new zzs(arrayList);
        } else {
            zzsVar = null;
        }
        if (jSONObject.has("userVerificationMethodExtension")) {
            userVerificationMethodExtension = new UserVerificationMethodExtension(jSONObject.getJSONObject("userVerificationMethodExtension").getBoolean("uvm"));
        } else {
            userVerificationMethodExtension = null;
        }
        if (jSONObject.has("google_multiAssertionExtension")) {
            zzzVar = new zzz(jSONObject.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion"));
        } else {
            zzzVar = null;
        }
        if (jSONObject.has("google_sessionIdExtension")) {
            zzabVar = new zzab(jSONObject.getJSONObject("google_sessionIdExtension").getInt("sessionId"));
        } else {
            zzabVar = null;
        }
        if (jSONObject.has("google_silentVerificationExtension")) {
            zzadVar = new zzad(jSONObject.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification"));
        } else {
            zzadVar = null;
        }
        if (jSONObject.has("devicePublicKeyExtension")) {
            zzuVar = new zzu(jSONObject.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey"));
        } else {
            zzuVar = null;
        }
        if (jSONObject.has("google_tunnelServerIdExtension")) {
            zzagVar = new zzag(jSONObject.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId"));
        } else {
            zzagVar = null;
        }
        if (jSONObject.has("google_thirdPartyPaymentExtension")) {
            googleThirdPartyPaymentExtension = new GoogleThirdPartyPaymentExtension(jSONObject.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment"));
        } else {
            googleThirdPartyPaymentExtension = null;
        }
        return new AuthenticationExtensions(fidoAppIdExtension2, zzsVar, userVerificationMethodExtension, zzzVar, zzabVar, zzadVar, zzuVar, zzagVar, googleThirdPartyPaymentExtension, zzakVar, jSONObject.has("txAuthSimple") ? new zzaw(jSONObject.getString("txAuthSimple")) : null, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return Objects.equal(this.zza, authenticationExtensions.zza) && Objects.equal(this.zzb, authenticationExtensions.zzb) && Objects.equal(this.zzc, authenticationExtensions.zzc) && Objects.equal(this.zzd, authenticationExtensions.zzd) && Objects.equal(this.zze, authenticationExtensions.zze) && Objects.equal(this.zzf, authenticationExtensions.zzf) && Objects.equal(this.zzg, authenticationExtensions.zzg) && Objects.equal(this.zzh, authenticationExtensions.zzh) && Objects.equal(this.zzi, authenticationExtensions.zzi) && Objects.equal(this.zzj, authenticationExtensions.zzj) && Objects.equal(this.zzk, authenticationExtensions.zzk) && Objects.equal(this.zzl, authenticationExtensions.zzl);
    }

    @Nullable
    public FidoAppIdExtension getFidoAppIdExtension() {
        return this.zza;
    }

    @Nullable
    public UserVerificationMethodExtension getUserVerificationMethodExtension() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl);
    }

    @NonNull
    public final String toString() {
        zzaw zzawVar = this.zzk;
        zzak zzakVar = this.zzj;
        GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = this.zzi;
        zzag zzagVar = this.zzh;
        zzu zzuVar = this.zzg;
        zzad zzadVar = this.zzf;
        zzab zzabVar = this.zze;
        zzz zzzVar = this.zzd;
        UserVerificationMethodExtension userVerificationMethodExtension = this.zzc;
        zzs zzsVar = this.zzb;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(zzsVar);
        String strValueOf3 = String.valueOf(userVerificationMethodExtension);
        String strValueOf4 = String.valueOf(zzzVar);
        String strValueOf5 = String.valueOf(zzabVar);
        String strValueOf6 = String.valueOf(zzadVar);
        String strValueOf7 = String.valueOf(zzuVar);
        String strValueOf8 = String.valueOf(zzagVar);
        String strValueOf9 = String.valueOf(googleThirdPartyPaymentExtension);
        String strValueOf10 = String.valueOf(zzakVar);
        String strValueOf11 = String.valueOf(zzawVar);
        StringBuilder sbO = dv9.o("AuthenticationExtensions{\n fidoAppIdExtension=", strValueOf, ", \n cableAuthenticationExtension=", strValueOf2, ", \n userVerificationMethodExtension=");
        dv9.x(sbO, strValueOf3, ", \n googleMultiAssertionExtension=", strValueOf4, ", \n googleSessionIdExtension=");
        dv9.x(sbO, strValueOf5, ", \n googleSilentVerificationExtension=", strValueOf6, ", \n devicePublicKeyExtension=");
        dv9.x(sbO, strValueOf7, ", \n googleTunnelServerIdExtension=", strValueOf8, ", \n googleThirdPartyPaymentExtension=");
        dv9.x(sbO, strValueOf9, ", \n prfExtension=", strValueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return dv9.l(sbO, strValueOf11, "}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, getFidoAppIdExtension(), i2, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzb, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 4, getUserVerificationMethodExtension(), i2, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zzd, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zze, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zzf, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzg, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 9, this.zzh, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzi, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 11, this.zzj, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzk, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 13, this.zzl, i2, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Nullable
    public final zzs zzb() {
        return this.zzb;
    }

    @Nullable
    public final zzu zzc() {
        return this.zzg;
    }

    @Nullable
    public final zzz zzd() {
        return this.zzd;
    }

    @Nullable
    public final zzab zze() {
        return this.zze;
    }

    @Nullable
    public final zzad zzf() {
        return this.zzf;
    }

    @Nullable
    public final GoogleThirdPartyPaymentExtension zzg() {
        return this.zzi;
    }

    @Nullable
    public final zzag zzh() {
        return this.zzh;
    }

    @Nullable
    public final zzai zzi() {
        return this.zzl;
    }

    @Nullable
    public final zzak zzj() {
        return this.zzj;
    }

    @Nullable
    public final zzaw zzk() {
        return this.zzk;
    }
}
