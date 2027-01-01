package defpackage;

import android.app.Notification;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class l77 extends g87 {
    public final /* synthetic */ int e;
    public Object f;

    public l77(int i2) {
        this.e = i2;
        switch (i2) {
            case 1:
                this.f = new ArrayList();
                break;
        }
    }

    @Override // defpackage.g87
    public final void b(rha rhaVar) {
        switch (this.e) {
            case 0:
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle((Notification.Builder) rhaVar.e).setBigContentTitle((CharSequence) this.c).bigText((CharSequence) this.f);
                if (this.a) {
                    bigTextStyleBigText.setSummaryText((CharSequence) this.d);
                }
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) rhaVar.e).setBigContentTitle((CharSequence) this.c);
                if (this.a) {
                    bigContentTitle.setSummaryText((CharSequence) this.d);
                }
                ArrayList arrayList = (ArrayList) this.f;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    bigContentTitle.addLine((CharSequence) obj);
                }
                break;
        }
    }

    @Override // defpackage.g87
    public final void e(Bundle bundle) {
        switch (this.e) {
            case 0:
                super.e(bundle);
                bundle.remove(NotificationCompat.EXTRA_BIG_TEXT);
                break;
            default:
                super.e(bundle);
                bundle.remove(NotificationCompat.EXTRA_TEXT_LINES);
                break;
        }
    }

    @Override // defpackage.g87
    public final String f() {
        switch (this.e) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    @Override // defpackage.g87
    public final void h(Bundle bundle) {
        switch (this.e) {
            case 0:
                super.h(bundle);
                this.f = bundle.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
                break;
            default:
                super.h(bundle);
                ArrayList arrayList = (ArrayList) this.f;
                arrayList.clear();
                if (bundle.containsKey(NotificationCompat.EXTRA_TEXT_LINES)) {
                    Collections.addAll(arrayList, bundle.getCharSequenceArray(NotificationCompat.EXTRA_TEXT_LINES));
                }
                break;
        }
    }

    public void l(String str) {
        this.f = r77.c(str);
    }

    public /* synthetic */ l77(boolean z) {
        this.e = 0;
    }
}
