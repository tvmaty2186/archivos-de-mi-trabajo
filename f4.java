package defpackage;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f4 {
    public static final f4 e = new f4(1, (String) null);
    public static final f4 f = new f4(2, (String) null);
    public static final f4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f4 f2737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f4 f2738i;
    public static final f4 j;
    public static final f4 k;
    public static final f4 l;
    public static final f4 m;
    public static final f4 n;
    public static final f4 o;
    public static final f4 p;
    public static final f4 q;
    public static final f4 r;
    public final Object a;
    public final int b;
    public final Class c;
    public final w4 d;

    static {
        new f4(4, (String) null);
        new f4(8, (String) null);
        g = new f4(16, (String) null);
        f2737h = new f4(32, (String) null);
        f2738i = new f4(64, (String) null);
        j = new f4(128, (String) null);
        new f4(256, p4.class);
        new f4(512, p4.class);
        new f4(1024, q4.class);
        new f4(VttCssStyle.STYLE_HAS_SHADOW_WIDTH, q4.class);
        k = new f4(4096, (String) null);
        l = new f4(8192, (String) null);
        new f4(16384, (String) null);
        new f4(32768, (String) null);
        new f4(65536, (String) null);
        new f4(131072, u4.class);
        m = new f4(262144, (String) null);
        n = new f4(524288, (String) null);
        o = new f4(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, (String) null);
        new f4(2097152, v4.class);
        new f4(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new f4(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, s4.class);
        p = new f4(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new f4(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        q = new f4(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new f4(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i2 = Build.VERSION.SDK_INT;
        new f4(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new f4(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new f4(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new f4(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new f4(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        r = new f4(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, t4.class);
        new f4(i2 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, r4.class);
        new f4(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new f4(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new f4(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new f4(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new f4(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new f4(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new f4(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new f4(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new f4(i2 >= 34 ? i4.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public f4(Object obj, int i2, CharSequence charSequence, w4 w4Var, Class cls) {
        this.b = i2;
        this.d = w4Var;
        if (obj == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
        } else {
            this.a = obj;
        }
        this.c = cls;
    }

    public final f4 a(CharSequence charSequence, w4 w4Var) {
        return new f4(null, this.b, charSequence, w4Var, this.c);
    }

    public final int b() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
    }

    public final CharSequence c() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getLabel();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof f4)) {
            return false;
        }
        Object obj2 = ((f4) obj).a;
        Object obj3 = this.a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strE = l4.e(this.b);
        if (strE.equals("ACTION_UNKNOWN") && c() != null) {
            strE = c().toString();
        }
        sb.append(strE);
        return sb.toString();
    }

    public f4(int i2, Class cls) {
        this(null, i2, null, null, cls);
    }

    public f4(int i2, String str) {
        this(null, i2, str, null, null);
    }
}
