package defpackage;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rp7 {
    public static sp7 a(Person person) {
        IconCompat iconCompatA;
        CharSequence name = person.getName();
        if (person.getIcon() != null) {
            Icon icon = person.getIcon();
            PorterDuff.Mode mode = IconCompat.k;
            iconCompatA = dr4.a(icon);
        } else {
            iconCompatA = null;
        }
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        sp7 sp7Var = new sp7();
        sp7Var.a = name;
        sp7Var.b = iconCompatA;
        sp7Var.c = uri;
        sp7Var.d = key;
        sp7Var.e = zIsBot;
        sp7Var.f = zIsImportant;
        return sp7Var;
    }

    public static Person b(sp7 sp7Var) {
        Person.Builder name = new Person.Builder().setName(sp7Var.a);
        IconCompat iconCompat = sp7Var.b;
        Icon iconG = null;
        if (iconCompat != null) {
            iconCompat.getClass();
            iconG = dr4.g(iconCompat, null);
        }
        return name.setIcon(iconG).setUri(sp7Var.c).setKey(sp7Var.d).setBot(sp7Var.e).setImportant(sp7Var.f).build();
    }
}
