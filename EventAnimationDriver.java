package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import com.tapjoy.TJAdUnitConstants;
import defpackage.eza;
import defpackage.ff2;
import defpackage.v10;
import defpackage.zg0;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0013J'\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u001dR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0016\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0016\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\t\u0010!¨\u0006\""}, d2 = {"Lcom/facebook/react/animated/EventAnimationDriver;", "Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;", "", "eventName", "", "viewTag", "", "eventPath", "Leza;", "valueNode", "<init>", "(Ljava/lang/String;ILjava/util/List;Leza;)V", "targetTag", "Lcom/facebook/react/bridge/WritableMap;", TJAdUnitConstants.String.BEACON_PARAMS, "", "receiveEvent", "(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "surfaceId", "(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "Lcom/facebook/react/bridge/WritableArray;", "touches", "changedIndices", "receiveTouches", "(Ljava/lang/String;Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;)V", "", "canCoalesceEvent", "customCoalesceKey", "category", "(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V", "Ljava/lang/String;", "I", "Ljava/util/List;", "Leza;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EventAnimationDriver implements RCTModernEventEmitter {

    @NotNull
    public String eventName;

    @NotNull
    private final List<String> eventPath;

    @NotNull
    public eza valueNode;
    public int viewTag;

    public EventAnimationDriver(@NotNull String str, int i2, @NotNull List<String> list, @NotNull eza ezaVar) {
        str.getClass();
        list.getClass();
        ezaVar.getClass();
        this.eventName = str;
        this.viewTag = i2;
        this.eventPath = list;
        this.valueNode = ezaVar;
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int surfaceId, int targetTag, @NotNull String eventName, boolean canCoalesceEvent, int customCoalesceKey, @Nullable WritableMap params, int category) {
        ReadableMap readableMap;
        ReadableType type;
        ReadableMap map;
        ReadableMap readableMap2;
        eventName.getClass();
        if (params == null) {
            zg0.p("Native animated events must have event data.");
            return;
        }
        int size = this.eventPath.size() - 1;
        int i2 = 0;
        ReadableArray array = null;
        while (i2 < size) {
            List<String> list = this.eventPath;
            if (readableMap != null) {
                String str = list.get(i2);
                ReadableType type2 = readableMap.getType(str);
                if (type2 == ReadableType.Map) {
                    readableMap = params;
                    map = readableMap.getMap(str);
                    readableMap2 = map;
                    array = null;
                } else {
                    if (type2 != ReadableType.Array) {
                        readableMap = params;
                        throw new UnexpectedNativeTypeException("Unexpected type " + type2 + " for key '" + str + "'");
                    }
                    readableMap = params;
                    array = readableMap.getArray(str);
                    readableMap2 = null;
                }
            } else {
                int i3 = Integer.parseInt(list.get(i2));
                if (array != null) {
                    readableMap = params;
                    type = array.getType(i3);
                } else {
                    readableMap = params;
                    type = null;
                }
                if (type == ReadableType.Map) {
                    map = array.getMap(i3);
                    readableMap2 = map;
                    array = null;
                } else {
                    if (type != ReadableType.Array) {
                        throw new UnexpectedNativeTypeException("Unexpected type " + type + " for index '" + i3 + "'");
                    }
                    array = array.getArray(i3);
                    readableMap2 = null;
                }
            }
            i2++;
            readableMap = readableMap2;
        }
        readableMap = params;
        String str2 = (String) v10.c(1, this.eventPath);
        if (readableMap != null) {
            this.valueNode.e = readableMap.getDouble(str2);
            return;
        }
        this.valueNode.e = array != null ? array.getDouble(Integer.parseInt(str2)) : 0.0d;
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    @ff2
    public void receiveTouches(@NotNull String eventName, @NotNull WritableArray touches, @NotNull WritableArray changedIndices) {
        eventName.getClass();
        touches.getClass();
        changedIndices.getClass();
        throw new UnsupportedOperationException("receiveTouches is not support by native animated events");
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int surfaceId, int targetTag, @NotNull String eventName, @Nullable WritableMap params) {
        eventName.getClass();
        receiveEvent(surfaceId, targetTag, eventName, false, 0, params, 2);
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    @ff2
    public void receiveEvent(int targetTag, @NotNull String eventName, @Nullable WritableMap params) {
        eventName.getClass();
        receiveEvent(-1, targetTag, eventName, params);
    }
}
