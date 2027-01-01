package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.uimanager.SimpleViewManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.iab;
import defpackage.jr0;
import defpackage.lga;
import defpackage.nl;
import defpackage.oab;
import defpackage.pj8;
import defpackage.qba;
import defpackage.s32;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlay;", "<init>", "()V", "Liab;", "getDelegate", "()Liab;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/facebook/react/bridge/ReadableArray;", "updates", "", "highlightTraceUpdates", "(Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlay;Lcom/facebook/react/bridge/ReadableArray;)V", "elements", "highlightElements", "clearElementsHighlights", "(Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlay;)V", "Lqba;", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlay;", "", "getName", "()Ljava/lang/String;", "delegate", "Liab;", "Companion", "s32", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = DebuggingOverlayManager.REACT_CLASS)
public final class DebuggingOverlayManager extends SimpleViewManager<DebuggingOverlay> implements oab {

    @NotNull
    public static final s32 Companion = new s32();

    @NotNull
    public static final String REACT_CLASS = "DebuggingOverlay";

    @NotNull
    private final iab delegate = new nl(this, 4);

    public void clearElementsHighlights(@NotNull DebuggingOverlay view) {
        view.getClass();
        view.e.clear();
        view.invalidate();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public DebuggingOverlay createViewInstance(@NotNull qba context) {
        context.getClass();
        return new DebuggingOverlay(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public iab getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    public void highlightElements(@NotNull DebuggingOverlay view, @NotNull ReadableArray elements) throws Exception {
        view.getClass();
        elements.getClass();
        ArrayList arrayList = new ArrayList();
        int size = elements.size();
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            ReadableMap map = elements.getMap(i2);
            if (map != null) {
                try {
                    float f = (float) map.getDouble("x");
                    float f2 = (float) map.getDouble("y");
                    arrayList.add(new RectF(jr0.U(f), jr0.U(f2), jr0.U((float) (((double) f) + map.getDouble(TJAdUnitConstants.String.WIDTH))), jr0.U((float) (((double) f2) + map.getDouble(TJAdUnitConstants.String.HEIGHT)))));
                } catch (Exception e) {
                    if (!(e instanceof NoSuchKeyException) && !(e instanceof UnexpectedNativeTypeException)) {
                        throw e;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                    Unit unit = Unit.a;
                    z = false;
                }
            }
        }
        if (z) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    public void highlightTraceUpdates(@NotNull DebuggingOverlay view, @NotNull ReadableArray updates) throws Exception {
        view.getClass();
        updates.getClass();
        ArrayList arrayList = new ArrayList();
        int size = updates.size();
        boolean z = true;
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z2 = z;
                break;
            }
            ReadableMap map = updates.getMap(i2);
            if (map != null) {
                ReadableMap map2 = map.getMap("rectangle");
                if (map2 == null) {
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field is null"));
                    break;
                }
                int i3 = map.getInt("id");
                int i4 = map.getInt(TtmlNode.ATTR_TTS_COLOR);
                try {
                    float f = (float) map2.getDouble("x");
                    float f2 = (float) map2.getDouble("y");
                    arrayList.add(new lga(i3, new RectF(jr0.U(f), jr0.U(f2), jr0.U((float) (((double) f) + map2.getDouble(TJAdUnitConstants.String.WIDTH))), jr0.U((float) (((double) f2) + map2.getDouble(TJAdUnitConstants.String.HEIGHT)))), i4));
                } catch (Exception e) {
                    if (!(e instanceof NoSuchKeyException) && !(e instanceof UnexpectedNativeTypeException)) {
                        throw e;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"));
                    Unit unit = Unit.a;
                    z = false;
                }
            }
            i2++;
        }
        if (z2) {
            view.setTraceUpdates(arrayList);
        }
    }

    public /* bridge */ void clearElementsHighlights(View view) {
        clearElementsHighlights((DebuggingOverlay) view);
    }

    public /* bridge */ void highlightElements(View view, ReadableArray readableArray) {
        highlightElements((DebuggingOverlay) view, readableArray);
    }

    public /* bridge */ void highlightTraceUpdates(View view, ReadableArray readableArray) {
        highlightTraceUpdates((DebuggingOverlay) view, readableArray);
    }
}
