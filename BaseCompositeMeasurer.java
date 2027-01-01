package io.bidmachine.rendering.measurer;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.be;
import defpackage.eb3;
import defpackage.s5;
import io.bidmachine.rendering.measurer.Measurer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u0001B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lio/bidmachine/rendering/measurer/BaseCompositeMeasurer;", "Lio/bidmachine/rendering/measurer/Measurer;", "MeasurerType", "Landroid/view/View;", "ViewType", "", "measurerList", "<init>", "(Ljava/util/List;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onViewCreated", "(Landroid/view/View;)V", "onViewReady", "Landroid/view/ViewGroup;", "container", "onViewAddedToContainer", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "onShown", "()V", "onClicked", "Leb3;", "error", "onError", "(Leb3;)V", "Ljava/lang/Runnable;", "postback", "destroy", "(Ljava/lang/Runnable;)V", "", "a", "Ljava/util/List;", "getMeasurerList", "()Ljava/util/List;", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BaseCompositeMeasurer<MeasurerType extends Measurer<ViewType>, ViewType extends View> implements Measurer<ViewType> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List measurerList;

    public BaseCompositeMeasurer(@NotNull List<? extends MeasurerType> list) {
        list.getClass();
        this.measurerList = new CopyOnWriteArrayList(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(BaseCompositeMeasurer baseCompositeMeasurer, Handler handler, Runnable runnable) {
        baseCompositeMeasurer.getClass();
        handler.getClass();
        runnable.getClass();
        baseCompositeMeasurer.measurerList.clear();
        handler.post(runnable);
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void destroy(@Nullable Runnable postback) {
        s5 s5Var;
        if (postback != null) {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            s5Var = new s5(this.measurerList.size(), new be(this, 7, new Handler(looperMyLooper), postback));
        } else {
            s5Var = null;
        }
        Iterator it = this.measurerList.iterator();
        while (it.hasNext()) {
            ((Measurer) it.next()).destroy(s5Var);
        }
    }

    @NotNull
    public final List<MeasurerType> getMeasurerList() {
        return this.measurerList;
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onClicked() {
        Iterator it = this.measurerList.iterator();
        while (it.hasNext()) {
            ((Measurer) it.next()).onClicked();
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onError(@NotNull eb3 error) {
        error.getClass();
        Iterator it = this.measurerList.iterator();
        while (it.hasNext()) {
            ((Measurer) it.next()).onError(error);
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onShown() {
        Iterator it = this.measurerList.iterator();
        while (it.hasNext()) {
            ((Measurer) it.next()).onShown();
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewAddedToContainer(@NotNull ViewType view, @NotNull ViewGroup container) {
        view.getClass();
        container.getClass();
        Iterator it = this.measurerList.iterator();
        while (it.hasNext()) {
            ((Measurer) it.next()).onViewAddedToContainer(view, container);
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewCreated(@NotNull ViewType view) {
        view.getClass();
        Iterator it = this.measurerList.iterator();
        while (it.hasNext()) {
            ((Measurer) it.next()).onViewCreated(view);
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewReady(@NotNull ViewType view) {
        view.getClass();
        Iterator it = this.measurerList.iterator();
        while (it.hasNext()) {
            ((Measurer) it.next()).onViewReady(view);
        }
    }
}
