package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;
import q1.a0;
import q1.q;
import q1.v;
import q1.w;
import q1.y;
import q1.z;
import t1.b0;
import t1.d0;
import t1.f0;
import t1.h0;
import t1.j0;
import t1.l0;
import t1.n;
import t1.u;
import t1.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j {

    class a implements f2.f.b<i> {
        private boolean a;
        final /* synthetic */ c b;
        final /* synthetic */ List c;
        final /* synthetic */ z1.a d;

        a(c cVar, List list, z1.a aVar) {
            this.b = cVar;
            this.c = list;
            this.d = aVar;
        }

        @Override // f2.f.b
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public i get() {
            if (this.a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            k0.b.a("Glide registry");
            this.a = true;
            try {
                return j.a(this.b, this.c, this.d);
            } finally {
                this.a = false;
                k0.b.b();
            }
        }
    }

    private static void b(Context context, i iVar, n1.d dVar, n1.b bVar, f fVar) {
        k1.j iVar2;
        k1.j h0Var;
        i iVar3;
        iVar.o(new n());
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            iVar.o(new x());
        }
        Resources resources = context.getResources();
        List listG = iVar.g();
        x1.a aVar = new x1.a(context, listG, dVar, bVar);
        k1.j jVarM = l0.m(dVar);
        u uVar = new u(iVar.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (i < 28 || !fVar.a(d.c.class)) {
            iVar2 = new t1.i(uVar);
            h0Var = new h0(uVar, bVar);
        } else {
            h0Var = new b0();
            iVar2 = new t1.k();
        }
        if (i >= 28) {
            iVar.e("Animation", InputStream.class, Drawable.class, v1.h.f(listG, bVar));
            iVar.e("Animation", ByteBuffer.class, Drawable.class, v1.h.a(listG, bVar));
        }
        v1.l lVar = new v1.l(context);
        t1.c cVar = new t1.c(bVar);
        y1.a aVar2 = new y1.a();
        y1.d dVar2 = new y1.d();
        ContentResolver contentResolver = context.getContentResolver();
        iVar.c(ByteBuffer.class, new q1.c()).c(InputStream.class, new w(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, iVar2).e("Bitmap", InputStream.class, Bitmap.class, h0Var);
        if (ParcelFileDescriptorRewinder.c()) {
            iVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new d0(uVar));
        }
        iVar.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, l0.c(dVar));
        iVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, jVarM).b(Bitmap.class, Bitmap.class, y.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new j0()).d(Bitmap.class, cVar).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new t1.a(resources, iVar2)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new t1.a(resources, h0Var)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new t1.a(resources, jVarM)).d(BitmapDrawable.class, new t1.b(dVar, cVar)).e("Animation", InputStream.class, x1.c.class, new x1.j(listG, aVar, bVar)).e("Animation", ByteBuffer.class, x1.c.class, aVar).d(x1.c.class, new x1.d()).b(i1.a.class, i1.a.class, y.a.a()).e("Bitmap", i1.a.class, Bitmap.class, new x1.h(dVar)).a(Uri.class, Drawable.class, lVar).a(Uri.class, Bitmap.class, new f0(lVar, dVar)).p(new u1.a.a()).b(File.class, ByteBuffer.class, new q1.d.b()).b(File.class, InputStream.class, new q1.h.e()).a(File.class, File.class, new w1.a()).b(File.class, ParcelFileDescriptor.class, new q1.h.b()).b(File.class, File.class, y.a.a()).p(new com.bumptech.glide.load.data.k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            iVar3 = iVar;
            iVar3.p(new ParcelFileDescriptorRewinder.a());
        } else {
            iVar3 = iVar;
        }
        q qVarG = q1.g.g(context);
        q qVarC = q1.g.c(context);
        q qVarE = q1.g.e(context);
        Class cls = Integer.TYPE;
        iVar3.b(cls, InputStream.class, qVarG).b(Integer.class, InputStream.class, qVarG).b(cls, AssetFileDescriptor.class, qVarC).b(Integer.class, AssetFileDescriptor.class, qVarC).b(cls, Drawable.class, qVarE).b(Integer.class, Drawable.class, qVarE).b(Uri.class, InputStream.class, v.f(context)).b(Uri.class, AssetFileDescriptor.class, v.e(context));
        q1.u.c cVar2 = new q1.u.c(resources);
        q1.u.a aVar3 = new q1.u.a(resources);
        q1.u.b bVar2 = new q1.u.b(resources);
        iVar3.b(Integer.class, Uri.class, cVar2).b(cls, Uri.class, cVar2).b(Integer.class, AssetFileDescriptor.class, aVar3).b(cls, AssetFileDescriptor.class, aVar3).b(Integer.class, InputStream.class, bVar2).b(cls, InputStream.class, bVar2);
        iVar3.b(String.class, InputStream.class, new q1.e.c()).b(Uri.class, InputStream.class, new q1.e.c()).b(String.class, InputStream.class, new q1.x.c()).b(String.class, ParcelFileDescriptor.class, new q1.x.b()).b(String.class, AssetFileDescriptor.class, new q1.x.a()).b(Uri.class, InputStream.class, new q1.a.c(context.getAssets())).b(Uri.class, AssetFileDescriptor.class, new q1.a.b(context.getAssets())).b(Uri.class, InputStream.class, new r1.b.a(context)).b(Uri.class, InputStream.class, new r1.c.a(context));
        if (i >= 29) {
            iVar3.b(Uri.class, InputStream.class, new r1.d.c(context));
            iVar3.b(Uri.class, ParcelFileDescriptor.class, new r1.d.b(context));
        }
        iVar3.b(Uri.class, InputStream.class, new z.d(contentResolver)).b(Uri.class, ParcelFileDescriptor.class, new z.b(contentResolver)).b(Uri.class, AssetFileDescriptor.class, new z.a(contentResolver)).b(Uri.class, InputStream.class, new a0.a()).b(URL.class, InputStream.class, new r1.g.a()).b(Uri.class, File.class, new q1.m.a(context)).b(q1.i.class, InputStream.class, new r1.a.a()).b(byte[].class, ByteBuffer.class, new q1.b.a()).b(byte[].class, InputStream.class, new q1.b.d()).b(Uri.class, Uri.class, y.a.a()).b(Drawable.class, Drawable.class, y.a.a()).a(Drawable.class, Drawable.class, new v1.m()).q(Bitmap.class, BitmapDrawable.class, new y1.b(resources)).q(Bitmap.class, byte[].class, aVar2).q(Drawable.class, byte[].class, new y1.c(dVar, aVar2, dVar2)).q(x1.c.class, byte[].class, dVar2);
        if (i >= 23) {
            k1.j jVarD = l0.d(dVar);
            iVar3.a(ByteBuffer.class, Bitmap.class, jVarD);
            iVar3.a(ByteBuffer.class, BitmapDrawable.class, new t1.a(resources, jVarD));
        }
    }

    static f2.f.b<i> d(c cVar, List<z1.b> list, z1.a aVar) {
        return new a(cVar, list, aVar);
    }

    static i a(c cVar, List<z1.b> list, z1.a aVar) {
        n1.d dVarG = cVar.g();
        n1.b bVarF = cVar.f();
        Context applicationContext = cVar.j().getApplicationContext();
        f fVarG = cVar.j().g();
        i iVar = new i();
        b(applicationContext, iVar, dVarG, bVarF, fVarG);
        c(applicationContext, cVar, iVar, list, aVar);
        return iVar;
    }

    private static void c(Context context, c cVar, i iVar, List<z1.b> list, z1.a aVar) {
        for (z1.b bVar : list) {
            try {
                bVar.b(context, cVar, iVar);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar.getClass().getName(), e);
            }
        }
        if (aVar != null) {
            aVar.a(context, cVar, iVar);
        }
    }
}
