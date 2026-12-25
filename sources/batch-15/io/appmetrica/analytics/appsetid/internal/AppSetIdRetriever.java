package io.appmetrica.analytics.appsetid.internal;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdScope;
import java.util.ArrayList;
import u3.b;
import v4.Task;
import v4.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AppSetIdRetriever implements IAppSetIdRetriever {
    private final Object a = new Object();
    private final ArrayList b = new ArrayList();

    public static final AppSetIdScope access$convertScope(AppSetIdRetriever appSetIdRetriever, int i) {
        appSetIdRetriever.getClass();
        if (i != 1) {
            if (i != 2) {
                return AppSetIdScope.UNKNOWN;
            }
            return AppSetIdScope.DEVELOPER;
        }
        return AppSetIdScope.APP;
    }

    @Override // io.appmetrica.analytics.appsetid.internal.IAppSetIdRetriever
    public void retrieveAppSetId(Context context, final AppSetIdListener appSetIdListener) {
        Task taskA = AppSet.a(context).a();
        d<b> dVar = new d<b>() { // from class: io.appmetrica.analytics.appsetid.internal.AppSetIdRetriever$retrieveAppSetId$onCompleteListener$1
            public void onComplete(Task<b> task) {
                Object obj = this.a.a;
                AppSetIdRetriever appSetIdRetriever = this.a;
                synchronized (obj) {
                    appSetIdRetriever.b.remove(this);
                }
                if (task.o()) {
                    appSetIdListener.onAppSetIdRetrieved(((b) task.k()).a(), AppSetIdRetriever.access$convertScope(this.a, ((b) task.k()).b()));
                } else {
                    appSetIdListener.onFailure(task.j());
                }
            }
        };
        synchronized (this.a) {
            this.b.add(dVar);
        }
        taskA.c(dVar);
    }
}
