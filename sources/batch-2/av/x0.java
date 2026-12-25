package av;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.tv.TvContract;
import android.net.Uri;
import android.os.Build;
import antlr.Version;
import com.vod.ui.activity.VodDetailsActivity;
import core.request.result.AssetData;
import core.request.result.AssetList;
import core.request.result.ContentList;
import core.request.result.GetRecommendsResult;
import core.request.result.GetRecommendsResultData;
import core.request.result.GetShelveData;
import core.request.result.GetShelveResult;
import core.request.result.PosterList;
import core.request.result.RecommendList;
import core.request.result.SimpleProgramList;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x0 {
    public static volatile Context d;
    public static volatile String e;
    public static volatile String f;
    public static volatile long g;
    public static final Uri a = Uri.parse("content://android.media.tv/channel");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f286b = Uri.parse("content://android.media.tv/preview_program");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uri f287c = Uri.parse("content://android.media.tv/watch_next_program");
    public static final ExecutorService h = Executors.newSingleThreadExecutor(new c(1));

    public static void a(Context context, ArrayList arrayList) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("x5_tv_cards_cache", 0);
        JSONArray jSONArray = new JSONArray();
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        for (int i = 0; i < size && jSONArray.length() < 20; i++) {
            JSONObject jSONObject = (JSONObject) arrayList.get(i);
            String strOptString = jSONObject.optString("cid", "");
            if (!strOptString.isEmpty() && hashSet.add(strOptString)) {
                jSONArray.put(jSONObject);
            }
        }
        String string = sharedPreferences.getString("featured_json", "");
        if (!string.isEmpty() && jSONArray.length() < 20) {
            try {
                JSONArray jSONArray2 = new JSONArray(string);
                int length = jSONArray2.length();
                for (int i2 = 0; i2 < length && jSONArray.length() < 20; i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("cid", "");
                        if (!strOptString2.isEmpty() && hashSet.add(strOptString2)) {
                            jSONArray.put(jSONObjectOptJSONObject);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        String string2 = jSONArray.toString();
        String hexString = Integer.toHexString(string2.hashCode());
        String string3 = sharedPreferences.getString("featured_hash", "");
        long j = sharedPreferences.getLong("last_channel_sync_ms", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        sharedPreferences.edit().putString("featured_json", string2).putString("featured_hash", hexString).apply();
        if (!hexString.equals(string3) || jCurrentTimeMillis - j >= 45000) {
            t(context, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cc */
    /* JADX WARN: Code duplicated, block: B:102:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:104:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:105:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:106:0x01eb */
    /* JADX WARN: Code duplicated, block: B:107:0x01ed */
    /* JADX WARN: Code duplicated, block: B:110:0x01fc */
    /* JADX WARN: Code duplicated, block: B:114:0x0209 */
    /* JADX WARN: Code duplicated, block: B:118:0x021a */
    /* JADX WARN: Code duplicated, block: B:120:0x0223 */
    /* JADX WARN: Code duplicated, block: B:124:0x023f */
    /* JADX WARN: Code duplicated, block: B:126:0x024a */
    /* JADX WARN: Code duplicated, block: B:131:0x0273 */
    /* JADX WARN: Code duplicated, block: B:135:0x02af */
    /* JADX WARN: Code duplicated, block: B:136:0x02b8 */
    /* JADX WARN: Code duplicated, block: B:143:0x01ad */
    /* JADX WARN: Code duplicated, block: B:15:0x004f */
    /* JADX WARN: Code duplicated, block: B:180:? */
    /* JADX WARN: Code duplicated, block: B:99:0x01c8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [android.content.SharedPreferences$Editor] */
    /* JADX WARN: Type inference failed for: r34v1 */
    /* JADX WARN: Type inference failed for: r34v10 */
    /* JADX WARN: Type inference failed for: r34v11 */
    /* JADX WARN: Type inference failed for: r34v12 */
    /* JADX WARN: Type inference failed for: r34v13 */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v3, types: [int] */
    /* JADX WARN: Type inference failed for: r34v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v5 */
    /* JADX WARN: Type inference failed for: r34v6 */
    /* JADX WARN: Type inference failed for: r34v7 */
    /* JADX WARN: Type inference failed for: r34v8 */
    /* JADX WARN: Type inference failed for: r34v9 */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r36v3, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r36v4 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.content.SharedPreferences] */
    public static void b(Context context, String str, String str2, String str3, boolean z, w0 w0Var, String str4, float f2, int i, int i2, String str5, int i3, String str6, int i4) {
        String str7;
        int i5;
        int i6;
        boolean z2;
        int i7;
        ?? r34;
        ?? r35;
        String str8;
        ContentResolver contentResolver;
        Cursor cursorQuery;
        long j;
        Uri uri;
        ContentValues contentValues;
        int i8;
        int i9;
        int i10;
        ?? r36;
        String str9;
        int i11 = i;
        String strConcat = "wn_".concat(str);
        if (i2 > 0) {
            int i12 = i2 - i11;
            if (i11 / i2 >= 0.92f || (i2 > 120000 && i12 <= 60000)) {
                if (!z || i4 <= 0) {
                    str7 = str5;
                    i5 = i3;
                    strConcat = strConcat;
                    i6 = 0;
                    z2 = true;
                } else {
                    str7 = str6;
                    i5 = i4;
                    i6 = 1;
                    i11 = 0;
                }
            } else {
                if (i11 >= 15000 && (i2 <= 0 || i11 / i2 < 0.03f)) {
                    return;
                }
                str7 = str5;
                i5 = i3;
                i6 = 0;
            }
            z2 = false;
        } else {
            if (i11 >= 15000) {
            }
            str7 = str5;
            i5 = i3;
            i6 = 0;
            z2 = false;
        }
        try {
            r34 = "watch_next_json";
            ?? sharedPreferences = context.getSharedPreferences("x5_tv_cards_cache", 0);
            JSONArray jSONArray = new JSONArray();
            if (z2) {
                i7 = i6;
                i10 = i11;
            } else {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cid", str);
                    jSONObject.put("title", str2);
                    jSONObject.put("type", str3);
                    jSONObject.put("series", z);
                    if (w0Var != null) {
                        try {
                            str9 = w0Var.a;
                        } catch (Throwable unused) {
                            i7 = i6;
                            r35 = i11;
                        }
                    } else {
                        str9 = "";
                    }
                    jSONObject.put("poster", str9);
                    jSONObject.put("posMs", i11);
                    jSONObject.put("durMs", i2);
                    jSONObject.put("epTitle", str7);
                    jSONObject.put("epNum", i5);
                    jSONObject.put("wnType", i6);
                    jSONObject.put("uri", d(str, str3, "watch_next"));
                    i7 = i6;
                    i10 = i11;
                    try {
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Throwable unused2) {
                        r35 = i10;
                    }
                } catch (Throwable unused3) {
                    i7 = i6;
                    i10 = i11;
                }
            }
            try {
                String string = sharedPreferences.getString(r34, "");
                try {
                    if (!string.isEmpty()) {
                        r34 = i10;
                        JSONArray jSONArray2 = new JSONArray(string);
                        int length = jSONArray2.length();
                        r36 = sharedPreferences;
                        int i13 = 0;
                        while (i13 < length) {
                            int i14 = length;
                            if (jSONArray.length() >= 12) {
                                break;
                            }
                            JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i13);
                            if (jSONObjectOptJSONObject != null && !str.equals(jSONObjectOptJSONObject.optString("cid", ""))) {
                                jSONArray.put(jSONObjectOptJSONObject);
                            }
                            i13++;
                            length = i14;
                        }
                    } else {
                        r34 = i10;
                        r36 = sharedPreferences;
                    }
                    r36.edit().putString(r34, jSONArray.toString()).apply();
                    r35 = r34;
                } catch (Throwable unused4) {
                    r35 = r34;
                }
            } catch (Throwable unused5) {
                r34 = i10;
            }
        } catch (Throwable unused6) {
            i7 = i6;
            r34 = i11;
        }
        if (Build.VERSION.SDK_INT < 26 || context == null) {
            return;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || packageManager.resolveContentProvider("android.media.tv", 0) == null) {
                return;
            }
            ContentResolver contentResolver2 = context.getContentResolver();
            try {
                str8 = "internal_provider_id";
                try {
                    cursorQuery = contentResolver2.query(f287c, new String[]{"_id", str8}, null, null, null);
                    contentResolver = contentResolver2;
                    if (cursorQuery != null) {
                        while (true) {
                            try {
                                if (cursorQuery.moveToNext()) {
                                    strConcat = strConcat;
                                    try {
                                        if (strConcat.equals(cursorQuery.getString(1))) {
                                            j = cursorQuery.getLong(0);
                                            try {
                                                cursorQuery.close();
                                            } catch (Throwable unused7) {
                                            }
                                        } else {
                                            strConcat = strConcat;
                                        }
                                    } catch (Throwable unused8) {
                                        if (cursorQuery != null) {
                                            try {
                                                cursorQuery.close();
                                            } catch (Throwable unused9) {
                                            }
                                        }
                                        j = -1;
                                    }
                                }
                            } catch (Throwable unused10) {
                                strConcat = strConcat;
                            }
                            uri = f287c;
                            if (z2) {
                                if (j > 0) {
                                    contentResolver.delete(ContentUris.withAppendedId(uri, j), null, null);
                                    return;
                                }
                                return;
                            }
                            contentValues = new ContentValues();
                            i8 = i5;
                            contentValues.put("watch_next_type", Integer.valueOf(i7));
                            if (!z) {
                                i9 = 0;
                            } else if (i8 > 0) {
                                i9 = 3;
                            } else {
                                i9 = 1;
                            }
                            contentValues.put("type", Integer.valueOf(i9));
                            contentValues.put("title", str2);
                            if (z && !str7.isEmpty()) {
                                contentValues.put("episode_title", str7);
                            }
                            if (z && i8 > 0) {
                                contentValues.put("episode_display_number", String.valueOf(i8));
                            }
                            if (!str4.isEmpty()) {
                                contentValues.put("short_description", str4);
                            }
                            if (w0Var != null && !w0Var.a.isEmpty()) {
                                contentValues.put("poster_art_uri", w0Var.a);
                                contentValues.put("poster_art_aspect_ratio", Integer.valueOf(w0Var.f284b));
                            }
                            if (i2 > 0) {
                                contentValues.put("duration_millis", Integer.valueOf(i2));
                            }
                            if (i7 == 0 && r35 > 0) {
                                contentValues.put("last_playback_position_millis", Integer.valueOf((int) r35));
                            }
                            contentValues.put("last_engagement_time_utc_millis", Long.valueOf(System.currentTimeMillis()));
                            contentValues.put("intent_uri", d(str, str3, "watch_next"));
                            contentValues.put(str8, strConcat);
                            if (f2 > 0.0f) {
                                double d3 = f2;
                                Double.isNaN(d3);
                                double dMax = Math.max(0.5d, Math.min(5.0d, d3 / 2.0d));
                                contentValues.put("review_rating_style", (Integer) 0);
                                contentValues.put("review_rating", String.format(Locale.US, "%.1f", Double.valueOf(dMax)));
                            }
                            if (j > 0) {
                                contentResolver.update(ContentUris.withAppendedId(uri, j), contentValues, null, null);
                            } else {
                                contentResolver.insert(uri, contentValues);
                            }
                        }
                    }
                    strConcat = strConcat;
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused11) {
                        }
                    }
                } catch (Throwable unused12) {
                    contentResolver = contentResolver2;
                    cursorQuery = null;
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused13) {
                        }
                    }
                    j = -1;
                    uri = f287c;
                    if (z2) {
                        if (j > 0) {
                            contentResolver.delete(ContentUris.withAppendedId(uri, j), null, null);
                            return;
                        }
                        return;
                    }
                    contentValues = new ContentValues();
                    i8 = i5;
                    contentValues.put("watch_next_type", Integer.valueOf(i7));
                    if (!z) {
                        i9 = 0;
                    } else if (i8 > 0) {
                        i9 = 3;
                    } else {
                        i9 = 1;
                    }
                    contentValues.put("type", Integer.valueOf(i9));
                    contentValues.put("title", str2);
                    if (z) {
                        contentValues.put("episode_title", str7);
                    }
                    if (z) {
                        contentValues.put("episode_display_number", String.valueOf(i8));
                    }
                    if (!str4.isEmpty()) {
                        contentValues.put("short_description", str4);
                    }
                    if (w0Var != null) {
                        contentValues.put("poster_art_uri", w0Var.a);
                        contentValues.put("poster_art_aspect_ratio", Integer.valueOf(w0Var.f284b));
                    }
                    if (i2 > 0) {
                        contentValues.put("duration_millis", Integer.valueOf(i2));
                    }
                    if (i7 == 0) {
                        contentValues.put("last_playback_position_millis", Integer.valueOf((int) r35));
                    }
                    contentValues.put("last_engagement_time_utc_millis", Long.valueOf(System.currentTimeMillis()));
                    contentValues.put("intent_uri", d(str, str3, "watch_next"));
                    contentValues.put(str8, strConcat);
                    if (f2 > 0.0f) {
                        double d4 = f2;
                        Double.isNaN(d4);
                        double dMax2 = Math.max(0.5d, Math.min(5.0d, d4 / 2.0d));
                        contentValues.put("review_rating_style", (Integer) 0);
                        contentValues.put("review_rating", String.format(Locale.US, "%.1f", Double.valueOf(dMax2)));
                    }
                    if (j > 0) {
                        contentResolver.update(ContentUris.withAppendedId(uri, j), contentValues, null, null);
                    } else {
                        contentResolver.insert(uri, contentValues);
                    }
                }
            } catch (Throwable unused14) {
                str8 = "internal_provider_id";
            }
            j = -1;
            uri = f287c;
            if (z2) {
                if (j > 0) {
                    contentResolver.delete(ContentUris.withAppendedId(uri, j), null, null);
                    return;
                }
                return;
            }
            contentValues = new ContentValues();
            i8 = i5;
            contentValues.put("watch_next_type", Integer.valueOf(i7));
            if (!z) {
                i9 = 0;
            } else if (i8 > 0) {
                i9 = 3;
            } else {
                i9 = 1;
            }
            contentValues.put("type", Integer.valueOf(i9));
            contentValues.put("title", str2);
            if (z) {
                contentValues.put("episode_title", str7);
            }
            if (z) {
                contentValues.put("episode_display_number", String.valueOf(i8));
            }
            if (!str4.isEmpty()) {
                contentValues.put("short_description", str4);
            }
            if (w0Var != null) {
                contentValues.put("poster_art_uri", w0Var.a);
                contentValues.put("poster_art_aspect_ratio", Integer.valueOf(w0Var.f284b));
            }
            if (i2 > 0) {
                contentValues.put("duration_millis", Integer.valueOf(i2));
            }
            if (i7 == 0) {
                contentValues.put("last_playback_position_millis", Integer.valueOf((int) r35));
            }
            contentValues.put("last_engagement_time_utc_millis", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("intent_uri", d(str, str3, "watch_next"));
            contentValues.put(str8, strConcat);
            if (f2 > 0.0f) {
                double d5 = f2;
                Double.isNaN(d5);
                double dMax3 = Math.max(0.5d, Math.min(5.0d, d5 / 2.0d));
                contentValues.put("review_rating_style", (Integer) 0);
                contentValues.put("review_rating", String.format(Locale.US, "%.1f", Double.valueOf(dMax3)));
            }
            if (j > 0) {
                contentResolver.update(ContentUris.withAppendedId(uri, j), contentValues, null, null);
            } else {
                contentResolver.insert(uri, contentValues);
            }
        } catch (Throwable unused15) {
        }
    }

    public static JSONObject c(AssetList assetList) {
        w0 w0VarR;
        if (assetList == null) {
            return null;
        }
        String strS = s(assetList.getContentId());
        String strS2 = s(assetList.getName());
        if (strS.isEmpty() || strS2.isEmpty() || (w0VarR = r(assetList.getPosterList(), assetList.getMIconPosterUrl(), false)) == null) {
            return null;
        }
        String str = w0VarR.a;
        if (str.isEmpty()) {
            return null;
        }
        String strS3 = s(assetList.getType());
        if (strS3.isEmpty()) {
            strS3 = s(assetList.getContentType());
        }
        if (strS3.isEmpty()) {
            strS3 = "1";
        }
        boolean zK = k(assetList.getContentType(), assetList.getProgramType(), strS3, assetList.getVolumnCount());
        String strJ = j(assetList.getViewpoint(), assetList.getDescription(), assetList.getTags());
        int iQ = q(assetList.getDuration());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", strS);
            jSONObject.put("title", strS2);
            jSONObject.put("type", strS3);
            jSONObject.put("series", zK);
            jSONObject.put("poster", str);
            jSONObject.put("aspect", w0VarR.f284b);
            jSONObject.put("desc", strJ);
            jSONObject.put("score", assetList.getScore());
            jSONObject.put("durMs", iQ);
            jSONObject.put("uri", d(strS, strS3, "channel"));
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String d(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder("xuper://vod?cid=");
        sb.append(Uri.encode(str));
        sb.append("&type=");
        if (str2 == null || str2.isEmpty()) {
            str2 = "1";
        }
        sb.append(Uri.encode(str2));
        sb.append("&src=");
        sb.append(Uri.encode(str3));
        return sb.toString();
    }

    public static void e(Activity activity, Intent intent) {
        if (activity != null) {
            d = activity.getApplicationContext();
        }
        if (activity == null || intent == null) {
            return;
        }
        try {
            Uri data = intent.getData();
            if (data == null) {
                return;
            }
            String scheme = data.getScheme();
            String host = data.getHost();
            if ("xuper".equalsIgnoreCase(scheme) && "vod".equalsIgnoreCase(host)) {
                if ("home".equalsIgnoreCase(data.getQueryParameter("open"))) {
                    f(activity);
                    return;
                }
                String strS = s(data.getQueryParameter("cid"));
                if (strS.isEmpty()) {
                    return;
                }
                String strS2 = s(data.getQueryParameter("type"));
                if (strS2.isEmpty()) {
                    strS2 = "1";
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                e = strS;
                f = strS2;
                g = jCurrentTimeMillis;
                activity.getApplicationContext().getSharedPreferences("x5_tv_cards_cache", 0).edit().putString("pending_dl_cid", strS).putString("pending_dl_type", strS2).putLong("pending_dl_ts", jCurrentTimeMillis).apply();
            }
        } catch (Throwable unused) {
        }
    }

    public static void f(Activity activity) {
        e = null;
        f = null;
        g = 0L;
        try {
            activity.getApplicationContext().getSharedPreferences("x5_tv_cards_cache", 0).edit().remove("pending_dl_cid").remove("pending_dl_type").remove("pending_dl_ts").apply();
        } catch (Throwable unused) {
        }
    }

    public static void g(Activity activity) {
        if (activity != null) {
            d = activity.getApplicationContext();
        }
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            String str = e;
            String str2 = f;
            long j = g;
            if (str == null || str.isEmpty()) {
                SharedPreferences sharedPreferences = activity.getApplicationContext().getSharedPreferences("x5_tv_cards_cache", 0);
                String string = sharedPreferences.getString("pending_dl_cid", "");
                String string2 = sharedPreferences.getString("pending_dl_type", "1");
                long j2 = sharedPreferences.getLong("pending_dl_ts", 0L);
                str = string;
                str2 = string2;
                j = j2;
            }
            if (str != null && !str.isEmpty()) {
                f(activity);
                if (j <= 0 || System.currentTimeMillis() - j <= 120000) {
                    if (str2 == null || str2.isEmpty()) {
                        str2 = "1";
                    }
                    Intent intent = new Intent(activity, (Class<?>) VodDetailsActivity.class);
                    intent.putExtra("extra_play_type", "1");
                    intent.putExtra("extra_type", str2);
                    intent.putExtra("extra_content_id", str);
                    intent.putExtra("extra_restrict", false);
                    intent.putExtra("extra_play_entrance", "tv_card");
                    activity.startActivity(intent);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static JSONObject h(ContentList contentList) {
        if (contentList != null) {
            String strS = s(contentList.getType());
            if ("0".equals(strS) || "1".equals(strS)) {
                String strS2 = s(contentList.getContentId());
                String strS3 = s(contentList.getName());
                if (!strS2.isEmpty() && !strS3.isEmpty()) {
                    w0 w0VarR = r(contentList.getPosterList(), null, false);
                    if (w0VarR == null) {
                        w0VarR = r(contentList.getColumnPosterList(), null, false);
                    }
                    if (w0VarR != null) {
                        String str = w0VarR.a;
                        if (!str.isEmpty()) {
                            boolean zK = k(strS, contentList.getProgramType(), strS, 0);
                            String strJ = j(contentList.getViewPoint(), contentList.getDescription(), contentList.getTags());
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("cid", strS2);
                                jSONObject.put("title", strS3);
                                jSONObject.put("type", strS);
                                jSONObject.put("series", zK);
                                jSONObject.put("poster", str);
                                jSONObject.put("aspect", w0VarR.f284b);
                                jSONObject.put("desc", strJ);
                                jSONObject.put("score", 0.0d);
                                jSONObject.put("durMs", 0);
                                jSONObject.put("uri", d(strS2, strS, "channel"));
                                return jSONObject;
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0048 */
    public static long i(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return -1L;
        }
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(a, new String[]{"_id", "internal_provider_id", "display_name"}, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    long j = cursorQuery.getLong(0);
                    if ("xuper_featured_channel".equals(cursorQuery.getString(1))) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused) {
                        }
                        return j;
                    }
                }
            }
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable unused4) {
                }
            }
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", "TYPE_PREVIEW");
            contentValues.put("display_name", "Xuper TV · Destacados");
            contentValues.put("description", "Películas y series destacadas en Xuper TV");
            contentValues.put("app_link_intent_uri", "xuper://vod?open=home");
            contentValues.put("internal_provider_id", "xuper_featured_channel");
            Uri uriInsert = contentResolver.insert(a, contentValues);
            if (uriInsert == null) {
                return -1L;
            }
            long id = ContentUris.parseId(uriInsert);
            if (id > 0) {
                u(context, id);
                try {
                    TvContract.requestChannelBrowsable(context, id);
                } catch (Throwable unused5) {
                }
            }
            return id;
        } catch (Throwable unused6) {
            return -1L;
        }
    }

    public static String j(String str, String str2, String str3) {
        String strS = s(str);
        if (!strS.isEmpty()) {
            return strS;
        }
        String strS2 = s(str2);
        return !strS2.isEmpty() ? strS2 : s(str3);
    }

    public static boolean k(String str, String str2, String str3, int i) {
        if (i > 1) {
            return true;
        }
        String lowerCase = s(str2).toLowerCase(Locale.ROOT);
        return lowerCase.contains("series") || lowerCase.contains("tv") || lowerCase.contains("anime") || lowerCase.contains("episode") || Version.version.equals(s(str)) || Version.version.equals(s(str3));
    }

    public static void l(Context context, RecommendList recommendList) {
        if (recommendList == null) {
            return;
        }
        Context applicationContext = context != null ? context.getApplicationContext() : d;
        if (applicationContext == null) {
            return;
        }
        d = applicationContext;
        ArrayList arrayList = new ArrayList();
        try {
            List contentList = recommendList.getContentList();
            if (contentList != null && !contentList.isEmpty()) {
                int size = contentList.size();
                for (int i = 0; i < size && arrayList.size() < 20; i++) {
                    JSONObject jSONObjectH = h((ContentList) contentList.get(i));
                    if (jSONObjectH != null) {
                        arrayList.add(jSONObjectH);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                h.execute(new u0(applicationContext, arrayList, 1));
            }
        } catch (Throwable unused) {
        }
    }

    public static void m(GetRecommendsResult getRecommendsResult) {
        Context context;
        List recommendList;
        List contentList;
        if (getRecommendsResult == null || (context = d) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            GetRecommendsResultData data = getRecommendsResult.getData();
            if (data != null && (recommendList = data.getRecommendList()) != null && !recommendList.isEmpty()) {
                int size = recommendList.size();
                for (int i = 0; i < size && arrayList.size() < 20; i++) {
                    RecommendList recommendList2 = (RecommendList) recommendList.get(i);
                    if (recommendList2 != null && (contentList = recommendList2.getContentList()) != null && !contentList.isEmpty()) {
                        int size2 = contentList.size();
                        for (int i2 = 0; i2 < size2 && arrayList.size() < 20; i2++) {
                            JSONObject jSONObjectH = h((ContentList) contentList.get(i2));
                            if (jSONObjectH != null) {
                                arrayList.add(jSONObjectH);
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                h.execute(new u0(context, arrayList, 0));
            }
        } catch (Throwable unused) {
        }
    }

    public static void n(GetShelveResult getShelveResult) {
        List assetList;
        if (getShelveResult == null) {
            return;
        }
        try {
            GetShelveData data = getShelveResult.getData();
            if (data == null || (assetList = data.getAssetList()) == null || assetList.isEmpty()) {
                return;
            }
            p(d, assetList);
        } catch (Throwable unused) {
        }
    }

    public static void o(Context context, AssetData assetData, SimpleProgramList simpleProgramList, int i, int i2) {
        int iQ;
        String str;
        int seriesNumber;
        List simpleProgramList2;
        int i3;
        if (context == null || assetData == null) {
            return;
        }
        String strS = s(assetData.getContentId());
        String strS2 = s(assetData.getName());
        if (strS.isEmpty() || strS2.isEmpty()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strS3 = s(assetData.getContentType());
        if (strS3.isEmpty()) {
            strS3 = s(assetData.getProgramType());
            if (strS3.isEmpty()) {
                strS3 = assetData.getVolumnCount() > 1 ? Version.version : "1";
            }
        }
        boolean zK = k(assetData.getContentType(), assetData.getProgramType(), strS3, assetData.getVolumnCount());
        w0 w0VarR = r(assetData.getPosterList(), null, true);
        String strJ = j(assetData.getViewPoint(), assetData.getDescription(), assetData.getTags());
        float score = assetData.getScore();
        int i4 = 0;
        int iMax = Math.max(0, i);
        if (i2 > 0) {
            iQ = i2;
        } else {
            iQ = q(simpleProgramList != null ? simpleProgramList.getDuration() : assetData.getDuration());
        }
        String strS4 = "";
        String strS5 = simpleProgramList != null ? s(simpleProgramList.getName()) : "";
        int seriesNumber2 = simpleProgramList != null ? simpleProgramList.getSeriesNumber() : 0;
        if (!zK || simpleProgramList == null || (simpleProgramList2 = assetData.getSimpleProgramList()) == null || simpleProgramList2.isEmpty()) {
            str = strS3;
            seriesNumber = 0;
        } else {
            int size = simpleProgramList2.size();
            while (true) {
                if (i4 < size) {
                    SimpleProgramList simpleProgramList3 = (SimpleProgramList) simpleProgramList2.get(i4);
                    str = strS3;
                    if (simpleProgramList3 == null || simpleProgramList3.getSeriesNumber() != seriesNumber2 || (i3 = i4 + 1) >= size) {
                        i4++;
                        strS3 = str;
                    } else {
                        SimpleProgramList simpleProgramList4 = (SimpleProgramList) simpleProgramList2.get(i3);
                        if (simpleProgramList4 != null) {
                            strS4 = s(simpleProgramList4.getName());
                            seriesNumber = simpleProgramList4.getSeriesNumber();
                        } else {
                            seriesNumber = 0;
                        }
                    }
                } else {
                    str = strS3;
                    seriesNumber = 0;
                }
            }
        }
        h.execute(new v0(applicationContext, strS, strS2, str, zK, w0VarR, strJ, score, iMax, iQ, strS5, seriesNumber2, strS4, seriesNumber));
    }

    public static void p(Context context, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            r0.e(list);
        } catch (Throwable unused) {
        }
        Context applicationContext = context != null ? context.getApplicationContext() : d;
        if (applicationContext == null) {
            return;
        }
        d = applicationContext;
        ArrayList arrayList = new ArrayList();
        try {
            int size = list.size();
            for (int i = 0; i < size && arrayList.size() < 20; i++) {
                JSONObject jSONObjectC = c((AssetList) list.get(i));
                if (jSONObjectC != null) {
                    arrayList.add(jSONObjectC);
                }
            }
        } catch (Throwable unused2) {
        }
        if (arrayList.isEmpty()) {
            return;
        }
        h.execute(new u0(applicationContext, arrayList, 2));
    }

    public static int q(String str) {
        long j;
        if (str == null) {
            return 0;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return 0;
        }
        try {
            String strReplaceAll = strTrim.replaceAll("[^0-9]", "");
            if (strReplaceAll.isEmpty()) {
                return 0;
            }
            long j2 = Long.parseLong(strReplaceAll);
            if (j2 <= 0) {
                return 0;
            }
            if (j2 <= 600) {
                j = 60000;
            } else {
                if (j2 > 86400) {
                    return (int) Math.min(j2, 2147483647L);
                }
                j = 1000;
            }
            return (int) (j2 * j);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static w0 r(List list, String str, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (list != null) {
            int size = list.size();
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            for (int i = 0; i < size; i++) {
                PosterList posterList = (PosterList) list.get(i);
                if (posterList != null) {
                    String strS = s(posterList.getFileUrl());
                    if (strS.startsWith("http://") || strS.startsWith("https://")) {
                        if (str6 == null) {
                            str6 = strS;
                        }
                        String lowerCase = s(posterList.getFileType()).toLowerCase(Locale.ROOT);
                        if ("icon".equals(lowerCase) && str2 == null) {
                            str2 = strS;
                        } else if ("poster".equals(lowerCase) && str3 == null) {
                            str3 = strS;
                        } else if ("banner".equals(lowerCase) && str4 == null) {
                            str4 = strS;
                        } else if ("background".equals(lowerCase) && str5 == null) {
                            str5 = strS;
                        }
                    }
                }
            }
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        if (str2 == null && str != null) {
            String strTrim = str.trim();
            if (strTrim.startsWith("http://") || strTrim.startsWith("https://")) {
                str2 = strTrim;
            }
        }
        if (z) {
            if (str4 != null) {
                return new w0(str4, 0);
            }
            if (str5 != null) {
                return new w0(str5, 0);
            }
            if (str2 != null) {
                return new w0(str2, 2);
            }
            if (str3 != null) {
                return new w0(str3, 2);
            }
            if (str6 != null) {
                return new w0(str6, 2);
            }
        } else {
            if (str2 != null) {
                return new w0(str2, 2);
            }
            if (str3 != null) {
                return new w0(str3, 2);
            }
            if (str4 != null) {
                return new w0(str4, 0);
            }
            if (str5 != null) {
                return new w0(str5, 0);
            }
            if (str6 != null) {
                return new w0(str6, 2);
            }
        }
        return null;
    }

    public static String s(String str) {
        return str == null ? "" : str.trim();
    }

    public static void t(Context context, boolean z) {
        Object th;
        SharedPreferences sharedPreferences;
        String str;
        String str2;
        int i;
        JSONArray jSONArray;
        long j;
        Uri uri = f286b;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("x5_tv_cards_cache", 0);
        String string = sharedPreferences2.getString("featured_json", "");
        String str3 = "last_sync_status";
        if (string.isEmpty()) {
            sharedPreferences2.edit().putString("last_sync_status", "no_items_yet").apply();
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && packageManager.resolveContentProvider("android.media.tv", 0) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!z && jCurrentTimeMillis - sharedPreferences2.getLong("last_channel_sync_ms", 0L) < 45000) {
                        return;
                    }
                    try {
                        JSONArray jSONArray2 = new JSONArray(string);
                        if (jSONArray2.length() == 0) {
                            return;
                        }
                        long jI = i(context);
                        if (jI <= 0) {
                            sharedPreferences2.edit().putString("last_sync_status", "channel_create_failed").apply();
                            return;
                        }
                        ContentResolver contentResolver = context.getContentResolver();
                        try {
                            contentResolver.delete(uri, "channel_id=?", new String[]{String.valueOf(jI)});
                        } catch (Throwable unused) {
                        }
                        int iMin = Math.min(jSONArray2.length(), 20);
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < iMin) {
                            try {
                                try {
                                    JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject == null) {
                                        sharedPreferences = sharedPreferences2;
                                        i = iMin;
                                        str2 = str3;
                                        jSONArray = jSONArray2;
                                        j = jI;
                                    } else {
                                        String strOptString = jSONObjectOptJSONObject.optString("cid", "");
                                        sharedPreferences = sharedPreferences2;
                                        try {
                                            String strOptString2 = jSONObjectOptJSONObject.optString("title", "");
                                            i = iMin;
                                            String strOptString3 = jSONObjectOptJSONObject.optString("poster", "");
                                            if (strOptString.isEmpty() || strOptString2.isEmpty() || strOptString3.isEmpty()) {
                                                str2 = str3;
                                                jSONArray = jSONArray2;
                                                j = jI;
                                            } else {
                                                jSONArray = jSONArray2;
                                                ContentValues contentValues = new ContentValues();
                                                str2 = str3;
                                                j = jI;
                                                contentValues.put("channel_id", Long.valueOf(j));
                                                contentValues.put("type", Integer.valueOf(jSONObjectOptJSONObject.optBoolean("series", false) ? 1 : 0));
                                                contentValues.put("title", strOptString2);
                                                String strOptString4 = jSONObjectOptJSONObject.optString("desc", "");
                                                if (!strOptString4.isEmpty()) {
                                                    contentValues.put("short_description", strOptString4);
                                                }
                                                contentValues.put("poster_art_uri", strOptString3);
                                                contentValues.put("poster_art_aspect_ratio", Integer.valueOf(jSONObjectOptJSONObject.optInt("aspect", 2)));
                                                contentValues.put("intent_uri", d(strOptString, jSONObjectOptJSONObject.optString("type", "1"), "channel"));
                                                contentValues.put("internal_provider_id", strOptString);
                                                contentValues.put("weight", Integer.valueOf(1000 - i2));
                                                contentValues.put("browsable", (Integer) 1);
                                                double dOptDouble = jSONObjectOptJSONObject.optDouble("score", 0.0d);
                                                if (dOptDouble > 0.0d) {
                                                    double dMax = Math.max(0.5d, Math.min(5.0d, dOptDouble / 2.0d));
                                                    contentValues.put("review_rating_style", (Integer) 0);
                                                    contentValues.put("review_rating", String.format(Locale.US, "%.1f", Double.valueOf(dMax)));
                                                }
                                                int iOptInt = jSONObjectOptJSONObject.optInt("durMs", 0);
                                                if (iOptInt > 0) {
                                                    contentValues.put("duration_millis", Integer.valueOf(iOptInt));
                                                }
                                                if (contentResolver.insert(uri, contentValues) != null) {
                                                    i3++;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str2 = str3;
                                            str = str2;
                                            sharedPreferences.edit().putString(str, "err:".concat(th.getClass().getSimpleName())).apply();
                                            return;
                                        }
                                    }
                                    i2++;
                                    iMin = i;
                                    jSONArray2 = jSONArray;
                                    contentResolver = contentResolver;
                                    sharedPreferences2 = sharedPreferences;
                                    str3 = str2;
                                    jI = j;
                                } catch (Throwable th3) {
                                    th = th3;
                                    sharedPreferences = sharedPreferences2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        sharedPreferences = sharedPreferences2;
                        str2 = str3;
                        str = str2;
                        try {
                            sharedPreferences.edit().putLong("last_channel_sync_ms", System.currentTimeMillis()).putString(str, "published:" + i3 + ":ch=" + jI).apply();
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                            sharedPreferences.edit().putString(str, "err:".concat(th.getClass().getSimpleName())).apply();
                            return;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        sharedPreferences = sharedPreferences2;
                        str = "last_sync_status";
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        sharedPreferences2.edit().putString("last_sync_status", "cached_no_tv_provider").apply();
    }

    public static void u(Context context, long j) {
        Bitmap bitmapCreateScaledBitmap;
        OutputStream outputStreamOpenOutputStream = null;
        try {
            try {
                Drawable applicationIcon = context.getPackageManager().getApplicationIcon(context.getPackageName());
                if (applicationIcon == null) {
                    return;
                }
                if (!(applicationIcon instanceof BitmapDrawable) || ((BitmapDrawable) applicationIcon).getBitmap() == null) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(80, 80, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    applicationIcon.setBounds(0, 0, 80, 80);
                    applicationIcon.draw(canvas);
                    bitmapCreateScaledBitmap = bitmapCreateBitmap;
                } else {
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(((BitmapDrawable) applicationIcon).getBitmap(), 80, 80, true);
                }
                outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(TvContract.buildChannelLogoUri(j));
                if (outputStreamOpenOutputStream != null) {
                    bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
                    outputStreamOpenOutputStream.flush();
                }
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
            } catch (Throwable unused) {
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
