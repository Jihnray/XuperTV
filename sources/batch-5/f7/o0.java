package f7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R;
import core.request.result.Channel;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o0 extends RecyclerView.h<c> {
    private final Context a;
    private final ArrayList<Channel> b;
    private a c;
    private b d;

    public interface a {
        void a(int i8);
    }

    public interface b {
        void a(boolean z, int i8, View view);
    }

    public final class c extends RecyclerView.f0 {
        private TextView a;
        private ImageView b;
        final /* synthetic */ o0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(o0 o0Var, View itemView) {
            super(itemView);
            kotlin.jvm.internal.k.f(itemView, "itemView");
            this.c = o0Var;
            this.a = (TextView) itemView.findViewById(R.id.mTextChannel);
            this.b = (ImageView) itemView.findViewById(R.id.mIvChannelIcon);
        }

        public final ImageView a() {
            return this.b;
        }

        public final TextView b() {
            return this.a;
        }
    }

    public long getItemId(int i8) {
        return i8;
    }

    public o0(Context mContext, ArrayList<Channel> mData) {
        kotlin.jvm.internal.k.f(mContext, "mContext");
        kotlin.jvm.internal.k.f(mData, "mData");
        this.a = mContext;
        this.b = mData;
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(o0 this$0, int i8, View view) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        a aVar = this$0.c;
        if (aVar != null) {
            kotlin.jvm.internal.k.c(aVar);
            aVar.a(i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(o0 this$0, int i8, c holder, View v, boolean z) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(holder, "$holder");
        b bVar = this$0.d;
        if (bVar != null) {
            kotlin.jvm.internal.k.c(bVar);
            kotlin.jvm.internal.k.e(v, "v");
            bVar.a(z, i8, v);
        }
        if (z) {
            ((RecyclerView.f0) holder).itemView.setBackgroundResource(R.color.color_main);
        } else {
            ((RecyclerView.f0) holder).itemView.setBackgroundResource(R.color.color_transparent);
        }
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onBindViewHolder(final c holder, final int i8) {
        kotlin.jvm.internal.k.f(holder, "holder");
        Channel channel = this.b.get(i8);
        kotlin.jvm.internal.k.e(channel, "mData[position]");
        Channel channel2 = channel;
        Drawable placeholder = v2.c.a(this.a, R.drawable.live_channel_default_icon);
        ca.q0 q0Var = ca.q0.a;
        av.e.a(channel2);
        String showIconUrl = channel2.getShowIconUrl();
        ImageView imageViewA = holder.a();
        kotlin.jvm.internal.k.e(imageViewA, "holder.mIvChannelIcon");
        Context context = this.a;
        kotlin.jvm.internal.k.e(placeholder, "placeholder");
        ca.q0.m(q0Var, showIconUrl, imageViewA, context, placeholder, 0, null, 48, null);
        holder.b().setText(channel2.getName());
        holder.b().setOnClickListener(new View.OnClickListener() { // from class: f7.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o0.d(this.a, i8, view);
            }
        });
        holder.b().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: f7.n0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                o0.e(this.a, i8, holder, view, z);
            }
        });
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public c onCreateViewHolder(ViewGroup parent, int i8) {
        kotlin.jvm.internal.k.f(parent, "parent");
        View view = LayoutInflater.from(this.a).inflate(R.layout.layout_search_result, parent, false);
        kotlin.jvm.internal.k.e(view, "view");
        return new c(this, view);
    }

    public final void g(a listener) {
        kotlin.jvm.internal.k.f(listener, "listener");
        this.c = listener;
    }

    public int getItemCount() {
        return this.b.size();
    }

    public final void h(b listener) {
        kotlin.jvm.internal.k.f(listener, "listener");
        this.d = listener;
    }
}
