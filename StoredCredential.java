package com.google.api.client.auth.oauth2;

import defpackage.g22;
import defpackage.hw1;
import defpackage.hya;
import defpackage.i22;
import defpackage.i93;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class StoredCredential implements Serializable {
    public static final String DEFAULT_DATA_STORE_ID = "StoredCredential";
    private static final long serialVersionUID = 1;
    private String accessToken;
    private Long expirationTimeMilliseconds;
    private final Lock lock = new ReentrantLock();
    private String refreshToken;

    public StoredCredential(hw1 hw1Var) {
        setAccessToken(hw1Var.getAccessToken());
        setRefreshToken(hw1Var.getRefreshToken());
        setExpirationTimeMilliseconds(hw1Var.getExpirationTimeMilliseconds());
    }

    public static g22 getDefaultDataStore(i22 i22Var) throws IOException {
        i22Var.a();
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoredCredential)) {
            return false;
        }
        StoredCredential storedCredential = (StoredCredential) obj;
        return hya.y(getAccessToken(), storedCredential.getAccessToken()) && hya.y(getRefreshToken(), storedCredential.getRefreshToken()) && hya.y(getExpirationTimeMilliseconds(), storedCredential.getExpirationTimeMilliseconds());
    }

    public String getAccessToken() {
        this.lock.lock();
        try {
            return this.accessToken;
        } finally {
            this.lock.unlock();
        }
    }

    public Long getExpirationTimeMilliseconds() {
        this.lock.lock();
        try {
            return this.expirationTimeMilliseconds;
        } finally {
            this.lock.unlock();
        }
    }

    public String getRefreshToken() {
        this.lock.lock();
        try {
            return this.refreshToken;
        } finally {
            this.lock.unlock();
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getAccessToken(), getRefreshToken(), getExpirationTimeMilliseconds()});
    }

    public StoredCredential setAccessToken(String str) {
        this.lock.lock();
        try {
            this.accessToken = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredCredential setExpirationTimeMilliseconds(Long l) {
        this.lock.lock();
        try {
            this.expirationTimeMilliseconds = l;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredCredential setRefreshToken(String str) {
        this.lock.lock();
        try {
            this.refreshToken = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public String toString() {
        i93 i93Var = new i93(StoredCredential.class.getClass().getSimpleName(), 24);
        i93Var.w(getAccessToken(), "accessToken");
        i93Var.w(getRefreshToken(), "refreshToken");
        i93Var.w(getExpirationTimeMilliseconds(), "expirationTimeMilliseconds");
        return i93Var.toString();
    }

    public StoredCredential() {
    }
}
