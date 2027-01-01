package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class og5 extends ng5 {
    public static final SparseIntArray N;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.cl_ranking_group, 1);
        sparseIntArray.put(R.id.cl_number_group, 2);
        sparseIntArray.put(R.id.tv_ranking_text, 3);
        sparseIntArray.put(R.id.tv_ranking_value, 4);
        sparseIntArray.put(R.id.rank_line1, 5);
        sparseIntArray.put(R.id.cl_vote_rank_group, 6);
        sparseIntArray.put(R.id.tv_votes_text, 7);
        sparseIntArray.put(R.id.tv_votes_value, 8);
        sparseIntArray.put(R.id.rank_line2, 9);
        sparseIntArray.put(R.id.cl_vote_lead_group, 10);
        sparseIntArray.put(R.id.tv_votes_lead_text, 11);
        sparseIntArray.put(R.id.tv_votes_lead_value, 12);
        sparseIntArray.put(R.id.cl_vote_pop, 13);
        sparseIntArray.put(R.id.iv_vote1, 14);
        sparseIntArray.put(R.id.tv_vote_num_pop, 15);
        sparseIntArray.put(R.id.cl_vote, 16);
        sparseIntArray.put(R.id.view_vote_bg1, 17);
        sparseIntArray.put(R.id.view_vote_bg2, 18);
        sparseIntArray.put(R.id.tv_vote, 19);
        sparseIntArray.put(R.id.tv_vote_num, 20);
        sparseIntArray.put(R.id.tv_campaign, 21);
        sparseIntArray.put(R.id.more_vote_click_guide, 22);
        sparseIntArray.put(R.id.view_light_shadow, 23);
        sparseIntArray.put(R.id.rv_vote_recommend, 24);
        sparseIntArray.put(R.id.tv_full_ranking, 25);
        sparseIntArray.put(R.id.iv_arrow, 26);
        sparseIntArray.put(R.id.group_view_full_ranking, 27);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.M = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.M = 1L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
