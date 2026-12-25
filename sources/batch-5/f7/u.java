package f7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R;
import com.live.view.match.PlayOffView;
import core.request.result.MatchPromotion;
import core.request.result.MatchScoreTeam;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u extends RecyclerView.h<a> {
    public static final b d = new b(null);
    private final Context a;
    private LayoutInflater b;
    private final ArrayList<c0> c;

    public static class a extends RecyclerView.f0 {
        public void a(Context context, int i8, c0 rank) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(rank, "rank");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View itemView) {
            super(itemView);
            kotlin.jvm.internal.k.f(itemView, "itemView");
            bd.b.e(itemView);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static final class c extends a {
        private final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View itemView) {
            super(itemView);
            kotlin.jvm.internal.k.f(itemView, "itemView");
            this.a = (TextView) itemView.findViewById(R.id.mTvGroupName);
        }

        @Override // f7.u.a
        public void a(Context context, int i8, c0 rank) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(rank, "rank");
            super.a(context, i8, rank);
            TextView textView = this.a;
            String strA = rank.a();
            if (strA == null) {
                strA = "";
            }
            textView.setText(strA);
        }
    }

    public static final class d extends a {
        private final PlayOffView a;

        public static final class a implements r7.c {
            a() {
            }

            @Override // r7.c
            public void a(Context context, View view, MatchPromotion matchPromotion) {
                kotlin.jvm.internal.k.f(context, "context");
                kotlin.jvm.internal.k.f(view, "view");
                ImageView leftTeamLogo = (ImageView) view.findViewById(R.id.mIvLeftTeamLogo);
                q7.b bVar = q7.b.a;
                kotlin.jvm.internal.k.e(leftTeamLogo, "leftTeamLogo");
                bVar.b(context, leftTeamLogo, matchPromotion != null ? matchPromotion.getLeftLogo() : null);
                ImageView rightTeamLogo = (ImageView) view.findViewById(R.id.mIvRightTeamLogo);
                kotlin.jvm.internal.k.e(rightTeamLogo, "rightTeamLogo");
                bVar.b(context, rightTeamLogo, matchPromotion != null ? matchPromotion.getRightLogo() : null);
                ImageView imageView = (ImageView) view.findViewById(R.id.mIvVs);
                TextView textView = (TextView) view.findViewById(R.id.mTvScore);
                if (wa.b.c(matchPromotion != null ? matchPromotion.getScore() : null)) {
                    imageView.setVisibility(0);
                    textView.setVisibility(8);
                } else {
                    imageView.setVisibility(8);
                    textView.setVisibility(0);
                    kotlin.jvm.internal.k.c(matchPromotion);
                    textView.setText(matchPromotion.getScore());
                }
            }

            @Override // r7.c
            public View b(LayoutInflater inflater) {
                kotlin.jvm.internal.k.f(inflater, "inflater");
                View viewInflate = inflater.inflate(R.layout.item_match_ranking_champion_cup, (ViewGroup) null);
                kotlin.jvm.internal.k.e(viewInflate, "inflater.inflate(R.layou…nking_champion_cup, null)");
                return viewInflate;
            }

            @Override // r7.c
            public void c(Context context, View view, MatchPromotion data, boolean z) {
                kotlin.jvm.internal.k.f(context, "context");
                kotlin.jvm.internal.k.f(view, "view");
                kotlin.jvm.internal.k.f(data, "data");
                ImageView ivTeamLogo = (ImageView) view.findViewById(R.id.mIvTeamLogo);
                if (z) {
                    q7.b bVar = q7.b.a;
                    kotlin.jvm.internal.k.e(ivTeamLogo, "ivTeamLogo");
                    bVar.a(context, ivTeamLogo, data.getLeftLogo());
                } else {
                    q7.b bVar2 = q7.b.a;
                    kotlin.jvm.internal.k.e(ivTeamLogo, "ivTeamLogo");
                    bVar2.a(context, ivTeamLogo, data.getRightLogo());
                }
                TextView textView = (TextView) view.findViewById(R.id.mTvTeamName);
                if (z) {
                    String leftName = data.getLeftName();
                    textView.setText(leftName != null ? leftName : "");
                } else {
                    String rightName = data.getRightName();
                    textView.setText(rightName != null ? rightName : "");
                }
            }

            @Override // r7.c
            public View d(LayoutInflater inflater) {
                kotlin.jvm.internal.k.f(inflater, "inflater");
                View viewInflate = inflater.inflate(R.layout.item_match_ranking_champion_large, (ViewGroup) null);
                kotlin.jvm.internal.k.e(viewInflate, "inflater.inflate(R.layou…ing_champion_large, null)");
                return viewInflate;
            }

            @Override // r7.c
            public View e(LayoutInflater inflater, boolean z) {
                kotlin.jvm.internal.k.f(inflater, "inflater");
                View view = z ? inflater.inflate(R.layout.item_match_ranking_left_team, (ViewGroup) null) : inflater.inflate(R.layout.item_match_ranking_right_team, (ViewGroup) null);
                kotlin.jvm.internal.k.e(view, "view");
                return view;
            }

            @Override // r7.c
            public void f(Context context, View view, MatchPromotion matchPromotion) {
                kotlin.jvm.internal.k.f(context, "context");
                kotlin.jvm.internal.k.f(view, "view");
                if (wa.b.c(matchPromotion != null ? matchPromotion.getScore() : null)) {
                    view.setVisibility(8);
                    return;
                }
                view.setVisibility(0);
                ImageView ivChampionTeamLogo = (ImageView) view.findViewById(R.id.mIvChampionTeamLogo);
                kotlin.jvm.internal.k.c(matchPromotion);
                if (matchPromotion.getLeftScore().compareTo(matchPromotion.getRightScore()) > 0) {
                    q7.b bVar = q7.b.a;
                    kotlin.jvm.internal.k.e(ivChampionTeamLogo, "ivChampionTeamLogo");
                    bVar.b(context, ivChampionTeamLogo, matchPromotion.getLeftLogo());
                } else {
                    q7.b bVar2 = q7.b.a;
                    kotlin.jvm.internal.k.e(ivChampionTeamLogo, "ivChampionTeamLogo");
                    bVar2.b(context, ivChampionTeamLogo, matchPromotion.getRightLogo());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View itemView) {
            super(itemView);
            kotlin.jvm.internal.k.f(itemView, "itemView");
            this.a = (PlayOffView) itemView.findViewById(R.id.mPovPromotion);
        }

        @Override // f7.u.a
        public void a(Context context, int i8, c0 rank) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(rank, "rank");
            d0 d0VarC = rank.c();
            if (d0VarC == null || this.a.m()) {
                return;
            }
            float fJ = bd.b.j(10);
            this.a.r(20 * fJ, 5 * fJ);
            this.a.p(36 * fJ, 6 * fJ, 42 * fJ, fJ * 28);
            this.a.t(d0VarC.a(), d0VarC.b(), d0VarC.c(), d0VarC.d());
            this.a.setAdapter(new a());
            this.a.c();
            this.a.a();
        }
    }

    public static final class e extends a {
        private final TextView a;
        private final ImageView b;
        private final TextView c;
        private final TextView d;
        private final TextView e;
        private final TextView f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final TextView f52g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final TextView f53h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final TextView f54i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final TextView f55j;
        private final TextView k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View itemView) {
            super(itemView);
            kotlin.jvm.internal.k.f(itemView, "itemView");
            this.a = (TextView) itemView.findViewById(R.id.mTvRankIndex);
            this.b = (ImageView) itemView.findViewById(R.id.mIvTeamLogo);
            this.c = (TextView) itemView.findViewById(R.id.mTvTeamName);
            this.d = (TextView) itemView.findViewById(R.id.mTvJ);
            this.e = (TextView) itemView.findViewById(R.id.mTvV);
            this.f = (TextView) itemView.findViewById(R.id.mTvE);
            this.f52g = (TextView) itemView.findViewById(R.id.mTvD);
            this.f53h = (TextView) itemView.findViewById(R.id.mTvPf);
            this.f54i = (TextView) itemView.findViewById(R.id.mTvPc);
            this.f55j = (TextView) itemView.findViewById(R.id.mTvDifPts);
            this.k = (TextView) itemView.findViewById(R.id.mTvPts);
        }

        @Override // f7.u.a
        public void a(Context context, int i8, c0 rank) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(rank, "rank");
            super.a(context, i8, rank);
            this.a.setText(String.valueOf(rank.b()));
            MatchScoreTeam matchScoreTeamD = rank.d();
            if (matchScoreTeamD != null) {
                this.c.setText(matchScoreTeamD.getTeamName());
                q7.b bVar = q7.b.a;
                ImageView mIvTeamLogo = this.b;
                kotlin.jvm.internal.k.e(mIvTeamLogo, "mIvTeamLogo");
                bVar.c(context, mIvTeamLogo, matchScoreTeamD.getLogo());
                this.d.setText(matchScoreTeamD.getGameCount());
                this.e.setText(matchScoreTeamD.getWinCount());
                this.f.setText(matchScoreTeamD.getDrawCount());
                this.f52g.setText(matchScoreTeamD.getLossCount());
                this.f53h.setText(matchScoreTeamD.getGoalCount());
                this.f54i.setText(matchScoreTeamD.getConcedeCount());
                this.f55j.setText(matchScoreTeamD.getGoalDifference());
                this.k.setText(matchScoreTeamD.getPoint());
            }
        }
    }

    public u(Context mContext) {
        kotlin.jvm.internal.k.f(mContext, "mContext");
        this.a = mContext;
        this.c = new ArrayList<>();
    }

    public final void a(c0 rank) {
        kotlin.jvm.internal.k.f(rank, "rank");
        this.c.add(0, rank);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void onBindViewHolder(a holder, int i8) {
        kotlin.jvm.internal.k.f(holder, "holder");
        Context context = this.a;
        c0 c0Var = this.c.get(i8);
        kotlin.jvm.internal.k.e(c0Var, "mRankGroups[position]");
        holder.a(context, i8, c0Var);
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public a onCreateViewHolder(ViewGroup parent, int i8) {
        kotlin.jvm.internal.k.f(parent, "parent");
        if (this.b == null) {
            this.b = LayoutInflater.from(this.a);
        }
        if (i8 == 0) {
            LayoutInflater layoutInflater = this.b;
            kotlin.jvm.internal.k.c(layoutInflater);
            View viewInflate = layoutInflater.inflate(R.layout.layout_match_rank_group, parent, false);
            kotlin.jvm.internal.k.e(viewInflate, "mLayoutInflater!!.inflat…ank_group, parent, false)");
            return new c(viewInflate);
        }
        if (i8 == 2) {
            LayoutInflater layoutInflater2 = this.b;
            kotlin.jvm.internal.k.c(layoutInflater2);
            View viewInflate2 = layoutInflater2.inflate(R.layout.layout_match_rank_data_highlight, parent, false);
            kotlin.jvm.internal.k.e(viewInflate2, "mLayoutInflater!!.inflat…highlight, parent, false)");
            return new e(viewInflate2);
        }
        if (i8 == 3) {
            View view = new View(this.a);
            view.setLayoutParams(new RecyclerView.q(-1, 50));
            return new a(view);
        }
        if (i8 != 4) {
            LayoutInflater layoutInflater3 = this.b;
            kotlin.jvm.internal.k.c(layoutInflater3);
            View viewInflate3 = layoutInflater3.inflate(R.layout.layout_match_rank_data_normal, parent, false);
            kotlin.jvm.internal.k.e(viewInflate3, "mLayoutInflater!!.inflat…ta_normal, parent, false)");
            return new e(viewInflate3);
        }
        LayoutInflater layoutInflater4 = this.b;
        kotlin.jvm.internal.k.c(layoutInflater4);
        View viewInflate4 = layoutInflater4.inflate(R.layout.layout_match_rank_promotion, parent, false);
        kotlin.jvm.internal.k.e(viewInflate4, "mLayoutInflater!!.inflat…promotion, parent, false)");
        return new d(viewInflate4);
    }

    public final void d(ArrayList<c0> ranks) {
        kotlin.jvm.internal.k.f(ranks, "ranks");
        this.c.clear();
        this.c.addAll(ranks);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.c.size();
    }

    public int getItemViewType(int i8) {
        return this.c.get(i8).e();
    }
}
