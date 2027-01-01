package defpackage;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ba0 {
    public static final ba0 a = new ba0();

    @Nullable
    public final AutofillId a(@NotNull ViewStructure viewStructure) {
        viewStructure.getClass();
        return viewStructure.getAutofillId();
    }

    public final boolean b(@NotNull AutofillValue autofillValue) {
        autofillValue.getClass();
        return autofillValue.isDate();
    }

    public final boolean c(@NotNull AutofillValue autofillValue) {
        autofillValue.getClass();
        return autofillValue.isList();
    }

    public final boolean d(@NotNull AutofillValue autofillValue) {
        autofillValue.getClass();
        return autofillValue.isText();
    }

    public final boolean e(@NotNull AutofillValue autofillValue) {
        autofillValue.getClass();
        return autofillValue.isToggle();
    }

    public final void f(@NotNull ViewStructure viewStructure, @NotNull String[] strArr) {
        viewStructure.getClass();
        strArr.getClass();
        viewStructure.setAutofillHints(strArr);
    }

    public final void g(@NotNull ViewStructure viewStructure, @NotNull AutofillId autofillId, int i2) {
        viewStructure.getClass();
        autofillId.getClass();
        viewStructure.setAutofillId(autofillId, i2);
    }

    public final void h(@NotNull ViewStructure viewStructure, int i2) {
        viewStructure.getClass();
        viewStructure.setAutofillType(i2);
    }

    @NotNull
    public final CharSequence i(@NotNull AutofillValue autofillValue) {
        autofillValue.getClass();
        CharSequence textValue = autofillValue.getTextValue();
        textValue.getClass();
        return textValue;
    }
}
