package com.crazymaple.im.event;

import androidx.core.app.NotificationCompat;
import com.crazymaple.im.client.Client;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0012H\u0016J\u001c\u0010\u0013\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0018H\u0016J\u001c\u0010\u0019\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u001aH\u0016J\u001c\u0010\u001b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u001cH\u0016J\u001c\u0010\u001d\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u001eH\u0016¨\u0006\u001f"}, d2 = {"Lcom/crazymaple/im/event/EventListener;", "", "()V", "onConnected", "", "client", "Lcom/crazymaple/im/client/Client;", NotificationCompat.CATEGORY_EVENT, "Lcom/crazymaple/im/event/ConnectedEvent;", "onConnecting", "Lcom/crazymaple/im/event/ConnectingEvent;", "onDisconnected", "Lcom/crazymaple/im/event/DisconnectedEvent;", "onError", "Lcom/crazymaple/im/event/ErrorEvent;", "onJoin", "Lcom/crazymaple/im/event/ServerJoinEvent;", "onLeave", "Lcom/crazymaple/im/event/ServerLeaveEvent;", "onMessage", "Lcom/crazymaple/im/event/MessageEvent;", "onPong", "Lcom/crazymaple/im/event/PongEvent;", "onPublication", "Lcom/crazymaple/im/event/ServerPublicationEvent;", "onSubscribed", "Lcom/crazymaple/im/event/ServerSubscribedEvent;", "onSubscribing", "Lcom/crazymaple/im/event/ServerSubscribingEvent;", "onUnsubscribed", "Lcom/crazymaple/im/event/ServerUnsubscribedEvent;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class EventListener {
    public void onConnected(@Nullable Client client, @Nullable ConnectedEvent event) {
    }

    public void onConnecting(@Nullable Client client, @Nullable ConnectingEvent event) {
    }

    public void onDisconnected(@Nullable Client client, @Nullable DisconnectedEvent event) {
    }

    public void onError(@Nullable Client client, @Nullable ErrorEvent event) {
    }

    public void onJoin(@Nullable Client client, @Nullable ServerJoinEvent event) {
    }

    public void onLeave(@Nullable Client client, @Nullable ServerLeaveEvent event) {
    }

    public void onMessage(@Nullable Client client, @Nullable MessageEvent event) {
    }

    public void onPong(@Nullable Client client, @Nullable PongEvent event) {
    }

    public void onPublication(@Nullable Client client, @Nullable ServerPublicationEvent event) {
    }

    public void onSubscribed(@Nullable Client client, @Nullable ServerSubscribedEvent event) {
    }

    public void onSubscribing(@Nullable Client client, @Nullable ServerSubscribingEvent event) {
    }

    public void onUnsubscribed(@Nullable Client client, @Nullable ServerUnsubscribedEvent event) {
    }
}
