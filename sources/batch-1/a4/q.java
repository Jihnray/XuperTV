package a4;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f180b;

    public String a(String str) {
        int identifier = this.f179a.getIdentifier(str, "string", this.f180b);
        if (identifier == 0) {
            return null;
        }
        return this.f179a.getString(identifier);
    }

    public q(Context context) {
        n.i(context);
        Resources resources = context.getResources();
        this.f179a = resources;
        this.f180b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }
}
