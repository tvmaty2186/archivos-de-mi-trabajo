package com.facebook.react.uimanager;

import android.view.View;
import defpackage.wg8;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b,\b\u0086\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, d2 = {"com/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityRole", "", "Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityRole;", "<init>", "(Ljava/lang/String;I)V", "Companion", "wg8", "NONE", "BUTTON", "DROPDOWNLIST", "TOGGLEBUTTON", "LINK", "SEARCH", "IMAGE", "IMAGEBUTTON", "KEYBOARDKEY", "TEXT", "ADJUSTABLE", "SUMMARY", "HEADER", "ALERT", "CHECKBOX", "COMBOBOX", "MENU", "MENUBAR", "MENUITEM", "PROGRESSBAR", "RADIO", "RADIOGROUP", "SCROLLBAR", "SPINBUTTON", "SWITCH", "TAB", "TABLIST", "TIMER", "LIST", "GRID", "PAGER", "SCROLLVIEW", "HORIZONTALSCROLLVIEW", "VIEWGROUP", "WEBVIEW", "DRAWERLAYOUT", "SLIDINGDRAWER", "ICONMENU", "TOOLBAR", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ReactAccessibilityDelegate$AccessibilityRole {
    NONE,
    BUTTON,
    DROPDOWNLIST,
    TOGGLEBUTTON,
    LINK,
    SEARCH,
    IMAGE,
    IMAGEBUTTON,
    KEYBOARDKEY,
    TEXT,
    ADJUSTABLE,
    SUMMARY,
    HEADER,
    ALERT,
    CHECKBOX,
    COMBOBOX,
    MENU,
    MENUBAR,
    MENUITEM,
    PROGRESSBAR,
    RADIO,
    RADIOGROUP,
    SCROLLBAR,
    SPINBUTTON,
    SWITCH,
    TAB,
    TABLIST,
    TIMER,
    LIST,
    GRID,
    PAGER,
    SCROLLVIEW,
    HORIZONTALSCROLLVIEW,
    VIEWGROUP,
    WEBVIEW,
    DRAWERLAYOUT,
    SLIDINGDRAWER,
    ICONMENU,
    TOOLBAR;

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    public static final wg8 Companion = new wg8();

    @Nullable
    public static final ReactAccessibilityDelegate$AccessibilityRole fromRole(@NotNull ReactAccessibilityDelegate$Role reactAccessibilityDelegate$Role) {
        Companion.getClass();
        return wg8.a(reactAccessibilityDelegate$Role);
    }

    @NotNull
    public static final ReactAccessibilityDelegate$AccessibilityRole fromValue(@Nullable String str) {
        Companion.getClass();
        return wg8.b(str);
    }

    @Nullable
    public static final ReactAccessibilityDelegate$AccessibilityRole fromViewTag(@NotNull View view) {
        Companion.getClass();
        return wg8.c(view);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final String getValue(@NotNull ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRole) {
        Companion.getClass();
        return wg8.d(reactAccessibilityDelegate$AccessibilityRole);
    }
}
