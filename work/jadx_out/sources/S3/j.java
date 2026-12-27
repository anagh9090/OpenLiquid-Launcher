package S3;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k0.AbstractC1854a;
import org.json.JSONArray;
import org.json.JSONObject;
import w3.k0;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f3109v = Pattern.compile("id=\"entry-([a-zA-Z0-9_-]{20,})\".*?<div class=\"flip-entry-title\">([^<]+)</div>", 32);

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f3110w = {2, 4, 5, 6, 7, 11, 179, 224, 449, 3708};

    /* renamed from: x, reason: collision with root package name */
    public static final String[] f3111x = {"art", "artwork", "paint", "painted", "painting", "paintings", "painter", "watercolor", "watercolour", "oil", "acrylic", "pastel", "charcoal", "ink", "canvas", "fresco", "mural", "mosaic", "tapestry", "lithograph", "engraving", "drawing", "drawings", "sketch", "illustration", "cartoon", "anime", "comic", "vector", "clipart", "render", "cgi", "abstract", "collage", "statue", "sculpture", "monument", "museum", "gallery", "poster", "map", "chart", "diagram", "screenshot", "graffiti", "sign", "signboard", "logo", "flag", "text", "book", "postcard", "person", "people", "human", "man", "men", "woman", "women", "girl", "boy", "child", "children", "kid", "kids", "baby", "infant", "family", "portrait", "selfie", "face", "hand", "hands", "foot", "feet", "couple", "wedding", "bride", "groom", "mother", "father", "friend", "friends", "group", "crowd", "tourist", "hiker", "walker", "runner", "cyclist", "skier", "surfer", "swimmer", "worker", "singer", "actor", "dancer", "model", "santa", "parade", "party", "concert", "grave", "cemetery", "graveyard", "memorial", "animal", "animals", "dog", "dogs", "puppy", "cat", "cats", "kitten", "pet", "bird", "birds", "eagle", "owl", "duck", "swan", "goose", "pigeon", "seagull", "heron", "flamingo", "parrot", "robin", "sparrow", "crow", "hawk", "penguin", "horse", "horses", "pony", "cow", "cows", "cattle", "bull", "sheep", "lamb", "goat", "pig", "deer", "elk", "moose", "reindeer", "fox", "wolf", "bear", "lion", "tiger", "elephant", "giraffe", "zebra", "monkey", "rabbit", "hare", "squirrel", "mouse", "hedgehog", "otter", "seal", "whale", "dolphin", "shark", "fish", "turtle", "frog", "snake", "lizard", "insect", "insects", "bee", "bees", "wasp", "butterfly", "butterflies", "moth", "dragonfly", "beetle", "spider", "ant", "ladybug", "snail", "worm", "wildlife", "fauna", "zoo", "flock", "herd", "indoor", "interior", "living room", "bedroom", "kitchen", "office", "classroom", "church", "cathedral", "shop", "store", "market", "restaurant", "cafe", "car", "cars", "truck", "bus", "train", "airplane", "aircraft", "boat", "ship"};

    /* renamed from: a, reason: collision with root package name */
    public final k0 f3112a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f3113b = new Random();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3114c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f3115d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f3116f;
    public final HashMap g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f3117h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f3118i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f3119j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3120k;

    /* renamed from: l, reason: collision with root package name */
    public String f3121l;

    /* renamed from: m, reason: collision with root package name */
    public String f3122m;

    /* renamed from: n, reason: collision with root package name */
    public int f3123n;

    /* renamed from: o, reason: collision with root package name */
    public int f3124o;

    /* renamed from: p, reason: collision with root package name */
    public int f3125p;

    /* renamed from: q, reason: collision with root package name */
    public int f3126q;

    /* renamed from: r, reason: collision with root package name */
    public int f3127r;

    /* renamed from: s, reason: collision with root package name */
    public int f3128s;

    /* renamed from: t, reason: collision with root package name */
    public int f3129t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f3130u;

    public j(WallpaperActivity wallpaperActivity) {
        ArrayList arrayList = new ArrayList();
        this.f3114c = arrayList;
        this.f3115d = false;
        this.e = new ArrayList();
        this.f3116f = new LinkedHashSet();
        this.g = new HashMap();
        this.f3117h = new HashMap();
        this.f3118i = new HashMap();
        this.f3119j = new HashMap();
        this.f3121l = "all";
        this.f3122m = "";
        this.f3123n = 0;
        this.f3124o = 0;
        this.f3125p = 4;
        this.f3126q = 1;
        this.f3127r = Integer.MAX_VALUE;
        this.f3128s = 1;
        this.f3129t = Integer.MAX_VALUE;
        this.f3130u = false;
        k0 k0Var = new k0(wallpaperActivity.getApplicationContext());
        this.f3112a = k0Var;
        this.f3120k = i(wallpaperActivity);
        String f6 = k0Var.f("wallpaper_theme_drive_cache_v1");
        if (f6 != null && !f6.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(f6);
                ArrayList arrayList2 = new ArrayList(jSONArray.length());
                for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i6);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("id", "");
                        String optString2 = optJSONObject.optString("name", "");
                        if (!optString.isEmpty() && !optString2.isEmpty()) {
                            arrayList2.add(c(optString, optString2));
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    B(arrayList2);
                    arrayList.clear();
                    arrayList.addAll(arrayList2);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        g("all");
    }

    public static void B(ArrayList arrayList) {
        String str;
        Calendar calendar = Calendar.getInstance();
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        String z5 = z(calendar);
        if (i6 != 11 && (i6 != 10 || i7 < 15)) {
            if (i6 != 0 && (i6 != 1 || i7 > 20)) {
                str = z5;
            } else {
                str = "lunar_new_year";
            }
        } else {
            str = "christmas";
        }
        Collections.sort(arrayList, new d(str, z5));
    }

    public static void a(ArrayList arrayList, LinkedHashSet linkedHashSet, String str, int i6) {
        if (linkedHashSet.add(str)) {
            arrayList.add(new g(str, i6));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x018b, code lost:
    
        if (r6.equals("nature") != false) goto L93;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029e A[LOOP:0: B:122:0x0298->B:124:0x029e, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f c(String str, String str2) {
        String str3;
        Iterator it;
        P3.h c6 = P3.i.c(str2);
        Locale locale = Locale.US;
        String lowerCase = str2.toLowerCase(locale);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("featured");
        String str4 = "christmas";
        String str5 = "forest";
        if (!lowerCase.contains("christmas") && !lowerCase.contains("xmas") && !lowerCase.contains("noel") && !lowerCase.contains("santa") && !lowerCase.contains("sleigh") && !lowerCase.contains("bauble") && !lowerCase.contains("ornament") && !lowerCase.contains("hearth") && !lowerCase.contains("cocoa") && !lowerCase.contains("gifts") && !lowerCase.contains("presents") && !lowerCase.contains("spices")) {
            str4 = "nature";
        } else {
            linkedHashSet.add("christmas");
            linkedHashSet.add("winter");
            if (lowerCase.contains("pine") || lowerCase.contains("trail") || lowerCase.contains("forest")) {
                linkedHashSet.add("forest");
                linkedHashSet.add("nature");
            }
        }
        if (lowerCase.contains("tet") || lowerCase.contains("lunar")) {
            str4 = "lunar_new_year";
            linkedHashSet.add("lunar_new_year");
            linkedHashSet.add("spring");
        }
        if (lowerCase.contains("valentine") || lowerCase.contains("rose") || lowerCase.contains("sakura") || lowerCase.contains("lotus") || lowerCase.contains("blossom") || lowerCase.contains("flower") || lowerCase.contains("tulip")) {
            linkedHashSet.add("flowers");
            if (str4.equals("nature")) {
                str4 = "flowers";
            }
        }
        if (lowerCase.contains("alpine") || lowerCase.contains("peak") || lowerCase.contains("mountain")) {
            linkedHashSet.add("mountains");
            linkedHashSet.add("nature");
            if (str4.equals("nature")) {
                str4 = "mountains";
            }
        }
        if (lowerCase.contains("coast") || lowerCase.contains("ocean") || lowerCase.contains("beach") || lowerCase.contains("sea")) {
            linkedHashSet.add("ocean");
            linkedHashSet.add("nature");
            if (str4.equals("nature")) {
                str4 = "ocean";
            }
        }
        if (lowerCase.contains("leaf") || lowerCase.contains("emerald") || lowerCase.contains("forest") || lowerCase.contains("woods") || lowerCase.contains("maple") || lowerCase.contains("pine")) {
            linkedHashSet.add("forest");
            linkedHashSet.add("nature");
        }
        str5 = str4;
        if (lowerCase.contains("milky") || lowerCase.contains("aurora") || lowerCase.contains("sky") || lowerCase.contains("sunset") || lowerCase.contains("solar") || lowerCase.contains("amber") || lowerCase.contains("star")) {
            linkedHashSet.add("sky");
            if (str5.equals("nature")) {
                str5 = "sky";
            }
        }
        if (lowerCase.contains("waterfall") || lowerCase.contains("lake") || lowerCase.contains("river")) {
            linkedHashSet.add("waterfalls");
            linkedHashSet.add("nature");
        }
        if (lowerCase.contains("desert") || lowerCase.contains("dune") || lowerCase.contains("canyon")) {
            linkedHashSet.add("desert");
            linkedHashSet.add("nature");
            if (str5.equals("nature")) {
                str3 = "desert";
                if (!lowerCase.contains("winter") || lowerCase.contains("snow") || lowerCase.contains("cabin")) {
                    linkedHashSet.add("winter");
                }
                if (!lowerCase.contains("spring") || lowerCase.contains("sakura")) {
                    linkedHashSet.add("spring");
                }
                if (!lowerCase.contains("summer") || lowerCase.contains("coast")) {
                    linkedHashSet.add("summer");
                }
                if (!lowerCase.contains("autumn") || lowerCase.contains("maple") || lowerCase.contains("fall")) {
                    linkedHashSet.add("autumn");
                }
                if (linkedHashSet.size() == 1) {
                    linkedHashSet.add("nature");
                }
                StringBuilder sb = new StringBuilder();
                sb.append(((String) c6.f2524b).toLowerCase(locale));
                sb.append(' ');
                sb.append(lowerCase.replace('_', ' '));
                it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    String str6 = (String) it.next();
                    sb.append(' ');
                    sb.append(str6.replace('_', ' '));
                }
                String o5 = AbstractC1854a.o("https://lh3.googleusercontent.com/d/", str, "=s520");
                String o6 = AbstractC1854a.o("https://lh3.googleusercontent.com/d/", str, "=s0");
                return new f(str, str2, c6.f2523a, linkedHashSet, new c(2, "drive_".concat(str), o5, o6, o6, str3, sb.toString()));
            }
        }
        str3 = str5;
        if (!lowerCase.contains("winter")) {
        }
        linkedHashSet.add("winter");
        if (!lowerCase.contains("spring")) {
        }
        linkedHashSet.add("spring");
        if (!lowerCase.contains("summer")) {
        }
        linkedHashSet.add("summer");
        if (!lowerCase.contains("autumn")) {
        }
        linkedHashSet.add("autumn");
        if (linkedHashSet.size() == 1) {
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((String) c6.f2524b).toLowerCase(locale));
        sb2.append(' ');
        sb2.append(lowerCase.replace('_', ' '));
        it = linkedHashSet.iterator();
        while (it.hasNext()) {
        }
        String o52 = AbstractC1854a.o("https://lh3.googleusercontent.com/d/", str, "=s520");
        String o62 = AbstractC1854a.o("https://lh3.googleusercontent.com/d/", str, "=s0");
        return new f(str, str2, c6.f2523a, linkedHashSet, new c(2, "drive_".concat(str), o52, o62, o62, str3, sb2.toString()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ArrayList d(String str, Random random) {
        char c6;
        ArrayList arrayList = new ArrayList();
        switch (str.hashCode()) {
            case -1406316010:
                if (str.equals("autumn")) {
                    c6 = '\f';
                    break;
                }
                c6 = 65535;
                break;
            case -1335249899:
                if (str.equals("desert")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case -1268786147:
                if (str.equals("forest")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case -1052607321:
                if (str.equals("nature")) {
                    c6 = '\r';
                    break;
                }
                c6 = 65535;
                break;
            case -895679987:
                if (str.equals("spring")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case -891207761:
                if (str.equals("summer")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            case -787736891:
                if (str.equals("winter")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case -768650366:
                if (str.equals("christmas")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -765800072:
                if (str.equals("flowers")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 113953:
                if (str.equals("sky")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 105560318:
                if (str.equals("ocean")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 457455494:
                if (str.equals("mountains")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 614727333:
                if (str.equals("lunar_new_year")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 1967319457:
                if (str.equals("waterfalls")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                arrayList.add(new h("winter pine", "christmas"));
                arrayList.add(new h("snow forest", "christmas"));
                arrayList.add(new h("snow", "christmas"));
                arrayList.add(new h("frost", "christmas"));
                break;
            case 1:
                arrayList.add(new h("cherry blossom", "lunar_new_year"));
                arrayList.add(new h("blossom", "lunar_new_year"));
                arrayList.add(new h("red flower", "lunar_new_year"));
                break;
            case 2:
                arrayList.add(new h("mountain", "mountains"));
                arrayList.add(new h("peak", "mountains"));
                arrayList.add(new h("valley", "mountains"));
                arrayList.add(new h("hill", "mountains"));
                arrayList.add(new h("cliff", "mountains"));
                break;
            case 3:
                arrayList.add(new h("ocean", "ocean"));
                arrayList.add(new h("beach", "ocean"));
                arrayList.add(new h("coast", "ocean"));
                arrayList.add(new h("sea", "ocean"));
                arrayList.add(new h("waves", "ocean"));
                break;
            case 4:
                arrayList.add(new h("forest", "forest"));
                arrayList.add(new h("trees", "forest"));
                arrayList.add(new h("woods", "forest"));
                arrayList.add(new h("pine", "forest"));
                arrayList.add(new h("leaves", "forest"));
                break;
            case 5:
                arrayList.add(new h("flower", "flowers"));
                arrayList.add(new h("blossom", "flowers"));
                arrayList.add(new h("tulip", "flowers"));
                arrayList.add(new h("lavender", "flowers"));
                arrayList.add(new h("rose", "flowers"));
                break;
            case 6:
                arrayList.add(new h("sunset", "sky"));
                arrayList.add(new h("sunrise", "sky"));
                arrayList.add(new h("sky", "sky"));
                arrayList.add(new h("clouds", "sky"));
                arrayList.add(new h("aurora", "sky"));
                arrayList.add(new h("stars", "sky"));
                break;
            case 7:
                arrayList.add(new h("waterfall", "waterfalls"));
                arrayList.add(new h("river", "waterfalls"));
                arrayList.add(new h("lake", "waterfalls"));
                arrayList.add(new h("stream", "waterfalls"));
                break;
            case '\b':
                arrayList.add(new h("desert", "desert"));
                arrayList.add(new h("dunes", "desert"));
                arrayList.add(new h("canyon", "desert"));
                arrayList.add(new h("sand", "desert"));
                break;
            case '\t':
                arrayList.add(new h("winter", "winter"));
                arrayList.add(new h("snow", "winter"));
                arrayList.add(new h("frost", "winter"));
                arrayList.add(new h("ice", "winter"));
                arrayList.add(new h("glacier", "winter"));
                break;
            case '\n':
                arrayList.add(new h("spring", "spring"));
                arrayList.add(new h("cherry blossom", "spring"));
                arrayList.add(new h("meadow", "spring"));
                arrayList.add(new h("bloom", "spring"));
                break;
            case 11:
                arrayList.add(new h("summer", "summer"));
                arrayList.add(new h("tropical", "summer"));
                arrayList.add(new h("palm", "summer"));
                arrayList.add(new h("sunshine", "summer"));
                break;
            case '\f':
                arrayList.add(new h("autumn", "autumn"));
                arrayList.add(new h("fall leaves", "autumn"));
                arrayList.add(new h("maple", "autumn"));
                arrayList.add(new h("fog", "autumn"));
                break;
            default:
                arrayList.add(new h("landscape", "nature"));
                arrayList.add(new h("lake", "nature"));
                arrayList.add(new h("meadow", "nature"));
                arrayList.add(new h("", "nature"));
                break;
        }
        Collections.shuffle(arrayList, random);
        return arrayList;
    }

    public static boolean h(String str) {
        if (str != null && !str.isEmpty()) {
            String str2 = " " + str.toLowerCase(Locale.US).replaceAll("[^a-z]+", " ") + " ";
            for (String str3 : f3111x) {
                if (str2.contains(" " + str3 + " ")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.smallestScreenWidthDp >= 600) {
            if (configuration.orientation == 2) {
                return true;
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e0 A[Catch: all -> 0x00dc, TryCatch #0 {all -> 0x00dc, blocks: (B:14:0x0078, B:15:0x007e, B:17:0x0084, B:22:0x0097, B:25:0x00cb, B:28:0x00d5, B:29:0x00e0, B:35:0x00e7, B:37:0x00ef, B:39:0x00f8, B:42:0x00ff, B:45:0x0106, B:47:0x011a, B:49:0x0122, B:51:0x012a, B:54:0x0133, B:58:0x0149, B:63:0x015b, B:66:0x0166, B:70:0x017d, B:76:0x0188, B:78:0x018e, B:79:0x0194, B:85:0x019f, B:87:0x01a5, B:88:0x01ac, B:91:0x01b7, B:93:0x01e0, B:96:0x01eb, B:97:0x0204, B:101:0x0171, B:103:0x0177, B:107:0x00a1, B:109:0x00a7, B:111:0x00b2, B:113:0x00c3, B:116:0x00c6), top: B:13:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01eb A[Catch: all -> 0x00dc, TryCatch #0 {all -> 0x00dc, blocks: (B:14:0x0078, B:15:0x007e, B:17:0x0084, B:22:0x0097, B:25:0x00cb, B:28:0x00d5, B:29:0x00e0, B:35:0x00e7, B:37:0x00ef, B:39:0x00f8, B:42:0x00ff, B:45:0x0106, B:47:0x011a, B:49:0x0122, B:51:0x012a, B:54:0x0133, B:58:0x0149, B:63:0x015b, B:66:0x0166, B:70:0x017d, B:76:0x0188, B:78:0x018e, B:79:0x0194, B:85:0x019f, B:87:0x01a5, B:88:0x01ac, B:91:0x01b7, B:93:0x01e0, B:96:0x01eb, B:97:0x0204, B:101:0x0171, B:103:0x0177, B:107:0x00a1, B:109:0x00a7, B:111:0x00b2, B:113:0x00c3, B:116:0x00c6), top: B:13:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i j(String str, String str2, int i6, int i7, int i8, int i9) {
        String str3;
        String str4;
        int i10;
        String str5;
        String str6;
        JSONArray jSONArray;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        String optString;
        String str7;
        long optLong;
        String optString2;
        String str8;
        JSONObject optJSONObject4;
        JSONObject optJSONObject5;
        String str9 = "source_url";
        String str10 = "photo-categories";
        Uri.Builder appendQueryParameter = Uri.parse("https://wordpress.org/photos/wp-json/wp/v2/photos").buildUpon().appendQueryParameter("photo-categories", String.valueOf(8)).appendQueryParameter("photo-orientations", String.valueOf(i6)).appendQueryParameter("per_page", String.valueOf(30)).appendQueryParameter("page", String.valueOf(Math.max(1, i7))).appendQueryParameter("_embed", "wp:featuredmedia");
        if (str != null && !str.isEmpty()) {
            appendQueryParameter.appendQueryParameter("search", str);
        }
        H0.b t5 = t(appendQueryParameter.build().toString());
        if (t5 == null || (str3 = t5.f1432a) == null || str3.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        try {
            JSONArray jSONArray2 = new JSONArray(str3);
            int i12 = 0;
            while (i12 < jSONArray2.length()) {
                JSONObject optJSONObject6 = jSONArray2.optJSONObject(i12);
                if (optJSONObject6 == null) {
                    str4 = str9;
                    i10 = i12;
                    str5 = str10;
                } else {
                    JSONArray optJSONArray = optJSONObject6.optJSONArray(str10);
                    if (optJSONArray != null) {
                        for (int i13 = 0; i13 < optJSONArray.length(); i13++) {
                            int optInt = optJSONArray.optInt(i13, -1);
                            for (int i14 : f3110w) {
                                if (optInt == i14) {
                                    break;
                                }
                            }
                        }
                    }
                    JSONObject optJSONObject7 = optJSONObject6.optJSONObject("title");
                    String str11 = "";
                    if (optJSONObject7 == null) {
                        str6 = "";
                    } else {
                        str6 = optJSONObject7.optString("rendered", "");
                    }
                    if (!h(str6)) {
                        JSONObject optJSONObject8 = optJSONObject6.optJSONObject("_embedded");
                        if (optJSONObject8 != null) {
                            jSONArray = optJSONObject8.optJSONArray("wp:featuredmedia");
                        } else {
                            jSONArray = null;
                        }
                        if (jSONArray != null && jSONArray.length() != 0 && (optJSONObject = jSONArray.optJSONObject(i11)) != null) {
                            String lowerCase = optJSONObject.optString("mime_type", "").toLowerCase(Locale.US);
                            if (("image/jpeg".equals(lowerCase) || "image/jpg".equals(lowerCase) || "image/webp".equals(lowerCase)) && (optJSONObject2 = optJSONObject.optJSONObject("media_details")) != null) {
                                int optInt2 = optJSONObject2.optInt("width", i11);
                                int optInt3 = optJSONObject2.optInt("height", i11);
                                if (optInt2 >= i8) {
                                    if (optInt3 >= i9) {
                                        float f6 = optInt2 / optInt3;
                                        if (f6 <= 2.2f) {
                                            if (f6 >= 0.35f) {
                                                String optString3 = optJSONObject.optString(str9, "");
                                                if (!optString3.isEmpty()) {
                                                    JSONObject optJSONObject9 = optJSONObject2.optJSONObject("sizes");
                                                    if (optJSONObject9 != null && (optJSONObject3 = optJSONObject9.optJSONObject("medium_large")) != null) {
                                                        optString = optJSONObject3.optString(str9, "");
                                                        if (optString.isEmpty()) {
                                                            if (optJSONObject9 != null && (optJSONObject5 = optJSONObject9.optJSONObject("large")) != null) {
                                                                optString = optJSONObject5.optString(str9, "");
                                                            }
                                                            optString = "";
                                                        }
                                                        if (optString.isEmpty()) {
                                                            if (optJSONObject9 != null && (optJSONObject4 = optJSONObject9.optJSONObject("medium")) != null) {
                                                                optString = optJSONObject4.optString(str9, "");
                                                            }
                                                            optString = "";
                                                        }
                                                        if (!optString.isEmpty()) {
                                                            str7 = optString3;
                                                        } else {
                                                            str7 = optString;
                                                        }
                                                        long optLong2 = optJSONObject6.optLong("id", optString3.hashCode());
                                                        str4 = str9;
                                                        String str12 = str6;
                                                        i10 = i12;
                                                        str5 = str10;
                                                        optLong = optJSONObject6.optLong("author", 0L);
                                                        optString2 = optJSONObject6.optString("date", "");
                                                        if (optString2.length() >= 7) {
                                                            str8 = "";
                                                        } else {
                                                            str8 = optString2.substring(0, 7);
                                                        }
                                                        if (optLong > 0) {
                                                            str11 = "wp_auth_" + optLong + "_" + str8;
                                                        }
                                                        arrayList.add(new e(new c(1, "wp_" + optLong2, str7, optString3, optString3, str2, ""), str11, k(str12)));
                                                    }
                                                    optString = "";
                                                    if (optString.isEmpty()) {
                                                    }
                                                    if (optString.isEmpty()) {
                                                    }
                                                    if (!optString.isEmpty()) {
                                                    }
                                                    long optLong22 = optJSONObject6.optLong("id", optString3.hashCode());
                                                    str4 = str9;
                                                    String str122 = str6;
                                                    i10 = i12;
                                                    str5 = str10;
                                                    optLong = optJSONObject6.optLong("author", 0L);
                                                    optString2 = optJSONObject6.optString("date", "");
                                                    if (optString2.length() >= 7) {
                                                    }
                                                    if (optLong > 0) {
                                                    }
                                                    arrayList.add(new e(new c(1, "wp_" + optLong22, str7, optString3, optString3, str2, ""), str11, k(str122)));
                                                }
                                            }
                                        }
                                    }
                                }
                                str4 = str9;
                                i10 = i12;
                                str5 = str10;
                            }
                        }
                    }
                    str4 = str9;
                    i10 = i12;
                    str5 = str10;
                }
                i12 = i10 + 1;
                str9 = str4;
                str10 = str5;
                i11 = 0;
            }
            return new i(t5.f1433b, arrayList);
        } catch (Throwable th) {
            th.getMessage();
            return new i(0, arrayList);
        }
    }

    public static String k(String str) {
        String trim = str.toLowerCase(Locale.US).replaceAll("[^a-z]+", " ").trim();
        if (trim.isEmpty()) {
            return "";
        }
        String[] split = trim.split("\\s+");
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (String str2 : split) {
            if (str2.length() > 2 && !"the".equals(str2) && !"and".equals(str2) && !"with".equals(str2) && !"from".equals(str2) && !"over".equals(str2) && !"near".equals(str2) && !"view".equals(str2) && !"photo".equals(str2)) {
                if (i6 > 0) {
                    sb.append('_');
                }
                sb.append(str2);
                i6++;
                if (i6 >= 3) {
                    break;
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bd, code lost:
    
        if (r9 == null) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0092 A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0051, blocks: (B:5:0x000c, B:7:0x0036, B:9:0x003e, B:12:0x0044, B:15:0x0054, B:22:0x0092, B:49:0x00a4, B:54:0x00a1, B:57:0x00a9, B:51:0x009c, B:17:0x0058, B:20:0x008d, B:27:0x005e, B:36:0x0080, B:42:0x008c, B:45:0x0089), top: B:4:0x000c, inners: #0, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H0.b t(String str) {
        HttpURLConnection httpURLConnection;
        int i6;
        int responseCode;
        String byteArrayOutputStream;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(7000);
                httpURLConnection.setReadTimeout(9000);
                i6 = 1;
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("User-Agent", "LauncherWallpaperPicker/1.0 (Android; CC0 Scenic Client)");
                httpURLConnection.setRequestProperty("Accept", "application/json, text/html");
                responseCode = httpURLConnection.getResponseCode();
            } catch (Throwable th) {
                th = th;
                try {
                    th.getMessage();
                } catch (Throwable th2) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        if (responseCode == 200) {
            String headerField = httpURLConnection.getHeaderField("X-WP-TotalPages");
            if (headerField != null && !headerField.isEmpty()) {
                try {
                    i6 = Math.max(0, Integer.parseInt(headerField.trim()));
                } catch (NumberFormatException unused) {
                }
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                if (inputStream != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(8192);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr, 0, read);
                            }
                            byteArrayOutputStream = byteArrayOutputStream2.toString(StandardCharsets.UTF_8.name());
                            byteArrayOutputStream2.close();
                        } catch (Throwable th4) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (IOException unused2) {
                    }
                    H0.b bVar = new H0.b(byteArrayOutputStream, i6);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    httpURLConnection.disconnect();
                    return bVar;
                }
                byteArrayOutputStream = null;
                H0.b bVar2 = new H0.b(byteArrayOutputStream, i6);
                if (inputStream != null) {
                }
                httpURLConnection.disconnect();
                return bVar2;
            } finally {
            }
        }
        if (responseCode == 400) {
            H0.b bVar3 = new H0.b("[]", 0);
            httpURLConnection.disconnect();
            return bVar3;
        }
        httpURLConnection.disconnect();
        return null;
    }

    public static String u(String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        if (lowerCase.contains("christmas") || lowerCase.contains("noel") || lowerCase.contains("xmas")) {
            return "christmas";
        }
        if (!lowerCase.contains("tet") && !lowerCase.contains("lunar")) {
            String str2 = "winter";
            if (!lowerCase.contains("winter") && !lowerCase.contains("snow") && !lowerCase.contains("ice") && !lowerCase.contains("glacier")) {
                str2 = "spring";
                if (!lowerCase.contains("spring") && !lowerCase.contains("sakura") && !lowerCase.contains("cherry") && !lowerCase.contains("blossom") && !lowerCase.contains("tulip")) {
                    str2 = "summer";
                    if (!lowerCase.contains("summer") && !lowerCase.contains("tropical") && !lowerCase.contains("palm")) {
                        str2 = "autumn";
                        if (!lowerCase.contains("autumn") && !lowerCase.contains("fall") && !lowerCase.contains("maple")) {
                            if (!lowerCase.contains("mountain") && !lowerCase.contains("alp") && !lowerCase.contains("peak") && !lowerCase.contains("volcano") && !lowerCase.contains("fjord")) {
                                String str3 = "ocean";
                                if (!lowerCase.contains("ocean") && !lowerCase.contains("sea") && !lowerCase.contains("beach") && !lowerCase.contains("wave") && !lowerCase.contains("coast")) {
                                    str3 = "forest";
                                    if (!lowerCase.contains("forest") && !lowerCase.contains("tree") && !lowerCase.contains("wood") && !lowerCase.contains("bamboo") && !lowerCase.contains("jungle") && !lowerCase.contains("leaf")) {
                                        if (!lowerCase.contains("flower") && !lowerCase.contains("rose") && !lowerCase.contains("orchid") && !lowerCase.contains("lavender") && !lowerCase.contains("lotus")) {
                                            if (lowerCase.contains("sky") || lowerCase.contains("sunset") || lowerCase.contains("sunrise") || lowerCase.contains("night") || lowerCase.contains("star") || lowerCase.contains("milky") || lowerCase.contains("aurora") || lowerCase.contains("cloud")) {
                                                return "sky";
                                            }
                                            if (!lowerCase.contains("waterfall") && !lowerCase.contains("cascade")) {
                                                String str4 = "desert";
                                                if (!lowerCase.contains("desert") && !lowerCase.contains("dune") && !lowerCase.contains("canyon")) {
                                                    str4 = "nature";
                                                    if (!lowerCase.contains("nature") && !lowerCase.contains("landscape") && !lowerCase.contains("lake")) {
                                                        return null;
                                                    }
                                                }
                                                return str4;
                                            }
                                            return "waterfalls";
                                        }
                                        return "flowers";
                                    }
                                }
                                return str3;
                            }
                            return "mountains";
                        }
                    }
                }
            }
            return str2;
        }
        return "lunar_new_year";
    }

    public static String z(Calendar calendar) {
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        if (i6 != 11) {
            if ((i6 != 10 || i7 < 15) && i6 != 0) {
                if (i6 != 1 || i7 > 15) {
                    if (i6 <= 4) {
                        return "spring";
                    }
                    if (i6 <= 7) {
                        return "summer";
                    }
                    return "autumn";
                }
                return "winter";
            }
            return "winter";
        }
        return "winter";
    }

    public final synchronized ArrayList A(Context context, String str) {
        boolean z5;
        ArrayList arrayList;
        List list;
        try {
            boolean i6 = i(context);
            if (i6 != this.f3120k) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f3120k = i6;
            if (z5) {
                this.f3119j.clear();
            }
            g(str);
            arrayList = new ArrayList();
            f(str, "", arrayList);
            if (!"featured".equals(str) && (list = (List) this.f3119j.get(str)) != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    b(arrayList, (c) it.next());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final List C(boolean z5) {
        ArrayList arrayList;
        String str;
        if (!z5 && this.f3115d && !this.f3114c.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList2 = new ArrayList();
        H0.b t5 = t("https://drive.google.com/embeddedfolderview?id=1-wMiDms88RtIwUodjZTPiRGW_CZbq-vl");
        if (t5 != null && (str = t5.f1432a) != null && !str.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Matcher matcher = f3109v.matcher(str);
            while (matcher.find()) {
                String group = matcher.group(1);
                String group2 = matcher.group(2);
                if (group != null && group2 != null) {
                    String trim = group.trim();
                    String trim2 = group2.trim();
                    if (!trim.isEmpty() && !trim.equals("1-wMiDms88RtIwUodjZTPiRGW_CZbq-vl")) {
                        String lowerCase = trim2.toLowerCase(Locale.US);
                        if (!lowerCase.endsWith(".md") && !lowerCase.endsWith(".txt") && !lowerCase.endsWith(".json") && !lowerCase.endsWith(".pdf") && !lowerCase.endsWith(".zip") && (lowerCase.endsWith(".webp") || lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || !lowerCase.contains("."))) {
                            if (linkedHashSet.add(trim)) {
                                arrayList2.add(c(trim, trim2));
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        B(arrayList2);
        try {
            JSONArray jSONArray = new JSONArray();
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                f fVar = (f) obj;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", fVar.f3099a);
                jSONObject.put("name", fVar.f3100b);
                jSONArray.put(jSONObject);
            }
            this.f3112a.i("wallpaper_theme_drive_cache_v1", jSONArray.toString());
        } catch (Throwable th) {
            th.getMessage();
        }
        synchronized (this) {
            this.f3114c.clear();
            this.f3114c.addAll(arrayList2);
            this.f3115d = true;
            arrayList = new ArrayList();
            f(this.f3121l, this.f3122m, arrayList);
        }
        return arrayList;
    }

    public final void b(ArrayList arrayList, c cVar) {
        if (this.f3116f.add(cVar.f3090b)) {
            arrayList.add(cVar);
        }
    }

    public final boolean e(String str, String str2) {
        Integer num;
        if (str2.isEmpty() || (num = (Integer) this.f3118i.get(str2)) == null || num.intValue() < 1) {
            if (!str.isEmpty()) {
                HashMap hashMap = this.f3117h;
                Integer num2 = (Integer) hashMap.get(str);
                if (num2 == null) {
                    num2 = Integer.valueOf(this.f3113b.nextInt(3) + 3);
                    hashMap.put(str, num2);
                }
                Integer num3 = (Integer) this.g.get(str);
                if (num3 != null && num3.intValue() >= num2.intValue()) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final void f(String str, String str2, ArrayList arrayList) {
        String[] split;
        String lowerCase = str2.trim().toLowerCase(Locale.US);
        if (lowerCase.isEmpty()) {
            split = null;
        } else {
            split = lowerCase.split("\\s+");
        }
        ArrayList arrayList2 = this.f3114c;
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            f fVar = (f) obj;
            if (split != null) {
                c cVar = fVar.e;
                for (String str3 : split) {
                    if (str3.isEmpty() || cVar.g.contains(str3)) {
                    }
                }
                b(arrayList, fVar.e);
            } else {
                if (!"all".equals(str) && !fVar.f3102d.contains(str)) {
                }
                b(arrayList, fVar.e);
            }
        }
    }

    public final void g(String str) {
        this.f3121l = str;
        this.f3122m = "";
        ArrayList arrayList = this.e;
        arrayList.clear();
        boolean equals = "all".equals(str);
        Random random = this.f3113b;
        if (equals) {
            String z5 = z(Calendar.getInstance());
            ArrayList arrayList2 = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList d6 = d(z5, random);
            int size = d6.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                Object obj = d6.get(i7);
                i7++;
                h hVar = (h) obj;
                if (linkedHashSet.add(hVar.f3105a)) {
                    arrayList2.add(hVar);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(d("mountains", random));
            arrayList3.addAll(d("ocean", random));
            arrayList3.addAll(d("forest", random));
            arrayList3.addAll(d("sky", random));
            arrayList3.addAll(d("flowers", random));
            arrayList3.addAll(d("waterfalls", random));
            arrayList3.addAll(d("desert", random));
            arrayList3.addAll(d("nature", random));
            Collections.shuffle(arrayList3, random);
            int size2 = arrayList3.size();
            while (i6 < size2) {
                Object obj2 = arrayList3.get(i6);
                i6++;
                h hVar2 = (h) obj2;
                if (linkedHashSet.add(hVar2.f3105a)) {
                    arrayList2.add(hVar2);
                }
            }
            arrayList.addAll(arrayList2);
        } else if (!"featured".equals(str)) {
            arrayList.addAll(d(str, random));
        }
        y();
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0192, code lost:
    
        r0 = java.util.Collections.EMPTY_LIST;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0195, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0198, code lost:
    
        r0 = java.util.Collections.EMPTY_LIST;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x019b, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:46:0x00a4, B:48:0x00ac, B:50:0x00b6, B:52:0x00c6, B:57:0x00d7, B:58:0x00e7, B:60:0x00ee, B:62:0x00fa, B:76:0x0149, B:79:0x0152, B:85:0x015e, B:87:0x018b, B:89:0x0164, B:91:0x0172, B:92:0x0176, B:64:0x0105, B:66:0x0116, B:68:0x0122, B:98:0x00e1, B:102:0x0192, B:103:0x0194), top: B:45:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ee A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:46:0x00a4, B:48:0x00ac, B:50:0x00b6, B:52:0x00c6, B:57:0x00d7, B:58:0x00e7, B:60:0x00ee, B:62:0x00fa, B:76:0x0149, B:79:0x0152, B:85:0x015e, B:87:0x018b, B:89:0x0164, B:91:0x0172, B:92:0x0176, B:64:0x0105, B:66:0x0116, B:68:0x0122, B:98:0x00e1, B:102:0x0192, B:103:0x0194), top: B:45:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0172 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:46:0x00a4, B:48:0x00ac, B:50:0x00b6, B:52:0x00c6, B:57:0x00d7, B:58:0x00e7, B:60:0x00ee, B:62:0x00fa, B:76:0x0149, B:79:0x0152, B:85:0x015e, B:87:0x018b, B:89:0x0164, B:91:0x0172, B:92:0x0176, B:64:0x0105, B:66:0x0116, B:68:0x0122, B:98:0x00e1, B:102:0x0192, B:103:0x0194), top: B:45:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0176 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:46:0x00a4, B:48:0x00ac, B:50:0x00b6, B:52:0x00c6, B:57:0x00d7, B:58:0x00e7, B:60:0x00ee, B:62:0x00fa, B:76:0x0149, B:79:0x0152, B:85:0x015e, B:87:0x018b, B:89:0x0164, B:91:0x0172, B:92:0x0176, B:64:0x0105, B:66:0x0116, B:68:0x0122, B:98:0x00e1, B:102:0x0192, B:103:0x0194), top: B:45:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e1 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:46:0x00a4, B:48:0x00ac, B:50:0x00b6, B:52:0x00c6, B:57:0x00d7, B:58:0x00e7, B:60:0x00ee, B:62:0x00fa, B:76:0x0149, B:79:0x0152, B:85:0x015e, B:87:0x018b, B:89:0x0164, B:91:0x0172, B:92:0x0176, B:64:0x0105, B:66:0x0116, B:68:0x0122, B:98:0x00e1, B:102:0x0192, B:103:0x0194), top: B:45:0x00a4 }] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List l() {
        int r5;
        int q5;
        boolean z5;
        String str;
        String str2;
        int i6;
        String str3;
        String f6;
        String str4;
        String str5;
        boolean z6;
        int size;
        int size2;
        int i7;
        int i8;
        boolean z7;
        boolean z8;
        int i9;
        int max = Math.max(9, 18);
        ArrayList arrayList = new ArrayList(max);
        synchronized (this) {
            r5 = r();
            q5 = q();
            z5 = this.f3120k;
            str = this.f3122m;
            str2 = this.f3121l;
        }
        ?? r15 = 1;
        if (str.isEmpty() && "featured".equals(str2)) {
            synchronized (this) {
                this.f3130u = true;
            }
            return arrayList;
        }
        if (z5) {
            i6 = 23;
        } else {
            i6 = 24;
        }
        if (!str.isEmpty()) {
            m(str, i6, max, r5, q5, arrayList);
            return arrayList;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (arrayList.size() >= max || i11 >= 5) {
                break;
            }
            synchronized (this) {
                try {
                    if (!this.f3122m.isEmpty() || !str2.equals(this.f3121l)) {
                        break;
                    }
                    if (this.f3123n >= this.e.size()) {
                        this.f3130u = r15;
                    } else {
                        h hVar = (h) this.e.get(this.f3123n);
                        int i12 = this.f3126q;
                        int i13 = i11 + 1;
                        int i14 = i6;
                        i j6 = j(hVar.f3105a, hVar.f3106b, i14, i12, r5, q5);
                        if (j6 == null) {
                            break;
                        }
                        ArrayList arrayList2 = j6.f3107a;
                        Collections.shuffle(arrayList2, this.f3113b);
                        synchronized (this) {
                            try {
                                if (!this.f3122m.isEmpty() || !str2.equals(this.f3121l)) {
                                    break;
                                }
                                this.f3127r = Math.max((int) r15, j6.f3108b);
                                if (!"all".equals(str2) && this.e.size() <= r15) {
                                    z6 = false;
                                    if (!z6) {
                                        size = Math.max(i10, this.f3125p - this.f3124o);
                                    } else {
                                        size = max - arrayList.size();
                                    }
                                    size2 = arrayList2.size();
                                    i7 = 0;
                                    while (i7 < size2) {
                                        Object obj = arrayList2.get(i7);
                                        i7++;
                                        e eVar = (e) obj;
                                        if (size <= 0) {
                                            break;
                                        }
                                        if (arrayList.size() >= max) {
                                            i8 = i13;
                                            break;
                                        }
                                        int i15 = i13;
                                        if (e(eVar.f3097b, eVar.f3098c) && this.f3116f.add(eVar.f3096a.f3090b)) {
                                            v(eVar.f3097b, eVar.f3098c);
                                            arrayList.add(eVar.f3096a);
                                            w(str2, eVar.f3096a);
                                            c cVar = eVar.f3096a;
                                            w(cVar.f3093f, cVar);
                                            this.f3124o++;
                                            size--;
                                        }
                                        i13 = i15;
                                    }
                                    i8 = i13;
                                    if (!z6 && this.f3124o >= this.f3125p) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (i12 >= this.f3127r) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!z7 && z8) {
                                        this.f3126q = i12 + 1;
                                        i10 = 0;
                                    }
                                    i9 = this.f3123n + 1;
                                    this.f3123n = i9;
                                    if (i9 < this.e.size()) {
                                        this.f3130u = true;
                                        i10 = 0;
                                    } else {
                                        i10 = 0;
                                        this.f3124o = 0;
                                        this.f3125p = this.f3113b.nextInt(3) + 3;
                                        this.f3126q = 1;
                                        this.f3127r = Integer.MAX_VALUE;
                                    }
                                }
                                z6 = true;
                                if (!z6) {
                                }
                                size2 = arrayList2.size();
                                i7 = 0;
                                while (i7 < size2) {
                                }
                                i8 = i13;
                                if (!z6) {
                                }
                                z7 = false;
                                if (i12 >= this.f3127r) {
                                }
                                if (!z7) {
                                    this.f3126q = i12 + 1;
                                    i10 = 0;
                                }
                                i9 = this.f3123n + 1;
                                this.f3123n = i9;
                                if (i9 < this.e.size()) {
                                }
                            } finally {
                            }
                        }
                        i6 = i14;
                        i11 = i8;
                        r15 = 1;
                    }
                } finally {
                }
            }
        }
        if (arrayList.size() > 1) {
            Collections.shuffle(arrayList, this.f3113b);
        }
        if (!arrayList.isEmpty() && "all".equals(str2)) {
            try {
                if (this.f3120k) {
                    str3 = "tablet_land";
                } else {
                    str3 = "phone_port";
                }
                String concat = "wallpaper_cc0_scenic_v5_".concat(str3);
                ArrayList arrayList3 = new ArrayList(48);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c cVar2 = (c) it.next();
                    cVar2.getClass();
                    String str6 = cVar2.f3090b;
                    if (cVar2.f3089a != 2 && (str4 = cVar2.f3091c) != null && (str5 = cVar2.f3092d) != null) {
                        if (linkedHashSet.add(str6)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("k", str6);
                            jSONObject.put("t", str4);
                            jSONObject.put("p", str5);
                            String str7 = cVar2.e;
                            if (str7 != null) {
                                str5 = str7;
                            }
                            jSONObject.put("f", str5);
                            jSONObject.put("c", cVar2.f3093f);
                            arrayList3.add(jSONObject);
                        }
                        if (arrayList3.size() >= 48) {
                            break;
                        }
                    }
                }
                int size3 = arrayList3.size();
                k0 k0Var = this.f3112a;
                if (size3 < 48 && (f6 = k0Var.f(concat)) != null && !f6.isEmpty()) {
                    JSONArray jSONArray = new JSONArray(f6);
                    for (int i16 = 0; i16 < jSONArray.length() && arrayList3.size() < 48; i16++) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i16);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("k", "");
                            if (!optString.isEmpty() && linkedHashSet.add(optString)) {
                                arrayList3.add(optJSONObject);
                            }
                        }
                    }
                }
                JSONArray jSONArray2 = new JSONArray();
                int size4 = arrayList3.size();
                while (i10 < size4) {
                    Object obj2 = arrayList3.get(i10);
                    i10++;
                    jSONArray2.put((JSONObject) obj2);
                }
                k0Var.i(concat, jSONArray2.toString());
                return arrayList;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return arrayList;
    }

    public final void m(String str, int i6, int i7, int i8, int i9, ArrayList arrayList) {
        int i10;
        int i11 = 0;
        while (arrayList.size() < i7 && i11 < 3) {
            synchronized (this) {
                try {
                    if (!str.equals(this.f3122m)) {
                        arrayList.clear();
                        return;
                    }
                    if (!this.f3130u && (i10 = this.f3128s) <= this.f3129t) {
                        i11++;
                        i j6 = j(str, "nature", i6, i10, i8, i9);
                        if (j6 == null) {
                            break;
                        }
                        ArrayList arrayList2 = j6.f3107a;
                        Collections.shuffle(arrayList2, this.f3113b);
                        synchronized (this) {
                            try {
                                if (!str.equals(this.f3122m)) {
                                    arrayList.clear();
                                    return;
                                }
                                this.f3129t = j6.f3108b;
                                int size = arrayList2.size();
                                int i12 = 0;
                                while (i12 < size) {
                                    Object obj = arrayList2.get(i12);
                                    i12++;
                                    e eVar = (e) obj;
                                    if (arrayList.size() >= i7) {
                                        break;
                                    }
                                    if (e(eVar.f3097b, eVar.f3098c) && this.f3116f.add(eVar.f3096a.f3090b)) {
                                        v(eVar.f3097b, eVar.f3098c);
                                        arrayList.add(eVar.f3096a);
                                    }
                                }
                                if (i10 < this.f3129t && j6.f3108b > 0) {
                                    this.f3128s = i10 + 1;
                                }
                                this.f3130u = true;
                            } finally {
                            }
                        }
                    }
                    this.f3130u = true;
                } finally {
                }
            }
        }
        if (arrayList.size() > 1) {
            Collections.shuffle(arrayList, this.f3113b);
        }
    }

    public final synchronized String n() {
        return this.f3122m;
    }

    public final synchronized String o() {
        return this.f3121l;
    }

    public final synchronized ArrayList p() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        f(this.f3121l, this.f3122m, arrayList);
        return arrayList;
    }

    public final synchronized int q() {
        int i6;
        if (this.f3120k) {
            i6 = 1440;
        } else {
            i6 = 2560;
        }
        return i6;
    }

    public final synchronized int r() {
        int i6;
        if (this.f3120k) {
            i6 = 2560;
        } else {
            i6 = 1440;
        }
        return i6;
    }

    public final synchronized boolean s() {
        boolean z5 = false;
        if (this.f3130u) {
            return false;
        }
        if (!this.f3122m.isEmpty()) {
            if (this.f3128s <= this.f3129t) {
                z5 = true;
            }
            return z5;
        }
        if ("featured".equals(this.f3121l)) {
            return !this.f3115d;
        }
        if (this.f3123n < this.e.size()) {
            z5 = true;
        }
        return z5;
    }

    public final void v(String str, String str2) {
        int intValue;
        int i6 = 1;
        if (!str2.isEmpty()) {
            HashMap hashMap = this.f3118i;
            Integer num = (Integer) hashMap.get(str2);
            if (num == null) {
                intValue = 1;
            } else {
                intValue = num.intValue() + 1;
            }
            hashMap.put(str2, Integer.valueOf(intValue));
        }
        if (!str.isEmpty()) {
            HashMap hashMap2 = this.g;
            Integer num2 = (Integer) hashMap2.get(str);
            if (num2 != null) {
                i6 = 1 + num2.intValue();
            }
            hashMap2.put(str, Integer.valueOf(i6));
        }
    }

    public final void w(String str, c cVar) {
        if (!"all".equals(str) && !"featured".equals(str)) {
            HashMap hashMap = this.f3119j;
            List list = (List) hashMap.get(str);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(str, list);
            }
            if (list.size() < 36) {
                for (int i6 = 0; i6 < list.size(); i6++) {
                    if (((c) list.get(i6)).f3090b.equals(cVar.f3090b)) {
                        return;
                    }
                }
                list.add(cVar);
            }
        }
    }

    public final synchronized void x(Context context) {
        boolean z5;
        try {
            boolean i6 = i(context);
            if (i6 != this.f3120k) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f3120k = i6;
            if (z5) {
                this.f3119j.clear();
            }
            if (this.f3122m.isEmpty()) {
                this.f3119j.remove(this.f3121l);
                g(this.f3121l);
            } else {
                y();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void y() {
        this.f3116f.clear();
        this.g.clear();
        this.f3117h.clear();
        this.f3118i.clear();
        this.f3123n = 0;
        this.f3128s = 1;
        this.f3129t = Integer.MAX_VALUE;
        this.f3130u = false;
        this.f3124o = 0;
        this.f3125p = this.f3113b.nextInt(3) + 3;
        this.f3126q = 1;
        this.f3127r = Integer.MAX_VALUE;
    }
}
