package com.th3rdwave.safeareacontext;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.react.bridge.ReactApplicationContext;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ap8;
import defpackage.ci2;
import defpackage.e53;
import defpackage.jr0;
import defpackage.l39;
import defpackage.pj8;
import defpackage.t76;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0016¢\u0006\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaContextModule;", "Lcom/th3rdwave/safeareacontext/NativeSafeAreaContextSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "", "", "getInitialWindowMetrics", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "getTypedExportedConstants", "Companion", "l39", "react-native-safe-area-context_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = "RNCSafeAreaContext")
public final class SafeAreaContextModule extends NativeSafeAreaContextSpec {

    @NotNull
    public static final l39 Companion = new l39();

    @NotNull
    public static final String NAME = "RNCSafeAreaContext";

    public SafeAreaContextModule(@Nullable ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private final Map<String, Object> getInitialWindowMetrics() {
        View viewFindViewById;
        Window window;
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        ViewGroup viewGroup = (ViewGroup) ((currentActivity == null || (window = currentActivity.getWindow()) == null) ? null : window.getDecorView());
        if (viewGroup != null && (viewFindViewById = viewGroup.findViewById(R.id.content)) != null) {
            e53 e53VarG = ci2.g(viewGroup);
            ap8 ap8VarF = ci2.f(viewGroup, viewFindViewById);
            if (e53VarG != null && ap8VarF != null) {
                return b.h(new Pair(TJAdUnitConstants.String.INSETS, b.h(new Pair("top", Float.valueOf(jr0.S(e53VarG.a))), new Pair(TtmlNode.RIGHT, Float.valueOf(jr0.S(e53VarG.b))), new Pair("bottom", Float.valueOf(jr0.S(e53VarG.c))), new Pair(TtmlNode.LEFT, Float.valueOf(jr0.S(e53VarG.d))))), new Pair("frame", b.h(new Pair("x", Float.valueOf(jr0.S(ap8VarF.a))), new Pair("y", Float.valueOf(jr0.S(ap8VarF.b))), new Pair(TJAdUnitConstants.String.WIDTH, Float.valueOf(jr0.S(ap8VarF.c))), new Pair(TJAdUnitConstants.String.HEIGHT, Float.valueOf(jr0.S(ap8VarF.d))))));
            }
        }
        return null;
    }

    @Override // com.th3rdwave.safeareacontext.NativeSafeAreaContextSpec, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return "RNCSafeAreaContext";
    }

    @Override // com.th3rdwave.safeareacontext.NativeSafeAreaContextSpec
    @NotNull
    public Map<String, Object> getTypedExportedConstants() {
        return t76.c(new Pair("initialWindowMetrics", getInitialWindowMetrics()));
    }
}
