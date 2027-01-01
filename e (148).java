package com.facebook.react;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final Map b = kotlin.collections.b.h(new Pair(23, "select"), new Pair(66, "select"), new Pair(62, "select"), new Pair(85, "playPause"), new Pair(89, "rewind"), new Pair(90, "fastForward"), new Pair(86, "stop"), new Pair(87, "next"), new Pair(88, "previous"), new Pair(19, "up"), new Pair(22, TtmlNode.RIGHT), new Pair(20, "down"), new Pair(21, TtmlNode.LEFT), new Pair(165, "info"), new Pair(82, "menu"), new Pair(166, "channelUp"), new Pair(167, "channelDown"));
    public int a = -1;

    public static void a(ReactContext reactContext, String str, int i2, int i3) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i3);
        if (i2 != -1) {
            writableNativeMap.putInt("tag", i2);
        }
        reactContext.emitDeviceEvent("onHWKeyEvent", writableNativeMap);
    }
}
