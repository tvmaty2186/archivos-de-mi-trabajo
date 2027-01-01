package defpackage;

import android.widget.ImageView;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.events.TouchEventType;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class eoa {
    public static final Map a;
    public static final Map b;
    public static final Map c;

    static {
        Pair pair = new Pair("topChange", t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onChange"), new Pair("captured", "onChangeCapture")))));
        Pair pair2 = new Pair("topSelect", t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onSelect"), new Pair("captured", "onSelectCapture")))));
        aga agaVar = TouchEventType.Companion;
        TouchEventType touchEventType = TouchEventType.START;
        agaVar.getClass();
        touchEventType.getClass();
        Pair pair3 = new Pair(touchEventType.getJsName(), t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onTouchStart"), new Pair("captured", "onTouchStartCapture")))));
        TouchEventType touchEventType2 = TouchEventType.MOVE;
        touchEventType2.getClass();
        Pair pair4 = new Pair(touchEventType2.getJsName(), t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onTouchMove"), new Pair("captured", "onTouchMoveCapture")))));
        TouchEventType touchEventType3 = TouchEventType.END;
        touchEventType3.getClass();
        Pair pair5 = new Pair(touchEventType3.getJsName(), t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onTouchEnd"), new Pair("captured", "onTouchEndCapture")))));
        TouchEventType touchEventType4 = TouchEventType.CANCEL;
        touchEventType4.getClass();
        a = b.h(pair, pair2, pair3, pair4, pair5, new Pair(touchEventType4.getJsName(), t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onTouchCancel"), new Pair("captured", "onTouchCancelCapture"))))));
        b = b.h(new Pair("topContentSizeChange", qub.n("registrationName", "onContentSizeChange")), new Pair("topLayout", qub.n("registrationName", "onLayout")), new Pair("topLoadingError", qub.n("registrationName", "onLoadingError")), new Pair("topLoadingFinish", qub.n("registrationName", "onLoadingFinish")), new Pair("topLoadingStart", qub.n("registrationName", "onLoadingStart")), new Pair("topSelectionChange", qub.n("registrationName", "onSelectionChange")), new Pair("topMessage", qub.n("registrationName", "onMessage")), new Pair("topScrollBeginDrag", qub.n("registrationName", "onScrollBeginDrag")), new Pair("topScrollEndDrag", qub.n("registrationName", "onScrollEndDrag")), new Pair("topScroll", qub.n("registrationName", "onScroll")), new Pair("topMomentumScrollBegin", qub.n("registrationName", "onMomentumScrollBegin")), new Pair("topMomentumScrollEnd", qub.n("registrationName", "onMomentumScrollEnd")));
        c = b.h(new Pair("UIView", t76.c(new Pair("ContentMode", b.h(new Pair("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal())), new Pair("ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal())), new Pair("ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal())))))), new Pair("StyleConstants", t76.c(new Pair("PointerEventsValues", b.h(new Pair("none", Integer.valueOf(PointerEvents.NONE.ordinal())), new Pair("boxNone", Integer.valueOf(PointerEvents.BOX_NONE.ordinal())), new Pair("boxOnly", Integer.valueOf(PointerEvents.BOX_ONLY.ordinal())), new Pair("unspecified", Integer.valueOf(PointerEvents.AUTO.ordinal())))))), new Pair("AccessibilityEventTypes", b.h(new Pair("typeWindowStateChanged", 32), new Pair("typeViewFocused", 8), new Pair("typeViewClicked", 1))));
    }
}
