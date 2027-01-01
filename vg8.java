package defpackage;

import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$Role;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class vg8 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[ReactAccessibilityDelegate$AccessibilityRole.values().length];
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.BUTTON.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.DROPDOWNLIST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.TOGGLEBUTTON.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.SEARCH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.IMAGE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.IMAGEBUTTON.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.KEYBOARDKEY.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.TEXT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.ADJUSTABLE.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.CHECKBOX.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.RADIO.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.SPINBUTTON.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.SWITCH.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.LIST.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.GRID.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.SCROLLVIEW.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.HORIZONTALSCROLLVIEW.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.PAGER.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.DRAWERLAYOUT.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.SLIDINGDRAWER.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.ICONMENU.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.VIEWGROUP.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.WEBVIEW.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.NONE.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.LINK.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.SUMMARY.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.HEADER.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.ALERT.ordinal()] = 28;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.COMBOBOX.ordinal()] = 29;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.MENU.ordinal()] = 30;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.MENUBAR.ordinal()] = 31;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.MENUITEM.ordinal()] = 32;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.PROGRESSBAR.ordinal()] = 33;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.RADIOGROUP.ordinal()] = 34;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.SCROLLBAR.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.TAB.ordinal()] = 36;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.TABLIST.ordinal()] = 37;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.TIMER.ordinal()] = 38;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr[ReactAccessibilityDelegate$AccessibilityRole.TOOLBAR.ordinal()] = 39;
        } catch (NoSuchFieldError unused39) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[ReactAccessibilityDelegate$Role.values().length];
        try {
            iArr2[ReactAccessibilityDelegate$Role.ALERT.ordinal()] = 1;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.BUTTON.ordinal()] = 2;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.CHECKBOX.ordinal()] = 3;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.COMBOBOX.ordinal()] = 4;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.GRID.ordinal()] = 5;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.HEADING.ordinal()] = 6;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.IMG.ordinal()] = 7;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.LINK.ordinal()] = 8;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.LIST.ordinal()] = 9;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.MENU.ordinal()] = 10;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.MENUBAR.ordinal()] = 11;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.MENUITEM.ordinal()] = 12;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.NONE.ordinal()] = 13;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.PROGRESSBAR.ordinal()] = 14;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.RADIO.ordinal()] = 15;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.RADIOGROUP.ordinal()] = 16;
        } catch (NoSuchFieldError unused55) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.SCROLLBAR.ordinal()] = 17;
        } catch (NoSuchFieldError unused56) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.SEARCHBOX.ordinal()] = 18;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.SLIDER.ordinal()] = 19;
        } catch (NoSuchFieldError unused58) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.SPINBUTTON.ordinal()] = 20;
        } catch (NoSuchFieldError unused59) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.SUMMARY.ordinal()] = 21;
        } catch (NoSuchFieldError unused60) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.SWITCH.ordinal()] = 22;
        } catch (NoSuchFieldError unused61) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.TAB.ordinal()] = 23;
        } catch (NoSuchFieldError unused62) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.TABLIST.ordinal()] = 24;
        } catch (NoSuchFieldError unused63) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.TIMER.ordinal()] = 25;
        } catch (NoSuchFieldError unused64) {
        }
        try {
            iArr2[ReactAccessibilityDelegate$Role.TOOLBAR.ordinal()] = 26;
        } catch (NoSuchFieldError unused65) {
        }
        $EnumSwitchMapping$1 = iArr2;
    }
}
