package com.applovin.sdk;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class AppLovinUserData {
    private String a;
    private String b;
    private String c;

    @Nullable
    public String getEmail() {
        return this.a;
    }

    @Nullable
    public String getPhone() {
        return this.b;
    }

    @Nullable
    public String getUserId() {
        return this.c;
    }

    public void setEmail(@Nullable String str) {
        this.a = str;
    }

    public void setPhone(@Nullable String str) {
        this.b = str;
    }

    public void setUserId(@Nullable String str) {
        this.c = str;
    }
}
