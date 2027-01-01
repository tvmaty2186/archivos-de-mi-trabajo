package com.google.api.client.googleapis.notifications;

import defpackage.g22;
import defpackage.i22;
import defpackage.i93;
import java.io.IOException;
import java.io.Serializable;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class StoredChannel implements Serializable {
    public static final String DEFAULT_DATA_STORE_ID = "StoredChannel";
    private static final long serialVersionUID = 1;
    private String clientToken;
    private Long expiration;
    private final String id;
    private final Lock lock;
    private final UnparsedNotificationCallback notificationCallback;
    private String topicId;

    public StoredChannel(UnparsedNotificationCallback unparsedNotificationCallback, String str) {
        this.lock = new ReentrantLock();
        unparsedNotificationCallback.getClass();
        this.notificationCallback = unparsedNotificationCallback;
        str.getClass();
        this.id = str;
    }

    public static g22 getDefaultDataStore(i22 i22Var) throws IOException {
        i22Var.a();
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StoredChannel) {
            return getId().equals(((StoredChannel) obj).getId());
        }
        return false;
    }

    public String getClientToken() {
        this.lock.lock();
        try {
            return this.clientToken;
        } finally {
            this.lock.unlock();
        }
    }

    public Long getExpiration() {
        this.lock.lock();
        try {
            return this.expiration;
        } finally {
            this.lock.unlock();
        }
    }

    public String getId() {
        this.lock.lock();
        try {
            return this.id;
        } finally {
            this.lock.unlock();
        }
    }

    public UnparsedNotificationCallback getNotificationCallback() {
        this.lock.lock();
        try {
            return this.notificationCallback;
        } finally {
            this.lock.unlock();
        }
    }

    public String getTopicId() {
        this.lock.lock();
        try {
            return this.topicId;
        } finally {
            this.lock.unlock();
        }
    }

    public int hashCode() {
        return getId().hashCode();
    }

    public StoredChannel setClientToken(String str) {
        this.lock.lock();
        try {
            this.clientToken = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredChannel setExpiration(Long l) {
        this.lock.lock();
        try {
            this.expiration = l;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredChannel setTopicId(String str) {
        this.lock.lock();
        try {
            this.topicId = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredChannel store(g22 g22Var) throws IOException {
        this.lock.lock();
        try {
            getId();
            g22Var.a();
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public String toString() {
        i93 i93Var = new i93(StoredChannel.class.getClass().getSimpleName(), 24);
        i93Var.w(getNotificationCallback(), "notificationCallback");
        i93Var.w(getClientToken(), "clientToken");
        i93Var.w(getExpiration(), "expiration");
        i93Var.w(getId(), "id");
        i93Var.w(getTopicId(), "topicId");
        return i93Var.toString();
    }

    public StoredChannel(UnparsedNotificationCallback unparsedNotificationCallback) {
        this(unparsedNotificationCallback, UUID.randomUUID().toString());
    }

    public StoredChannel store(i22 i22Var) throws IOException {
        getDefaultDataStore(i22Var);
        return store((g22) null);
    }
}
