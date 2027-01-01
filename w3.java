package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class w3 extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(h2a h2aVar) {
        super(new Handler());
        this.a = 2;
        this.b = h2aVar;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 2:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AccessibilityInfoModule accessibilityInfoModule = (AccessibilityInfoModule) obj;
                if (accessibilityInfoModule.getReactApplicationContext().hasActiveReactInstance()) {
                    accessibilityInfoModule.updateAndSendReduceMotionChangeEvent();
                }
                break;
            case 1:
                AccessibilityInfoModule accessibilityInfoModule2 = (AccessibilityInfoModule) obj;
                if (accessibilityInfoModule2.getReactApplicationContext().hasActiveReactInstance()) {
                    accessibilityInfoModule2.updateAndSendHighTextContrastChangeEvent();
                }
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w3(AccessibilityInfoModule accessibilityInfoModule, Handler handler, int i2) {
        super(handler);
        this.a = i2;
        this.b = accessibilityInfoModule;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                onChange(z, null);
                break;
            case 1:
                onChange(z, null);
                break;
            default:
                h2a h2aVar = (h2a) this.b;
                if (h2aVar.b && (cursor = h2aVar.c) != null && !cursor.isClosed()) {
                    h2aVar.a = h2aVar.c.requery();
                    break;
                }
                break;
        }
    }
}
