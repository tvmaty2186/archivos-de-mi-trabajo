package defpackage;

import android.view.View;
import android.webkit.WebView;
import androidx.viewpager2.widget.ViewPager2;
import io.bidmachine.rendering.internal.controller.d;
import io.bidmachine.rendering.internal.view.f;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.util.c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Result;
import kotlin.Unit;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class e1b implements mo, w4, vqb, q0c, u5c, l4c {
    public final /* synthetic */ int a;
    public final Object b;

    public e1b() {
        this.a = 6;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.b = executorServiceNewSingleThreadExecutor;
    }

    @Override // defpackage.q0c
    public void a() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 3:
                ((ryb) obj).a.b(EventType.OnComplete, null, null);
                break;
            default:
                px8 px8Var = Result.Companion;
                ((zz0) obj).resumeWith(Result.m806constructorimpl(Unit.a));
                break;
        }
    }

    @Override // defpackage.l4c
    public void b(d dVar, eb3 eb3Var) {
        eb3Var.getClass();
        mq5.b(((f) this.b).a, "onAdPhaseFailToLoad (%s) - %s", true, dVar, eb3Var);
        dVar.s();
    }

    @Override // defpackage.l4c
    public void c(d3c d3cVar, eb3 eb3Var) {
        d3cVar.getClass();
        eb3Var.getClass();
    }

    @Override // defpackage.vqb
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) jr0.e(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // defpackage.l4c
    public void d(d dVar) {
        f fVar = (f) this.b;
        c cVar = fVar.a;
        mq5.b(cVar, "onAdPhaseLoaded (%s)", false, dVar);
        dVar.g(fVar, fVar);
        dVar.w = new y0c(fVar);
        mq5.b(cVar, "notifyPlaceholderLoaded", false, new Object[0]);
        gra.a(new k3c(fVar, 1));
    }

    @Override // defpackage.vqb
    public String[] f() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // defpackage.mo
    public iq3 get(int i2) {
        return (iq3) this.b;
    }

    @Override // defpackage.vqb
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        return (DropDataContentProviderBoundaryInterface) jr0.e(DropDataContentProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getDropDataProvider());
    }

    @Override // defpackage.vqb
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) jr0.e(ProfileStoreBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getProfileStore());
    }

    @Override // defpackage.vqb
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) jr0.e(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // defpackage.vqb
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) jr0.e(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getWebkitToCompatConverter());
    }

    @Override // defpackage.w4
    public boolean i(View view) {
        ve9 ve9Var = (ve9) this.b;
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = (ViewPager2) ve9Var.e;
        if (viewPager2.r) {
            viewPager2.e(currentItem, true);
        }
        return true;
    }

    public /* synthetic */ e1b(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.l4c
    public void a(d3c d3cVar) {
        d3cVar.getClass();
        ((d) d3cVar).t();
    }
}
