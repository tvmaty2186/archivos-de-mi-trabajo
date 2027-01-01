package defpackage;

import com.google.firebase.messaging.reporting.MessagingClientEvent$Event;
import com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType;
import com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class oj6 {
    public final long a;
    public final String b;
    public final String c;
    public final MessagingClientEvent$MessageType d;
    public final MessagingClientEvent$SDKPlatform e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3814i;
    public final String j;
    public final MessagingClientEvent$Event k;
    public final String l;
    public final String m;

    static {
        MessagingClientEvent$MessageType messagingClientEvent$MessageType = MessagingClientEvent$MessageType.UNKNOWN;
        MessagingClientEvent$SDKPlatform messagingClientEvent$SDKPlatform = MessagingClientEvent$SDKPlatform.UNKNOWN_OS;
        MessagingClientEvent$Event messagingClientEvent$Event = MessagingClientEvent$Event.UNKNOWN_EVENT;
    }

    public oj6(long j, String str, String str2, MessagingClientEvent$MessageType messagingClientEvent$MessageType, MessagingClientEvent$SDKPlatform messagingClientEvent$SDKPlatform, String str3, String str4, int i2, int i3, String str5, MessagingClientEvent$Event messagingClientEvent$Event, String str6, String str7) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = messagingClientEvent$MessageType;
        this.e = messagingClientEvent$SDKPlatform;
        this.f = str3;
        this.g = str4;
        this.f3813h = i2;
        this.f3814i = i3;
        this.j = str5;
        this.k = messagingClientEvent$Event;
        this.l = str6;
        this.m = str7;
    }

    public static nj6 a() {
        nj6 nj6Var = new nj6();
        nj6Var.a = 0L;
        nj6Var.b = "";
        nj6Var.c = "";
        nj6Var.d = MessagingClientEvent$MessageType.UNKNOWN;
        nj6Var.e = MessagingClientEvent$SDKPlatform.UNKNOWN_OS;
        nj6Var.f = "";
        nj6Var.g = "";
        nj6Var.f3727h = 0;
        nj6Var.f3728i = 0;
        nj6Var.j = "";
        nj6Var.k = MessagingClientEvent$Event.UNKNOWN_EVENT;
        nj6Var.l = "";
        nj6Var.m = "";
        return nj6Var;
    }
}
