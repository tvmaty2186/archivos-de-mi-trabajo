package com.facebook.appevents;

import com.facebook.FacebookException;
import com.facebook.g0;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static void a(String str) {
        boolean zContains;
        str.getClass();
        if (str.length() == 0 || str.length() > 40) {
            g0.f(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{str, 40}, 2)));
            return;
        }
        synchronized (AppEvent.validatedIdentifiers) {
            zContains = AppEvent.validatedIdentifiers.contains(str);
            Unit unit = Unit.a;
        }
        if (zContains) {
            return;
        }
        if (!new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").matches(str)) {
            throw new FacebookException(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{str}, 1)));
        }
        synchronized (AppEvent.validatedIdentifiers) {
            AppEvent.validatedIdentifiers.add(str);
        }
    }
}
