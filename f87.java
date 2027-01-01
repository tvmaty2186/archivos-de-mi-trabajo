package defpackage;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f87 extends g87 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public sp7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f2745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f2746i;

    @Override // defpackage.g87
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putCharSequence(NotificationCompat.EXTRA_SELF_DISPLAY_NAME, this.g.a);
        bundle.putBundle(NotificationCompat.EXTRA_MESSAGING_STYLE_USER, this.g.b());
        bundle.putCharSequence(NotificationCompat.EXTRA_HIDDEN_CONVERSATION_TITLE, this.f2745h);
        if (this.f2745h != null && this.f2746i.booleanValue()) {
            bundle.putCharSequence(NotificationCompat.EXTRA_CONVERSATION_TITLE, this.f2745h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray(NotificationCompat.EXTRA_MESSAGES, e87.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray(NotificationCompat.EXTRA_HISTORIC_MESSAGES, e87.a(arrayList2));
        }
        Boolean bool = this.f2746i;
        if (bool != null) {
            bundle.putBoolean(NotificationCompat.EXTRA_IS_GROUP_CONVERSATION, bool.booleanValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    @Override // defpackage.g87
    public final void b(rha rhaVar) {
        boolean zBooleanValue;
        Notification.MessagingStyle messagingStyleB;
        r77 r77Var = (r77) this.b;
        int i2 = 0;
        if (r77Var == null || r77Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.f2746i != null) {
            Boolean bool = this.f2746i;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else if (this.f2745h != null) {
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        this.f2746i = Boolean.valueOf(zBooleanValue);
        int i3 = Build.VERSION.SDK_INT;
        sp7 sp7Var = this.g;
        if (i3 >= 28) {
            sp7Var.getClass();
            messagingStyleB = b87.a(rp7.b(sp7Var));
        } else {
            messagingStyleB = z77.b(sp7Var.a);
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            z77.a(messagingStyleB, ((e87) obj).c());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ArrayList arrayList2 = this.f;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                a87.a(messagingStyleB, ((e87) obj2).c());
            }
        }
        if (this.f2746i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            z77.c(messagingStyleB, this.f2745h);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            b87.b(messagingStyleB, this.f2746i.booleanValue());
        }
        messagingStyleB.setBuilder((Notification.Builder) rhaVar.e);
    }

    @Override // defpackage.g87
    public final void e(Bundle bundle) {
        super.e(bundle);
        bundle.remove(NotificationCompat.EXTRA_MESSAGING_STYLE_USER);
        bundle.remove(NotificationCompat.EXTRA_SELF_DISPLAY_NAME);
        bundle.remove(NotificationCompat.EXTRA_CONVERSATION_TITLE);
        bundle.remove(NotificationCompat.EXTRA_HIDDEN_CONVERSATION_TITLE);
        bundle.remove(NotificationCompat.EXTRA_MESSAGES);
        bundle.remove(NotificationCompat.EXTRA_HISTORIC_MESSAGES);
        bundle.remove(NotificationCompat.EXTRA_IS_GROUP_CONVERSATION);
    }

    @Override // defpackage.g87
    public final String f() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override // defpackage.g87
    public final void h(Bundle bundle) {
        super.h(bundle);
        ArrayList arrayList = this.e;
        arrayList.clear();
        if (bundle.containsKey(NotificationCompat.EXTRA_MESSAGING_STYLE_USER)) {
            this.g = sp7.a(bundle.getBundle(NotificationCompat.EXTRA_MESSAGING_STYLE_USER));
        } else {
            String string = bundle.getString(NotificationCompat.EXTRA_SELF_DISPLAY_NAME);
            sp7 sp7Var = new sp7();
            sp7Var.a = string;
            sp7Var.b = null;
            sp7Var.c = null;
            sp7Var.d = null;
            sp7Var.e = false;
            sp7Var.f = false;
            this.g = sp7Var;
        }
        CharSequence charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_CONVERSATION_TITLE);
        this.f2745h = charSequence;
        if (charSequence == null) {
            this.f2745h = bundle.getCharSequence(NotificationCompat.EXTRA_HIDDEN_CONVERSATION_TITLE);
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray(NotificationCompat.EXTRA_MESSAGES);
        if (parcelableArray != null) {
            arrayList.addAll(e87.b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray(NotificationCompat.EXTRA_HISTORIC_MESSAGES);
        if (parcelableArray2 != null) {
            this.f.addAll(e87.b(parcelableArray2));
        }
        if (bundle.containsKey(NotificationCompat.EXTRA_IS_GROUP_CONVERSATION)) {
            this.f2746i = Boolean.valueOf(bundle.getBoolean(NotificationCompat.EXTRA_IS_GROUP_CONVERSATION));
        }
    }
}
