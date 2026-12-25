package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m1 implements Iterable<Intent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Intent> f1210a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1211b;

    public interface a {
        Intent R1();
    }

    public void k() {
        l(null);
    }

    public static m1 i(Context context) {
        return new m1(context);
    }

    public m1 e(Intent intent) {
        this.f1210a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m1 f(Activity activity) {
        Intent intentR1 = activity instanceof a ? ((a) activity).R1() : null;
        if (intentR1 == null) {
            intentR1 = k.a(activity);
        }
        if (intentR1 != null) {
            ComponentName component = intentR1.getComponent();
            if (component == null) {
                component = intentR1.resolveActivity(this.f1211b.getPackageManager());
            }
            h(component);
            e(intentR1);
        }
        return this;
    }

    public m1 h(ComponentName componentName) {
        int size = this.f1210a.size();
        try {
            Intent intentB = k.b(this.f1211b, componentName);
            while (intentB != null) {
                this.f1210a.add(size, intentB);
                intentB = k.b(this.f1211b, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f1210a.iterator();
    }

    public void l(Bundle bundle) {
        if (this.f1210a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        ArrayList<Intent> arrayList = this.f1210a;
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.j(this.f1211b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f1211b.startActivity(intent);
    }

    private m1(Context context) {
        this.f1211b = context;
    }
}
