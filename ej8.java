package defpackage;

import android.graphics.drawable.Animatable;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.image.ReactImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ej8 extends zx3 implements pr1 {
    public final /* synthetic */ EventDispatcher d;
    public final /* synthetic */ ReactImageView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej8(EventDispatcher eventDispatcher, ReactImageView reactImageView) {
        super(new aj8());
        this.d = eventDispatcher;
        this.e = reactImageView;
    }

    @Override // defpackage.pr1
    public final void d(String str) {
        str.getClass();
    }

    @Override // defpackage.pr1
    public final void j(Object obj, String str) {
        str.getClass();
    }

    @Override // defpackage.pr1
    public final void l(String str, Throwable th) {
        str.getClass();
        th.getClass();
        EventDispatcher eventDispatcher = this.d;
        if (eventDispatcher == null) {
            return;
        }
        ReactImageView reactImageView = this.e;
        eventDispatcher.d(new rs4(jr0.y(reactImageView), reactImageView.getId(), 1, th.getMessage(), null, 0, 0, 0, 0));
    }

    @Override // defpackage.pr1
    public final void o(String str, Object obj, Animatable animatable) {
        EventDispatcher eventDispatcher;
        os4 os4Var = (os4) obj;
        str.getClass();
        if (os4Var != null) {
            ReactImageView reactImageView = this.e;
            if (reactImageView.getImageSource() == null || (eventDispatcher = this.d) == null) {
                return;
            }
            int iY = jr0.y(reactImageView);
            int id = reactImageView.getId();
            au4 imageSource$ReactAndroid_release = reactImageView.getImageSource();
            eventDispatcher.d(new rs4(iY, id, 2, null, imageSource$ReactAndroid_release != null ? imageSource$ReactAndroid_release.a : null, os4Var.getWidth(), os4Var.getHeight(), 0, 0));
            eventDispatcher.d(new rs4(jr0.y(reactImageView), reactImageView.getId(), 3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        int i3;
        EventDispatcher eventDispatcher = this.d;
        if (eventDispatcher != null) {
            ReactImageView reactImageView = this.e;
            if (reactImageView.getImageSource() == null) {
                i3 = i2;
            } else {
                int iY = jr0.y(reactImageView);
                int id = reactImageView.getId();
                au4 imageSource$ReactAndroid_release = reactImageView.getImageSource();
                i3 = i2;
                eventDispatcher.d(new rs4(iY, id, 5, null, imageSource$ReactAndroid_release != null ? imageSource$ReactAndroid_release.a : null, 0, 0, i3, 10000));
            }
        } else {
            i3 = i2;
        }
        return super.onLevelChange(i3);
    }

    @Override // defpackage.pr1
    public final void q(Object obj, String str) {
        str.getClass();
        EventDispatcher eventDispatcher = this.d;
        if (eventDispatcher == null) {
            return;
        }
        ReactImageView reactImageView = this.e;
        eventDispatcher.d(new rs4(jr0.y(reactImageView), reactImageView.getId(), 4));
    }

    @Override // defpackage.pr1
    public final void r(String str, Throwable th) {
        str.getClass();
        th.getClass();
    }
}
