package defpackage;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v4.os.ResultReceiver;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wu implements Runnable {
    public final /* synthetic */ int a;
    public final int b;
    public final Object c;
    public final Object d;

    public wu(BottomSheetBehavior bottomSheetBehavior, View view, int i2) {
        this.a = 1;
        this.d = bottomSheetBehavior;
        this.c = view;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                ((TextView) obj2).setTypeface((Typeface) obj, i3);
                break;
            case 1:
                ((BottomSheetBehavior) obj).Q((View) obj2, i3, false);
                break;
            case 2:
                ((uy1) obj).b.onNavigationEvent(i3, (Bundle) obj2);
                break;
            case 3:
                ((ResultReceiver) obj).a(i3, (Bundle) obj2);
                break;
            default:
                ((c5a) obj2).a(i3, (Intent) obj);
                break;
        }
    }

    public /* synthetic */ wu(Object obj, Object obj2, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = obj2;
        this.b = i2;
    }

    public /* synthetic */ wu(Object obj, int i2, Bundle bundle, int i3) {
        this.a = i3;
        this.d = obj;
        this.b = i2;
        this.c = bundle;
    }
}
