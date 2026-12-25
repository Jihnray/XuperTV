package av;

import core.request.result.AssetList;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o0 {
    public final AssetList a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f261c;
    public final String d;
    public final String e;
    public final String f;
    public final float g;

    public o0(AssetList assetList) {
        this.a = assetList;
        String strG = r0.g(assetList.getName());
        this.f260b = strG;
        this.f261c = r0.m(strG);
        this.d = r0.g(assetList.getAlias());
        StringBuilder sb = new StringBuilder();
        String actorDisplay = assetList.getActorDisplay();
        if (actorDisplay != null && !actorDisplay.isEmpty()) {
            sb.append(actorDisplay);
            sb.append(' ');
        }
        String director = assetList.getDirector();
        if (director != null && !director.isEmpty()) {
            sb.append(director);
        }
        this.e = r0.g(sb.toString());
        this.f = r0.g(assetList.getTags());
        this.g = assetList.getScore();
    }
}
