package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouPlaylistFragment;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wv3 extends q2b {
    public final List r;
    public final String s;
    public final long t;

    public wv3(Fragment fragment, List list, String str, long j) {
        super(fragment);
        this.r = list;
        this.s = str;
        this.t = j;
    }

    @Override // defpackage.q14
    public final boolean b(long j) {
        return (j >>> 32) == this.t && (j & 4294967295L) < ((long) this.r.size());
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        try {
            ForYouChannelInfo forYouChannelInfo = (ForYouChannelInfo) CollectionsKt.R(i2, this.r);
            if (forYouChannelInfo == null) {
                return new Fragment();
            }
            int type = forYouChannelInfo.getType();
            if (type == 1) {
                ForYouNewFragment forYouNewFragment = new ForYouNewFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("tabId", forYouChannelInfo);
                bundle.putInt("tabIndex", i2);
                forYouNewFragment.setArguments(bundle);
                return forYouNewFragment;
            }
            if (type == 2) {
                ForYouNewBookFragment forYouNewBookFragment = new ForYouNewBookFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("tabId", forYouChannelInfo);
                bundle2.putInt("tabIndex", i2);
                forYouNewBookFragment.setArguments(bundle2);
                return forYouNewBookFragment;
            }
            if (type != 3) {
                ForYouNewFragment forYouNewFragment2 = new ForYouNewFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putSerializable("tabId", forYouChannelInfo);
                bundle3.putInt("tabIndex", i2);
                forYouNewFragment2.setArguments(bundle3);
                return forYouNewFragment2;
            }
            String str = this.s;
            str.getClass();
            ForYouPlaylistFragment forYouPlaylistFragment = new ForYouPlaylistFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putInt("tab_id", forYouChannelInfo.getTabId());
            bundle4.putInt("tab_index", i2);
            bundle4.putString("cfg_id", str);
            forYouPlaylistFragment.setArguments(bundle4);
            return forYouPlaylistFragment;
        } catch (Exception e) {
            e.fillInStackTrace();
            return new Fragment();
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.r.size();
    }

    @Override // defpackage.q14, androidx.recyclerview.widget.q
    public final long getItemId(int i2) {
        return ((long) i2) | (this.t << 32);
    }
}
