package io.bidmachine;

import defpackage.db7;
import defpackage.s12;
import io.bidmachine.internal.w$b;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000fR\u0014\u0010\u001d\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000fR\u0014\u0010\u001f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000fR\u0014\u0010!\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u000f¨\u0006\""}, d2 = {"Lio/bidmachine/DataRestrictionsImpl;", "Ls12;", "Lio/bidmachine/internal/k;", "privacyGroupRestrictions", "Ln;", "publisherPrivacySettings", "Lio/bidmachine/internal/i;", "platformPrivacySettings", "<init>", "(Lio/bidmachine/internal/k;Ln;Lio/bidmachine/internal/i;)V", "Lio/bidmachine/internal/k;", "Ln;", "Lio/bidmachine/internal/i;", "", "isUserInGdprScope", "()Z", "isUserHasConsent", "isUserAgeRestricted", "", "getUsPrivacyString", "()Ljava/lang/String;", "usPrivacyString", "isUserInCcpaScope", "isUserHasCcpaConsent", "getHasAdIdsPermission", "hasAdIdsPermission", "getHasNetworkPermission", "hasNetworkPermission", "getHasPreciseLocationPermission", "hasPreciseLocationPermission", "getHasDeviceInfoPermission", "hasDeviceInfoPermission", "getHasDemographicsPermission", "hasDemographicsPermission", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DataRestrictionsImpl implements s12 {

    @NotNull
    private final io.bidmachine.internal.i platformPrivacySettings;

    @NotNull
    private final io.bidmachine.internal.k privacyGroupRestrictions;

    @NotNull
    private final defpackage.n publisherPrivacySettings;

    public DataRestrictionsImpl(@NotNull io.bidmachine.internal.k kVar, @NotNull defpackage.n nVar, @NotNull io.bidmachine.internal.i iVar) {
        kVar.getClass();
        nVar.getClass();
        iVar.getClass();
        this.privacyGroupRestrictions = kVar;
        this.publisherPrivacySettings = nVar;
        this.platformPrivacySettings = iVar;
    }

    public boolean getHasAdIdsPermission() {
        return this.privacyGroupRestrictions.a == w$b.PASS;
    }

    public boolean getHasDemographicsPermission() {
        return this.privacyGroupRestrictions.e == w$b.PASS;
    }

    public boolean getHasDeviceInfoPermission() {
        return this.privacyGroupRestrictions.d == w$b.PASS;
    }

    public boolean getHasNetworkPermission() {
        return this.privacyGroupRestrictions.b == w$b.PASS;
    }

    public boolean getHasPreciseLocationPermission() {
        return this.privacyGroupRestrictions.c == w$b.PASS;
    }

    @Nullable
    public String getUsPrivacyString() {
        String str = this.publisherPrivacySettings.e;
        return str == null ? this.platformPrivacySettings.e : str;
    }

    public boolean isUserAgeRestricted() {
        Boolean bool = this.publisherPrivacySettings.d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean isUserHasCcpaConsent() {
        String usPrivacyString = getUsPrivacyString();
        return usPrivacyString != null && usPrivacyString.length() == 4 && usPrivacyString.charAt(0) == '1' && kotlin.text.a.a(usPrivacyString.charAt(2), 'N', true);
    }

    public boolean isUserHasConsent() {
        Boolean bool = this.publisherPrivacySettings.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        db7 db7Var = (db7) this.platformPrivacySettings.f3200h.getValue();
        Boolean boolValueOf = db7Var != null ? Boolean.valueOf(db7Var.a) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public boolean isUserInCcpaScope() {
        String usPrivacyString = getUsPrivacyString();
        return usPrivacyString != null && usPrivacyString.length() == 4 && usPrivacyString.charAt(0) == '1' && !StringsKt.M(usPrivacyString, "---", false);
    }

    public boolean isUserInGdprScope() {
        Boolean bool = this.publisherPrivacySettings.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = this.platformPrivacySettings.d;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }
}
