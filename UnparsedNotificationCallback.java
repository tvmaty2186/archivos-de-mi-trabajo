package com.google.api.client.googleapis.notifications;

import defpackage.gva;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface UnparsedNotificationCallback extends Serializable {
    void onNotification(StoredChannel storedChannel, gva gvaVar) throws IOException;
}
