package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.facebook.j0;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.manager.d;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.nativead.view.MediaView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class at1 extends TimerTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ at1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        Object[] objArr = 0;
        z = false;
        boolean z = false;
        int i2 = 0;
        objArr = 0;
        objArr = 0;
        switch (this.a) {
            case 0:
                bt1 bt1Var = (bt1) this.b;
                ((d) bt1Var.b.getValue()).postValue(Integer.valueOf(bt1Var.a));
                break;
            case 1:
                no4 no4Var = (no4) this.b;
                VideoProgressUpdate adProgress = no4Var.getAdProgress();
                AdMediaInfo adMediaInfo = no4Var.r;
                if (adMediaInfo != null) {
                    ArrayList arrayList = no4Var.m;
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((VideoAdPlayer.VideoAdPlayerCallback) obj).onAdProgress(adMediaInfo, adProgress);
                    }
                }
                break;
            case 2:
                try {
                    boolean z2 = ((MediaView) this.b).t;
                    MediaView mediaView = (MediaView) this.b;
                    if (z2) {
                        mediaView.b();
                    } else {
                        boolean globalVisibleRect = mediaView.getGlobalVisibleRect(new Rect());
                        boolean zIsShown = mediaView.isShown();
                        boolean zHasWindowFocus = mediaView.hasWindowFocus();
                        if (globalVisibleRect && zIsShown && zHasWindowFocus) {
                            objArr = 1;
                        }
                        MediaView mediaView2 = (MediaView) this.b;
                        int i3 = 2;
                        if (objArr == 0) {
                            rya.l(new eg6(mediaView2, i3));
                        } else {
                            try {
                                MediaPlayer mediaPlayer = mediaView2.f3227i;
                                int i4 = 3;
                                if (mediaPlayer != null && mediaView2.e() && !((MediaView) this.b).t && mediaPlayer.isPlaying()) {
                                    MediaView mediaView3 = (MediaView) this.b;
                                    if (mediaView3.v == 0) {
                                        mediaView3.v = mediaPlayer.getDuration();
                                    }
                                    if (((MediaView) this.b).v != 0) {
                                        int currentPosition = mediaPlayer.getCurrentPosition() * 100;
                                        MediaView mediaView4 = (MediaView) this.b;
                                        int i5 = currentPosition / mediaView4.v;
                                        int i6 = mediaView4.w;
                                        if (i5 >= i6 * 25) {
                                            if (i6 == 0) {
                                                az5.a(new g52(i5, 6));
                                                ((MediaView) this.b).h(TrackingEvent.start);
                                            } else if (i6 == 1) {
                                                az5.a(new g52(i5, 7));
                                                ((MediaView) this.b).h(TrackingEvent.firstQuartile);
                                            } else if (i6 == 2) {
                                                az5.a(new g52(i5, 8));
                                                ((MediaView) this.b).h(TrackingEvent.midpoint);
                                            } else if (i6 == 3) {
                                                az5.a(new g52(i5, 9));
                                                ((MediaView) this.b).h(TrackingEvent.thirdQuartile);
                                            }
                                            ((MediaView) this.b).w++;
                                        }
                                    }
                                }
                                az5.d("MediaView is on screen");
                                rya.l(new eg6((MediaView) this.b, i4));
                            } catch (IllegalStateException unused) {
                                ((MediaView) this.b).b();
                                return;
                            }
                        }
                    }
                } catch (Throwable unused2) {
                    MediaView mediaView5 = (MediaView) this.b;
                    int i7 = MediaView.C;
                    mediaView5.b();
                    return;
                }
                break;
            default:
                o9b o9bVar = (o9b) this.b;
                try {
                    Handler handler = null;
                    if (st1.a.contains(o9b.class)) {
                        weakReference = null;
                    } else {
                        try {
                            weakReference = o9bVar.b;
                        } catch (Throwable th) {
                            st1.a(o9b.class, th);
                            weakReference = null;
                        }
                    }
                    Activity activity = (Activity) weakReference.get();
                    View viewP = rv.P(activity);
                    if (activity != null && viewP != null) {
                        Object simpleName = activity.getClass().getSimpleName();
                        hc1 hc1Var = hc1.a;
                        if (!st1.a.contains(hc1.class)) {
                            try {
                                z = hc1.g.get();
                            } catch (Throwable th2) {
                                st1.a(hc1.class, th2);
                            }
                        }
                        if (z) {
                            FutureTask futureTask = new FutureTask(new wv2(viewP));
                            if (!st1.a.contains(o9b.class)) {
                                try {
                                    handler = o9bVar.a;
                                } catch (Throwable th3) {
                                    st1.a(o9b.class, th3);
                                }
                            }
                            handler.post(futureTask);
                            Object obj2 = "";
                            try {
                                obj2 = (String) futureTask.get(1L, TimeUnit.SECONDS);
                            } catch (Exception e) {
                                Log.e(o9b.a(), "Failed to take screenshot.", e);
                            }
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("screenname", simpleName);
                                jSONObject.put("screenshot", obj2);
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(m9b.d(viewP));
                                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, jSONArray);
                            } catch (JSONException unused3) {
                                Log.e(o9b.a(), "Failed to create JSONObject");
                            }
                            String string = jSONObject.toString();
                            string.getClass();
                            Set set = st1.a;
                            if (!set.contains(o9b.class)) {
                                try {
                                    if (!set.contains(o9bVar)) {
                                        try {
                                            j0.d().execute(new iw9(string, o9bVar, 24));
                                        } catch (Throwable th4) {
                                            st1.a(o9bVar, th4);
                                            return;
                                        }
                                        break;
                                    }
                                } catch (Throwable th5) {
                                    st1.a(o9b.class, th5);
                                    return;
                                }
                                Log.e(o9b.a(), "UI Component tree indexing failure!", e);
                            }
                            break;
                        }
                    }
                } catch (Exception e2) {
                    Log.e(o9b.a(), "UI Component tree indexing failure!", e2);
                }
                break;
        }
    }
}
