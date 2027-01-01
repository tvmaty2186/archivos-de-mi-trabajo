package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.tapjoy.TJAdUnitConstants;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ypb extends vpb {
    public final /* synthetic */ WebSocketModule a;
    public final /* synthetic */ int b;

    public ypb(WebSocketModule webSocketModule, int i2) {
        this.a = webSocketModule;
        this.b = i2;
    }

    @Override // defpackage.vpb
    public final void onClosed(upb upbVar, int i2, String str) {
        str.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", this.b);
        readableMapBuilder.put("code", i2);
        readableMapBuilder.put("reason", str);
        this.a.sendEvent("websocketClosed", writableMapCreateMap);
    }

    @Override // defpackage.vpb
    public final void onClosing(upb upbVar, int i2, String str) {
        str.getClass();
        upbVar.close(i2, str);
    }

    @Override // defpackage.vpb
    public final void onFailure(upb upbVar, Throwable th, fx8 fx8Var) {
        th.getClass();
        this.a.notifyWebSocketFailed(this.b, th.getMessage());
    }

    @Override // defpackage.vpb
    public final void onMessage(upb upbVar, ByteString byteString) {
        byteString.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        int i2 = this.b;
        writableMapCreateMap.putInt("id", i2);
        writableMapCreateMap.putString("type", "binary");
        WebSocketModule webSocketModule = this.a;
        xpb xpbVar = (xpb) webSocketModule.contentHandlers.get(Integer.valueOf(i2));
        if (xpbVar != null) {
            byte[] byteArray = byteString.toByteArray();
            BlobModule blobModule = ((bo0) xpbVar).a;
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap2);
            readableMapBuilder.put("blobId", blobModule.store(byteArray));
            readableMapBuilder.put("offset", 0);
            readableMapBuilder.put(TJAdUnitConstants.String.SIZE, byteArray.length);
            writableMapCreateMap.putMap("data", writableMapCreateMap2);
            writableMapCreateMap.putString("type", "blob");
        } else {
            writableMapCreateMap.putString("data", byteString.base64());
        }
        webSocketModule.sendEvent("websocketMessage", writableMapCreateMap);
    }

    @Override // defpackage.vpb
    public final void onOpen(upb upbVar, fx8 fx8Var) {
        upbVar.getClass();
        fx8Var.getClass();
        WebSocketModule webSocketModule = this.a;
        Map map = webSocketModule.webSocketConnections;
        int i2 = this.b;
        map.put(Integer.valueOf(i2), upbVar);
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", i2);
        String strC = fx8Var.f.c("Sec-WebSocket-Protocol");
        if (strC == null) {
            strC = "";
        }
        readableMapBuilder.put("protocol", strC);
        webSocketModule.sendEvent("websocketOpen", writableMapCreateMap);
    }

    @Override // defpackage.vpb
    public final void onMessage(upb upbVar, String str) {
        upbVar.getClass();
        str.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        int i2 = this.b;
        writableMapCreateMap.putInt("id", i2);
        writableMapCreateMap.putString("type", "text");
        WebSocketModule webSocketModule = this.a;
        if (((xpb) webSocketModule.contentHandlers.get(Integer.valueOf(i2))) != null) {
            writableMapCreateMap.putString("data", str);
        } else {
            writableMapCreateMap.putString("data", str);
        }
        webSocketModule.sendEvent("websocketMessage", writableMapCreateMap);
    }
}
