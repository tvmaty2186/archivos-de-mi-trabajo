package defpackage;

import android.app.Notification;
import android.app.Person;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e87 {
    public final CharSequence a;
    public final long b;
    public final sp7 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public e87(CharSequence charSequence, long j, sp7 sp7Var) {
        this.a = charSequence;
        this.b = j;
        this.c = sp7Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            e87 e87Var = (e87) arrayList.get(i2);
            sp7 sp7Var = e87Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = e87Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", e87Var.b);
            if (sp7Var != null) {
                bundle.putCharSequence("sender", sp7Var.a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", d87.a(rp7.b(sp7Var)));
                } else {
                    bundle.putBundle("person", sp7Var.b());
                }
            }
            String str = e87Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = e87Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = e87Var.d;
            if (bundle2 != null) {
                bundle.putBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS, bundle2);
            }
            bundleArr[i2] = bundle;
        }
        return bundleArr;
    }

    public static ArrayList b(Parcelable[] parcelableArr) {
        sp7 sp7VarA;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                e87 e87Var = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            sp7VarA = sp7.a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            sp7VarA = rp7.a((Person) bundle.getParcelable("sender_person"));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            sp7 sp7Var = new sp7();
                            sp7Var.a = charSequence;
                            sp7Var.b = null;
                            sp7Var.c = null;
                            sp7Var.d = null;
                            sp7Var.e = false;
                            sp7Var.f = false;
                            sp7VarA = sp7Var;
                        } else {
                            sp7VarA = null;
                        }
                        e87 e87Var2 = new e87(bundle.getCharSequence("text"), bundle.getLong("time"), sp7VarA);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            e87Var2.e = string;
                            e87Var2.f = uri;
                        }
                        if (bundle.containsKey(HandleInvocationsFromAdViewer.KEY_EXTRAS)) {
                            e87Var2.d.putAll(bundle.getBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS));
                        }
                        e87Var = e87Var2;
                    }
                } catch (ClassCastException unused) {
                }
                if (e87Var != null) {
                    arrayList.add(e87Var);
                }
            }
        }
        return arrayList;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message messageA;
        int i2 = Build.VERSION.SDK_INT;
        long j = this.b;
        sp7 sp7Var = this.c;
        CharSequence charSequence = this.a;
        if (i2 >= 28) {
            messageA = d87.b(charSequence, j, sp7Var != null ? rp7.b(sp7Var) : null);
        } else {
            messageA = c87.a(charSequence, j, sp7Var != null ? sp7Var.a : null);
        }
        String str = this.e;
        if (str != null) {
            c87.b(messageA, str, this.f);
        }
        return messageA;
    }
}
