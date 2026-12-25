package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Random f365a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, String> f366b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<String, Integer> f367c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, c> f368d = new HashMap();
    ArrayList<String> e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient Map<String, b<?>> f369f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map<String, Object> f370g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Bundle f371h = new Bundle();

    /* JADX INFO: Add missing generic type declarations: [I] */
    class a<I> extends androidx.activity.result.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d.a f374c;

        a(String str, int i, d.a aVar) {
            this.f372a = str;
            this.f373b = i;
            this.f374c = aVar;
        }

        @Override // androidx.activity.result.c
        public void b(I i, androidx.core.app.d dVar) {
            d.this.e.add(this.f372a);
            Integer num = d.this.f367c.get(this.f372a);
            d.this.f(num != null ? num.intValue() : this.f373b, this.f374c, i, dVar);
        }

        @Override // androidx.activity.result.c
        public void c() {
            d.this.k(this.f372a);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.lifecycle.d f378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<g> f379b;

        void a() {
            Iterator<g> it = this.f379b.iterator();
            while (it.hasNext()) {
                this.f378a.c(it.next());
            }
            this.f379b.clear();
        }
    }

    public abstract <I, O> void f(int i, d.a<I, O> aVar, @SuppressLint({"UnknownNullness"}) I i2, androidx.core.app.d dVar);

    /* JADX INFO: Access modifiers changed from: private */
    static class b<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.activity.result.b<O> f376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d.a<?, O> f377b;

        b(androidx.activity.result.b<O> bVar, d.a<?, O> aVar) {
            this.f376a = bVar;
            this.f377b = aVar;
        }
    }

    private void a(int i, String str) {
        this.f366b.put(Integer.valueOf(i), str);
        this.f367c.put(str, Integer.valueOf(i));
    }

    private <O> void d(String str, int i, Intent intent, b<O> bVar) {
        androidx.activity.result.b<O> bVar2;
        if (bVar != null && (bVar2 = bVar.f376a) != null) {
            bVar2.a(bVar.f377b.c(i, intent));
        } else {
            this.f370g.remove(str);
            this.f371h.putParcelable(str, new androidx.activity.result.a(i, intent));
        }
    }

    private int e() {
        int iNextInt = this.f365a.nextInt(2147418112);
        while (true) {
            int i = iNextInt + 65536;
            if (!this.f366b.containsKey(Integer.valueOf(i))) {
                return i;
            }
            iNextInt = this.f365a.nextInt(2147418112);
        }
    }

    private int j(String str) {
        Integer num = this.f367c.get(str);
        if (num != null) {
            return num.intValue();
        }
        int iE = e();
        a(iE, str);
        return iE;
    }

    public final boolean b(int i, int i2, Intent intent) {
        String str = this.f366b.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.e.remove(str);
        d(str, i2, intent, this.f369f.get(str));
        return true;
    }

    public final <O> boolean c(int i, @SuppressLint({"UnknownNullness"}) O o2) {
        androidx.activity.result.b<?> bVar;
        String str = this.f366b.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.e.remove(str);
        b<?> bVar2 = this.f369f.get(str);
        if (bVar2 != null && (bVar = bVar2.f376a) != null) {
            bVar.a(o2);
            return true;
        }
        this.f371h.remove(str);
        this.f370g.put(str, o2);
        return true;
    }

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f365a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        this.f371h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i = 0; i < stringArrayList.size(); i++) {
            String str = stringArrayList.get(i);
            if (this.f367c.containsKey(str)) {
                Integer numRemove = this.f367c.remove(str);
                if (!this.f371h.containsKey(str)) {
                    this.f366b.remove(numRemove);
                }
            }
            a(integerArrayList.get(i).intValue(), stringArrayList.get(i));
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f367c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f367c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f371h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f365a);
    }

    final void k(String str) {
        Integer numRemove;
        if (!this.e.contains(str) && (numRemove = this.f367c.remove(str)) != null) {
            this.f366b.remove(numRemove);
        }
        this.f369f.remove(str);
        if (this.f370g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f370g.get(str));
            this.f370g.remove(str);
        }
        if (this.f371h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f371h.getParcelable(str));
            this.f371h.remove(str);
        }
        c cVar = this.f368d.get(str);
        if (cVar != null) {
            cVar.a();
            this.f368d.remove(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> androidx.activity.result.c<I> i(String str, d.a<I, O> aVar, androidx.activity.result.b<O> bVar) {
        int iJ = j(str);
        this.f369f.put(str, new b<>(bVar, aVar));
        if (this.f370g.containsKey(str)) {
            Object obj = this.f370g.get(str);
            this.f370g.remove(str);
            bVar.a(obj);
        }
        androidx.activity.result.a aVar2 = (androidx.activity.result.a) this.f371h.getParcelable(str);
        if (aVar2 != null) {
            this.f371h.remove(str);
            bVar.a(aVar.c(aVar2.b(), aVar2.a()));
        }
        return new a(str, iJ, aVar);
    }
}
