package com.google.api.client.googleapis.notifications;

import defpackage.gva;
import defpackage.tma;
import defpackage.ub7;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class TypedNotificationCallback<T> implements UnparsedNotificationCallback {
    private static final long serialVersionUID = 1;

    public abstract Class<T> getDataClass() throws IOException;

    public abstract ub7 getObjectParser() throws IOException;

    @Override // com.google.api.client.googleapis.notifications.UnparsedNotificationCallback
    public final void onNotification(StoredChannel storedChannel, gva gvaVar) throws IOException {
        throw null;
    }

    public abstract void onNotification(StoredChannel storedChannel, tma tmaVar) throws IOException;
}
