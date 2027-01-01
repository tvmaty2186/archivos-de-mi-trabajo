package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ox5 {
    public final zl a;

    public ox5(String str) {
        str.getClass();
        str.getClass();
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        localeForLanguageTag.getClass();
        this.a = new zl(localeForLanguageTag);
    }

    public final String a() {
        String languageTag = this.a.a.toLanguageTag();
        languageTag.getClass();
        return languageTag;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ox5)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a().equals(((ox5) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a();
    }

    public ox5(zl zlVar) {
        zlVar.getClass();
        this.a = zlVar;
    }
}
