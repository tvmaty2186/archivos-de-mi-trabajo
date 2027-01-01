package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[TextInputServiceAndroid$TextInputCommand.values().length];
        iArr[TextInputServiceAndroid$TextInputCommand.StartInput.ordinal()] = 1;
        iArr[TextInputServiceAndroid$TextInputCommand.StopInput.ordinal()] = 2;
        iArr[TextInputServiceAndroid$TextInputCommand.ShowKeyboard.ordinal()] = 3;
        iArr[TextInputServiceAndroid$TextInputCommand.HideKeyboard.ordinal()] = 4;
        $EnumSwitchMapping$0 = iArr;
    }
}
