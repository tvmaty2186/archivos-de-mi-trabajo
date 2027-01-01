package com.android.billingclient.api;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class AccountIdentifiers {
    public final String a;
    public final String b;

    public AccountIdentifiers(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Nullable
    public String getObfuscatedAccountId() {
        return this.a;
    }

    @Nullable
    public String getObfuscatedProfileId() {
        return this.b;
    }
}
