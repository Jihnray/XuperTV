package da;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import b2.i;
import com.bumptech.glide.l;
import com.bumptech.glide.manager.j;
import com.bumptech.glide.manager.o;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends l {
    protected void r(i iVar) {
        if (iVar instanceof b) {
            super.r(iVar);
        } else {
            super.r(new b().w0(iVar));
        }
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public <ResourceType> c<ResourceType> a(Class<ResourceType> cls) {
        return new c<>(((l) this).a, this, cls, ((l) this).b);
    }

    public d(com.bumptech.glide.c cVar, j jVar, o oVar, Context context) {
        super(cVar, jVar, oVar, context);
    }

    /* JADX INFO: renamed from: A, reason: from bridge method before code generation */
    public c<Drawable> l(File file) {
        return (c) super.l(file);
    }

    /* JADX INFO: renamed from: B, reason: from bridge method before code generation */
    public c<Drawable> m(Object obj) {
        return (c) super.m(obj);
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public c<Bitmap> b() {
        return (c) super.b();
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public c<Drawable> c() {
        return (c) super.c();
    }

    /* JADX INFO: renamed from: y, reason: from bridge method before code generation */
    public c<x1.c> d() {
        return (c) super.d();
    }

    /* JADX INFO: renamed from: z, reason: from bridge method before code generation */
    public c<File> h() {
        return (c) super.h();
    }
}
