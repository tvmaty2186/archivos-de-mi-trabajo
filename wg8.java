package defpackage;

import android.view.View;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$Role;
import com.newleaf.app.android.victor.R;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wg8 {
    public static ReactAccessibilityDelegate$AccessibilityRole a(ReactAccessibilityDelegate$Role reactAccessibilityDelegate$Role) {
        reactAccessibilityDelegate$Role.getClass();
        switch (vg8.$EnumSwitchMapping$1[reactAccessibilityDelegate$Role.ordinal()]) {
            case 1:
                return ReactAccessibilityDelegate$AccessibilityRole.ALERT;
            case 2:
                return ReactAccessibilityDelegate$AccessibilityRole.BUTTON;
            case 3:
                return ReactAccessibilityDelegate$AccessibilityRole.CHECKBOX;
            case 4:
                return ReactAccessibilityDelegate$AccessibilityRole.COMBOBOX;
            case 5:
                return ReactAccessibilityDelegate$AccessibilityRole.GRID;
            case 6:
                return ReactAccessibilityDelegate$AccessibilityRole.HEADER;
            case 7:
                return ReactAccessibilityDelegate$AccessibilityRole.IMAGE;
            case 8:
                return ReactAccessibilityDelegate$AccessibilityRole.LINK;
            case 9:
                return ReactAccessibilityDelegate$AccessibilityRole.LIST;
            case 10:
                return ReactAccessibilityDelegate$AccessibilityRole.MENU;
            case 11:
                return ReactAccessibilityDelegate$AccessibilityRole.MENUBAR;
            case 12:
                return ReactAccessibilityDelegate$AccessibilityRole.MENUITEM;
            case 13:
                return ReactAccessibilityDelegate$AccessibilityRole.NONE;
            case 14:
                return ReactAccessibilityDelegate$AccessibilityRole.PROGRESSBAR;
            case 15:
                return ReactAccessibilityDelegate$AccessibilityRole.RADIO;
            case 16:
                return ReactAccessibilityDelegate$AccessibilityRole.RADIOGROUP;
            case 17:
                return ReactAccessibilityDelegate$AccessibilityRole.SCROLLBAR;
            case 18:
                return ReactAccessibilityDelegate$AccessibilityRole.SEARCH;
            case 19:
                return ReactAccessibilityDelegate$AccessibilityRole.ADJUSTABLE;
            case 20:
                return ReactAccessibilityDelegate$AccessibilityRole.SPINBUTTON;
            case 21:
                return ReactAccessibilityDelegate$AccessibilityRole.SUMMARY;
            case 22:
                return ReactAccessibilityDelegate$AccessibilityRole.SWITCH;
            case 23:
                return ReactAccessibilityDelegate$AccessibilityRole.TAB;
            case 24:
                return ReactAccessibilityDelegate$AccessibilityRole.TABLIST;
            case 25:
                return ReactAccessibilityDelegate$AccessibilityRole.TIMER;
            case 26:
                return ReactAccessibilityDelegate$AccessibilityRole.TOOLBAR;
            default:
                return null;
        }
    }

    public static ReactAccessibilityDelegate$AccessibilityRole b(String str) {
        if (str == null) {
            return ReactAccessibilityDelegate$AccessibilityRole.NONE;
        }
        for (ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRole : ReactAccessibilityDelegate$AccessibilityRole.getEntries()) {
            if (d.q(reactAccessibilityDelegate$AccessibilityRole.name(), str, true)) {
                return reactAccessibilityDelegate$AccessibilityRole;
            }
        }
        zg0.p("Invalid accessibility role value: ".concat(str));
        return null;
    }

    public static ReactAccessibilityDelegate$AccessibilityRole c(View view) {
        view.getClass();
        ReactAccessibilityDelegate$Role reactAccessibilityDelegate$Role = (ReactAccessibilityDelegate$Role) view.getTag(R.id.role);
        return reactAccessibilityDelegate$Role != null ? a(reactAccessibilityDelegate$Role) : (ReactAccessibilityDelegate$AccessibilityRole) view.getTag(R.id.accessibility_role);
    }

    public static String d(ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRole) {
        reactAccessibilityDelegate$AccessibilityRole.getClass();
        switch (vg8.$EnumSwitchMapping$0[reactAccessibilityDelegate$AccessibilityRole.ordinal()]) {
            case 1:
                return "android.widget.Button";
            case 2:
                return "android.widget.Spinner";
            case 3:
                return "android.widget.ToggleButton";
            case 4:
                return "android.widget.EditText";
            case 5:
                return "android.widget.ImageView";
            case 6:
                return "android.widget.ImageButton";
            case 7:
                return "android.inputmethodservice.Keyboard$Key";
            case 8:
                return "android.widget.TextView";
            case 9:
                return "android.widget.SeekBar";
            case 10:
                return "android.widget.CheckBox";
            case 11:
                return "android.widget.RadioButton";
            case 12:
                return "android.widget.SpinButton";
            case 13:
                return "android.widget.Switch";
            case 14:
                return "android.widget.AbsListView";
            case 15:
                return "android.widget.GridView";
            case 16:
                return "android.widget.ScrollView";
            case 17:
                return "android.widget.HorizontalScrollView";
            case 18:
                return "androidx.viewpager.widget.ViewPager";
            case 19:
                return "androidx.drawerlayout.widget.DrawerLayout";
            case 20:
                return "android.widget.SlidingDrawer";
            case 21:
                return "com.android.internal.view.menu.IconMenuView";
            case 22:
                return "android.view.ViewGroup";
            case 23:
                return "android.webkit.WebView";
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
                return "android.view.View";
            default:
                l2c.g();
                return null;
        }
    }
}
