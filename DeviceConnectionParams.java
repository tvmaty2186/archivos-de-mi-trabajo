package io.bidmachine;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.explorestack.protobuf.adcom.ConnectionStatus;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.Context;
import defpackage.az5;
import defpackage.rya;
import io.bidmachine.protobuf.sdk.Device;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000e"}, d2 = {"Lio/bidmachine/DeviceConnectionParams;", "", "()V", "build", "", "context", "Landroid/content/Context;", "deviceBuilder", "Lcom/explorestack/protobuf/adcom/Context$Device$Builder;", "connectionType", "Lcom/explorestack/protobuf/adcom/ConnectionType;", "Lio/bidmachine/protobuf/sdk/Device$Builder;", "buildConnection", "Lcom/explorestack/protobuf/adcom/Context$Device$Connection;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceConnectionParams {
    private final Context.Device.Connection buildConnection(android.content.Context context, ConnectionType connectionType) {
        ConnectionStatus connectionStatus;
        ConnectionStatus connectionStatus2;
        Context.Device.Connection.Builder type = Context.Device.Connection.newBuilder().setType(connectionType);
        ConnectivityManager connectivityManagerG = rya.g(context);
        NetworkCapabilities networkCapabilities = null;
        if (connectivityManagerG != null) {
            try {
                Network activeNetwork = connectivityManagerG.getActiveNetwork();
                if (activeNetwork != null) {
                    networkCapabilities = connectivityManagerG.getNetworkCapabilities(activeNetwork);
                }
            } catch (Throwable th) {
                az5.i(th);
            }
        }
        if (networkCapabilities == null) {
            connectionStatus = ConnectionStatus.CONNECTION_STATUS_UNDEFINED;
        } else {
            connectionStatus = networkCapabilities.hasTransport(4) ? ConnectionStatus.CONNECTION_STATUS_ENABLED : ConnectionStatus.CONNECTION_STATUS_DISABLED;
        }
        Context.Device.Connection.Builder vpn = type.setVpn(connectionStatus);
        ConnectivityManager connectivityManagerG2 = rya.g(context);
        if (connectivityManagerG2 == null) {
            connectionStatus2 = ConnectionStatus.CONNECTION_STATUS_UNDEFINED;
        } else {
            connectionStatus2 = connectivityManagerG2.getDefaultProxy() != null ? ConnectionStatus.CONNECTION_STATUS_ENABLED : ConnectionStatus.CONNECTION_STATUS_DISABLED;
        }
        Context.Device.Connection connectionBuild = vpn.setProxy(connectionStatus2).build();
        connectionBuild.getClass();
        return connectionBuild;
    }

    public final void build(@NotNull android.content.Context context, @NotNull Context.Device.Builder deviceBuilder, @NotNull ConnectionType connectionType) {
        context.getClass();
        deviceBuilder.getClass();
        connectionType.getClass();
        deviceBuilder.setConnection(buildConnection(context, connectionType));
    }

    public final void build(@NotNull android.content.Context context, @NotNull Device.Builder deviceBuilder, @NotNull ConnectionType connectionType) {
        context.getClass();
        deviceBuilder.getClass();
        connectionType.getClass();
        deviceBuilder.setConnection(buildConnection(context, connectionType));
    }
}
