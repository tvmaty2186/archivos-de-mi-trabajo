package com.crazymaple.im.core;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0001H\u0016¨\u0006\u0014"}, d2 = {"Lcom/crazymaple/im/core/MsgReceiveListener;", "", "onAppBackground", "", "onAppForeground", "onConnectStatus", "connectStatus", "Lcom/crazymaple/im/core/ConnectStatus;", "onDisconnected", "code", "", "reason", "", "onReceiveACK", "requestId", "messageId", "onReceiveMessage", "messageInfo", "onReceiveNotificationACK", "onReceiveNotificationMessage", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface MsgReceiveListener {
    void onAppBackground();

    void onAppForeground();

    void onConnectStatus(@NotNull ConnectStatus connectStatus);

    void onDisconnected(int code, @NotNull String reason);

    void onReceiveACK(@NotNull String requestId, @NotNull String messageId);

    void onReceiveMessage(@NotNull Object messageInfo);

    void onReceiveNotificationACK(@NotNull String requestId, @NotNull String messageId);

    void onReceiveNotificationMessage(@NotNull Object messageInfo);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onConnectStatus(@NotNull MsgReceiveListener msgReceiveListener, @NotNull ConnectStatus connectStatus) {
            connectStatus.getClass();
        }

        public static void onDisconnected(@NotNull MsgReceiveListener msgReceiveListener, int i2, @NotNull String str) {
            str.getClass();
        }

        public static void onReceiveACK(@NotNull MsgReceiveListener msgReceiveListener, @NotNull String str, @NotNull String str2) {
            str.getClass();
            str2.getClass();
        }

        public static void onReceiveMessage(@NotNull MsgReceiveListener msgReceiveListener, @NotNull Object obj) {
            obj.getClass();
        }

        public static void onReceiveNotificationACK(@NotNull MsgReceiveListener msgReceiveListener, @NotNull String str, @NotNull String str2) {
            str.getClass();
            str2.getClass();
        }

        public static void onReceiveNotificationMessage(@NotNull MsgReceiveListener msgReceiveListener, @NotNull Object obj) {
            obj.getClass();
        }

        public static void onAppBackground(@NotNull MsgReceiveListener msgReceiveListener) {
        }

        public static void onAppForeground(@NotNull MsgReceiveListener msgReceiveListener) {
        }
    }
}
