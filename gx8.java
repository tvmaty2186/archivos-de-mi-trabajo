package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import com.aliyun.sls.android.core.SLSAndroid;
import com.aliyun.sls.android.core.configuration.Configuration;
import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.core.sender.Sender;
import com.aliyun.sls.android.producer.LogProducerResult;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.common.collect.ImmutableList;
import com.google.firebase.components.DependencyException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.BannerDetail;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.xbanner.XBanner;
import com.tapjoy.TJActivity;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gx8 implements SLSAndroid.OptionConfiguration, Sender.Callback, k29, xo1, Continuation, ju0, XBanner.XBannerAdapter, ud7, l14, gaa, q44 {
    public final /* synthetic */ int a;

    public /* synthetic */ gx8(em3 em3Var) {
        this.a = 17;
    }

    public static /* synthetic */ void c() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void d(int i2, long j) throws IOException {
        throw new IOException("Content-Length (" + j + ((Object) ") and stream length (") + i2 + ((Object) ") disagree"));
    }

    public static /* synthetic */ void e(int i2, String str) {
        throw new IllegalStateException((str + i2).toString());
    }

    public static /* synthetic */ void f(int i2, String str, String str2) throws ErrException {
        throw new ErrException(str, str2, null, i2, null);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void h(Object obj, Throwable th, String str) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2) {
        throw new DependencyException(str + obj + obj2);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3, Object obj4, Throwable th) {
        throw new RuntimeException(str + obj + obj2 + obj3 + obj4, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(StringBuilder sb, int i2, int i3) {
        sb.append(i2);
        sb.append((char) i3);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    @Override // defpackage.l14
    public void a(Bundle bundle) {
        int i2 = TestDialogActivity.O;
        rea.j("弹框消失了 " + bundle.getBoolean("result_switch_account", false));
    }

    @Override // defpackage.xo1
    public void accept(Object obj) {
        switch (this.a) {
            case 11:
                ((r49) obj).b.u();
                break;
            default:
                ((s49) obj).b.u();
                break;
        }
    }

    @Override // defpackage.k29
    public Object apply(Object obj) {
        switch (this.a) {
            case 8:
                throw new SynchronizationException("Timed out while trying to acquire the lock.", (Throwable) obj);
            case 9:
                throw new SynchronizationException("Timed out while trying to open db.", (Throwable) obj);
            case 10:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    Cursor cursor = cursorRawQuery;
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        jw jwVarA = y90.a();
                        jwVarA.t(cursor.getString(1));
                        jwVarA.d = w68.b(cursor.getInt(2));
                        String string = cursor.getString(3);
                        jwVarA.c = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(jwVarA.c());
                        break;
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
            default:
                return Integer.valueOf(((uga) obj).c);
        }
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        switch (this.a) {
            case 18:
                jna.d(bundle.getInt(Integer.toString(0, 36), -1) == 2);
                int i2 = bundle.getInt(Integer.toString(1, 36), 5);
                float f = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                return f == -1.0f ? new gu9(i2) : new gu9(i2, f);
            case 24:
                jna.d(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new ica(bundle.getBoolean(Integer.toString(2, 36), false)) : new ica();
            case 25:
                int i3 = bundle.getInt(Integer.toString(0, 36), 0);
                long j = bundle.getLong(Integer.toString(1, 36), C.TIME_UNSET);
                long j2 = bundle.getLong(Integer.toString(2, 36), 0L);
                boolean z = bundle.getBoolean(Integer.toString(3, 36));
                Bundle bundle2 = bundle.getBundle(Integer.toString(4, 36));
                sd sdVar = bundle2 != null ? (sd) sd.f4117h.b(bundle2) : sd.f;
                hda hdaVar = new hda();
                hdaVar.h(null, null, i3, j, j2, sdVar, z);
                return hdaVar;
            case 26:
                Bundle bundle3 = bundle.getBundle(Integer.toString(1, 36));
                td6 td6Var = bundle3 != null ? (td6) td6.g.b(bundle3) : null;
                long j3 = bundle.getLong(Integer.toString(2, 36), C.TIME_UNSET);
                long j4 = bundle.getLong(Integer.toString(3, 36), C.TIME_UNSET);
                long j5 = bundle.getLong(Integer.toString(4, 36), C.TIME_UNSET);
                boolean z2 = bundle.getBoolean(Integer.toString(5, 36), false);
                boolean z3 = bundle.getBoolean(Integer.toString(6, 36), false);
                Bundle bundle4 = bundle.getBundle(Integer.toString(7, 36));
                md6 md6Var = bundle4 != null ? new md6(bundle4.getLong(Integer.toString(0, 36), C.TIME_UNSET), bundle4.getLong(Integer.toString(1, 36), C.TIME_UNSET), bundle4.getLong(Integer.toString(2, 36), C.TIME_UNSET), bundle4.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle4.getFloat(Integer.toString(4, 36), -3.4028235E38f)) : null;
                boolean z4 = bundle.getBoolean(Integer.toString(8, 36), false);
                long j6 = bundle.getLong(Integer.toString(9, 36), 0L);
                long j7 = bundle.getLong(Integer.toString(10, 36), C.TIME_UNSET);
                int i4 = bundle.getInt(Integer.toString(11, 36), 0);
                int i5 = bundle.getInt(Integer.toString(12, 36), 0);
                long j8 = bundle.getLong(Integer.toString(13, 36), 0L);
                jda jdaVar = new jda();
                jdaVar.b(jda.r, td6Var, j3, j4, j5, z2, z3, md6Var, j6, j7, i4, i5, j8);
                jdaVar.k = z4;
                return jdaVar;
            case 27:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(0, 36));
                return new vga(bundle.getString(Integer.toString(1, 36), ""), (ox3[]) (parcelableArrayList == null ? ImmutableList.of() : lu0.A(ox3.H, parcelableArrayList)).toArray(new ox3[0]));
            default:
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                return parcelableArrayList2 == null ? new xga(new vga[0]) : new xga((vga[]) lu0.A(vga.f, parcelableArrayList2).toArray(new vga[0]));
        }
    }

    @Override // com.newleaf.app.android.victor.xbanner.XBanner.XBannerAdapter
    public void loadBanner(XBanner xBanner, Object obj, View view, int i2) {
        BannerDetail bannerDetail = obj instanceof BannerDetail ? (BannerDetail) obj : null;
        if (bannerDetail != null) {
            ImageView imageView = (ImageView) view.findViewById(R.id.img_banner);
            String strTitle = bannerDetail.title();
            if (strTitle == null) {
                strTitle = imageView.getContext().getString(R.string.description_jump);
                strTitle.getClass();
            }
            imageView.setContentDescription(strTitle);
            Set set = x94.a;
            x94.m(bannerDetail.getPic(), imageView, z69.a(6.0f), Integer.valueOf(R.drawable.reward_banner_default_place), null, null, null, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.a(102.0f))), false, false, false, null, 16240);
        }
    }

    @Override // com.aliyun.sls.android.core.sender.Sender.Callback
    public void onCall(String str, LogProducerResult logProducerResult) {
        if (LogProducerResult.LOG_PRODUCER_SEND_UNAUTHORIZED == logProducerResult || LogProducerResult.LOG_PRODUCER_PARAMETERS_INVALID == logProducerResult) {
            Credentials credentials = new Credentials();
            credentials.accessKeyId = "LTAI5t6iSNQfHk5WUUiYxE9M";
            credentials.accessKeySecret = "92Fh7itA0AXafx0lGWwkOmNf33CfP5";
            SLSAndroid.setCredentials(credentials);
        }
    }

    @Override // com.aliyun.sls.android.core.SLSAndroid.OptionConfiguration
    public void onConfiguration(Configuration configuration) {
        configuration.getClass();
        configuration.enableNetworkDiagnosis = Boolean.TRUE;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            b70 b70Var = (b70) task.getResult();
            b70Var.getClass();
            File file = b70Var.c;
            if (file.delete()) {
                file.getPath();
            } else {
                file.getPath();
            }
            z = true;
        } else {
            task.getException();
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        return TJActivity.a(view, ktbVar);
    }

    public /* synthetic */ gx8(int i2) {
        this.a = i2;
    }
}
