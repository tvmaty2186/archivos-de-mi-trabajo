package razerdp.basepopup;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class BasePopupHelper$ShowMode {
    public static final BasePopupHelper$ShowMode POSITION;
    public static final BasePopupHelper$ShowMode RELATIVE_TO_ANCHOR;
    public static final BasePopupHelper$ShowMode SCREEN;
    public static final /* synthetic */ BasePopupHelper$ShowMode[] a;

    static {
        BasePopupHelper$ShowMode basePopupHelper$ShowMode = new BasePopupHelper$ShowMode("RELATIVE_TO_ANCHOR", 0);
        RELATIVE_TO_ANCHOR = basePopupHelper$ShowMode;
        BasePopupHelper$ShowMode basePopupHelper$ShowMode2 = new BasePopupHelper$ShowMode("SCREEN", 1);
        SCREEN = basePopupHelper$ShowMode2;
        BasePopupHelper$ShowMode basePopupHelper$ShowMode3 = new BasePopupHelper$ShowMode("POSITION", 2);
        POSITION = basePopupHelper$ShowMode3;
        a = new BasePopupHelper$ShowMode[]{basePopupHelper$ShowMode, basePopupHelper$ShowMode2, basePopupHelper$ShowMode3};
    }

    public static BasePopupHelper$ShowMode valueOf(String str) {
        return (BasePopupHelper$ShowMode) Enum.valueOf(BasePopupHelper$ShowMode.class, str);
    }

    public static BasePopupHelper$ShowMode[] values() {
        return (BasePopupHelper$ShowMode[]) a.clone();
    }
}
